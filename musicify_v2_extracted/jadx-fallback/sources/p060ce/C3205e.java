package p060ce;

/* JADX INFO: renamed from: ce.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3205e extends p060ce.AbstractC3209i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p146ge.C4993b f37257n = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f37258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.HashSet f37259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p060ce.InterfaceC3221v f37260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p060ce.C3203c f37261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.Z f37262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p104ee.r f37263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p038be.Q f37264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p082de.C4929h f37265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public com.google.android.gms.cast.CastDevice f37266k;
    public p038be.C3116e.a l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4462n5 f37267m;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastSession"
            r0.<init>(r2, r1)
            p060ce.C3205e.f37257n = r0
            return
    }

    public C3205e(android.content.Context r2, java.lang.String r3, java.lang.String r4, p060ce.C3203c r5, com.google.android.gms.internal.cast.Z r6, p104ee.r r7) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            java.util.HashSet r3 = new java.util.HashSet
            r3.<init>()
            r1.f37259d = r3
            android.content.Context r3 = r2.getApplicationContext()
            r1.f37258c = r3
            r1.f37261f = r5
            r1.f37262g = r6
            r1.f37263h = r7
            ce.D r3 = r1.f37270a
            java.lang.String r4 = "Unable to call %s on %s."
            r6 = 0
            if (r3 == 0) goto L33
            ve.a r3 = r3.e()     // Catch: android.os.RemoteException -> L22
            goto L34
        L22:
            java.lang.Class<ce.D> r3 = p060ce.D.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r7 = "getWrappedObject"
            java.lang.Object[] r3 = new java.lang.Object[]{r7, r3}
            ge.b r7 = p060ce.AbstractC3209i.f37269b
            r7.b(r4, r3)
        L33:
            r3 = r6
        L34:
            ce.V r7 = new ce.V
            r7.<init>(r1)
            ge.b r0 = com.google.android.gms.internal.cast.G.f52907a
            if (r3 != 0) goto L3e
            goto L58
        L3e:
            com.google.android.gms.internal.cast.L r2 = com.google.android.gms.internal.cast.G.a(r2)     // Catch: java.lang.Throwable -> L47
            ce.v r6 = r2.Z1(r5, r3, r7)     // Catch: java.lang.Throwable -> L47
            goto L58
        L47:
            java.lang.Class<com.google.android.gms.internal.cast.L> r2 = com.google.android.gms.internal.cast.L.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "newCastSessionImpl"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            ge.b r3 = com.google.android.gms.internal.cast.G.f52907a
            r3.b(r4, r2)
        L58:
            r1.f37260e = r6
            return
    }

    @Override // p060ce.AbstractC3209i
    public final void a(boolean r3) {
            r2 = this;
            java.lang.String r0 = "Unable to call %s on %s."
            ce.v r1 = r2.f37260e
            if (r1 == 0) goto L36
            r1.s2(r3)     // Catch: android.os.RemoteException -> La
            goto L1b
        La:
            java.lang.Class<ce.v> r3 = p060ce.InterfaceC3221v.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r1 = "disconnectFromDevice"
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
            ge.b r1 = p060ce.C3205e.f37257n
            r1.b(r0, r3)
        L1b:
            ce.D r2 = r2.f37270a
            if (r2 != 0) goto L20
            goto L36
        L20:
            r3 = 0
            r2.i3(r3)     // Catch: android.os.RemoteException -> L25
            goto L36
        L25:
            java.lang.Class<ce.D> r2 = p060ce.D.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "notifySessionEnded"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            ge.b r3 = p060ce.AbstractC3209i.f37269b
            r3.b(r0, r2)
        L36:
            return
    }

    @Override // p060ce.AbstractC3209i
    public final long b() {
            r4 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            de.h r0 = r4.f37265j
            if (r0 != 0) goto Lc
            r0 = 0
            return r0
        Lc:
            long r0 = r0.i()
            de.h r4 = r4.f37265j
            long r2 = r4.b()
            long r0 = r0 - r2
            return r0
    }

    @Override // p060ce.AbstractC3209i
    public final void d(android.os.Bundle r1) {
            r0 = this;
            com.google.android.gms.cast.CastDevice r1 = com.google.android.gms.cast.CastDevice.a0(r1)
            r0.f37266k = r1
            return
    }

    @Override // p060ce.AbstractC3209i
    public final void e(android.os.Bundle r1) {
            r0 = this;
            com.google.android.gms.cast.CastDevice r1 = com.google.android.gms.cast.CastDevice.a0(r1)
            r0.f37266k = r1
            return
    }

    @Override // p060ce.AbstractC3209i
    public final void f(android.os.Bundle r1) {
            r0 = this;
            r0.q(r1)
            return
    }

    @Override // p060ce.AbstractC3209i
    public final void g(android.os.Bundle r1) {
            r0 = this;
            r0.q(r1)
            return
    }

    @Override // p060ce.AbstractC3209i
    public final void h(android.os.Bundle r6) {
            r5 = this;
            com.google.android.gms.cast.CastDevice r6 = com.google.android.gms.cast.CastDevice.a0(r6)
            if (r6 == 0) goto L7d
            com.google.android.gms.cast.CastDevice r0 = r5.f37266k
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L7d
            java.lang.String r0 = r6.f52752d
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L25
            com.google.android.gms.cast.CastDevice r1 = r5.f37266k
            if (r1 == 0) goto L24
            java.lang.String r1 = r1.f52752d
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L25
        L24:
            r2 = r3
        L25:
            r5.f37266k = r6
            if (r3 == r2) goto L2c
            java.lang.String r0 = "unchanged"
            goto L2e
        L2c:
            java.lang.String r0 = "changed"
        L2e:
            java.lang.Object[] r6 = new java.lang.Object[]{r6, r0}
            java.lang.String r0 = "update to device (%s) with name %s"
            ge.b r1 = p060ce.C3205e.f37257n
            r1.a(r0, r6)
            if (r2 == 0) goto L7d
            com.google.android.gms.cast.CastDevice r6 = r5.f37266k
            if (r6 == 0) goto L7d
            ee.r r0 = r5.f37263h
            if (r0 == 0) goto L53
            java.lang.Object[] r1 = new java.lang.Object[]{r6}
            ge.b r2 = p104ee.r.f57290v
            java.lang.String r4 = "update Cast device to %s"
            r2.c(r4, r1)
            r0.f57304o = r6
            r0.b()
        L53:
            java.util.HashSet r6 = r5.f37259d
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r6)
            java.util.Iterator r6 = r0.iterator()
        L5e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r6.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onDeviceNameChanged()
            goto L5e
        L6e:
            com.google.android.gms.internal.cast.n5 r5 = r5.f37267m
            if (r5 == 0) goto L7d
            com.google.android.gms.internal.cast.G6 r5 = r5.f53215a
            com.google.android.gms.internal.cast.b r5 = r5.b()
            int r6 = r5.f53084u
            int r6 = r6 + r3
            r5.f53084u = r6
        L7d:
            return
    }

    public final com.google.android.gms.cast.CastDevice j() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            com.google.android.gms.cast.CastDevice r1 = r1.f37266k
            return r1
    }

    public final p082de.C4929h k() {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            de.h r1 = r1.f37265j
            return r1
    }

    public final double l() throws java.lang.IllegalStateException {
            r2 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.Q r2 = r2.f37264i
            if (r2 == 0) goto L15
            boolean r0 = r2.j()
            if (r0 == 0) goto L15
            r2.i()
            double r0 = r2.w
            return r0
        L15:
            r0 = 0
            return r0
    }

    public final void m(p038be.C3116e.c r2) {
            r1 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            if (r2 == 0) goto Lc
            java.util.HashSet r1 = r1.f37259d
            r1.remove(r2)
        Lc:
            return
    }

    public final void n(double r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            be.Q r2 = r2.f37264i
            if (r2 == 0) goto L54
            boolean r0 = r2.j()
            if (r0 == 0) goto L54
            boolean r0 = java.lang.Double.isInfinite(r3)
            if (r0 != 0) goto L33
            boolean r0 = java.lang.Double.isNaN(r3)
            if (r0 != 0) goto L33
            le.p$a r0 = p245le.AbstractC5411p.a()
            be.H r1 = new be.H
            r1.<init>(r2, r3)
            r0.f64446a = r1
            r3 = 8411(0x20db, float:1.1786E-41)
            r0.f64449d = r3
            le.P r3 = r0.a()
            r4 = 1
            r2.d(r4, r3)
            return
        L33:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = java.lang.String.valueOf(r3)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 17
            r1.<init>(r0)
            java.lang.String r0 = "Volume cannot be "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r2.<init>(r3)
            throw r2
        L54:
            return
    }

    public final void o(java.lang.String r4, Ve.k r5) {
            r3 = this;
            ge.b r0 = p060ce.C3205e.f37257n
            ce.v r1 = r3.f37260e
            if (r1 != 0) goto L7
            return
        L7:
            boolean r2 = r5.o()     // Catch: android.os.RemoteException -> La4
            if (r2 == 0) goto L8c
            java.lang.Object r5 = r5.k()     // Catch: android.os.RemoteException -> La4
            be.e$a r5 = (p038be.C3116e.a) r5     // Catch: android.os.RemoteException -> La4
            r3.l = r5     // Catch: android.os.RemoteException -> La4
            com.google.android.gms.common.api.Status r2 = r5.d()     // Catch: android.os.RemoteException -> La4
            if (r2 == 0) goto L73
            com.google.android.gms.common.api.Status r2 = r5.d()     // Catch: android.os.RemoteException -> La4
            boolean r2 = r2.a0()     // Catch: android.os.RemoteException -> La4
            if (r2 == 0) goto L73
            java.lang.String r2 = "%s() -> success result"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: android.os.RemoteException -> La4
            r0.a(r2, r4)     // Catch: android.os.RemoteException -> La4
            de.h r4 = new de.h     // Catch: android.os.RemoteException -> La4
            ge.q r2 = new ge.q     // Catch: android.os.RemoteException -> La4
            r2.<init>()     // Catch: android.os.RemoteException -> La4
            r4.<init>(r2)     // Catch: android.os.RemoteException -> La4
            r3.f37265j = r4     // Catch: android.os.RemoteException -> La4
            be.Q r2 = r3.f37264i     // Catch: android.os.RemoteException -> La4
            r4.w(r2)     // Catch: android.os.RemoteException -> La4
            de.h r4 = r3.f37265j     // Catch: android.os.RemoteException -> La4
            ce.U r2 = new ce.U     // Catch: android.os.RemoteException -> La4
            r2.<init>(r3)     // Catch: android.os.RemoteException -> La4
            r4.t(r2)     // Catch: android.os.RemoteException -> La4
            de.h r4 = r3.f37265j     // Catch: android.os.RemoteException -> La4
            r4.x()     // Catch: android.os.RemoteException -> La4
            ee.r r4 = r3.f37263h     // Catch: android.os.RemoteException -> La4
            de.h r2 = r3.f37265j     // Catch: android.os.RemoteException -> La4
            com.google.android.gms.cast.CastDevice r3 = r3.j()     // Catch: android.os.RemoteException -> La4
            r4.a(r2, r3)     // Catch: android.os.RemoteException -> La4
            be.d r3 = r5.L()     // Catch: android.os.RemoteException -> La4
            p283ne.C5538m.h(r3)     // Catch: android.os.RemoteException -> La4
            java.lang.String r4 = r5.r()     // Catch: android.os.RemoteException -> La4
            java.lang.String r2 = r5.f()     // Catch: android.os.RemoteException -> La4
            p283ne.C5538m.h(r2)     // Catch: android.os.RemoteException -> La4
            boolean r5 = r5.n()     // Catch: android.os.RemoteException -> La4
            r1.h1(r3, r4, r2, r5)     // Catch: android.os.RemoteException -> La4
            return
        L73:
            com.google.android.gms.common.api.Status r3 = r5.d()     // Catch: android.os.RemoteException -> La4
            if (r3 == 0) goto L9e
            java.lang.String r3 = "%s() -> failure result"
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch: android.os.RemoteException -> La4
            r0.a(r3, r4)     // Catch: android.os.RemoteException -> La4
            com.google.android.gms.common.api.Status r3 = r5.d()     // Catch: android.os.RemoteException -> La4
            int r3 = r3.f52827a     // Catch: android.os.RemoteException -> La4
            r1.q(r3)     // Catch: android.os.RemoteException -> La4
            return
        L8c:
            java.lang.Exception r3 = r5.j()     // Catch: android.os.RemoteException -> La4
            boolean r4 = r3 instanceof p227ke.b     // Catch: android.os.RemoteException -> La4
            if (r4 == 0) goto L9e
            ke.b r3 = (p227ke.b) r3     // Catch: android.os.RemoteException -> La4
            com.google.android.gms.common.api.Status r3 = r3.f62858a     // Catch: android.os.RemoteException -> La4
            int r3 = r3.f52827a     // Catch: android.os.RemoteException -> La4
            r1.q(r3)     // Catch: android.os.RemoteException -> La4
            return
        L9e:
            r3 = 2476(0x9ac, float:3.47E-42)
            r1.q(r3)     // Catch: android.os.RemoteException -> La4
            return
        La4:
            java.lang.Class<ce.v> r3 = p060ce.InterfaceC3221v.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r4 = "methods"
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}
            java.lang.String r4 = "Unable to call %s on %s."
            r0.b(r4, r3)
            return
    }

    public final void p(int r8) {
            r7 = this;
            ee.r r0 = r7.f37263h
            boolean r1 = r0.f57306q
            r2 = 1
            r3 = 0
            if (r1 != 0) goto La
            goto L86
        La:
            r1 = 0
            r0.f57306q = r1
            de.h r4 = r0.f57303n
            if (r4 == 0) goto L1f
            ee.q r5 = r0.f57302m
            java.lang.String r6 = "Must be called from the main thread."
            p283ne.C5538m.d(r6)
            if (r5 == 0) goto L1f
            java.util.concurrent.CopyOnWriteArrayList r4 = r4.f56840j
            r4.remove(r5)
        L1f:
            android.content.Context r4 = r0.f57291a
            java.lang.String r5 = "audio"
            java.lang.Object r4 = r4.getSystemService(r5)
            android.media.AudioManager r4 = (android.media.AudioManager) r4
            if (r4 == 0) goto L2e
            r4.abandonAudioFocus(r3)
        L2e:
            com.google.android.gms.internal.cast.Z r4 = r0.f57293c
            r4.j1(r3)
            ee.b r4 = r0.f57298h
            if (r4 == 0) goto L3c
            r4.b()
            r4.f57250e = r3
        L3c:
            ee.b r4 = r0.f57299i
            if (r4 == 0) goto L45
            r4.b()
            r4.f57250e = r3
        L45:
            android.support.v4.media.session.MediaSessionCompat r4 = r0.f57305p
            if (r4 == 0) goto L5e
            r4.c(r3, r3)
            android.support.v4.media.session.MediaSessionCompat r4 = r0.f57305p
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            android.support.v4.media.MediaMetadataCompat r6 = new android.support.v4.media.MediaMetadataCompat
            r6.<init>(r5)
            r4.d(r6)
            r0.d(r1, r3)
        L5e:
            android.support.v4.media.session.MediaSessionCompat r4 = r0.f57305p
            if (r4 == 0) goto L7a
            r4.b(r1)
            android.support.v4.media.session.MediaSessionCompat r1 = r0.f57305p
            android.support.v4.media.session.MediaSessionCompat$f r1 = r1.f29221a
            r1.f29240d = r2
            android.os.RemoteCallbackList<android.support.v4.media.session.a> r4 = r1.f29241e
            r4.kill()
            android.media.session.MediaSession r1 = r1.f29237a
            r1.setCallback(r3)
            r1.release()
            r0.f57305p = r3
        L7a:
            r0.f57303n = r3
            r0.f57304o = r3
            r0.h()
            if (r8 != 0) goto L86
            r0.j()
        L86:
            be.Q r8 = r7.f37264i
            if (r8 == 0) goto Lb8
            le.p$a r0 = p245le.AbstractC5411p.a()
            com.google.android.gms.internal.measurement.j2 r1 = com.google.android.gms.internal.measurement.C4625j2.f53785c
            r0.f64446a = r1
            r1 = 8403(0x20d3, float:1.1775E-41)
            r0.f64449d = r1
            le.P r0 = r0.a()
            r8.d(r2, r0)
            r8.h()
            be.P r0 = r8.l
            android.os.Looper r1 = r8.f62873g
            java.lang.String r2 = "castDeviceControllerListenerKey"
            le.h r0 = p245le.C5404i.a(r1, r0, r2)
            le.h$a r0 = r0.f64425c
            java.lang.String r1 = "Key must not be null"
            p283ne.C5538m.i(r0, r1)
            r1 = 8415(0x20df, float:1.1792E-41)
            r8.c(r0, r1)
            r7.f37264i = r3
        Lb8:
            r7.f37266k = r3
            de.h r8 = r7.f37265j
            if (r8 == 0) goto Lc3
            r8.w(r3)
            r7.f37265j = r3
        Lc3:
            return
    }

    public final void q(android.os.Bundle r7) {
            r6 = this;
            com.google.android.gms.cast.CastDevice r7 = com.google.android.gms.cast.CastDevice.a0(r7)
            r6.f37266k = r7
            r0 = 0
            if (r7 != 0) goto L56
            java.lang.String r7 = "Must be called from the main thread."
            p283ne.C5538m.d(r7)
            ge.b r7 = p060ce.AbstractC3209i.f37269b
            ce.D r6 = r6.f37270a
            java.lang.String r1 = "Unable to call %s on %s."
            java.lang.Class<ce.D> r2 = p060ce.D.class
            if (r6 == 0) goto L2a
            boolean r0 = r6.l()     // Catch: android.os.RemoteException -> L1d
            goto L2a
        L1d:
            java.lang.String r3 = r2.getSimpleName()
            java.lang.String r4 = "isResuming"
            java.lang.Object[] r3 = new java.lang.Object[]{r4, r3}
            r7.b(r1, r3)
        L2a:
            if (r0 == 0) goto L41
            if (r6 != 0) goto L2f
            goto L55
        L2f:
            r6.E()     // Catch: android.os.RemoteException -> L33
            goto L55
        L33:
            java.lang.String r6 = r2.getSimpleName()
            java.lang.String r0 = "notifyFailedToResumeSession"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}
            r7.b(r1, r6)
            goto L55
        L41:
            if (r6 != 0) goto L44
            goto L55
        L44:
            r6.x()     // Catch: android.os.RemoteException -> L48
            goto L55
        L48:
            java.lang.String r6 = r2.getSimpleName()
            java.lang.String r0 = "notifyFailedToStartSession"
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}
            r7.b(r1, r6)
        L55:
            return
        L56:
            be.Q r7 = r6.f37264i
            java.lang.String r1 = "castDeviceControllerListenerKey"
            r2 = 1
            r3 = 0
            if (r7 == 0) goto L8a
            le.p$a r4 = p245le.AbstractC5411p.a()
            com.google.android.gms.internal.measurement.j2 r5 = com.google.android.gms.internal.measurement.C4625j2.f53785c
            r4.f64446a = r5
            r5 = 8403(0x20d3, float:1.1775E-41)
            r4.f64449d = r5
            le.P r4 = r4.a()
            r7.d(r2, r4)
            r7.h()
            be.P r4 = r7.l
            android.os.Looper r5 = r7.f62873g
            le.h r4 = p245le.C5404i.a(r5, r4, r1)
            le.h$a r4 = r4.f64425c
            java.lang.String r5 = "Key must not be null"
            p283ne.C5538m.i(r4, r5)
            r5 = 8415(0x20df, float:1.1792E-41)
            r7.c(r4, r5)
            r6.f37264i = r3
        L8a:
            com.google.android.gms.cast.CastDevice r7 = r6.f37266k
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r4 = "Acquiring a connection to Google Play Services for %s"
            ge.b r5 = p060ce.C3205e.f37257n
            r5.a(r4, r7)
            com.google.android.gms.cast.CastDevice r7 = r6.f37266k
            p283ne.C5538m.h(r7)
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            ce.c r5 = r6.f37261f
            if (r5 != 0) goto La7
            r5 = r3
            goto La9
        La7:
            de.a r5 = r5.f37249f
        La9:
            if (r5 != 0) goto Lac
            goto Lae
        Lac:
            de.g r3 = r5.f56773d
        Lae:
            if (r5 == 0) goto Lb6
            boolean r5 = r5.f56774e
            if (r5 == 0) goto Lb6
            r5 = r2
            goto Lb7
        Lb6:
            r5 = r0
        Lb7:
            if (r3 == 0) goto Lba
            r0 = r2
        Lba:
            java.lang.String r2 = "com.google.android.gms.cast.EXTRA_CAST_FRAMEWORK_NOTIFICATION_ENABLED"
            r4.putBoolean(r2, r0)
            java.lang.String r0 = "com.google.android.gms.cast.EXTRA_CAST_REMOTE_CONTROL_NOTIFICATION_ENABLED"
            r4.putBoolean(r0, r5)
            com.google.android.gms.internal.cast.Z r0 = r6.f37262g
            boolean r2 = r0.A()
            java.lang.String r3 = "com.google.android.gms.cast.EXTRA_CAST_ALWAYS_FOLLOW_SESSION_ENABLED"
            r4.putBoolean(r3, r2)
            boolean r0 = r0.l
            java.lang.String r2 = "com.google.android.gms.cast.EXTRA_USE_ROUTE_CONNECTION"
            r4.putBoolean(r2, r0)
            be.e$b$a r0 = new be.e$b$a
            ce.W r2 = new ce.W
            r2.<init>(r6)
            r0.<init>(r7, r2)
            r0.f35994c = r4
            be.e$b r7 = new be.e$b
            r7.<init>(r0)
            int r0 = p038be.C3116e.f35987a
            be.Q r0 = new be.Q
            android.content.Context r2 = r6.f37258c
            r0.<init>(r2, r7)
            ce.X r7 = new ce.X
            r7.<init>(r6)
            java.util.List r2 = r0.f35937F
            r2.add(r7)
            r6.f37264i = r0
            be.P r6 = r0.l
            android.os.Looper r7 = r0.f62873g
            le.h r6 = p245le.C5404i.a(r7, r6, r1)
            le.m$a r7 = new le.m$a
            r7.<init>()
            E1.S r1 = new E1.S
            r1.<init>(r0)
            Ei.N r2 = Ei.N.f3418a
            r3 = 2
            r0.f35938G = r3
            r7.f64440c = r6
            r7.f64438a = r1
            r7.f64439b = r2
            je.d r6 = p038be.A.f35895a
            je.d[] r6 = new p206je.C5157d[]{r6}
            r7.f64441d = r6
            r6 = 8428(0x20ec, float:1.181E-41)
            r7.f64442e = r6
            le.m r6 = r7.a()
            r0.b(r6)
            return
    }
}
