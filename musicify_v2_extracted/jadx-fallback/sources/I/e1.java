package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6743a;

    public /* synthetic */ e1(int r1) {
            r0 = this;
            r0.f6743a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f6743a
            switch(r4) {
                case 0: goto Lcd;
                case 1: goto Lbd;
                case 2: goto Lb8;
                case 3: goto L8d;
                case 4: goto L86;
                case 5: goto L77;
                case 6: goto L1b;
                case 7: goto Ld;
                default: goto L5;
            }
        L5:
            w1.L r5 = (p447w1.L) r5
            p447w1.H.f(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Ld:
            V0.M r5 = (V0.M) r5
            java.lang.String r4 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = 0
            r5.v0(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1b:
            dk.a r5 = (p088dk.a) r5
            java.lang.String r4 = "$this$buildSerialDescriptor"
            kotlin.jvm.internal.l.g(r5, r4)
            M.b r4 = new M.b
            r0 = 5
            r4.<init>(r0)
            gk.o r0 = new gk.o
            r0.<init>(r4)
            java.lang.String r4 = "JsonPrimitive"
            r1 = 12
            p088dk.a.b(r5, r4, r0, r1)
            com.apple.android.music.library.fragments.g r4 = new com.apple.android.music.library.fragments.g
            r0 = 2
            r4.<init>(r0)
            gk.o r0 = new gk.o
            r0.<init>(r4)
            java.lang.String r4 = "JsonNull"
            p088dk.a.b(r5, r4, r0, r1)
            L0.m r4 = new L0.m
            r0 = 3
            r4.<init>(r0)
            gk.o r0 = new gk.o
            r0.<init>(r4)
            java.lang.String r4 = "JsonLiteral"
            p088dk.a.b(r5, r4, r0, r1)
            L0.p r4 = new L0.p
            r0 = 5
            r4.<init>(r0)
            gk.o r0 = new gk.o
            r0.<init>(r4)
            java.lang.String r4 = "JsonObject"
            p088dk.a.b(r5, r4, r0, r1)
            Sa.k r4 = new Sa.k
            r0 = 3
            r4.<init>(r0)
            gk.o r0 = new gk.o
            r0.<init>(r4)
            java.lang.String r4 = "JsonArray"
            p088dk.a.b(r5, r4, r0, r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L77:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            int r4 = com.apple.mediaservices.amsuikit.modalbottomsheet.ModalDialogForBottomSheetKt.e(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        L86:
            o5.a r5 = (p295o5.a) r5
            kotlin.Unit r4 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.g(r5)
            return r4
        L8d:
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            o5.c r4 = r5.J0(r4)
            boolean r5 = r4.H0()     // Catch: java.lang.Throwable -> Laa
            r0 = 0
            if (r5 == 0) goto Lac
            long r1 = r4.n0(r0)     // Catch: java.lang.Throwable -> Laa
            int r5 = (int) r1
            if (r5 == 0) goto Lac
            r0 = 1
            goto Lac
        Laa:
            r5 = move-exception
            goto Lb4
        Lac:
            r4.close()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            return r4
        Lb4:
            r4.close()
            throw r5
        Lb8:
            m1.y0$a r5 = (m1.y0.a) r5
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lbd:
            O4.G r5 = (O4.G) r5
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            R4.o r4 = r5.f14633b
            int r4 = r4.f16919e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
        Lcd:
            O1.l r5 = (O1.l) r5
            I.p r4 = new I.p
            long r0 = r5.f14406a
            r5 = 32
            long r2 = r0 >> r5
            int r5 = (int) r2
            float r5 = (float) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            int r0 = (int) r0
            float r0 = (float) r0
            r4.<init>(r5, r0)
            return r4
    }
}
