package com.govcon.marketintel.spendinsights.solicitations.api;

import com.govcon.marketintel.spendinsights.solicitations.dto.SolicitationDto;
import com.govcon.marketintel.spendinsights.solicitations.service.SolicitationService;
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
@RequestMapping("/api/spend-insights/solicitations")
@Tag(name = "Solicitations")
public class SolicitationController {

    private final SolicitationService service;

    public SolicitationController(SolicitationService service) {
        this.service = service;
    }

    @Operation(summary = "List Solicitations",
            description = "Keyword search, advanced filters (AND/OR, enable/disable), pagination and sorting. Keyword fields: title, solicitationNumber. Filter and sort fields: solicitationNumber, title, topOfficeId, topOfficeName, postedDate, setAside, solicitationType, responseDueDate, naics, psc, department.")
    @GetMapping
    public PagedResponse<SolicitationDto> list(@ParameterObject @Valid SearchRequest request) {
        return PagedResponse.of(service.search(request), "Records fetched successfully");
    }

    @Operation(summary = "Get a Solicitation by solicitation number",
            description = "Looks the record up by its own unique key (solicitationNumber) instead of the database id. Exact, case-sensitive match. Returns 404 when no record has this key or it belongs to another account, and 409 if the key is not unique in the data.")
    @GetMapping("/{solicitationNumber}")
    public ApiResponse<SolicitationDto> get(@PathVariable String solicitationNumber) {
        return ApiResponse.of(service.getBySolicitationNumber(solicitationNumber), "Record fetched successfully");
    }
}
