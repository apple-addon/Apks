package J3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I implements C3.C1004w.a, C3.InterfaceC0997o, Dh.e, com.google.android.exoplayer2.extractor.ExtractorsFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7869a;

    public /* synthetic */ I(int r1) {
            r0 = this;
            r0.f7869a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ I(J3.InterfaceC1328b.a r1, C4.f r2) {
            r0 = this;
            r1 = 0
            r0.f7869a = r1
            r0.<init>()
            return
    }

    public static void a(Nj.InterfaceC1721r0 r1, java.lang.String r2) {
            java.util.concurrent.CancellationException r0 = new java.util.concurrent.CancellationException
            r0.<init>(r2)
            r1.a(r0)
            return
    }

    public static void b(java.lang.Class r0, java.lang.StringBuilder r1, java.lang.String r2) {
            java.lang.String r0 = r0.getName()
            r1.append(r0)
            r1.append(r2)
            return
    }

    public static void c(java.lang.StringBuilder r0, int r1, java.lang.String r2, java.io.PrintWriter r3) {
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.println(r0)
            return
    }

    @Override // C3.InterfaceC0997o
    public void accept(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7869a
            switch(r0) {
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider.f(r1)
            return
        Lb:
            J4.n4 r1 = (J4.n4) r1
            r1.prepare()
            return
    }

    @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
    /* JADX INFO: renamed from: createExtractors */
    public com.google.android.exoplayer2.extractor.Extractor[] mo2createExtractors() {
            r0 = this;
            com.google.android.exoplayer2.extractor.Extractor[] r0 = com.google.android.exoplayer2.extractor.mp4.Mp4Extractor.a()
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
