package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2202b;

    public /* synthetic */ C(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2201a = r2
            r0.f2202b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r4.f2202b
            int r4 = r4.f2201a
            switch(r4) {
                case 0: goto Lcb;
                case 1: goto L89;
                case 2: goto L81;
                case 3: goto L74;
                case 4: goto L59;
                case 5: goto L4b;
                case 6: goto L3f;
                case 7: goto L30;
                default: goto L9;
            }
        L9:
            x0.v r2 = (p466x0.C6752v) r2
            z0.C0 r4 = r2.l
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L2f
            z0.z0 r4 = r2.f82718j
            float r4 = r4.a()
            boolean r0 = java.lang.Float.isNaN(r4)
            z0.C0 r1 = r2.f82715g
            if (r0 != 0) goto L2b
            java.lang.Object r0 = r1.getValue()
            r1 = 0
            java.lang.Object r4 = r2.c(r4, r1, r0)
            goto L2f
        L2b:
            java.lang.Object r4 = r1.getValue()
        L2f:
            return r4
        L30:
            fk.b0 r2 = (fk.C4958b0) r2
            fk.C<?> r4 = r2.f58298b
            if (r4 == 0) goto L3c
            bk.c[] r4 = r4.childSerializers()
            if (r4 != 0) goto L3e
        L3c:
            bk.c<?>[] r4 = fk.C4960c0.f58308a
        L3e:
            return r4
        L3f:
            com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment r2 = (com.apple.android.music.social.fragments.onboarding.FollowFriendsStepFragment) r2
            O4.w r4 = E1.M.g(r2)
            r4.f()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L4b:
            int r4 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.f49362b
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment r2 = (com.apple.android.music.settings2.fragment.DownloadedMusicFragment) r2
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r4 = r2.s1()
            r4.setEditMode(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L59:
            com.apple.android.music.library2.J$a r4 = com.apple.android.music.library2.J.f44065t
            boolean r4 = A.b.g()
            if (r4 == 0) goto L71
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.j()
            if (r4 == 0) goto L71
            com.apple.android.music.library2.J r2 = (com.apple.android.music.library2.J) r2
            r2.B0()
        L71:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L74:
            java.lang.String r4 = "uriPattern"
            java.lang.String r2 = (java.lang.String) r2
            kotlin.jvm.internal.l.g(r2, r4)
            O4.E r4 = new O4.E
            r4.<init>(r2, r0, r0)
            return r4
        L81:
            Ck.E r2 = (Ck.E) r2
            r2.invoke()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L89:
            z0.T r4 = K.E0.f9438a
            K.c r2 = (K.AbstractC1526c) r2
            java.lang.Object r4 = p291o1.C5567i.a(r2, r4)
            K.B0 r4 = (K.B0) r4
            boolean r1 = r4 instanceof K.I0
            if (r1 != 0) goto La8
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: "
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            R.d.a(r1)
        La8:
            K.I0 r1 = r2.f9591a0
            K.I0 r4 = (K.I0) r4
            r2.f9591a0 = r4
            if (r1 == 0) goto Lc8
            boolean r4 = kotlin.jvm.internal.l.c(r4, r1)
            if (r4 != 0) goto Lc8
            o1.j r4 = r2.f9593c0
            if (r4 != 0) goto Lbe
            boolean r1 = r2.f9600j0
            if (r1 != 0) goto Lc8
        Lbe:
            if (r4 == 0) goto Lc3
            r2.s2(r4)
        Lc3:
            r2.f9593c0 = r0
            r2.B2()
        Lc8:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lcb:
            Ck.K r2 = (Ck.K) r2
            z0.C0 r4 = r2.f2228k
            java.lang.Object r4 = r4.getValue()
            if (r4 == 0) goto Ld6
            goto Ld7
        Ld6:
            r1 = 0
        Ld7:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
    }
}
