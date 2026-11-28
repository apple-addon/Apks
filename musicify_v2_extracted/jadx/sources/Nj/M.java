package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f13573a;

    static {
        String property;
        Oj.e eVar;
        int i10 = Uj.z.f22965a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            Xj.c cVar = Y.f13596a;
            Oj.e eVar2 = Uj.q.f22955a;
            eVar2.getClass();
            eVar = !(eVar2 instanceof P) ? L.f13571j : eVar2;
        } else {
            eVar = L.f13571j;
        }
        f13573a = eVar;
    }
}
