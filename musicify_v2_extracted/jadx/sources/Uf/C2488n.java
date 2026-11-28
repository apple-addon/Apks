package Uf;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: Uf.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2488n<F, T> extends j0<F> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Tf.e<F, ? extends T> f22837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0<T> f22838b;

    public C2488n(Tf.e<F, ? extends T> eVar, j0<T> j0Var) {
        eVar.getClass();
        this.f22837a = eVar;
        j0Var.getClass();
        this.f22838b = j0Var;
    }

    @Override // java.util.Comparator
    public final int compare(F f10, F f11) {
        Tf.e<F, ? extends T> eVar = this.f22837a;
        return this.f22838b.compare(eVar.apply(f10), eVar.apply(f11));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2488n) {
            C2488n c2488n = (C2488n) obj;
            if (this.f22837a.equals(c2488n.f22837a) && this.f22838b.equals(c2488n.f22838b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22837a, this.f22838b});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f22838b);
        String strValueOf2 = String.valueOf(this.f22837a);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 13);
        sb2.append(strValueOf);
        sb2.append(".onResultOf(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
