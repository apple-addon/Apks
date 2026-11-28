package com.apple.mediaservices.amsfacade;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0017\u001a\u00020\u0005H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lcom/apple/mediaservices/amsfacade/ErrorCode;", "", "value", "Lcom/apple/mediaservices/amsfacade/Error;", "msg", "", "serverCode", "", "<init>", "(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;)V", "getValue", "()Lcom/apple/mediaservices/amsfacade/Error;", "getMsg", "()Ljava/lang/String;", "getServerCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "stack", "", "Ljava/lang/StackTraceElement;", "getStack", "()[Ljava/lang/StackTraceElement;", "[Ljava/lang/StackTraceElement;", "toString", "component1", "component2", "component3", "copy", "(Lcom/apple/mediaservices/amsfacade/Error;Ljava/lang/String;Ljava/lang/Integer;)Lcom/apple/mediaservices/amsfacade/ErrorCode;", "equals", "", "other", "hashCode", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ErrorCode {
    public static final int $stable = 8;
    private final java.lang.String msg;
    private final java.lang.Integer serverCode;
    private final transient java.lang.StackTraceElement[] stack;
    private final com.apple.mediaservices.amsfacade.Error value;

    public ErrorCode() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public ErrorCode(com.apple.mediaservices.amsfacade.Error r2, java.lang.String r3, java.lang.Integer r4) {
            r1 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.value = r2
            r1.msg = r3
            r1.serverCode = r4
            r2 = 0
            r1.stack = r2
            return
    }

    public /* synthetic */ ErrorCode(com.apple.mediaservices.amsfacade.Error r2, java.lang.String r3, java.lang.Integer r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            if (r6 == 0) goto L6
            com.apple.mediaservices.amsfacade.Error r2 = com.apple.mediaservices.amsfacade.Error.DefaultFailure
        L6:
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto Lc
            r3 = r0
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = r0
        L11:
            r1.<init>(r2, r3, r4)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsfacade.ErrorCode copy$default(com.apple.mediaservices.amsfacade.ErrorCode r0, com.apple.mediaservices.amsfacade.Error r1, java.lang.String r2, java.lang.Integer r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            com.apple.mediaservices.amsfacade.Error r1 = r0.value
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.msg
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.Integer r3 = r0.serverCode
        L12:
            com.apple.mediaservices.amsfacade.ErrorCode r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final com.apple.mediaservices.amsfacade.Error component1() {
            r0 = this;
            com.apple.mediaservices.amsfacade.Error r0 = r0.value
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.msg
            return r0
    }

    public final java.lang.Integer component3() {
            r0 = this;
            java.lang.Integer r0 = r0.serverCode
            return r0
    }

    public final com.apple.mediaservices.amsfacade.ErrorCode copy(com.apple.mediaservices.amsfacade.Error r1, java.lang.String r2, java.lang.Integer r3) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsfacade.ErrorCode r0 = new com.apple.mediaservices.amsfacade.ErrorCode
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsfacade.ErrorCode
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsfacade.ErrorCode r5 = (com.apple.mediaservices.amsfacade.ErrorCode) r5
            com.apple.mediaservices.amsfacade.Error r1 = r4.value
            com.apple.mediaservices.amsfacade.Error r3 = r5.value
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.String r1 = r4.msg
            java.lang.String r3 = r5.msg
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.Integer r4 = r4.serverCode
            java.lang.Integer r5 = r5.serverCode
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L29
            return r2
        L29:
            return r0
    }

    public final java.lang.String getMsg() {
            r0 = this;
            java.lang.String r0 = r0.msg
            return r0
    }

    public final java.lang.Integer getServerCode() {
            r0 = this;
            java.lang.Integer r0 = r0.serverCode
            return r0
    }

    public final java.lang.StackTraceElement[] getStack() {
            r0 = this;
            java.lang.StackTraceElement[] r0 = r0.stack
            return r0
    }

    public final com.apple.mediaservices.amsfacade.Error getValue() {
            r0 = this;
            com.apple.mediaservices.amsfacade.Error r0 = r0.value
            return r0
    }

    public int hashCode() {
            r3 = this;
            com.apple.mediaservices.amsfacade.Error r0 = r3.value
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r3.msg
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Integer r3 = r3.serverCode
            if (r3 != 0) goto L1b
            goto L1f
        L1b:
            int r2 = r3.hashCode()
        L1f:
            int r0 = r0 + r2
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            com.apple.mediaservices.amsfacade.Error r0 = r3.value
            java.lang.Integer r1 = r3.serverCode
            java.lang.String r3 = r3.msg
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = " [serverCode="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = " serverMessage=\""
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = "\"]"
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }
}
