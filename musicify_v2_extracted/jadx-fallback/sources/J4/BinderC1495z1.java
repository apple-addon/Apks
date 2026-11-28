package J4;

/* JADX INFO: renamed from: J4.z1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC1495z1 extends J4.InterfaceC1449q.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.ref.WeakReference<J4.C1391e1> f9149f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f9150g;

    /* JADX INFO: renamed from: J4.z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<T extends J4.C1391e1> {
        void f(T r1);
    }

    public BinderC1495z1(J4.C1391e1 r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "androidx.media3.session.IMediaController"
            r1.attachInterface(r1, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f9149f = r0
            r2 = -1
            r1.f9150g = r2
            return
    }

    public final <T extends J4.C1391e1> void A(J4.BinderC1495z1.a<T> r5) {
            r4 = this;
            long r0 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.e1> r4 = r4.f9149f     // Catch: java.lang.Throwable -> L24
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L24
            J4.e1 r4 = (J4.C1391e1) r4     // Catch: java.lang.Throwable -> L24
            if (r4 != 0) goto L12
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L12:
            J4.B r2 = r4.t0()     // Catch: java.lang.Throwable -> L24
            android.os.Handler r2 = r2.f7998e     // Catch: java.lang.Throwable -> L24
            J4.u1 r3 = new J4.u1     // Catch: java.lang.Throwable -> L24
            r3.<init>(r4, r5)     // Catch: java.lang.Throwable -> L24
            C3.d0.S(r2, r3)     // Catch: java.lang.Throwable -> L24
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L24:
            r4 = move-exception
            android.os.Binder.restoreCallingIdentity(r0)
            throw r4
    }

    @Override // J4.InterfaceC1449q
    public final void B() {
            r1 = this;
            J4.w1 r0 = new J4.w1
            r0.<init>()
            r1.A(r0)
            return
    }

    @Override // J4.InterfaceC1449q
    @java.lang.Deprecated
    public final void C3(int r3, android.os.Bundle r4, boolean r5) {
            r2 = this;
            J4.m4$a r0 = new J4.m4$a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = J4.m4.a.f8822d
            r0.putBoolean(r1, r5)
            java.lang.String r5 = J4.m4.a.f8823e
            r1 = 1
            r0.putBoolean(r5, r1)
            r2.Q2(r3, r4, r0)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void G(int r5, java.util.List<android.os.Bundle> r6) {
            r4 = this;
            if (r6 != 0) goto L3
            goto L8
        L3:
            int r0 = r4.f9150g
            r1 = -1
            if (r0 != r1) goto L9
        L8:
            return
        L9:
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L39
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L39
            r0.<init>()     // Catch: java.lang.RuntimeException -> L39
            r1 = 0
        L11:
            int r2 = r6.size()     // Catch: java.lang.RuntimeException -> L39
            if (r1 >= r2) goto L2c
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.RuntimeException -> L39
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L39
            r2.getClass()     // Catch: java.lang.RuntimeException -> L39
            int r3 = r4.f9150g     // Catch: java.lang.RuntimeException -> L39
            J4.f r2 = J4.C1394f.i(r3, r2)     // Catch: java.lang.RuntimeException -> L39
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L39
            int r1 = r1 + 1
            goto L11
        L2c:
            Uf.l0 r6 = r0.g()     // Catch: java.lang.RuntimeException -> L39
            J4.s1 r0 = new J4.s1
            r0.<init>(r5, r6)
            r4.A(r0)
            return
        L39:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for CommandButton"
            C3.C1005x.h(r5, r4)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void J2(int r2, android.os.Bundle r3) {
            r1 = this;
            if (r3 != 0) goto L3
            return
        L3:
            z3.F$a r2 = z3.F.a.b(r3)     // Catch: java.lang.RuntimeException -> L11
            J3.g r3 = new J3.g
            r0 = 2
            r3.<init>(r2, r0)
            r1.A(r3)
            return
        L11:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for Commands"
            C3.C1005x.h(r2, r1)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void L1(int r1, android.os.Bundle r2) {
            r0 = this;
            if (r2 != 0) goto L3
            return
        L3:
            J4.v4 r2 = J4.v4.a(r2)     // Catch: java.lang.RuntimeException -> Lb
            r0.j1(r1, r2)
            return
        Lb:
            r0 = move-exception
            java.lang.String r1 = "Ignoring malformed Bundle for SessionResult"
            C3.C1005x.h(r1, r0)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void M2(int r2, android.os.Bundle r3) {
            r1 = this;
            if (r3 != 0) goto L3
            goto L8
        L3:
            int r2 = r1.f9150g
            r0 = -1
            if (r2 != r0) goto L9
        L8:
            return
        L9:
            J4.u4 r2 = J4.u4.b(r2, r3)     // Catch: java.lang.RuntimeException -> L16
            J4.H0 r3 = new J4.H0
            r3.<init>(r2)
            r1.A(r3)
            return
        L16:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for SessionPositionInfo"
            C3.C1005x.h(r2, r1)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void O2(int r1, int r2, android.os.Bundle r3, java.lang.String r4) {
            r0 = this;
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto Lc
            java.lang.String r0 = "onChildrenChanged(): Ignoring empty parentId"
            C3.C1005x.g(r0)
            return
        Lc:
            if (r2 >= 0) goto L14
            java.lang.String r0 = "onChildrenChanged(): Ignoring negative itemCount: "
            A3.f.f(r2, r0)
            return
        L14:
            if (r3 != 0) goto L18
            r1 = 0
            goto L1c
        L18:
            J4.A1$a r1 = J4.A1.a.a(r3)     // Catch: java.lang.RuntimeException -> L25
        L1c:
            J4.x1 r3 = new J4.x1
            r3.<init>(r4, r2, r1)
            r0.A(r3)
            return
        L25:
            r0 = move-exception
            java.lang.String r1 = "Ignoring malformed Bundle for LibraryParams"
            C3.C1005x.h(r1, r0)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void P2(int r2, android.os.Bundle r3, android.os.Bundle r4) {
            r1 = this;
            if (r3 == 0) goto L19
            if (r4 != 0) goto L5
            goto L19
        L5:
            J4.r4 r3 = J4.r4.a(r3)     // Catch: java.lang.RuntimeException -> L12
            J4.y1 r0 = new J4.y1
            r0.<init>(r2, r3, r4)
            r1.A(r0)
            return
        L12:
            r1 = move-exception
            java.lang.String r2 = "Ignoring malformed Bundle for SessionCommand"
            C3.C1005x.h(r2, r1)
            return
        L19:
            java.lang.String r1 = "Ignoring custom command with null args."
            C3.C1005x.g(r1)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void Q2(int r4, android.os.Bundle r5, android.os.Bundle r6) {
            r3 = this;
            if (r5 == 0) goto L37
            if (r6 != 0) goto L5
            goto L37
        L5:
            int r4 = r3.f9150g
            r0 = -1
            if (r4 != r0) goto Lb
            goto L37
        Lb:
            J4.m4 r4 = J4.m4.r(r4, r5)     // Catch: java.lang.RuntimeException -> L31
            J4.m4$a r5 = new J4.m4$a     // Catch: java.lang.RuntimeException -> L2a
            java.lang.String r0 = J4.m4.a.f8822d     // Catch: java.lang.RuntimeException -> L2a
            r1 = 0
            boolean r0 = r6.getBoolean(r0, r1)     // Catch: java.lang.RuntimeException -> L2a
            java.lang.String r2 = J4.m4.a.f8823e     // Catch: java.lang.RuntimeException -> L2a
            boolean r6 = r6.getBoolean(r2, r1)     // Catch: java.lang.RuntimeException -> L2a
            r5.<init>(r0, r6)     // Catch: java.lang.RuntimeException -> L2a
            J4.t1 r6 = new J4.t1
            r6.<init>(r4, r5)
            r3.A(r6)
            return
        L2a:
            r3 = move-exception
            java.lang.String r4 = "Ignoring malformed Bundle for BundlingExclusions"
            C3.C1005x.h(r4, r3)
            return
        L31:
            r3 = move-exception
            java.lang.String r4 = "Ignoring malformed Bundle for PlayerInfo"
            C3.C1005x.h(r4, r3)
        L37:
            return
    }

    @Override // J4.InterfaceC1449q
    public final void R0(int r5, java.util.List<android.os.Bundle> r6) {
            r4 = this;
            if (r6 != 0) goto L3
            goto L8
        L3:
            int r0 = r4.f9150g
            r1 = -1
            if (r0 != r1) goto L9
        L8:
            return
        L9:
            Uf.E$b r0 = Uf.E.f22670b     // Catch: java.lang.RuntimeException -> L39
            Uf.E$a r0 = new Uf.E$a     // Catch: java.lang.RuntimeException -> L39
            r0.<init>()     // Catch: java.lang.RuntimeException -> L39
            r1 = 0
        L11:
            int r2 = r6.size()     // Catch: java.lang.RuntimeException -> L39
            if (r1 >= r2) goto L2c
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.RuntimeException -> L39
            android.os.Bundle r2 = (android.os.Bundle) r2     // Catch: java.lang.RuntimeException -> L39
            r2.getClass()     // Catch: java.lang.RuntimeException -> L39
            int r3 = r4.f9150g     // Catch: java.lang.RuntimeException -> L39
            J4.f r2 = J4.C1394f.i(r3, r2)     // Catch: java.lang.RuntimeException -> L39
            r0.c(r2)     // Catch: java.lang.RuntimeException -> L39
            int r1 = r1 + 1
            goto L11
        L2c:
            Uf.l0 r6 = r0.g()     // Catch: java.lang.RuntimeException -> L39
            J4.q1 r0 = new J4.q1
            r0.<init>(r5, r6)
            r4.A(r0)
            return
        L39:
            r4 = move-exception
            java.lang.String r5 = "Ignoring malformed Bundle for CommandButton"
            C3.C1005x.h(r5, r4)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void W0(int r3, android.os.Bundle r4) {
            r2 = this;
            if (r4 != 0) goto L3
            goto L8
        L3:
            int r0 = r2.f9150g
            r1 = -1
            if (r0 != r1) goto L9
        L8:
            return
        L9:
            J4.u r4 = J4.C1468u.a(r0, r4)     // Catch: java.lang.RuntimeException -> L11
            r2.j1(r3, r4)
            return
        L11:
            r2 = move-exception
            java.lang.String r3 = "Ignoring malformed Bundle for LibraryResult"
            C3.C1005x.h(r3, r2)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void Y2(int r1, android.os.Bundle r2, android.os.Bundle r3) {
            r0 = this;
            if (r2 == 0) goto L23
            if (r3 != 0) goto L5
            goto L23
        L5:
            J4.s4 r1 = J4.s4.a(r2)     // Catch: java.lang.RuntimeException -> L1d
            z3.F$a r2 = z3.F.a.b(r3)     // Catch: java.lang.RuntimeException -> L16
            J4.P r3 = new J4.P
            r3.<init>(r1, r2)
            r0.A(r3)
            return
        L16:
            r0 = move-exception
            java.lang.String r1 = "Ignoring malformed Bundle for Commands"
            C3.C1005x.h(r1, r0)
            return
        L1d:
            r0 = move-exception
            java.lang.String r1 = "Ignoring malformed Bundle for SessionCommands"
            C3.C1005x.h(r1, r0)
        L23:
            return
    }

    public final <T> void j1(int r5, T r6) {
            r4 = this;
            long r0 = android.os.Binder.clearCallingIdentity()
            java.lang.ref.WeakReference<J4.e1> r4 = r4.f9149f     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L28
            J4.e1 r4 = (J4.C1391e1) r4     // Catch: java.lang.Throwable -> L28
            if (r4 != 0) goto L12
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L12:
            J4.q4 r2 = r4.f8498b     // Catch: java.lang.Throwable -> L28
            r2.d(r5, r6)     // Catch: java.lang.Throwable -> L28
            J4.B r6 = r4.t0()     // Catch: java.lang.Throwable -> L28
            J4.U0 r2 = new J4.U0     // Catch: java.lang.Throwable -> L28
            r3 = 0
            r2.<init>(r5, r3, r4)     // Catch: java.lang.Throwable -> L28
            r6.p0(r2)     // Catch: java.lang.Throwable -> L28
            android.os.Binder.restoreCallingIdentity(r0)
            return
        L28:
            r4 = move-exception
            android.os.Binder.restoreCallingIdentity(r0)
            throw r4
    }

    @Override // J4.InterfaceC1449q
    public final void o0(int r2, android.os.Bundle r3) {
            r1 = this;
            if (r3 != 0) goto L3
            return
        L3:
            J4.m r2 = J4.C1429m.a(r3)     // Catch: java.lang.RuntimeException -> L15
            int r3 = r2.f8730b
            r1.f9150g = r3
            J4.G0 r3 = new J4.G0
            r0 = 1
            r3.<init>(r2, r0)
            r1.A(r3)
            return
        L15:
            r2 = move-exception
            java.lang.String r3 = "Malformed Bundle for ConnectionResult. Disconnected from the session."
            C3.C1005x.h(r3, r2)
            r1.B()
            return
    }

    @Override // J4.InterfaceC1449q
    public final void t3(int r1, int r2, android.os.Bundle r3, java.lang.String r4) throws java.lang.RuntimeException {
            r0 = this;
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto Lc
            java.lang.String r0 = "onSearchResultChanged(): Ignoring empty query"
            C3.C1005x.g(r0)
            return
        Lc:
            if (r2 >= 0) goto L14
            java.lang.String r0 = "onSearchResultChanged(): Ignoring negative itemCount: "
            A3.f.f(r2, r0)
            return
        L14:
            if (r3 != 0) goto L18
            r1 = 0
            goto L1c
        L18:
            J4.A1$a r1 = J4.A1.a.a(r3)     // Catch: java.lang.RuntimeException -> L25
        L1c:
            J4.I r3 = new J4.I
            r3.<init>(r4, r2, r1)
            r0.A(r3)
            return
        L25:
            r0 = move-exception
            java.lang.String r1 = "Ignoring malformed Bundle for LibraryParams"
            C3.C1005x.h(r1, r0)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void w(int r1) {
            r0 = this;
            J3.l r1 = new J3.l
            r1.<init>()
            r0.A(r1)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void y(int r1, int r2, int r3) {
            r0 = this;
            J4.v1 r1 = new J4.v1
            r1.<init>(r2, r3)
            r0.A(r1)
            return
    }

    @Override // J4.InterfaceC1449q
    public final void z3(int r1, android.os.Bundle r2) {
            r0 = this;
            android.os.Bundle r1 = C3.d0.n(r2)
            if (r1 != 0) goto Lc
            java.lang.String r0 = "Ignoring null Bundle for extras"
            C3.C1005x.g(r0)
            return
        Lc:
            J4.U r2 = new J4.U
            r2.<init>(r1)
            r0.A(r2)
            return
    }
}
