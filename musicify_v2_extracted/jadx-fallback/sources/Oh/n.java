package Oh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f15138a = false;

    static {
            java.lang.String r0 = "rx3.purge-enabled"
            r1 = 1
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto La
            goto L15
        La:
            java.lang.String r2 = "true"
            boolean r1 = r2.equals(r0)     // Catch: java.lang.Throwable -> L11
            goto L15
        L11:
            r0 = move-exception
            Bh.b.j(r0)
        L15:
            Oh.n.f15138a = r1
            return
    }
}
