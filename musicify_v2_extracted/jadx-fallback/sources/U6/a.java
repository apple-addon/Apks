package U6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f22210b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U6.a.HandlerC0231a f22211a;

    /* JADX INFO: renamed from: U6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class HandlerC0231a extends android.os.Handler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f22212d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static R6.a f22213e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f22214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f22215b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final android.content.Context f22216c;

        public HandlerC0231a(android.content.Context r3, android.os.Looper r4) {
                r2 = this;
                r2.<init>(r4)
                java.lang.String r4 = "apple_music_logcat.txt"
                r2.f22214a = r4
                r0 = 4194304(0x400000, double:2.0722615E-317)
                r2.f22215b = r0
                r2.f22216c = r3
                return
        }

        public final synchronized void a(java.lang.String r5, boolean r6) {
                r4 = this;
                monitor-enter(r4)
                long r0 = r4.f22215b     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                R6.a r2 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                if (r2 == 0) goto L12
                int r2 = r2.f16944a     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                long r2 = (long) r2     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r0 <= 0) goto L15
                boolean r0 = R6.b.f16947d     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                if (r0 != 0) goto L15
            L12:
                r4.c()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            L15:
                R6.a r0 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                if (r0 == 0) goto L44
                if (r5 != 0) goto L27
                java.lang.String r1 = "null"
                byte[] r1 = r1.getBytes()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                int r1 = r1.length     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                goto L2c
            L23:
                r5 = move-exception
                goto L46
            L25:
                r5 = move-exception
                goto L41
            L27:
                byte[] r1 = r5.getBytes()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                int r1 = r1.length     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
            L2c:
                int r2 = r0.f16944a     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                int r2 = r2 + r1
                r0.f16944a = r2     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                r0.append(r5)     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                R6.a r5 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                r5.newLine()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                if (r6 == 0) goto L44
                R6.a r5 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                r5.flush()     // Catch: java.lang.Throwable -> L23 java.io.IOException -> L25
                goto L44
            L41:
                r5.printStackTrace()     // Catch: java.lang.Throwable -> L23
            L44:
                monitor-exit(r4)
                return
            L46:
                throw r5     // Catch: java.lang.Throwable -> L47
            L47:
                r5 = move-exception
                monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
                throw r5
        }

        public final void b() {
                r2 = this;
                R6.a r0 = U6.a.HandlerC0231a.f22213e
                if (r0 == 0) goto La
                r0.close()     // Catch: java.io.IOException -> La
                r0 = 0
                U6.a.HandlerC0231a.f22213e = r0     // Catch: java.io.IOException -> La
            La:
                android.content.Context r0 = r2.f22216c
                java.io.File r0 = r0.getFilesDir()
                java.io.File r1 = new java.io.File
                java.lang.String r2 = r2.f22214a
                r1.<init>(r0, r2)
                boolean r2 = r1.exists()
                if (r2 == 0) goto L20
                r1.delete()
            L20:
                return
        }

        public final synchronized void c() {
                r7 = this;
                java.lang.String r0 = "Issue found on: "
                monitor-enter(r7)
                android.content.Context r1 = r7.f22216c     // Catch: java.lang.Throwable -> L2b
                java.io.File r1 = r1.getFilesDir()     // Catch: java.lang.Throwable -> L2b
                java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L2b
                java.lang.String r3 = r7.f22214a     // Catch: java.lang.Throwable -> L2b
                r2.<init>(r1, r3)     // Catch: java.lang.Throwable -> L2b
                r2.length()     // Catch: java.lang.Throwable -> L2b
                boolean r1 = r2.exists()     // Catch: java.lang.Throwable -> L2b
                if (r1 == 0) goto L2d
                long r3 = r2.length()     // Catch: java.lang.Throwable -> L2b
                long r5 = r7.f22215b     // Catch: java.lang.Throwable -> L2b
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 <= 0) goto L2d
                boolean r1 = R6.b.f16947d     // Catch: java.lang.Throwable -> L2b
                if (r1 != 0) goto L2d
                r2.delete()     // Catch: java.lang.Throwable -> L2b
                goto L2d
            L2b:
                r0 = move-exception
                goto L83
            L2d:
                boolean r1 = r2.exists()     // Catch: java.lang.Throwable -> L2b
                r3 = 1
                if (r1 != 0) goto L3e
                r2.createNewFile()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L3a
                U6.a.HandlerC0231a.f22212d = r3     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L3a
                goto L3e
            L3a:
                r1 = move-exception
                r1.printStackTrace()     // Catch: java.lang.Throwable -> L2b
            L3e:
                R6.a r1 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                if (r1 != 0) goto L81
                R6.a r1 = new R6.a     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                java.io.FileWriter r4 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r2 = 32768(0x8000, float:4.5918E-41)
                r1.<init>(r4, r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r2 = 0
                r1.f16944a = r2     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                U6.a.HandlerC0231a.f22213e = r1     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                boolean r1 = U6.a.HandlerC0231a.f22212d     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                if (r1 == 0) goto L81
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r1.<init>(r0)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                java.lang.String r0 = R6.b.f16946c     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r1.append(r0)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                java.lang.String r0 = "\n\n"
                r1.append(r0)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                R6.a r1 = U6.a.HandlerC0231a.f22213e     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                byte[] r3 = r0.getBytes()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                int r3 = r3.length     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                int r4 = r1.f16944a     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                int r4 = r4 + r3
                r1.f16944a = r4     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                r1.append(r0)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                U6.a.HandlerC0231a.f22212d = r2     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L7d
                goto L81
            L7d:
                r0 = move-exception
                r0.printStackTrace()     // Catch: java.lang.Throwable -> L2b
            L81:
                monitor-exit(r7)
                return
            L83:
                monitor-exit(r7)     // Catch: java.lang.Throwable -> L2b
                throw r0
        }

        @Override // android.os.Handler
        public final void handleMessage(android.os.Message r3) {
                r2 = this;
                r3.toString()
                int r0 = r3.what
                r1 = 1
                if (r0 == 0) goto L1a
                if (r0 == r1) goto L12
                r3 = 2
                if (r0 == r3) goto Le
                goto L19
            Le:
                r2.b()
                return
            L12:
                R6.a r2 = U6.a.HandlerC0231a.f22213e
                if (r2 == 0) goto L19
                r2.flush()     // Catch: java.io.IOException -> L19
            L19:
                return
            L1a:
                java.lang.Object r0 = r3.obj
                java.lang.String r0 = (java.lang.String) r0
                int r3 = r3.arg1
                if (r3 <= 0) goto L23
                goto L24
            L23:
                r1 = 0
            L24:
                r2.a(r0, r1)
                return
        }
    }

    public a(U6.a.HandlerC0231a r1) {
            r0 = this;
            r0.<init>()
            r0.f22211a = r1
            return
    }
}
