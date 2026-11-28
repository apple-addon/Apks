package K4;

/* JADX INFO: renamed from: K4.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1624d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K4.C1624d.f f10537a;

    /* JADX INFO: renamed from: K4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<K4.C1624d.g> f10538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.ref.WeakReference<android.os.Messenger> f10539b;

        public a(K4.C1624d.e r2) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r2)
                r1.f10538a = r0
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r7) {
                r6 = this;
                java.lang.String r0 = "\n  Client version: 1\n  Service version: "
                java.lang.String r1 = "Unhandled message: "
                java.lang.ref.WeakReference<android.os.Messenger> r2 = r6.f10539b
                if (r2 != 0) goto L9
                goto L78
            L9:
                java.lang.Object r2 = r2.get()
                android.os.Messenger r2 = (android.os.Messenger) r2
                java.lang.ref.WeakReference<K4.d$g> r6 = r6.f10538a
                java.lang.Object r6 = r6.get()
                K4.d$g r6 = (K4.C1624d.g) r6
                if (r2 == 0) goto L78
                if (r6 != 0) goto L1c
                goto L78
            L1c:
                android.os.Bundle r3 = r7.getData()
                if (r3 == 0) goto L2e
                java.lang.Class<K4.A> r4 = K4.A.class
                java.lang.ClassLoader r4 = r4.getClassLoader()
                r4.getClass()
                r3.setClassLoader(r4)
            L2e:
                int r4 = r7.what     // Catch: android.os.BadParcelableException -> L73
                r5 = 3
                if (r4 == r5) goto L4b
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: android.os.BadParcelableException -> L73
                r6.<init>(r1)     // Catch: android.os.BadParcelableException -> L73
                r6.append(r7)     // Catch: android.os.BadParcelableException -> L73
                r6.append(r0)     // Catch: android.os.BadParcelableException -> L73
                int r7 = r7.arg1     // Catch: android.os.BadParcelableException -> L73
                r6.append(r7)     // Catch: android.os.BadParcelableException -> L73
                java.lang.String r6 = r6.toString()     // Catch: android.os.BadParcelableException -> L73
                C3.C1005x.g(r6)     // Catch: android.os.BadParcelableException -> L73
                return
            L4b:
                java.lang.String r7 = "data_options"
                android.os.Bundle r7 = r3.getBundle(r7)     // Catch: android.os.BadParcelableException -> L73
                android.os.Bundle r7 = C3.d0.n(r7)     // Catch: android.os.BadParcelableException -> L73
                java.lang.String r0 = "data_notify_children_changed_options"
                android.os.Bundle r0 = r3.getBundle(r0)     // Catch: android.os.BadParcelableException -> L73
                C3.d0.n(r0)     // Catch: android.os.BadParcelableException -> L73
                java.lang.String r0 = "data_media_item_id"
                java.lang.String r0 = r3.getString(r0)     // Catch: android.os.BadParcelableException -> L73
                java.lang.String r1 = "data_media_item_list"
                java.util.ArrayList r1 = r3.getParcelableArrayList(r1)     // Catch: android.os.BadParcelableException -> L73
                android.os.Parcelable$Creator<K4.d$h> r3 = K4.C1624d.h.CREATOR     // Catch: android.os.BadParcelableException -> L73
                K4.C1623c.b(r1, r3)     // Catch: android.os.BadParcelableException -> L73
                r6.a(r2, r0, r7)     // Catch: android.os.BadParcelableException -> L73
                return
            L73:
                java.lang.String r6 = "Could not unparcel the data."
                C3.C1005x.d(r6)
            L78:
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.C1624d.b.a f10540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K4.C1624d.e f10541b;

        /* JADX INFO: renamed from: K4.d$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.media.browse.MediaBrowser.ConnectionCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.C1624d.b f10542a;

            public a(K4.C1624d.b r1) {
                    r0 = this;
                    r0.f10542a = r1
                    r0.<init>()
                    return
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnected() {
                    r10 = this;
                    r0 = 0
                    K4.d$b r10 = r10.f10542a
                    K4.d$e r1 = r10.f10541b
                    r2 = 0
                    if (r1 == 0) goto L9f
                    android.media.browse.MediaBrowser r3 = r1.f10546b
                    android.os.Bundle r4 = r3.getExtras()     // Catch: java.lang.IllegalStateException -> L99
                    android.os.Bundle r4 = C3.d0.n(r4)     // Catch: java.lang.IllegalStateException -> L99
                    if (r4 != 0) goto L16
                    goto L9f
                L16:
                    java.lang.String r5 = "extra_service_version"
                    r4.getInt(r5, r0)
                    java.lang.String r5 = "extra_messenger"
                    android.os.IBinder r5 = r4.getBinder(r5)
                    if (r5 == 0) goto L69
                    K4.d$i r6 = new K4.d$i
                    android.os.Bundle r7 = r1.f10547c
                    r6.<init>(r5, r7)
                    r1.f10550f = r6
                    android.os.Messenger r5 = new android.os.Messenger
                    K4.d$a r7 = r1.f10548d
                    r5.<init>(r7)
                    r1.f10551g = r5
                    r7.getClass()
                    java.lang.ref.WeakReference r8 = new java.lang.ref.WeakReference
                    r8.<init>(r5)
                    r7.f10539b = r8
                    android.content.Context r7 = r1.f10545a     // Catch: android.os.RemoteException -> L64
                    android.os.Bundle r8 = new android.os.Bundle     // Catch: android.os.RemoteException -> L64
                    r8.<init>()     // Catch: android.os.RemoteException -> L64
                    java.lang.String r9 = "data_package_name"
                    java.lang.String r7 = r7.getPackageName()     // Catch: android.os.RemoteException -> L64
                    r8.putString(r9, r7)     // Catch: android.os.RemoteException -> L64
                    java.lang.String r7 = "data_calling_pid"
                    int r9 = android.os.Process.myPid()     // Catch: android.os.RemoteException -> L64
                    r8.putInt(r7, r9)     // Catch: android.os.RemoteException -> L64
                    java.lang.String r7 = "data_root_hints"
                    android.os.Bundle r9 = r6.f10556b     // Catch: android.os.RemoteException -> L64
                    r8.putBundle(r7, r9)     // Catch: android.os.RemoteException -> L64
                    r7 = 6
                    r6.a(r7, r8, r5)     // Catch: android.os.RemoteException -> L64
                    goto L69
                L64:
                    java.lang.String r5 = "Remote error registering client messenger."
                    C3.C1005x.f(r5)
                L69:
                    java.lang.String r5 = "extra_session_binder"
                    android.os.IBinder r4 = r4.getBinder(r5)
                    int r5 = K4.InterfaceC1622b.a.f10535f
                    if (r4 != 0) goto L75
                    r5 = r2
                    goto L8b
                L75:
                    java.lang.String r5 = "android.support.v4.media.session.IMediaSession"
                    android.os.IInterface r5 = r4.queryLocalInterface(r5)
                    if (r5 == 0) goto L84
                    boolean r6 = r5 instanceof K4.InterfaceC1622b
                    if (r6 == 0) goto L84
                    K4.b r5 = (K4.InterfaceC1622b) r5
                    goto L8b
                L84:
                    K4.b$a$a r5 = new K4.b$a$a
                    r5.<init>()
                    r5.f10536f = r4
                L8b:
                    if (r5 == 0) goto L9f
                    android.media.session.MediaSession$Token r3 = r3.getSessionToken()
                    K4.A$h r4 = new K4.A$h
                    r4.<init>(r3, r5)
                    r1.f10552h = r4
                    goto L9f
                L99:
                    r1 = move-exception
                    java.lang.String r3 = "Unexpected IllegalStateException"
                    C3.C1005x.e(r3, r1)
                L9f:
                    J4.o1$a r10 = (J4.C1441o1.a) r10
                    J4.o1 r10 = r10.f8860c
                    K4.d r1 = r10.f8851j
                    if (r1 == 0) goto Ld9
                    K4.d$f r1 = r1.f10537a
                    K4.A$h r3 = r1.f10552h
                    if (r3 != 0) goto Lba
                    android.media.browse.MediaBrowser r3 = r1.f10546b
                    android.media.session.MediaSession$Token r3 = r3.getSessionToken()
                    K4.A$h r4 = new K4.A$h
                    r4.<init>(r3, r2)
                    r1.f10552h = r4
                Lba:
                    K4.A$h r1 = r1.f10552h
                    J4.B r2 = r10.h()
                    J4.g1 r3 = new J4.g1
                    r3.<init>(r10, r0, r1)
                    r2.p0(r3)
                    J4.B r0 = r10.h()
                    android.os.Handler r0 = r0.f7998e
                    J4.c r1 = new J4.c
                    r2 = 1
                    r1.<init>(r10, r2)
                    r2 = 500(0x1f4, double:2.47E-321)
                    r0.postDelayed(r1, r2)
                Ld9:
                    return
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionFailed() {
                    r1 = this;
                    K4.d$b r1 = r1.f10542a
                    K4.d$e r0 = r1.f10541b
                    J4.o1$a r1 = (J4.C1441o1.a) r1
                    J4.o1 r1 = r1.f8860c
                    J4.B r1 = r1.h()
                    r1.release()
                    return
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public final void onConnectionSuspended() {
                    r3 = this;
                    K4.d$b r3 = r3.f10542a
                    K4.d$e r0 = r3.f10541b
                    if (r0 == 0) goto L19
                    r1 = 0
                    r0.f10550f = r1
                    r0.f10551g = r1
                    r0.f10552h = r1
                    K4.d$a r0 = r0.f10548d
                    r0.getClass()
                    java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                    r2.<init>(r1)
                    r0.f10539b = r2
                L19:
                    J4.o1$a r3 = (J4.C1441o1.a) r3
                    J4.o1 r3 = r3.f8860c
                    J4.B r3 = r3.h()
                    r3.release()
                    return
            }
        }

        public b() {
                r1 = this;
                r1.<init>()
                K4.d$b$a r0 = new K4.d$b$a
                r0.<init>(r1)
                r1.f10540a = r0
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {
    }

    /* JADX INFO: renamed from: K4.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"RestrictedApi"})
    public static class C0091d extends p067d.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Bundle f10543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final J4.C1493z f10544e;

        public C0091d(java.lang.String r1, android.os.Bundle r2, J4.C1493z r3, K4.C1624d.a r4) {
                r0 = this;
                r0.<init>(r4)
                r0.f10543d = r2
                r0.f10544e = r3
                return
        }

        @Override // p067d.b
        public final void a(int r3, android.os.Bundle r4) {
                r2 = this;
                J4.z r0 = r2.f10544e
                android.os.Bundle r4 = C3.d0.n(r4)
                r1 = -1
                android.os.Bundle r2 = r2.f10543d
                if (r3 == r1) goto L54
                if (r3 == 0) goto L40
                r0 = 1
                if (r3 == r0) goto L37
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unknown result code: "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = " (extras="
                r0.append(r3)
                r0.append(r2)
                java.lang.String r2 = ", resultData="
                r0.append(r2)
                r0.append(r4)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                C3.C1005x.g(r2)
                return
            L37:
                if (r2 != 0) goto L3b
                android.os.Bundle r2 = android.os.Bundle.EMPTY
            L3b:
                if (r4 != 0) goto L3f
                android.os.Bundle r2 = android.os.Bundle.EMPTY
            L3f:
                return
            L40:
                android.os.Bundle r3 = new android.os.Bundle
                r3.<init>(r2)
                r3.putAll(r4)
                J4.v4 r2 = new J4.v4
                r4 = 0
                r2.<init>(r4, r3)
                Zf.v r3 = r0.f9146a
                r3.l(r2)
                return
            L54:
                r0.a(r2, r4)
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e implements K4.C1624d.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f10545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.media.browse.MediaBrowser f10546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.os.Bundle f10547c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final K4.C1624d.a f10548d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final F.C1093a<java.lang.String, K4.C1624d.j> f10549e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public K4.C1624d.i f10550f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.os.Messenger f10551g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public K4.A.h f10552h;

        public e(android.content.Context r3, android.content.ComponentName r4, J4.C1441o1.a r5, android.os.Bundle r6) {
                r2 = this;
                r2.<init>()
                K4.d$a r0 = new K4.d$a
                r0.<init>(r2)
                r2.f10548d = r0
                F.a r0 = new F.a
                r0.<init>()
                r2.f10549e = r0
                r2.f10545a = r3
                android.os.Bundle r0 = new android.os.Bundle
                if (r6 == 0) goto L1b
                r0.<init>(r6)
                goto L1e
            L1b:
                r0.<init>()
            L1e:
                r2.f10547c = r0
                java.lang.String r6 = "extra_client_version"
                r1 = 1
                r0.putInt(r6, r1)
                java.lang.String r6 = "extra_calling_pid"
                int r1 = android.os.Process.myPid()
                r0.putInt(r6, r1)
                r5.f10541b = r2
                android.media.browse.MediaBrowser r6 = new android.media.browse.MediaBrowser
                K4.d$b$a r5 = r5.f10540a
                r5.getClass()
                r6.<init>(r3, r4, r5, r0)
                r2.f10546b = r6
                return
        }

        @Override // K4.C1624d.g
        public final void a(android.os.Messenger r2, java.lang.String r3, android.os.Bundle r4) {
                r1 = this;
                android.os.Messenger r0 = r1.f10551g
                if (r0 == r2) goto L5
                goto L46
            L5:
                if (r3 != 0) goto L9
                r1 = 0
                goto L11
            L9:
                F.a<java.lang.String, K4.d$j> r1 = r1.f10549e
                java.lang.Object r1 = r1.get(r3)
                K4.d$j r1 = (K4.C1624d.j) r1
            L11:
                if (r1 != 0) goto L25
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "onLoadChildren for id that isn't subscribed id="
                r1.<init>(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                C3.C1005x.b(r1)
                return
            L25:
                r2 = 0
            L26:
                java.util.ArrayList r3 = r1.f10558b
                int r0 = r3.size()
                if (r2 >= r0) goto L46
                java.lang.Object r3 = r3.get(r2)
                android.os.Bundle r3 = (android.os.Bundle) r3
                boolean r3 = Ei.k0.e(r3, r4)
                if (r3 == 0) goto L43
                java.util.ArrayList r1 = r1.f10557a
                java.lang.Object r1 = r1.get(r2)
                K4.d$k r1 = (K4.C1624d.k) r1
                return
            L43:
                int r2 = r2 + 1
                goto L26
            L46:
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends K4.C1624d.e {
    }

    /* JADX INFO: renamed from: K4.d$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        void a(android.os.Messenger r1, java.lang.String r2, android.os.Bundle r3);
    }

    /* JADX INFO: renamed from: K4.d$h */
    /* JADX INFO: compiled from: MusicApp */
    @android.annotation.SuppressLint({"BanParcelableUsage"})
    public static class h implements android.os.Parcelable {
        public static final android.os.Parcelable.Creator<K4.C1624d.h> CREATOR = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10553a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.y f10554b;

        /* JADX INFO: renamed from: K4.d$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.os.Parcelable.Creator<K4.C1624d.h> {
            @Override // android.os.Parcelable.Creator
            public final K4.C1624d.h createFromParcel(android.os.Parcel r1) {
                    r0 = this;
                    K4.d$h r0 = new K4.d$h
                    r0.<init>(r1)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final K4.C1624d.h[] newArray(int r1) {
                    r0 = this;
                    K4.d$h[] r0 = new K4.C1624d.h[r1]
                    return r0
            }
        }

        static {
                K4.d$h$a r0 = new K4.d$h$a
                r0.<init>()
                K4.C1624d.h.CREATOR = r0
                return
        }

        public h(K4.y r2, int r3) {
                r1 = this;
                r1.<init>()
                java.lang.String r0 = r2.f10672a
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L10
                r1.f10553a = r3
                r1.f10554b = r2
                return
            L10:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "description must have a non-empty media id"
                r1.<init>(r2)
                throw r1
        }

        public h(android.os.Parcel r2) {
                r1 = this;
                r1.<init>()
                int r0 = r2.readInt()
                r1.f10553a = r0
                android.os.Parcelable$Creator<K4.y> r0 = K4.y.CREATOR
                java.lang.Object r2 = r0.createFromParcel(r2)
                K4.y r2 = (K4.y) r2
                r1.f10554b = r2
                return
        }

        public static void a(java.util.List r4) {
                if (r4 != 0) goto L3
                goto L38
            L3:
                java.util.ArrayList r0 = new java.util.ArrayList
                int r1 = r4.size()
                r0.<init>(r1)
                java.util.Iterator r4 = r4.iterator()
            L10:
                boolean r1 = r4.hasNext()
                if (r1 == 0) goto L38
                java.lang.Object r1 = r4.next()
                android.media.browse.MediaBrowser$MediaItem r1 = (android.media.browse.MediaBrowser.MediaItem) r1
                if (r1 != 0) goto L20
                r1 = 0
                goto L32
            L20:
                int r2 = r1.getFlags()
                android.media.MediaDescription r1 = r1.getDescription()
                K4.y r1 = K4.y.a(r1)
                K4.d$h r3 = new K4.d$h
                r3.<init>(r1, r2)
                r1 = r3
            L32:
                if (r1 == 0) goto L10
                r0.add(r1)
                goto L10
            L38:
                return
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
                r0 = this;
                r0 = 0
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MediaItem{mFlags="
                r0.<init>(r1)
                int r1 = r2.f10553a
                r0.append(r1)
                java.lang.String r1 = ", mDescription="
                r0.append(r1)
                K4.y r2 = r2.f10554b
                r0.append(r2)
                r2 = 125(0x7d, float:1.75E-43)
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r2, int r3) {
                r1 = this;
                int r0 = r1.f10553a
                r2.writeInt(r0)
                K4.y r1 = r1.f10554b
                r1.writeToParcel(r2, r3)
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Messenger f10555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Bundle f10556b;

        public i(android.os.IBinder r2, android.os.Bundle r3) {
                r1 = this;
                r1.<init>()
                android.os.Messenger r0 = new android.os.Messenger
                r0.<init>(r2)
                r1.f10555a = r0
                r1.f10556b = r3
                return
        }

        public final void a(int r2, android.os.Bundle r3, android.os.Messenger r4) throws android.os.RemoteException {
                r1 = this;
                android.os.Messenger r1 = r1.f10555a
                android.os.IBinder r0 = r1.getBinder()
                boolean r0 = r0.isBinderAlive()
                if (r0 != 0) goto Ld
                return
            Ld:
                android.os.Message r0 = android.os.Message.obtain()
                r0.what = r2
                r2 = 1
                r0.arg1 = r2
                if (r3 == 0) goto L1b
                r0.setData(r3)
            L1b:
                r0.replyTo = r4
                r1.send(r0)
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f10557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.ArrayList f10558b;

        public j() {
                r1 = this;
                r1.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f10557a = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r1.f10558b = r0
                return
        }
    }

    /* JADX INFO: renamed from: K4.d$k */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class k {

        /* JADX INFO: renamed from: K4.d$k$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.media.browse.MediaBrowser.SubscriptionCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.C1624d.k f10559a;

            public a(K4.C1624d.k r1) {
                    r0 = this;
                    r0.f10559a = r1
                    r0.<init>()
                    return
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(java.lang.String r1, java.util.List<android.media.browse.MediaBrowser.MediaItem> r2) {
                    r0 = this;
                    K4.C1624d.h.a(r2)
                    return
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(java.lang.String r1) {
                    r0 = this;
                    K4.d$k r0 = r0.f10559a
                    r0.getClass()
                    return
            }
        }

        /* JADX INFO: renamed from: K4.d$k$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b extends K4.C1624d.k.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K4.C1624d.k f10560b;

            public b(K4.C1624d.k r1) {
                    r0 = this;
                    r0.f10560b = r1
                    r0.<init>(r1)
                    return
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(java.lang.String r1, java.util.List<android.media.browse.MediaBrowser.MediaItem> r2, android.os.Bundle r3) {
                    r0 = this;
                    C3.d0.n(r3)
                    K4.C1624d.h.a(r2)
                    return
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(java.lang.String r1, android.os.Bundle r2) {
                    r0 = this;
                    C3.d0.n(r2)
                    K4.d$k r0 = r0.f10560b
                    r0.getClass()
                    return
            }
        }

        public k() {
                r1 = this;
                r1.<init>()
                android.os.Binder r0 = new android.os.Binder
                r0.<init>()
                K4.d$k$b r0 = new K4.d$k$b
                r0.<init>(r1)
                return
        }
    }

    public C1624d(android.content.Context r2, android.content.ComponentName r3, J4.C1441o1.a r4, android.os.Bundle r5) {
            r1 = this;
            r1.<init>()
            K4.d$f r0 = new K4.d$f
            r0.<init>(r2, r3, r4, r5)
            r1.f10537a = r0
            return
    }

    public final void a() {
            r4 = this;
            K4.d$f r4 = r4.f10537a
            K4.d$i r0 = r4.f10550f
            if (r0 == 0) goto L15
            android.os.Messenger r1 = r4.f10551g
            if (r1 == 0) goto L15
            r2 = 7
            r3 = 0
            r0.a(r2, r3, r1)     // Catch: android.os.RemoteException -> L10
            goto L15
        L10:
            java.lang.String r0 = "Remote error unregistering client messenger."
            C3.C1005x.f(r0)
        L15:
            android.media.browse.MediaBrowser r4 = r4.f10546b
            r4.disconnect()
            return
    }
}
