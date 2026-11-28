package p360R3;

import p047C3.C0519d0;
import p047C3.C0550x;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p987z3.C25713N;

/* JADX INFO: renamed from: R3.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4975T {

    /* JADX INFO: renamed from: d */
    public static final C4975T f16904d = new C4975T(new C25713N[0]);

    /* JADX INFO: renamed from: e */
    public static final String f16905e;

    /* JADX INFO: renamed from: a */
    public final int f16906a;

    /* JADX INFO: renamed from: b */
    public final C6809l0 f16907b;

    /* JADX INFO: renamed from: c */
    public int f16908c;

    static {
        int i10 = C0519d0.f1713a;
        f16905e = Integer.toString(0, 36);
    }

    public C4975T(C25713N... c25713nArr) {
        this.f16907b = AbstractC6765E.m9117A(c25713nArr);
        this.f16906a = c25713nArr.length;
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = this.f16907b;
            if (i10 >= c6809l0.f23114d) {
                return;
            }
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < c6809l0.f23114d; i12++) {
                if (((C25713N) c6809l0.get(i10)).equals(c6809l0.get(i12))) {
                    C0550x.m1060e("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C25713N m7255a(int i10) {
        return (C25713N) this.f16907b.get(i10);
    }

    /* JADX INFO: renamed from: b */
    public final int m7256b(C25713N c25713n) {
        int iIndexOf = this.f16907b.indexOf(c25713n);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4975T.class != obj.getClass()) {
            return false;
        }
        C4975T c4975t = (C4975T) obj;
        return this.f16906a == c4975t.f16906a && this.f16907b.equals(c4975t.f16907b);
    }

    public final int hashCode() {
        if (this.f16908c == 0) {
            this.f16908c = this.f16907b.hashCode();
        }
        return this.f16908c;
    }

    public final String toString() {
        return this.f16907b.toString();
    }
}
