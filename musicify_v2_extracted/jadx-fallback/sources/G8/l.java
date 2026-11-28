package G8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Dh.e, C3.C1004w.a, W0.i, Dh.g, com.google.android.exoplayer2.util.Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5108b;

    public /* synthetic */ l(long r1, G8.x r3) {
            r0 = this;
            r1 = 0
            r0.f5107a = r1
            r0.<init>()
            r0.f5108b = r3
            return
    }

    public /* synthetic */ l(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f5107a = r2
            r0.f5108b = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f5107a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r6 = r6.f5108b
            com.apple.android.music.library.LibraryBaseViewModel r6 = (com.apple.android.music.library.LibraryBaseViewModel) r6
            com.apple.android.medialibrary.results.SVMediaError r7 = (com.apple.android.medialibrary.results.SVMediaError) r7
            com.apple.android.music.library.LibraryBaseViewModel.d(r6, r7)
            return
        Lf:
            com.apple.android.medialibrary.results.SVMediaError r7 = (com.apple.android.medialibrary.results.SVMediaError) r7
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r7, r0)
            com.apple.android.medialibrary.results.SVMediaError$a r0 = r7.code()
            java.util.Objects.toString(r0)
            com.apple.android.medialibrary.results.SVMediaError$a r7 = r7.code()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            if (r7 != r0) goto L3d
            java.lang.Object r6 = r6.f5108b
            G8.x r6 = (G8.x) r6
            r6.getClass()
            C8.h r0 = new C8.h
            C8.h$a r1 = C8.h.a.ON_COLLECTIONS_DOWNLOADING_REFRESH
            r2 = 0
            r5 = 14
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            Xh.b r6 = r6.f5128a
            r6.c(r0)
        L3d:
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r5) {
            r4 = this;
            com.apple.android.music.common.O r5 = (com.apple.android.music.common.O) r5
            java.lang.Object r4 = r4.f5108b
            com.apple.android.music.common.N r4 = (com.apple.android.music.common.N) r4
            r4.getClass()
            java.util.ArrayList r4 = r5.f40601e
            if (r4 == 0) goto L10
            r4.size()
        L10:
            if (r4 == 0) goto L65
            java.util.Iterator r4 = r4.iterator()
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L65
            java.lang.Object r0 = r4.next()
            com.apple.android.music.common.K r0 = (com.apple.android.music.common.K) r0
            long r1 = r0.f40493g
            boolean r1 = p179i7.a.i(r1)
            if (r1 == 0) goto L36
            long r1 = r0.f40493g
            java.lang.String r1 = p179i7.a.f(r1)
            r0.f40490d = r1
            r5.g(r0)
            goto L16
        L36:
            int r1 = r0.f40489c
            r2 = 4
            if (r1 == r2) goto L4f
            long r1 = r0.f40487a
            boolean r1 = p179i7.a.i(r1)
            if (r1 == 0) goto L4f
            long r1 = r0.f40487a
            java.lang.String r1 = p179i7.a.f(r1)
            r0.f40490d = r1
            r5.g(r0)
            goto L16
        L4f:
            i7.j r1 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L16
            long r2 = r0.f40487a     // Catch: java.io.IOException -> L16
            java.lang.String r1 = r1.p(r2)     // Catch: java.io.IOException -> L16
            if (r1 == 0) goto L16
            boolean r2 = android.webkit.URLUtil.isValidUrl(r1)     // Catch: java.io.IOException -> L16
            if (r2 == 0) goto L16
            r0.f40490d = r1     // Catch: java.io.IOException -> L16
            r5.g(r0)     // Catch: java.io.IOException -> L16
            goto L16
        L65:
            return r5
    }

    @Override // com.google.android.exoplayer2.util.Predicate
    public boolean evaluate(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f5108b
            com.google.android.exoplayer2.util.Predicate r0 = (com.google.android.exoplayer2.util.Predicate) r0
            com.google.android.exoplayer2.Format r1 = (com.google.android.exoplayer2.Format) r1
            boolean r0 = com.apple.android.music.playback.player.PlayerTrackSelector.b(r0, r1)
            return r0
    }

    @Override // W0.i
    public double h(double r2) {
            r1 = this;
            float[] r0 = W0.e.f24662a
            java.lang.Object r1 = r1.f5108b
            W0.p r1 = (W0.p) r1
            double r1 = W0.e.d(r1, r2)
            return r1
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f5108b
            z3.E r0 = (p509z3.E) r0
            r1.onPlaybackParametersChanged(r0)
            return
    }
}
