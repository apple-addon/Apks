package p434Uf;

import java.io.Serializable;
import java.util.Arrays;
import p413Tf.InterfaceC6463e;

/* JADX INFO: renamed from: Uf.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6812n<F, T> extends AbstractC6805j0<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final InterfaceC6463e<F, ? extends T> f23129a;

    /* JADX INFO: renamed from: b */
    public final AbstractC6805j0<T> f23130b;

    public C6812n(InterfaceC6463e<F, ? extends T> interfaceC6463e, AbstractC6805j0<T> abstractC6805j0) {
        interfaceC6463e.getClass();
        this.f23129a = interfaceC6463e;
        abstractC6805j0.getClass();
        this.f23130b = abstractC6805j0;
    }

    @Override // java.util.Comparator
    public final int compare(F f10, F f11) {
        InterfaceC6463e<F, ? extends T> interfaceC6463e = this.f23129a;
        return this.f23130b.compare(interfaceC6463e.apply(f10), interfaceC6463e.apply(f11));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C6812n) {
            C6812n c6812n = (C6812n) obj;
            if (this.f23129a.equals(c6812n.f23129a) && this.f23130b.equals(c6812n.f23130b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23129a, this.f23130b});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f23130b);
        String strValueOf2 = String.valueOf(this.f23129a);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 13);
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
