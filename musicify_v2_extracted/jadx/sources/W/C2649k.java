package W;

import J3.C1366x;

/* JADX INFO: renamed from: W.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2649k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B0.c<a> f24520a = new B0.c<>(0, new a[16]);

    /* JADX INFO: renamed from: W.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f24521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f24522b;

        public a(int i10, int i11) {
            this.f24521a = i10;
            this.f24522b = i11;
            if (!(i10 >= 0)) {
                R.d.a("negative start index");
            }
            if (i11 >= i10) {
                return;
            }
            R.d.a("end index greater than start");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f24521a == aVar.f24521a && this.f24522b == aVar.f24522b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f24522b) + (Integer.hashCode(this.f24521a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Interval(start=");
            sb2.append(this.f24521a);
            sb2.append(", end=");
            return C1366x.d(sb2, this.f24522b, ')');
        }
    }
}
