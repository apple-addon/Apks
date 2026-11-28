package I3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r0 implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.io.IOException f7131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f7132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7136g;

    public /* synthetic */ r0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, java.io.IOException r5, boolean r6, int r7) {
            r0 = this;
            r0.f7130a = r7
            r0.f7133d = r1
            r0.f7134e = r2
            r0.f7135f = r3
            r0.f7136g = r4
            r0.f7131b = r5
            r0.f7132c = r6
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r8 = this;
            int r0 = r8.f7130a
            switch(r0) {
                case 0: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.f7133d
            r1 = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$EventDispatcher r1 = (com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher) r1
            java.lang.Object r0 = r8.f7135f
            r3 = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$LoadEventInfo r3 = (com.google.android.exoplayer2.source.MediaSourceEventListener.LoadEventInfo) r3
            java.lang.Object r0 = r8.f7136g
            r4 = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener$MediaLoadData r4 = (com.google.android.exoplayer2.source.MediaSourceEventListener.MediaLoadData) r4
            java.lang.Object r0 = r8.f7134e
            r2 = r0
            com.google.android.exoplayer2.source.MediaSourceEventListener r2 = (com.google.android.exoplayer2.source.MediaSourceEventListener) r2
            java.io.IOException r5 = r8.f7131b
            boolean r6 = r8.f7132c
            com.google.android.exoplayer2.source.MediaSourceEventListener.EventDispatcher.i(r1, r2, r3, r4, r5, r6)
            return
        L21:
            java.lang.Object r0 = r8.f7133d
            androidx.media3.exoplayer.h$a r0 = (androidx.media3.exoplayer.h.a) r0
            androidx.media3.exoplayer.h r0 = r0.f32020b
            J3.a r1 = r0.f32015h
            java.lang.Object r0 = r8.f7134e
            android.util.Pair r0 = (android.util.Pair) r0
            java.lang.Object r2 = r0.first
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r0 = r0.second
            r3 = r0
            R3.v$b r3 = (R3.InterfaceC1871v.b) r3
            java.lang.Object r0 = r8.f7135f
            r4 = r0
            R3.q r4 = (R3.C1867q) r4
            java.lang.Object r0 = r8.f7136g
            r5 = r0
            R3.t r5 = (R3.C1869t) r5
            java.io.IOException r6 = r8.f7131b
            boolean r7 = r8.f7132c
            r1.u(r2, r3, r4, r5, r6, r7)
            return
    }
}
