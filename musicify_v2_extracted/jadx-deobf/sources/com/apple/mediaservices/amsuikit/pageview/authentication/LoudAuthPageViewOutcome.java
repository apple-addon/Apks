package com.apple.mediaservices.amsuikit.pageview.authentication;

import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;", "", "pageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "pageViewResult", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)V", "getPageViewState", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "getPageViewResult", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
final /* data */ class LoudAuthPageViewOutcome {
    private final PageViewResult pageViewResult;
    private final PageViewState pageViewState;

    public LoudAuthPageViewOutcome(PageViewState pageViewState, PageViewResult pageViewResult) {
        C19981l.m26525g(pageViewState, "pageViewState");
        C19981l.m26525g(pageViewResult, "pageViewResult");
        this.pageViewState = pageViewState;
        this.pageViewResult = pageViewResult;
    }

    public static /* synthetic */ LoudAuthPageViewOutcome copy$default(LoudAuthPageViewOutcome loudAuthPageViewOutcome, PageViewState pageViewState, PageViewResult pageViewResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            pageViewState = loudAuthPageViewOutcome.pageViewState;
        }
        if ((i10 & 2) != 0) {
            pageViewResult = loudAuthPageViewOutcome.pageViewResult;
        }
        return loudAuthPageViewOutcome.copy(pageViewState, pageViewResult);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PageViewState getPageViewState() {
        return this.pageViewState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PageViewResult getPageViewResult() {
        return this.pageViewResult;
    }

    public final LoudAuthPageViewOutcome copy(PageViewState pageViewState, PageViewResult pageViewResult) {
        C19981l.m26525g(pageViewState, "pageViewState");
        C19981l.m26525g(pageViewResult, "pageViewResult");
        return new LoudAuthPageViewOutcome(pageViewState, pageViewResult);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoudAuthPageViewOutcome)) {
            return false;
        }
        LoudAuthPageViewOutcome loudAuthPageViewOutcome = (LoudAuthPageViewOutcome) other;
        return C19981l.m26521c(this.pageViewState, loudAuthPageViewOutcome.pageViewState) && C19981l.m26521c(this.pageViewResult, loudAuthPageViewOutcome.pageViewResult);
    }

    public final PageViewResult getPageViewResult() {
        return this.pageViewResult;
    }

    public final PageViewState getPageViewState() {
        return this.pageViewState;
    }

    public int hashCode() {
        return this.pageViewResult.hashCode() + (this.pageViewState.hashCode() * 31);
    }

    public String toString() {
        return "LoudAuthPageViewOutcome(pageViewState=" + this.pageViewState + ", pageViewResult=" + this.pageViewResult + ')';
    }
}
