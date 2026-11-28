package p089e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends kotlin.jvm.internal.n implements p308oi.l<android.content.res.Resources, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p089e.D f56981a = null;

    static {
            e.D r0 = new e.D
            r1 = 1
            r0.<init>(r1)
            p089e.D.f56981a = r0
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(android.content.res.Resources r1) {
            r0 = this;
            android.content.res.Resources r1 = (android.content.res.Resources) r1
            java.lang.String r0 = "resources"
            kotlin.jvm.internal.l.g(r1, r0)
            android.content.res.Configuration r0 = r1.getConfiguration()
            int r0 = r0.uiMode
            r0 = r0 & 48
            r1 = 32
            if (r0 != r1) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }
}
