package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G0 implements C3.C1004w.a, J4.BinderC1495z1.a, J4.G2.e, J4.i4.b, com.airbnb.epoxy.i0, Dh.e, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8067b;

    public /* synthetic */ G0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f8066a = r2
            r0.f8067b = r1
            r0.<init>()
            return
    }

    @Override // J4.i4.b
    public void a(J4.n4 r1, J4.C1452q2.e r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8067b
            C3.o r0 = (C3.InterfaceC0997o) r0
            r0.accept(r1)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f8066a
            switch(r0) {
                case 5: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f8067b
            com.apple.android.music.shows.ShowsViewModel r2 = (com.apple.android.music.shows.ShowsViewModel) r2
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            com.apple.android.music.shows.ShowsViewModel.b(r2, r3)
            return
        Lf:
            com.apple.android.medialibrary.results.l r3 = (com.apple.android.medialibrary.results.l) r3
            java.lang.Object r2 = r2.f8067b
            com.apple.android.music.settings.fragment.e r2 = (com.apple.android.music.settings.fragment.e) r2
            Ka.c r0 = r2.f49185g
            r1 = 1
            r0.t(r3, r1)
            r2.u1()
            return
    }

    @Override // J4.G2.e
    public void c(J4.C1452q2.d r1, int r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8067b
            android.os.Bundle r0 = (android.os.Bundle) r0
            r1.f(r2, r0)
            return
    }

    @Override // J4.BinderC1495z1.a
    public void f(J4.C1391e1 r15) {
            r14 = this;
            java.lang.Object r14 = r14.f8067b
            J4.m r14 = (J4.C1429m) r14
            J4.r r0 = r15.f8491D
            if (r0 == 0) goto L16
            java.lang.String r14 = "Cannot be notified about the connection result many times. Probably a bug or malicious app."
            C3.C1005x.d(r14)
            J4.B r14 = r15.t0()
            r14.release()
            goto Lcb
        L16:
            J4.r r0 = r14.f8731c
            r15.f8491D = r0
            J4.m4 r1 = r14.f8738j
            r15.f8512q = r1
            android.app.PendingIntent r1 = r14.f8732d
            r15.f8513r = r1
            J4.s4 r1 = r14.f8733e
            r15.w = r1
            z3.F$a r1 = r14.f8734f
            r15.f8518x = r1
            z3.F$a r2 = r14.f8735g
            r15.f8519y = r2
            z3.F$a r1 = r15.e(r1, r2)
            r15.f8520z = r1
            Uf.E<J4.f> r2 = r14.f8739k
            r15.f8514s = r2
            Uf.E<J4.f> r3 = r14.l
            r15.f8515t = r3
            J4.s4 r4 = r15.w
            android.os.Bundle r5 = r14.f8737i
            Uf.l0 r6 = J4.C1391e1.L0(r3, r2, r4, r1, r5)
            r15.f8516u = r6
            Uf.E<J4.f> r7 = r15.f8514s
            J4.s4 r9 = r15.w
            z3.F$a r10 = r15.f8520z
            int r11 = r14.f8730b
            android.os.Bundle r8 = r14.f8737i
            Uf.l0 r1 = J4.C1391e1.K0(r6, r7, r8, r9, r10, r11)
            r15.f8517v = r1
            Uf.G$a r1 = new Uf.G$a
            r2 = 4
            r1.<init>(r2)
            r2 = 0
            r3 = r2
        L5e:
            Uf.l0 r4 = r14.f8741n
            int r6 = r4.f22822d
            if (r3 >= r6) goto L7a
            java.lang.Object r4 = r4.get(r3)
            J4.f r4 = (J4.C1394f) r4
            J4.r4 r6 = r4.f8543a
            if (r6 == 0) goto L77
            int r7 = r6.f8989a
            if (r7 != 0) goto L77
            java.lang.String r6 = r6.f8990b
            r1.d(r6, r4)
        L77:
            int r3 = r3 + 1
            goto L5e
        L7a:
            r3 = 1
            r1.a(r3)
            J4.w4 r1 = r15.f8501e
            android.media.session.MediaSession$Token r3 = r14.f8740m
            if (r3 != 0) goto L8a
            J4.w4$a r3 = r1.f9097a
            android.media.session.MediaSession$Token r3 = r3.C()
        L8a:
            r13 = r3
            if (r13 == 0) goto L96
            android.media.session.MediaController r3 = new android.media.session.MediaController
            android.content.Context r4 = r15.f8500d
            r3.<init>(r4, r13)
            r15.f8492E = r3
        L96:
            android.os.IBinder r0 = r0.asBinder()     // Catch: android.os.RemoteException -> Lc4
            J4.g0 r3 = r15.f8503g     // Catch: android.os.RemoteException -> Lc4
            r0.linkToDeath(r3, r2)     // Catch: android.os.RemoteException -> Lc4
            J4.w4 r6 = new J4.w4
            J4.w4$a r0 = r1.f9097a
            int r7 = r0.getUid()
            J4.w4$a r0 = r1.f9097a
            java.lang.String r10 = r0.v()
            int r8 = r14.f8729a
            int r9 = r14.f8730b
            J4.r r11 = r14.f8731c
            android.os.Bundle r12 = r14.f8736h
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r15.f8509n = r6
            r15.f8496I = r5
            J4.B r14 = r15.t0()
            r14.m0()
            goto Lcb
        Lc4:
            J4.B r14 = r15.t0()
            r14.release()
        Lcb:
            return
    }

    @Override // com.airbnb.epoxy.i0
    public void g(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.c0 r1 = (com.apple.android.music.C3256c0) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8067b
            com.apple.android.music.room.MultiRoomEpoxyController r0 = (com.apple.android.music.room.MultiRoomEpoxyController) r0
            com.apple.android.music.room.MultiRoomEpoxyController.a(r0, r1, r2, r3)
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8067b
            J4.m4 r0 = (J4.m4) r0
            boolean r0 = r0.f8818x
            r1.onIsPlayingChanged(r0)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r1, java.lang.Object r2, int r3) {
            r0 = this;
            com.apple.android.music.k1 r1 = (com.apple.android.music.C3614k1) r1
            com.airbnb.epoxy.l$a r2 = (com.airbnb.epoxy.AbstractC3235l.a) r2
            java.lang.Object r0 = r0.f8067b
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController) r0
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.i(r0, r1, r2, r3)
            return
    }
}
