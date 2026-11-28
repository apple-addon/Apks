package E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Re.Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2992b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p455w9.Q f2993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p455w9.Q f2994d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2995a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f2995a = r1
            r0.<init>()
            return
    }

    public static final java.lang.Object b(p173i1.InterfaceC5046c r7, p150gi.a r8) {
            boolean r0 = r8 instanceof p111f0.a
            if (r0 == 0) goto L13
            r0 = r8
            f0.a r0 = (p111f0.a) r0
            int r1 = r0.f57468c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57468c = r1
            goto L18
        L13:
            f0.a r0 = new f0.a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f57467b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f57468c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            i1.c r7 = r0.f57466a
            p020ai.r.b(r8)
            goto L41
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            p020ai.r.b(r8)
        L34:
            r0.f57466a = r7
            r0.f57468c = r3
            i1.p r8 = p173i1.EnumC5059p.Main
            java.lang.Object r8 = r7.H1(r8, r0)
            if (r8 != r1) goto L41
            return r1
        L41:
            i1.o r8 = (p173i1.C5058o) r8
            int r2 = r8.f59521d
            r2 = r2 & 66
            if (r2 == 0) goto L34
            java.lang.Object r8 = r8.f59518a
            r2 = r8
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r4 = 0
            r5 = r4
        L54:
            if (r5 >= r2) goto L66
            java.lang.Object r6 = r8.get(r5)
            i1.x r6 = (p173i1.x) r6
            boolean r6 = Oc.c.d(r6)
            if (r6 != 0) goto L63
            goto L34
        L63:
            int r5 = r5 + 1
            goto L54
        L66:
            java.lang.Object r7 = r8.get(r4)
            return r7
    }

    public static final void c(int r3, int r4) {
            if (r3 <= 0) goto L5
            if (r4 <= 0) goto L5
            return
        L5:
            java.lang.String r0 = " must be greater than zero."
            if (r3 == r4) goto L12
            java.lang.String r1 = "Both size "
            java.lang.String r2 = " and step "
            java.lang.String r3 = B3.b.a(r1, r3, r2, r4, r0)
            goto L18
        L12:
            java.lang.String r4 = "size "
            java.lang.String r3 = J3.C1358q.d(r3, r4, r0)
        L18:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    public static void d(android.database.sqlite.SQLiteDatabase r1) {
            if (r1 == 0) goto L7
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS downloadable_item (\n\tpersistent_id INT PRIMARY KEY, \n\tplayback_id INTEGER,\n\tplayback_endpoint_type INTEGER,\n\tmedia_type INTEGER,\n\ttitle TEXT,\n\talbum_persistent_id INTEGER,\n\tplaylist_persistent_id INTEGER,\n\tartist_persistent_id INTEGER,\n\tartist_id INTEGER, \n\tartist_name TEXT, \n\ttrack_number INTEGER, \n\tdisc_number INTEGER,\n\tdownload_state INTEGER,\n\tdownload_progress INTEGER,\n\tfile_size INTEGER,\n\tretry_count INTEGER,\n\tartwork_token TEXT,\tasset_downloaded INTEGER,\tartwork_downloaded INTEGER,\texplicit_content INTEGER,\tdownload_params TEXT,\n\tstart_timestamp INTEGER,\tprepared_timestamp INTEGER,\tdownload_timestamp INTEGER,\tdownload_complete_timestamp INTEGER,\thas_lyrics INTEGER\n)"
            r1.execSQL(r0)
        L7:
            if (r1 == 0) goto Le
            java.lang.String r0 = "CREATE UNIQUE INDEX IF NOT EXISTS downloadable_item_playback_id ON downloadable_item(playback_id)"
            r1.execSQL(r0)
        Le:
            if (r1 == 0) goto L15
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS downloadable_item_album_id ON downloadable_item(album_persistent_id)"
            r1.execSQL(r0)
        L15:
            if (r1 == 0) goto L1c
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS downloadable_item_playlist_id ON downloadable_item(playlist_persistent_id)"
            r1.execSQL(r0)
        L1c:
            if (r1 == 0) goto L23
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS downloadable_item_artist_id ON downloadable_item(artist_persistent_id)"
            r1.execSQL(r0)
        L23:
            if (r1 == 0) goto L2a
            java.lang.String r0 = "CREATE TRIGGER IF NOT EXISTS max_retry_count AFTER UPDATE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_item WHERE downloadable_item.retry_count >= 3;\n\tEND;"
            r1.execSQL(r0)
        L2a:
            if (r1 == 0) goto L31
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS downloadable_artist (\n\tpersistent_id INT PRIMARY KEY, \n\tstore_id INTEGER,\n\ttitle TEXT,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)"
            r1.execSQL(r0)
        L31:
            if (r1 == 0) goto L38
            java.lang.String r0 = "CREATE UNIQUE INDEX IF NOT EXISTS downloadable_artist_id ON downloadable_artist(store_id)"
            r1.execSQL(r0)
        L38:
            if (r1 == 0) goto L3f
            java.lang.String r0 = "CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_artist AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_artist WHERE downloadable_artist.persistent_id IN (\n\t\t\tSELECT downloadable_artist.persistent_id \n\t\t\tFROM downloadable_artist \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_artist.persistent_id == downloadable_item.artist_persistent_id \n\t\t\tWHERE downloadable_item.artist_persistent_id IS NULL);\n\tEND;"
            r1.execSQL(r0)
        L3f:
            if (r1 == 0) goto L46
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS downloadable_album (\n\tpersistent_id INT PRIMARY KEY, \n\tstore_id INTEGER,\n\ttitle TEXT,\n\tartist_name TEXT,\n\ttrack_count INTEGER,\n\tdisc_count INTEGER,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)"
            r1.execSQL(r0)
        L46:
            if (r1 == 0) goto L4d
            java.lang.String r0 = "CREATE UNIQUE INDEX IF NOT EXISTS downloadable_album_id ON downloadable_album(store_id)"
            r1.execSQL(r0)
        L4d:
            if (r1 == 0) goto L54
            java.lang.String r0 = "CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_album AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_album WHERE downloadable_album.persistent_id IN (\n\t\t\tSELECT downloadable_album.persistent_id \n\t\t\tFROM downloadable_album \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_album.persistent_id == downloadable_item.album_persistent_id \n\t\t\tWHERE downloadable_item.album_persistent_id IS NULL);\n\tEND;"
            r1.execSQL(r0)
        L54:
            if (r1 == 0) goto L5b
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS downloadable_playlist (\n\tpersistent_id INT PRIMARY KEY,\n\tsubscription_global_id TEXT,\n\ttitle  TEXT,\n\ttrack_count INTEGER,\n\tdownload_state INTEGER,\n\tartwork_token TEXT\n)"
            r1.execSQL(r0)
        L5b:
            if (r1 == 0) goto L62
            java.lang.String r0 = "CREATE UNIQUE INDEX IF NOT EXISTS downloadable_playlist_global_id ON downloadable_playlist(subscription_global_id)"
            r1.execSQL(r0)
        L62:
            if (r1 == 0) goto L69
            java.lang.String r0 = "CREATE TRIGGER IF NOT EXISTS deorphan_downloadable_playlist AFTER DELETE ON downloadable_item \n\tBEGIN \n\t\tDELETE FROM downloadable_playlist WHERE downloadable_playlist.persistent_id IN (\n\t\t\tSELECT downloadable_playlist.persistent_id \n\t\t\tFROM downloadable_playlist \n\t\t\tLEFT JOIN downloadable_item \n\t\t\tON downloadable_playlist.persistent_id == downloadable_item.playlist_persistent_id \n\t\t\tWHERE downloadable_item.persistent_id IS NULL);\n\tEND;"
            r1.execSQL(r0)
        L69:
            return
    }

    public static final void e(java.io.File r3) {
            java.lang.String r0 = "DumpStore "
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> L29
            java.lang.String r2 = "UTF_8"
            kotlin.jvm.internal.l.f(r1, r2)     // Catch: java.lang.Exception -> L29
            java.lang.String r1 = li.d.j(r3, r1)     // Catch: java.lang.Exception -> L29
            jb.n r2 = p203jb.n.f61073a     // Catch: java.lang.Exception -> L29
            r2.getClass()     // Catch: java.lang.Exception -> L29
            jb.n r2 = p203jb.n.f61073a     // Catch: java.lang.Exception -> L29
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L29
            r2.<init>(r0)     // Catch: java.lang.Exception -> L29
            r2.append(r3)     // Catch: java.lang.Exception -> L29
            java.lang.String r3 = "\n----------\n"
            r2.append(r3)     // Catch: java.lang.Exception -> L29
            r2.append(r1)     // Catch: java.lang.Exception -> L29
            java.lang.String r3 = "\n----------"
            r2.append(r3)     // Catch: java.lang.Exception -> L29
        L29:
            return
    }

    public static E.c f(E.b r0) {
            androidx.cardview.widget.CardView$a r0 = (androidx.cardview.widget.CardView.a) r0
            android.graphics.drawable.Drawable r0 = r0.f29969a
            E.c r0 = (E.c) r0
            return r0
    }

    public static final androidx.lifecycle.C2925x g(androidx.lifecycle.C r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.lifecycle.u r4 = r4.getLifecycle()
            kotlin.jvm.internal.l.g(r4, r0)
        Lc:
            Di.s r0 = r4.f31592a
            java.lang.Object r1 = r0.f2952b
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
            java.lang.Object r1 = r1.get()
            androidx.lifecycle.x r1 = (androidx.lifecycle.C2925x) r1
            if (r1 == 0) goto L1b
            return r1
        L1b:
            androidx.lifecycle.x r1 = new androidx.lifecycle.x
            Nj.L0 r2 = Gj.p.c()
            Xj.c r3 = Nj.Y.f13596a
            Oj.e r3 = Uj.q.f22955a
            Oj.e r3 = r3.z0()
            ei.e r2 = ei.e.a.C0675a.c(r2, r3)
            r1.<init>(r4, r2)
            java.lang.Object r0 = r0.f2952b
            java.util.concurrent.atomic.AtomicReference r0 = (java.util.concurrent.atomic.AtomicReference) r0
        L34:
            r2 = 0
            boolean r3 = r0.compareAndSet(r2, r1)
            if (r3 == 0) goto L4d
            Xj.c r4 = Nj.Y.f13596a
            Oj.e r4 = Uj.q.f22955a
            Oj.e r4 = r4.z0()
            androidx.lifecycle.w r0 = new androidx.lifecycle.w
            r0.<init>(r1, r2)
            r3 = 2
            Nj.C1699g.c(r1, r4, r2, r0, r3)
            return r1
        L4d:
            java.lang.Object r2 = r0.get()
            if (r2 == 0) goto L34
            goto Lc
    }

    public static final p455w9.InterfaceC6589a h() {
            java.lang.Class<w9.Q> r0 = p455w9.Q.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            w9.Q r1 = E.a.f2994d     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            w9.Q r1 = new w9.Q     // Catch: java.lang.Throwable -> L16
            r2 = 0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L16
            E.a.f2994d = r1     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L27
        L18:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            w9.Q r0 = E.a.f2994d
            if (r0 == 0) goto L20
            return r0
        L20:
            java.lang.String r0 = "INSTANCE"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L27:
            monitor-exit(r0)
            throw r1
    }

    public static final p455w9.InterfaceC6589a i() {
            java.lang.Class<w9.Q> r0 = p455w9.Q.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r0 = r1.b(r0)
            monitor-enter(r0)
            w9.Q r1 = E.a.f2993c     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L18
            w9.Q r1 = new w9.Q     // Catch: java.lang.Throwable -> L16
            r2 = 1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L16
            E.a.f2993c = r1     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r1 = move-exception
            goto L27
        L18:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L16
            monitor-exit(r0)
            w9.Q r0 = E.a.f2993c
            if (r0 == 0) goto L20
            return r0
        L20:
            java.lang.String r0 = "INSTANCE_WITH_CACHE"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L27:
            monitor-exit(r0)
            throw r1
    }

    public static java.lang.String k(java.lang.String r2) {
            java.lang.String r0 = "SHA-256"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Throwable -> L18
            java.lang.String r1 = "UTF-8"
            byte[] r2 = r2.getBytes(r1)     // Catch: java.lang.Throwable -> L18
            r0.update(r2)     // Catch: java.lang.Throwable -> L18
            byte[] r2 = r0.digest()     // Catch: java.lang.Throwable -> L18
            java.lang.String r2 = Za.b.d(r2)     // Catch: java.lang.Throwable -> L18
            return r2
        L18:
            r2 = 0
            return r2
    }

    public static final void l(java.lang.String r1) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
    }

    public static final void m(java.lang.String r1) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            r0.<init>(r1)
            throw r0
    }

    public static final void n(java.lang.String r1) {
            java.lang.String r0 = "message"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r1)
            throw r0
    }

    public static byte[] o(java.io.InputStream r6) {
            r0 = 0
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L2a
            r1.<init>()     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L2a
            r2 = 512(0x200, float:7.17E-43)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
        La:
            int r3 = r6.read(r2)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            r4 = -1
            if (r3 == r4) goto L1a
            r4 = 0
            r1.write(r2, r4, r3)     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            goto La
        L16:
            r0 = move-exception
            goto L38
        L18:
            r2 = move-exception
            goto L2c
        L1a:
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Throwable -> L16 java.io.IOException -> L18
            r6.close()     // Catch: java.lang.Exception -> L21
        L21:
            r1.close()     // Catch: java.lang.Exception -> L24
        L24:
            return r0
        L25:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L38
        L2a:
            r2 = move-exception
            r1 = r0
        L2c:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L16
            r6.close()     // Catch: java.lang.Exception -> L32
        L32:
            if (r1 == 0) goto L37
            r1.close()     // Catch: java.lang.Exception -> L37
        L37:
            return r0
        L38:
            r6.close()     // Catch: java.lang.Exception -> L3b
        L3b:
            if (r1 == 0) goto L40
            r1.close()     // Catch: java.lang.Exception -> L40
        L40:
            throw r0
    }

    public static java.lang.String p(int r7) {
            int r0 = android.graphics.Color.red(r7)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = android.graphics.Color.green(r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = android.graphics.Color.blue(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r7 = android.graphics.Color.alpha(r7)
            double r3 = (double) r7
            r5 = 4643176031446892544(0x406fe00000000000, double:255.0)
            double r3 = r3 / r5
            java.lang.Double r7 = java.lang.Double.valueOf(r3)
            java.lang.Object[] r7 = new java.lang.Object[]{r0, r1, r2, r7}
            int r0 = C3.d0.f1720a
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r1 = "rgba(%d,%d,%d,%.3f)"
            java.lang.String r7 = java.lang.String.format(r0, r1, r7)
            return r7
    }

    public static final java.lang.Object r(F9.g r5, androidx.glance.session.SessionWorker.d r6, p150gi.c r7) {
            boolean r0 = r7 instanceof p195j3.I
            if (r0 == 0) goto L13
            r0 = r7
            j3.I r0 = (p195j3.I) r0
            int r1 = r0.f60037c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60037c = r1
            goto L18
        L13:
            j3.I r0 = new j3.I
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f60036b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60037c
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            oi.p r6 = r0.f60035a
            p020ai.r.b(r7)     // Catch: p195j3.E -> L2a
            return r7
        L2a:
            r5 = move-exception
            goto L48
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            p020ai.r.b(r7)
            r0.f60035a = r6     // Catch: p195j3.E -> L2a
            r0.f60037c = r4     // Catch: p195j3.E -> L2a
            j3.H r7 = new j3.H     // Catch: p195j3.E -> L2a
            r7.<init>(r6, r5, r3)     // Catch: p195j3.E -> L2a
            java.lang.Object r5 = Nj.H.e(r7, r0)     // Catch: p195j3.E -> L2a
            if (r5 != r1) goto L47
            return r1
        L47:
            return r5
        L48:
            int r6 = r6.hashCode()
            int r7 = r5.f60009b
            if (r7 != r6) goto L51
            return r3
        L51:
            throw r5
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f2995a
            switch(r2) {
                case 4: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.O4 r2 = com.google.android.gms.internal.measurement.O4.f53576b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.R4 r2 = (com.google.android.gms.internal.measurement.R4) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.v()
            int r2 = (int) r0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            return r2
    }

    public void j(E.b r5, float r6) {
            r4 = this;
            E.c r0 = f(r5)
            r1 = r5
            androidx.cardview.widget.CardView$a r1 = (androidx.cardview.widget.CardView.a) r1
            androidx.cardview.widget.CardView r2 = r1.f29970b
            boolean r2 = r2.getUseCompatPadding()
            androidx.cardview.widget.CardView r1 = r1.f29970b
            boolean r1 = r1.getPreventCornerOverlap()
            float r3 = r0.f3000e
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 != 0) goto L22
            boolean r3 = r0.f3001f
            if (r3 != r2) goto L22
            boolean r3 = r0.f3002g
            if (r3 != r1) goto L22
            goto L2f
        L22:
            r0.f3000e = r6
            r0.f3001f = r2
            r0.f3002g = r1
            r6 = 0
            r0.b(r6)
            r0.invalidateSelf()
        L2f:
            r4.q(r5)
            return
    }

    public void q(E.b r5) {
            r4 = this;
            r4 = r5
            androidx.cardview.widget.CardView$a r4 = (androidx.cardview.widget.CardView.a) r4
            androidx.cardview.widget.CardView r0 = r4.f29970b
            boolean r0 = r0.getUseCompatPadding()
            if (r0 != 0) goto L10
            r5 = 0
            r4.a(r5, r5, r5, r5)
            return
        L10:
            E.c r0 = f(r5)
            float r0 = r0.f3000e
            E.c r5 = f(r5)
            float r5 = r5.f2996a
            androidx.cardview.widget.CardView r1 = r4.f29970b
            boolean r2 = r1.getPreventCornerOverlap()
            float r2 = E.d.a(r0, r5, r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            boolean r1 = r1.getPreventCornerOverlap()
            float r5 = E.d.b(r0, r5, r1)
            double r0 = (double) r5
            double r0 = java.lang.Math.ceil(r0)
            int r5 = (int) r0
            r4.a(r2, r5, r2, r5)
            return
    }
}
