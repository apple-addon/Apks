package p221k8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity[] f61937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.util.Set<p200j8.A> f61938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<p200j8.A, kotlin.Unit> f61939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N8.q f61940d;

        public a(N8.q r1, java.util.Set r2, p308oi.l r3, com.apple.android.music.mediaapi.models.MediaEntity[] r4) {
                r0 = this;
                r0.<init>()
                r0.f61937a = r4
                r0.f61938b = r2
                r0.f61939c = r3
                r0.f61940d = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
                r10 = this;
                r4 = r11
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r12 = (java.lang.Number) r12
                int r11 = r12.intValue()
                r11 = r11 & 3
                r12 = 2
                if (r11 != r12) goto L1a
                boolean r11 = r4.j()
                if (r11 != 0) goto L15
                goto L1a
            L15:
                r4.I()
                goto L93
            L1a:
                com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r10.f61937a
                if (r11 != 0) goto L20
                goto L93
            L20:
                int r12 = r11.length
                r0 = 0
                r7 = r0
            L23:
                if (r7 >= r12) goto L93
                r0 = r11[r7]
                r1 = r0
                java.lang.String r0 = r1.getTitle()
                r2 = 1842896250(0x6dd85d7a, float:8.370221E27)
                r4.P(r2)
                if (r0 != 0) goto L35
                goto L8d
            L35:
                java.lang.String r1 = r1.getId()
                r2 = -537572669(0xffffffffdff54ac3, float:-3.5350308E19)
                r4.P(r2)
                if (r1 != 0) goto L42
                goto L8a
            L42:
                j8.A r2 = new j8.A
                r2.<init>(r1, r0)
                java.util.Set<j8.A> r3 = r10.f61938b
                boolean r3 = r3.contains(r2)
                r5 = 1355919344(0x50d1aff0, float:2.8143747E10)
                r4.P(r5)
                oi.l<j8.A, kotlin.Unit> r5 = r10.f61939c
                boolean r6 = r4.O(r5)
                boolean r8 = r4.O(r2)
                r6 = r6 | r8
                N8.q r8 = r10.f61940d
                boolean r9 = r4.C(r8)
                r6 = r6 | r9
                boolean r9 = r4.O(r1)
                r6 = r6 | r9
                java.lang.Object r9 = r4.A()
                if (r6 != 0) goto L74
                z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
                if (r9 != r6) goto L7c
            L74:
                k8.C0 r9 = new k8.C0
                r9.<init>(r5, r2, r8, r1)
                r4.t(r9)
            L7c:
                r2 = r9
                oi.a r2 = (p308oi.a) r2
                r4.J()
                r1 = r3
                r3 = 0
                r5 = 0
                r6 = 8
                p221k8.C5230u0.a(r0, r1, r2, r3, r4, r5, r6)
            L8a:
                r4.J()
            L8d:
                r4.J()
                int r7 = r7 + 1
                goto L23
            L93:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
        }
    }

    public static final void a(java.util.Set<p200j8.A> r4, p308oi.l<? super p200j8.A, kotlin.Unit> r5, com.apple.android.music.mediaapi.models.MediaEntity[] r6, p506z0.InterfaceC6988n r7, int r8) {
            java.lang.String r0 = "selectedOptions"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onSelect"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1775963102(0x69db0bde, float:3.310135E25)
            z0.q r7 = r7.i(r0)
            boolean r0 = r7.C(r4)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = 2
        L1a:
            r0 = r0 | r8
            boolean r1 = r7.C(r6)
            if (r1 == 0) goto L24
            r1 = 256(0x100, float:3.59E-43)
            goto L26
        L24:
            r1 = 128(0x80, float:1.8E-43)
        L26:
            r0 = r0 | r1
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L38
            boolean r0 = r7.j()
            if (r0 != 0) goto L34
            goto L38
        L34:
            r7.I()
            goto L5a
        L38:
            z0.E1 r0 = Rb.n.f17014i
            java.lang.Object r0 = r7.y(r0)
            N8.q r0 = (N8.q) r0
            O0.i$a r1 = O0.i.a.f14365a
            java.lang.String r2 = "concert_hub_genre_bottom_sheet_body"
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r1, r2, r7)
            k8.D0$a r2 = new k8.D0$a
            r2.<init>(r0, r4, r5, r6)
            r0 = -2102931080(0xffffffff82a7d178, float:-2.4658674E-37)
            r3 = 1
            H0.h r0 = H0.i.c(r0, r3, r2, r7)
            r2 = 48
            p221k8.C5239x0.a(r1, r0, r7, r2)
        L5a:
            z0.S0 r7 = r7.a0()
            if (r7 == 0) goto L67
            k8.B0 r0 = new k8.B0
            r0.<init>(r4, r5, r6, r8)
            r7.f85921d = r0
        L67:
            return
    }
}
