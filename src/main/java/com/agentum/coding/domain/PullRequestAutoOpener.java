package com.agentum.coding.domain;

import com.agentum.coding.persistence.CodingRunRecord;

/**
 * Optional port: when a coding run completes with tests passing and
 * {@link CodingRunRecord#isAutoOpenPr()} is true, {@link CodingService} invokes
 * this hook. Implementations live in the {@code github/} slice.
 */
public interface PullRequestAutoOpener {
    void openFor(CodingRunRecord completedRun);
}
