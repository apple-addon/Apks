package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4087a0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f50842b;

    public /* synthetic */ C4087a0(com.apple.android.music.ui.modal.C4091c0 r1, int r2) {
            r0 = this;
            r2 = 0
            r0.f50841a = r2
            r0.<init>()
            r0.f50842b = r1
            return
    }

    public /* synthetic */ C4087a0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f50841a = r2
            r0.f50842b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r18, java.lang.Object r19) {
            r17 = this;
            r0 = r17
            int r1 = r0.f50841a
            switch(r1) {
                case 0: goto Lac;
                case 1: goto L9b;
                default: goto L7;
            }
        L7:
            r1 = r18
            java.util.Set r1 = (java.util.Set) r1
            r2 = r19
            M0.g r2 = (M0.g) r2
            boolean r2 = r1 instanceof B0.e
            r3 = 4
            if (r2 == 0) goto L66
            r2 = r1
            B0.e r2 = (B0.e) r2
            F.X<T> r2 = r2.f764a
            java.lang.Object[] r4 = r2.f3555b
            long[] r2 = r2.f3554a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L98
            r6 = 0
            r7 = r6
        L24:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L61
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L3e:
            if (r12 >= r10) goto L5f
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L5b
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            boolean r14 = r13 instanceof M0.x
            if (r14 == 0) goto L91
            M0.x r13 = (M0.x) r13
            boolean r13 = r13.h(r3)
            if (r13 == 0) goto L5b
            goto L91
        L5b:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3e
        L5f:
            if (r10 != r11) goto L98
        L61:
            if (r7 == r5) goto L98
            int r7 = r7 + 1
            goto L24
        L66:
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r4 = r2 instanceof java.util.Collection
            if (r4 == 0) goto L77
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L77
            goto L98
        L77:
            java.util.Iterator r2 = r2.iterator()
        L7b:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L98
            java.lang.Object r4 = r2.next()
            boolean r5 = r4 instanceof M0.x
            if (r5 == 0) goto L91
            M0.x r4 = (M0.x) r4
            boolean r4 = r4.h(r3)
            if (r4 == 0) goto L7b
        L91:
            java.lang.Object r0 = r0.f50842b
            Pj.c r0 = (Pj.c) r0
            r0.e(r1)
        L98:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L9b:
            r1 = r18
            kotlin.Pair r1 = (kotlin.Pair) r1
            r2 = r19
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r0 = r0.f50842b
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = (com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec) r0
            com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec r0 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitNavigationBarKt.a(r0, r1, r2)
            return r0
        Lac:
            r1 = r18
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r19
            java.lang.Integer r2 = (java.lang.Integer) r2
            r2.getClass()
            r2 = 1
            int r2 = com.apple.android.music.library3.librarypin.o.m(r2)
            java.lang.Object r0 = r0.f50842b
            com.apple.android.music.ui.modal.c0 r0 = (com.apple.android.music.ui.modal.C4091c0) r0
            com.apple.android.music.ui.modal.C4089b0.b(r0, r1, r2)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
