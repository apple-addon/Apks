package p292Nj;

/* JADX INFO: renamed from: Nj.N0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4067N0 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<AbstractC4098e0> f13748a = new ThreadLocal<>();

    /* JADX INFO: renamed from: a */
    public static AbstractC4098e0 m6172a() {
        ThreadLocal<AbstractC4098e0> threadLocal = f13748a;
        AbstractC4098e0 abstractC4098e0 = threadLocal.get();
        if (abstractC4098e0 != null) {
            return abstractC4098e0;
        }
        C4099f c4099f = new C4099f(Thread.currentThread());
        threadLocal.set(c4099f);
        return c4099f;
    }
}
