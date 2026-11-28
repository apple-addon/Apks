package p437V;

import java.util.ArrayList;
import p356R.C4907d;

/* JADX INFO: renamed from: V.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6927b {

    /* JADX INFO: renamed from: V.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6927b {

        /* JADX INFO: renamed from: a */
        public final int f23410a;

        public a(int i10) {
            this.f23410a = i10;
            if (i10 > 0) {
                return;
            }
            C4907d.m7139a("Provided count should be larger than zero");
        }

        @Override // p437V.InterfaceC6927b
        /* JADX INFO: renamed from: a */
        public final ArrayList mo9322a(int i10, int i11) {
            int i12 = this.f23410a;
            int i13 = i10 - ((i12 - 1) * i11);
            int i14 = i13 / i12;
            int i15 = i13 % i12;
            ArrayList arrayList = new ArrayList(i12);
            int i16 = 0;
            while (i16 < i12) {
                arrayList.add(Integer.valueOf((i16 < i15 ? 1 : 0) + i14));
                i16++;
            }
            return arrayList;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f23410a == ((a) obj).f23410a;
            }
            return false;
        }

        public final int hashCode() {
            return -this.f23410a;
        }
    }

    /* JADX INFO: renamed from: a */
    ArrayList mo9322a(int i10, int i11);
}
