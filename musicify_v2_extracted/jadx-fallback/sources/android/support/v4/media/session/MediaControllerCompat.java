package android.support.v4.media.session;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class MediaControllerCompat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21 f29205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @android.annotation.SuppressLint({"BanConcurrentHashMap"})
    public final java.util.concurrent.ConcurrentHashMap<android.support.v4.media.session.MediaControllerCompat.a, java.lang.Boolean> f29206b;

    /* JADX INFO: compiled from: MusicApp */
    public static class MediaControllerImplApi21 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.session.MediaController f29207a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f29208b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f29209c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.HashMap<android.support.v4.media.session.MediaControllerCompat.a, android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21.a> f29210d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.support.v4.media.session.MediaSessionCompat.Token f29211e;

        /* JADX INFO: compiled from: MusicApp */
        public static class ExtraBinderRequestResultReceiver extends android.os.ResultReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21> f29212a;

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int r5, android.os.Bundle r6) {
                    r4 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21> r4 = r4.f29212a
                    java.lang.Object r4 = r4.get()
                    android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r4 = (android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21) r4
                    if (r4 == 0) goto L57
                    if (r6 != 0) goto Ld
                    goto L57
                Ld:
                    java.lang.Object r5 = r4.f29208b
                    monitor-enter(r5)
                    android.support.v4.media.session.MediaSessionCompat$Token r0 = r4.f29211e     // Catch: java.lang.Throwable -> L4d
                    java.lang.String r1 = "android.support.v4.media.session.EXTRA_BINDER"
                    android.os.IBinder r1 = r6.getBinder(r1)     // Catch: java.lang.Throwable -> L4d
                    int r2 = android.support.v4.media.session.b.a.f29276f     // Catch: java.lang.Throwable -> L4d
                    if (r1 != 0) goto L1e
                    r1 = 0
                    goto L36
                L1e:
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    android.os.IInterface r2 = r1.queryLocalInterface(r2)     // Catch: java.lang.Throwable -> L4d
                    if (r2 == 0) goto L2e
                    boolean r3 = r2 instanceof android.support.v4.media.session.b     // Catch: java.lang.Throwable -> L4d
                    if (r3 == 0) goto L2e
                    r1 = r2
                    android.support.v4.media.session.b r1 = (android.support.v4.media.session.b) r1     // Catch: java.lang.Throwable -> L4d
                    goto L36
                L2e:
                    android.support.v4.media.session.b$a$a r2 = new android.support.v4.media.session.b$a$a     // Catch: java.lang.Throwable -> L4d
                    r2.<init>()     // Catch: java.lang.Throwable -> L4d
                    r2.f29277f = r1     // Catch: java.lang.Throwable -> L4d
                    r1 = r2
                L36:
                    java.lang.Object r2 = r0.f29227a     // Catch: java.lang.Throwable -> L4d
                    monitor-enter(r2)     // Catch: java.lang.Throwable -> L4d
                    r0.f29229c = r1     // Catch: java.lang.Throwable -> L52
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
                    android.support.v4.media.session.MediaSessionCompat$Token r0 = r4.f29211e     // Catch: java.lang.Throwable -> L4d
                    x5.d r6 = p471x5.a.a(r6)     // Catch: java.lang.Throwable -> L4d
                    java.lang.Object r1 = r0.f29227a     // Catch: java.lang.Throwable -> L4d
                    monitor-enter(r1)     // Catch: java.lang.Throwable -> L4d
                    r0.f29230d = r6     // Catch: java.lang.Throwable -> L4f
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
                    r4.a()     // Catch: java.lang.Throwable -> L4d
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L4d
                    return
                L4d:
                    r4 = move-exception
                    goto L55
                L4f:
                    r4 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L4f
                    throw r4     // Catch: java.lang.Throwable -> L4d
                L52:
                    r4 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
                    throw r4     // Catch: java.lang.Throwable -> L4d
                L55:
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L4d
                    throw r4
                L57:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends android.support.v4.media.session.MediaControllerCompat.a.c {
            @Override // android.support.v4.media.session.a
            public final void P1(android.support.v4.media.session.ParcelableVolumeInfo r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.a
            public final void W2(java.lang.CharSequence r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.a
            public final void Y0() throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.a
            public final void a1(android.support.v4.media.MediaMetadataCompat r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.a
            public final void n2(android.os.Bundle r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }

            @Override // android.support.v4.media.session.a
            public final void p2(java.util.ArrayList r1) throws android.os.RemoteException {
                    r0 = this;
                    java.lang.AssertionError r0 = new java.lang.AssertionError
                    r0.<init>()
                    throw r0
            }
        }

        public MediaControllerImplApi21(android.content.Context r3, android.support.v4.media.session.MediaSessionCompat.Token r4) {
                r2 = this;
                r2.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r2.f29208b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f29209c = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r2.f29210d = r0
                r2.f29211e = r4
                android.media.session.MediaController r0 = new android.media.session.MediaController
                java.lang.Object r1 = r4.f29228b
                android.media.session.MediaSession$Token r1 = (android.media.session.MediaSession.Token) r1
                r0.<init>(r3, r1)
                r2.f29207a = r0
                android.support.v4.media.session.b r3 = r4.a()
                if (r3 != 0) goto L3d
                android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver r3 = new android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver
                r4 = 0
                r3.<init>(r4)
                java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
                r1.<init>(r2)
                r3.f29212a = r1
                java.lang.String r2 = "android.support.v4.media.session.command.GET_EXTRA_BINDER"
                r0.sendCommand(r2, r4, r3)
            L3d:
                return
        }

        public final void a() {
                r6 = this;
                android.support.v4.media.session.MediaSessionCompat$Token r0 = r6.f29211e
                android.support.v4.media.session.b r1 = r0.a()
                if (r1 != 0) goto L9
                return
            L9:
                java.util.ArrayList r1 = r6.f29209c
                java.util.Iterator r2 = r1.iterator()
            Lf:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L35
                java.lang.Object r3 = r2.next()
                android.support.v4.media.session.MediaControllerCompat$a r3 = (android.support.v4.media.session.MediaControllerCompat.a) r3
                android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a r4 = new android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a
                r4.<init>(r3)
                java.util.HashMap<android.support.v4.media.session.MediaControllerCompat$a, android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a> r5 = r6.f29210d
                r5.put(r3, r4)
                r3.f29215c = r4
                android.support.v4.media.session.b r5 = r0.a()     // Catch: android.os.RemoteException -> L35
                r5.X1(r4)     // Catch: android.os.RemoteException -> L35
                r4 = 13
                r5 = 0
                r3.d(r4, r5, r5)
                goto Lf
            L35:
                r1.clear()
                return
        }

        public final void b(android.support.v4.media.session.MediaControllerCompat.a r4) {
                r3 = this;
                android.media.session.MediaController r0 = r3.f29207a
                android.support.v4.media.session.MediaControllerCompat$a$a r1 = r4.f29213a
                r0.unregisterCallback(r1)
                java.lang.Object r0 = r3.f29208b
                monitor-enter(r0)
                android.support.v4.media.session.MediaSessionCompat$Token r1 = r3.f29211e     // Catch: java.lang.Throwable -> L29
                android.support.v4.media.session.b r1 = r1.a()     // Catch: java.lang.Throwable -> L29
                if (r1 == 0) goto L2b
                java.util.HashMap<android.support.v4.media.session.MediaControllerCompat$a, android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a> r1 = r3.f29210d     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                java.lang.Object r1 = r1.remove(r4)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a r1 = (android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21.a) r1     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                if (r1 == 0) goto L30
                r2 = 0
                r4.f29215c = r2     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                android.support.v4.media.session.MediaSessionCompat$Token r3 = r3.f29211e     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                android.support.v4.media.session.b r3 = r3.a()     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                r3.w2(r1)     // Catch: java.lang.Throwable -> L29 android.os.RemoteException -> L30
                goto L30
            L29:
                r3 = move-exception
                goto L32
            L2b:
                java.util.ArrayList r3 = r3.f29209c     // Catch: java.lang.Throwable -> L29
                r3.remove(r4)     // Catch: java.lang.Throwable -> L29
            L30:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
                return
            L32:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L29
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements android.os.IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.support.v4.media.session.MediaControllerCompat.a.C0337a f29213a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public android.support.v4.media.session.MediaControllerCompat.a.b f29214b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21.a f29215c;

        /* JADX INFO: renamed from: android.support.v4.media.session.MediaControllerCompat$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0337a extends android.media.session.MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat.a> f29216a;

            public C0337a(android.support.v4.media.session.MediaControllerCompat.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f29216a = r0
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(android.media.session.MediaController.PlaybackInfo r1) {
                    r0 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r0 = r0.f29216a
                    java.lang.Object r0 = r0.get()
                    android.support.v4.media.session.MediaControllerCompat$a r0 = (android.support.v4.media.session.MediaControllerCompat.a) r0
                    if (r0 == 0) goto L1b
                    r1.getPlaybackType()
                    r1.getAudioAttributes()
                    androidx.media.AudioAttributesCompat r0 = new androidx.media.AudioAttributesCompat
                    r1.getVolumeControl()
                    r1.getMaxVolume()
                    r1.getCurrentVolume()
                L1b:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(android.os.Bundle r1) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat.a(r1)
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r0 = r0.f29216a
                    java.lang.Object r0 = r0.get()
                    android.support.v4.media.session.MediaControllerCompat$a r0 = (android.support.v4.media.session.MediaControllerCompat.a) r0
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(android.media.MediaMetadata r3) {
                    r2 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r2 = r2.f29216a
                    java.lang.Object r2 = r2.get()
                    android.support.v4.media.session.MediaControllerCompat$a r2 = (android.support.v4.media.session.MediaControllerCompat.a) r2
                    if (r2 == 0) goto L2b
                    F.a<java.lang.String, java.lang.Integer> r0 = android.support.v4.media.MediaMetadataCompat.f29195d
                    if (r3 == 0) goto L27
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    r1 = 0
                    r3.writeToParcel(r0, r1)
                    r0.setDataPosition(r1)
                    android.os.Parcelable$Creator<android.support.v4.media.MediaMetadataCompat> r1 = android.support.v4.media.MediaMetadataCompat.CREATOR
                    java.lang.Object r1 = r1.createFromParcel(r0)
                    android.support.v4.media.MediaMetadataCompat r1 = (android.support.v4.media.MediaMetadataCompat) r1
                    r0.recycle()
                    r1.f29200b = r3
                    goto L28
                L27:
                    r1 = 0
                L28:
                    r2.a(r1)
                L2b:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(android.media.session.PlaybackState r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r1 = r1.f29216a
                    java.lang.Object r1 = r1.get()
                    android.support.v4.media.session.MediaControllerCompat$a r1 = (android.support.v4.media.session.MediaControllerCompat.a) r1
                    if (r1 == 0) goto L16
                    android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a r0 = r1.f29215c
                    if (r0 == 0) goto Lf
                    goto L16
                Lf:
                    android.support.v4.media.session.PlaybackStateCompat r2 = android.support.v4.media.session.PlaybackStateCompat.a(r2)
                    r1.b(r2)
                L16:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(java.util.List<android.media.session.MediaSession.QueueItem> r5) {
                    r4 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r4 = r4.f29216a
                    java.lang.Object r4 = r4.get()
                    android.support.v4.media.session.MediaControllerCompat$a r4 = (android.support.v4.media.session.MediaControllerCompat.a) r4
                    if (r4 == 0) goto L3e
                    if (r5 == 0) goto L3e
                    java.util.ArrayList r4 = new java.util.ArrayList
                    int r0 = r5.size()
                    r4.<init>(r0)
                    java.util.Iterator r5 = r5.iterator()
                L19:
                    boolean r0 = r5.hasNext()
                    if (r0 == 0) goto L3e
                    java.lang.Object r0 = r5.next()
                    if (r0 == 0) goto L39
                    android.media.session.MediaSession$QueueItem r0 = (android.media.session.MediaSession.QueueItem) r0
                    android.media.MediaDescription r1 = android.support.v4.media.session.MediaSessionCompat.QueueItem.b.b(r0)
                    android.support.v4.media.MediaDescriptionCompat r1 = android.support.v4.media.MediaDescriptionCompat.a(r1)
                    long r2 = android.support.v4.media.session.MediaSessionCompat.QueueItem.b.c(r0)
                    android.support.v4.media.session.MediaSessionCompat$QueueItem r0 = new android.support.v4.media.session.MediaSessionCompat$QueueItem
                    r0.<init>(r1, r2)
                    goto L3a
                L39:
                    r0 = 0
                L3a:
                    r4.add(r0)
                    goto L19
                L3e:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(java.lang.CharSequence r1) {
                    r0 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r0 = r0.f29216a
                    java.lang.Object r0 = r0.get()
                    android.support.v4.media.session.MediaControllerCompat$a r0 = (android.support.v4.media.session.MediaControllerCompat.a) r0
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                    r0 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r0 = r0.f29216a
                    java.lang.Object r0 = r0.get()
                    android.support.v4.media.session.MediaControllerCompat$a r0 = (android.support.v4.media.session.MediaControllerCompat.a) r0
                    if (r0 == 0) goto Ld
                    r0.c()
                Ld:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r0 = r0.f29216a
                    java.lang.Object r0 = r0.get()
                    android.support.v4.media.session.MediaControllerCompat$a r0 = (android.support.v4.media.session.MediaControllerCompat.a) r0
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class b extends android.os.Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f29217a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ android.support.v4.media.session.MediaControllerCompat.a f29218b;

            public b(android.support.v4.media.session.MediaControllerCompat.a r1, android.os.Looper r2) {
                    r0 = this;
                    r0.f29218b = r1
                    r0.<init>(r2)
                    r1 = 0
                    r0.f29217a = r1
                    return
            }

            @Override // android.os.Handler
            public final void handleMessage(android.os.Message r2) {
                    r1 = this;
                    boolean r0 = r1.f29217a
                    if (r0 != 0) goto L5
                    goto Lc
                L5:
                    int r0 = r2.what
                    android.support.v4.media.session.MediaControllerCompat$a r1 = r1.f29218b
                    switch(r0) {
                        case 1: goto L69;
                        case 2: goto L61;
                        case 3: goto L59;
                        case 4: goto L51;
                        case 5: goto L49;
                        case 6: goto L41;
                        case 7: goto L36;
                        case 8: goto L32;
                        case 9: goto L27;
                        case 10: goto Lc;
                        case 11: goto L1c;
                        case 12: goto L11;
                        case 13: goto Ld;
                        default: goto Lc;
                    }
                Lc:
                    return
                Ld:
                    r1.getClass()
                    return
                L11:
                    java.lang.Object r2 = r2.obj
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    r2.getClass()
                    r1.getClass()
                    return
                L1c:
                    java.lang.Object r2 = r2.obj
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                    r2.getClass()
                    r1.getClass()
                    return
                L27:
                    java.lang.Object r2 = r2.obj
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    r2.getClass()
                    r1.getClass()
                    return
                L32:
                    r1.c()
                    return
                L36:
                    java.lang.Object r2 = r2.obj
                    android.os.Bundle r2 = (android.os.Bundle) r2
                    android.support.v4.media.session.MediaSessionCompat.a(r2)
                    r1.getClass()
                    return
                L41:
                    java.lang.Object r2 = r2.obj
                    java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                    r1.getClass()
                    return
                L49:
                    java.lang.Object r2 = r2.obj
                    java.util.List r2 = (java.util.List) r2
                    r1.getClass()
                    return
                L51:
                    java.lang.Object r2 = r2.obj
                    android.support.v4.media.session.MediaControllerCompat$c r2 = (android.support.v4.media.session.MediaControllerCompat.c) r2
                    r1.getClass()
                    return
                L59:
                    java.lang.Object r2 = r2.obj
                    android.support.v4.media.MediaMetadataCompat r2 = (android.support.v4.media.MediaMetadataCompat) r2
                    r1.a(r2)
                    return
                L61:
                    java.lang.Object r2 = r2.obj
                    android.support.v4.media.session.PlaybackStateCompat r2 = (android.support.v4.media.session.PlaybackStateCompat) r2
                    r1.b(r2)
                    return
                L69:
                    android.os.Bundle r0 = r2.getData()
                    android.support.v4.media.session.MediaSessionCompat.a(r0)
                    java.lang.Object r2 = r2.obj
                    java.lang.String r2 = (java.lang.String) r2
                    r1.getClass()
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c extends android.support.v4.media.session.a.AbstractBinderC0339a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat.a> f29219g;

            public c(android.support.v4.media.session.MediaControllerCompat.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = "android.support.v4.media.session.IMediaControllerCallback"
                    r1.attachInterface(r1, r0)
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f29219g = r0
                    return
            }

            @Override // android.support.v4.media.session.a
            public final void I3(android.support.v4.media.session.PlaybackStateCompat r3) throws android.os.RemoteException {
                    r2 = this;
                    java.lang.ref.WeakReference<android.support.v4.media.session.MediaControllerCompat$a> r2 = r2.f29219g
                    java.lang.Object r2 = r2.get()
                    android.support.v4.media.session.MediaControllerCompat$a r2 = (android.support.v4.media.session.MediaControllerCompat.a) r2
                    if (r2 == 0) goto Lf
                    r0 = 2
                    r1 = 0
                    r2.d(r0, r3, r1)
                Lf:
                    return
            }
        }

        public a() {
                r1 = this;
                r1.<init>()
                android.support.v4.media.session.MediaControllerCompat$a$a r0 = new android.support.v4.media.session.MediaControllerCompat$a$a
                r0.<init>(r1)
                r1.f29213a = r0
                return
        }

        public void a(android.support.v4.media.MediaMetadataCompat r1) {
                r0 = this;
                return
        }

        public void b(android.support.v4.media.session.PlaybackStateCompat r1) {
                r0 = this;
                return
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
                r2 = this;
                r0 = 8
                r1 = 0
                r2.d(r0, r1, r1)
                return
        }

        public void c() {
                r0 = this;
                return
        }

        public final void d(int r1, java.lang.Object r2, android.os.Bundle r3) {
                r0 = this;
                android.support.v4.media.session.MediaControllerCompat$a$b r0 = r0.f29214b
                if (r0 == 0) goto Le
                android.os.Message r0 = r0.obtainMessage(r1, r2)
                r0.setData(r3)
                r0.sendToTarget()
            Le:
                return
        }

        public final void e(android.os.Handler r2) {
                r1 = this;
                if (r2 != 0) goto L10
                android.support.v4.media.session.MediaControllerCompat$a$b r2 = r1.f29214b
                if (r2 == 0) goto Lf
                r0 = 0
                r2.f29217a = r0
                r0 = 0
                r2.removeCallbacksAndMessages(r0)
                r1.f29214b = r0
            Lf:
                return
            L10:
                android.support.v4.media.session.MediaControllerCompat$a$b r0 = new android.support.v4.media.session.MediaControllerCompat$a$b
                android.os.Looper r2 = r2.getLooper()
                r0.<init>(r1, r2)
                r1.f29214b = r0
                r1 = 1
                r0.f29217a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends android.support.v4.media.session.MediaControllerCompat.MediaControllerImplApi21 {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    public MediaControllerCompat(android.content.Context r2, android.support.v4.media.session.MediaSessionCompat.Token r3) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f29206b = r0
            if (r3 == 0) goto L14
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r0 = new android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21
            r0.<init>(r2, r3)
            r1.f29205a = r0
            return
        L14:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "sessionToken must not be null"
            r1.<init>(r2)
            throw r1
    }

    public MediaControllerCompat(android.content.Context r2, android.support.v4.media.session.MediaSessionCompat r3) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            r1.f29206b = r0
            if (r3 == 0) goto L18
            android.support.v4.media.session.MediaSessionCompat$f r3 = r3.f29221a
            android.support.v4.media.session.MediaSessionCompat$Token r3 = r3.f29238b
            android.support.v4.media.session.MediaControllerCompat$b r0 = new android.support.v4.media.session.MediaControllerCompat$b
            r0.<init>(r2, r3)
            r1.f29205a = r0
            return
        L18:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "session must not be null"
            r1.<init>(r2)
            throw r1
    }

    public static android.support.v4.media.session.MediaControllerCompat a(android.app.Activity r4) {
            android.view.Window r0 = r4.getWindow()
            android.view.View r0 = r0.getDecorView()
            r1 = 2131363689(0x7f0a0769, float:1.8347194E38)
            java.lang.Object r0 = r0.getTag(r1)
            boolean r1 = r0 instanceof android.support.v4.media.session.MediaControllerCompat
            if (r1 == 0) goto L16
            android.support.v4.media.session.MediaControllerCompat r0 = (android.support.v4.media.session.MediaControllerCompat) r0
            return r0
        L16:
            android.media.session.MediaController r0 = r4.getMediaController()
            r1 = 0
            if (r0 != 0) goto L1e
            return r1
        L1e:
            android.media.session.MediaSession$Token r0 = r0.getSessionToken()
            android.support.v4.media.session.MediaControllerCompat r2 = new android.support.v4.media.session.MediaControllerCompat
            if (r0 == 0) goto L2c
            android.support.v4.media.session.MediaSessionCompat$Token r3 = new android.support.v4.media.session.MediaSessionCompat$Token
            r3.<init>(r0, r1)
            r1 = r3
        L2c:
            r2.<init>(r4, r1)
            return r2
    }

    public final android.support.v4.media.MediaMetadataCompat b() {
            r2 = this;
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r2 = r2.f29205a
            android.media.session.MediaController r2 = r2.f29207a
            android.media.MediaMetadata r2 = r2.getMetadata()
            if (r2 == 0) goto L25
            F.a<java.lang.String, java.lang.Integer> r0 = android.support.v4.media.MediaMetadataCompat.f29195d
            android.os.Parcel r0 = android.os.Parcel.obtain()
            r1 = 0
            r2.writeToParcel(r0, r1)
            r0.setDataPosition(r1)
            android.os.Parcelable$Creator<android.support.v4.media.MediaMetadataCompat> r1 = android.support.v4.media.MediaMetadataCompat.CREATOR
            java.lang.Object r1 = r1.createFromParcel(r0)
            android.support.v4.media.MediaMetadataCompat r1 = (android.support.v4.media.MediaMetadataCompat) r1
            r0.recycle()
            r1.f29200b = r2
            return r1
        L25:
            r2 = 0
            return r2
    }

    public final android.support.v4.media.session.PlaybackStateCompat c() {
            r2 = this;
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r2 = r2.f29205a
            android.support.v4.media.session.MediaSessionCompat$Token r0 = r2.f29211e
            android.support.v4.media.session.b r1 = r0.a()
            if (r1 == 0) goto L13
            android.support.v4.media.session.b r0 = r0.a()     // Catch: android.os.RemoteException -> L13
            android.support.v4.media.session.PlaybackStateCompat r2 = r0.getPlaybackState()     // Catch: android.os.RemoteException -> L13
            return r2
        L13:
            android.media.session.MediaController r2 = r2.f29207a
            android.media.session.PlaybackState r2 = r2.getPlaybackState()
            if (r2 == 0) goto L20
            android.support.v4.media.session.PlaybackStateCompat r2 = android.support.v4.media.session.PlaybackStateCompat.a(r2)
            goto L21
        L20:
            r2 = 0
        L21:
            return r2
    }

    public final void d(android.support.v4.media.session.MediaControllerCompat.a r4, android.os.Handler r5) {
            r3 = this;
            if (r4 == 0) goto L54
            java.util.concurrent.ConcurrentHashMap<android.support.v4.media.session.MediaControllerCompat$a, java.lang.Boolean> r0 = r3.f29206b
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r0.putIfAbsent(r4, r1)
            if (r0 == 0) goto Ld
            goto L51
        Ld:
            if (r5 != 0) goto L14
            android.os.Handler r5 = new android.os.Handler
            r5.<init>()
        L14:
            r4.e(r5)
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r3 = r3.f29205a
            android.media.session.MediaController r0 = r3.f29207a
            android.support.v4.media.session.MediaControllerCompat$a$a r1 = r4.f29213a
            r0.registerCallback(r1, r5)
            java.lang.Object r5 = r3.f29208b
            monitor-enter(r5)
            android.support.v4.media.session.MediaSessionCompat$Token r0 = r3.f29211e     // Catch: java.lang.Throwable -> L47
            android.support.v4.media.session.b r0 = r0.a()     // Catch: java.lang.Throwable -> L47
            r1 = 0
            if (r0 == 0) goto L49
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a r0 = new android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a     // Catch: java.lang.Throwable -> L47
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L47
            java.util.HashMap<android.support.v4.media.session.MediaControllerCompat$a, android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a> r2 = r3.f29210d     // Catch: java.lang.Throwable -> L47
            r2.put(r4, r0)     // Catch: java.lang.Throwable -> L47
            r4.f29215c = r0     // Catch: java.lang.Throwable -> L47
            android.support.v4.media.session.MediaSessionCompat$Token r3 = r3.f29211e     // Catch: java.lang.Throwable -> L47 android.os.RemoteException -> L50
            android.support.v4.media.session.b r3 = r3.a()     // Catch: java.lang.Throwable -> L47 android.os.RemoteException -> L50
            r3.X1(r0)     // Catch: java.lang.Throwable -> L47 android.os.RemoteException -> L50
            r3 = 13
            r4.d(r3, r1, r1)     // Catch: java.lang.Throwable -> L47 android.os.RemoteException -> L50
            goto L50
        L47:
            r3 = move-exception
            goto L52
        L49:
            r4.f29215c = r1     // Catch: java.lang.Throwable -> L47
            java.util.ArrayList r3 = r3.f29209c     // Catch: java.lang.Throwable -> L47
            r3.add(r4)     // Catch: java.lang.Throwable -> L47
        L50:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L47
        L51:
            return
        L52:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L47
            throw r3
        L54:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "callback must not be null"
            r3.<init>(r4)
            throw r3
    }

    public final void e(android.support.v4.media.session.MediaControllerCompat.a r2) {
            r1 = this;
            if (r2 == 0) goto L1a
            java.util.concurrent.ConcurrentHashMap<android.support.v4.media.session.MediaControllerCompat$a, java.lang.Boolean> r0 = r1.f29206b
            java.lang.Object r0 = r0.remove(r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            r0 = 0
            android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 r1 = r1.f29205a     // Catch: java.lang.Throwable -> L15
            r1.b(r2)     // Catch: java.lang.Throwable -> L15
            r2.e(r0)
            return
        L15:
            r1 = move-exception
            r2.e(r0)
            throw r1
        L1a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "callback must not be null"
            r1.<init>(r2)
            throw r1
    }
}
