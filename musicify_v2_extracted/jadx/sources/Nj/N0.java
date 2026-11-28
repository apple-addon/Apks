package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<AbstractC1696e0> f13574a = new ThreadLocal<>();

    public static AbstractC1696e0 a() {
        ThreadLocal<AbstractC1696e0> threadLocal = f13574a;
        AbstractC1696e0 abstractC1696e0 = threadLocal.get();
        if (abstractC1696e0 != null) {
            return abstractC1696e0;
        }
        C1697f c1697f = new C1697f(Thread.currentThread());
        threadLocal.set(c1697f);
        return c1697f;
    }
}
