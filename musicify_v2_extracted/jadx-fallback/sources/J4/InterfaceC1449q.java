package J4;

/* JADX INFO: renamed from: J4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1449q extends android.os.IInterface {

    /* JADX INFO: renamed from: J4.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements J4.InterfaceC1449q {

        /* JADX INFO: renamed from: J4.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0073a implements J4.InterfaceC1449q {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f8930f;

            @Override // J4.InterfaceC1449q
            public final void B() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1a
                    r1 = 0
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L1a
                    android.os.IBinder r4 = r4.f8930f     // Catch: java.lang.Throwable -> L1a
                    r1 = 1
                    r2 = 3006(0xbbe, float:4.212E-42)
                    r3 = 0
                    r4.transact(r2, r0, r3, r1)     // Catch: java.lang.Throwable -> L1a
                    r0.recycle()
                    return
                L1a:
                    r4 = move-exception
                    r0.recycle()
                    throw r4
            }

            @Override // J4.InterfaceC1449q
            public final void C3(int r3, android.os.Bundle r4, boolean r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1f
                    r3 = 3007(0xbbf, float:4.214E-42)
                    r4 = 0
                    r5 = 1
                    r2.transact(r3, r0, r4, r5)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void G(int r3, java.util.List<android.os.Bundle> r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1e
                    Uf.l0 r4 = (Uf.l0) r4     // Catch: java.lang.Throwable -> L1e
                    J4.InterfaceC1449q.b.b(r0, r4)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1e
                    r3 = 1
                    r4 = 3004(0xbbc, float:4.21E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1e
                    r0.recycle()
                    return
                L1e:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void J2(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3009(0xbc1, float:4.217E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void L1(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3002(0xbba, float:4.207E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void M2(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3008(0xbc0, float:4.215E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void O2(int r3, int r4, android.os.Bundle r5, java.lang.String r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeString(r6)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    J4.InterfaceC1449q.b.c(r0, r5)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 4001(0xfa1, float:5.607E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void P2(int r3, android.os.Bundle r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3005(0xbbd, float:4.211E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void Q2(int r3, android.os.Bundle r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3013(0xbc5, float:4.222E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void R0(int r3, java.util.List<android.os.Bundle> r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1e
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1e
                    Uf.l0 r4 = (Uf.l0) r4     // Catch: java.lang.Throwable -> L1e
                    J4.InterfaceC1449q.b.b(r0, r4)     // Catch: java.lang.Throwable -> L1e
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1e
                    r3 = 1
                    r4 = 3016(0xbc8, float:4.226E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1e
                    r0.recycle()
                    return
                L1e:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void W0(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3003(0xbbb, float:4.208E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void Y2(int r3, android.os.Bundle r4, android.os.Bundle r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1f
                    J4.InterfaceC1449q.b.c(r0, r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1f
                    r3 = 1
                    r4 = 3010(0xbc2, float:4.218E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f8930f
                    return r0
            }

            @Override // J4.InterfaceC1449q
            public final void o0(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3001(0xbb9, float:4.205E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void t3(int r3, int r4, android.os.Bundle r5, java.lang.String r6) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L22
                    r0.writeString(r6)     // Catch: java.lang.Throwable -> L22
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L22
                    J4.InterfaceC1449q.b.c(r0, r5)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L22
                    r3 = 1
                    r4 = 4002(0xfa2, float:5.608E-42)
                    r5 = 0
                    r2.transact(r4, r0, r5, r3)     // Catch: java.lang.Throwable -> L22
                    r0.recycle()
                    return
                L22:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void w(int r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L19
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L19
                    android.os.IBinder r3 = r3.f8930f     // Catch: java.lang.Throwable -> L19
                    r4 = 0
                    r1 = 1
                    r2 = 3011(0xbc3, float:4.22E-42)
                    r3.transact(r2, r0, r4, r1)     // Catch: java.lang.Throwable -> L19
                    r0.recycle()
                    return
                L19:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // J4.InterfaceC1449q
            public final void y(int r3, int r4, int r5) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L1f
                    r0.writeInt(r5)     // Catch: java.lang.Throwable -> L1f
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1f
                    r3 = 0
                    r4 = 1
                    r5 = 3018(0xbca, float:4.229E-42)
                    r2.transact(r5, r0, r3, r4)     // Catch: java.lang.Throwable -> L1f
                    r0.recycle()
                    return
                L1f:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }

            @Override // J4.InterfaceC1449q
            public final void z3(int r3, android.os.Bundle r4) throws android.os.RemoteException {
                    r2 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "androidx.media3.session.IMediaController"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1c
                    r0.writeInt(r3)     // Catch: java.lang.Throwable -> L1c
                    J4.InterfaceC1449q.b.c(r0, r4)     // Catch: java.lang.Throwable -> L1c
                    android.os.IBinder r2 = r2.f8930f     // Catch: java.lang.Throwable -> L1c
                    r3 = 1
                    r4 = 3012(0xbc4, float:4.221E-42)
                    r1 = 0
                    r2.transact(r4, r0, r1, r3)     // Catch: java.lang.Throwable -> L1c
                    r0.recycle()
                    return
                L1c:
                    r2 = move-exception
                    r0.recycle()
                    throw r2
            }
        }

        public static J4.InterfaceC1449q s(android.os.IBinder r2) {
                if (r2 != 0) goto L4
                r2 = 0
                return r2
            L4:
                java.lang.String r0 = "androidx.media3.session.IMediaController"
                android.os.IInterface r0 = r2.queryLocalInterface(r0)
                if (r0 == 0) goto L13
                boolean r1 = r0 instanceof J4.InterfaceC1449q
                if (r1 == 0) goto L13
                J4.q r0 = (J4.InterfaceC1449q) r0
                return r0
            L13:
                J4.q$a$a r0 = new J4.q$a$a
                r0.<init>()
                r0.f8930f = r2
                return r0
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
                r3 = this;
                java.lang.String r0 = "androidx.media3.session.IMediaController"
                r1 = 1
                if (r4 < r1) goto Ld
                r2 = 16777215(0xffffff, float:2.3509886E-38)
                if (r4 > r2) goto Ld
                r5.enforceInterface(r0)
            Ld:
                r2 = 1598968902(0x5f4e5446, float:1.4867585E19)
                if (r4 != r2) goto L16
                r6.writeString(r0)
                return r1
            L16:
                r0 = 4001(0xfa1, float:5.607E-42)
                if (r4 == r0) goto L1c4
                r0 = 4002(0xfa2, float:5.608E-42)
                if (r4 == r0) goto L1aa
                switch(r4) {
                    case 3001: goto L198;
                    case 3002: goto L186;
                    case 3003: goto L174;
                    case 3004: goto L164;
                    case 3005: goto L14c;
                    case 3006: goto L143;
                    case 3007: goto L128;
                    case 3008: goto L116;
                    case 3009: goto L104;
                    case 3010: goto Lec;
                    case 3011: goto Le2;
                    case 3012: goto Ld0;
                    case 3013: goto Lb8;
                    case 3014: goto La1;
                    case 3015: goto L81;
                    case 3016: goto L71;
                    case 3017: goto L38;
                    case 3018: goto L26;
                    default: goto L21;
                }
            L21:
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L26:
                int r4 = r5.readInt()
                int r6 = r5.readInt()
                int r5 = r5.readInt()
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.y(r4, r6, r5)
                return r1
            L38:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r7 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r7 = (android.os.Bundle) r7
                java.lang.Object r0 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r0 = (android.os.Bundle) r0
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                if (r7 == 0) goto L6b
                if (r0 != 0) goto L57
                goto L6b
            L57:
                J4.r4 r6 = J4.r4.a(r7)     // Catch: java.lang.RuntimeException -> L64
                J4.r1 r7 = new J4.r1
                r7.<init>(r4, r6, r0, r5)
                r3.A(r7)
                goto La0
            L64:
                r3 = move-exception
                java.lang.String r4 = "Ignoring malformed Bundle for SessionCommand"
                C3.C1005x.h(r4, r3)
                goto La0
            L6b:
                java.lang.String r3 = "Ignoring custom command progress update with null args."
                C3.C1005x.g(r3)
                goto La0
            L71:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.util.ArrayList r5 = r5.createTypedArrayList(r6)
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.R0(r4, r5)
                return r1
            L81:
                r5.readInt()
                android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
                java.lang.Object r4 = J4.InterfaceC1449q.b.a(r5, r4)
                android.os.Bundle r4 = (android.os.Bundle) r4
                J4.z1 r3 = (J4.BinderC1495z1) r3
                J4.t4.a(r4)     // Catch: java.lang.RuntimeException -> L9a
                J3.j r4 = new J3.j
                r4.<init>()
                r3.A(r4)
                goto La0
            L9a:
                r3 = move-exception
                java.lang.String r4 = "Ignoring malformed Bundle for SessionError"
                C3.C1005x.h(r4, r3)
            La0:
                return r1
            La1:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.app.PendingIntent.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.app.PendingIntent r5 = (android.app.PendingIntent) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                J4.S r6 = new J4.S
                r6.<init>(r4, r5)
                r3.A(r6)
                return r1
            Lb8:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r7 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r7 = (android.os.Bundle) r7
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.Q2(r4, r7, r5)
                return r1
            Ld0:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.z3(r4, r5)
                return r1
            Le2:
                int r4 = r5.readInt()
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.w(r4)
                return r1
            Lec:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r7 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r7 = (android.os.Bundle) r7
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.Y2(r4, r7, r5)
                return r1
            L104:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.J2(r4, r5)
                return r1
            L116:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.M2(r4, r5)
                return r1
            L128:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r6 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r6 = (android.os.Bundle) r6
                int r5 = r5.readInt()
                if (r5 == 0) goto L13c
                r5 = r1
                goto L13d
            L13c:
                r5 = 0
            L13d:
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.C3(r4, r6, r5)
                return r1
            L143:
                r5.readInt()
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.B()
                return r1
            L14c:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r7 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r7 = (android.os.Bundle) r7
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.P2(r4, r7, r5)
                return r1
            L164:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.util.ArrayList r5 = r5.createTypedArrayList(r6)
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.G(r4, r5)
                return r1
            L174:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.W0(r4, r5)
                return r1
            L186:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.L1(r4, r5)
                return r1
            L198:
                int r4 = r5.readInt()
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r6)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.o0(r4, r5)
                return r1
            L1aa:
                int r4 = r5.readInt()
                java.lang.String r6 = r5.readString()
                int r7 = r5.readInt()
                android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r0)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.t3(r4, r7, r5, r6)
                return r1
            L1c4:
                int r4 = r5.readInt()
                java.lang.String r6 = r5.readString()
                int r7 = r5.readInt()
                android.os.Parcelable$Creator r0 = android.os.Bundle.CREATOR
                java.lang.Object r5 = J4.InterfaceC1449q.b.a(r5, r0)
                android.os.Bundle r5 = (android.os.Bundle) r5
                J4.z1 r3 = (J4.BinderC1495z1) r3
                r3.O2(r4, r7, r5, r6)
                return r1
        }
    }

    /* JADX INFO: renamed from: J4.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static java.lang.Object a(android.os.Parcel r1, android.os.Parcelable.Creator r2) {
                int r0 = r1.readInt()
                if (r0 == 0) goto Lb
                java.lang.Object r1 = r2.createFromParcel(r1)
                return r1
            Lb:
                r1 = 0
                return r1
        }

        public static void b(android.os.Parcel r3, Uf.l0 r4) {
                if (r4 != 0) goto L7
                r4 = -1
                r3.writeInt(r4)
                return
            L7:
                int r0 = r4.f22822d
                r3.writeInt(r0)
                r1 = 0
            Ld:
                if (r1 >= r0) goto L1b
                java.lang.Object r2 = r4.get(r1)
                android.os.Parcelable r2 = (android.os.Parcelable) r2
                c(r3, r2)
                int r1 = r1 + 1
                goto Ld
            L1b:
                return
        }

        public static void c(android.os.Parcel r2, android.os.Parcelable r3) {
                r0 = 0
                if (r3 == 0) goto Lb
                r1 = 1
                r2.writeInt(r1)
                r3.writeToParcel(r2, r0)
                return
            Lb:
                r2.writeInt(r0)
                return
        }
    }

    void B() throws android.os.RemoteException;

    void C3(int r1, android.os.Bundle r2, boolean r3) throws android.os.RemoteException;

    void G(int r1, java.util.List<android.os.Bundle> r2) throws android.os.RemoteException;

    void J2(int r1, android.os.Bundle r2) throws android.os.RemoteException;

    void L1(int r1, android.os.Bundle r2) throws android.os.RemoteException;

    void M2(int r1, android.os.Bundle r2) throws android.os.RemoteException;

    void O2(int r1, int r2, android.os.Bundle r3, java.lang.String r4) throws android.os.RemoteException;

    void P2(int r1, android.os.Bundle r2, android.os.Bundle r3) throws android.os.RemoteException;

    void Q2(int r1, android.os.Bundle r2, android.os.Bundle r3) throws android.os.RemoteException;

    void R0(int r1, java.util.List<android.os.Bundle> r2) throws android.os.RemoteException;

    void W0(int r1, android.os.Bundle r2) throws android.os.RemoteException;

    void Y2(int r1, android.os.Bundle r2, android.os.Bundle r3) throws android.os.RemoteException;

    void o0(int r1, android.os.Bundle r2) throws android.os.RemoteException;

    void t3(int r1, int r2, android.os.Bundle r3, java.lang.String r4) throws android.os.RemoteException;

    void w(int r1) throws android.os.RemoteException;

    void y(int r1, int r2, int r3) throws android.os.RemoteException;

    void z3(int r1, android.os.Bundle r2) throws android.os.RemoteException;
}
