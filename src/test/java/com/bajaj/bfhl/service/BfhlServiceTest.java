package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.BfhlRequest;
import com.bajaj.bfhl.dto.BfhlResponse;
import com.bajaj.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlServiceTest {

    private BfhlService bfhlService;

    @BeforeEach
    public void setUp() {
        bfhlService = new BfhlServiceImpl();
    }

    @Test
    public void testProcessRequest_NormalInput() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "1", "334", "4", "R", "$"));
        BfhlResponse response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertEquals("anchal_modi_16092026", response.getUserId());
        assertEquals(1, response.getOddNumbers().size());
        assertEquals("1", response.getOddNumbers().get(0));
        assertEquals(2, response.getEvenNumbers().size());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    public void testProcessRequest_EmptyArray() {
        BfhlRequest request = new BfhlRequest(Collections.emptyList());
        BfhlResponse response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    public void testProcessRequest_OnlyAlphabets() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("a", "b", "c", "d"));
        BfhlResponse response = bfhlService.processRequest(request);

        assertTrue(response.getOddNumbers().isEmpty());
        assertEquals(4, response.getAlphabets().size());
        assertEquals("DcBa", response.getConcatString());
        assertEquals("0", response.getSum());
    }

    @Test
    public void testProcessRequest_OnlyNumbers() {
        BfhlRequest request = new BfhlRequest(Arrays.asList("10", "21", "30"));
        BfhlResponse response = bfhlService.processRequest(request);

        assertEquals(1, response.getOddNumbers().size());
        assertEquals(2, response.getEvenNumbers().size());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals("61", response.getSum());
    }

    @Test
    public void testProcessRequest_NullData() {
        BfhlRequest request = new BfhlRequest(null);
        BfhlResponse response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }
}
