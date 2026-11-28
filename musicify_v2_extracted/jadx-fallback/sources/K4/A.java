package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.A.f f10471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K4.x f10472b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends K4.A.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f10473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.A.b.C0087b f10474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.ref.WeakReference<K4.A.c> f10475c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public K4.A.b.a f10476d;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.os.Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.A.b f10477a;

            public a(K4.A.b r1, android.os.Looper r2) {
                    r0 = this;
                    r0.f10477a = r1
                    r0.<init>(r2)
                    return
            }

            @Override // android.os.Handler
            public final void handleMessage(android.os.Message r4) {
                    r3 = this;
                    int r0 = r4.what
                    r1 = 1
                    if (r0 != r1) goto L33
                    K4.A$b r0 = r3.f10477a
                    java.lang.Object r0 = r0.f10473a
                    monitor-enter(r0)
                    K4.A$b r1 = r3.f10477a     // Catch: java.lang.Throwable -> L30
                    java.lang.ref.WeakReference<K4.A$c> r1 = r1.f10475c     // Catch: java.lang.Throwable -> L30
                    java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L30
                    K4.A$c r1 = (K4.A.c) r1     // Catch: java.lang.Throwable -> L30
                    K4.A$b r3 = r3.f10477a     // Catch: java.lang.Throwable -> L30
                    K4.A$b$a r2 = r3.f10476d     // Catch: java.lang.Throwable -> L30
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                    if (r1 == 0) goto L33
                    K4.A$b r0 = r1.getCallback()
                    if (r3 != r0) goto L33
                    if (r2 != 0) goto L24
                    goto L33
                L24:
                    java.lang.Object r3 = r4.obj
                    K4.B$b r3 = (K4.B.b) r3
                    r1.a(r3)
                    r3 = 0
                    r1.a(r3)
                    return
                L30:
                    r3 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                    throw r3
                L33:
                    return
            }
        }

        /* JADX INFO: renamed from: K4.A$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0087b extends android.media.session.MediaSession.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.A.b f10478a;

            public C0087b(K4.A.b r1) {
                    r0 = this;
                    r0.f10478a = r1
                    r0.<init>()
                    return
            }

            public final K4.A.d a() {
                    r2 = this;
                    K4.A$b r0 = r2.f10478a
                    java.lang.Object r0 = r0.f10473a
                    monitor-enter(r0)
                    K4.A$b r1 = r2.f10478a     // Catch: java.lang.Throwable -> L1d
                    java.lang.ref.WeakReference<K4.A$c> r1 = r1.f10475c     // Catch: java.lang.Throwable -> L1d
                    java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> L1d
                    K4.A$d r1 = (K4.A.d) r1     // Catch: java.lang.Throwable -> L1d
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                    if (r1 == 0) goto L1b
                    K4.A$b r2 = r2.f10478a
                    K4.A$b r0 = r1.getCallback()
                    if (r2 != r0) goto L1b
                    return r1
                L1b:
                    r2 = 0
                    return r2
                L1d:
                    r2 = move-exception
                    monitor-exit(r0)     // Catch: java.lang.Throwable -> L1d
                    throw r2
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCommand(java.lang.String r4, android.os.Bundle r5, android.os.ResultReceiver r6) {
                    r3 = this;
                    K4.A$d r0 = r3.a()
                    if (r0 != 0) goto L8
                    goto Ldf
                L8:
                    android.os.Bundle r5 = C3.d0.n(r5)
                    r1 = 0
                    java.lang.String r2 = "android.support.v4.media.session.command.GET_EXTRA_BINDER"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r2 == 0) goto L41
                    if (r6 == 0) goto Ldc
                    android.os.Bundle r3 = new android.os.Bundle     // Catch: android.os.BadParcelableException -> Ld7
                    r3.<init>()     // Catch: android.os.BadParcelableException -> Ld7
                    K4.A$h r4 = r0.f10481c     // Catch: android.os.BadParcelableException -> Ld7
                    K4.b r5 = r4.a()     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.String r2 = "android.support.v4.media.session.EXTRA_BINDER"
                    if (r5 != 0) goto L28
                    r5 = r1
                    goto L2c
                L28:
                    android.os.IBinder r5 = r5.asBinder()     // Catch: android.os.BadParcelableException -> Ld7
                L2c:
                    r3.putBinder(r2, r5)     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.Object r5 = r4.f10494a     // Catch: android.os.BadParcelableException -> Ld7
                    monitor-enter(r5)     // Catch: android.os.BadParcelableException -> Ld7
                    x5.d r4 = r4.f10497d     // Catch: java.lang.Throwable -> L3e
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3e
                    p471x5.a.b(r3, r4)     // Catch: android.os.BadParcelableException -> Ld7
                    r4 = 0
                    r6.send(r4, r3)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                L3e:
                    r3 = move-exception
                    monitor-exit(r5)     // Catch: java.lang.Throwable -> L3e
                    throw r3     // Catch: android.os.BadParcelableException -> Ld7
                L41:
                    java.lang.String r2 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r2 == 0) goto L60
                    if (r5 == 0) goto Ldc
                    K4.A$b r3 = r3.f10478a     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable$Creator<K4.y> r5 = K4.y.CREATOR     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable r4 = K4.C1623c.a(r4, r5)     // Catch: android.os.BadParcelableException -> Ld7
                    K4.y r4 = (K4.y) r4     // Catch: android.os.BadParcelableException -> Ld7
                    r3.a(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                L60:
                    java.lang.String r2 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r2 == 0) goto L84
                    if (r5 == 0) goto Ldc
                    K4.A$b r3 = r3.f10478a     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable$Creator<K4.y> r6 = K4.y.CREATOR     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable r4 = K4.C1623c.a(r4, r6)     // Catch: android.os.BadParcelableException -> Ld7
                    K4.y r4 = (K4.y) r4     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.String r6 = "android.support.v4.media.session.command.ARGUMENT_INDEX"
                    int r5 = r5.getInt(r6)     // Catch: android.os.BadParcelableException -> Ld7
                    r3.b(r4, r5)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                L84:
                    java.lang.String r2 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r2 == 0) goto La2
                    if (r5 == 0) goto Ldc
                    K4.A$b r3 = r3.f10478a     // Catch: android.os.BadParcelableException -> Ld7
                    java.lang.String r4 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
                    android.os.Parcelable r4 = r5.getParcelable(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable$Creator<K4.y> r5 = K4.y.CREATOR     // Catch: android.os.BadParcelableException -> Ld7
                    android.os.Parcelable r4 = K4.C1623c.a(r4, r5)     // Catch: android.os.BadParcelableException -> Ld7
                    K4.y r4 = (K4.y) r4     // Catch: android.os.BadParcelableException -> Ld7
                    r3.p(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                La2:
                    java.lang.String r2 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT"
                    boolean r2 = r4.equals(r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r2 == 0) goto Ld1
                    java.util.ArrayList r4 = r0.f10486h     // Catch: android.os.BadParcelableException -> Ld7
                    if (r4 == 0) goto Ldc
                    if (r5 == 0) goto Ldc
                    java.lang.String r6 = "android.support.v4.media.session.command.ARGUMENT_INDEX"
                    r2 = -1
                    int r5 = r5.getInt(r6, r2)     // Catch: android.os.BadParcelableException -> Ld7
                    if (r5 < 0) goto Lc6
                    int r6 = r4.size()     // Catch: android.os.BadParcelableException -> Ld7
                    if (r5 >= r6) goto Lc6
                    java.lang.Object r4 = r4.get(r5)     // Catch: android.os.BadParcelableException -> Ld7
                    K4.A$g r4 = (K4.A.g) r4     // Catch: android.os.BadParcelableException -> Ld7
                    goto Lc7
                Lc6:
                    r4 = r1
                Lc7:
                    if (r4 == 0) goto Ldc
                    K4.A$b r3 = r3.f10478a     // Catch: android.os.BadParcelableException -> Ld7
                    K4.y r4 = r4.f10491a     // Catch: android.os.BadParcelableException -> Ld7
                    r3.p(r4)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                Ld1:
                    K4.A$b r3 = r3.f10478a     // Catch: android.os.BadParcelableException -> Ld7
                    r3.c(r4, r5, r6)     // Catch: android.os.BadParcelableException -> Ld7
                    goto Ldc
                Ld7:
                    java.lang.String r3 = "Could not unparcel the extra data."
                    C3.C1005x.d(r3)
                Ldc:
                    r0.a(r1)
                Ldf:
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onCustomAction(java.lang.String r5, android.os.Bundle r6) {
                    r4 = this;
                    K4.A$d r0 = r4.a()
                    if (r0 != 0) goto L8
                    goto L114
                L8:
                    android.os.Bundle r6 = C3.d0.n(r6)
                    java.lang.String r1 = "android.support.v4.media.session.action.PLAY_FROM_URI"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    java.lang.String r2 = "android.support.v4.media.session.action.ARGUMENT_URI"
                    java.lang.String r3 = "android.support.v4.media.session.action.ARGUMENT_EXTRAS"
                    K4.A$b r4 = r4.f10478a
                    if (r1 == 0) goto L2f
                    if (r6 == 0) goto L110
                    android.os.Parcelable r5 = r6.getParcelable(r2)     // Catch: android.os.BadParcelableException -> L10b
                    android.net.Uri r5 = (android.net.Uri) r5     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = C3.d0.n(r6)     // Catch: android.os.BadParcelableException -> L10b
                    r4.k(r5, r6)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L2f:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto L3c
                    r4.l()     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L3c:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto L59
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"
                    java.lang.String r5 = r6.getString(r5)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = C3.d0.n(r6)     // Catch: android.os.BadParcelableException -> L10b
                    r4.m(r5, r6)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L59:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_SEARCH"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto L76
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_QUERY"
                    java.lang.String r5 = r6.getString(r5)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = C3.d0.n(r6)     // Catch: android.os.BadParcelableException -> L10b
                    r4.n(r5, r6)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L76:
                    java.lang.String r1 = "android.support.v4.media.session.action.PREPARE_FROM_URI"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto L93
                    if (r6 == 0) goto L110
                    android.os.Parcelable r5 = r6.getParcelable(r2)     // Catch: android.os.BadParcelableException -> L10b
                    android.net.Uri r5 = (android.net.Uri) r5     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = C3.d0.n(r6)     // Catch: android.os.BadParcelableException -> L10b
                    r4.o(r5, r6)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L93:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_CAPTIONING_ENABLED"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto La6
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED"
                    r6.getBoolean(r5)     // Catch: android.os.BadParcelableException -> L10b
                    r4.getClass()     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                La6:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_REPEAT_MODE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto Lba
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"
                    int r5 = r6.getInt(r5)     // Catch: android.os.BadParcelableException -> L10b
                    r4.v(r5)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                Lba:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_SHUFFLE_MODE"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto Lce
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"
                    int r5 = r6.getInt(r5)     // Catch: android.os.BadParcelableException -> L10b
                    r4.w(r5)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                Lce:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_RATING"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto Lf1
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_RATING"
                    android.os.Parcelable r5 = r6.getParcelable(r5)     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Parcelable$Creator<K4.D> r1 = K4.D.CREATOR     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Parcelable r5 = K4.C1623c.a(r5, r1)     // Catch: android.os.BadParcelableException -> L10b
                    K4.D r5 = (K4.D) r5     // Catch: android.os.BadParcelableException -> L10b
                    android.os.Bundle r6 = r6.getBundle(r3)     // Catch: android.os.BadParcelableException -> L10b
                    C3.d0.n(r6)     // Catch: android.os.BadParcelableException -> L10b
                    r4.u(r5)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                Lf1:
                    java.lang.String r1 = "android.support.v4.media.session.action.SET_PLAYBACK_SPEED"
                    boolean r1 = r5.equals(r1)     // Catch: android.os.BadParcelableException -> L10b
                    if (r1 == 0) goto L107
                    if (r6 == 0) goto L110
                    java.lang.String r5 = "android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED"
                    r1 = 1065353216(0x3f800000, float:1.0)
                    float r5 = r6.getFloat(r5, r1)     // Catch: android.os.BadParcelableException -> L10b
                    r4.s(r5)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L107:
                    r4.d(r5, r6)     // Catch: android.os.BadParcelableException -> L10b
                    goto L110
                L10b:
                    java.lang.String r4 = "Could not unparcel the data."
                    C3.C1005x.d(r4)
                L110:
                    r4 = 0
                    r0.a(r4)
                L114:
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onFastForward() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.e()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final boolean onMediaButtonEvent(android.content.Intent r4) {
                    r3 = this;
                    K4.A$d r0 = r3.a()
                    if (r0 != 0) goto L7
                    goto L1a
                L7:
                    K4.A$b r1 = r3.f10478a
                    boolean r1 = r1.f(r4)
                    r2 = 0
                    r0.a(r2)
                    if (r1 != 0) goto L1c
                    boolean r3 = super.onMediaButtonEvent(r4)
                    if (r3 == 0) goto L1a
                    goto L1c
                L1a:
                    r3 = 0
                    return r3
                L1c:
                    r3 = 1
                    return r3
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPause() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.g()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlay() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.h()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromMediaId(java.lang.String r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.i(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromSearch(java.lang.String r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.j(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPlayFromUri(android.net.Uri r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.k(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepare() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.l()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromMediaId(java.lang.String r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.m(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromSearch(java.lang.String r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.n(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onPrepareFromUri(android.net.Uri r2, android.os.Bundle r3) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    android.os.Bundle r3 = C3.d0.n(r3)
                    K4.A$b r1 = r1.f10478a
                    r1.o(r2, r3)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onRewind() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.q()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSeekTo(long r2) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.r(r2)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetPlaybackSpeed(float r2) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.s(r2)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSetRating(android.media.Rating r2) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    K4.D r2 = K4.D.a(r2)
                    r1.t(r2)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToNext() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.x()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToPrevious() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.y()
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onSkipToQueueItem(long r2) {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.z(r2)
                    r1 = 0
                    r0.a(r1)
                    return
            }

            @Override // android.media.session.MediaSession.Callback
            public final void onStop() {
                    r1 = this;
                    K4.A$d r0 = r1.a()
                    if (r0 != 0) goto L7
                    return
                L7:
                    K4.A$b r1 = r1.f10478a
                    r1.A()
                    r1 = 0
                    r0.a(r1)
                    return
            }
        }

        public b() {
                r2 = this;
                r2.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r2.f10473a = r0
                K4.A$b$b r0 = new K4.A$b$b
                r0.<init>(r2)
                r2.f10474b = r0
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r1 = 0
                r0.<init>(r1)
                r2.f10475c = r0
                return
        }

        public void A() {
                r0 = this;
                return
        }

        public void a(K4.y r1) {
                r0 = this;
                return
        }

        public void b(K4.y r1, int r2) {
                r0 = this;
                return
        }

        public void c(java.lang.String r1, android.os.Bundle r2, android.os.ResultReceiver r3) {
                r0 = this;
                return
        }

        public void d(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void e() {
                r0 = this;
                return
        }

        public boolean f(android.content.Intent r1) {
                r0 = this;
                r0 = 0
                return r0
        }

        public void g() {
                r0 = this;
                return
        }

        public void h() {
                r0 = this;
                return
        }

        public void i(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void j(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void k(android.net.Uri r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void l() {
                r0 = this;
                return
        }

        public void m(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void n(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void o(android.net.Uri r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void p(K4.y r1) {
                r0 = this;
                return
        }

        public void q() {
                r0 = this;
                return
        }

        public void r(long r1) {
                r0 = this;
                return
        }

        public void s(float r1) {
                r0 = this;
                return
        }

        public void t(K4.D r1) {
                r0 = this;
                return
        }

        public void u(K4.D r1) {
                r0 = this;
                return
        }

        public void v(int r1) {
                r0 = this;
                return
        }

        public void w(int r1) {
                r0 = this;
                return
        }

        public void x() {
                r0 = this;
                return
        }

        public void y() {
                r0 = this;
                return
        }

        public void z(long r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a(K4.B.b r1);

        K4.A.b getCallback();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements K4.A.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.session.MediaSession f10479a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.A.d.a f10480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K4.A.h f10481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.Object f10482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.os.Bundle f10483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final android.os.RemoteCallbackList<K4.InterfaceC1621a> f10484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public K4.C f10485g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.ArrayList f10486h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public K4.z f10487i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f10488j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f10489k;
        public K4.A.b l;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends K4.InterfaceC1622b.a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.ref.WeakReference<K4.A.d> f10490g;

            public a(K4.A.e r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = "android.support.v4.media.session.IMediaSession"
                    r1.attachInterface(r1, r0)
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f10490g = r0
                    return
            }

            @Override // K4.InterfaceC1622b
            public final void O1(K4.InterfaceC1621a r5) {
                    r4 = this;
                    java.lang.ref.WeakReference<K4.A$d> r4 = r4.f10490g
                    java.lang.Object r4 = r4.get()
                    K4.A$d r4 = (K4.A.d) r4
                    if (r4 == 0) goto L29
                    if (r5 != 0) goto Ld
                    goto L29
                Ld:
                    int r0 = android.os.Binder.getCallingPid()
                    int r1 = android.os.Binder.getCallingUid()
                    K4.B$b r2 = new K4.B$b
                    java.lang.String r3 = "android.media.session.MediaController"
                    r2.<init>(r3, r0, r1)
                    android.os.RemoteCallbackList<K4.a> r0 = r4.f10484f
                    r0.register(r5, r2)
                    java.lang.Object r4 = r4.f10482d
                    monitor-enter(r4)
                    monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
                    return
                L26:
                    r5 = move-exception
                    monitor-exit(r4)     // Catch: java.lang.Throwable -> L26
                    throw r5
                L29:
                    return
            }

            @Override // K4.InterfaceC1622b
            public final K4.C getPlaybackState() {
                    r28 = this;
                    r0 = r28
                    java.lang.ref.WeakReference<K4.A$d> r0 = r0.f10490g
                    java.lang.Object r0 = r0.get()
                    K4.A$d r0 = (K4.A.d) r0
                    if (r0 == 0) goto L8e
                    K4.C r1 = r0.f10485g
                    K4.z r0 = r0.f10487i
                    if (r1 == 0) goto L8d
                    long r2 = r1.f10508b
                    r4 = -1
                    int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r6 != 0) goto L1c
                    goto L8d
                L1c:
                    r6 = 3
                    int r7 = r1.f10507a
                    if (r7 == r6) goto L27
                    r6 = 4
                    if (r7 == r6) goto L27
                    r6 = 5
                    if (r7 != r6) goto L8d
                L27:
                    long r6 = r1.f10514h
                    r8 = 0
                    int r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r10 <= 0) goto L8d
                    long r22 = android.os.SystemClock.elapsedRealtime()
                    long r6 = r22 - r6
                    float r6 = (float) r6
                    float r7 = r1.f10510d
                    float r7 = r7 * r6
                    long r6 = (long) r7
                    long r6 = r6 + r2
                    if (r0 == 0) goto L4b
                    android.os.Bundle r2 = r0.f10684a
                    java.lang.String r3 = "android.media.metadata.DURATION"
                    boolean r2 = r2.containsKey(r3)
                    if (r2 == 0) goto L4b
                    long r4 = r0.a(r3)
                L4b:
                    int r0 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                    if (r0 < 0) goto L55
                    int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
                    if (r0 <= 0) goto L55
                    r13 = r4
                    goto L5c
                L55:
                    int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                    if (r0 >= 0) goto L5b
                    r13 = r8
                    goto L5c
                L5b:
                    r13 = r6
                L5c:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    java.util.AbstractCollection r2 = r1.f10515j
                    if (r2 == 0) goto L68
                    r0.addAll(r2)
                L68:
                    K4.C r11 = new K4.C
                    int r2 = r1.f10512f
                    java.lang.CharSequence r3 = r1.f10513g
                    int r12 = r1.f10507a
                    long r4 = r1.f10509c
                    float r6 = r1.f10510d
                    long r7 = r1.f10511e
                    long r9 = r1.f10516k
                    android.os.Bundle r1 = r1.l
                    r24 = r0
                    r27 = r1
                    r20 = r2
                    r21 = r3
                    r15 = r4
                    r17 = r6
                    r18 = r7
                    r25 = r9
                    r11.<init>(r12, r13, r15, r17, r18, r20, r21, r22, r24, r25, r27)
                    return r11
                L8d:
                    return r1
                L8e:
                    r0 = 0
                    return r0
            }

            @Override // K4.InterfaceC1622b
            public final int getRepeatMode() {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.A$d> r0 = r0.f10490g
                    java.lang.Object r0 = r0.get()
                    K4.A$d r0 = (K4.A.d) r0
                    if (r0 == 0) goto Ld
                    int r0 = r0.f10488j
                    return r0
                Ld:
                    r0 = -1
                    return r0
            }

            @Override // K4.InterfaceC1622b
            public final int getShuffleMode() {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.A$d> r0 = r0.f10490g
                    java.lang.Object r0 = r0.get()
                    K4.A$d r0 = (K4.A.d) r0
                    if (r0 == 0) goto Ld
                    int r0 = r0.f10489k
                    return r0
                Ld:
                    r0 = -1
                    return r0
            }

            @Override // K4.InterfaceC1622b
            public final void n1(K4.InterfaceC1621a r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<K4.A$d> r1 = r1.f10490g
                    java.lang.Object r1 = r1.get()
                    K4.A$d r1 = (K4.A.d) r1
                    if (r1 == 0) goto L20
                    if (r2 != 0) goto Ld
                    goto L20
                Ld:
                    android.os.RemoteCallbackList<K4.a> r0 = r1.f10484f
                    r0.unregister(r2)
                    android.os.Binder.getCallingPid()
                    android.os.Binder.getCallingUid()
                    java.lang.Object r1 = r1.f10482d
                    monitor-enter(r1)
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
                    return
                L1d:
                    r2 = move-exception
                    monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
                    throw r2
                L20:
                    return
            }

            @Override // K4.InterfaceC1622b
            public final boolean r() {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.A$d> r0 = r0.f10490g
                    java.lang.Object r0 = r0.get()
                    K4.A$d r0 = (K4.A.d) r0
                    r0 = 0
                    return r0
            }
        }

        public d(android.content.Context r3, java.lang.String r4, android.os.Bundle r5) {
                r2 = this;
                r2.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r2.f10482d = r0
                android.os.RemoteCallbackList r0 = new android.os.RemoteCallbackList
                r0.<init>()
                r2.f10484f = r0
                android.media.session.MediaSession r3 = r2.b(r3, r4, r5)
                r2.f10479a = r3
                K4.A$d$a r4 = new K4.A$d$a
                r0 = r2
                K4.A$e r0 = (K4.A.e) r0
                r4.<init>(r0)
                r2.f10480b = r4
                K4.A$h r0 = new K4.A$h
                android.media.session.MediaSession$Token r1 = r3.getSessionToken()
                r0.<init>(r1, r4)
                r2.f10481c = r0
                r2.f10483e = r5
                r2 = 3
                r3.setFlags(r2)
                return
        }

        @Override // K4.A.c
        public void a(K4.B.b r1) {
                r0 = this;
                java.lang.Object r0 = r0.f10482d
                monitor-enter(r0)
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
                return
            L5:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
                throw r1
        }

        public android.media.session.MediaSession b(android.content.Context r1, java.lang.String r2, android.os.Bundle r3) {
                r0 = this;
                android.media.session.MediaSession r0 = new android.media.session.MediaSession
                r0.<init>(r1, r2)
                return r0
        }

        @Override // K4.A.c
        public final K4.A.b getCallback() {
                r1 = this;
                java.lang.Object r0 = r1.f10482d
                monitor-enter(r0)
                K4.A$b r1 = r1.l     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends K4.A.d {
        @Override // K4.A.d, K4.A.c
        public final void a(K4.B.b r1) {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends K4.A.e {
        @Override // K4.A.d
        public final android.media.session.MediaSession b(android.content.Context r1, java.lang.String r2, android.os.Bundle r3) {
                r0 = this;
                android.media.session.MediaSession r0 = new android.media.session.MediaSession
                r0.<init>(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static final class g implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<K4.A.g> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.y f10491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10492b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.media.session.MediaSession.QueueItem f10493c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<K4.A.g> {
            @Override // android.os.Parcelable.Creator
            public final K4.A.g createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    K4.A$g r0 = new K4.A$g
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final K4.A.g[] newArray(int r1) {
                    r0 = this;
                    K4.A$g[] r0 = new K4.A.g[r1]
                    return r0
            }
        }

        static {
                K4.A$g$a r0 = new K4.A$g$a
                r0.<init>()
                K4.A.g.CREATOR = r0
                return
        }

        public g(android.media.session.MediaSession.QueueItem r3, K4.y r4, long r5) {
                r2 = this;
                r2.<init>()
                r0 = -1
                int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                if (r0 == 0) goto L10
                r2.f10491a = r4
                r2.f10492b = r5
                r2.f10493c = r3
                return
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Id cannot be QueueItem.UNKNOWN_ID"
                r2.<init>(r3)
                throw r2
        }

        public g(android.os.Parcel r3) {
                r2 = this;
                r2.<init>()
                android.os.Parcelable$Creator<K4.y> r0 = K4.y.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r3)
                K4.y r0 = (K4.y) r0
                r2.f10491a = r0
                long r0 = r3.readLong()
                r2.f10492b = r0
                return
        }

        public static java.util.ArrayList a(java.util.List r6) {
                if (r6 != 0) goto L4
                r6 = 0
                return r6
            L4:
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r6.size()
                r0.<init>(r1)
                java.util.Iterator r6 = r6.iterator()
            L11:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L32
                java.lang.Object r1 = r6.next()
                android.media.session.MediaSession$QueueItem r1 = (android.media.session.MediaSession.QueueItem) r1
                android.media.MediaDescription r2 = r1.getDescription()
                K4.y r2 = K4.y.a(r2)
                long r3 = r1.getQueueId()
                K4.A$g r5 = new K4.A$g
                r5.<init>(r1, r2, r3)
                r0.add(r5)
                goto L11
            L32:
                return r0
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaSession.QueueItem { Description="
                r0.<init>(r1)
                K4.y r1 = r3.f10491a
                r0.append(r1)
                java.lang.String r1 = ", Id="
                r0.append(r1)
                long r1 = r3.f10492b
                java.lang.String r3 = " }"
                java.lang.String r3 = F9.k.b(r1, r3, r0)
                return r3
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r3, int r4) {
                r2 = this;
                K4.y r0 = r2.f10491a
                r0.writeToParcel(r3, r4)
                long r0 = r2.f10492b
                r3.writeLong(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static final class h implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<K4.A.h> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f10494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.media.session.MediaSession.Token f10495b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public K4.InterfaceC1622b f10496c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p471x5.d f10497d;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<K4.A.h> {
            @Override // android.os.Parcelable.Creator
            public final K4.A.h createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    r1 = 0
                    android.os.Parcelable r2 = r2.readParcelable(r1)
                    android.media.session.MediaSession$Token r2 = (android.media.session.MediaSession.Token) r2
                    K4.A$h r0 = new K4.A$h
                    r2.getClass()
                    r0.<init>(r2, r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final K4.A.h[] newArray(int r1) {
                    r0 = this;
                    K4.A$h[] r0 = new K4.A.h[r1]
                    return r0
            }
        }

        static {
                K4.A$h$a r0 = new K4.A$h$a
                r0.<init>()
                K4.A.h.CREATOR = r0
                return
        }

        public h(android.media.session.MediaSession.Token r2, K4.InterfaceC1622b r3) {
                r1 = this;
                r1.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r1.f10494a = r0
                r1.f10495b = r2
                r1.f10496c = r3
                r2 = 0
                r1.f10497d = r2
                return
        }

        public final K4.InterfaceC1622b a() {
                r1 = this;
                java.lang.Object r0 = r1.f10494a
                monitor-enter(r0)
                K4.b r1 = r1.f10496c     // Catch: java.lang.Throwable -> L7
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                return r1
            L7:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L7
                throw r1
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L4
                r1 = 1
                return r1
            L4:
                boolean r0 = r2 instanceof K4.A.h
                if (r0 != 0) goto La
                r1 = 0
                return r1
            La:
                K4.A$h r2 = (K4.A.h) r2
                android.media.session.MediaSession$Token r1 = r1.f10495b
                android.media.session.MediaSession$Token r2 = r2.f10495b
                boolean r1 = r1.equals(r2)
                return r1
        }

        public final int hashCode() {
                r0 = this;
                android.media.session.MediaSession$Token r0 = r0.f10495b
                int r0 = r0.hashCode()
                return r0
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                android.media.session.MediaSession$Token r0 = r0.f10495b
                r1.writeParcelable(r0, r2)
                return
        }
    }

    public A(android.content.Context r6, java.lang.String r7, android.content.ComponentName r8, android.app.PendingIntent r9, android.os.Bundle r10) {
            r5 = this;
            r5.<init>()
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 != 0) goto Lca
            java.lang.String r0 = "android.intent.action.MEDIA_BUTTON"
            r1 = 0
            r2 = 0
            if (r8 != 0) goto L52
            int r8 = K4.w.f10649a
            android.content.Intent r8 = new android.content.Intent
            r8.<init>(r0)
            java.lang.String r3 = r6.getPackageName()
            r8.setPackage(r3)
            android.content.pm.PackageManager r3 = r6.getPackageManager()
            java.util.List r8 = r3.queryBroadcastReceivers(r8, r2)
            int r3 = r8.size()
            r4 = 1
            if (r3 != r4) goto L3f
            java.lang.Object r8 = r8.get(r2)
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            android.content.ComponentName r3 = new android.content.ComponentName
            android.content.pm.ActivityInfo r8 = r8.activityInfo
            java.lang.String r4 = r8.packageName
            java.lang.String r8 = r8.name
            r3.<init>(r4, r8)
            r8 = r3
            goto L4b
        L3f:
            int r8 = r8.size()
            if (r8 <= r4) goto L4a
            java.lang.String r8 = "More than one BroadcastReceiver that handles android.intent.action.MEDIA_BUTTON was found, returning null."
            C3.C1005x.g(r8)
        L4a:
            r8 = r1
        L4b:
            if (r8 != 0) goto L52
            java.lang.String r3 = "Couldn't find a unique registered media button receiver in the given context."
            C3.C1005x.f(r3)
        L52:
            if (r8 == 0) goto L6c
            if (r9 != 0) goto L6c
            android.content.Intent r9 = new android.content.Intent
            r9.<init>(r0)
            r9.setComponent(r8)
            int r8 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            if (r8 < r0) goto L67
            r8 = 33554432(0x2000000, float:9.403955E-38)
            goto L68
        L67:
            r8 = r2
        L68:
            android.app.PendingIntent r9 = android.app.PendingIntent.getBroadcast(r6, r2, r9, r8)
        L6c:
            K4.A$f r8 = new K4.A$f
            r8.<init>(r6, r7, r10)
            r5.f10471a = r8
            android.os.Looper r7 = android.os.Looper.myLooper()
            android.os.Handler r10 = new android.os.Handler
            if (r7 == 0) goto L7c
            goto L80
        L7c:
            android.os.Looper r7 = android.os.Looper.getMainLooper()
        L80:
            r10.<init>(r7)
            K4.A$a r7 = new K4.A$a
            r7.<init>()
            java.lang.Object r0 = r8.f10482d
            monitor-enter(r0)
            r8.l = r7     // Catch: java.lang.Throwable -> Lc4
            android.media.session.MediaSession r2 = r8.f10479a     // Catch: java.lang.Throwable -> Lc4
            K4.A$b$b r3 = r7.f10474b     // Catch: java.lang.Throwable -> Lc4
            r2.setCallback(r3, r10)     // Catch: java.lang.Throwable -> Lc4
            java.lang.Object r2 = r7.f10473a     // Catch: java.lang.Throwable -> Lc4
            monitor-enter(r2)     // Catch: java.lang.Throwable -> Lc4
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> La6
            r3.<init>(r8)     // Catch: java.lang.Throwable -> La6
            r7.f10475c = r3     // Catch: java.lang.Throwable -> La6
            K4.A$b$a r3 = r7.f10476d     // Catch: java.lang.Throwable -> La6
            if (r3 == 0) goto La8
            r3.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> La6
            goto La8
        La6:
            r5 = move-exception
            goto Lc6
        La8:
            K4.A$b$a r1 = new K4.A$b$a     // Catch: java.lang.Throwable -> La6
            android.os.Looper r10 = r10.getLooper()     // Catch: java.lang.Throwable -> La6
            r1.<init>(r7, r10)     // Catch: java.lang.Throwable -> La6
            r7.f10476d = r1     // Catch: java.lang.Throwable -> La6
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc4
            android.media.session.MediaSession r7 = r8.f10479a
            r7.setMediaButtonReceiver(r9)
            K4.x r7 = new K4.x
            K4.A$h r8 = r8.f10481c
            r7.<init>(r6, r8)
            r5.f10472b = r7
            return
        Lc4:
            r5 = move-exception
            goto Lc8
        Lc6:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La6
            throw r5     // Catch: java.lang.Throwable -> Lc4
        Lc8:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc4
            throw r5
        Lca:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "tag must not be null or empty"
            r5.<init>(r6)
            throw r5
    }

    public final K4.B.b a() {
            r1 = this;
            K4.A$f r1 = r1.f10471a
            android.media.session.MediaSession r1 = r1.f10479a
            android.media.session.MediaSessionManager$RemoteUserInfo r1 = r1.getCurrentControllerInfo()
            K4.B$b r0 = new K4.B$b
            r0.<init>(r1)
            return r0
    }

    public final void b(K4.C r9) {
            r8 = this;
            K4.A$f r8 = r8.f10471a
            r8.f10485g = r9
            java.lang.Object r1 = r8.f10482d
            monitor-enter(r1)
            android.os.RemoteCallbackList<K4.a> r0 = r8.f10484f     // Catch: java.lang.Throwable -> L1e
            int r0 = r0.beginBroadcast()     // Catch: java.lang.Throwable -> L1e
            int r0 = r0 + (-1)
            r2 = r0
        L10:
            if (r2 < 0) goto L2b
            android.os.RemoteCallbackList<K4.a> r0 = r8.f10484f     // Catch: java.lang.Throwable -> L1e
            android.os.IInterface r0 = r0.getBroadcastItem(r2)     // Catch: java.lang.Throwable -> L1e
            K4.a r0 = (K4.InterfaceC1621a) r0     // Catch: java.lang.Throwable -> L1e
            r0.n3(r9)     // Catch: java.lang.Throwable -> L1e java.lang.Throwable -> L22
            goto L28
        L1e:
            r0 = move-exception
            r8 = r0
            goto L9d
        L22:
            r0 = move-exception
            java.lang.String r3 = "Dead object in setPlaybackState."
            C3.C1005x.e(r3, r0)     // Catch: java.lang.Throwable -> L1e
        L28:
            int r2 = r2 + (-1)
            goto L10
        L2b:
            android.os.RemoteCallbackList<K4.a> r0 = r8.f10484f     // Catch: java.lang.Throwable -> L1e
            r0.finishBroadcast()     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            android.media.session.MediaSession r8 = r8.f10479a
            android.media.session.PlaybackState r0 = r9.f10517x
            if (r0 != 0) goto L97
            android.media.session.PlaybackState$Builder r1 = new android.media.session.PlaybackState$Builder
            r1.<init>()
            float r5 = r9.f10510d
            long r6 = r9.f10514h
            int r2 = r9.f10507a
            long r3 = r9.f10508b
            r1.setState(r2, r3, r5, r6)
            long r2 = r9.f10509c
            r1.setBufferedPosition(r2)
            long r2 = r9.f10511e
            r1.setActions(r2)
            java.lang.CharSequence r0 = r9.f10513g
            r1.setErrorMessage(r0)
            java.util.AbstractCollection r0 = r9.f10515j
            java.util.Iterator r0 = r0.iterator()
        L5c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L87
            java.lang.Object r2 = r0.next()
            K4.C$b r2 = (K4.C.b) r2
            android.media.session.PlaybackState$CustomAction r3 = r2.f10522e
            if (r3 == 0) goto L6d
            goto L81
        L6d:
            android.media.session.PlaybackState$CustomAction$Builder r3 = new android.media.session.PlaybackState$CustomAction$Builder
            int r4 = r2.f10520c
            java.lang.String r5 = r2.f10518a
            java.lang.CharSequence r6 = r2.f10519b
            r3.<init>(r5, r6, r4)
            android.os.Bundle r2 = r2.f10521d
            r3.setExtras(r2)
            android.media.session.PlaybackState$CustomAction r3 = r3.build()
        L81:
            if (r3 == 0) goto L5c
            r1.addCustomAction(r3)
            goto L5c
        L87:
            long r2 = r9.f10516k
            r1.setActiveQueueItemId(r2)
            android.os.Bundle r0 = r9.l
            r1.setExtras(r0)
            android.media.session.PlaybackState r0 = r1.build()
            r9.f10517x = r0
        L97:
            android.media.session.PlaybackState r9 = r9.f10517x
            r8.setPlaybackState(r9)
            return
        L9d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1e
            throw r8
    }
}
