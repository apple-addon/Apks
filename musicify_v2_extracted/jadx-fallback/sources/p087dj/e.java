package p087dj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56904a = null;

        static {
                dj.k[] r0 = p087dj.k.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                dj.k r1 = p087dj.k.BEGINNING     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                dj.k r1 = p087dj.k.AFTER_DOT     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                dj.k r1 = p087dj.k.MIDDLE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                dj.e.a.f56904a = r0
                return
        }
    }

    public static final p087dj.c a(p087dj.c r5, p087dj.c r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r5.equals(r6)
            dj.d r1 = r5.f56897a
            dj.d r2 = r6.f56897a
            if (r0 == 0) goto L15
            goto L33
        L15:
            boolean r0 = r2.c()
            if (r0 == 0) goto L1c
            goto L33
        L1c:
            java.lang.String r0 = r1.f56900a
            r3 = 0
            java.lang.String r4 = r2.f56900a
            boolean r3 = Gj.w.E(r0, r4, r3)
            if (r3 == 0) goto L5b
            int r3 = r4.length()
            char r0 = r0.charAt(r3)
            r3 = 46
            if (r0 != r3) goto L5b
        L33:
            boolean r0 = r2.c()
            if (r0 == 0) goto L3a
            goto L5b
        L3a:
            boolean r5 = r5.equals(r6)
            if (r5 == 0) goto L43
            dj.c r5 = p087dj.c.f56896c
            return r5
        L43:
            dj.c r5 = new dj.c
            java.lang.String r6 = r1.f56900a
            java.lang.String r0 = r2.f56900a
            int r0 = r0.length()
            int r0 = r0 + 1
            java.lang.String r6 = r6.substring(r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            r5.<init>(r6)
        L5b:
            return r5
    }
}
