package p509z3;

import C3.d0;
import F3.m;
import Uf.E;
import Uf.l0;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Q f86674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f86675c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E<a> f86676a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final String f86677f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final String f86678g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f86679h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final String f86680i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f86681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final N f86682b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f86683c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f86684d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean[] f86685e;

        static {
            int i10 = d0.f1720a;
            f86677f = Integer.toString(0, 36);
            f86678g = Integer.toString(1, 36);
            f86679h = Integer.toString(3, 36);
            f86680i = Integer.toString(4, 36);
        }

        public a(N n10, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = n10.f86550a;
            this.f86681a = i10;
            boolean z11 = false;
            m.n(i10 == iArr.length && i10 == zArr.length);
            this.f86682b = n10;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f86683c = z11;
            this.f86684d = (int[]) iArr.clone();
            this.f86685e = (boolean[]) zArr.clone();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f86683c == aVar.f86683c && this.f86682b.equals(aVar.f86682b) && Arrays.equals(this.f86684d, aVar.f86684d) && Arrays.equals(this.f86685e, aVar.f86685e)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.f86685e) + ((Arrays.hashCode(this.f86684d) + (((this.f86682b.hashCode() * 31) + (this.f86683c ? 1 : 0)) * 31)) * 31);
        }
    }

    static {
        E.b bVar = E.f22670b;
        f86674b = new Q(l0.f22820e);
        int i10 = d0.f1720a;
        f86675c = Integer.toString(0, 36);
    }

    public Q(E e10) {
        this.f86676a = E.y(e10);
    }

    public final boolean a(int i10) {
        int i11 = 0;
        while (true) {
            E<a> e10 = this.f86676a;
            if (i11 >= e10.size()) {
                return false;
            }
            a aVar = e10.get(i11);
            for (boolean z10 : aVar.f86685e) {
                if (z10) {
                    if (aVar.f86682b.f86552c != i10) {
                        break;
                    }
                    return true;
                }
            }
            i11++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q.class != obj.getClass()) {
            return false;
        }
        return this.f86676a.equals(((Q) obj).f86676a);
    }

    public final int hashCode() {
        return this.f86676a.hashCode();
    }
}
