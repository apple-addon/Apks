package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6686a;

    public /* synthetic */ W0(int r1) {
            r0 = this;
            r0.f6686a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 1
            int r5 = r5.f6686a
            switch(r5) {
                case 0: goto Ld5;
                case 1: goto Lab;
                case 2: goto L9e;
                case 3: goto L8b;
                case 4: goto L84;
                case 5: goto L7d;
                case 6: goto L76;
                case 7: goto L69;
                case 8: goto L61;
                case 9: goto L46;
                default: goto L6;
            }
        L6:
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r6, r5)
            java.util.List r6 = (java.util.List) r6
            K1.n r5 = new K1.n
            r1 = 0
            java.lang.Object r1 = r6.get(r1)
            L0.u r2 = p507z1.K.f86280e
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            boolean r3 = kotlin.jvm.internal.l.c(r1, r3)
            r4 = 0
            if (r3 == 0) goto L21
        L1f:
            r1 = r4
            goto L2d
        L21:
            if (r1 == 0) goto L1f
            java.lang.Object r2 = r2.f11357b
            oi.l r2 = (p308oi.l) r2
            java.lang.Object r1 = r2.invoke(r1)
            K1.n$a r1 = (K1.n.a) r1
        L2d:
            kotlin.jvm.internal.l.d(r1)
            java.lang.Object r6 = r6.get(r0)
            if (r6 == 0) goto L39
            r4 = r6
            java.lang.Boolean r4 = (java.lang.Boolean) r4
        L39:
            kotlin.jvm.internal.l.d(r4)
            boolean r6 = r4.booleanValue()
            int r0 = r1.f9891a
            r5.<init>(r0, r6)
            return r5
        L46:
            o5.a r6 = (p295o5.a) r6
            java.lang.String r5 = "_connection"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "DELETE FROM cached_recommendation"
            o5.c r5 = r6.J0(r5)
            r5.H0()     // Catch: java.lang.Throwable -> L5c
            r5.close()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L5c:
            r6 = move-exception
            r5.close()
            throw r6
        L61:
            java.lang.Long r6 = (java.lang.Long) r6
            r6.longValue()
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L69:
            V0.M r6 = (V0.M) r6
            java.lang.String r5 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r6, r5)
            r6.P(r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L76:
            gk.z r6 = (gk.z) r6
            kotlin.Unit r5 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.e(r6)
            return r5
        L7d:
            com.apple.mediaservices.amskit.bindings.IdMSStaticBag r6 = (com.apple.mediaservices.amskit.bindings.IdMSStaticBag) r6
            com.apple.mediaservices.amskit.idms.IdMSStaticBag r5 = com.apple.mediaservices.amskit.idms.IdMSBagService.a(r6)
            return r5
        L84:
            o5.a r6 = (p295o5.a) r6
            java.util.List r5 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.f(r6)
            return r5
        L8b:
            com.apple.android.music.common.y r6 = (com.apple.android.music.common.C3569y) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            com.apple.android.music.common.z r5 = r6.f42696a
            if (r5 == 0) goto L9b
            java.lang.String r5 = r5.p()
            goto L9d
        L9b:
            java.lang.String r5 = "null"
        L9d:
            return r5
        L9e:
            O1.h r6 = (O1.h) r6
            long r5 = r6.f14399a
            float r5 = O1.h.c(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            return r5
        Lab:
            dk.a r6 = (p088dk.a) r6
            java.lang.String r5 = "$this$buildClassSerialDescriptor"
            kotlin.jvm.internal.l.g(r6, r5)
            dk.d$i r5 = dk.d.i.f56960a
            java.lang.String r0 = "id"
            fk.g0 r1 = p088dk.h.a(r0, r5)
            r2 = 4
            p088dk.a.b(r6, r0, r1, r2)
            java.lang.String r0 = "name"
            fk.g0 r5 = p088dk.h.a(r0, r5)
            p088dk.a.b(r6, r0, r5, r2)
            dk.d$g r5 = dk.d.g.f56958a
            java.lang.String r0 = "created"
            fk.g0 r5 = p088dk.h.a(r0, r5)
            p088dk.a.b(r6, r0, r5, r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Ld5:
            I.o r6 = (I.C1255o) r6
            float r5 = r6.f6810a
            int r5 = (int) r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            return r5
    }
}
