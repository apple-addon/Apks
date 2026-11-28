package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements C3.C1004w.a, Tf.e, J4.C1373a3.g, J4.i4.f, Dh.e, com.google.android.exoplayer2.util.EventDispatcher.Event {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f6979b;

    public /* synthetic */ F(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6978a = r2
            r0.f6979b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            int r1 = r2.f6978a
            switch(r1) {
                case 4: goto L1c;
                case 5: goto L10;
                default: goto L6;
            }
        L6:
            java.lang.Object r2 = r2.f6979b
            com.apple.android.music.library.LibraryPrimaryViewModel r2 = (com.apple.android.music.library.LibraryPrimaryViewModel) r2
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            com.apple.android.music.library.LibraryPrimaryViewModel.n(r2, r3)
            return
        L10:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            int r3 = com.apple.android.music.commerce.activities.StoreBaseActivity.f39972n0
            java.lang.Object r2 = r2.f6979b
            com.apple.android.music.commerce.activities.StoreBaseActivity r2 = (com.apple.android.music.commerce.activities.StoreBaseActivity) r2
            r2.o0(r0)
            return
        L1c:
            java.lang.Object r2 = r2.f6979b
            com.apple.android.music.AppleMusicApplication r2 = (com.apple.android.music.AppleMusicApplication) r2
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            r2.f37880b = r0
            kotlin.jvm.internal.l.d(r3)
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r3.code()
            r3.name()
            r2.d()
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6979b
            J4.A1$a r0 = (J4.A1.a) r0
            J4.q2$f r1 = (J4.C1452q2.f) r1
            J4.u r0 = J4.C1377b2.C(r0, r1)
            return r0
    }

    @Override // J4.C1373a3.g
    public void f(J4.C1452q2.e r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6979b
            J4.a3 r0 = (J4.C1373a3) r0
            J4.G2 r0 = r0.f8389f
            J4.n4 r0 = r0.f8095t
            r0.y()
            return
    }

    @Override // J4.i4.f
    public java.lang.Object g(J4.G2 r1, J4.C1452q2.e r2, int r3) {
            r0 = this;
            java.lang.Object r0 = r0.f6979b
            Uf.l0 r0 = (Uf.l0) r0
            Zf.q r0 = r1.r(r2, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f6979b
            z3.f r0 = (p509z3.C7043f) r0
            r1.onAudioAttributesChanged(r0)
            return
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f6979b
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager$MissingSchemeDataException r0 = (com.google.android.exoplayer2.drm.DefaultDrmSessionManager.MissingSchemeDataException) r0
            com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1 = (com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener) r1
            com.google.android.exoplayer2.drm.DefaultDrmSessionManager.b(r0, r1)
            return
    }
}
