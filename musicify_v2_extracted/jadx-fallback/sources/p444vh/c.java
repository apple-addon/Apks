package p444vh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f77885a = null;

    static {
            java.lang.String r0 = "UTF-8"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p444vh.c.f77885a = r0
            return
    }

    public static boolean a(java.lang.String r4) {
            r0 = 0
            if (r4 == 0) goto L1f
            int r1 = r4.length()
            if (r1 <= 0) goto L1f
            int r1 = r4.length()
            r2 = r0
        Le:
            if (r2 >= r1) goto L1f
            char r3 = r4.charAt(r2)
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 != 0) goto L1c
            r4 = 1
            return r4
        L1c:
            int r2 = r2 + 1
            goto Le
        L1f:
            return r0
    }
}
