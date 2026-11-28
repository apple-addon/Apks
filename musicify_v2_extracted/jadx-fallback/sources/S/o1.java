package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18831b;

    public /* synthetic */ o1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18830a = r2
            r0.f18831b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r5.f18831b
            int r5 = r5.f18830a
            switch(r5) {
                case 0: goto L15f;
                case 1: goto L13f;
                case 2: goto L12d;
                case 3: goto L11e;
                case 4: goto L109;
                case 5: goto Lbc;
                case 6: goto Lb3;
                case 7: goto L72;
                case 8: goto L4b;
                case 9: goto L3c;
                default: goto L9;
            }
        L9:
            w1.L r6 = (p447w1.L) r6
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r5 = r2.invoke()
            r2 = r5
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 != 0) goto L1f
            goto L20
        L1f:
            r5 = 0
        L20:
            java.lang.Float r5 = (java.lang.Float) r5
            if (r5 == 0) goto L29
            float r5 = r5.floatValue()
            goto L2a
        L29:
            r5 = r0
        L2a:
            ui.a r2 = new ui.a
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.<init>(r0, r3)
            w1.k r0 = new w1.k
            r0.<init>(r5, r2, r1)
            p447w1.H.m(r6, r0)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L3c:
            X0.e r6 = (X0.e) r6
            java.lang.String r5 = "$this$record"
            kotlin.jvm.internal.l.g(r6, r5)
            o1.H r2 = (p291o1.H) r2
            p133g1.c.h(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L4b:
            P0.p r6 = (P0.p) r6
            l0.t r2 = (p233l0.C5305t) r2
            b0.U0 r5 = r2.f63370U
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            z0.C0 r5 = r5.f34408t
            r5.setValue(r0)
            b0.U0 r5 = r2.f63370U
            z0.C0 r5 = r5.f34407s
            r5.setValue(r0)
            b0.U0 r5 = r2.f63370U
            java.lang.CharSequence r6 = r6.a()
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.l.e(r6, r1)
            java.lang.String r6 = (java.lang.String) r6
            boolean r1 = r2.f63371V
            p233l0.C5305t.u2(r5, r6, r1)
            return r0
        L72:
            ce.b r6 = (p060ce.C3202b) r6
            com.apple.android.music.player.m0 r2 = (com.apple.android.music.player.C3946m0) r2
            r2.f46989e = r6
            com.apple.android.music.player.m0$a r5 = new com.apple.android.music.player.m0$a
            r5.<init>(r2)
            ce.j r0 = r6.c()
            java.lang.Class<ce.e> r1 = p060ce.C3205e.class
            r0.a(r5, r1)
            r2.f46991g = r5
            com.apple.android.music.player.m0$b r5 = new com.apple.android.music.player.m0$b
            r5.<init>(r2)
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            com.google.android.gms.internal.cast.Z r6 = r6.f37231h
            com.google.android.gms.internal.cast.d0 r0 = r6.f53041i
            if (r0 == 0) goto Lae
            r0.a(r5)
            com.google.android.gms.internal.cast.X r1 = new com.google.android.gms.internal.cast.X
            r1.<init>(r0)
            N4.m r6 = r6.f53038f
            r6.getClass()
            N4.m.b()
            N4.a r6 = N4.m.c()
            r6.f12722f = r1
        Lae:
            r2.f46990f = r5
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lb3:
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl r2 = (com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl) r2
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            com.apple.android.medialibrary.results.l r5 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl.c(r2, r6)
            return r5
        Lbc:
            r9.f r6 = (p359r9.f) r6
            java.lang.String r5 = com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.f38758h
            java.util.Objects.toString(r6)
            com.apple.android.music.mediaapi.models.Error r5 = r6.f74881a
            com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment) r2
            if (r5 == 0) goto Le0
            java.util.Objects.toString(r5)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r5 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
            r5.getClass()
            java.lang.String r5 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
            android.os.Bundle r6 = r2.getArguments()
            kotlin.jvm.internal.l.d(r6)
            p221k8.V.d(r6, r2, r5)
            goto L103
        Le0:
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r5 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
            r5.getClass()
            java.lang.String r5 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
            android.os.Bundle r0 = r2.getArguments()
            kotlin.jvm.internal.l.d(r0)
            java.lang.Long r6 = r6.f74883c
            kotlin.jvm.internal.l.d(r6)
            long r3 = r6.longValue()
            java.lang.String r6 = "collab_new_PID"
            r0.putLong(r6, r3)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            p221k8.V.d(r0, r2, r5)
        L103:
            com.apple.android.music.utils.ExtensionsKt.w(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L109:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            r5 = 64
            java.lang.String r5 = Gj.B.q0(r5, r6)
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            r2.setValue(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L11e:
            O4.s r6 = (O4.C1808s) r6
            java.lang.String r5 = "entry"
            kotlin.jvm.internal.l.g(r6, r5)
            androidx.navigation.fragment.d r5 = new androidx.navigation.fragment.d
            androidx.navigation.fragment.FragmentNavigator r2 = (androidx.navigation.fragment.FragmentNavigator) r2
            r5.<init>(r2, r6)
            return r5
        L12d:
            w1.L r6 = (p447w1.L) r6
            java.lang.String r5 = "$this$semantics"
            kotlin.jvm.internal.l.g(r6, r5)
            p447w1.H.n(r6, r1)
            java.lang.String r2 = (java.lang.String) r2
            p447w1.H.h(r2, r6)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L13f:
            m1.y0$a r6 = (m1.y0.a) r6
            java.lang.String r5 = "$this$layout"
            kotlin.jvm.internal.l.g(r6, r5)
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r5 = r2.iterator()
        L14c:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L15c
            java.lang.Object r2 = r5.next()
            m1.y0 r2 = (p252m1.y0) r2
            r6.h(r2, r1, r1, r0)
            goto L14c
        L15c:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L15f:
            m1.y0$a r6 = (m1.y0.a) r6
            m1.y0 r2 = (p252m1.y0) r2
            m1.y0.a.k(r6, r2, r1, r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
