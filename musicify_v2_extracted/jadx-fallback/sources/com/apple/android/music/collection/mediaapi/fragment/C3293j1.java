package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3293j1 implements p308oi.r<H.InterfaceC1175m, java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.D1<java.lang.Boolean> f39199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39201c;

    public C3293j1(p506z0.InterfaceC7000t0 r1, p506z0.InterfaceC7000t0 r2, p506z0.D1 r3) {
            r0 = this;
            r0.<init>()
            r0.f39199a = r3
            r0.f39200b = r1
            r0.f39201c = r2
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(H.InterfaceC1175m r12, java.lang.String r13, p506z0.InterfaceC6988n r14, java.lang.Integer r15) {
            r11 = this;
            H.m r12 = (H.InterfaceC1175m) r12
            r1 = r13
            java.lang.String r1 = (java.lang.String) r1
            r8 = r14
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            java.lang.Number r15 = (java.lang.Number) r15
            int r13 = r15.intValue()
            java.lang.String r14 = "$this$AnimatedContent"
            kotlin.jvm.internal.l.g(r12, r14)
            if (r1 == 0) goto L79
            int r12 = r1.length()
            if (r12 != 0) goto L1c
            goto L79
        L1c:
            O0.i$a r12 = O0.i.a.f14365a
            r14 = 1065353216(0x3f800000, float:1.0)
            O0.i r12 = S.C2062f1.e(r12, r14)
            float r14 = com.apple.android.music.ui.modal.L.f50721j
            float r15 = com.apple.android.music.ui.modal.L.f50716e
            java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            z0.D1<java.lang.Boolean> r0 = r11.f39199a
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3a
            r0 = r15
            goto L3c
        L3a:
            r0 = 0
            float r0 = (float) r0
        L3c:
            O0.i r0 = S.O0.i(r12, r14, r15, r14, r0)
            z0.t0 r12 = r11.f39200b
            java.lang.Object r12 = r12.getValue()
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L52
            Ub.a r12 = Ub.a.REVEAL
        L50:
            r4 = r12
            goto L55
        L52:
            Ub.a r12 = Ub.a.STATIC
            goto L50
        L55:
            b0.L0 r12 = p378s7.G.b(r8)
            kotlin.Pair r14 = new kotlin.Pair
            java.lang.String r15 = "inline_music_sparkle"
            r14.<init>(r15, r12)
            java.util.Map r6 = p042bi.G.o(r14)
            r12 = r13 & 112(0x70, float:1.57E-43)
            r9 = r12 | 3072(0xc00, float:4.305E-42)
            r5 = 0
            r10 = 416(0x1a0, float:5.83E-43)
            r2 = 5
            r3 = 6
            r7 = 0
            p378s7.G.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            z0.t0 r11 = r11.f39201c
            java.lang.Object r11 = r11.getValue()
            java.lang.String r11 = (java.lang.String) r11
        L79:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
