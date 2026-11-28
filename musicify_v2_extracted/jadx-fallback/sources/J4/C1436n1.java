package J4;

/* JADX INFO: renamed from: J4.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1436n1 implements C3.C1004w.a, Pd.b.a, Dh.e, Ve.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f8830a;

    public /* synthetic */ C1436n1(java.lang.Object r1) {
            r0 = this;
            r0.f8830a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8830a
            Dh.e r0 = (Dh.e) r0
            com.apple.android.medialibrary.results.l r1 = (com.apple.android.medialibrary.results.l) r1
            com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider.c(r0, r1)
            return
    }

    @Override // Pd.b.a
    public java.lang.Object d() {
            r0 = this;
            java.lang.Object r0 = r0.f8830a
            Od.d r0 = (Od.d) r0
            int r0 = r0.e()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            z3.F$c r1 = (z3.F.c) r1
            java.lang.Object r0 = r0.f8830a
            J4.o1$c r0 = (J4.C1441o1.c) r0
            J4.m4 r0 = r0.f8863a
            boolean r0 = r0.f8805i
            r1.onShuffleModeEnabledChanged(r0)
            return
    }

    @Override // Ve.g
    public void onSuccess(java.lang.Object r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8830a
            S.o1 r0 = (S.o1) r0
            r0.invoke(r1)
            return
    }
}
