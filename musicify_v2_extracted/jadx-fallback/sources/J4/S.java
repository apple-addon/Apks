package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S implements C3.C1004w.a, J4.BinderC1495z1.a, p326pg.d, W0.i, Ve.g, Dh.h, Dh.g, com.airbnb.epoxy.e0, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8256b;

    public /* synthetic */ S(int r1, android.app.PendingIntent r2) {
            r0 = this;
            r1 = 2
            r0.f8255a = r1
            r0.<init>()
            r0.f8256b = r2
            return
    }

    public /* synthetic */ S(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8255a = r2
            r0.f8256b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            java.lang.String r0 = com.apple.android.music.player.fragment.PlayerSongViewFragment.f46687t0
            java.lang.String r0 = "collectionItemView"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f8256b
            com.apple.android.music.player.fragment.PlayerSongViewFragment r4 = (com.apple.android.music.player.fragment.PlayerSongViewFragment) r4
            com.apple.android.music.model.BaseContentItem r0 = r4.f46818c
            if (r0 == 0) goto L55
            long r0 = r0.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L29
            com.apple.android.music.model.BaseContentItem r0 = r4.f46818c
            long r0 = r0.getPersistentId()
            long r2 = r5.getPersistentId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L41
        L29:
            com.apple.android.music.model.BaseContentItem r0 = r4.f46818c
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L55
            com.apple.android.music.model.BaseContentItem r0 = r4.f46818c
            java.lang.String r0 = r0.getId()
            java.lang.String r1 = r5.getId()
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L55
        L41:
            com.apple.android.music.model.BaseContentItem r0 = r4.f46818c
            if (r0 == 0) goto L46
            goto L47
        L46:
            r0 = 0
        L47:
            if (r0 == 0) goto L4e
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            r0.overwriteLibraryDataFrom(r5)
        L4e:
            com.apple.android.music.model.BaseContentItem r4 = r4.f46818c
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r4.setProgress(r5)
        L55:
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r3) {
            r2 = this;
            com.apple.android.music.search.f$a r3 = (com.apple.android.music.search.f.a) r3
            int r0 = com.apple.android.music.library.fragments.LibraryDetailsPageFragment.f43795w0
            java.lang.Object r2 = r2.f8256b
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r2 = (com.apple.android.music.library.fragments.LibraryDetailsPageFragment) r2
            java.lang.String r3 = r3.f48836a
            java.lang.String r3 = r3.trim()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto L2b
            java.lang.String r0 = r2.f43819n0
            if (r0 == 0) goto L2b
            int r0 = r0.length()
            if (r0 <= 0) goto L2b
            Z6.d r0 = r2.f43800U
            if (r0 == 0) goto L25
            r1 = 0
            r0.f28209j = r1
        L25:
            com.apple.android.music.library.LibraryDetailsViewModel r0 = r2.f43810e0
            r1 = 1
            r0.setForceReloadData(r1)
        L2b:
            r2.f43819n0 = r3
            com.apple.android.music.library.LibraryDetailsViewModel r2 = r2.f43810e0
            r2.setSearchWordFilter(r3)
            Kh.i r2 = Kh.i.f11080a
            return r2
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r7) {
            r6 = this;
            Ng.e r0 = new Ng.e
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            java.lang.Object r1 = r7.a(r1)
            android.content.Context r1 = (android.content.Context) r1
            java.lang.Class<kg.f> r2 = p229kg.f.class
            java.lang.Object r2 = r7.a(r2)
            kg.f r2 = (p229kg.f) r2
            java.lang.String r2 = r2.d()
            java.lang.Class<Ng.f> r3 = Ng.f.class
            pg.u r3 = p326pg.u.a(r3)
            java.util.Set r3 = r7.c(r3)
            java.lang.Class<Xg.g> r4 = Xg.g.class
            Pg.b r4 = r7.f(r4)
            java.lang.Object r6 = r6.f8256b
            pg.u r6 = (p326pg.u) r6
            java.lang.Object r6 = r7.e(r6)
            r5 = r6
            java.util.concurrent.Executor r5 = (java.util.concurrent.Executor) r5
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r2) {
            r1 = this;
            boolean r0 = r2.k()
            if (r0 == 0) goto L33
            android.app.PendingIntent r0 = r2.f8513r
            java.lang.Object r1 = r1.f8256b
            android.app.PendingIntent r1 = (android.app.PendingIntent) r1
            boolean r0 = java.util.Objects.equals(r0, r1)
            if (r0 == 0) goto L13
            goto L33
        L13:
            r2.f8513r = r1
            J4.B r1 = r2.t0()
            r1.getClass()
            android.os.Looper r2 = android.os.Looper.myLooper()
            android.os.Handler r0 = r1.f7998e
            android.os.Looper r0 = r0.getLooper()
            if (r2 != r0) goto L2a
            r2 = 1
            goto L2b
        L2a:
            r2 = 0
        L2b:
            F3.m.y(r2)
            J4.B$a r1 = r1.f7997d
            r1.getClass()
        L33:
            return
    }

    @Override // W0.i
    public double h(double r2) {
            r1 = this;
            float[] r0 = W0.e.f24662a
            java.lang.Object r1 = r1.f8256b
            W0.p r1 = (W0.p) r1
            double r1 = W0.e.c(r1, r2)
            return r1
    }

    @Override // com.airbnb.epoxy.e0
    public void i(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.view.View r3, int r4) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8256b
            com.apple.android.music.library2.LibraryMainContentEpoxyController r0 = (com.apple.android.music.library2.LibraryMainContentEpoxyController) r0
            com.apple.android.music.library2.LibraryMainContentEpoxyController.l(r0, r1, r2, r3, r4)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f8255a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 0: goto L13;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f8256b
            J4.m4 r1 = (J4.m4) r1
            int r0 = r1.f8815t
            boolean r1 = r1.f8816u
            r2.onDeviceVolumeChanged(r0, r1)
            return
        L13:
            java.lang.Object r1 = r1.f8256b
            z3.y r1 = (p509z3.y) r1
            r2.onPlaylistMetadataChanged(r1)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8256b
            M0.s r0 = (M0.s) r0
            r0.invoke(r1)
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r2) {
            r1 = this;
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r1.f8256b
            com.apple.android.music.common.N r1 = (com.apple.android.music.common.N) r1
            r1.getClass()
            boolean r1 = r2.isEmpty()
            r0 = r1 ^ 1
            if (r1 != 0) goto L14
            r2.isEmpty()
        L14:
            return r0
    }
}
