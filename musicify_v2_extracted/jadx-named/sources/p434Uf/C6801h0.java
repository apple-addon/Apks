package p434Uf;

import java.io.Serializable;

/* JADX INFO: renamed from: Uf.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6801h0 extends AbstractC6805j0<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: a */
    public static final C6801h0 f23084a = new C6801h0();
    private static final long serialVersionUID = 0;

    private Object readResolve() {
        return f23084a;
    }

    @Override // p434Uf.AbstractC6805j0
    /* JADX INFO: renamed from: a */
    public final <S extends Comparable<?>> AbstractC6805j0<S> mo9188a() {
        return C6817p0.f23148a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        comparable.getClass();
        comparable2.getClass();
        return comparable.compareTo(comparable2);
    }

    public final String toString() {
        return "Ordering.natural()";
    }
}
