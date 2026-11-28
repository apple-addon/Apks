package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a extends android.os.IInterface {

    /* JADX INFO: renamed from: android.support.v4.media.session.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0339a extends android.os.Binder implements android.support.v4.media.session.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f29274f = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0340a implements android.support.v4.media.session.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public android.os.IBinder f29275f;

            @Override // android.support.v4.media.session.a
            public final void I3(android.support.v4.media.session.PlaybackStateCompat r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L14
                    r1 = 0
                    r2 = 1
                    if (r4 == 0) goto L16
                    r0.writeInt(r2)     // Catch: java.lang.Throwable -> L14
                    r4.writeToParcel(r0, r1)     // Catch: java.lang.Throwable -> L14
                    goto L19
                L14:
                    r3 = move-exception
                    goto L29
                L16:
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L14
                L19:
                    android.os.IBinder r3 = r3.f29275f     // Catch: java.lang.Throwable -> L14
                    r4 = 3
                    r1 = 0
                    boolean r3 = r3.transact(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L14
                    if (r3 != 0) goto L25
                    int r3 = android.support.v4.media.session.a.AbstractBinderC0339a.f29274f     // Catch: java.lang.Throwable -> L14
                L25:
                    r0.recycle()
                    return
                L29:
                    r0.recycle()
                    throw r3
            }

            @Override // android.support.v4.media.session.a
            public final void P1(android.support.v4.media.session.ParcelableVolumeInfo r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L22
                    r1 = 1
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L22
                    r2 = 0
                    r4.writeToParcel(r0, r2)     // Catch: java.lang.Throwable -> L22
                    android.os.IBinder r3 = r3.f29275f     // Catch: java.lang.Throwable -> L22
                    r4 = 8
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r2, r1)     // Catch: java.lang.Throwable -> L22
                    if (r3 != 0) goto L1e
                    int r3 = android.support.v4.media.session.a.AbstractBinderC0339a.f29274f     // Catch: java.lang.Throwable -> L22
                L1e:
                    r0.recycle()
                    return
                L22:
                    r3 = move-exception
                    r0.recycle()
                    throw r3
            }

            @Override // android.support.v4.media.session.a
            public final void Y0() throws android.os.RemoteException {
                    r4 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L1a
                    android.os.IBinder r4 = r4.f29275f     // Catch: java.lang.Throwable -> L1a
                    r1 = 0
                    r2 = 1
                    r3 = 2
                    boolean r4 = r4.transact(r3, r0, r1, r2)     // Catch: java.lang.Throwable -> L1a
                    if (r4 != 0) goto L16
                    int r4 = android.support.v4.media.session.a.AbstractBinderC0339a.f29274f     // Catch: java.lang.Throwable -> L1a
                L16:
                    r0.recycle()
                    return
                L1a:
                    r4 = move-exception
                    r0.recycle()
                    throw r4
            }

            @Override // android.support.v4.media.session.a
            public final void a1(android.support.v4.media.MediaMetadataCompat r4) throws android.os.RemoteException {
                    r3 = this;
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    java.lang.String r1 = "android.support.v4.media.session.IMediaControllerCallback"
                    r0.writeInterfaceToken(r1)     // Catch: java.lang.Throwable -> L15
                    r1 = 1
                    if (r4 == 0) goto L17
                    r0.writeInt(r1)     // Catch: java.lang.Throwable -> L15
                    android.os.Bundle r4 = r4.f29199a     // Catch: java.lang.Throwable -> L15
                    r0.writeBundle(r4)     // Catch: java.lang.Throwable -> L15
                    goto L1b
                L15:
                    r3 = move-exception
                    goto L2b
                L17:
                    r4 = 0
                    r0.writeInt(r4)     // Catch: java.lang.Throwable -> L15
                L1b:
                    android.os.IBinder r3 = r3.f29275f     // Catch: java.lang.Throwable -> L15
                    r4 = 4
                    r2 = 0
                    boolean r3 = r3.transact(r4, r0, r2, r1)     // Catch: java.lang.Throwable -> L15
                    if (r3 != 0) goto L27
                    int r3 = android.support.v4.media.session.a.AbstractBinderC0339a.f29274f     // Catch: java.lang.Throwable -> L15
                L27:
                    r0.recycle()
                    return
                L2b:
                    r0.recycle()
                    throw r3
            }

            @Override // android.os.IInterface
            public final android.os.IBinder asBinder() {
                    r0 = this;
                    android.os.IBinder r0 = r0.f29275f
                    return r0
            }

            @Override // android.support.v4.media.session.a
            public final void n2(android.os.Bundle r1) throws android.os.RemoteException {
                    r0 = this;
                    r0 = 0
                    throw r0
            }
        }

        @Override // android.os.IInterface
        public final android.os.IBinder asBinder() {
                r0 = this;
                return r0
        }

        @Override // android.os.Binder
        public final boolean onTransact(int r4, android.os.Parcel r5, android.os.Parcel r6, int r7) throws android.os.RemoteException {
                r3 = this;
                r0 = 1598968902(0x5f4e5446, float:1.4867585E19)
                r1 = 1
                java.lang.String r2 = "android.support.v4.media.session.IMediaControllerCallback"
                if (r4 == r0) goto L133
                r0 = 0
                switch(r4) {
                    case 1: goto L10d;
                    case 2: goto L106;
                    case 3: goto Lee;
                    case 4: goto Ld8;
                    case 5: goto Lcb;
                    case 6: goto Lb5;
                    case 7: goto L9f;
                    case 8: goto L89;
                    case 9: goto L6c;
                    case 10: goto L65;
                    case 11: goto L43;
                    case 12: goto L26;
                    case 13: goto L11;
                    default: goto Lc;
                }
            Lc:
                boolean r3 = super.onTransact(r4, r5, r6, r7)
                return r3
            L11:
                r5.enforceInterface(r2)
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r3 = r3.f29219g
                java.lang.Object r3 = r3.get()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                if (r3 == 0) goto L132
                r4 = 13
                r3.d(r4, r0, r0)
                return r1
            L26:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r3 = r3.f29219g
                java.lang.Object r3 = r3.get()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                if (r3 == 0) goto L132
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r5 = 12
                r3.d(r5, r4, r0)
                return r1
            L43:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto L4e
                r4 = r1
                goto L4f
            L4e:
                r4 = 0
            L4f:
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r3 = r3.f29219g
                java.lang.Object r3 = r3.get()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                if (r3 == 0) goto L132
                java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
                r5 = 11
                r3.d(r5, r4, r0)
                return r1
            L65:
                r5.enforceInterface(r2)
                r5.readInt()
                return r1
            L6c:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r3 = r3.f29219g
                java.lang.Object r3 = r3.get()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                if (r3 == 0) goto L132
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                r5 = 9
                r3.d(r5, r4, r0)
                return r1
            L89:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto L9b
                android.os.Parcelable$Creator<android.support.v4.media.session.ParcelableVolumeInfo> r4 = android.support.v4.media.session.ParcelableVolumeInfo.CREATOR
                java.lang.Object r4 = r4.createFromParcel(r5)
                r0 = r4
                android.support.v4.media.session.ParcelableVolumeInfo r0 = (android.support.v4.media.session.ParcelableVolumeInfo) r0
            L9b:
                r3.P1(r0)
                return r1
            L9f:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto Lb1
                android.os.Parcelable$Creator r4 = android.os.Bundle.CREATOR
                java.lang.Object r4 = r4.createFromParcel(r5)
                r0 = r4
                android.os.Bundle r0 = (android.os.Bundle) r0
            Lb1:
                r3.n2(r0)
                return r1
            Lb5:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto Lc7
                android.os.Parcelable$Creator r4 = android.text.TextUtils.CHAR_SEQUENCE_CREATOR
                java.lang.Object r4 = r4.createFromParcel(r5)
                r0 = r4
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            Lc7:
                r3.W2(r0)
                return r1
            Lcb:
                r5.enforceInterface(r2)
                android.os.Parcelable$Creator<android.support.v4.media.session.MediaSessionCompat$QueueItem> r4 = android.support.v4.media.session.MediaSessionCompat.QueueItem.CREATOR
                java.util.ArrayList r4 = r5.createTypedArrayList(r4)
                r3.p2(r4)
                return r1
            Ld8:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto Lea
                android.os.Parcelable$Creator<android.support.v4.media.MediaMetadataCompat> r4 = android.support.v4.media.MediaMetadataCompat.CREATOR
                java.lang.Object r4 = r4.createFromParcel(r5)
                r0 = r4
                android.support.v4.media.MediaMetadataCompat r0 = (android.support.v4.media.MediaMetadataCompat) r0
            Lea:
                r3.a1(r0)
                return r1
            Lee:
                r5.enforceInterface(r2)
                int r4 = r5.readInt()
                if (r4 == 0) goto L100
                android.os.Parcelable$Creator<android.support.v4.media.session.PlaybackStateCompat> r4 = android.support.v4.media.session.PlaybackStateCompat.CREATOR
                java.lang.Object r4 = r4.createFromParcel(r5)
                r0 = r4
                android.support.v4.media.session.PlaybackStateCompat r0 = (android.support.v4.media.session.PlaybackStateCompat) r0
            L100:
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                r3.I3(r0)
                return r1
            L106:
                r5.enforceInterface(r2)
                r3.Y0()
                return r1
            L10d:
                r5.enforceInterface(r2)
                java.lang.String r4 = r5.readString()
                int r6 = r5.readInt()
                if (r6 == 0) goto L123
                android.os.Parcelable$Creator r6 = android.os.Bundle.CREATOR
                java.lang.Object r5 = r6.createFromParcel(r5)
                r0 = r5
                android.os.Bundle r0 = (android.os.Bundle) r0
            L123:
                android.support.v4.media.session.MediaControllerCompat$a$c r3 = (android.support.v4.media.session.MediaControllerCompat.a.c) r3
                java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r3 = r3.f29219g
                java.lang.Object r3 = r3.get()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                if (r3 == 0) goto L132
                r3.d(r1, r4, r0)
            L132:
                return r1
            L133:
                r6.writeString(r2)
                return r1
        }
    }

    void I3(android.support.v4.media.session.PlaybackStateCompat r1) throws android.os.RemoteException;

    void P1(android.support.v4.media.session.ParcelableVolumeInfo r1) throws android.os.RemoteException;

    void W2(java.lang.CharSequence r1) throws android.os.RemoteException;

    void Y0() throws android.os.RemoteException;

    void a1(android.support.v4.media.MediaMetadataCompat r1) throws android.os.RemoteException;

    void n2(android.os.Bundle r1) throws android.os.RemoteException;

    void p2(java.util.ArrayList r1) throws android.os.RemoteException;
}
