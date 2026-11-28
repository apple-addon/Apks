package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Dh.g, C3.C1004w.a, Dh.e, p326pg.d, com.google.android.exoplayer2.extractor.ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4117a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f4117a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ b(J3.InterfaceC1328b.a r1, java.lang.Exception r2) {
            r0 = this;
            r1 = 2
            r0.f4117a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ b(J3.InterfaceC1328b.a r1, p509z3.C7059w r2, int r3) {
            r0 = this;
            r1 = 3
            r0.f4117a = r1
            r0.<init>()
            return
    }

    public static kotlin.Pair a(int r1, Z2.C2789y r2) {
            Z2.B0 r0 = new Z2.B0
            r0.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r2, r0)
            return r1
    }

    public static void b(int r0, p506z0.C6994q r1, int r2, p291o1.InterfaceC5563g.a.b r3) {
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.t(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.a(r0, r3)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            int r2 = com.apple.android.music.settings.services.DownloadManagerMigrationStepService.f49216c
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1 = 0
            if (r2 == r0) goto L24
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r3.code()
            java.util.Objects.toString(r2)
            ja.J r2 = p202ja.J.f60481a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ja.H r3 = new ja.H
            r0 = 0
            r3.<init>(r0, r1)
            Nj.C1699g.d(r2, r3)
            return
        L24:
            ja.J r2 = p202ja.J.f60481a
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ja.H r3 = new ja.H
            r0 = 1
            r3.<init>(r0, r1)
            Nj.C1699g.d(r2, r3)
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            if (r1 == 0) goto L10
            int r0 = r1.getItemCount()
            if (r0 <= 0) goto L10
            r0 = 0
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            goto L11
        L10:
            r0 = 0
        L11:
            if (r1 == 0) goto L16
            r1.release()
        L16:
            if (r0 == 0) goto L1d
            long r0 = r0.getPersistentId()
            goto L1f
        L1d:
            r0 = 0
        L1f:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r1) {
            r0 = this;
            Zg.l r0 = com.google.firebase.sessions.FirebaseSessionsRegistrar.f(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.ts.Ac4Extractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f4117a
            switch(r0) {
                case 1: goto L11;
                case 2: goto Lb;
                default: goto L5;
            }
        L5:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
        Lb:
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
        L11:
            z3.F$c r1 = (z3.F.c) r1
            r1.onRenderedFirstFrame()
            return
    }
}
