package C2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Ve.g, Dh.e, C3.C1004w.b, T1.c.InterfaceC0208c, androidx.fragment.app.M, com.airbnb.epoxy.d0, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1600b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1599a = r2
            r0.f1600b = r1
            r0.<init>()
            return
    }

    @Override // C3.C1004w.b
    public void a(java.lang.Object r2, p509z3.C7054q r3) {
            r1 = this;
            z3.F$c r2 = (z3.F.c) r2
            java.lang.Object r1 = r1.f1600b
            J4.o1 r1 = (J4.C1441o1) r1
            J4.B r1 = r1.h()
            z3.F$b r0 = new z3.F$b
            r0.<init>(r3)
            r2.onEvents(r1, r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f1599a
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            switch(r0) {
                case 1: goto L2c;
                default: goto L7;
            }
        L7:
            lh.b r5 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
            r1 = 2132019787(0x7f140a4b, float:1.9677919E38)
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3)
            r5.f(r0)
            java.lang.Object r4 = r4.f1600b
            android.view.View r4 = (android.view.View) r4
            boolean r5 = r4 instanceof com.apple.android.music.common.views.CustomTextToggleButton
            if (r5 == 0) goto L2b
            com.apple.android.music.common.views.CustomTextToggleButton r4 = (com.apple.android.music.common.views.CustomTextToggleButton) r4
            boolean r5 = r4.isChecked()
            r5 = r5 ^ 1
            r4.setChecked(r5)
        L2b:
            return
        L2c:
            java.lang.String r0 = "throwable"
            kotlin.jvm.internal.l.g(r5, r0)
            r5.getMessage()
            java.lang.Object r4 = r4.f1600b
            D9.i r4 = (D9.i) r4
            r4.a()
            return
    }

    @Override // androidx.fragment.app.M
    public void b(java.lang.String r5, android.os.Bundle r6) {
            r4 = this;
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment$a r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.f38916g0
            java.lang.String r5 = "collab_url"
            r6.getString(r5)
            r6.toString()
            java.lang.String r0 = "collab_upsell_type"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto Ld7
            com.apple.android.music.collection.mediaapi.viewmodel.f r0 = com.apple.android.music.collection.mediaapi.viewmodel.f.valueOf(r0)
            java.util.Objects.toString(r0)
            int[] r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment.k.a.f38959a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            java.lang.Object r4 = r4.f1600b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment r4 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment) r4
            r1 = 1
            if (r0 == r1) goto Lb1
            r2 = 2
            java.lang.String r3 = "collab_new_PID"
            if (r0 == r2) goto L9c
            r2 = 3
            if (r0 == r2) goto L9c
            r1 = 4
            if (r0 != r1) goto L96
            long r0 = r6.getLong(r3)
            r2 = 0
            r4.K1(r0, r2)
            java.lang.String r5 = r6.getString(r5)
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SEND"
            r6.<init>(r0)
            java.lang.String r0 = "text/plain"
            r6.setType(r0)
            java.lang.String r0 = "android.intent.extra.TEXT"
            r6.putExtra(r0, r5)
            java.lang.String r0 = "android.intent.extra.SUBJECT"
            java.lang.String r1 = ""
            r6.putExtra(r0, r1)
            java.lang.String r0 = "sms_body"
            r6.putExtra(r0, r5)
            java.lang.String r5 = "label"
            java.lang.String r0 = "kkk"
            android.content.ClipData r5 = android.content.ClipData.newPlainText(r5, r0)
            r6.setClipData(r5)
            r5 = 2132017971(0x7f140333, float:1.9674235E38)
            java.lang.String r0 = r4.getString(r5)
            java.lang.String r1 = "android.intent.extra.TITLE"
            r6.putExtra(r1, r0)
            java.lang.String r5 = r4.getString(r5)
            android.content.Intent r5 = android.content.Intent.createChooser(r6, r5)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r5.addFlags(r0)
            android.content.Context r0 = r4.requireContext()
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            android.content.ComponentName r6 = r6.resolveActivity(r0)
            if (r6 == 0) goto Ld7
            android.content.Context r4 = r4.requireContext()
            r4.startActivity(r5)
            return
        L96:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L9c:
            long r5 = r6.getLong(r3)
            r2 = 0
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto Ld7
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r0 = r4.B1()
            r0.observeUserPlaylistUpdate()
            r4.K1(r5, r1)
            return
        Lb1:
            java.lang.String r5 = "action_approve_collaborator"
            boolean r0 = r6.containsKey(r5)
            if (r0 == 0) goto Ld7
            java.lang.String r0 = "key_profile_id"
            java.lang.String r1 = r6.getString(r0)
            kotlin.jvm.internal.l.d(r1)
            r6.getBoolean(r5)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel r4 = r4.B1()
            java.lang.String r0 = r6.getString(r0)
            kotlin.jvm.internal.l.d(r0)
            boolean r5 = r6.getBoolean(r5)
            r4.actOnCollabRequest(r0, r5)
        Ld7:
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r3) {
            r2 = this;
            java.lang.Object r2 = r2.f1600b
            vg.S r2 = (p443vg.S) r2
            r2.getClass()
            boolean r2 = r3.o()
            if (r2 == 0) goto L32
            java.lang.Object r2 = r3.k()
            vg.C r2 = (p443vg.C) r2
            r2.getClass()
            java.lang.String r3 = "FirebaseCrashlytics"
            r0 = 3
            android.util.Log.isLoggable(r3, r0)
            java.io.File r2 = r2.b()
            boolean r1 = r2.delete()
            if (r1 == 0) goto L2d
            r2.getPath()
            android.util.Log.isLoggable(r3, r0)
            goto L30
        L2d:
            r2.getPath()
        L30:
            r2 = 1
            goto L36
        L32:
            r3.j()
            r2 = 0
        L36:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }

    @Override // com.airbnb.epoxy.d0
    public void d(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, android.widget.CompoundButton r3, boolean r4, int r5) {
            r0 = this;
            com.apple.android.music.k0 r1 = (com.apple.android.music.C3613k0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f1600b
            com.apple.android.music.library2.LibraryEditEpoxyController r0 = (com.apple.android.music.library2.LibraryEditEpoxyController) r0
            com.apple.android.music.library2.LibraryEditEpoxyController.b(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // T1.c.InterfaceC0208c
    public java.lang.Object g(T1.c.a r2) {
            r1 = this;
            java.lang.Object r1 = r1.f1600b
            Nj.O r1 = (Nj.O) r1
            Y4.a r0 = new Y4.a
            r0.<init>(r2, r1)
            r1.G(r0)
            java.lang.String r1 = "Deferred.asListenableFuture"
            return r1
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r2) {
            r1 = this;
            int r0 = androidx.credentials.playservices.HiddenActivity.f30545c
            java.lang.Object r1 = r1.f1600b
            C2.l r1 = (C2.l) r1
            r1.invoke(r2)
            return
    }
}
