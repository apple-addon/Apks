package p434Uf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p000A.C0002c;

/* JADX INFO: renamed from: Uf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6830w<T> extends AbstractC6805j0<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public final Comparator<? super T>[] f23191a;

    public C6830w(C6812n c6812n, C6812n c6812n2) {
        this.f23191a = new Comparator[]{c6812n, c6812n2};
    }

    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        int i10 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f23191a;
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
        if (obj instanceof C6830w) {
            return Arrays.equals(this.f23191a, ((C6830w) obj).f23191a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f23191a);
    }

    public final String toString() {
        String string = Arrays.toString(this.f23191a);
        StringBuilder sb2 = new StringBuilder(C0002c.m9c(19, string));
        sb2.append("Ordering.compound(");
        sb2.append(string);
        sb2.append(")");
        return sb2.toString();
    }
}
