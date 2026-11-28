package R3;

import C3.C1005x;
import C3.d0;
import Uf.l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final T f16694d = new T(new p509z3.N[0]);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f16695e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f16697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16698c;

    static {
        int i10 = d0.f1720a;
        f16695e = Integer.toString(0, 36);
    }

    public T(p509z3.N... nArr) {
        this.f16697b = Uf.E.A(nArr);
        this.f16696a = nArr.length;
        int i10 = 0;
        while (true) {
            l0 l0Var = this.f16697b;
            if (i10 >= l0Var.f22822d) {
                return;
            }
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < l0Var.f22822d; i12++) {
                if (((p509z3.N) l0Var.get(i10)).equals(l0Var.get(i12))) {
                    C1005x.e("", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public final p509z3.N a(int i10) {
        return (p509z3.N) this.f16697b.get(i10);
    }

    public final int b(p509z3.N n10) {
        int iIndexOf = this.f16697b.indexOf(n10);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T.class != obj.getClass()) {
            return false;
        }
        T t9 = (T) obj;
        return this.f16696a == t9.f16696a && this.f16697b.equals(t9.f16697b);
    }

    public final int hashCode() {
        if (this.f16698c == 0) {
            this.f16698c = this.f16697b.hashCode();
        }
        return this.f16698c;
    }

    public final String toString() {
        return this.f16697b.toString();
    }
}
