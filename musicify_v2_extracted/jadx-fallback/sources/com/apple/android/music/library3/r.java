package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.r<V.InterfaceC2530v, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ck.c0 f44763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library3.LibraryComposeContentFragment f44764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Sb.F5 f44765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f44766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f44767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.List f44768g;

    public r(java.util.List r1, Ck.c0 r2, com.apple.android.music.library3.LibraryComposeContentFragment r3, Sb.F5 r4, p308oi.a r5, boolean r6, java.util.List r7) {
            r0 = this;
            r0.<init>()
            r0.f44762a = r1
            r0.f44763b = r2
            r0.f44764c = r3
            r0.f44765d = r4
            r0.f44766e = r5
            r0.f44767f = r6
            r0.f44768g = r7
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(V.InterfaceC2530v r11, java.lang.Integer r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r10 = this;
            r0 = r11
            V.v r0 = (V.InterfaceC2530v) r0
            java.lang.Number r12 = (java.lang.Number) r12
            int r7 = r12.intValue()
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r11 = r14.intValue()
            r12 = r11 & 6
            r14 = 2
            if (r12 != 0) goto L21
            boolean r12 = r13.O(r0)
            if (r12 == 0) goto L1e
            r12 = 4
            goto L1f
        L1e:
            r12 = r14
        L1f:
            r12 = r12 | r11
            goto L22
        L21:
            r12 = r11
        L22:
            r11 = r11 & 48
            if (r11 != 0) goto L32
            boolean r11 = r13.e(r7)
            if (r11 == 0) goto L2f
            r11 = 32
            goto L31
        L2f:
            r11 = 16
        L31:
            r12 = r12 | r11
        L32:
            r11 = r12 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            r9 = 1
            if (r11 == r1) goto L3b
            r11 = r9
            goto L3c
        L3b:
            r11 = 0
        L3c:
            r1 = r12 & 1
            boolean r11 = r13.s(r1, r11)
            if (r11 == 0) goto Lad
            java.util.List r11 = r10.f44762a
            java.lang.Object r11 = r11.get(r7)
            r2 = r11
            com.apple.android.music.mediaapi.models.MediaEntity r2 = (com.apple.android.music.mediaapi.models.MediaEntity) r2
            r11 = -2116801539(0xffffffff81d42bfd, float:-7.793962E-38)
            r13.P(r11)
            int r11 = r2.getContentType()
            java.lang.Long r1 = r2.getPersistentId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "library-pin_item-key-type:"
            r3.<init>(r4)
            r3.append(r11)
            java.lang.String r11 = "-pid:"
            r3.append(r11)
            r3.append(r1)
            java.lang.String r11 = r3.toString()
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = E1.M.f(r13, r3)
            float r14 = (float) r14
            float r3 = r3 / r14
            r14 = 0
            O0.i r14 = S.O0.h(r1, r14, r3, r9)
            com.apple.android.music.library3.v r1 = new com.apple.android.music.library3.v
            Sb.F5 r4 = r10.f44765d
            java.util.List r8 = r10.f44768g
            com.apple.android.music.library3.LibraryComposeContentFragment r3 = r10.f44764c
            oi.a r5 = r10.f44766e
            boolean r6 = r10.f44767f
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r2 = -2098474082(0xffffffff82ebd39e, float:-3.4651609E-37)
            H0.h r6 = H0.i.c(r2, r9, r1, r13)
            r12 = r12 & 14
            r1 = 1572864(0x180000, float:2.204052E-39)
            r8 = r12 | r1
            Ck.c0 r1 = r10.f44763b
            r9 = 24
            r4 = 0
            r5 = 0
            r2 = r11
            r7 = r13
            r3 = r14
            Ck.Y.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r7.J()
            goto Lb1
        Lad:
            r7 = r13
            r7.I()
        Lb1:
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
