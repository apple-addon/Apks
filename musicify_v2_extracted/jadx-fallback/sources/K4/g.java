package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends android.app.Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public K4.g.f f10565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K4.g.i f10566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K4.g.c f10567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<K4.g.c> f10568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F.C1093a<android.os.IBinder, K4.g.c> f10569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public K4.g.c f10570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final K4.g.k f10571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public K4.A.h f10572h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends K4.g.C0092g<java.util.List<K4.C1624d.h>> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ K4.g.c f10573f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f10574g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f10575h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f10576i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ K4.g f10577j;

        public a(K4.g r1, java.lang.String r2, K4.g.c r3, java.lang.String r4, android.os.Bundle r5, android.os.Bundle r6) {
                r0 = this;
                r0.f10577j = r1
                r0.f10573f = r3
                r0.f10574g = r4
                r0.f10575h = r5
                r0.f10576i = r6
                r0.<init>(r2)
                return
        }

        @Override // K4.g.C0092g
        public final void d(java.util.List<K4.C1624d.h> r6) {
                r5 = this;
                java.util.List r6 = (java.util.List) r6
                K4.g r0 = r5.f10577j
                F.a<android.os.IBinder, K4.g$c> r0 = r0.f10569e
                K4.g$c r1 = r5.f10573f
                K4.g$j r2 = r1.f10584e
                r2.getClass()
                android.os.Messenger r3 = r2.f10603a
                android.os.IBinder r3 = r3.getBinder()
                java.lang.Object r0 = r0.get(r3)
                java.lang.String r3 = r1.f10580a
                java.lang.String r4 = r5.f10574g
                if (r0 == r1) goto L37
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Not sending onLoadChildren result for connection that has been disconnected. pkg="
                r5.<init>(r6)
                r5.append(r3)
                java.lang.String r6 = " id="
                r5.append(r6)
                r5.append(r4)
                java.lang.String r5 = r5.toString()
                C3.C1005x.b(r5)
                return
            L37:
                int r0 = r5.f10600e
                r0 = r0 & 1
                android.os.Bundle r1 = r5.f10575h
                if (r0 == 0) goto L43
                java.util.List r6 = K4.g.a(r6, r1)
            L43:
                android.os.Bundle r5 = r5.f10576i     // Catch: android.os.RemoteException -> L49
                r2.a(r4, r6, r1, r5)     // Catch: android.os.RemoteException -> L49
                return
            L49:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "Calling onLoadChildren() failed for id="
                r5.<init>(r6)
                r5.append(r4)
                java.lang.String r6 = " package="
                r5.append(r6)
                r5.append(r3)
                java.lang.String r5 = r5.toString()
                C3.C1005x.g(r5)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f10578a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.os.Bundle f10579b;

        public b(java.lang.String r1, android.os.Bundle r2) {
                r0 = this;
                r0.<init>()
                if (r1 == 0) goto La
                r0.f10578a = r1
                r0.f10579b = r2
                return
            La:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead"
                r0.<init>(r1)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.os.IBinder.DeathRecipient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f10580a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f10581b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f10582c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final K4.B.b f10583d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final K4.g.j f10584e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.util.HashMap<java.lang.String, java.util.List<p448w2.b<android.os.IBinder, android.os.Bundle>>> f10585f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ K4.g f10586g;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements java.lang.Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.g.c f10587a;

            public a(K4.g.c r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f10587a = r1
                    return
            }

            @Override // java.lang.Runnable
            public final void run() {
                    r1 = this;
                    K4.g$c r1 = r1.f10587a
                    K4.g r0 = r1.f10586g
                    F.a<android.os.IBinder, K4.g$c> r0 = r0.f10569e
                    K4.g$j r1 = r1.f10584e
                    r1.getClass()
                    android.os.Messenger r1 = r1.f10603a
                    android.os.IBinder r1 = r1.getBinder()
                    r0.remove(r1)
                    return
            }
        }

        public c(K4.g r1, java.lang.String r2, int r3, int r4, K4.g.j r5) {
                r0 = this;
                r0.<init>()
                r0.f10586g = r1
                java.util.HashMap r1 = new java.util.HashMap
                r1.<init>()
                r0.f10585f = r1
                r0.f10580a = r2
                r0.f10581b = r3
                r0.f10582c = r4
                K4.B$b r1 = new K4.B$b
                r1.<init>(r2, r3, r4)
                r0.f10583d = r1
                r0.f10584e = r5
                return
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
                r2 = this;
                K4.g r0 = r2.f10586g
                K4.g$k r0 = r0.f10571g
                K4.g$c$a r1 = new K4.g$c$a
                r1.<init>(r2)
                r0.post(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.ArrayList f10588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public K4.g.d.a f10589b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.os.Messenger f10590c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ K4.g f10591d;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends android.service.media.MediaBrowserService {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ K4.g.e f10592a;

            public a(K4.g.e r1, android.content.Context r2) {
                    r0 = this;
                    r0.f10592a = r1
                    r0.<init>()
                    r0.attachBaseContext(r2)
                    return
            }

            @Override // android.service.media.MediaBrowserService
            public final android.service.media.MediaBrowserService.BrowserRoot onGetRoot(java.lang.String r12, int r13, android.os.Bundle r14) {
                    r11 = this;
                    android.os.Bundle r14 = C3.d0.n(r14)
                    r0 = 0
                    if (r14 != 0) goto L9
                    r1 = r0
                    goto Le
                L9:
                    android.os.Bundle r1 = new android.os.Bundle
                    r1.<init>(r14)
                Le:
                    K4.g$e r11 = r11.f10592a
                    K4.g r14 = r11.f10591d
                    r2 = -1
                    if (r1 == 0) goto L62
                    r3 = 0
                    java.lang.String r4 = "extra_client_version"
                    int r3 = r1.getInt(r4, r3)
                    if (r3 == 0) goto L62
                    r1.remove(r4)
                    android.os.Messenger r3 = new android.os.Messenger
                    K4.g$k r4 = r14.f10571g
                    r3.<init>(r4)
                    r11.f10590c = r3
                    java.lang.String r3 = "extra_service_version"
                    r4 = 2
                    android.os.Bundle r3 = F9.f.b(r4, r3)
                    android.os.Messenger r4 = r11.f10590c
                    android.os.IBinder r4 = r4.getBinder()
                    java.lang.String r5 = "extra_messenger"
                    r3.putBinder(r5, r4)
                    K4.A$h r4 = r14.f10572h
                    if (r4 == 0) goto L52
                    K4.b r4 = r4.a()
                    if (r4 != 0) goto L48
                    r4 = r0
                    goto L4c
                L48:
                    android.os.IBinder r4 = r4.asBinder()
                L4c:
                    java.lang.String r5 = "extra_session_binder"
                    r3.putBinder(r5, r4)
                    goto L57
                L52:
                    java.util.ArrayList r4 = r11.f10588a
                    r4.add(r3)
                L57:
                    java.lang.String r4 = "extra_calling_pid"
                    int r2 = r1.getInt(r4, r2)
                    r1.remove(r4)
                L60:
                    r8 = r2
                    goto L64
                L62:
                    r3 = r0
                    goto L60
                L64:
                    K4.g$c r5 = new K4.g$c
                    K4.g r6 = r11.f10591d
                    r10 = 0
                    r7 = r12
                    r9 = r13
                    r5.<init>(r6, r7, r8, r9, r10)
                    r14.f10570f = r5
                    K4.g$b r12 = r14.c(r7, r9, r1)
                    r14.f10570f = r0
                    if (r12 != 0) goto L7a
                    r11 = r0
                    goto L95
                L7a:
                    android.os.Messenger r11 = r11.f10590c
                    if (r11 == 0) goto L83
                    java.util.ArrayList<K4.g$c> r11 = r14.f10568d
                    r11.add(r5)
                L83:
                    android.os.Bundle r11 = r12.f10579b
                    if (r3 != 0) goto L89
                    r3 = r11
                    goto L8e
                L89:
                    if (r11 == 0) goto L8e
                    r3.putAll(r11)
                L8e:
                    K4.g$b r11 = new K4.g$b
                    java.lang.String r12 = r12.f10578a
                    r11.<init>(r12, r3)
                L95:
                    if (r11 != 0) goto L98
                    return r0
                L98:
                    android.service.media.MediaBrowserService$BrowserRoot r12 = new android.service.media.MediaBrowserService$BrowserRoot
                    java.lang.String r13 = r11.f10578a
                    android.os.Bundle r11 = r11.f10579b
                    r12.<init>(r13, r11)
                    return r12
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(java.lang.String r2, android.service.media.MediaBrowserService.Result<java.util.List<android.media.browse.MediaBrowser.MediaItem>> r3) {
                    r1 = this;
                    K4.g$h r0 = new K4.g$h
                    r0.<init>(r3)
                    K4.g$e r1 = r1.f10592a
                    r1.getClass()
                    K4.l r3 = new K4.l
                    r3.<init>(r2, r0)
                    K4.g r1 = r1.f10591d
                    K4.g$c r0 = r1.f10567c
                    r1.f10570f = r0
                    r1.d(r2, r3)
                    r2 = 0
                    r1.f10570f = r2
                    return
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadItem(java.lang.String r2, android.service.media.MediaBrowserService.Result<android.media.browse.MediaBrowser.MediaItem> r3) {
                    r1 = this;
                    K4.g$h r0 = new K4.g$h
                    r0.<init>(r3)
                    K4.g$e r1 = r1.f10592a
                    r1.getClass()
                    K4.n r3 = new K4.n
                    r3.<init>(r2, r0)
                    K4.g r1 = r1.f10591d
                    K4.g$c r0 = r1.f10567c
                    r1.f10570f = r0
                    r1.f(r2, r3)
                    r2 = 0
                    r1.f10570f = r2
                    return
            }
        }

        public d(K4.g r1) {
                r0 = this;
                r0.<init>()
                r0.f10591d = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f10588a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends K4.g.d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K4.g f10593e;

        /* JADX INFO: compiled from: MusicApp */
        public class a extends K4.g.d.a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ K4.g.e f10594b;

            public a(K4.g.e r1, android.content.Context r2) {
                    r0 = this;
                    r0.f10594b = r1
                    r0.<init>(r1, r2)
                    return
            }

            @Override // android.service.media.MediaBrowserService
            public final void onLoadChildren(java.lang.String r3, android.service.media.MediaBrowserService.Result<java.util.List<android.media.browse.MediaBrowser.MediaItem>> r4, android.os.Bundle r5) {
                    r2 = this;
                    android.os.Bundle r5 = C3.d0.n(r5)
                    K4.g$e r2 = r2.f10594b
                    K4.g r0 = r2.f10593e
                    K4.g$h r1 = new K4.g$h
                    r1.<init>(r4)
                    K4.o r4 = new K4.o
                    r4.<init>(r2, r3, r1, r5)
                    K4.g$c r1 = r0.f10567c
                    r0.f10570f = r1
                    r0.e(r3, r4, r5)
                    r3 = 0
                    r0.f10570f = r3
                    K4.g r2 = r2.f10593e
                    r2.f10570f = r3
                    return
            }
        }

        public e(K4.g r1) {
                r0 = this;
                r0.f10593e = r1
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f extends K4.g.e {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ K4.g f10595f;

        public f(K4.g r1) {
                r0 = this;
                r0.f10595f = r1
                r0.<init>(r1)
                return
        }
    }

    /* JADX INFO: renamed from: K4.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0092g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f10596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f10597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f10599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f10600e;

        public C0092g(java.lang.Object r1) {
                r0 = this;
                r0.<init>()
                r0.f10596a = r1
                return
        }

        public void a() {
                r2 = this;
                boolean r0 = r2.f10597b
                java.lang.Object r1 = r2.f10596a
                if (r0 != 0) goto L2a
                boolean r0 = r2.f10598c
                if (r0 != 0) goto L1e
                boolean r0 = r2.f10599d
                if (r0 != 0) goto L12
                r0 = 1
                r2.f10597b = r0
                return
            L12:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "detach() called when sendError() had already been called for: "
                java.lang.String r0 = G4.A.b(r1, r0)
                r2.<init>(r0)
                throw r2
            L1e:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "detach() called when sendResult() had already been called for: "
                java.lang.String r0 = G4.A.b(r1, r0)
                r2.<init>(r0)
                throw r2
            L2a:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r0 = "detach() called when detach() had already been called for: "
                java.lang.String r0 = G4.A.b(r1, r0)
                r2.<init>(r0)
                throw r2
        }

        public final boolean b() {
                r1 = this;
                boolean r0 = r1.f10597b
                if (r0 != 0) goto Lf
                boolean r0 = r1.f10598c
                if (r0 != 0) goto Lf
                boolean r1 = r1.f10599d
                if (r1 == 0) goto Ld
                goto Lf
            Ld:
                r1 = 0
                return r1
            Lf:
                r1 = 1
                return r1
        }

        public void c() {
                r3 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "It is not supported to send an error for "
                r1.<init>(r2)
                java.lang.Object r3 = r3.f10596a
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }

        public void d(T r1) {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final void e() {
                r3 = this;
                boolean r0 = r3.f10598c
                if (r0 != 0) goto Lf
                boolean r0 = r3.f10599d
                if (r0 != 0) goto Lf
                r0 = 1
                r3.f10599d = r0
                r3.c()
                return
            Lf:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "sendError() called when either sendResult() or sendError() had already been called for: "
                r1.<init>(r2)
                java.lang.Object r3 = r3.f10596a
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                r0.<init>(r3)
                throw r0
        }

        public final void f(T r3) {
                r2 = this;
                boolean r0 = r2.f10598c
                if (r0 != 0) goto Lf
                boolean r0 = r2.f10599d
                if (r0 != 0) goto Lf
                r0 = 1
                r2.f10598c = r0
                r2.d(r3)
                return
            Lf:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "sendResult() called when either sendResult() or sendError() had already been called for: "
                r0.<init>(r1)
                java.lang.Object r2 = r2.f10596a
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                r3.<init>(r2)
                throw r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.service.media.MediaBrowserService.Result f10601a;

        public h(android.service.media.MediaBrowserService.Result r1) {
                r0 = this;
                r0.<init>()
                r0.f10601a = r1
                return
        }

        public final void a(T r5) {
                r4 = this;
                boolean r0 = r5 instanceof java.util.List
                r1 = 0
                r2 = 0
                android.service.media.MediaBrowserService$Result r4 = r4.f10601a
                if (r0 == 0) goto L3c
                java.util.List r5 = (java.util.List) r5
                if (r5 != 0) goto Ld
                goto L38
            Ld:
                java.util.ArrayList r2 = new java.util.ArrayList
                int r0 = r5.size()
                r2.<init>(r0)
                java.util.Iterator r5 = r5.iterator()
            L1a:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto L38
                java.lang.Object r0 = r5.next()
                android.os.Parcel r0 = (android.os.Parcel) r0
                r0.setDataPosition(r1)
                android.os.Parcelable$Creator r3 = android.media.browse.MediaBrowser.MediaItem.CREATOR
                java.lang.Object r3 = r3.createFromParcel(r0)
                android.media.browse.MediaBrowser$MediaItem r3 = (android.media.browse.MediaBrowser.MediaItem) r3
                r2.add(r3)
                r0.recycle()
                goto L1a
            L38:
                r4.sendResult(r2)
                return
            L3c:
                boolean r0 = r5 instanceof android.os.Parcel
                if (r0 == 0) goto L52
                android.os.Parcel r5 = (android.os.Parcel) r5
                r5.setDataPosition(r1)
                android.os.Parcelable$Creator r0 = android.media.browse.MediaBrowser.MediaItem.CREATOR
                java.lang.Object r0 = r0.createFromParcel(r5)
                r4.sendResult(r0)
                r5.recycle()
                return
            L52:
                r4.sendResult(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K4.g f10602a;

        public i(K4.g r1) {
                r0 = this;
                r0.<init>()
                r0.f10602a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.os.Messenger f10603a;

        public j(android.os.Messenger r1) {
                r0 = this;
                r0.<init>()
                r0.f10603a = r1
                return
        }

        public final void a(java.lang.String r3, java.util.List<K4.C1624d.h> r4, android.os.Bundle r5, android.os.Bundle r6) throws android.os.RemoteException {
                r2 = this;
                android.os.Bundle r0 = new android.os.Bundle
                r0.<init>()
                java.lang.String r1 = "data_media_item_id"
                r0.putString(r1, r3)
                java.lang.String r3 = "data_options"
                r0.putBundle(r3, r5)
                java.lang.String r3 = "data_notify_children_changed_options"
                r0.putBundle(r3, r6)
                if (r4 == 0) goto L21
                android.os.Parcelable$Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> r3 = android.support.v4.media.MediaBrowserCompat$MediaItem.CREATOR
                java.util.ArrayList r3 = K4.C1623c.b(r4, r3)
                java.lang.String r4 = "data_media_item_list"
                r0.putParcelableArrayList(r4, r3)
            L21:
                android.os.Message r3 = android.os.Message.obtain()
                r4 = 3
                r3.what = r4
                r4 = 2
                r3.arg1 = r4
                r3.setData(r0)
                android.os.Messenger r2 = r2.f10603a
                r2.send(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends android.os.Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public K4.g f10604a;

        public final void a(java.lang.Runnable r3) {
                r2 = this;
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                android.os.Looper r1 = r2.getLooper()
                java.lang.Thread r1 = r1.getThread()
                if (r0 != r1) goto L12
                r3.run()
                return
            L12:
                r2.post(r3)
                return
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r13) {
                r12 = this;
                K4.g r0 = r12.f10604a
                if (r0 == 0) goto L151
                android.os.Bundle r12 = r13.getData()
                int r1 = r13.what
                java.lang.String r2 = "data_callback_token"
                java.lang.String r3 = "data_media_item_id"
                java.lang.String r4 = "data_result_receiver"
                K4.g$i r6 = r0.f10566b
                switch(r1) {
                    case 3: goto L12b;
                    case 4: goto L10f;
                    case 5: goto Le5;
                    case 6: goto Lb5;
                    case 7: goto La1;
                    case 8: goto L69;
                    case 9: goto L31;
                    default: goto L15;
                }
            L15:
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                java.lang.String r0 = "Unhandled message: "
                r12.<init>(r0)
                r12.append(r13)
                java.lang.String r0 = "\n  Service version: 2\n  Client version: "
                r12.append(r0)
                int r13 = r13.arg1
                r12.append(r13)
                java.lang.String r12 = r12.toString()
                C3.C1005x.g(r12)
                return
            L31:
                java.lang.String r0 = "data_custom_action_extras"
                android.os.Bundle r0 = r12.getBundle(r0)
                android.os.Bundle r9 = C3.d0.n(r0)
                java.lang.String r0 = "data_custom_action"
                java.lang.String r8 = r12.getString(r0)
                android.os.Parcelable r12 = r12.getParcelable(r4)
                r10 = r12
                d.b r10 = (p067d.b) r10
                K4.g$j r7 = new K4.g$j
                android.os.Messenger r12 = r13.replyTo
                r7.<init>(r12)
                r6.getClass()
                boolean r12 = android.text.TextUtils.isEmpty(r8)
                if (r12 != 0) goto L10e
                if (r10 != 0) goto L5c
                goto L10e
            L5c:
                K4.g r12 = r6.f10602a
                K4.g$k r12 = r12.f10571g
                K4.v r5 = new K4.v
                r5.<init>(r6, r7, r8, r9, r10)
                r12.a(r5)
                return
            L69:
                java.lang.String r0 = "data_search_extras"
                android.os.Bundle r0 = r12.getBundle(r0)
                android.os.Bundle r9 = C3.d0.n(r0)
                java.lang.String r0 = "data_search_query"
                java.lang.String r8 = r12.getString(r0)
                android.os.Parcelable r12 = r12.getParcelable(r4)
                r10 = r12
                d.b r10 = (p067d.b) r10
                K4.g$j r7 = new K4.g$j
                android.os.Messenger r12 = r13.replyTo
                r7.<init>(r12)
                r6.getClass()
                boolean r12 = android.text.TextUtils.isEmpty(r8)
                if (r12 != 0) goto L10e
                if (r10 != 0) goto L94
                goto L10e
            L94:
                K4.g r12 = r6.f10602a
                K4.g$k r12 = r12.f10571g
                K4.u r5 = new K4.u
                r5.<init>(r6, r7, r8, r9, r10)
                r12.a(r5)
                return
            La1:
                K4.g$j r12 = new K4.g$j
                android.os.Messenger r13 = r13.replyTo
                r12.<init>(r13)
                K4.g r13 = r6.f10602a
                K4.g$k r13 = r13.f10571g
                K4.t r0 = new K4.t
                r0.<init>(r6, r12)
                r13.a(r0)
                return
            Lb5:
                java.lang.String r0 = "data_root_hints"
                android.os.Bundle r0 = r12.getBundle(r0)
                android.os.Bundle r11 = C3.d0.n(r0)
                K4.g$j r7 = new K4.g$j
                android.os.Messenger r13 = r13.replyTo
                r7.<init>(r13)
                java.lang.String r13 = "data_package_name"
                java.lang.String r9 = r12.getString(r13)
                java.lang.String r13 = "data_calling_pid"
                int r10 = r12.getInt(r13)
                java.lang.String r13 = "data_calling_uid"
                int r8 = r12.getInt(r13)
                K4.g r12 = r6.f10602a
                K4.g$k r12 = r12.f10571g
                K4.s r5 = new K4.s
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r12.a(r5)
                return
            Le5:
                java.lang.String r0 = r12.getString(r3)
                android.os.Parcelable r12 = r12.getParcelable(r4)
                d.b r12 = (p067d.b) r12
                K4.g$j r1 = new K4.g$j
                android.os.Messenger r13 = r13.replyTo
                r1.<init>(r13)
                r6.getClass()
                boolean r13 = android.text.TextUtils.isEmpty(r0)
                if (r13 != 0) goto L10e
                if (r12 != 0) goto L102
                goto L10e
            L102:
                K4.g r13 = r6.f10602a
                K4.g$k r13 = r13.f10571g
                K4.r r2 = new K4.r
                r2.<init>(r6, r1, r0, r12)
                r13.a(r2)
            L10e:
                return
            L10f:
                java.lang.String r0 = r12.getString(r3)
                android.os.IBinder r12 = r12.getBinder(r2)
                K4.g$j r1 = new K4.g$j
                android.os.Messenger r13 = r13.replyTo
                r1.<init>(r13)
                K4.g r13 = r6.f10602a
                K4.g$k r13 = r13.f10571g
                K4.q r2 = new K4.q
                r2.<init>(r6, r1, r0, r12)
                r13.a(r2)
                return
            L12b:
                java.lang.String r0 = "data_options"
                android.os.Bundle r0 = r12.getBundle(r0)
                android.os.Bundle r10 = C3.d0.n(r0)
                java.lang.String r8 = r12.getString(r3)
                android.os.IBinder r9 = r12.getBinder(r2)
                K4.g$j r7 = new K4.g$j
                android.os.Messenger r12 = r13.replyTo
                r7.<init>(r12)
                K4.g r12 = r6.f10602a
                K4.g$k r12 = r12.f10571g
                K4.p r5 = new K4.p
                r5.<init>(r6, r7, r8, r9, r10)
                r12.a(r5)
                return
            L151:
                r13 = 0
                r12.removeCallbacksAndMessages(r13)
                return
        }

        @Override // android.os.Handler
        public final boolean sendMessageAtTime(android.os.Message r4, long r5) {
                r3 = this;
                android.os.Bundle r0 = r4.getData()
                java.lang.Class<K4.d> r1 = K4.C1624d.class
                java.lang.ClassLoader r1 = r1.getClassLoader()
                r1.getClass()
                r0.setClassLoader(r1)
                java.lang.String r1 = "data_calling_uid"
                int r2 = android.os.Binder.getCallingUid()
                r0.putInt(r1, r2)
                int r1 = android.os.Binder.getCallingPid()
                java.lang.String r2 = "data_calling_pid"
                if (r1 <= 0) goto L25
                r0.putInt(r2, r1)
                goto L2f
            L25:
                boolean r1 = r0.containsKey(r2)
                if (r1 != 0) goto L2f
                r1 = -1
                r0.putInt(r2, r1)
            L2f:
                boolean r3 = super.sendMessageAtTime(r4, r5)
                return r3
        }
    }

    public g() {
            r7 = this;
            r7.<init>()
            K4.g$i r0 = new K4.g$i
            r0.<init>(r7)
            r7.f10566b = r0
            K4.g$c r1 = new K4.g$c
            r4 = -1
            r5 = -1
            java.lang.String r3 = "android.media.session.MediaController"
            r6 = 0
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r2.f10567c = r1
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r2.f10568d = r7
            F.a r7 = new F.a
            r7.<init>()
            r2.f10569e = r7
            K4.g$k r7 = new K4.g$k
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r7.<init>(r0)
            r7.f10604a = r2
            r2.f10571g = r7
            return
    }

    public static java.util.List a(java.util.List r3, android.os.Bundle r4) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            if (r4 != 0) goto L7
            goto L18
        L7:
            java.lang.String r0 = "android.media.browse.extra.PAGE"
            r1 = -1
            int r0 = r4.getInt(r0, r1)
            java.lang.String r2 = "android.media.browse.extra.PAGE_SIZE"
            int r4 = r4.getInt(r2, r1)
            if (r0 != r1) goto L19
            if (r4 != r1) goto L19
        L18:
            return r3
        L19:
            int r1 = r4 * r0
            int r2 = r1 + r4
            if (r0 < 0) goto L38
            r0 = 1
            if (r4 < r0) goto L38
            int r4 = r3.size()
            if (r1 < r4) goto L29
            goto L38
        L29:
            int r4 = r3.size()
            if (r2 <= r4) goto L33
            int r2 = r3.size()
        L33:
            java.util.List r3 = r3.subList(r1, r2)
            return r3
        L38:
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            return r3
    }

    public void b(java.lang.String r1, android.os.Bundle r2, K4.j r3) {
            r0 = this;
            r3.e()
            return
    }

    public abstract K4.g.b c(java.lang.String r1, int r2, android.os.Bundle r3);

    public abstract void d(java.lang.String r1, K4.g.C0092g<java.util.List<K4.C1624d.h>> r2);

    @Override // android.app.Service
    public final void dump(java.io.FileDescriptor r1, java.io.PrintWriter r2, java.lang.String[] r3) {
            r0 = this;
            return
    }

    public void e(java.lang.String r1, K4.g.C0092g<java.util.List<K4.C1624d.h>> r2, android.os.Bundle r3) {
            r0 = this;
            r3 = 1
            r2.f10600e = r3
            r0.d(r1, r2)
            return
    }

    public void f(java.lang.String r1, K4.g.C0092g<K4.C1624d.h> r2) {
            r0 = this;
            r0 = 2
            r2.f10600e = r0
            r0 = 0
            r2.f(r0)
            return
    }

    public void g(java.lang.String r1, android.os.Bundle r2, K4.i r3) {
            r0 = this;
            r0 = 4
            r3.f10600e = r0
            r0 = 0
            r3.f(r0)
            return
    }

    public void h(java.lang.String r1, android.os.Bundle r2) {
            r0 = this;
            return
    }

    public void i(java.lang.String r1) {
            r0 = this;
            return
    }

    public final void j(java.lang.String r8, K4.g.c r9, android.os.Bundle r10, android.os.Bundle r11) {
            r7 = this;
            K4.g$a r0 = new K4.g$a
            r4 = r8
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1.f10570f = r3
            if (r5 != 0) goto L13
            r1.d(r2, r0)
            goto L16
        L13:
            r1.e(r2, r0, r5)
        L16:
            r7 = 0
            r1.f10570f = r7
            boolean r7 = r0.b()
            if (r7 == 0) goto L20
            return
        L20:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "onLoadChildren must call detach() or sendResult() before returning for package="
            r8.<init>(r9)
            java.lang.String r9 = r3.f10580a
            java.lang.String r10 = " id="
            java.lang.String r8 = F9.k.c(r8, r9, r10, r2)
            r7.<init>(r8)
            throw r7
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r1) {
            r0 = this;
            K4.g$f r0 = r0.f10565a
            r0.getClass()
            K4.g$d$a r0 = r0.f10589b
            r0.getClass()
            android.os.IBinder r0 = r0.onBind(r1)
            return r0
    }

    @Override // android.app.Service
    public final void onCreate() {
            r2 = this;
            super.onCreate()
            K4.g$f r0 = new K4.g$f
            r0.<init>(r2)
            r2.f10565a = r0
            K4.g$e$a r1 = new K4.g$e$a
            r1.<init>(r0, r2)
            r0.f10589b = r1
            r1.onCreate()
            return
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r1 = this;
            r0 = 0
            K4.g$k r1 = r1.f10571g
            r1.f10604a = r0
            return
    }
}
