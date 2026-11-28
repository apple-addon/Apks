package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6683a;

    public /* synthetic */ U0(int r1) {
            r0 = this;
            r0.f6683a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f6683a
            switch(r1) {
                case 0: goto L7d;
                case 1: goto L6c;
                case 2: goto L5d;
                case 3: goto L56;
                case 4: goto L4c;
                case 5: goto L45;
                case 6: goto L3e;
                case 7: goto L37;
                case 8: goto L32;
                case 9: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r2, r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r2.intValue()
            K1.e r2 = new K1.e
            r2.<init>(r1)
            return r2
        L16:
            z1.u r2 = (p507z1.C7032u) r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "["
            r1.<init>(r0)
            int r0 = r2.f86411b
            r1.append(r0)
            java.lang.String r0 = ", "
            r1.append(r0)
            int r2 = r2.f86412c
            r0 = 41
            java.lang.String r1 = J3.C1366x.d(r1, r2, r0)
            return r1
        L32:
            w1.L r2 = (p447w1.L) r2
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L37:
            com.apple.mediaservices.amskit.AMSException r2 = (com.apple.mediaservices.amskit.AMSException) r2
            gk.y r1 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt.b(r2)
            return r1
        L3e:
            gk.g r2 = (gk.g) r2
            kotlin.Unit r1 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.a(r2)
            return r1
        L45:
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$StartProvisionResponse r2 = (com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.StartProvisionResponse) r2
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r1 = com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor.u(r2)
            return r1
        L4c:
            X0.c r2 = (X0.c) r2
            java.lang.String r1 = "$this$record"
            kotlin.jvm.internal.l.g(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L56:
            o5.a r2 = (p295o5.a) r2
            kotlin.Unit r1 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.l(r2)
            return r1
        L5d:
            w1.L r2 = (p447w1.L) r2
            P0.n$a r1 = P0.n.f15270a
            r1.getClass()
            P0.f r1 = P0.n.a.f15272b
            p447w1.H.i(r2, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L6c:
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r1 = r2.getSecond()
            Nj.r0 r1 = (Nj.InterfaceC1721r0) r1
            boolean r1 = r1.z()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
        L7d:
            java.lang.Float r2 = (java.lang.Float) r2
            float r1 = r2.floatValue()
            I.o r2 = new I.o
            r2.<init>(r1)
            return r2
    }
}
