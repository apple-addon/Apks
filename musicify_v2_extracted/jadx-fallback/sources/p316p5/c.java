package p316p5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface c extends java.io.Closeable {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f68097a;

        public a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f68097a = r1
                return
        }

        public static void a(java.lang.String r7) {
                java.lang.String r0 = ":memory:"
                boolean r0 = r7.equalsIgnoreCase(r0)
                if (r0 != 0) goto L4e
                int r0 = r7.length()
                r1 = 1
                int r0 = r0 - r1
                r2 = 0
                r3 = r2
                r4 = r3
            L11:
                if (r3 > r0) goto L36
                if (r4 != 0) goto L17
                r5 = r3
                goto L18
            L17:
                r5 = r0
            L18:
                char r5 = r7.charAt(r5)
                r6 = 32
                int r5 = kotlin.jvm.internal.l.h(r5, r6)
                if (r5 > 0) goto L26
                r5 = r1
                goto L27
            L26:
                r5 = r2
            L27:
                if (r4 != 0) goto L30
                if (r5 != 0) goto L2d
                r4 = r1
                goto L11
            L2d:
                int r3 = r3 + 1
                goto L11
            L30:
                if (r5 != 0) goto L33
                goto L36
            L33:
                int r0 = r0 + (-1)
                goto L11
            L36:
                int r0 = r0 + r1
                java.lang.CharSequence r0 = r7.subSequence(r3, r0)
                java.lang.String r0 = r0.toString()
                int r0 = r0.length()
                if (r0 != 0) goto L46
                goto L4e
            L46:
                java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L4e
                r0.<init>(r7)     // Catch: java.lang.Exception -> L4e
                android.database.sqlite.SQLiteDatabase.deleteDatabase(r0)     // Catch: java.lang.Exception -> L4e
            L4e:
                return
        }

        public abstract void b(p335q5.d r1);

        public abstract void c(p335q5.d r1, int r2, int r3);

        public abstract void d(p335q5.d r1);

        public abstract void e(p335q5.d r1, int r2, int r3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f68098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f68099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p5.c.a f68100c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f68101d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f68102e;

        public b(android.content.Context r2, java.lang.String r3, p5.c.a r4, boolean r5, boolean r6) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "callback"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f68098a = r2
                r1.f68099b = r3
                r1.f68100c = r4
                r1.f68101d = r5
                r1.f68102e = r6
                return
        }
    }

    /* JADX INFO: renamed from: p5.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0799c {
        p316p5.c a(p5.c.b r1);
    }

    java.lang.String getDatabaseName();

    p316p5.b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean r1);
}
