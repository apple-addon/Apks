package p434Uf;

import java.io.Serializable;

/* JADX INFO: renamed from: Uf.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6817p0 extends AbstractC6805j0<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C6817p0 f23148a = new C6817p0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f23148a;
    }

    @Override // p434Uf.AbstractC6805j0
    /* JADX INFO: renamed from: a */
    public final <S extends Comparable<?>> AbstractC6805j0<S> mo9188a() {
        return C6801h0.f23084a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
