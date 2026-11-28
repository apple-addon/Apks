package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.J f60481a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60482b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f60483c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60484d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60485e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60486f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60487g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60488h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60489i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final O2.e.a<java.lang.Boolean> f60490j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60491k = null;
    public static final java.lang.String l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60492m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final O2.e.a<java.lang.Long> f60493n = null;

    static {
            ja.J r0 = new ja.J
            r0.<init>()
            p202ja.J.f60481a = r0
            java.lang.String r0 = "key_download_location"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.J.f60482b = r0
            Ma.b$b r0 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            p202ja.J.f60483c = r0
            java.lang.String r0 = "key_download_on_cellular"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60484d = r0
            java.lang.String r0 = "key_downloaded_asset_metadata_migration_completed"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60485e = r0
            java.lang.String r0 = "key_downloaded_asset_metadata_migration_needed"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60486f = r0
            java.lang.String r0 = "key_extra_logs_downloads"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60487g = r0
            java.lang.String r0 = "key_is_downloader_paused"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60488h = r0
            java.lang.String r0 = "key_isdownloads_migrated"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60489i = r0
            java.lang.String r0 = "key_should_restart_download_service"
            O2.e$a r0 = O2.h.a(r0)
            p202ja.J.f60490j = r0
            java.lang.String r0 = "is_downloaded_section_disabled_after_downloads"
            O2.h.a(r0)
            java.lang.String r0 = "media_storage_location"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.J.f60491k = r0
            java.lang.String r0 = "APPSPACE"
            p202ja.J.l = r0
            java.lang.String r0 = "media_sdcard_absolute_path"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.J.f60492m = r0
            java.lang.String r0 = "key_sdcard_lastmodifiedtime"
            O2.e$a r0 = O2.h.c(r0)
            p202ja.J.f60493n = r0
            return
    }

    public static final java.lang.String a() {
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = g()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60482b
            java.lang.String r2 = p202ja.J.f60483c
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public static final com.apple.android.music.download.g c() {
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = f()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60491k
            java.lang.String r2 = p202ja.J.l
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.String r0 = (java.lang.String) r0
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L18
            return r0
        L18:
            com.apple.android.music.download.g r0 = com.apple.android.music.download.g.APPSPACE
            return r0
    }

    public static final boolean d() {
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0.getClass()
            mb.a r0 = p262mb.a.f()
            mb.b r0 = (p262mb.b) r0
            boolean r0 = r0.b(r1)
            if (r0 != 0) goto L1b
            r0 = 0
            return r0
        L1b:
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = g()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60484d
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static final java.lang.String e() {
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = f()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60492m
            java.lang.String r2 = ""
            java.lang.Object r0 = r0.d(r1, r2)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            if (r1 != 0) goto L1a
            r0 = 0
        L1a:
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public static p202ja.E0 f() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ai.t r0 = r0.l
            java.lang.Object r0 = r0.getValue()
            ja.E0 r0 = (p202ja.E0) r0
            return r0
    }

    public static p202ja.E0 g() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public static final boolean h() {
            ja.J r0 = p202ja.J.f60481a
            r0.getClass()
            ja.E0 r0 = g()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.J.f60489i
            java.lang.Object r0 = r0.d(r2, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static java.lang.Object i(java.lang.String r2, p150gi.c r3) {
            ja.E0 r0 = g()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60482b
            java.lang.Object r2 = r0.g(r1, r2, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto Lf
            return r2
        Lf:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public static java.lang.Object j(com.apple.android.music.download.g r2, p150gi.c r3) {
            if (r2 == 0) goto L18
            ja.E0 r0 = f()
            O2.e$a<java.lang.String> r1 = p202ja.J.f60491k
            java.lang.String r2 = r2.name()
            java.lang.Object r2 = r0.g(r1, r2, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L15
            return r2
        L15:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L18:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final java.lang.Enum b(p150gi.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p202ja.D
            if (r0 == 0) goto L13
            r0 = r5
            ja.D r0 = (p202ja.D) r0
            int r1 = r0.f60411d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60411d = r1
            goto L18
        L13:
            ja.D r0 = new ja.D
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f60409b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60411d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            ja.J r4 = r0.f60408a
            p020ai.r.b(r5)
            goto L47
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r5)
            ja.E0 r5 = f()
            r0.f60408a = r4
            r0.f60411d = r3
            O2.e$a<java.lang.String> r2 = p202ja.J.f60491k
            java.lang.String r3 = p202ja.J.l
            java.lang.Object r5 = r5.e(r2, r3, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            java.lang.String r5 = (java.lang.String) r5
            r4.getClass()
            com.apple.android.music.download.g r4 = com.apple.android.music.download.g.valueOf(r5)     // Catch: java.lang.IllegalArgumentException -> L51
            return r4
        L51:
            com.apple.android.music.download.g r4 = com.apple.android.music.download.g.APPSPACE
            return r4
    }
}
