package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Dh.e, C3.C1004w.a, G6.k, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3352b;

    public /* synthetic */ m(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f3351a = r2
            r0.f3352b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3351a
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            switch(r0) {
                case 0: goto L16;
                default: goto L7;
            }
        L7:
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r2 = "removeDownloadableArtist query operation resulted in ERROR "
            java.lang.Object r1 = r1.f3352b
            G8.x r1 = (G8.x) r1
            r1.k(r2)
            return
        L16:
            Ea.b r2 = Ea.b.f3295a
            java.lang.String r0 = Ea.b.f3297c
            r2.getClass()
            java.lang.Object r1 = r1.f3352b
            Ea.b$b r1 = (Ea.b.InterfaceC0038b) r1
            Ea.b.k(r0, r1)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f3352b
            com.apple.android.music.library.LibraryBaseViewModel r0 = (com.apple.android.music.library.LibraryBaseViewModel) r0
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            java.lang.Boolean r0 = com.apple.android.music.library.LibraryBaseViewModel.e(r0, r1)
            return r0
    }

    @Override // G6.k
    public void b(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r2) {
            r1 = this;
            java.lang.Object r1 = r1.f3352b
            I6.p r1 = (I6.C1320p) r1
            r1.getClass()
            int r1 = r2.f37761a
            r0 = 100
            if (r1 <= r0) goto L29
            com.apple.android.medialibrary.utils.PeriodicDeorphaningException r1 = new com.apple.android.medialibrary.utils.PeriodicDeorphaningException
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            r1.toString()
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            if (r0 == 0) goto L26
            com.google.firebase.crashlytics.FirebaseCrashlytics r0 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            r0.recordException(r1)
        L26:
            r2.toString()
        L29:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3351a
            z3.F$c r2 = (z3.F.c) r2
            switch(r0) {
                case 2: goto L11;
                default: goto L7;
            }
        L7:
            java.lang.Object r1 = r1.f3352b
            J4.m4 r1 = (J4.m4) r1
            z3.y r1 = r1.f8791B
            r2.onMediaMetadataChanged(r1)
            return
        L11:
            java.lang.Object r1 = r1.f3352b
            I3.s0 r1 = (I3.s0) r1
            boolean r0 = r1.f7146g
            r2.onLoadingChanged(r0)
            boolean r1 = r1.f7146g
            r2.onIsLoadingChanged(r1)
            return
    }
}
