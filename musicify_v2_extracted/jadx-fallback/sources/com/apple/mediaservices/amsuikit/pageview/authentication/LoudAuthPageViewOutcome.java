package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/LoudAuthPageViewOutcome;", "", "pageViewState", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "pageViewResult", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;)V", "getPageViewState", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "getPageViewResult", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class LoudAuthPageViewOutcome {
    private final com.apple.mediaservices.amsuikit.pageview.PageViewResult pageViewResult;
    private final com.apple.mediaservices.amsuikit.pageview.PageViewState pageViewState;

    public LoudAuthPageViewOutcome(com.apple.mediaservices.amsuikit.pageview.PageViewState r2, com.apple.mediaservices.amsuikit.pageview.PageViewResult r3) {
            r1 = this;
            java.lang.String r0 = "pageViewState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "pageViewResult"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.pageViewState = r2
            r1.pageViewResult = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome copy$default(com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r0, com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r0.pageViewState
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r2 = r0.pageViewResult
        Lc:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewState component1() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r0.pageViewState
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewResult component2() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r0 = r0.pageViewResult
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome copy(com.apple.mediaservices.amsuikit.pageview.PageViewState r1, com.apple.mediaservices.amsuikit.pageview.PageViewResult r2) {
            r0 = this;
            java.lang.String r0 = "pageViewState"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "pageViewResult"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome r5 = (com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthPageViewOutcome) r5
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r4.pageViewState
            com.apple.mediaservices.amsuikit.pageview.PageViewState r3 = r5.pageViewState
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r4 = r4.pageViewResult
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r5 = r5.pageViewResult
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewResult getPageViewResult() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r0 = r0.pageViewResult
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.PageViewState getPageViewState() {
            r0 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r0.pageViewState
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amsuikit.pageview.PageViewState r0 = r1.pageViewState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r1 = r1.pageViewResult
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LoudAuthPageViewOutcome(pageViewState="
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewState r1 = r2.pageViewState
            r0.append(r1)
            java.lang.String r1 = ", pageViewResult="
            r0.append(r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewResult r2 = r2.pageViewResult
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
