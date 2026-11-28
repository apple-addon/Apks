package J6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9197b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9198c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9199d;

    public /* synthetic */ j(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f9196a = r4
            r0.f9197b = r1
            r0.f9198c = r2
            r0.f9199d = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f9196a
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f9197b
            com.google.android.exoplayer2.audio.AudioRendererEventListener$EventDispatcher r0 = (com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher) r0
            java.lang.Object r1 = r2.f9198c
            java.lang.Object r2 = r2.f9199d
            com.google.android.exoplayer2.Format r2 = (com.google.android.exoplayer2.Format) r2
            com.google.android.exoplayer2.audio.AudioRendererEventListener.EventDispatcher.a(r0, r1, r2)
            return
        L13:
            java.lang.Object r0 = r2.f9198c
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            java.lang.Object r1 = r2.f9199d
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            java.lang.Object r2 = r2.f9197b
            J6.q r2 = (J6.q) r2
            r2.a(r0, r1)
            return
    }
}
