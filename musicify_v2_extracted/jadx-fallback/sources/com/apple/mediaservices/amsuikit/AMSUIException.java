package com.apple.mediaservices.amsuikit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u001f\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amsuikit/AMSUIException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getMessage", "()Ljava/lang/String;", "getCause", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AMSUIException extends java.lang.RuntimeException {
    public static final int $stable = 8;
    private final java.lang.Throwable cause;
    private final java.lang.String message;

    public AMSUIException(java.lang.String r2, java.lang.Throwable r3) {
            r1 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.message = r2
            r1.cause = r3
            return
    }

    public /* synthetic */ AMSUIException(java.lang.String r1, java.lang.Throwable r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.AMSUIException copy$default(com.apple.mediaservices.amsuikit.AMSUIException r0, java.lang.String r1, java.lang.Throwable r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.message
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Throwable r2 = r0.cause
        Lc:
            com.apple.mediaservices.amsuikit.AMSUIException r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.Throwable component2() {
            r0 = this;
            java.lang.Throwable r0 = r0.cause
            return r0
    }

    public final com.apple.mediaservices.amsuikit.AMSUIException copy(java.lang.String r1, java.lang.Throwable r2) {
            r0 = this;
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.AMSUIException r0 = new com.apple.mediaservices.amsuikit.AMSUIException
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.AMSUIException
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.AMSUIException r5 = (com.apple.mediaservices.amsuikit.AMSUIException) r5
            java.lang.String r1 = r4.message
            java.lang.String r3 = r5.message
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Throwable r4 = r4.cause
            java.lang.Throwable r5 = r5.cause
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable getCause() {
            r0 = this;
            java.lang.Throwable r0 = r0.cause
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.message
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Throwable r1 = r1.cause
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AMSUIException(message="
            r0.<init>(r1)
            java.lang.String r1 = r2.message
            r0.append(r1)
            java.lang.String r1 = ", cause="
            r0.append(r1)
            java.lang.Throwable r2 = r2.cause
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
