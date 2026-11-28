package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U0 implements p308oi.r<V.InterfaceC2530v, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.c0 f44524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.model.LibraryState f44525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.C3282g f44526d;

    public U0(java.util.List r1, Ck.c0 r2, com.apple.android.music.library.model.LibraryState r3, com.apple.android.music.collection.mediaapi.fragment.C3282g r4) {
            r0 = this;
            r0.<init>()
            r0.f44523a = r1
            r0.f44524b = r2
            r0.f44525c = r3
            r0.f44526d = r4
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(V.InterfaceC2530v r11, java.lang.Integer r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r10 = this;
            r0 = r11
            V.v r0 = (V.InterfaceC2530v) r0
            java.lang.Number r12 = (java.lang.Number) r12
            int r11 = r12.intValue()
            r7 = r13
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Number r14 = (java.lang.Number) r14
            int r12 = r14.intValue()
            r13 = r12 & 6
            if (r13 != 0) goto L21
            boolean r13 = r7.O(r0)
            if (r13 == 0) goto L1e
            r13 = 4
            goto L1f
        L1e:
            r13 = 2
        L1f:
            r13 = r13 | r12
            goto L22
        L21:
            r13 = r12
        L22:
            r12 = r12 & 48
            if (r12 != 0) goto L32
            boolean r12 = r7.e(r11)
            if (r12 == 0) goto L2f
            r12 = 32
            goto L31
        L2f:
            r12 = 16
        L31:
            r13 = r13 | r12
        L32:
            r12 = r13 & 147(0x93, float:2.06E-43)
            r14 = 146(0x92, float:2.05E-43)
            r1 = 1
            if (r12 == r14) goto L3b
            r12 = r1
            goto L3c
        L3b:
            r12 = 0
        L3c:
            r14 = r13 & 1
            boolean r12 = r7.s(r14, r12)
            if (r12 == 0) goto L80
            java.util.List r12 = r10.f44523a
            java.lang.Object r11 = r12.get(r11)
            com.apple.android.music.library.model.LibrarySections r11 = (com.apple.android.music.library.model.LibrarySections) r11
            r12 = 1360435903(0x51169abf, float:4.042758E10)
            r7.P(r12)
            int r12 = r11.getTitleResourceId()
            java.lang.String r14 = "library-section-item-"
            java.lang.String r2 = F9.c.a(r12, r14)
            com.apple.android.music.library3.W0 r12 = new com.apple.android.music.library3.W0
            com.apple.android.music.collection.mediaapi.fragment.g r14 = r10.f44526d
            com.apple.android.music.library.model.LibraryState r3 = r10.f44525c
            r12.<init>(r11, r3, r14)
            r11 = -184039099(0xfffffffff507c945, float:-1.7212947E32)
            H0.h r6 = H0.i.c(r11, r1, r12, r7)
            r11 = r13 & 14
            r12 = 1572864(0x180000, float:2.204052E-39)
            r8 = r11 | r12
            r3 = 0
            r9 = 28
            Ck.c0 r1 = r10.f44524b
            r4 = 0
            r5 = 0
            Ck.Y.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7.J()
            goto L83
        L80:
            r7.I()
        L83:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
