package com.apple.mediaservices.amsuikit.pageview.webcontainer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B/\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\r\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ8\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b&\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b'\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b(\u0010\u000f¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "", "Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "rect", "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;)V", "LO1/f;", "width", "height", "x", "y", "(FFFFLkotlin/jvm/internal/g;)V", "toViewRect", "()Lcom/apple/mediaservices/amskit/webcontainers/ViewRect;", "component1-D9Ej5fM", "()F", "component1", "component2-D9Ej5fM", "component2", "component3-D9Ej5fM", "component3", "component4-D9Ej5fM", "component4", "copy-a9UjIt4", "(FFFF)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Frame;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "getHeight-D9Ej5fM", "getX-D9Ej5fM", "getY-D9Ej5fM", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class Frame {
    private final float height;
    private final float width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final float f52117x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final float f52118y;

    private Frame(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.height = r2
            r0.f52117x = r3
            r0.f52118y = r4
            return
    }

    public Frame(float r8, float r9, float r10, float r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r7 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L6
            float r8 = (float) r0
        L6:
            r2 = r8
            r8 = r12 & 2
            if (r8 == 0) goto Lc
            float r9 = (float) r0
        Lc:
            r3 = r9
            r8 = r12 & 4
            if (r8 == 0) goto L12
            float r10 = (float) r0
        L12:
            r4 = r10
            r8 = r12 & 8
            if (r8 == 0) goto L18
            float r11 = (float) r0
        L18:
            r5 = r11
            r6 = 0
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ Frame(float r1, float r2, float r3, float r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public Frame(com.apple.mediaservices.amskit.webcontainers.ViewRect r9) {
            r8 = this;
            java.lang.String r0 = "rect"
            kotlin.jvm.internal.l.g(r9, r0)
            com.apple.mediaservices.amskit.webcontainers.ViewSize r0 = r9.getSize()
            double r0 = r0.getWidth()
            float r3 = (float) r0
            com.apple.mediaservices.amskit.webcontainers.ViewSize r0 = r9.getSize()
            double r0 = r0.getHeight()
            float r4 = (float) r0
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r0 = r9.getOrigin()
            double r0 = r0.getX()
            float r5 = (float) r0
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r9 = r9.getOrigin()
            double r0 = r9.getY()
            float r6 = (float) r0
            r7 = 0
            r2 = r8
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    /* JADX INFO: renamed from: copy-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame m394copya9UjIt4$default(com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            float r1 = r0.width
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            float r2 = r0.height
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            float r3 = r0.f52117x
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            float r4 = r0.f52118y
        L18:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r0 = r0.m399copya9UjIt4(r1, r2, r3, r4)
            return r0
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    public final float m395component1D9Ej5fM() {
            r0 = this;
            float r0 = r0.width
            return r0
    }

    /* JADX INFO: renamed from: component2-D9Ej5fM, reason: not valid java name */
    public final float m396component2D9Ej5fM() {
            r0 = this;
            float r0 = r0.height
            return r0
    }

    /* JADX INFO: renamed from: component3-D9Ej5fM, reason: not valid java name */
    public final float m397component3D9Ej5fM() {
            r0 = this;
            float r0 = r0.f52117x
            return r0
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    public final float m398component4D9Ej5fM() {
            r0 = this;
            float r0 = r0.f52118y
            return r0
    }

    /* JADX INFO: renamed from: copy-a9UjIt4, reason: not valid java name */
    public final com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame m399copya9UjIt4(float r7, float r8, float r9, float r10) {
            r6 = this;
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r0 = new com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame
            r5 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L37
        L3:
            boolean r0 = r3 instanceof com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame
            if (r0 != 0) goto L8
            goto L35
        L8:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame r3 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.Frame) r3
            float r0 = r2.width
            float r1 = r3.width
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L15
            goto L35
        L15:
            float r0 = r2.height
            float r1 = r3.height
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L35
        L20:
            float r0 = r2.f52117x
            float r1 = r3.f52117x
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L2b
            goto L35
        L2b:
            float r2 = r2.f52118y
            float r3 = r3.f52118y
            boolean r2 = O1.f.e(r2, r3)
            if (r2 != 0) goto L37
        L35:
            r2 = 0
            return r2
        L37:
            r2 = 1
            return r2
    }

    /* JADX INFO: renamed from: getHeight-D9Ej5fM, reason: not valid java name */
    public final float m400getHeightD9Ej5fM() {
            r0 = this;
            float r0 = r0.height
            return r0
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m401getWidthD9Ej5fM() {
            r0 = this;
            float r0 = r0.width
            return r0
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public final float m402getXD9Ej5fM() {
            r0 = this;
            float r0 = r0.f52117x
            return r0
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public final float m403getYD9Ej5fM() {
            r0 = this;
            float r0 = r0.f52118y
            return r0
    }

    public int hashCode() {
            r3 = this;
            float r0 = r3.width
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.height
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f52117x
            int r0 = F9.g.b(r2, r0, r1)
            float r3 = r3.f52118y
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Frame(width="
            r0.<init>(r1)
            float r1 = r3.width
            java.lang.String r2 = ", height="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.height
            java.lang.String r2 = ", x="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f52117x
            java.lang.String r2 = ", y="
            J3.C1358q.e(r1, r2, r0)
            float r3 = r3.f52118y
            java.lang.String r3 = O1.f.g(r3)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final com.apple.mediaservices.amskit.webcontainers.ViewRect toViewRect() {
            r7 = this;
            com.apple.mediaservices.amskit.webcontainers.ViewRect r0 = new com.apple.mediaservices.amskit.webcontainers.ViewRect
            com.apple.mediaservices.amskit.webcontainers.ViewPoint r1 = new com.apple.mediaservices.amskit.webcontainers.ViewPoint
            float r2 = r7.f52117x
            double r2 = (double) r2
            float r4 = r7.f52118y
            double r4 = (double) r4
            r1.<init>(r2, r4)
            com.apple.mediaservices.amskit.webcontainers.ViewSize r2 = new com.apple.mediaservices.amskit.webcontainers.ViewSize
            float r3 = r7.width
            double r3 = (double) r3
            float r7 = r7.height
            double r5 = (double) r7
            r2.<init>(r3, r5)
            r0.<init>(r1, r2)
            return r0
    }
}
