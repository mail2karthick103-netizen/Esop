package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;

import java.math.BigInteger;
import java.util.List;

public interface GrantService {



    public AppResponseDTO processUploadGrant(List<GrantDTO> grantDTOList);

    public AppResponseDTO processGetAllRecords();

    public  AppResponseDTO processGetGrantById(BigInteger altkey);

    public  AppResponseDTO processGetPlanIdAndGsAndAs(BigInteger planId, String grantStatus, String allocationStatus);

    public AppResponseDTO processGetGrantPlanId(BigInteger planId);

    public  AppResponseDTO processupdateValue(List<BigInteger> altKey);

    public AppResponseDTO processUpdateApproval(List<BigInteger> altKey);

    public AppResponseDTO processGetAllocationStatus(List<BigInteger> altkey);
}
