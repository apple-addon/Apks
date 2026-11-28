package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/ViewPoint;", "", "x", "", "y", "<init>", "(DD)V", "getX", "()D", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewPoint {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f51818x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f51819y;

    public ViewPoint(double r1, double r3) {
            r0 = this;
            r0.<init>()
            r0.f51818x = r1
            r0.f51819y = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.webcontainers.ViewPoint copy$default(com.apple.mediaservices.amskit.webcontainers.ViewPoint r0, double r1, double r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            double r1 = r0.f51818x
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lc
            double r3 = r0.f51819y
        Lc:
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = r0.copy(r1, r3)
            return r0
    }

    public final double component1() {
            r2 = this;
            double r0 = r2.f51818x
            return r0
    }

    public final double component2() {
            r2 = this;
            double r0 = r2.f51819y
            return r0
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewPoint copy(double r1, double r3) {
            r0 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = new com.apple.mediaservices.amskit.webcontainers.ViewPoint
            r0.<init>(r1, r3)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.apple.mediaservices.amskit.webcontainers.ViewPoint
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r8 = (com.apple.mediaservices.amskit.webcontainers.ViewPoint) r8
            double r3 = r7.f51818x
            double r5 = r8.f51818x
            int r1 = java.lang.Double.compare(r3, r5)
            if (r1 == 0) goto L17
            return r2
        L17:
            double r3 = r7.f51819y
            double r7 = r8.f51819y
            int r7 = java.lang.Double.compare(r3, r7)
            if (r7 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final double getX() {
            r2 = this;
            double r0 = r2.f51818x
            return r0
    }

    public final double getY() {
            r2 = this;
            double r0 = r2.f51819y
            return r0
    }

    public int hashCode() {
            r3 = this;
            double r0 = r3.f51818x
            int r0 = java.lang.Double.hashCode(r0)
            int r0 = r0 * 31
            double r1 = r3.f51819y
            int r3 = java.lang.Double.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewPoint(x="
            r0.<init>(r1)
            double r1 = r3.f51818x
            r0.append(r1)
            java.lang.String r1 = ", y="
            r0.append(r1)
            double r1 = r3.f51819y
            r0.append(r1)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
