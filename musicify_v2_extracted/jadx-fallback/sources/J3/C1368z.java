package J3;

/* JADX INFO: renamed from: J3.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1368z implements C3.C1004w.a, Od.m.a, p326pg.d, com.google.android.exoplayer2.util.EventDispatcher.Event, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7976a;

    public /* synthetic */ C1368z(int r1) {
            r0 = this;
            r0.f7976a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1368z(J3.InterfaceC1328b.a r1, C4.f r2) {
            r0 = this;
            r1 = 0
            r0.f7976a = r1
            r0.<init>()
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            int r0 = r0.f7976a
            switch(r0) {
                case 1: goto L8;
                default: goto L5;
            }
        L5:
            java.util.Map r1 = (java.util.Map) r1
            return r1
        L8:
            android.database.Cursor r1 = (android.database.Cursor) r1
            int r0 = r1.getCount()
            if (r0 <= 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r3) {
            r2 = this;
            Xg.b r2 = new Xg.b
            java.lang.Class<Xg.d> r0 = Xg.d.class
            pg.u r0 = p326pg.u.a(r0)
            java.util.Set r3 = r3.c(r0)
            Xg.c r0 = Xg.c.f26388b
            if (r0 != 0) goto L25
            java.lang.Class<Xg.c> r1 = Xg.c.class
            monitor-enter(r1)
            Xg.c r0 = Xg.c.f26388b     // Catch: java.lang.Throwable -> L1f
            if (r0 != 0) goto L21
            Xg.c r0 = new Xg.c     // Catch: java.lang.Throwable -> L1f
            r0.<init>()     // Catch: java.lang.Throwable -> L1f
            Xg.c.f26388b = r0     // Catch: java.lang.Throwable -> L1f
            goto L21
        L1f:
            r2 = move-exception
            goto L23
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            goto L25
        L23:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1f
            throw r2
        L25:
            r2.<init>(r3, r0)
            return r2
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1 = (com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener) r1
            r1.onDrmSessionReleased()
            return
    }
}
