package p379s8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p379s8.j f75496a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final s8.j.d f75497b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.io.File {
        private static final long serialVersionUID = 1;

        public a(java.io.File r1, java.lang.String r2) {
                r0 = this;
                r0.<init>(r1, r2)
                a(r0)
                return
        }

        public static void a(s8.j.a r5) {
                java.lang.String r0 = r5.getName()
                java.lang.String r1 = "AppleMusic"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L79
                boolean r0 = r5.exists()
                if (r0 == 0) goto L79
                boolean r0 = r5.isDirectory()
                if (r0 == 0) goto L79
                ja.J r0 = p202ja.J.f60481a
                r0.getClass()
                ja.E0 r0 = p202ja.J.f()
                r1 = 1234329(0x12d599, double:6.098396E-318)
                java.lang.Long r1 = java.lang.Long.valueOf(r1)
                O2.e$a<java.lang.Long> r2 = p202ja.J.f60493n
                java.lang.Object r0 = r0.d(r2, r1)
                java.lang.Number r0 = (java.lang.Number) r0
                long r0 = r0.longValue()
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                r3 = 2132017392(0x7f1400f0, float:1.9673061E38)
                java.lang.String r2 = r2.getString(r3)
                java.lang.String r3 = "getString(...)"
                kotlin.jvm.internal.l.f(r2, r3)
                long r2 = java.lang.Long.parseLong(r2)
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L79
                s8.j r0 = p379s8.j.f75496a
                r5.getAbsolutePath()
                java.io.File r0 = new java.io.File
                java.lang.String r1 = r5.getAbsolutePath()
                long r2 = java.lang.System.currentTimeMillis()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r1)
                r4.append(r2)
                java.lang.String r1 = r4.toString()
                r0.<init>(r1)
                r5.renameTo(r0)
                r5.mkdir()
                p379s8.j.c(r0)
                return
            L79:
                s8.j r0 = p379s8.j.f75496a
                r5.getAbsolutePath()
                r5.e()
                return
        }

        @Override // java.io.File
        public final boolean createNewFile() throws java.io.IOException {
                r1 = this;
                boolean r0 = super.createNewFile()
                r1.e()
                return r0
        }

        @Override // java.io.File
        public final boolean delete() {
                r1 = this;
                boolean r0 = super.delete()
                r1.e()
                return r0
        }

        public final void e() {
                r2 = this;
                java.lang.String r0 = r2.getName()
                java.lang.String r1 = "AppleMusic"
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 == 0) goto L22
                long r0 = r2.lastModified()
                ja.J r2 = p202ja.J.f60481a
                r2.getClass()
                ja.E0 r2 = p202ja.J.f()
                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                O2.e$a<java.lang.Long> r1 = p202ja.J.f60493n
                r2.h(r1, r0)
            L22:
                return
        }

        @Override // java.io.File
        public final boolean mkdir() {
                r1 = this;
                boolean r0 = super.mkdir()
                r1.e()
                return r0
        }

        @Override // java.io.File
        public final boolean mkdirs() {
                r1 = this;
                boolean r0 = super.mkdirs()
                r1.e()
                return r0
        }

        @Override // java.io.File
        public final boolean renameTo(java.io.File r2) {
                r1 = this;
                java.lang.String r0 = "newPath"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r2 = super.renameTo(r2)
                r1.e()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b();
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.download.controller.LocalFileHelper$clearAllOfflineAssets$1", f = "LocalFileHelper.kt", l = {157}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f75498a;

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                s8.j$c r0 = new s8.j$c
                r1 = 2
                r0.<init>(r1, r2)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                s8.j$c r0 = (s8.j.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f75498a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L3a
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                n9.d r4 = p279n9.d.f65794d
                if (r4 != 0) goto L23
                n9.d r4 = new n9.d
                r4.<init>()
                p279n9.d.f65794d = r4
            L23:
                n9.d r4 = p279n9.d.f65794d
                kotlin.jvm.internal.l.d(r4)
                r3.f75498a = r2
                com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache r3 = p299o9.d.a()
                o9.a r3 = r3.b()
                r3.clear()
                kotlin.Unit r3 = kotlin.Unit.f62964a
                if (r3 != r0) goto L3a
                return r0
            L3a:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements s8.j.b {
        @Override // s8.j.b
        public final void a() {
                r0 = this;
                return
        }

        @Override // s8.j.b
        public final void b() {
                r0 = this;
                return
        }
    }

    static {
            s8.j r0 = new s8.j
            r0.<init>()
            p379s8.j.f75496a = r0
            s8.j$d r0 = new s8.j$d
            r0.<init>()
            p379s8.j.f75497b = r0
            return
    }

    public static final void a(android.content.Context r4) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            java.io.File r4 = com.apple.android.music.download.a.b(r4)
            if (r4 == 0) goto Le
            H1.a.h(r4)
        Le:
            t8.e$a r4 = p398t8.e.f76164b
            t8.e r4 = r4.a()
            java.util.HashMap<java.lang.String, t8.d> r4 = r4.f76166a
            r4.clear()
            i7.h r4 = p179i7.h.b()
            r4.getClass()
            java.io.File r4 = p179i7.a.g()
            boolean r0 = r4.exists()
            if (r0 == 0) goto L33
            boolean r0 = r4.isDirectory()
            if (r0 == 0) goto L33
            p179i7.a.b(r4)
        L33:
            r4 = 0
            p179i7.a.f59678a = r4
            Nj.k0 r0 = Nj.C1708k0.f13636a
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            s8.j$c r2 = new s8.j$c
            r3 = 2
            r2.<init>(r3, r4)
            Nj.C1699g.c(r0, r1, r4, r2, r3)
            return
    }

    public static final void b(android.content.Context r6, long r7, int r9, java.lang.String r10, D9.n r11) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r11 != 0) goto L9
            s8.j$d r11 = p379s8.j.f75497b
        L9:
            r2 = r11
            boolean r11 = F9.o.t()
            if (r11 == 0) goto L50
            boolean r11 = F9.o.r(r9)
            if (r11 != 0) goto L17
            goto L50
        L17:
            boolean r11 = F9.o.u(r9)
            if (r11 == 0) goto L33
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r8 = 1
            zh.m r7 = F9.o.d(r9, r7, r8)
            s8.h r8 = new s8.h
            r8.<init>(r6, r10, r2)
            Dh.e r6 = F9.o.e()
            r7.j(r8, r6)
            return
        L33:
            java.lang.String r10 = java.lang.String.valueOf(r7)     // Catch: java.lang.Exception -> L4b
            zh.m r10 = F9.o.g(r9, r10)     // Catch: java.lang.Exception -> L4b
            s8.i r0 = new s8.i     // Catch: java.lang.Exception -> L4b
            r1 = r6
            r4 = r7
            r3 = r9
            r0.<init>(r1, r2, r3, r4)     // Catch: java.lang.Exception -> L4b
            Dh.e r6 = F9.o.e()     // Catch: java.lang.Exception -> L4b
            r10.j(r0, r6)     // Catch: java.lang.Exception -> L4b
            return
        L4b:
            r2.b()
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L50:
            return
    }

    public static final void c(java.io.File r4) {
            if (r4 != 0) goto L3
            return
        L3:
            r4.getAbsolutePath()
            boolean r0 = r4.exists()
            if (r0 == 0) goto L2d
            java.io.File[] r0 = r4.listFiles()
            if (r0 != 0) goto L13
            return
        L13:
            int r1 = r0.length
            r2 = 0
        L15:
            if (r2 >= r1) goto L2d
            r3 = r0[r2]
            boolean r3 = r3.isDirectory()
            if (r3 == 0) goto L25
            r3 = r0[r2]
            c(r3)
            goto L2a
        L25:
            r3 = r0[r2]
            r3.delete()
        L2a:
            int r2 = r2 + 1
            goto L15
        L2d:
            r4.delete()
            return
    }

    public static s8.j.a d() {
            java.io.File r0 = g()
            if (r0 != 0) goto L8
            r0 = 0
            return r0
        L8:
            r0.getAbsolutePath()
            s8.j$a r1 = new s8.j$a
            java.lang.String r2 = "AppleMusic"
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            if (r0 != 0) goto L1b
            r1.mkdirs()
        L1b:
            s8.j$a r0 = new s8.j$a
            java.lang.String r2 = ".nomedia"
            r0.<init>(r1, r2)
            boolean r2 = r0.exists()
            if (r2 != 0) goto L30
            r0.createNewFile()     // Catch: java.io.IOException -> L2c
            goto L30
        L2c:
            r0 = move-exception
            r0.toString()
        L30:
            java.lang.String r0 = r1.getAbsolutePath()
            ja.J r2 = p202ja.J.f60481a
            r2.getClass()
            ja.E0 r2 = p202ja.J.f()
            O2.e$a<java.lang.String> r3 = p202ja.J.f60492m
            r2.h(r3, r0)
            return r1
    }

    public static final s8.j.a e() throws java.io.IOException {
            java.lang.String r0 = p202ja.J.e()
            s8.j r1 = p379s8.j.f75496a
            if (r0 != 0) goto L10
            r1.getClass()
            s8.j$a r0 = d()
            return r0
        L10:
            s8.j$a r2 = new s8.j$a
            r2.<init>(r0)
            s8.j.a.a(r2)
            boolean r0 = r2.exists()
            if (r0 == 0) goto L29
            boolean r0 = r2.canWrite()
            if (r0 != 0) goto L25
            goto L29
        L25:
            r2.getAbsolutePath()
            return r2
        L29:
            r1.getClass()
            s8.j$a r0 = d()
            return r0
    }

    public static final int f(java.io.File r6) {
            java.io.File[] r6 = r6.listFiles()
            r0 = 0
            if (r6 != 0) goto L8
            return r0
        L8:
            java.lang.String r1 = "([^\\s]+(\\.(m4p|m4a|m4v|mp4))$)"
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1)
            int r2 = r6.length
            r3 = r0
        L10:
            if (r0 >= r2) goto L34
            r4 = r6[r0]
            boolean r5 = r4.isDirectory()
            if (r5 == 0) goto L21
            int r4 = f(r4)
            int r4 = r4 + r3
            r3 = r4
            goto L31
        L21:
            java.lang.String r4 = r4.getName()
            java.util.regex.Matcher r4 = r1.matcher(r4)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L31
            int r3 = r3 + 1
        L31:
            int r0 = r0 + 1
            goto L10
        L34:
            return r3
    }

    public static final java.io.File g() {
            s8.j r0 = p379s8.j.f75496a
            r0.getClass()
            java.lang.String r0 = android.os.Environment.getExternalStorageState()
            java.lang.String r1 = "mounted"
            boolean r0 = r1.equals(r0)
            r1 = 0
            if (r0 == 0) goto L32
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File[] r0 = r0.getExternalFilesDirs(r1)
            java.lang.String r2 = "getExternalFilesDirs(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            boolean r2 = android.os.Environment.isExternalStorageRemovable()
            if (r2 == 0) goto L2b
            r1 = 0
            r0 = r0[r1]
            return r0
        L2b:
            int r2 = r0.length
            r3 = 1
            if (r2 <= r3) goto L32
            r0 = r0[r3]
            return r0
        L32:
            return r1
    }

    public static final boolean h() {
            s8.j r0 = p379s8.j.f75496a
            r0.getClass()
            java.io.File r0 = g()
            java.util.Objects.toString(r0)
            if (r0 == 0) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }
}
