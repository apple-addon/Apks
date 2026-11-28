package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends android.support.v4.media.session.MediaSessionCompat.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p104ee.r f57288e;

    public p(p104ee.r r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f57288e = r1
            r0.<init>()
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void a(java.lang.String r8) {
            r7 = this;
            java.lang.Object[] r0 = new java.lang.Object[]{r8}
            ge.b r1 = p104ee.r.f57290v
            java.lang.String r2 = "onCustomAction with action = %s"
            r1.a(r2, r0)
            int r0 = r8.hashCode()
            r1 = 2
            r2 = 3
            r3 = 0
            r4 = 1
            switch(r0) {
                case -1699820260: goto L35;
                case -668151673: goto L2b;
                case -124479363: goto L21;
                case 1362116196: goto L17;
                default: goto L16;
            }
        L16:
            goto L3f
        L17:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.FORWARD"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L3f
            r0 = r3
            goto L40
        L21:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.DISCONNECT"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L3f
            r0 = r2
            goto L40
        L2b:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.STOP_CASTING"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L3f
            r0 = r1
            goto L40
        L35:
            java.lang.String r0 = "com.google.android.gms.cast.framework.action.REWIND"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L3f
            r0 = r4
            goto L40
        L3f:
            r0 = -1
        L40:
            r5 = 0
            ee.r r7 = r7.f57288e
            if (r0 == 0) goto Lab
            if (r0 == r4) goto L82
            if (r0 == r1) goto L7a
            if (r0 == r2) goto L72
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r8)
            android.content.ComponentName r8 = r7.f57297g
            r0.setComponent(r8)
            int r8 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            android.content.Context r7 = r7.f57291a
            if (r8 >= r1) goto L62
            r7.sendBroadcast(r0)
            return
        L62:
            android.app.BroadcastOptions r8 = p104ee.l.a()
            android.app.BroadcastOptions r8 = p104ee.m.a(r8)
            android.os.Bundle r8 = p104ee.n.a(r8)
            p104ee.o.b(r7, r0, r8)
            return
        L72:
            ce.j r7 = r7.f57294d
            if (r7 == 0) goto Lc9
            r7.b(r3)
            return
        L7a:
            ce.j r7 = r7.f57294d
            if (r7 == 0) goto Lc9
            r7.b(r4)
            return
        L82:
            de.g r8 = r7.f57295e
            long r0 = r8.f56813c
            long r0 = -r0
            de.h r8 = r7.f57303n
            if (r8 != 0) goto L8c
            goto Lc9
        L8c:
            long r2 = r8.b()
            long r2 = r2 + r0
            long r0 = java.lang.Math.max(r5, r2)
            long r2 = r8.i()
            long r0 = java.lang.Math.min(r2, r0)
            de.h r7 = r7.f57303n
            if (r7 != 0) goto La2
            goto Lc9
        La2:
            be.o r8 = new be.o
            r8.<init>(r0)
            r7.u(r8)
            return
        Lab:
            de.g r8 = r7.f57295e
            long r0 = r8.f56813c
            de.h r8 = r7.f57303n
            if (r8 != 0) goto Lb4
            goto Lc9
        Lb4:
            long r2 = r8.b()
            long r2 = r2 + r0
            long r0 = java.lang.Math.max(r5, r2)
            long r2 = r8.i()
            long r0 = java.lang.Math.min(r2, r0)
            de.h r7 = r7.f57303n
            if (r7 != 0) goto Lca
        Lc9:
            return
        Lca:
            be.o r8 = new be.o
            r8.<init>(r0)
            r7.u(r8)
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final boolean b(android.content.Intent r4) {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "onMediaButtonEvent"
            r0.a(r2, r1)
            java.lang.String r0 = "android.intent.extra.KEY_EVENT"
            android.os.Parcelable r4 = r4.getParcelableExtra(r0)
            android.view.KeyEvent r4 = (android.view.KeyEvent) r4
            if (r4 == 0) goto L2d
            int r0 = r4.getKeyCode()
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 == r1) goto L24
            int r4 = r4.getKeyCode()
            r0 = 126(0x7e, float:1.77E-43)
            if (r4 != r0) goto L2d
        L24:
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 == 0) goto L2d
            r3.v()
        L2d:
            r3 = 1
            return r3
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void c() {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "onPause"
            r0.a(r2, r1)
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 == 0) goto L13
            r3.v()
        L13:
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void d() {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "onPlay"
            r0.a(r2, r1)
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 == 0) goto L13
            r3.v()
        L13:
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void e(long r4) {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            ge.b r1 = p104ee.r.f57290v
            java.lang.String r2 = "onSeekTo %d"
            r1.a(r2, r0)
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 != 0) goto L18
            return
        L18:
            be.o r0 = new be.o
            r0.<init>(r4)
            r3.u(r0)
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void f() {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "onSkipToNext"
            r0.a(r2, r1)
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 == 0) goto L13
            r3.r()
        L13:
            return
    }

    @Override // android.support.v4.media.session.MediaSessionCompat.a
    public final void g() {
            r3 = this;
            ge.b r0 = p104ee.r.f57290v
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.String r2 = "onSkipToPrevious"
            r0.a(r2, r1)
            ee.r r3 = r3.f57288e
            de.h r3 = r3.f57303n
            if (r3 == 0) goto L13
            r3.s()
        L13:
            return
    }
}
