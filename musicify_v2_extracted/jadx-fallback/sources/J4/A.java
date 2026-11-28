package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends J4.C1441o1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final java.util.HashMap<J4.A1.a, K4.C1624d> f7977t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final J4.C1483x f7978u;

    public A(android.content.Context r1, J4.C1483x r2, J4.w4 r3, android.os.Bundle r4, android.os.Looper r5, J4.C1389e r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7977t = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f7978u = r2
            Uf.m0 r0 = Uf.m0.f22823g
            return
    }

    @Override // J4.C1441o1
    public final J4.B h() {
            r0 = this;
            J4.x r0 = r0.f7978u
            return r0
    }

    @Override // J4.C1441o1, J4.B.b
    public final J4.s4 l0() {
            r4 = this;
            K4.d r0 = r4.f8851j
            if (r0 == 0) goto L36
            J4.o1$c r4 = r4.f8856p
            J4.s4 r4 = r4.f8864b
            r4.getClass()
            java.util.HashSet r0 = new java.util.HashSet
            Uf.L<J4.r4> r4 = r4.f9002a
            r0.<init>(r4)
            Uf.l0 r4 = J4.r4.f8985e
            r1 = 0
        L15:
            int r2 = r4.size()
            if (r1 >= r2) goto L30
            J4.r4 r2 = new J4.r4
            java.lang.Object r3 = r4.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2.<init>(r3)
            r0.add(r2)
            int r1 = r1 + 1
            goto L15
        L30:
            J4.s4 r4 = new J4.s4
            r4.<init>(r0)
            return r4
        L36:
            J4.o1$c r4 = r4.f8856p
            J4.s4 r4 = r4.f8864b
            return r4
    }

    @Override // J4.C1441o1, J4.B.b
    public final Zf.q<J4.v4> p0(J4.r4 r8, android.os.Bundle r9) {
            r7 = this;
            K4.d r0 = r7.f8851j
            J4.s4 r1 = r7.l0()
            r1.getClass()
            Uf.L<J4.r4> r1 = r1.f9002a
            boolean r1 = r1.contains(r8)
            if (r1 == 0) goto L16
            Zf.q r7 = super.p0(r8, r9)
            return r7
        L16:
            if (r0 == 0) goto Lc9
            Zf.v r1 = new Zf.v
            r1.<init>()
            java.lang.String r2 = r8.f8990b
            J4.z r3 = new J4.z
            r3.<init>(r7, r8, r9, r1)
            boolean r7 = android.text.TextUtils.isEmpty(r2)
            if (r7 != 0) goto Lc1
            K4.d$f r7 = r0.f10537a
            android.media.browse.MediaBrowser r8 = r7.f10546b
            boolean r8 = r8.isConnected()
            if (r8 == 0) goto La0
            K4.d$i r8 = r7.f10550f
            if (r8 != 0) goto L48
            java.lang.String r8 = "The connected service doesn't support sendCustomAction."
            C3.C1005x.f(r8)
            K4.d$a r7 = r7.f10548d
            K4.e r8 = new K4.e
            r8.<init>(r3, r2, r9)
            r7.post(r8)
            return r1
        L48:
            K4.d$d r0 = new K4.d$d
            K4.d$a r4 = r7.f10548d
            r0.<init>(r2, r9, r3, r4)
            android.os.Messenger r4 = r7.f10551g     // Catch: android.os.RemoteException -> L74
            r4.getClass()     // Catch: android.os.RemoteException -> L74
            android.os.Bundle r5 = new android.os.Bundle     // Catch: android.os.RemoteException -> L74
            r5.<init>()     // Catch: android.os.RemoteException -> L74
            java.lang.String r6 = "data_custom_action"
            r5.putString(r6, r2)     // Catch: android.os.RemoteException -> L74
            java.lang.String r6 = "data_custom_action_extras"
            r5.putBundle(r6, r9)     // Catch: android.os.RemoteException -> L74
            android.os.Parcelable$Creator<d.b> r6 = p067d.b.CREATOR     // Catch: android.os.RemoteException -> L74
            android.os.Parcelable r0 = K4.C1623c.a(r0, r6)     // Catch: android.os.RemoteException -> L74
            java.lang.String r6 = "data_result_receiver"
            r5.putParcelable(r6, r0)     // Catch: android.os.RemoteException -> L74
            r0 = 9
            r8.a(r0, r5, r4)     // Catch: android.os.RemoteException -> L74
            return r1
        L74:
            r8 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Remote error sending a custom action: action="
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r4 = ", extras="
            r0.append(r4)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.lang.Object r4 = C3.C1005x.f1832a
            monitor-enter(r4)
            C3.C1005x.a(r0, r8)     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9d
            K4.d$a r7 = r7.f10548d
            K4.f r8 = new K4.f
            r8.<init>(r3, r2, r9)
            r7.post(r8)
            return r1
        L9d:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9d
            throw r7
        La0:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Cannot send a custom action ("
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r0 = ") with extras "
            r8.append(r0)
            r8.append(r9)
            java.lang.String r9 = " because the browser is not connected to the service."
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        Lc1:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "action cannot be empty"
            r7.<init>(r8)
            throw r7
        Lc9:
            r7 = -4
            Zf.o r7 = F9.i.e(r7)
            return r7
    }

    @Override // J4.C1441o1, J4.B.b
    public final void release() {
            r3 = this;
            java.util.HashMap<J4.A1$a, K4.d> r0 = r3.f7977t
            java.util.Collection r1 = r0.values()
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r1.next()
            K4.d r2 = (K4.C1624d) r2
            r2.a()
            goto La
        L1a:
            r0.clear()
            super.release()
            return
    }
}
