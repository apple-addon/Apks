package p462wg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.a<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p462wg.d f82334a = null;

    static {
            wg.d r0 = new wg.d
            r1 = 0
            r0.<init>(r1)
            p462wg.d.f82334a = r0
            return
    }

    @Override // p308oi.a
    public final java.lang.String invoke() {
            r1 = this;
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Must be called on a background thread, was called on "
            r1.<init>(r0)
            wg.i$a r0 = p462wg.i.f82337d
            r0.getClass()
            java.lang.String r0 = wg.i.a.b()
            r1.append(r0)
            r0 = 46
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            return r1
    }
}
