package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.x.c f10650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set<K4.x.a> f10651b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements android.os.IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.x.a.b f10652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K4.x.a.c f10653b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public K4.x.a.BinderC0093a f10654c;

        /* JADX INFO: renamed from: K4.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class BinderC0093a extends K4.InterfaceC1621a.AbstractBinderC0088a {

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.ref.WeakReference<K4.x.a> f10655g;

            public BinderC0093a(K4.x.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.String r0 = "android.support.v4.media.session.IMediaControllerCallback"
                    r1.attachInterface(r1, r0)
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f10655g = r0
                    return
            }

            @Override // K4.InterfaceC1621a
            public final void l1(int r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<K4.x$a> r1 = r1.f10655g
                    java.lang.Object r1 = r1.get()
                    K4.x$a r1 = (K4.x.a) r1
                    if (r1 == 0) goto L13
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    r0 = 12
                    r1.m(r0, r2)
                L13:
                    return
            }

            @Override // K4.InterfaceC1621a
            public final void n3(K4.C r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<K4.x$a> r1 = r1.f10655g
                    java.lang.Object r1 = r1.get()
                    K4.x$a r1 = (K4.x.a) r1
                    if (r1 == 0) goto Le
                    r0 = 2
                    r1.m(r0, r2)
                Le:
                    return
            }

            @Override // K4.InterfaceC1621a
            public final void onRepeatModeChanged(int r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<K4.x$a> r1 = r1.f10655g
                    java.lang.Object r1 = r1.get()
                    K4.x$a r1 = (K4.x.a) r1
                    if (r1 == 0) goto L13
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    r0 = 9
                    r1.m(r0, r2)
                L13:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b extends android.media.session.MediaController.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.ref.WeakReference<K4.x.a> f10656a;

            public b(K4.x.a r2) {
                    r1 = this;
                    r1.<init>()
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f10656a = r0
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onAudioInfoChanged(android.media.session.MediaController.PlaybackInfo r8) {
                    r7 = this;
                    java.lang.ref.WeakReference<K4.x$a> r7 = r7.f10656a
                    java.lang.Object r7 = r7.get()
                    K4.x$a r7 = (K4.x.a) r7
                    if (r7 == 0) goto L3a
                    if (r8 == 0) goto L3a
                    int r1 = r8.getPlaybackType()
                    java.lang.String r6 = r8.getVolumeControlId()
                    r0 = 1
                    if (r1 != r0) goto L1b
                    if (r6 != 0) goto L1a
                    goto L1b
                L1a:
                    r0 = 0
                L1b:
                    F3.m.n(r0)
                    K4.x$d r0 = new K4.x$d
                    android.media.AudioAttributes r2 = r8.getAudioAttributes()
                    z3.f r2 = p509z3.C7043f.b(r2)
                    int r3 = r8.getVolumeControl()
                    int r4 = r8.getMaxVolume()
                    int r5 = r8.getCurrentVolume()
                    r0.<init>(r1, r2, r3, r4, r5, r6)
                    r7.a(r0)
                L3a:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onExtrasChanged(android.os.Bundle r1) {
                    r0 = this;
                    android.os.Bundle r1 = C3.d0.n(r1)
                    java.lang.ref.WeakReference<K4.x$a> r0 = r0.f10656a
                    java.lang.Object r0 = r0.get()
                    K4.x$a r0 = (K4.x.a) r0
                    if (r0 == 0) goto L11
                    r0.c(r1)
                L11:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onMetadataChanged(android.media.MediaMetadata r3) {
                    r2 = this;
                    java.lang.ref.WeakReference<K4.x$a> r2 = r2.f10656a
                    java.lang.Object r2 = r2.get()
                    K4.x$a r2 = (K4.x.a) r2
                    if (r2 == 0) goto L2b
                    F.a<java.lang.String, java.lang.Integer> r0 = K4.z.f10682d
                    if (r3 == 0) goto L27
                    android.os.Parcel r0 = android.os.Parcel.obtain()
                    r1 = 0
                    r3.writeToParcel(r0, r1)
                    r0.setDataPosition(r1)
                    android.os.Parcelable$Creator<K4.z> r1 = K4.z.CREATOR
                    java.lang.Object r1 = r1.createFromParcel(r0)
                    K4.z r1 = (K4.z) r1
                    r0.recycle()
                    r1.f10685b = r3
                    goto L28
                L27:
                    r1 = 0
                L28:
                    r2.d(r1)
                L2b:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onPlaybackStateChanged(android.media.session.PlaybackState r2) {
                    r1 = this;
                    java.lang.ref.WeakReference<K4.x$a> r1 = r1.f10656a
                    java.lang.Object r1 = r1.get()
                    K4.x$a r1 = (K4.x.a) r1
                    if (r1 == 0) goto L16
                    K4.x$a$a r0 = r1.f10654c
                    if (r0 == 0) goto Lf
                    goto L16
                Lf:
                    K4.C r2 = K4.C.a(r2)
                    r1.e(r2)
                L16:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueChanged(java.util.List<android.media.session.MediaSession.QueueItem> r1) {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.x$a> r0 = r0.f10656a
                    java.lang.Object r0 = r0.get()
                    K4.x$a r0 = (K4.x.a) r0
                    if (r0 == 0) goto L11
                    java.util.ArrayList r1 = K4.A.g.a(r1)
                    r0.f(r1)
                L11:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onQueueTitleChanged(java.lang.CharSequence r1) {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.x$a> r0 = r0.f10656a
                    java.lang.Object r0 = r0.get()
                    K4.x$a r0 = (K4.x.a) r0
                    if (r0 == 0) goto Ld
                    r0.g(r1)
                Ld:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionDestroyed() {
                    r0 = this;
                    java.lang.ref.WeakReference<K4.x$a> r0 = r0.f10656a
                    java.lang.Object r0 = r0.get()
                    K4.x$a r0 = (K4.x.a) r0
                    if (r0 == 0) goto Ld
                    r0.i()
                Ld:
                    return
            }

            @Override // android.media.session.MediaController.Callback
            public final void onSessionEvent(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    android.os.Bundle r2 = C3.d0.n(r2)
                    java.lang.ref.WeakReference<K4.x$a> r0 = r0.f10656a
                    java.lang.Object r0 = r0.get()
                    K4.x$a r0 = (K4.x.a) r0
                    if (r0 == 0) goto L11
                    r0.j(r1, r2)
                L11:
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public class c extends android.os.Handler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public boolean f10657a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K4.x.a f10658b;

            public c(K4.x.a r1, android.os.Looper r2) {
                    r0 = this;
                    r0.f10658b = r1
                    r0.<init>(r2)
                    r1 = 0
                    r0.f10657a = r1
                    return
            }

            @Override // android.os.Handler
            public final void handleMessage(android.os.Message r3) {
                    r2 = this;
                    boolean r0 = r2.f10657a
                    if (r0 != 0) goto L5
                    goto L17
                L5:
                    int r0 = r3.what
                    r1 = 2
                    K4.x$a r2 = r2.f10658b
                    if (r0 == r1) goto L44
                    r1 = 8
                    if (r0 == r1) goto L40
                    r1 = 9
                    if (r0 == r1) goto L34
                    switch(r0) {
                        case 11: goto L28;
                        case 12: goto L1c;
                        case 13: goto L18;
                        default: goto L17;
                    }
                L17:
                    return
                L18:
                    r2.k()
                    return
                L1c:
                    java.lang.Object r3 = r3.obj
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    int r3 = r3.intValue()
                    r2.l(r3)
                    return
                L28:
                    java.lang.Object r3 = r3.obj
                    java.lang.Boolean r3 = (java.lang.Boolean) r3
                    boolean r3 = r3.booleanValue()
                    r2.b(r3)
                    return
                L34:
                    java.lang.Object r3 = r3.obj
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    int r3 = r3.intValue()
                    r2.h(r3)
                    return
                L40:
                    r2.i()
                    return
                L44:
                    java.lang.Object r3 = r3.obj
                    K4.C r3 = (K4.C) r3
                    r2.e(r3)
                    return
            }
        }

        public a() {
                r1 = this;
                r1.<init>()
                K4.x$a$b r0 = new K4.x$a$b
                r0.<init>(r1)
                r1.f10652a = r0
                return
        }

        public void a(K4.x.d r1) {
                r0 = this;
                return
        }

        public void b(boolean r1) {
                r0 = this;
                return
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
                r2 = this;
                r0 = 8
                r1 = 0
                r2.m(r0, r1)
                return
        }

        public void c(android.os.Bundle r1) {
                r0 = this;
                return
        }

        public void d(K4.z r1) {
                r0 = this;
                return
        }

        public void e(K4.C r1) {
                r0 = this;
                return
        }

        public void f(java.util.ArrayList r1) {
                r0 = this;
                return
        }

        public void g(java.lang.CharSequence r1) {
                r0 = this;
                return
        }

        public void h(int r1) {
                r0 = this;
                return
        }

        public void i() {
                r0 = this;
                return
        }

        public void j(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        public void k() {
                r0 = this;
                return
        }

        public void l(int r1) {
                r0 = this;
                return
        }

        public final void m(int r1, java.lang.Object r2) {
                r0 = this;
                K4.x$a$c r0 = r0.f10653b
                if (r0 == 0) goto Lb
                android.os.Message r0 = r0.obtainMessage(r1, r2)
                r0.sendToTarget()
            Lb:
                return
        }

        public final void n(android.os.Handler r2) {
                r1 = this;
                if (r2 != 0) goto L10
                K4.x$a$c r2 = r1.f10653b
                if (r2 == 0) goto Lf
                r0 = 0
                r2.f10657a = r0
                r0 = 0
                r2.removeCallbacksAndMessages(r0)
                r1.f10653b = r0
            Lf:
                return
            L10:
                K4.x$a$c r0 = new K4.x$a$c
                android.os.Looper r2 = r2.getLooper()
                r0.<init>(r1, r2)
                r1.f10653b = r0
                r1 = 1
                r0.f10657a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.session.MediaController f10659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.Object f10660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f10661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.HashMap<K4.x.a, K4.x.a.BinderC0093a> f10662d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final K4.A.h f10663e;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends android.os.ResultReceiver {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.ref.WeakReference<K4.x.b> f10664a;

            public a(K4.x.c r2) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r0)
                    java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                    r0.<init>(r2)
                    r1.f10664a = r0
                    return
            }

            @Override // android.os.ResultReceiver
            public final void onReceiveResult(int r5, android.os.Bundle r6) {
                    r4 = this;
                    java.lang.ref.WeakReference<K4.x$b> r4 = r4.f10664a
                    java.lang.Object r4 = r4.get()
                    K4.x$b r4 = (K4.x.b) r4
                    if (r4 == 0) goto L57
                    if (r6 != 0) goto Ld
                    goto L57
                Ld:
                    java.lang.Object r5 = r4.f10660b
                    monitor-enter(r5)
                    K4.A$h r0 = r4.f10663e     // Catch: java.lang.Throwable -> L4d
                    java.lang.String r1 = "android.support.v4.media.session.EXTRA_BINDER"
                    android.os.IBinder r1 = r6.getBinder(r1)     // Catch: java.lang.Throwable -> L4d
                    int r2 = K4.InterfaceC1622b.a.f10535f     // Catch: java.lang.Throwable -> L4d
                    if (r1 != 0) goto L1e
                    r1 = 0
                    goto L36
                L1e:
                    java.lang.String r2 = "android.support.v4.media.session.IMediaSession"
                    android.os.IInterface r2 = r1.queryLocalInterface(r2)     // Catch: java.lang.Throwable -> L4d
                    if (r2 == 0) goto L2e
                    boolean r3 = r2 instanceof K4.InterfaceC1622b     // Catch: java.lang.Throwable -> L4d
                    if (r3 == 0) goto L2e
                    r1 = r2
                    K4.b r1 = (K4.InterfaceC1622b) r1     // Catch: java.lang.Throwable -> L4d
                    goto L36
                L2e:
                    K4.b$a$a r2 = new K4.b$a$a     // Catch: java.lang.Throwable -> L4d
                    r2.<init>()     // Catch: java.lang.Throwable -> L4d
                    r2.f10536f = r1     // Catch: java.lang.Throwable -> L4d
                    r1 = r2
                L36:
                    java.lang.Object r2 = r0.f10494a     // Catch: java.lang.Throwable -> L4d
                    monitor-enter(r2)     // Catch: java.lang.Throwable -> L4d
                    r0.f10496c = r1     // Catch: java.lang.Throwable -> L52
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L52
                    K4.A$h r0 = r4.f10663e     // Catch: java.lang.Throwable -> L4d
                    x5.d r6 = p471x5.a.a(r6)     // Catch: java.lang.Throwable -> L4d
                    java.lang.Object r1 = r0.f10494a     // Catch: java.lang.Throwable -> L4d
                    monitor-enter(r1)     // Catch: java.lang.Throwable -> L4d
                    r0.f10497d = r6     // Catch: java.lang.Throwable -> L4f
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

        public b(android.content.Context r3, K4.A.h r4) {
                r2 = this;
                r2.<init>()
                java.lang.Object r0 = new java.lang.Object
                r0.<init>()
                r2.f10660b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f10661c = r0
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r2.f10662d = r0
                r2.f10663e = r4
                android.media.session.MediaController r0 = new android.media.session.MediaController
                android.media.session.MediaSession$Token r1 = r4.f10495b
                r0.<init>(r3, r1)
                r2.f10659a = r0
                K4.b r3 = r4.a()
                if (r3 != 0) goto L36
                K4.x$b$a r3 = new K4.x$b$a
                K4.x$c r2 = (K4.x.c) r2
                r3.<init>(r2)
                java.lang.String r2 = "android.support.v4.media.session.command.GET_EXTRA_BINDER"
                r4 = 0
                r0.sendCommand(r2, r4, r3)
            L36:
                return
        }

        public final void a() {
                r6 = this;
                K4.A$h r0 = r6.f10663e
                K4.b r0 = r0.a()
                if (r0 != 0) goto L9
                return
            L9:
                java.util.ArrayList r1 = r6.f10661c
                java.util.Iterator r2 = r1.iterator()
            Lf:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L37
                java.lang.Object r3 = r2.next()
                K4.x$a r3 = (K4.x.a) r3
                K4.x$a$a r4 = new K4.x$a$a
                r4.<init>(r3)
                java.util.HashMap<K4.x$a, K4.x$a$a> r5 = r6.f10662d
                r5.put(r3, r4)
                r3.f10654c = r4
                r0.O1(r4)     // Catch: java.lang.Throwable -> L31
                r4 = 13
                r5 = 0
                r3.m(r4, r5)
                goto Lf
            L31:
                r6 = move-exception
                java.lang.String r0 = "Dead object in registerCallback."
                C3.C1005x.e(r0, r6)
            L37:
                r1.clear()
                return
        }

        public final void b(K4.x.a r4) {
                r3 = this;
                android.media.session.MediaController r0 = r3.f10659a
                K4.x$a$b r1 = r4.f10652a
                r1.getClass()
                r0.unregisterCallback(r1)
                java.lang.Object r0 = r3.f10660b
                monitor-enter(r0)
                K4.A$h r1 = r3.f10663e     // Catch: java.lang.Throwable -> L30
                K4.b r1 = r1.a()     // Catch: java.lang.Throwable -> L30
                if (r1 == 0) goto L39
                java.util.HashMap<K4.x$a, K4.x$a$a> r3 = r3.f10662d     // Catch: java.lang.Throwable -> L30
                java.lang.Object r3 = r3.remove(r4)     // Catch: java.lang.Throwable -> L30
                K4.x$a$a r3 = (K4.x.a.BinderC0093a) r3     // Catch: java.lang.Throwable -> L30
                if (r3 == 0) goto L3e
                r2 = 0
                r4.f10654c = r2     // Catch: java.lang.Throwable -> L30
                android.os.IBinder r4 = r1.asBinder()     // Catch: java.lang.Throwable -> L30
                boolean r4 = r4.isBinderAlive()     // Catch: java.lang.Throwable -> L30
                if (r4 == 0) goto L3e
                r1.n1(r3)     // Catch: java.lang.Throwable -> L30 java.lang.Throwable -> L32
                goto L3e
            L30:
                r3 = move-exception
                goto L40
            L32:
                r3 = move-exception
                java.lang.String r4 = "Dead object in unregisterCallbackListener."
                C3.C1005x.h(r4, r3)     // Catch: java.lang.Throwable -> L30
                goto L3e
            L39:
                java.util.ArrayList r3 = r3.f10661c     // Catch: java.lang.Throwable -> L30
                r3.remove(r4)     // Catch: java.lang.Throwable -> L30
            L3e:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                return
            L40:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L30
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends K4.x.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.C7043f f10666b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10667c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f10668d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f10669e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.String f10670f;

        public d(int r1, p509z3.C7043f r2, int r3, int r4, int r5, java.lang.String r6) {
                r0 = this;
                r0.<init>()
                r0.f10665a = r1
                r0.f10666b = r2
                r0.f10667c = r3
                r0.f10668d = r4
                r0.f10669e = r5
                r0.f10670f = r6
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends K4.x.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.media.session.MediaController.TransportControls f10671a;

        public f(android.media.session.MediaController.TransportControls r1) {
                r0 = this;
                r0.<init>()
                r0.f10671a = r1
                return
        }

        public final void a(java.lang.String r2, android.os.Bundle r3) {
                r1 = this;
                if (r2 != 0) goto L3
                goto L1e
            L3:
                java.lang.String r0 = "android.support.v4.media.session.action.FOLLOW"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L14
                java.lang.String r0 = "android.support.v4.media.session.action.UNFOLLOW"
                boolean r0 = r2.equals(r0)
                if (r0 != 0) goto L14
                goto L1e
            L14:
                if (r3 == 0) goto L24
                java.lang.String r0 = "android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE"
                boolean r0 = r3.containsKey(r0)
                if (r0 == 0) goto L24
            L1e:
                android.media.session.MediaController$TransportControls r1 = r1.f10671a
                r1.sendCustomAction(r2, r3)
                return
            L24:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "An extra field android.support.v4.media.session.ARGUMENT_MEDIA_ATTRIBUTE is required for this action "
                java.lang.String r0 = "."
                java.lang.String r2 = F9.j.c(r3, r2, r0)
                r1.<init>(r2)
                throw r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends K4.x.f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends K4.x.g {
    }

    public x(android.content.Context r2, K4.A.h r3) {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = java.util.Collections.synchronizedSet(r0)
            r1.f10651b = r0
            K4.x$c r0 = new K4.x$c
            r0.<init>(r2, r3)
            r1.f10650a = r0
            return
    }

    public final void a(K4.y r5, int r6) {
            r4 = this;
            K4.x$c r4 = r4.f10650a
            android.media.session.MediaController r0 = r4.f10659a
            long r0 = r0.getFlags()
            r2 = 4
            long r0 = r0 & r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            return
        L12:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r1 = android.support.v4.media.MediaDescriptionCompat.CREATOR
            android.os.Parcelable r5 = K4.C1623c.a(r5, r1)
            java.lang.String r1 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
            r0.putParcelable(r1, r5)
            java.lang.String r5 = "android.support.v4.media.session.command.ARGUMENT_INDEX"
            r0.putInt(r5, r6)
            android.media.session.MediaController r4 = r4.f10659a
            java.lang.String r5 = "android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT"
            r6 = 0
            r4.sendCommand(r5, r0, r6)
            return
    }

    public final K4.x.d b() {
            r7 = this;
            K4.x$c r7 = r7.f10650a
            android.media.session.MediaController r7 = r7.f10659a
            android.media.session.MediaController$PlaybackInfo r7 = r7.getPlaybackInfo()
            if (r7 == 0) goto L2c
            K4.x$d r0 = new K4.x$d
            int r1 = r7.getPlaybackType()
            android.media.AudioAttributes r2 = r7.getAudioAttributes()
            z3.f r2 = p509z3.C7043f.b(r2)
            int r3 = r7.getVolumeControl()
            int r4 = r7.getMaxVolume()
            int r5 = r7.getCurrentVolume()
            java.lang.String r6 = r7.getVolumeControlId()
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L2c:
            r7 = 0
            return r7
    }

    public final K4.C c() {
            r2 = this;
            K4.x$c r2 = r2.f10650a
            K4.A$h r0 = r2.f10663e
            K4.b r0 = r0.a()
            if (r0 == 0) goto L15
            K4.C r2 = r0.getPlaybackState()     // Catch: java.lang.Throwable -> Lf
            return r2
        Lf:
            r0 = move-exception
            java.lang.String r1 = "Dead object in getPlaybackState."
            C3.C1005x.e(r1, r0)
        L15:
            android.media.session.MediaController r2 = r2.f10659a
            android.media.session.PlaybackState r2 = r2.getPlaybackState()
            if (r2 == 0) goto L22
            K4.C r2 = K4.C.a(r2)
            goto L23
        L22:
            r2 = 0
        L23:
            return r2
    }

    public final K4.x.h d() {
            r1 = this;
            K4.x$c r1 = r1.f10650a
            android.media.session.MediaController r1 = r1.f10659a
            android.media.session.MediaController$TransportControls r1 = r1.getTransportControls()
            K4.x$h r0 = new K4.x$h
            r0.<init>(r1)
            return r0
    }

    public final void e(K4.y r5) {
            r4 = this;
            K4.x$c r4 = r4.f10650a
            android.media.session.MediaController r0 = r4.f10659a
            long r0 = r0.getFlags()
            r2 = 4
            long r0 = r0 & r2
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L12
            return
        L12:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            android.os.Parcelable$Creator<android.support.v4.media.MediaDescriptionCompat> r1 = android.support.v4.media.MediaDescriptionCompat.CREATOR
            android.os.Parcelable r5 = K4.C1623c.a(r5, r1)
            java.lang.String r1 = "android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"
            r0.putParcelable(r1, r5)
            android.media.session.MediaController r4 = r4.f10659a
            java.lang.String r5 = "android.support.v4.media.session.command.REMOVE_QUEUE_ITEM"
            r1 = 0
            r4.sendCommand(r5, r0, r1)
            return
    }
}
