package p128fh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.nio.charset.Charset f58167a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.nio.charset.Charset f58168b = null;

    static {
            java.nio.charset.Charset r0 = java.nio.charset.Charset.defaultCharset()
            p128fh.e.f58167a = r0
            java.lang.String r0 = "SJIS"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            p128fh.e.f58168b = r0
            java.lang.String r0 = "GB2312"
            java.nio.charset.Charset.forName(r0)     // Catch: java.nio.charset.UnsupportedCharsetException -> L13
        L13:
            java.lang.String r0 = "EUC_JP"
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)
            java.nio.charset.Charset r1 = p128fh.e.f58168b
            java.nio.charset.Charset r2 = p128fh.e.f58167a
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L26
            r0.equals(r2)
        L26:
            return
    }
}
