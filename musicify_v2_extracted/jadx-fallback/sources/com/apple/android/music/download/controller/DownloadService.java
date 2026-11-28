package com.apple.android.music.download.controller;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadService extends android.app.Service implements p398t8.c {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final /* synthetic */ int f43003M = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final com.apple.android.music.download.controller.DownloadService.e f43004H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final com.apple.android.music.download.controller.DownloadService.b f43005L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p379s8.g f43006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p379s8.a f43007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public E8.e f43008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.app.NotificationManager f43009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p215k2.m f43010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f43012g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.app.PendingIntent f43013h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p215k2.j f43015k;
    public java.lang.Thread.UncaughtExceptionHandler l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final com.apple.android.music.download.controller.DownloadService.a f43016x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f43017y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.lang.Thread.UncaughtExceptionHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.controller.DownloadService f43018a;

        public a(com.apple.android.music.download.controller.DownloadService r1) {
                r0 = this;
                r0.<init>()
                r0.f43018a = r1
                return
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(java.lang.Thread r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.download.controller.DownloadService r2 = r2.f43018a
                android.app.NotificationManager r0 = r2.f43009d
                if (r0 == 0) goto Lb
                r1 = 12
                r0.cancel(r1)
            Lb:
                r0 = 1
                r2.f43012g = r0
                java.lang.Thread$UncaughtExceptionHandler r2 = r2.l
                if (r2 == 0) goto L15
                r2.uncaughtException(r3, r4)
            L15:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.b<p398t8.c, java.lang.Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.controller.DownloadService f43019a;

        public b(com.apple.android.music.download.controller.DownloadService r1) {
                r0 = this;
                r0.<init>()
                r0.f43019a = r1
                return
        }

        @Override // Dh.b
        public final void a(java.io.Serializable r1, java.lang.Object r2) throws java.lang.Throwable {
                r0 = this;
                t8.c r2 = (p398t8.c) r2
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                com.apple.android.music.download.controller.DownloadService r0 = r0.f43019a
                s8.g r0 = r0.f43006a
                if (r0 == 0) goto Ld
                r0.g(r2)
            Ld:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43020a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f43021b = null;

        static {
                com.apple.android.music.download.controller.DownloadService$f[] r0 = com.apple.android.music.download.controller.DownloadService.f.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.download.controller.DownloadService.c.f43021b = r0
                r1 = 1
                com.apple.android.music.download.controller.DownloadService$f r2 = com.apple.android.music.download.controller.DownloadService.f.START_DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L12
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                r0 = 2
                int[] r2 = com.apple.android.music.download.controller.DownloadService.c.f43021b     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.download.controller.DownloadService$f r3 = com.apple.android.music.download.controller.DownloadService.f.PAUSE_DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L1d
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                r2 = 3
                int[] r3 = com.apple.android.music.download.controller.DownloadService.c.f43021b     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.download.controller.DownloadService$f r4 = com.apple.android.music.download.controller.DownloadService.f.PROGRESS_DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L28
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r3[r4] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r3 = com.apple.android.music.download.controller.DownloadService.c.f43021b     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.download.controller.DownloadService$f r4 = com.apple.android.music.download.controller.DownloadService.f.OUT_OF_STORAGE     // Catch: java.lang.NoSuchFieldError -> L33
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r5 = 4
                r3[r4] = r5     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                t8.d[] r3 = p398t8.d.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                com.apple.android.music.download.controller.DownloadService.c.f43020a = r3
                t8.d r4 = p398t8.d.SERVICE_CANCEL_ALL     // Catch: java.lang.NoSuchFieldError -> L44
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r3[r4] = r1     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                int[] r1 = com.apple.android.music.download.controller.DownloadService.c.f43020a     // Catch: java.lang.NoSuchFieldError -> L4e
                t8.d r3 = p398t8.d.SERVICE_COMPLETE_ALL     // Catch: java.lang.NoSuchFieldError -> L4e
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r1[r3] = r0     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                int[] r0 = com.apple.android.music.download.controller.DownloadService.c.f43020a     // Catch: java.lang.NoSuchFieldError -> L58
                t8.d r1 = p398t8.d.SERVICE_DOWNLOAD_NUMBER_UPDATE     // Catch: java.lang.NoSuchFieldError -> L58
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L58
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L58
            L58:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends android.os.Binder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> f43022f;

        public d(java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r1) {
                r0 = this;
                r0.<init>()
                r0.f43022f = r1
                return
        }

        public final void a(com.apple.android.music.model.BaseContentItem r8, boolean r9) {
                r7 = this;
                r0 = 0
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r7 = r7.f43022f
                java.lang.Object r7 = r7.get()
                com.apple.android.music.download.controller.DownloadService r7 = (com.apple.android.music.download.controller.DownloadService) r7
                if (r7 == 0) goto L1c5
                E8.e r7 = r7.f43008c
                r7.getClass()
                java.lang.String r1 = "item"
                kotlin.jvm.internal.l.g(r8, r1)
                G8.x r1 = r7.f3273f
                G8.A r2 = r1.c(r8)
                G8.A r3 = G8.A.NONE
                if (r2 != r3) goto L48
                t8.b r2 = new t8.b
                java.lang.String r4 = r8.getId()
                long r5 = r8.getPersistentId()
                r2.<init>(r4, r5)
                s8.g r7 = r7.f3269b
                C8.d r7 = r7.f75473a
                r7.getClass()
                long r4 = android.os.SystemClock.elapsedRealtime()
                monitor-enter(r7)
                java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L45
                java.util.HashMap<t8.b, java.lang.Long> r5 = r7.f1927b     // Catch: java.lang.Throwable -> L45
                r5.put(r2, r4)     // Catch: java.lang.Throwable -> L45
                kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L45
                monitor-exit(r7)
                goto L48
            L45:
                r8 = move-exception
                monitor-exit(r7)
                throw r8
            L48:
                G8.A r7 = r1.c(r8)
                boolean r2 = r8 instanceof com.apple.android.music.model.PlaylistCollectionItem
                r4 = 1
                if (r2 == 0) goto L5a
                r5 = r8
                com.apple.android.music.model.PlaylistCollectionItem r5 = (com.apple.android.music.model.PlaylistCollectionItem) r5
                boolean r5 = r5.isOwner()
                if (r5 != 0) goto L60
            L5a:
                boolean r5 = r8.isFromCollaborativeContainer()
                if (r5 == 0) goto L62
            L60:
                r5 = r4
                goto L63
            L62:
                r5 = r0
            L63:
                if (r2 == 0) goto L71
                r2 = r8
                com.apple.android.music.model.PlaylistCollectionItem r2 = (com.apple.android.music.model.PlaylistCollectionItem) r2
                boolean r2 = r2.isOwner()
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                goto L76
            L71:
                r2 = -1
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            L76:
                r8.isFromCollaborativeContainer()
                java.util.Objects.toString(r7)
                r2.toString()
                if (r7 == r3) goto L83
                if (r5 == 0) goto L1c4
            L83:
                int r7 = r8.getContentType()
                r8.getTitle()
                r8.getPersistentId()
                java.util.concurrent.ExecutorService r2 = r1.f5129b
                r3 = 27
                if (r7 == r3) goto L16c
                r3 = 30
                if (r7 == r3) goto L16c
                r3 = 36
                if (r7 == r3) goto L16c
                switch(r7) {
                    case 1: goto L16c;
                    case 2: goto L16c;
                    case 3: goto L128;
                    case 4: goto Le4;
                    case 5: goto L128;
                    case 6: goto La0;
                    default: goto L9e;
                }
            L9e:
                goto L1c4
            La0:
                G8.d r7 = new G8.d
                r7.<init>(r1, r9, r8)
                G8.e r9 = new G8.e
                r9.<init>(r1, r0)
                N6.f$a r0 = new N6.f$a
                r0.<init>()
                r0.f13156n = r4
                r0.f13181f = r4
                N6.g$a r1 = N6.g.a.None
                r0.f13178c = r1
                com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
                if (r1 == 0) goto L1c4
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbumArtist
                M6.d$b r4 = M6.d.b.ID_TYPE_PID
                long r5 = r8.getPersistentId()
                M6.d r8 = new M6.d
                r8.<init>(r3, r4, r5)
                N6.f r3 = new N6.f
                r3.<init>(r0)
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                zh.m r8 = r1.k(r8, r3)
                Oh.o r0 = Wh.a.f25060a
                Oh.d r0 = new Oh.d
                r0.<init>(r2)
                Mh.o r8 = r8.l(r0)
                r8.j(r7, r9)
                return
            Le4:
                G8.f r7 = new G8.f
                r7.<init>(r1, r9, r8)
                G8.g r9 = new G8.g
                r9.<init>(r1, r0)
                N6.f$a r1 = new N6.f$a
                r1.<init>()
                r1.f13156n = r4
                r1.f13181f = r0
                N6.g$a r0 = N6.g.a.None
                r1.f13178c = r0
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L1c4
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r4 = M6.d.b.ID_TYPE_PID
                long r5 = r8.getPersistentId()
                M6.d r8 = new M6.d
                r8.<init>(r3, r4, r5)
                N6.f r3 = new N6.f
                r3.<init>(r1)
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                zh.m r8 = r0.e(r8, r3)
                Oh.o r0 = Wh.a.f25060a
                Oh.d r0 = new Oh.d
                r0.<init>(r2)
                Mh.o r8 = r8.l(r0)
                r8.j(r7, r9)
                return
            L128:
                G8.j r7 = new G8.j
                r7.<init>(r1, r9, r8)
                G8.k r9 = new G8.k
                r9.<init>(r1)
                N6.f$a r0 = new N6.f$a
                r0.<init>()
                r0.f13156n = r4
                r0.f13181f = r4
                N6.g$a r1 = N6.g.a.None
                r0.f13178c = r1
                com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
                if (r1 == 0) goto L1c4
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeAlbum
                M6.d$b r4 = M6.d.b.ID_TYPE_PID
                long r5 = r8.getPersistentId()
                M6.d r8 = new M6.d
                r8.<init>(r3, r4, r5)
                N6.f r3 = new N6.f
                r3.<init>(r0)
                com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
                zh.m r8 = r1.d(r8, r3)
                Oh.o r0 = Wh.a.f25060a
                Oh.d r0 = new Oh.d
                r0.<init>(r2)
                Mh.o r8 = r8.l(r0)
                r8.j(r7, r9)
                return
            L16c:
                com.apple.android.music.model.BasePlaybackItem r8 = (com.apple.android.music.model.BasePlaybackItem) r8
                r8.getPersistentId()
                r8.getTitle()
                r8.isInLibrary()
                G8.h r7 = new G8.h
                r7.<init>(r1, r8, r9)
                G8.i r9 = new G8.i
                r9.<init>(r1, r0)
                N6.f$a r1 = new N6.f$a
                r1.<init>()
                r1.f13156n = r4
                r1.f13181f = r0
                N6.g$a r0 = N6.g.a.None
                r1.f13178c = r0
                N6.g$c r0 = N6.g.c.MediaTypeTVShow
                r1.b(r0)
                N6.g$c r0 = N6.g.c.MediaTypeMovie
                r1.b(r0)
                com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
                if (r0 == 0) goto L1c4
                com.apple.android.medialibrary.library.MediaLibrary$e r3 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeTrack
                M6.d$b r4 = M6.d.b.ID_TYPE_PID
                long r5 = r8.getPersistentId()
                M6.d r8 = new M6.d
                r8.<init>(r3, r4, r5)
                N6.f r3 = new N6.f
                r3.<init>(r1)
                com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
                zh.m r8 = r0.C(r8, r3)
                Oh.o r0 = Wh.a.f25060a
                Oh.d r0 = new Oh.d
                r0.<init>(r2)
                Mh.m r8 = r8.i(r0)
                r8.j(r7, r9)
            L1c4:
                return
            L1c5:
                int r7 = com.apple.android.music.download.controller.DownloadService.f43003M
                return
        }

        public final void b(boolean r4) {
                r3 = this;
                r0 = 1
                if (r4 == 0) goto L21
                ja.J r4 = p202ja.J.f60481a     // Catch: java.lang.Exception -> L1f
                r4.getClass()     // Catch: java.lang.Exception -> L1f
                ja.E0 r4 = p202ja.J.g()     // Catch: java.lang.Exception -> L1f
                java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L1f
                O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60488h     // Catch: java.lang.Exception -> L1f
                java.lang.Object r4 = r4.d(r2, r1)     // Catch: java.lang.Exception -> L1f
                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Exception -> L1f
                boolean r4 = r4.booleanValue()     // Catch: java.lang.Exception -> L1f
                if (r4 == 0) goto L1d
                goto L21
            L1d:
                r0 = 0
                goto L21
            L1f:
                int r4 = com.apple.android.music.download.controller.DownloadService.f43003M
            L21:
                int r4 = com.apple.android.music.download.controller.DownloadService.f43003M
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r3 = r3.f43022f
                java.lang.Object r3 = r3.get()
                com.apple.android.music.download.controller.DownloadService r3 = (com.apple.android.music.download.controller.DownloadService) r3
                if (r3 == 0) goto L32
                E8.e r3 = r3.f43008c
                r3.g(r0)
            L32:
                return
        }

        public final void c(B8.b r3) {
                r2 = this;
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r2 = r2.f43022f
                java.lang.Object r2 = r2.get()
                com.apple.android.music.download.controller.DownloadService r2 = (com.apple.android.music.download.controller.DownloadService) r2
                if (r2 == 0) goto L30
                s8.a r2 = r2.f43007b
                if (r2 == 0) goto L30
                java.lang.String r0 = "listener"
                kotlin.jvm.internal.l.g(r3, r0)
                android.util.ArrayMap<B8.b, Ah.b> r0 = r2.f75455a
                boolean r1 = r0.containsKey(r3)
                if (r1 != 0) goto L30
                Ih.t r2 = r2.f75456b
                if (r2 == 0) goto L30
                r3.toString()
                s8.a$a r1 = new s8.a$a
                r1.<init>(r3)
                r2.g(r1)
                java.lang.Object r2 = r0.put(r3, r1)
                Ah.b r2 = (Ah.b) r2
            L30:
                return
        }

        public final void d(p398t8.c r1) {
                r0 = this;
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r0 = r0.f43022f
                java.lang.Object r0 = r0.get()
                com.apple.android.music.download.controller.DownloadService r0 = (com.apple.android.music.download.controller.DownloadService) r0
                if (r0 == 0) goto Lf
                s8.g r0 = r0.f43006a
                r0.g(r1)
            Lf:
                return
        }

        public final void e() {
                r4 = this;
                java.lang.ref.WeakReference<com.apple.android.music.download.controller.DownloadService> r4 = r4.f43022f
                java.lang.Object r4 = r4.get()
                com.apple.android.music.download.controller.DownloadService r4 = (com.apple.android.music.download.controller.DownloadService) r4
                if (r4 == 0) goto L5d
                com.apple.android.music.download.controller.DownloadService$e r0 = r4.f43004H
                boolean r1 = r0.f43023a
                if (r1 != 0) goto L1e
                android.content.Context r1 = r4.getApplicationContext()
                android.content.IntentFilter r2 = new android.content.IntentFilter
                java.lang.String r3 = "android.net.conn.CONNECTIVITY_CHANGE"
                r2.<init>(r3)
                r1.registerReceiver(r0, r2)
            L1e:
                s8.g r0 = r4.f43006a
                Ih.e$b r1 = r0.f75475c
                Eh.e r1 = r1.f7689b
                boolean r1 = r1.e()
                if (r1 != 0) goto L39
                t8.d r1 = p398t8.d.SERVICE_CONNECTED
                r0.f75483k = r1
                Ih.e$b r0 = r0.f75475c
                w2.b r2 = new w2.b
                r3 = 0
                r2.<init>(r3, r1)
                r0.c(r2)
            L39:
                lh.b r0 = p248lh.b.b()
                com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r1 = new com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent
                com.apple.android.music.download.controller.DownloadService$b r4 = r4.f43005L
                r1.<init>()
                java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
                r2.<init>(r4)
                r1.f43047a = r2
                java.util.concurrent.ConcurrentHashMap r4 = r0.f64486c
                monitor-enter(r4)
                java.util.concurrent.ConcurrentHashMap r2 = r0.f64486c     // Catch: java.lang.Throwable -> L5a
                java.lang.Class<com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent> r3 = com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent.class
                r2.put(r3, r1)     // Catch: java.lang.Throwable -> L5a
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L5a
                r0.f(r1)
                return
            L5a:
                r0 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L5a
                throw r0
            L5d:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f43023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.download.controller.DownloadService f43024b;

        public e(com.apple.android.music.download.controller.DownloadService r1) {
                r0 = this;
                r0.f43024b = r1
                r0.<init>()
                r1 = 0
                r0.f43023a = r1
                return
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(android.content.Context r1, android.content.Intent r2) {
                r0 = this;
                boolean r1 = r0.f43023a
                if (r1 != 0) goto L8
                r1 = 1
                r0.f43023a = r1
                return
            L8:
                boolean r1 = com.apple.android.music.download.controller.a.k()
                if (r1 == 0) goto L22
                com.apple.android.music.download.controller.DownloadService r0 = r0.f43024b
                E8.e r1 = r0.f43008c
                if (r1 == 0) goto L22
                s8.g r1 = r1.f3269b
                int r1 = r1.b()
                if (r1 <= 0) goto L22
                E8.e r0 = r0.f43008c
                r1 = 0
                r0.g(r1)
            L22:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum f extends java.lang.Enum<com.apple.android.music.download.controller.DownloadService.f> {
        private static final /* synthetic */ com.apple.android.music.download.controller.DownloadService.f[] $VALUES = null;
        public static final com.apple.android.music.download.controller.DownloadService.f OUT_OF_STORAGE = null;
        public static final com.apple.android.music.download.controller.DownloadService.f PAUSE_DOWNLOAD = null;
        public static final com.apple.android.music.download.controller.DownloadService.f PROGRESS_DOWNLOAD = null;
        public static final com.apple.android.music.download.controller.DownloadService.f START_DOWNLOAD = null;

        static {
                com.apple.android.music.download.controller.DownloadService$f r0 = new com.apple.android.music.download.controller.DownloadService$f
                java.lang.String r1 = "START_DOWNLOAD"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.download.controller.DownloadService.f.START_DOWNLOAD = r0
                com.apple.android.music.download.controller.DownloadService$f r1 = new com.apple.android.music.download.controller.DownloadService$f
                java.lang.String r2 = "PAUSE_DOWNLOAD"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.download.controller.DownloadService.f.PAUSE_DOWNLOAD = r1
                com.apple.android.music.download.controller.DownloadService$f r2 = new com.apple.android.music.download.controller.DownloadService$f
                java.lang.String r3 = "PROGRESS_DOWNLOAD"
                r4 = 2
                r2.<init>(r3, r4)
                com.apple.android.music.download.controller.DownloadService.f.PROGRESS_DOWNLOAD = r2
                com.apple.android.music.download.controller.DownloadService$f r3 = new com.apple.android.music.download.controller.DownloadService$f
                java.lang.String r4 = "OUT_OF_STORAGE"
                r5 = 3
                r3.<init>(r4, r5)
                com.apple.android.music.download.controller.DownloadService.f.OUT_OF_STORAGE = r3
                com.apple.android.music.download.controller.DownloadService$f[] r0 = new com.apple.android.music.download.controller.DownloadService.f[]{r0, r1, r2, r3}
                com.apple.android.music.download.controller.DownloadService.f.$VALUES = r0
                return
        }

        public f() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static com.apple.android.music.download.controller.DownloadService.f valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.download.controller.DownloadService$f> r0 = com.apple.android.music.download.controller.DownloadService.f.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.download.controller.DownloadService$f r1 = (com.apple.android.music.download.controller.DownloadService.f) r1
                return r1
        }

        public static com.apple.android.music.download.controller.DownloadService.f[] values() {
                com.apple.android.music.download.controller.DownloadService$f[] r0 = com.apple.android.music.download.controller.DownloadService.f.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.download.controller.DownloadService$f[] r0 = (com.apple.android.music.download.controller.DownloadService.f[]) r0
                return r0
        }
    }

    public DownloadService() {
            r2 = this;
            r2.<init>()
            com.apple.android.music.download.controller.DownloadService$a r0 = new com.apple.android.music.download.controller.DownloadService$a
            r0.<init>(r2)
            r2.f43016x = r0
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.f43017y = r0
            com.apple.android.music.download.controller.DownloadService$e r0 = new com.apple.android.music.download.controller.DownloadService$e
            r0.<init>(r2)
            r2.f43004H = r0
            com.apple.android.music.download.controller.DownloadService$b r0 = new com.apple.android.music.download.controller.DownloadService$b
            r0.<init>(r2)
            r2.f43005L = r0
            return
    }

    public final void a() {
            r5 = this;
            android.app.PendingIntent r0 = r5.f43013h
            if (r0 != 0) goto L59
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<com.apple.android.music.common.MainActivity> r1 = com.apple.android.music.common.MainActivity.class
            r0.<init>(r5, r1)
            java.lang.String r1 = "intent_key_show_downloads"
            r2 = 1
            r0.putExtra(r1, r2)
            r1 = 805306368(0x30000000, float:4.656613E-10)
            r0.setFlags(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L51
            r2 = 0
            android.content.Intent[] r3 = new android.content.Intent[r2]
            java.lang.Object[] r1 = r1.toArray(r3)
            android.content.Intent[] r1 = (android.content.Intent[]) r1
            android.content.Intent r3 = new android.content.Intent
            r4 = r1[r2]
            r3.<init>(r4)
            r4 = 268484608(0x1000c000, float:2.539146E-29)
            android.content.Intent r3 = r3.addFlags(r4)
            r1[r2] = r3
            r3 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r0 = android.app.PendingIntent.getActivities(r5, r2, r1, r3, r0)
            r5.f43013h = r0
            k2.m r5 = r5.f43010e
            r5.f61791g = r0
            return
        L51:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "No intents added to TaskStackBuilder; cannot getPendingIntent"
            r5.<init>(r0)
            throw r5
        L59:
            return
    }

    public final void b() {
            r2 = this;
            E8.e r0 = r2.f43008c
            if (r0 == 0) goto L1c
            r0 = 2
            r2.stopForeground(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r2.f43017y
            r1 = 0
            r0.set(r1)
            android.app.NotificationManager r0 = r2.f43009d
            r1 = 12
            r0.cancel(r1)
            E8.e r2 = r2.f43008c
            G8.x r2 = r2.f3273f
            r2.a()
        L1c:
            return
    }

    public final void c() {
            r3 = this;
            k2.m r0 = r3.f43010e
            if (r0 == 0) goto L5
            return
        L5:
            k2.m r0 = new k2.m
            java.lang.String r1 = "downloads"
            r0.<init>(r3, r1)
            android.app.Notification r1 = r0.w
            r2 = 2131232615(0x7f080767, float:1.8081344E38)
            r1.icon = r2
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131755008(0x7f100000, float:1.9140883E38)
            android.graphics.Bitmap r1 = android.graphics.BitmapFactory.decodeResource(r1, r2)
            r0.e(r1)
            r1 = 2
            r2 = 0
            r0.d(r1, r2)
            r1 = 1
            r0.f61799p = r1
            r0.f61802s = r1
            android.content.Context r1 = r3.getBaseContext()
            r2 = 2131099777(0x7f060081, float:1.7811917E38)
            int r1 = r1.getColor(r2)
            r0.f61801r = r1
            r3.f43010e = r0
            return
    }

    public final void d(com.apple.android.music.download.controller.DownloadService.f r6) {
            r5 = this;
            java.util.Objects.toString(r6)
            boolean r0 = r5.f43012g
            if (r0 == 0) goto L8
            return
        L8:
            k2.m r0 = r5.f43010e
            if (r0 != 0) goto Lf
            r5.c()
        Lf:
            int[] r0 = com.apple.android.music.download.controller.DownloadService.c.f43021b
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 0
            r1 = 1
            r2 = 2132018306(0x7f140482, float:1.9674915E38)
            if (r6 == r1) goto L101
            r3 = 2
            if (r6 == r3) goto Lda
            r3 = 3
            if (r6 == r3) goto L72
            r0 = 4
            if (r6 == r0) goto L29
            goto L128
        L29:
            k2.m r6 = r5.f43010e
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2132018310(0x7f140486, float:1.9674923E38)
            java.lang.String r0 = r0.getString(r2)
            r6.getClass()
            java.lang.CharSequence r0 = p215k2.m.b(r0)
            r6.f61789e = r0
            java.lang.String r6 = p202ja.J.a()     // Catch: java.lang.Exception -> L44
            goto L46
        L44:
            java.lang.String r6 = ""
        L46:
            android.content.res.Resources r0 = r5.getResources()
            r2 = 2130903055(0x7f03000f, float:1.7412917E38)
            java.lang.String[] r0 = r0.getStringArray(r2)
            r0 = r0[r1]
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L61
            r6 = 2132018309(0x7f140485, float:1.967492E38)
            java.lang.String r6 = r5.getString(r6)
            goto L68
        L61:
            r6 = 2132018308(0x7f140484, float:1.9674919E38)
            java.lang.String r6 = r5.getString(r6)
        L68:
            k2.m r0 = r5.f43010e
            r0.c(r6)
            r5.a()
            goto L128
        L72:
            s8.g r6 = r5.f43006a
            int r6 = r6.b()
            k2.m r1 = r5.f43010e
            android.content.res.Resources r3 = r5.getResources()
            java.lang.String r2 = r3.getString(r2)
            r1.getClass()
            java.lang.CharSequence r2 = p215k2.m.b(r2)
            r1.f61789e = r2
            k2.m r1 = r5.f43010e
            android.content.res.Resources r2 = r5.getResources()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2131886097(0x7f120011, float:1.9406763E38)
            java.lang.String r6 = r2.getQuantityString(r4, r6, r3)
            r1.c(r6)
            k2.j r6 = r5.f43015k
            if (r6 != 0) goto Ld6
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<com.apple.android.music.pushnotifications.NotificationBroadcastReceiver> r1 = com.apple.android.music.pushnotifications.NotificationBroadcastReceiver.class
            java.lang.String r2 = "CancelAllDownloads"
            r6.<init>(r2, r0, r5, r1)
            java.lang.String r0 = "NOTIFICATION_ID"
            r1 = 100
            r6.putExtra(r0, r1)
            com.apple.android.music.utils.i r0 = com.apple.android.music.utils.C4153i.f51285a
            r0 = 201326592(0xc000000, float:9.8607613E-32)
            android.app.PendingIntent r6 = android.app.PendingIntent.getBroadcast(r5, r1, r6, r0)
            k2.j r0 = new k2.j
            r1 = 2132018302(0x7f14047e, float:1.9674907E38)
            java.lang.String r1 = r5.getString(r1)
            r2 = 2131755008(0x7f100000, float:1.9140883E38)
            r0.<init>(r2, r6, r1)
            r5.f43015k = r0
            k2.m r6 = r5.f43010e
            java.util.ArrayList<k2.j> r6 = r6.f61786b
            r6.add(r0)
        Ld6:
            r5.a()
            goto L128
        Lda:
            k2.m r6 = r5.f43010e
            android.content.res.Resources r0 = r5.getResources()
            java.lang.String r0 = r0.getString(r2)
            r6.getClass()
            java.lang.CharSequence r0 = p215k2.m.b(r0)
            r6.f61789e = r0
            k2.m r6 = r5.f43010e
            android.content.res.Resources r0 = r5.getResources()
            r1 = 2132018304(0x7f140480, float:1.967491E38)
            java.lang.String r0 = r0.getString(r1)
            r6.c(r0)
            r5.a()
            goto L128
        L101:
            k2.m r6 = r5.f43010e
            android.content.res.Resources r1 = r5.getResources()
            java.lang.String r1 = r1.getString(r2)
            r6.getClass()
            java.lang.CharSequence r1 = p215k2.m.b(r1)
            r6.f61789e = r1
            k2.m r6 = r5.f43010e
            android.content.res.Resources r1 = r5.getResources()
            r2 = 2132018305(0x7f140481, float:1.9674913E38)
            java.lang.String r1 = r1.getString(r2)
            r6.c(r1)
            k2.m r6 = r5.f43010e
            r6.f61791g = r0
        L128:
            k2.m r6 = r5.f43010e
            android.app.Notification r6 = r6.a()
            android.app.NotificationManager r5 = r5.f43009d
            r0 = 12
            r5.notify(r0, r6)
            return
    }

    public final void e() {
            r6 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f43017y
            r0.get()
            k2.m r1 = r6.f43010e
            java.util.Objects.toString(r1)
            k2.m r1 = r6.f43010e     // Catch: java.lang.Exception -> L18
            if (r1 != 0) goto L11
            r6.c()     // Catch: java.lang.Exception -> L18
        L11:
            k2.m r1 = r6.f43010e     // Catch: java.lang.Exception -> L18
            android.app.Notification r1 = r1.a()     // Catch: java.lang.Exception -> L18
            goto L2a
        L18:
            k2.m r1 = new k2.m
            java.lang.String r2 = "downloads"
            r1.<init>(r6, r2)
            android.app.Notification r2 = r1.w
            r3 = 2131232615(0x7f080767, float:1.8081344E38)
            r2.icon = r3
            android.app.Notification r1 = r1.a()
        L2a:
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.IllegalStateException -> L45
            r3 = 34
            r4 = 12
            r5 = 1
            if (r2 < r3) goto L37
            r6.startForeground(r4, r1, r5)     // Catch: java.lang.IllegalStateException -> L45
            goto L3a
        L37:
            r6.startForeground(r4, r1, r5)     // Catch: java.lang.IllegalStateException -> L45
        L3a:
            r0.set(r5)     // Catch: java.lang.IllegalStateException -> L45
            android.app.NotificationManager r6 = r6.f43009d
            if (r6 == 0) goto L44
            r6.notify(r4, r1)
        L44:
            return
        L45:
            r1 = 0
            r0.set(r1)
            r6.f()
            return
    }

    public final void f() {
            r2 = this;
            com.apple.android.music.download.controller.DownloadService$e r0 = r2.f43004H
            boolean r1 = r2.f43012g
            if (r1 == 0) goto L7
            goto L43
        L7:
            r1 = 1
            r2.f43012g = r1
            com.apple.android.music.download.controller.a.t()     // Catch: java.lang.Throwable -> L1f java.lang.Exception -> L32
            boolean r0 = r0.f43023a
            if (r0 == 0) goto L14
            r2.g()
        L14:
            t8.e r0 = p398t8.e.a()
            r0.e()
            r2.stopSelf()
            return
        L1f:
            r1 = move-exception
            boolean r0 = r0.f43023a
            if (r0 == 0) goto L27
            r2.g()
        L27:
            t8.e r0 = p398t8.e.a()
            r0.e()
            r2.stopSelf()
            throw r1
        L32:
            boolean r0 = r0.f43023a
            if (r0 == 0) goto L39
            r2.g()
        L39:
            t8.e r0 = p398t8.e.a()
            r0.e()
            r2.stopSelf()
        L43:
            return
    }

    public final void g() {
            r2 = this;
            com.apple.android.music.download.controller.DownloadService$e r0 = r2.f43004H
            boolean r1 = r0.f43023a     // Catch: java.lang.Exception -> Ld
            if (r1 == 0) goto Ld
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Exception -> Ld
            r2.unregisterReceiver(r0)     // Catch: java.lang.Exception -> Ld
        Ld:
            return
    }

    @Override // p398t8.c
    public final java.lang.String getIdForDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.app.Service
    public final android.os.IBinder onBind(android.content.Intent r2) {
            r1 = this;
            com.apple.android.music.download.controller.DownloadService$d r2 = new com.apple.android.music.download.controller.DownloadService$d
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r1)
            r2.<init>(r0)
            return r2
    }

    @Override // android.app.Service
    public final void onCreate() {
            r10 = this;
            super.onCreate()
            java.lang.String r0 = "notification"
            java.lang.Object r0 = r10.getSystemService(r0)
            android.app.NotificationManager r0 = (android.app.NotificationManager) r0
            r10.f43009d = r0
            r0 = 2132018303(0x7f14047f, float:1.9674909E38)
            java.lang.String r0 = r10.getString(r0)
            android.app.NotificationChannel r1 = new android.app.NotificationChannel
            java.lang.String r2 = "downloads"
            r3 = 2
            r1.<init>(r2, r0, r3)
            r0 = 0
            r1.enableVibration(r0)
            r1.enableLights(r0)
            android.app.NotificationManager r2 = r10.f43009d
            r2.createNotificationChannel(r1)
            r10.e()
            boolean r1 = r10.f43011f
            if (r1 != 0) goto L37
            r1 = 1
            r10.f43011f = r1
            com.apple.android.music.download.controller.DownloadService$f r1 = com.apple.android.music.download.controller.DownloadService.f.START_DOWNLOAD
            r10.d(r1)
        L37:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            Mh.k r1 = p522zh.m.g(r1)
            Oh.f r2 = Wh.a.f25062c
            Mh.m r1 = r1.i(r2)
            G4.c r2 = new G4.c
            r2.<init>()
            Fh.a$j r3 = Fh.a.f4432e
            r1.j(r2, r3)
            java.lang.Thread$UncaughtExceptionHandler r1 = java.lang.Thread.getDefaultUncaughtExceptionHandler()
            r10.l = r1
            com.apple.android.music.download.controller.DownloadService$a r1 = r10.f43016x
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r1)
            s8.a r1 = new s8.a
            r1.<init>()
            r10.f43007b = r1
            u8.c r9 = new u8.c
            r9.<init>()
            s8.a r1 = r10.f43007b
            u8.d r2 = new u8.d
            y8.b r3 = new y8.b
            r3.<init>(r10, r1)
            r2.<init>(r3)
            monitor-enter(r9)
            java.util.LinkedHashMap r1 = r9.f76501a     // Catch: java.lang.Throwable -> Lc5
            u8.a$a r3 = r2.f76500a     // Catch: java.lang.Throwable -> Lc5
            r1.put(r3, r2)     // Catch: java.lang.Throwable -> Lc5
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lc5
            monitor-exit(r9)
            lh.b r1 = p248lh.b.b()
            r1.j(r0, r10, r0)
            s8.g r4 = new s8.g
            r4.<init>()
            r10.f43006a = r4
            E8.e r2 = new E8.e
            G8.b r5 = new G8.b
            r5.<init>()
            com.apple.android.music.library3.librarypin.j r6 = new com.apple.android.music.library3.librarypin.j
            r0 = 9
            r6.<init>(r0)
            F8.b r7 = new F8.b
            r7.<init>()
            s8.a r8 = r10.f43007b
            r3 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r3.f43008c = r2
            s8.g r10 = r3.f43006a
            r10.l = r2
            r10.g(r3)
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
            if (r10 == 0) goto Lc1
            com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
            boolean r10 = r10.isReady()
            if (r10 != 0) goto Lc0
            goto Lc1
        Lc0:
            return
        Lc1:
            r3.f()
            return
        Lc5:
            r0 = move-exception
            r10 = r0
            monitor-exit(r9)
            throw r10
    }

    @Override // android.app.Service
    public final void onDestroy() {
            r3 = this;
            super.onDestroy()
            android.app.NotificationManager r0 = r3.f43009d
            if (r0 == 0) goto L18
            r0 = 1
            r3.stopForeground(r0)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f43017y
            r1 = 0
            r0.set(r1)
            android.app.NotificationManager r0 = r3.f43009d
            r1 = 12
            r0.cancel(r1)
        L18:
            java.lang.Thread$UncaughtExceptionHandler r0 = r3.l
            java.lang.Thread.setDefaultUncaughtExceptionHandler(r0)
            lh.b r0 = p248lh.b.b()
            boolean r0 = r0.e(r3)
            if (r0 == 0) goto L45
            lh.b r0 = p248lh.b.b()
            java.lang.Class<com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent> r1 = com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent.class
            java.util.concurrent.ConcurrentHashMap r2 = r0.f64486c
            monitor-enter(r2)
            java.util.concurrent.ConcurrentHashMap r0 = r0.f64486c     // Catch: java.lang.Throwable -> L42
            java.lang.Object r0 = r0.remove(r1)     // Catch: java.lang.Throwable -> L42
            r1.cast(r0)     // Catch: java.lang.Throwable -> L42
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            lh.b r0 = p248lh.b.b()
            r0.l(r3)
            goto L45
        L42:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L42
            throw r3
        L45:
            s8.g r3 = r3.f43006a
            if (r3 == 0) goto L63
            F.a r0 = r3.f75480h
            r1 = 0
            if (r0 == 0) goto L53
            r0.clear()
            r3.f75480h = r1
        L53:
            F.a r0 = r3.f75482j
            if (r0 == 0) goto L5c
            r0.clear()
            r3.f75482j = r1
        L5c:
            Ah.a r0 = r3.f75479g
            r0.dispose()
            r3.f75479g = r1
        L63:
            return
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float r1) {
            r0 = this;
            return
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b r3, p398t8.d r4) {
            r2 = this;
            r0 = 1
            if (r3 != 0) goto L2d
            int[] r3 = com.apple.android.music.download.controller.DownloadService.c.f43020a
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 2
            if (r3 == r0) goto L1a
            if (r3 == r4) goto L1a
            r4 = 3
            if (r3 == r4) goto L14
            goto L46
        L14:
            com.apple.android.music.download.controller.DownloadService$f r3 = com.apple.android.music.download.controller.DownloadService.f.PROGRESS_DOWNLOAD
            r2.d(r3)
            return
        L1a:
            ja.J r3 = p202ja.J.f60481a
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ja.I r0 = new ja.I
            r1 = 0
            r0.<init>(r4, r1)
            Nj.C1699g.d(r3, r0)
            r2.f()
            return
        L2d:
            t8.d r3 = p398t8.d.SERVICE_OUT_OF_STORAGE
            if (r4 != r3) goto L46
            boolean r3 = r2.f43014j
            if (r3 != 0) goto L46
            r2.f43014j = r0
            lh.b r2 = p248lh.b.b()
            com.apple.android.music.download.events.OutOfStorageEvent r3 = new com.apple.android.music.download.events.OutOfStorageEvent
            r3.<init>()
            r2.f(r3)
            com.apple.android.music.download.controller.a.a()
        L46:
            return
    }

    public void onEvent(com.apple.android.music.commerce.events.LogoutEvent r1) {
            r0 = this;
            r0.b()
            return
    }

    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r1, int r2, int r3) {
            r0 = this;
            if (r1 == 0) goto L5
            r1.getAction()
        L5:
            r0.e()
            r0 = 1
            return r0
    }

    @Override // android.app.Service
    public final void onTaskRemoved(android.content.Intent r1) {
            r0 = this;
            super.onTaskRemoved(r1)
            E8.e r1 = r0.f43008c
            if (r1 == 0) goto La
            r1.h()
        La:
            r0.f()
            return
    }

    public final void onTimeout(int r1, int r2) {
            r0 = this;
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 35
            if (r1 < r2) goto L25
            r1 = 1
            r0.stopForeground(r1)     // Catch: java.lang.Throwable -> L14
            android.app.NotificationManager r1 = r0.f43009d     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            r2 = 12
            r1.cancel(r2)     // Catch: java.lang.Throwable -> L14
            goto L16
        L14:
            r1 = move-exception
            goto L21
        L16:
            E8.e r1 = r0.f43008c     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L1d
            r1.h()     // Catch: java.lang.Throwable -> L14
        L1d:
            r0.f()
            return
        L21:
            r0.f()
            throw r1
        L25:
            return
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
            r0 = this;
            r0 = 0
            return r0
    }
}
