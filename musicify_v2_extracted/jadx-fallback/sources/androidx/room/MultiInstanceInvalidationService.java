package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/room/MultiInstanceInvalidationService;", "Landroid/app/Service;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MultiInstanceInvalidationService extends android.app.Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.LinkedHashMap f33665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.room.MultiInstanceInvalidationService.b f33666c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.room.MultiInstanceInvalidationService.a f33667d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.room.InterfaceC2974h.a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ androidx.room.MultiInstanceInvalidationService f33668g;

        public a(androidx.room.MultiInstanceInvalidationService r1) {
                r0 = this;
                r0.f33668g = r1
                r0.<init>()
                java.lang.String r1 = androidx.room.InterfaceC2974h.f33748b
                r0.attachInterface(r0, r1)
                return
        }

        @Override // androidx.room.InterfaceC2974h
        public final void D1(int r8, java.lang.String[] r9) {
                r7 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.l.g(r9, r0)
                androidx.room.MultiInstanceInvalidationService r7 = r7.f33668g
                androidx.room.MultiInstanceInvalidationService$b r0 = r7.f33666c
                monitor-enter(r0)
                java.util.LinkedHashMap r1 = r7.f33665b     // Catch: java.lang.Throwable -> L5e
                java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L5e
                java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L5e
                java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L5e
                if (r1 != 0) goto L1a
                monitor-exit(r0)
                return
            L1a:
                androidx.room.MultiInstanceInvalidationService$b r2 = r7.f33666c     // Catch: java.lang.Throwable -> L5e
                int r2 = r2.beginBroadcast()     // Catch: java.lang.Throwable -> L5e
                r3 = 0
            L21:
                if (r3 >= r2) goto L60
                androidx.room.MultiInstanceInvalidationService$b r4 = r7.f33666c     // Catch: java.lang.Throwable -> L53
                java.lang.Object r4 = r4.getBroadcastCookie(r3)     // Catch: java.lang.Throwable -> L53
                java.lang.String r5 = "null cannot be cast to non-null type kotlin.Int"
                kotlin.jvm.internal.l.e(r4, r5)     // Catch: java.lang.Throwable -> L53
                java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Throwable -> L53
                int r5 = r4.intValue()     // Catch: java.lang.Throwable -> L53
                java.util.LinkedHashMap r6 = r7.f33665b     // Catch: java.lang.Throwable -> L53
                java.lang.Object r4 = r6.get(r4)     // Catch: java.lang.Throwable -> L53
                java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L53
                if (r8 == r5) goto L55
                boolean r4 = r1.equals(r4)     // Catch: java.lang.Throwable -> L53
                if (r4 != 0) goto L45
                goto L55
            L45:
                androidx.room.MultiInstanceInvalidationService$b r4 = r7.f33666c     // Catch: java.lang.Throwable -> L53 android.os.RemoteException -> L55
                android.os.IInterface r4 = r4.getBroadcastItem(r3)     // Catch: java.lang.Throwable -> L53 android.os.RemoteException -> L55
                androidx.room.g r4 = (androidx.room.InterfaceC2973g) r4     // Catch: java.lang.Throwable -> L53 android.os.RemoteException -> L55
                r4.d0(r9)     // Catch: java.lang.Throwable -> L53 android.os.RemoteException -> L55
                kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L53 android.os.RemoteException -> L55
                goto L55
            L53:
                r8 = move-exception
                goto L58
            L55:
                int r3 = r3 + 1
                goto L21
            L58:
                androidx.room.MultiInstanceInvalidationService$b r7 = r7.f33666c     // Catch: java.lang.Throwable -> L5e
                r7.finishBroadcast()     // Catch: java.lang.Throwable -> L5e
                throw r8     // Catch: java.lang.Throwable -> L5e
            L5e:
                r7 = move-exception
                goto L69
            L60:
                androidx.room.MultiInstanceInvalidationService$b r7 = r7.f33666c     // Catch: java.lang.Throwable -> L5e
                r7.finishBroadcast()     // Catch: java.lang.Throwable -> L5e
                kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5e
                monitor-exit(r0)
                return
            L69:
                monitor-exit(r0)
                throw r7
        }

        @Override // androidx.room.InterfaceC2974h
        public final void H3(androidx.room.InterfaceC2973g r3, int r4) {
                r2 = this;
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r3, r0)
                androidx.room.MultiInstanceInvalidationService r2 = r2.f33668g
                androidx.room.MultiInstanceInvalidationService$b r0 = r2.f33666c
                monitor-enter(r0)
                androidx.room.MultiInstanceInvalidationService$b r1 = r2.f33666c     // Catch: java.lang.Throwable -> L1d
                r1.unregister(r3)     // Catch: java.lang.Throwable -> L1d
                java.util.LinkedHashMap r2 = r2.f33665b     // Catch: java.lang.Throwable -> L1d
                java.lang.Integer r3 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L1d
                java.lang.Object r2 = r2.remove(r3)     // Catch: java.lang.Throwable -> L1d
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L1d
                monitor-exit(r0)
                return
            L1d:
                r2 = move-exception
                monitor-exit(r0)
                throw r2
        }

        @Override // androidx.room.InterfaceC2974h
        public final int u2(androidx.room.InterfaceC2973g r6, java.lang.String r7) {
                r5 = this;
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r6, r0)
                r0 = 0
                if (r7 != 0) goto L9
                return r0
            L9:
                androidx.room.MultiInstanceInvalidationService r5 = r5.f33668g
                androidx.room.MultiInstanceInvalidationService$b r1 = r5.f33666c
                monitor-enter(r1)
                int r2 = r5.f33664a     // Catch: java.lang.Throwable -> L2b
                int r2 = r2 + 1
                r5.f33664a = r2     // Catch: java.lang.Throwable -> L2b
                androidx.room.MultiInstanceInvalidationService$b r3 = r5.f33666c     // Catch: java.lang.Throwable -> L2b
                java.lang.Integer r4 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2b
                boolean r6 = r3.register(r6, r4)     // Catch: java.lang.Throwable -> L2b
                if (r6 == 0) goto L2d
                java.lang.Integer r6 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L2b
                java.util.LinkedHashMap r5 = r5.f33665b     // Catch: java.lang.Throwable -> L2b
                r5.put(r6, r7)     // Catch: java.lang.Throwable -> L2b
                r0 = r2
                goto L33
            L2b:
                r5 = move-exception
                goto L35
            L2d:
                int r6 = r5.f33664a     // Catch: java.lang.Throwable -> L2b
                int r6 = r6 + (-1)
                r5.f33664a = r6     // Catch: java.lang.Throwable -> L2b
            L33:
                monitor-exit(r1)
                return r0
            L35:
                monitor-exit(r1)
                throw r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends android.os.RemoteCallbackList<androidx.room.InterfaceC2973g> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.room.MultiInstanceInvalidationService f33669a;

        public b(androidx.room.MultiInstanceInvalidationService r1) {
                r0 = this;
                r0.f33669a = r1
                r0.<init>()
                return
        }

        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(android.os.IInterface r2, java.lang.Object r3) {
                r1 = this;
                androidx.room.g r2 = (androidx.room.InterfaceC2973g) r2
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r2 = "cookie"
                kotlin.jvm.internal.l.g(r3, r2)
                androidx.room.MultiInstanceInvalidationService r1 = r1.f33669a
                java.util.LinkedHashMap r1 = r1.f33665b
                java.lang.Integer r3 = (java.lang.Integer) r3
                r1.remove(r3)
                return
        }
    }

    public MultiInstanceInvalidationService() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f33665b = r0
            androidx.room.MultiInstanceInvalidationService$b r0 = new androidx.room.MultiInstanceInvalidationService$b
            r0.<init>(r1)
            r1.f33666c = r0
            androidx.room.MultiInstanceInvalidationService$a r0 = new androidx.room.MultiInstanceInvalidationService$a
            r0.<init>(r1)
            r1.f33667d = r0
            return
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r2, r0)
            androidx.room.MultiInstanceInvalidationService$a r1 = r1.f33667d
            return r1
    }
}
