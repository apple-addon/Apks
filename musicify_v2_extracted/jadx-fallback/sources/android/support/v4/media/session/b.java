package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface b extends android.os.IInterface {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends android.os.Binder implements android.support.v4.media.session.b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f29276f = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0341a implements android.support.v4.media.session.b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f29277f;

            @Override // android.support.v4.media.session.b
            public final void X1(android.support.v4.media.session.a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    android.support.v4.media.session.a$a r4 = (android.support.v4.media.session.a.AbstractBinderC0339a) r4     // Catch: java.lang.Throwable -> L28
                    r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r3 = r3.f29277f     // Catch: java.lang.Throwable -> L28
                    r4 = 3
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L28
                    if (r3 != 0) goto L1e
                    int r3 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L28
                L1e:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return
                L28:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }

            @Override // android.support.v4.media.session.b
            public final android.app.PendingIntent Z() throws android.os.RemoteException {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f29277f
                    return r0
            }

            @Override // android.support.v4.media.session.b
            public final android.support.v4.media.MediaMetadataCompat getMetadata() throws android.os.RemoteException {
                    r0 = this;
                    r0 = 0
                    throw r0
            }

            @Override // android.support.v4.media.session.b
            public final android.support.v4.media.session.PlaybackStateCompat getPlaybackState() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L2c
                    android.os.IBinder r4 = r4.f29277f     // Catch: java.lang.Throwable -> L2c
                    r2 = 28
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L2c
                    if (r4 != 0) goto L1a
                    int r4 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L2c
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L2c
                    int r4 = r1.readInt()     // Catch: java.lang.Throwable -> L2c
                    if (r4 == 0) goto L2e
                    android.os.Parcelable$Creator<android.support.v4.media.session.PlaybackStateCompat> r4 = android.support.v4.media.session.PlaybackStateCompat.CREATOR     // Catch: java.lang.Throwable -> L2c
                    java.lang.Object r4 = r4.createFromParcel(r1)     // Catch: java.lang.Throwable -> L2c
                    android.support.v4.media.session.PlaybackStateCompat r4 = (android.support.v4.media.session.PlaybackStateCompat) r4     // Catch: java.lang.Throwable -> L2c
                    goto L2f
                L2c:
                    r4 = move-exception
                    goto L36
                L2e:
                    r4 = 0
                L2f:
                    r1.recycle()
                    r0.recycle()
                    return r4
                L36:
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // android.support.v4.media.session.b
            public final void pause() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L24
                    android.os.IBinder r4 = r4.f29277f     // Catch: java.lang.Throwable -> L24
                    r2 = 18
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L24
                    if (r4 != 0) goto L1a
                    int r4 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L24
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L24
                    r1.recycle()
                    r0.recycle()
                    return
                L24:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // android.support.v4.media.session.b
            public final void play() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L24
                    android.os.IBinder r4 = r4.f29277f     // Catch: java.lang.Throwable -> L24
                    r2 = 13
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L24
                    if (r4 != 0) goto L1a
                    int r4 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L24
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L24
                    r1.recycle()
                    r0.recycle()
                    return
                L24:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // android.support.v4.media.session.b
            public final void stop() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L24
                    android.os.IBinder r4 = r4.f29277f     // Catch: java.lang.Throwable -> L24
                    r2 = 19
                    r3 = 0
                    boolean r4 = r4.transact(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L24
                    if (r4 != 0) goto L1a
                    int r4 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L24
                L1a:
                    r1.readException()     // Catch: java.lang.Throwable -> L24
                    r1.recycle()
                    r0.recycle()
                    return
                L24:
                    r4 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r4
            }

            @Override // android.support.v4.media.session.b
            public final void w2(android.support.v4.media.session.a r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    android.os.Parcel r1 = android.os.Parcel.obtain()
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    r0.writeInterfaceToken(r2)     // Catch: java.lang.Throwable -> L28
                    android.support.v4.media.session.a$a r4 = (android.support.v4.media.session.a.AbstractBinderC0339a) r4     // Catch: java.lang.Throwable -> L28
                    r0.writeStrongBinder(r4)     // Catch: java.lang.Throwable -> L28
                    android.os.IBinder r3 = r3.f29277f     // Catch: java.lang.Throwable -> L28
                    r4 = 4
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L28
                    if (r3 != 0) goto L1e
                    int r3 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L28
                L1e:
                    r1.readException()     // Catch: java.lang.Throwable -> L28
                    r1.recycle()
                    r0.recycle()
                    return
                L28:
                    r3 = move-exception
                    r1.recycle()
                    r0.recycle()
                    throw r3
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r6, android.os.Parcel r7, android.os.Parcel r8, int r9) throws android.os.RemoteException {
                r5 = this;
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                r1 = 1
                java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                if (r6 == r0) goto L41e
                java.lang.String r0 = "android.support.v4.media.session.IMediaControllerCallback"
                r3 = 0
                r4 = 0
                switch(r6) {
                    case 1: goto L3f1;
                    case 2: goto L3d4;
                    case 3: goto L3ae;
                    case 4: goto L388;
                    case 5: goto L37a;
                    case 6: goto L36c;
                    case 7: goto L35e;
                    case 8: goto L347;
                    case 9: goto L339;
                    case 10: goto L322;
                    case 11: goto L30d;
                    case 12: goto L2f8;
                    case 13: goto L2ee;
                    case 14: goto L2d1;
                    case 15: goto L2b4;
                    case 16: goto L28b;
                    case 17: goto L27d;
                    case 18: goto L273;
                    case 19: goto L269;
                    case 20: goto L25f;
                    case 21: goto L255;
                    case 22: goto L24b;
                    case 23: goto L241;
                    case 24: goto L233;
                    case 25: goto L21a;
                    case 26: goto L1fd;
                    case 27: goto L1e4;
                    case 28: goto L1cd;
                    case 29: goto L1c3;
                    case 30: goto L1ac;
                    case 31: goto L195;
                    case 32: goto L18b;
                    case 33: goto L181;
                    case 34: goto L164;
                    case 35: goto L147;
                    case 36: goto L11e;
                    case 37: goto L114;
                    case 38: goto L10a;
                    case 39: goto Lfc;
                    case 40: goto Lf2;
                    case 41: goto Ld9;
                    case 42: goto Lbc;
                    case 43: goto La3;
                    case 44: goto L95;
                    case 45: goto L8b;
                    case 46: goto L7a;
                    case 47: goto L70;
                    case 48: goto L62;
                    case 49: goto L54;
                    case 50: goto L3d;
                    case 51: goto L14;
                    default: goto Lf;
                }
            Lf:
                boolean r5 = super.onTransact(r6, r7, r8, r9)
                return r5
            L14:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L26
                android.os.Parcelable$Creator<android.support.v4.media.RatingCompat> r6 = android.support.v4.media.RatingCompat.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                android.support.v4.media.RatingCompat r6 = (android.support.v4.media.RatingCompat) r6
                goto L27
            L26:
                r6 = r3
            L27:
                int r9 = r7.readInt()
                if (r9 == 0) goto L36
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L36:
                r5.X0(r6, r3)
                r8.writeNoException()
                return r1
            L3d:
                r7.enforceInterface(r2)
                android.os.Bundle r5 = r5.r0()
                r8.writeNoException()
                if (r5 == 0) goto L50
                r8.writeInt(r1)
                r5.writeToParcel(r8, r1)
                return r1
            L50:
                r8.writeInt(r4)
                return r1
            L54:
                r7.enforceInterface(r2)
                float r6 = r7.readFloat()
                r5.j(r6)
                r8.writeNoException()
                return r1
            L62:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                r5.setShuffleMode(r6)
                r8.writeNoException()
                return r1
            L70:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeInt(r4)
                return r1
            L7a:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L84
                r4 = r1
            L84:
                r5.a3(r4)
                r8.writeNoException()
                return r1
            L8b:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeInt(r4)
                return r1
            L95:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                r5.i1(r6)
                r8.writeNoException()
                return r1
            La3:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto Lb5
                android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r6 = android.support.v4.media.MediaDescriptionCompat.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r3 = r6
                android.support.v4.media.MediaDescriptionCompat r3 = (android.support.v4.media.MediaDescriptionCompat) r3
            Lb5:
                r5.f2(r3)
                r8.writeNoException()
                return r1
            Lbc:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto Lce
                android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r6 = android.support.v4.media.MediaDescriptionCompat.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r3 = r6
                android.support.v4.media.MediaDescriptionCompat r3 = (android.support.v4.media.MediaDescriptionCompat) r3
            Lce:
                int r6 = r7.readInt()
                r5.Z0(r3, r6)
                r8.writeNoException()
                return r1
            Ld9:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto Leb
                android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r6 = android.support.v4.media.MediaDescriptionCompat.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r3 = r6
                android.support.v4.media.MediaDescriptionCompat r3 = (android.support.v4.media.MediaDescriptionCompat) r3
            Leb:
                r5.h2(r3)
                r8.writeNoException()
                return r1
            Lf2:
                r7.enforceInterface(r2)
                r7.readInt()
                r8.writeNoException()
                return r1
            Lfc:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                r5.setRepeatMode(r6)
                r8.writeNoException()
                return r1
            L10a:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeInt(r4)
                return r1
            L114:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeInt(r4)
                return r1
            L11e:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L130
                android.os.Parcelable$Creator r6 = android.net.Uri.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                android.net.Uri r6 = (android.net.Uri) r6
                goto L131
            L130:
                r6 = r3
            L131:
                int r9 = r7.readInt()
                if (r9 == 0) goto L140
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L140:
                r5.N(r6, r3)
                r8.writeNoException()
                return r1
            L147:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L15d
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L15d:
                r5.j2(r6, r3)
                r8.writeNoException()
                return r1
            L164:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L17a
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L17a:
                r5.q0(r6, r3)
                r8.writeNoException()
                return r1
            L181:
                r7.enforceInterface(r2)
                r5.prepare()
                r8.writeNoException()
                return r1
            L18b:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeInt(r4)
                return r1
            L195:
                r7.enforceInterface(r2)
                android.os.Bundle r5 = r5.u()
                r8.writeNoException()
                if (r5 == 0) goto L1a8
                r8.writeInt(r1)
                r5.writeToParcel(r8, r1)
                return r1
            L1a8:
                r8.writeInt(r4)
                return r1
            L1ac:
                r7.enforceInterface(r2)
                java.lang.CharSequence r5 = r5.v2()
                r8.writeNoException()
                if (r5 == 0) goto L1bf
                r8.writeInt(r1)
                android.text.TextUtils.writeToParcel(r5, r8, r1)
                return r1
            L1bf:
                r8.writeInt(r4)
                return r1
            L1c3:
                r7.enforceInterface(r2)
                r8.writeNoException()
                r8.writeTypedList(r3)
                return r1
            L1cd:
                r7.enforceInterface(r2)
                android.support.v4.media.session.PlaybackStateCompat r5 = r5.getPlaybackState()
                r8.writeNoException()
                if (r5 == 0) goto L1e0
                r8.writeInt(r1)
                r5.writeToParcel(r8, r1)
                return r1
            L1e0:
                r8.writeInt(r4)
                return r1
            L1e4:
                r7.enforceInterface(r2)
                android.support.v4.media.MediaMetadataCompat r5 = r5.getMetadata()
                r8.writeNoException()
                if (r5 == 0) goto L1f9
                r8.writeInt(r1)
                android.os.Bundle r5 = r5.f29199a
                r8.writeBundle(r5)
                return r1
            L1f9:
                r8.writeInt(r4)
                return r1
            L1fd:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L213
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L213:
                r5.K(r6, r3)
                r8.writeNoException()
                return r1
            L21a:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L22c
                android.os.Parcelable$Creator<android.support.v4.media.RatingCompat> r6 = android.support.v4.media.RatingCompat.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r3 = r6
                android.support.v4.media.RatingCompat r3 = (android.support.v4.media.RatingCompat) r3
            L22c:
                r5.b2(r3)
                r8.writeNoException()
                return r1
            L233:
                r7.enforceInterface(r2)
                long r6 = r7.readLong()
                r5.seekTo(r6)
                r8.writeNoException()
                return r1
            L241:
                r7.enforceInterface(r2)
                r5.t()
                r8.writeNoException()
                return r1
            L24b:
                r7.enforceInterface(r2)
                r5.F2()
                r8.writeNoException()
                return r1
            L255:
                r7.enforceInterface(r2)
                r5.previous()
                r8.writeNoException()
                return r1
            L25f:
                r7.enforceInterface(r2)
                r5.next()
                r8.writeNoException()
                return r1
            L269:
                r7.enforceInterface(r2)
                r5.stop()
                r8.writeNoException()
                return r1
            L273:
                r7.enforceInterface(r2)
                r5.pause()
                r8.writeNoException()
                return r1
            L27d:
                r7.enforceInterface(r2)
                long r6 = r7.readLong()
                r5.x1(r6)
                r8.writeNoException()
                return r1
            L28b:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L29d
                android.os.Parcelable$Creator r6 = android.net.Uri.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                android.net.Uri r6 = (android.net.Uri) r6
                goto L29e
            L29d:
                r6 = r3
            L29e:
                int r9 = r7.readInt()
                if (r9 == 0) goto L2ad
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L2ad:
                r5.z0(r6, r3)
                r8.writeNoException()
                return r1
            L2b4:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L2ca
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L2ca:
                r5.v0(r6, r3)
                r8.writeNoException()
                return r1
            L2d1:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L2e7
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r7 = r9.createFromParcel(r7)
                r3 = r7
                android.os.Bundle r3 = (android.os.Bundle) r3
            L2e7:
                r5.u0(r6, r3)
                r8.writeNoException()
                return r1
            L2ee:
                r7.enforceInterface(r2)
                r5.play()
                r8.writeNoException()
                return r1
            L2f8:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                int r9 = r7.readInt()
                r7.readString()
                r5.D2(r6, r9)
                r8.writeNoException()
                return r1
            L30d:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                int r9 = r7.readInt()
                r7.readString()
                r5.q2(r6, r9)
                r8.writeNoException()
                return r1
            L322:
                r7.enforceInterface(r2)
                android.support.v4.media.session.ParcelableVolumeInfo r5 = r5.v3()
                r8.writeNoException()
                if (r5 == 0) goto L335
                r8.writeInt(r1)
                r5.writeToParcel(r8, r1)
                return r1
            L335:
                r8.writeInt(r4)
                return r1
            L339:
                r7.enforceInterface(r2)
                long r5 = r5.D()
                r8.writeNoException()
                r8.writeLong(r5)
                return r1
            L347:
                r7.enforceInterface(r2)
                android.app.PendingIntent r5 = r5.Z()
                r8.writeNoException()
                if (r5 == 0) goto L35a
                r8.writeInt(r1)
                r5.writeToParcel(r8, r1)
                return r1
            L35a:
                r8.writeInt(r4)
                return r1
            L35e:
                r7.enforceInterface(r2)
                java.lang.String r5 = r5.getTag()
                r8.writeNoException()
                r8.writeString(r5)
                return r1
            L36c:
                r7.enforceInterface(r2)
                java.lang.String r5 = r5.v()
                r8.writeNoException()
                r8.writeString(r5)
                return r1
            L37a:
                r7.enforceInterface(r2)
                boolean r5 = r5.g2()
                r8.writeNoException()
                r8.writeInt(r5)
                return r1
            L388:
                r7.enforceInterface(r2)
                android.os.IBinder r6 = r7.readStrongBinder()
                if (r6 != 0) goto L392
                goto L3a7
            L392:
                android.os.IInterface r7 = r6.queryLocalInterface(r0)
                if (r7 == 0) goto L3a0
                boolean r9 = r7 instanceof android.support.v4.media.session.a
                if (r9 == 0) goto L3a0
                r3 = r7
                android.support.v4.media.session.a r3 = (android.support.v4.media.session.a) r3
                goto L3a7
            L3a0:
                android.support.v4.media.session.a$a$a r3 = new android.support.v4.media.session.a$a$a
                r3.<init>()
                r3.f29275f = r6
            L3a7:
                r5.w2(r3)
                r8.writeNoException()
                return r1
            L3ae:
                r7.enforceInterface(r2)
                android.os.IBinder r6 = r7.readStrongBinder()
                if (r6 != 0) goto L3b8
                goto L3cd
            L3b8:
                android.os.IInterface r7 = r6.queryLocalInterface(r0)
                if (r7 == 0) goto L3c6
                boolean r9 = r7 instanceof android.support.v4.media.session.a
                if (r9 == 0) goto L3c6
                r3 = r7
                android.support.v4.media.session.a r3 = (android.support.v4.media.session.a) r3
                goto L3cd
            L3c6:
                android.support.v4.media.session.a$a$a r3 = new android.support.v4.media.session.a$a$a
                r3.<init>()
                r3.f29275f = r6
            L3cd:
                r5.X1(r3)
                r8.writeNoException()
                return r1
            L3d4:
                r7.enforceInterface(r2)
                int r6 = r7.readInt()
                if (r6 == 0) goto L3e6
                android.os.Parcelable$Creator r6 = android.view.KeyEvent.CREATOR
                java.lang.Object r6 = r6.createFromParcel(r7)
                r3 = r6
                android.view.KeyEvent r3 = (android.view.KeyEvent) r3
            L3e6:
                boolean r5 = r5.S0(r3)
                r8.writeNoException()
                r8.writeInt(r5)
                return r1
            L3f1:
                r7.enforceInterface(r2)
                java.lang.String r6 = r7.readString()
                int r9 = r7.readInt()
                if (r9 == 0) goto L407
                android.os.Parcelable$Creator r9 = android.os.Bundle.CREATOR
                java.lang.Object r9 = r9.createFromParcel(r7)
                android.os.Bundle r9 = (android.os.Bundle) r9
                goto L408
            L407:
                r9 = r3
            L408:
                int r0 = r7.readInt()
                if (r0 == 0) goto L417
                android.os.Parcelable$Creator<android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper> r0 = android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper.CREATOR
                java.lang.Object r7 = r0.createFromParcel(r7)
                r3 = r7
                android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper r3 = (android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper) r3
            L417:
                r5.o1(r6, r9, r3)
                r8.writeNoException()
                return r1
            L41e:
                r8.writeString(r2)
                return r1
        }
    }

    long D() throws android.os.RemoteException;

    void D2(int r1, int r2) throws android.os.RemoteException;

    void F2() throws android.os.RemoteException;

    void K(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException;

    void N(android.net.Uri r1, android.os.Bundle r2) throws android.os.RemoteException;

    boolean S0(android.view.KeyEvent r1) throws android.os.RemoteException;

    void X0(android.support.v4.media.RatingCompat r1, android.os.Bundle r2) throws android.os.RemoteException;

    void X1(android.support.v4.media.session.a r1) throws android.os.RemoteException;

    android.app.PendingIntent Z() throws android.os.RemoteException;

    void Z0(android.support.v4.media.MediaDescriptionCompat r1, int r2) throws android.os.RemoteException;

    void a3(boolean r1) throws android.os.RemoteException;

    void b2(android.support.v4.media.RatingCompat r1) throws android.os.RemoteException;

    void c0() throws android.os.RemoteException;

    void f2(android.support.v4.media.MediaDescriptionCompat r1) throws android.os.RemoteException;

    boolean g2() throws android.os.RemoteException;

    android.support.v4.media.MediaMetadataCompat getMetadata() throws android.os.RemoteException;

    android.support.v4.media.session.PlaybackStateCompat getPlaybackState() throws android.os.RemoteException;

    void getRepeatMode() throws android.os.RemoteException;

    void getShuffleMode() throws android.os.RemoteException;

    java.lang.String getTag() throws android.os.RemoteException;

    void h2(android.support.v4.media.MediaDescriptionCompat r1) throws android.os.RemoteException;

    void i1(int r1) throws android.os.RemoteException;

    void j(float r1) throws android.os.RemoteException;

    void j2(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException;

    void next() throws android.os.RemoteException;

    void o1(java.lang.String r1, android.os.Bundle r2, android.support.v4.media.session.MediaSessionCompat.ResultReceiverWrapper r3) throws android.os.RemoteException;

    void pause() throws android.os.RemoteException;

    void play() throws android.os.RemoteException;

    void prepare() throws android.os.RemoteException;

    void previous() throws android.os.RemoteException;

    void q0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException;

    void q2(int r1, int r2) throws android.os.RemoteException;

    void q3() throws android.os.RemoteException;

    void r() throws android.os.RemoteException;

    android.os.Bundle r0() throws android.os.RemoteException;

    void seekTo(long r1) throws android.os.RemoteException;

    void setRepeatMode(int r1) throws android.os.RemoteException;

    void setShuffleMode(int r1) throws android.os.RemoteException;

    void stop() throws android.os.RemoteException;

    void t() throws android.os.RemoteException;

    android.os.Bundle u() throws android.os.RemoteException;

    void u0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException;

    java.lang.String v() throws android.os.RemoteException;

    void v0(java.lang.String r1, android.os.Bundle r2) throws android.os.RemoteException;

    java.lang.CharSequence v2() throws android.os.RemoteException;

    android.support.v4.media.session.ParcelableVolumeInfo v3() throws android.os.RemoteException;

    void w2(android.support.v4.media.session.a r1) throws android.os.RemoteException;

    void x1(long r1) throws android.os.RemoteException;

    void z0(android.net.Uri r1, android.os.Bundle r2) throws android.os.RemoteException;
}
