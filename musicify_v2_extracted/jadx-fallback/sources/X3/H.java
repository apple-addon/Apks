package X3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25571c;

    public /* synthetic */ H(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f25569a = r2
            r0.f25570b = r1
            r0.f25571c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f25569a
            switch(r0) {
                case 0: goto L3b;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f25570b
            Y3.j r0 = (Y3.j) r0
            android.graphics.SurfaceTexture r1 = r0.f26665g
            android.view.Surface r2 = r0.f26666h
            android.view.Surface r3 = new android.view.Surface
            java.lang.Object r4 = r4.f25571c
            android.graphics.SurfaceTexture r4 = (android.graphics.SurfaceTexture) r4
            r3.<init>(r4)
            r0.f26665g = r4
            r0.f26666h = r3
            java.util.concurrent.CopyOnWriteArrayList<Y3.j$b> r4 = r0.f26659a
            java.util.Iterator r4 = r4.iterator()
        L20:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r0 = r4.next()
            Y3.j$b r0 = (Y3.j.b) r0
            r0.a(r3)
            goto L20
        L30:
            if (r1 == 0) goto L35
            r1.release()
        L35:
            if (r2 == 0) goto L3a
            r2.release()
        L3a:
            return
        L3b:
            java.lang.Object r0 = r4.f25570b
            X3.I r0 = (X3.I) r0
            java.lang.Object r4 = r4.f25571c
            I3.e r4 = (I3.C1284e) r4
            r0.getClass()
            monitor-enter(r4)
            monitor-exit(r4)
            androidx.media3.exoplayer.c$b r0 = r0.f25573b
            int r1 = C3.d0.f1720a
            androidx.media3.exoplayer.c r0 = r0.f31752a
            J3.a r0 = r0.f31743s
            r0.a(r4)
            return
    }
}
