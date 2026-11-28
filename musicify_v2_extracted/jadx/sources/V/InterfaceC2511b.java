package V;

import java.util.ArrayList;

/* JADX INFO: renamed from: V.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2511b {

    /* JADX INFO: renamed from: V.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2511b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f23113a;

        public a(int i10) {
            this.f23113a = i10;
            if (i10 > 0) {
                return;
            }
            R.d.a("Provided count should be larger than zero");
        }

        @Override // V.InterfaceC2511b
        public final ArrayList a(int i10, int i11) {
            int i12 = this.f23113a;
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
                return this.f23113a == ((a) obj).f23113a;
            }
            return false;
        }

        public final int hashCode() {
            return -this.f23113a;
        }
    }

    ArrayList a(int i10, int i11);
}
