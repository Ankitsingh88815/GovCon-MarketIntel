package com.govcon.marketintel.spendinsights.awards.api;

import com.govcon.marketintel.spendinsights.awards.dto.AwardDto;
import com.govcon.marketintel.spendinsights.awards.service.AwardService;
import com.govcon.marketintel.shared.filtering.SearchRequest;
import com.govcon.marketintel.shared.response.ApiResponse;
import com.govcon.marketintel.shared.response.PagedResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/spend-insights/awards")
@Tag(name = "Awards")
public class AwardController {

    private final AwardService service;

    public AwardController(AwardService service) {
        this.service = service;
    }

    @Operation(summary = "List Awards",
            description = "Keyword search, advanced filters (AND/OR, enable/disable), pagination and sorting. Keyword fields: vehicleKey, contractNumber, awardId, awardingOfficeName, fundingOfficeName, recipientName. Filter and sort fields: awardId, contractNumber, contractId, vehicleKey, vehicleId, totalObligation, parentRecipientId, parentRecipientName, recipientId, recipientName, awardingAgencyId, awardingAgencyName, fundingAgencyId, fundingAgencyName, awardingOfficeName, fundingOfficeName, naics, psc, subawardCount, dateSigned, startDate, endDate, contractTitle.")
    @GetMapping
    public PagedResponse<AwardDto> list(@ParameterObject @Valid SearchRequest request) {
        return PagedResponse.of(service.search(request), "Records fetched successfully");
    }

    @Operation(summary = "Get a Award by award id",
            description = "Looks the record up by its own unique key (awardId) instead of the database id. Exact, case-sensitive match. Returns 404 when no record has this key or it belongs to another account, and 409 if the key is not unique in the data.")
    @GetMapping("/{awardId}")
    public ApiResponse<AwardDto> get(@PathVariable String awardId) {
        return ApiResponse.of(service.getByAwardId(awardId), "Record fetched successfully");
    }
}
