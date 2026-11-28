package D8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f2756c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uj.C2505d f2757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.o0 f2758b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f2759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final D8.c.b f2760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f2761c;

        public a(java.lang.String r2, D8.c.b r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "state"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f2759a = r2
                r1.f2760b = r3
                r1.f2761c = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof D8.c.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                D8.c$a r5 = (D8.c.a) r5
                java.lang.String r1 = r5.f2759a
                java.lang.String r3 = r4.f2759a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                D8.c$b r1 = r4.f2760b
                D8.c$b r3 = r5.f2760b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.lang.String r4 = r4.f2761c
                java.lang.String r5 = r5.f2761c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.f2759a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                D8.c$b r1 = r2.f2760b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                java.lang.String r2 = r2.f2761c
                if (r2 != 0) goto L17
                r2 = 0
                goto L1b
            L17:
                int r2 = r2.hashCode()
            L1b:
                int r1 = r1 + r2
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LyricsDownloadState(id="
                r0.<init>(r1)
                java.lang.String r1 = r2.f2759a
                r0.append(r1)
                java.lang.String r1 = ", state="
                r0.append(r1)
                D8.c$b r1 = r2.f2760b
                r0.append(r1)
                java.lang.String r1 = ", filePath="
                r0.append(r1)
                java.lang.String r2 = r2.f2761c
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<D8.c.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ D8.c.b[] $VALUES = null;
        public static final D8.c.b FAILED = null;
        public static final D8.c.b SUCCESS = null;

        static {
                D8.c$b r0 = new D8.c$b
                java.lang.String r1 = "SUCCESS"
                r2 = 0
                r0.<init>(r1, r2)
                D8.c.b.SUCCESS = r0
                D8.c$b r1 = new D8.c$b
                java.lang.String r2 = "FAILED"
                r3 = 1
                r1.<init>(r2, r3)
                D8.c.b.FAILED = r1
                D8.c$b[] r0 = new D8.c.b[]{r0, r1}
                D8.c.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                D8.c.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static D8.c.b valueOf(java.lang.String r1) {
                java.lang.Class<D8.c$b> r0 = D8.c.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                D8.c$b r1 = (D8.c.b) r1
                return r1
        }

        public static D8.c.b[] values() {
                D8.c$b[] r0 = D8.c.b.$VALUES
                java.lang.Object r0 = r0.clone()
                D8.c$b[] r0 = (D8.c.b[]) r0
                return r0
        }
    }

    public c(Uj.C2505d r3) {
            r2 = this;
            r2.<init>()
            r2.f2757a = r3
            r3 = 7
            r0 = 0
            r1 = 0
            Qj.o0 r3 = Qj.q0.b(r0, r0, r1, r3)
            r2.f2758b = r3
            return
    }

    public static final java.lang.Object a(D8.c r8, java.lang.String r9, java.lang.String r10, p150gi.c r11) {
            r8.getClass()
            boolean r0 = r11 instanceof D8.e
            if (r0 == 0) goto L16
            r0 = r11
            D8.e r0 = (D8.e) r0
            int r1 = r0.f2774g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f2774g = r1
            goto L1b
        L16:
            D8.e r0 = new D8.e
            r0.<init>(r8, r11)
        L1b:
            java.lang.Object r8 = r0.f2772e
            fi.a r11 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f2774g
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L59
            if (r1 == r4) goto L4a
            if (r1 == r3) goto L40
            if (r1 != r2) goto L38
            android.content.Context r9 = r0.f2770c
            java.lang.String r10 = r0.f2769b
            java.lang.String r11 = r0.f2768a
            p020ai.r.b(r8)
            goto Lc6
        L38:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L40:
            android.content.Context r9 = r0.f2770c
            java.lang.String r10 = r0.f2769b
            java.lang.String r1 = r0.f2768a
            p020ai.r.b(r8)
            goto La6
        L4a:
            java.io.File r9 = r0.f2771d
            android.content.Context r10 = r0.f2770c
            java.lang.String r1 = r0.f2769b
            java.lang.String r4 = r0.f2768a
            p020ai.r.b(r8)
            r7 = r1
            r1 = r10
            r10 = r7
            goto L7e
        L59:
            p020ai.r.b(r8)
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()
            java.io.File r1 = com.apple.android.music.download.a.b(r8)
            ja.J r6 = p202ja.J.f60481a
            r0.f2768a = r9
            r0.f2769b = r10
            r0.f2770c = r8
            r0.f2771d = r1
            r0.f2774g = r4
            java.lang.Enum r4 = r6.b(r0)
            if (r4 != r11) goto L79
            goto Lc4
        L79:
            r7 = r1
            r1 = r8
            r8 = r4
            r4 = r9
            r9 = r7
        L7e:
            com.apple.android.music.download.g r8 = (com.apple.android.music.download.g) r8
            if (r9 != 0) goto Lcb
            com.apple.android.music.download.g r6 = com.apple.android.music.download.g.SDCARD
            if (r8 != r6) goto Lcb
            boolean r8 = p379s8.j.h()
            if (r8 == 0) goto Lcb
            ja.J r8 = p202ja.J.f60481a
            com.apple.android.music.download.g r9 = com.apple.android.music.download.g.APPSPACE
            r0.f2768a = r4
            r0.f2769b = r10
            r0.f2770c = r1
            r0.f2771d = r5
            r0.f2774g = r3
            r8.getClass()
            java.lang.Object r8 = p202ja.J.j(r9, r0)
            if (r8 != r11) goto La4
            goto Lc4
        La4:
            r9 = r1
            r1 = r4
        La6:
            ja.J r8 = p202ja.J.f60481a
            Ma.b$b r3 = Ma.b.EnumC0117b.DOWNLOAD_LOCATION_INTERNAL_STORAGE
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r0.f2768a = r1
            r0.f2769b = r10
            r0.f2770c = r9
            r0.f2774g = r2
            r8.getClass()
            java.lang.Object r8 = p202ja.J.i(r3, r0)
            if (r8 != r11) goto Lc5
        Lc4:
            return r11
        Lc5:
            r11 = r1
        Lc6:
            java.io.File r9 = com.apple.android.music.download.a.b(r9)
            r4 = r11
        Lcb:
            if (r9 == 0) goto L12e
            java.lang.String r8 = r9.getPath()
            if (r8 == 0) goto L12e
            int r8 = r8.length()
            if (r8 != 0) goto Lda
            goto L12e
        Lda:
            java.io.File r8 = new java.io.File     // Catch: java.lang.Exception -> L12e
            java.lang.String r9 = r9.getPath()     // Catch: java.lang.Exception -> L12e
            java.lang.String r11 = java.io.File.separator     // Catch: java.lang.Exception -> L12e
            java.lang.String r0 = "adamId"
            kotlin.jvm.internal.l.g(r10, r0)     // Catch: java.lang.Exception -> L12e
            java.lang.String r0 = "_lyrics.txt"
            java.lang.String r10 = r10.concat(r0)     // Catch: java.lang.Exception -> L12e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L12e
            r0.<init>()     // Catch: java.lang.Exception -> L12e
            r0.append(r9)     // Catch: java.lang.Exception -> L12e
            r0.append(r11)     // Catch: java.lang.Exception -> L12e
            r0.append(r10)     // Catch: java.lang.Exception -> L12e
            java.lang.String r9 = r0.toString()     // Catch: java.lang.Exception -> L12e
            r8.<init>(r9)     // Catch: java.lang.Exception -> L12e
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L12e
            java.io.PrintWriter r10 = new java.io.PrintWriter     // Catch: java.lang.Exception -> L12e
            java.io.OutputStreamWriter r11 = new java.io.OutputStreamWriter     // Catch: java.lang.Exception -> L12e
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L12e
            r0.<init>(r8)     // Catch: java.lang.Exception -> L12e
            r11.<init>(r0, r9)     // Catch: java.lang.Exception -> L12e
            java.io.BufferedWriter r9 = new java.io.BufferedWriter     // Catch: java.lang.Exception -> L12e
            r0 = 8192(0x2000, float:1.148E-41)
            r9.<init>(r11, r0)     // Catch: java.lang.Exception -> L12e
            r10.<init>(r9)     // Catch: java.lang.Exception -> L12e
            r10.println(r4)     // Catch: java.lang.Throwable -> L127
            kotlin.Unit r9 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L127
            r10.close()     // Catch: java.lang.Exception -> L12e
            java.lang.String r8 = r8.getAbsolutePath()     // Catch: java.lang.Exception -> L12e
            return r8
        L127:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L129
        L129:
            r9 = move-exception
            Bd.c.g(r10, r8)     // Catch: java.lang.Exception -> L12e
            throw r9     // Catch: java.lang.Exception -> L12e
        L12e:
            return r5
    }
}
