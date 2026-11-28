package hk;

/* JADX INFO: renamed from: hk.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5025g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f59350a;

    static {
        Object objA;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objA = property != null ? Gj.v.q(property) : null;
        } catch (Throwable th2) {
            objA = p020ai.r.a(th2);
        }
        Integer num = (Integer) (objA instanceof ai.q.a ? null : objA);
        f59350a = num != null ? num.intValue() : 2097152;
    }
}
