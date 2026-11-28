package Uf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: Uf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2496w<T> extends j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparator<? super T>[] f22899a;

    public C2496w(C2488n c2488n, C2488n c2488n2) {
        this.f22899a = new Comparator[]{c2488n, c2488n2};
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f22899a;
            if (i10 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i10].compare(t9, t10);
            if (iCompare != 0) {
                return iCompare;
            }
            i10++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2496w) {
            return Arrays.equals(this.f22899a, ((C2496w) obj).f22899a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f22899a);
    }

    public final String toString() {
        String string = Arrays.toString(this.f22899a);
        StringBuilder sb2 = new StringBuilder(A.c.c(19, string));
        sb2.append("Ordering.compound(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}
