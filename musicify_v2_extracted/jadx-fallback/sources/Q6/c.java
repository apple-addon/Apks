package Q6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15695a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(android.content.Context r1) {
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                java.io.File r1 = r1.getCacheDir()
                if (r1 == 0) goto L3c
                boolean r0 = r1.exists()
                if (r0 == 0) goto L3c
                boolean r0 = r1.isDirectory()
                if (r0 == 0) goto L3c
                Q6.b r0 = new Q6.b
                r0.<init>()
                java.io.File[] r1 = r1.listFiles(r0)
                kotlin.jvm.internal.b r1 = D1.c.s(r1)
            L24:
                boolean r0 = r1.hasNext()
                if (r0 == 0) goto L3c
                java.lang.Object r0 = r1.next()
                java.io.File r0 = (java.io.File) r0
                r0.getName()
                H1.a.h(r0)     // Catch: java.lang.Exception -> L37
                goto L24
            L37:
                r0 = move-exception
                r0.getMessage()
                goto L24
            L3c:
                return
        }
    }
}
