package com.apple.mediaservices.amskit.purchase.google;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/google/PurchaseToken;", "", "value", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "equals", "", "other", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p287ni.b
public final class PurchaseToken {
    private final java.lang.String value;

    private /* synthetic */ PurchaseToken(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ com.apple.mediaservices.amskit.purchase.google.PurchaseToken m335boximpl(java.lang.String r1) {
            com.apple.mediaservices.amskit.purchase.google.PurchaseToken r0 = new com.apple.mediaservices.amskit.purchase.google.PurchaseToken
            r0.<init>(r1)
            return r0
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static java.lang.String m336constructorimpl(java.lang.String r1) {
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            return r1
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m337equalsimpl(java.lang.String r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof com.apple.mediaservices.amskit.purchase.google.PurchaseToken
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.apple.mediaservices.amskit.purchase.google.PurchaseToken r3 = (com.apple.mediaservices.amskit.purchase.google.PurchaseToken) r3
            java.lang.String r3 = r3.m341unboximpl()
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m338equalsimpl0(java.lang.String r0, java.lang.String r1) {
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            return r0
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m339hashCodeimpl(java.lang.String r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static java.lang.String m340toStringimpl(java.lang.String r2) {
            java.lang.String r0 = "PurchaseToken(value="
            r1 = 41
            java.lang.String r2 = J3.J.c(r1, r0, r2)
            return r2
    }

    public boolean equals(java.lang.Object r1) {
            r0 = this;
            java.lang.String r0 = r0.value
            boolean r0 = m337equalsimpl(r0, r1)
            return r0
    }

    public final java.lang.String getValue() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.value
            int r0 = m339hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.value
            java.lang.String r0 = m340toStringimpl(r0)
            return r0
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ java.lang.String m341unboximpl() {
            r0 = this;
            java.lang.String r0 = r0.value
            return r0
    }
}
