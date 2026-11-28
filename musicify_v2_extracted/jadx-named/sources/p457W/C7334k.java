package p457W;

import p022B0.C0212c;
import p195J3.C2533x;
import p356R.C4907d;

/* JADX INFO: renamed from: W.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7334k {

    /* JADX INFO: renamed from: a */
    public final C0212c<a> f24840a = new C0212c<>(0, new a[16]);

    /* JADX INFO: renamed from: W.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f24841a;

        /* JADX INFO: renamed from: b */
        public final int f24842b;

        public a(int i10, int i11) {
            this.f24841a = i10;
            this.f24842b = i11;
            if (!(i10 >= 0)) {
                C4907d.m7139a("negative start index");
            }
            if (i11 >= i10) {
                return;
            }
            C4907d.m7139a("end index greater than start");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f24841a == aVar.f24841a && this.f24842b == aVar.f24842b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f24842b) + (Integer.hashCode(this.f24841a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Interval(start=");
            sb2.append(this.f24841a);
            sb2.append(", end=");
            return C2533x.m4043d(sb2, this.f24842b, ')');
        }
    }
}
