package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a1 implements p308oi.r<V.InterfaceC2530v, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library2.LibraryViewModel f44562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.C3690i f44563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.C2250o f44564d;

    public a1(java.util.List r1, com.apple.android.music.library2.LibraryViewModel r2, com.apple.android.music.library3.C3690i r3, Sb.C2250o r4) {
            r0 = this;
            r0.<init>()
            r0.f44561a = r1
            r0.f44562b = r2
            r0.f44563c = r3
            r0.f44564d = r4
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(V.InterfaceC2530v r8, java.lang.Integer r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
            r7 = this;
            V.v r8 = (V.InterfaceC2530v) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r1 = r9.intValue()
            r5 = r10
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r9 = r11.intValue()
            r10 = r9 & 6
            if (r10 != 0) goto L20
            boolean r8 = r5.O(r8)
            if (r8 == 0) goto L1d
            r8 = 4
            goto L1e
        L1d:
            r8 = 2
        L1e:
            r8 = r8 | r9
            goto L21
        L20:
            r8 = r9
        L21:
            r9 = r9 & 48
            if (r9 != 0) goto L31
            boolean r9 = r5.e(r1)
            if (r9 == 0) goto L2e
            r9 = 32
            goto L30
        L2e:
            r9 = 16
        L30:
            r8 = r8 | r9
        L31:
            r9 = r8 & 147(0x93, float:2.06E-43)
            r10 = 146(0x92, float:2.05E-43)
            if (r9 == r10) goto L39
            r9 = 1
            goto L3a
        L39:
            r9 = 0
        L3a:
            r10 = r8 & 1
            boolean r9 = r5.s(r10, r9)
            if (r9 == 0) goto L60
            java.util.List r9 = r7.f44561a
            java.lang.Object r9 = r9.get(r1)
            r0 = r9
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r9 = -879974452(0xffffffffcb8ca7cc, float:-1.8435992E7)
            r5.P(r9)
            r6 = r8 & 112(0x70, float:1.57E-43)
            com.apple.android.music.library3.i r3 = r7.f44563c
            Sb.o r4 = r7.f44564d
            com.apple.android.music.library2.LibraryViewModel r2 = r7.f44562b
            com.apple.android.music.library3.C3716v0.k(r0, r1, r2, r3, r4, r5, r6)
            r5.J()
            goto L63
        L60:
            r5.I()
        L63:
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
