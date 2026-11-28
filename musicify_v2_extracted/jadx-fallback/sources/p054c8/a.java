package p054c8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a extends com.airbnb.epoxy.AbstractC3245w<com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> implements com.airbnb.epoxy.N<com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public java.lang.String f36608H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f36609L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public int f36610M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f36611Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public float f36612T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f36613U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public com.airbnb.epoxy.Carousel.b f36614V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public java.util.ArrayList f36615W;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.BitSet f36616k;
    public com.airbnb.epoxy.b0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public com.airbnb.epoxy.g0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> f36617x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.airbnb.epoxy.i0<p054c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> f36618y;

    public a() {
            r2 = this;
            r2.<init>()
            java.util.BitSet r0 = new java.util.BitSet
            r1 = 11
            r0.<init>(r1)
            r2.f36616k = r0
            r0 = 0
            r2.f36608H = r0
            r1 = 0
            r2.f36609L = r1
            r2.f36610M = r1
            r1 = 0
            r2.f36612T = r1
            r1 = -1
            r2.f36613U = r1
            r2.f36614V = r0
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void A(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2) {
            r1 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            com.airbnb.epoxy.g0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r0 = r1.f36617x
            if (r0 == 0) goto L9
            r0.d(r1, r2)
        L9:
            r2.z0()
            return
    }

    public final void C(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r4) {
            r3 = this;
            java.util.BitSet r0 = r3.f36616k
            r1 = 7
            boolean r1 = r0.get(r1)
            r2 = 0
            if (r1 == 0) goto Le
            r4.setPaddingRes(r2)
            goto L2f
        Le:
            r1 = 8
            boolean r1 = r0.get(r1)
            if (r1 == 0) goto L1c
            int r1 = r3.f36613U
            r4.setPaddingDp(r1)
            goto L2f
        L1c:
            r1 = 9
            boolean r1 = r0.get(r1)
            if (r1 == 0) goto L2a
            com.airbnb.epoxy.Carousel$b r1 = r3.f36614V
            r4.setPadding(r1)
            goto L2f
        L2a:
            int r1 = r3.f36613U
            r4.setPaddingDp(r1)
        L2f:
            int r1 = r3.f36610M
            r4.setPeek(r1)
            r4.setHasFixedSize(r2)
            r1 = 5
            boolean r1 = r0.get(r1)
            if (r1 == 0) goto L44
            float r1 = r3.f36612T
            r4.setNumViewsToShowOnScreen(r1)
            goto L54
        L44:
            r1 = 6
            boolean r1 = r0.get(r1)
            if (r1 == 0) goto L4f
            r4.setInitialPrefetchItemCount(r2)
            goto L54
        L4f:
            float r1 = r3.f36612T
            r4.setNumViewsToShowOnScreen(r1)
        L54:
            java.lang.String r1 = r3.f36608H
            r4.setImpressionId(r1)
            int r1 = r3.f36609L
            r4.setArtworkBGColor(r1)
            java.util.ArrayList r1 = r3.f36615W
            r4.setModels(r1)
            r1 = 3
            boolean r0 = r0.get(r1)
            if (r0 == 0) goto L70
            int r3 = r3.f36611Q
            r4.setCarouselSpanCount(r3)
            return
        L70:
            r3 = 1
            r4.setCarouselSpanCount(r3)
            return
    }

    public final p054c8.a D(int r3) {
            r2 = this;
            java.util.BitSet r0 = r2.f36616k
            r1 = 3
            r0.set(r1)
            r2.t()
            r2.f36611Q = r3
            return r2
    }

    public final p054c8.a E(java.lang.String r1) {
            r0 = this;
            r0.t()
            r0.f36608H = r1
            return r0
    }

    public final p054c8.a F(java.util.ArrayList r3) {
            r2 = this;
            java.util.BitSet r0 = r2.f36616k
            r1 = 10
            r0.set(r1)
            r2.t()
            r2.f36615W = r3
            return r2
    }

    public final p054c8.a G(float r3) {
            r2 = this;
            java.util.BitSet r0 = r2.f36616k
            r1 = 5
            r0.set(r1)
            r1 = 6
            r0.clear(r1)
            r2.t()
            r2.f36612T = r3
            return r2
    }

    public final p054c8.a H(com.airbnb.epoxy.b0 r1) {
            r0 = this;
            r0.t()
            r0.l = r1
            return r0
    }

    public final p054c8.a I(com.airbnb.epoxy.g0 r1) {
            r0 = this;
            r0.t()
            r0.f36617x = r1
            return r0
    }

    public final p054c8.a J(com.airbnb.epoxy.i0 r1) {
            r0 = this;
            r0.t()
            r0.f36618y = r1
            return r0
    }

    public final void K(com.airbnb.epoxy.Carousel.b r3) {
            r2 = this;
            java.util.BitSet r0 = r2.f36616k
            r1 = 9
            r0.set(r1)
            r1 = 7
            r0.clear(r1)
            r1 = 8
            r0.clear(r1)
            r0 = -1
            r2.f36613U = r0
            r2.t()
            r2.f36614V = r3
            return
    }

    public final p054c8.a L(int r1) {
            r0 = this;
            r0.t()
            r0.f36610M = r1
            return r0
    }

    @Override // com.airbnb.epoxy.N
    public final void b(int r2, java.lang.Object r3) {
            r1 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r3
            com.airbnb.epoxy.b0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r0 = r1.l
            if (r0 == 0) goto L9
            r0.onModelBound(r1, r3, r2)
        L9:
            java.lang.String r3 = "The model was changed during the bind call."
            r1.B(r2, r3)
            return
    }

    @Override // com.airbnb.epoxy.N
    public final void c(int r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r2
            java.lang.String r2 = "The model was changed between being added to the controller and being bound."
            r0.B(r1, r2)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void d(com.airbnb.epoxy.r r1) {
            r0 = this;
            r1.addInternal(r0)
            r0.e(r1)
            java.util.BitSet r0 = r0.f36616k
            r1 = 10
            boolean r0 = r0.get(r1)
            if (r0 == 0) goto L11
            return
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "A value is required for setModels"
            r0.<init>(r1)
            throw r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L5
            goto La8
        L5:
            boolean r1 = r5 instanceof p054c8.a
            r2 = 0
            if (r1 != 0) goto Lc
            goto La7
        Lc:
            boolean r1 = super.equals(r5)
            if (r1 != 0) goto L14
            goto La7
        L14:
            c8.a r5 = (p054c8.a) r5
            com.airbnb.epoxy.b0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.l
            if (r1 != 0) goto L1c
            r1 = r0
            goto L1d
        L1c:
            r1 = r2
        L1d:
            com.airbnb.epoxy.b0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r3 = r5.l
            if (r3 != 0) goto L23
            r3 = r0
            goto L24
        L23:
            r3 = r2
        L24:
            if (r1 == r3) goto L28
            goto La7
        L28:
            com.airbnb.epoxy.g0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.f36617x
            if (r1 != 0) goto L2e
            r1 = r0
            goto L2f
        L2e:
            r1 = r2
        L2f:
            com.airbnb.epoxy.g0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r3 = r5.f36617x
            if (r3 != 0) goto L35
            r3 = r0
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 == r3) goto L3a
            goto La7
        L3a:
            com.airbnb.epoxy.i0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.f36618y
            if (r1 != 0) goto L40
            r1 = r0
            goto L41
        L40:
            r1 = r2
        L41:
            com.airbnb.epoxy.i0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r3 = r5.f36618y
            if (r3 != 0) goto L47
            r3 = r0
            goto L48
        L47:
            r3 = r2
        L48:
            if (r1 == r3) goto L4c
            goto La7
        L4c:
            java.lang.String r1 = r4.f36608H
            if (r1 != 0) goto L52
            r1 = r0
            goto L53
        L52:
            r1 = r2
        L53:
            java.lang.String r3 = r5.f36608H
            if (r3 != 0) goto L59
            r3 = r0
            goto L5a
        L59:
            r3 = r2
        L5a:
            if (r1 == r3) goto L5d
            goto La7
        L5d:
            int r1 = r4.f36609L
            int r3 = r5.f36609L
            if (r1 == r3) goto L64
            goto La7
        L64:
            int r1 = r4.f36610M
            int r3 = r5.f36610M
            if (r1 == r3) goto L6b
            goto La7
        L6b:
            int r1 = r4.f36611Q
            int r3 = r5.f36611Q
            if (r1 == r3) goto L72
            goto La7
        L72:
            float r1 = r5.f36612T
            float r3 = r4.f36612T
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L7d
            goto La7
        L7d:
            int r1 = r4.f36613U
            int r3 = r5.f36613U
            if (r1 == r3) goto L84
            goto La7
        L84:
            com.airbnb.epoxy.Carousel$b r1 = r4.f36614V
            if (r1 == 0) goto L91
            com.airbnb.epoxy.Carousel$b r3 = r5.f36614V
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L96
            goto La7
        L91:
            com.airbnb.epoxy.Carousel$b r1 = r5.f36614V
            if (r1 == 0) goto L96
            goto La7
        L96:
            java.util.ArrayList r4 = r4.f36615W
            if (r4 == 0) goto La3
            java.util.ArrayList r5 = r5.f36615W
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto La8
            goto La7
        La3:
            java.util.ArrayList r4 = r5.f36615W
            if (r4 == 0) goto La8
        La7:
            return r2
        La8:
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void h(com.airbnb.epoxy.AbstractC3245w r8, java.lang.Object r9) {
            r7 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r9 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r9
            boolean r0 = r8 instanceof p054c8.a
            if (r0 != 0) goto La
            r7.C(r9)
            return
        La:
            c8.a r8 = (p054c8.a) r8
            java.util.BitSet r0 = r7.f36616k
            r1 = 7
            boolean r2 = r0.get(r1)
            java.util.BitSet r3 = r8.f36616k
            if (r2 == 0) goto L18
            goto L66
        L18:
            r2 = 8
            boolean r4 = r0.get(r2)
            if (r4 == 0) goto L2a
            int r1 = r7.f36613U
            int r2 = r8.f36613U
            if (r1 == r2) goto L66
            r9.setPaddingDp(r1)
            goto L66
        L2a:
            r4 = 9
            boolean r5 = r0.get(r4)
            if (r5 == 0) goto L4f
            boolean r1 = r3.get(r4)
            if (r1 == 0) goto L49
            com.airbnb.epoxy.Carousel$b r1 = r7.f36614V
            if (r1 == 0) goto L45
            com.airbnb.epoxy.Carousel$b r2 = r8.f36614V
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L66
            goto L49
        L45:
            com.airbnb.epoxy.Carousel$b r1 = r8.f36614V
            if (r1 == 0) goto L66
        L49:
            com.airbnb.epoxy.Carousel$b r1 = r7.f36614V
            r9.setPadding(r1)
            goto L66
        L4f:
            boolean r1 = r3.get(r1)
            if (r1 != 0) goto L61
            boolean r1 = r3.get(r2)
            if (r1 != 0) goto L61
            boolean r1 = r3.get(r4)
            if (r1 == 0) goto L66
        L61:
            int r1 = r7.f36613U
            r9.setPaddingDp(r1)
        L66:
            int r1 = r7.f36610M
            int r2 = r8.f36610M
            if (r1 == r2) goto L6f
            r9.setPeek(r1)
        L6f:
            r1 = 5
            boolean r2 = r0.get(r1)
            if (r2 == 0) goto L86
            float r1 = r8.f36612T
            float r2 = r7.f36612T
            int r1 = java.lang.Float.compare(r1, r2)
            if (r1 == 0) goto L9f
            float r1 = r7.f36612T
            r9.setNumViewsToShowOnScreen(r1)
            goto L9f
        L86:
            r2 = 6
            boolean r4 = r0.get(r2)
            if (r4 == 0) goto L8e
            goto L9f
        L8e:
            boolean r1 = r3.get(r1)
            if (r1 != 0) goto L9a
            boolean r1 = r3.get(r2)
            if (r1 == 0) goto L9f
        L9a:
            float r1 = r7.f36612T
            r9.setNumViewsToShowOnScreen(r1)
        L9f:
            java.lang.String r1 = r7.f36608H
            r2 = 0
            r4 = 1
            if (r1 != 0) goto La7
            r5 = r4
            goto La8
        La7:
            r5 = r2
        La8:
            java.lang.String r6 = r8.f36608H
            if (r6 != 0) goto Lad
            r2 = r4
        Lad:
            if (r5 == r2) goto Lb2
            r9.setImpressionId(r1)
        Lb2:
            int r1 = r7.f36609L
            int r2 = r8.f36609L
            if (r1 == r2) goto Lbb
            r9.setArtworkBGColor(r1)
        Lbb:
            java.util.ArrayList r1 = r7.f36615W
            if (r1 == 0) goto Lc8
            java.util.ArrayList r2 = r8.f36615W
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ld1
            goto Lcc
        Lc8:
            java.util.ArrayList r1 = r8.f36615W
            if (r1 == 0) goto Ld1
        Lcc:
            java.util.ArrayList r1 = r7.f36615W
            r9.setModels(r1)
        Ld1:
            r1 = 3
            boolean r0 = r0.get(r1)
            if (r0 == 0) goto Le2
            int r7 = r7.f36611Q
            int r8 = r8.f36611Q
            if (r7 == r8) goto Leb
            r9.setCarouselSpanCount(r7)
            return
        Le2:
            boolean r7 = r3.get(r1)
            if (r7 == 0) goto Leb
            r9.setCarouselSpanCount(r4)
        Leb:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int hashCode() {
            r4 = this;
            int r0 = super.hashCode()
            int r0 = r0 * 31
            com.airbnb.epoxy.b0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.l
            r2 = 1
            r3 = 0
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r3
        Lf:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.g0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.f36617x
            if (r1 == 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r3
        L19:
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.i0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r1 = r4.f36618y
            if (r1 == 0) goto L22
            r1 = r2
            goto L23
        L22:
            r1 = r3
        L23:
            int r0 = r0 + r1
            int r0 = r0 * 961
            java.lang.String r1 = r4.f36608H
            if (r1 == 0) goto L2b
            goto L2c
        L2b:
            r2 = r3
        L2c:
            int r0 = r0 + r2
            int r0 = r0 * 31
            int r1 = r4.f36609L
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f36610M
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r4.f36611Q
            int r0 = r0 + r1
            int r0 = r0 * 961
            float r1 = r4.f36612T
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 == 0) goto L4a
            int r1 = java.lang.Float.floatToIntBits(r1)
            goto L4b
        L4a:
            r1 = r3
        L4b:
            int r0 = r0 + r1
            int r0 = r0 * 29791
            int r1 = r4.f36613U
            int r0 = r0 + r1
            int r0 = r0 * 31
            com.airbnb.epoxy.Carousel$b r1 = r4.f36614V
            if (r1 == 0) goto L5c
            int r1 = r1.hashCode()
            goto L5d
        L5c:
            r1 = r3
        L5d:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.util.ArrayList r4 = r4.f36615W
            if (r4 == 0) goto L68
            int r3 = r4.hashCode()
        L68:
            int r0 = r0 + r3
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void i(com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1) {
            r0 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r1 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r1
            r0.C(r1)
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final android.view.View k(android.view.ViewGroup r3) {
            r2 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r2 = new com.apple.android.music.common.recyclerview.AbsolutePeekCarousel
            android.content.Context r3 = r3.getContext()
            r2.<init>(r3)
            android.view.ViewGroup$MarginLayoutParams r3 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -1
            r1 = -2
            r3.<init>(r0, r1)
            r2.setLayoutParams(r3)
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int l() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Layout resources are unsupported for views created programmatically."
            r1.<init>(r0)
            throw r1
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int m(int r1, int r2, int r3) {
            r0 = this;
            return r1
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final int n() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final com.airbnb.epoxy.AbstractC3245w<com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> o(long r1) {
            r0 = this;
            super.o(r1)
            return r0
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AbsolutePeekCarouselModel_{impressionId_String="
            r0.<init>(r1)
            java.lang.String r1 = r2.f36608H
            r0.append(r1)
            java.lang.String r1 = ", artworkBGColor_Int="
            r0.append(r1)
            int r1 = r2.f36609L
            r0.append(r1)
            java.lang.String r1 = ", peek_Int="
            r0.append(r1)
            int r1 = r2.f36610M
            r0.append(r1)
            java.lang.String r1 = ", carouselSpanCount_Int="
            r0.append(r1)
            int r1 = r2.f36611Q
            r0.append(r1)
            java.lang.String r1 = ", hasFixedSize_Boolean=false, numViewsToShowOnScreen_Float="
            r0.append(r1)
            float r1 = r2.f36612T
            r0.append(r1)
            java.lang.String r1 = ", initialPrefetchItemCount_Int=0, paddingRes_Int=0, paddingDp_Int="
            r0.append(r1)
            int r1 = r2.f36613U
            r0.append(r1)
            java.lang.String r1 = ", padding_Padding="
            r0.append(r1)
            com.airbnb.epoxy.Carousel$b r1 = r2.f36614V
            r0.append(r1)
            java.lang.String r1 = ", models_List="
            r0.append(r1)
            java.util.ArrayList r1 = r2.f36615W
            r0.append(r1)
            java.lang.String r1 = "}"
            r0.append(r1)
            java.lang.String r2 = super.toString()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final /* bridge */ /* synthetic */ void w(float r1, float r2, int r3, int r4, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r5) {
            r0 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r5 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r5
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final void x(int r2, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3) {
            r1 = this;
            com.apple.android.music.common.recyclerview.AbsolutePeekCarousel r3 = (com.apple.android.music.common.recyclerview.AbsolutePeekCarousel) r3
            com.airbnb.epoxy.i0<c8.a, com.apple.android.music.common.recyclerview.AbsolutePeekCarousel> r0 = r1.f36618y
            if (r0 == 0) goto L9
            r0.g(r1, r3, r2)
        L9:
            return
    }

    @Override // com.airbnb.epoxy.AbstractC3245w
    public final boolean y() {
            r0 = this;
            r0 = 1
            return r0
    }
}
