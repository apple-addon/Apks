package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f22121b;

    public /* synthetic */ V(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f22120a = r2
            r0.f22121b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            r0 = 0
            java.lang.Object r1 = r4.f22121b
            int r4 = r4.f22120a
            switch(r4) {
                case 0: goto L170;
                case 1: goto L159;
                case 2: goto L10e;
                case 3: goto L100;
                case 4: goto Lb7;
                case 5: goto Lad;
                case 6: goto L8a;
                case 7: goto L1f;
                default: goto L8;
            }
        L8:
            V0.M r5 = (V0.M) r5
            java.lang.String r4 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r5, r4)
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r4 = r1.invoke()
            t7.b r4 = (p397t7.b) r4
            float r4 = r4.f76110a
            r5.F(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L1f:
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            int r4 = com.apple.android.music.profiles2.ArtistFragment.f47871f
            java.lang.String r4 = "it"
            kotlin.jvm.internal.l.g(r5, r4)
            com.apple.android.music.profiles2.ArtistFragment r1 = (com.apple.android.music.profiles2.ArtistFragment) r1
            boolean r4 = r1.isFragmentFinishing()
            if (r4 == 0) goto L31
            goto L81
        L31:
            androidx.fragment.app.t r4 = r1.getActivity()
            if (r4 != 0) goto L38
            goto L81
        L38:
            com.apple.android.music.profiles2.ArtistViewModel r2 = r1.y1()
            com.apple.android.music.profiles2.c r2 = r2.toggleArtistFavorite()
            com.apple.android.music.profiles2.c$b r3 = com.apple.android.music.profiles2.c.b.f47948a
            boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
            if (r3 == 0) goto L61
            boolean r0 = A.b.g()
            if (r0 == 0) goto L5d
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L5d
            com.apple.android.music.common.r.u0(r4)
            goto L81
        L5d:
            r1.showContextualUpsell(r5)
            goto L81
        L61:
            com.apple.android.music.profiles2.c$c r1 = com.apple.android.music.profiles2.c.C0558c.f47949a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L6d
            com.apple.android.music.metrics.b.A(r4, r5, r0)
            goto L81
        L6d:
            com.apple.android.music.profiles2.c$d r1 = com.apple.android.music.profiles2.c.d.f47950a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 == 0) goto L79
            com.apple.android.music.metrics.b.S(r4, r5, r0)
            goto L81
        L79:
            com.apple.android.music.profiles2.c$a r4 = com.apple.android.music.profiles2.c.a.f47947a
            boolean r4 = kotlin.jvm.internal.l.c(r2, r4)
            if (r4 == 0) goto L84
        L81:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L84:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L8a:
            Oa.d r5 = (Oa.d) r5
            java.lang.String r4 = "selectedSort"
            kotlin.jvm.internal.l.g(r5, r4)
            int r4 = r5.getPosition()
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r1
            r1.y1(r4)
            androidx.fragment.app.t r4 = r1.getActivity()
            if (r4 == 0) goto La7
            androidx.fragment.app.t r4 = r1.getActivity()
            r4.invalidateOptionsMenu()
        La7:
            r1.x1()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lad:
            java.lang.Integer r5 = (java.lang.Integer) r5
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r1.S()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb7:
            r9.j r5 = (p359r9.j) r5
            java.lang.String r4 = com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.f39027h
            java.util.Objects.toString(r5)
            java.lang.String r4 = r5.f74890b
            com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment) r1
            if (r4 == 0) goto Lfa
            int r4 = r4.length()
            if (r4 <= 0) goto Lfa
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r4 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion
            r4.getClass()
            java.lang.String r4 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getKEY_UPSELL_API_RESULT$cp()
            android.os.Bundle r0 = r1.getArguments()
            kotlin.jvm.internal.l.d(r0)
            java.lang.String r2 = "collab_url"
            java.lang.String r3 = r5.f74890b
            r0.putString(r2, r3)
            java.lang.Long r5 = r5.f74893e
            kotlin.jvm.internal.l.d(r5)
            long r2 = r5.longValue()
            java.lang.String r5 = "collab_new_PID"
            r0.putLong(r5, r2)
            java.lang.String r5 = "query_collaboration_data"
            r2 = 0
            r0.putBoolean(r5, r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            p221k8.V.d(r0, r1, r4)
        Lfa:
            com.apple.android.music.utils.ExtensionsKt.w(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L100:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            r1.f(r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L10e:
            E1.L r5 = (E1.L) r5
            z1.c r4 = r5.f3071a
            java.lang.String r4 = r4.f86347b
            b0.U0 r1 = (p024b0.U0) r1
            z1.c r2 = r1.f34399j
            if (r2 == 0) goto L11c
            java.lang.String r0 = r2.f86347b
        L11c:
            boolean r4 = kotlin.jvm.internal.l.c(r4, r0)
            if (r4 != 0) goto L144
            b0.G0 r4 = p024b0.G0.None
            z0.C0 r0 = r1.f34400k
            r0.setValue(r4)
            z0.C0 r4 = r1.f34408t
            java.lang.Object r0 = r4.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L13d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.setValue(r0)
            goto L144
        L13d:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            z0.C0 r0 = r1.f34407s
            r0.setValue(r4)
        L144:
            long r2 = p507z1.W.f86327b
            r1.f(r2)
            r1.e(r2)
            oi.l<? super E1.L, kotlin.Unit> r4 = r1.f34409u
            r4.invoke(r5)
            z0.Q0 r4 = r1.f34391b
            r4.invalidate()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L159:
            w1.L r5 = (p447w1.L) r5
            java.lang.String r4 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r5, r4)
            vi.l<java.lang.Object>[] r4 = p447w1.H.f80111a
            w1.K<java.util.List<z1.c>> r4 = p447w1.D.f80051B
            z1.c r1 = (p507z1.C7015c) r1
            java.util.List r0 = Bd.c.l(r1)
            r5.d(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L170:
            java.lang.String r1 = (java.lang.String) r1
            o5.a r5 = (p295o5.a) r5
            java.lang.String r4 = "_connection"
            kotlin.jvm.internal.l.g(r5, r4)
            java.lang.String r4 = "DELETE FROM worktag WHERE work_spec_id=?"
            o5.c r4 = r5.J0(r4)
            r5 = 1
            r4.J(r5, r1)     // Catch: java.lang.Throwable -> L18c
            r4.H0()     // Catch: java.lang.Throwable -> L18c
            r4.close()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L18c:
            r5 = move-exception
            r4.close()
            throw r5
    }
}
