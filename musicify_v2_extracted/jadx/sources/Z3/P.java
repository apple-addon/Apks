package Z3;

import C3.C1005x;
import C3.d0;
import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String[] f28010a;

        public a(String[] strArr) {
            this.f28010a = strArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f28011a;

        public b(boolean z10) {
            this.f28011a = z10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f28012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f28013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f28014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f28015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f28016e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f28017f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f28018g;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, byte[] bArr) {
            this.f28012a = i10;
            this.f28013b = i11;
            this.f28014c = i12;
            this.f28015d = i13;
            this.f28016e = i14;
            this.f28017f = i15;
            this.f28018g = bArr;
        }
    }

    public static int a(int i10) {
        int i11 = 0;
        while (i10 > 0) {
            i11++;
            i10 >>>= 1;
        }
        return i11;
    }

    public static p509z3.z b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            int i11 = d0.f1720a;
            String[] strArrSplit = str.split("=", 2);
            if (strArrSplit.length != 2) {
                C1005x.g("Failed to parse Vorbis comment: ".concat(str));
            } else if (strArrSplit[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(p237l4.a.b(new C3.K(Base64.decode(strArrSplit[1], 0))));
                } catch (RuntimeException e10) {
                    C1005x.h("Failed to parse vorbis picture", e10);
                }
            } else {
                arrayList.add(new p334q4.a(strArrSplit[0], strArrSplit[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new p509z3.z(arrayList);
    }

    public static a c(C3.K k10, boolean z10, boolean z11) throws p509z3.B {
        if (z10) {
            d(3, k10, false);
        }
        k10.y((int) k10.r(), StandardCharsets.UTF_8);
        long jR = k10.r();
        String[] strArr = new String[(int) jR];
        for (int i10 = 0; i10 < jR; i10++) {
            strArr[i10] = k10.y((int) k10.r(), StandardCharsets.UTF_8);
        }
        if (z11 && (k10.A() & 1) == 0) {
            throw p509z3.B.a(null, "framing bit expected to be set");
        }
        return new a(strArr);
    }

    public static boolean d(int i10, C3.K k10, boolean z10) throws p509z3.B {
        if (k10.a() < 7) {
            if (z10) {
                return false;
            }
            throw p509z3.B.a(null, "too short header: " + k10.a());
        }
        if (k10.A() != i10) {
            if (z10) {
                return false;
            }
            throw p509z3.B.a(null, "expected header type " + Integer.toHexString(i10));
        }
        if (k10.A() == 118 && k10.A() == 111 && k10.A() == 114 && k10.A() == 98 && k10.A() == 105 && k10.A() == 115) {
            return true;
        }
        if (z10) {
            return false;
        }
        throw p509z3.B.a(null, "expected characters 'vorbis'");
    }
}
