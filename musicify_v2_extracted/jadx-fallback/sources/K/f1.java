package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9673a;

    public /* synthetic */ f1(int r1) {
            r0 = this;
            r0.f9673a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ f1(int r1, U.z r2) {
            r0 = this;
            r1 = 2
            r0.f9673a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            int r13 = r13.f9673a
            switch(r13) {
                case 0: goto Lfa;
                case 1: goto Lf3;
                case 2: goto Lee;
                case 3: goto Le7;
                case 4: goto Le0;
                case 5: goto Lcc;
                case 6: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r13 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r14, r13)
            java.lang.Integer r14 = (java.lang.Integer) r14
            int r13 = r14.intValue()
            z1.m r14 = new z1.m
            r14.<init>(r13)
            return r14
        L16:
            java.lang.String r13 = "<set-?>"
            o5.a r14 = (p295o5.a) r14
            java.lang.String r0 = "_connection"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "SELECT * FROM cached_entity ORDER BY expiration ASC"
            o5.c r14 = r14.J0(r0)
            java.lang.String r0 = "id"
            int r0 = Bi.e.f(r14, r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r1 = "type"
            int r1 = Bi.e.f(r14, r1)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = "urlParamsHash"
            int r2 = Bi.e.f(r14, r2)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r3 = "expiration"
            int r3 = Bi.e.f(r14, r3)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r4 = "data"
            int r4 = Bi.e.f(r14, r4)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r5 = "dataSize"
            int r5 = Bi.e.f(r14, r5)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r6 = "customPath"
            int r6 = Bi.e.f(r14, r6)     // Catch: java.lang.Throwable -> Lc2
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lc2
            r7.<init>()     // Catch: java.lang.Throwable -> Lc2
        L54:
            boolean r8 = r14.H0()     // Catch: java.lang.Throwable -> Lc2
            if (r8 == 0) goto Lc4
            p9.a r8 = new p9.a     // Catch: java.lang.Throwable -> Lc2
            r8.<init>()     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r9 = r14.y0(r0)     // Catch: java.lang.Throwable -> Lc2
            kotlin.jvm.internal.l.g(r9, r13)     // Catch: java.lang.Throwable -> Lc2
            r8.f68159a = r9     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r9 = r14.y0(r1)     // Catch: java.lang.Throwable -> Lc2
            kotlin.jvm.internal.l.g(r9, r13)     // Catch: java.lang.Throwable -> Lc2
            r8.f68160b = r9     // Catch: java.lang.Throwable -> Lc2
            long r9 = r14.n0(r2)     // Catch: java.lang.Throwable -> Lc2
            int r9 = (int) r9     // Catch: java.lang.Throwable -> Lc2
            r8.f68161c = r9     // Catch: java.lang.Throwable -> Lc2
            boolean r9 = r14.N(r3)     // Catch: java.lang.Throwable -> Lc2
            r10 = 0
            if (r9 == 0) goto L82
            r8.f68162d = r10     // Catch: java.lang.Throwable -> Lc2
            goto L8c
        L82:
            long r11 = r14.n0(r3)     // Catch: java.lang.Throwable -> Lc2
            java.lang.Long r9 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> Lc2
            r8.f68162d = r9     // Catch: java.lang.Throwable -> Lc2
        L8c:
            boolean r9 = r14.N(r4)     // Catch: java.lang.Throwable -> Lc2
            if (r9 == 0) goto L95
            r8.f68163e = r10     // Catch: java.lang.Throwable -> Lc2
            goto L9b
        L95:
            java.lang.String r9 = r14.y0(r4)     // Catch: java.lang.Throwable -> Lc2
            r8.f68163e = r9     // Catch: java.lang.Throwable -> Lc2
        L9b:
            boolean r9 = r14.N(r5)     // Catch: java.lang.Throwable -> Lc2
            if (r9 == 0) goto La4
            r8.f68164f = r10     // Catch: java.lang.Throwable -> Lc2
            goto Laf
        La4:
            long r11 = r14.n0(r5)     // Catch: java.lang.Throwable -> Lc2
            int r9 = (int) r11     // Catch: java.lang.Throwable -> Lc2
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> Lc2
            r8.f68164f = r9     // Catch: java.lang.Throwable -> Lc2
        Laf:
            boolean r9 = r14.N(r6)     // Catch: java.lang.Throwable -> Lc2
            if (r9 == 0) goto Lb8
            r8.f68165g = r10     // Catch: java.lang.Throwable -> Lc2
            goto Lbe
        Lb8:
            java.lang.String r9 = r14.y0(r6)     // Catch: java.lang.Throwable -> Lc2
            r8.f68165g = r9     // Catch: java.lang.Throwable -> Lc2
        Lbe:
            r7.add(r8)     // Catch: java.lang.Throwable -> Lc2
            goto L54
        Lc2:
            r13 = move-exception
            goto Lc8
        Lc4:
            r14.close()
            return r7
        Lc8:
            r14.close()
            throw r13
        Lcc:
            J4.x r14 = (J4.C1483x) r14
            java.lang.String r13 = "it"
            kotlin.jvm.internal.l.g(r14, r13)
            long r0 = r14.getCurrentPosition()
            r2 = 30000(0x7530, double:1.4822E-319)
            long r0 = r0 + r2
            r14.seekTo(r0)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Le0:
            gk.g r14 = (gk.g) r14
            kotlin.Unit r13 = com.apple.android.music.common.viewmodel.FamilyViewModel.a(r14)
            return r13
        Le7:
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$OTPResponse r14 = (com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse) r14
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r13 = com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor.L(r14)
            return r13
        Lee:
            W.f0$c r14 = (W.C2640f0.c) r14
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        Lf3:
            gk.g r14 = (gk.g) r14
            kotlin.Unit r13 = com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData.a(r14)
            return r13
        Lfa:
            w1.L r14 = (p447w1.L) r14
            w1.k r13 = p447w1.C6556k.f80141d
            p447w1.H.m(r14, r13)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
