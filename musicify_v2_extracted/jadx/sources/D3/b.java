package D3;

import C3.K;
import C3.d0;
import F3.m;
import J3.C;
import J4.C1480w1;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2545d;

    public b(String str, byte[] bArr, int i10, int i11) {
        byte b10;
        boolean z10 = true;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                m.n(i11 == 23 && bArr.length == 4);
                break;
            case "auxiliary.tracks.interleaved":
                if (i11 != 75 || bArr.length != 1 || ((b10 = bArr[0]) != 0 && b10 != 1)) {
                    z10 = false;
                }
                m.n(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                m.n(i11 == 78 && bArr.length == 8);
                break;
            case "auxiliary.tracks.map":
                m.n(i11 == 0);
                break;
        }
        this.f2542a = str;
        this.f2543b = bArr;
        this.f2544c = i10;
        this.f2545d = i11;
    }

    public final ArrayList b() {
        m.x("Metadata is not an auxiliary tracks map", this.f2542a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f2543b;
        byte b10 = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < b10; i10++) {
            arrayList.add(Integer.valueOf(bArr[i10 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f2542a.equals(bVar.f2542a) && Arrays.equals(this.f2543b, bVar.f2543b) && this.f2544c == bVar.f2544c && this.f2545d == bVar.f2545d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f2543b) + C.a(527, 31, this.f2542a)) * 31) + this.f2544c) * 31) + this.f2545d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    public final String toString() {
        String string;
        String str = this.f2542a;
        byte[] bArr = this.f2543b;
        int i10 = this.f2545d;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = d0.f1720a;
                string = new String(bArr, StandardCharsets.UTF_8);
            } else if (i10 == 23) {
                m.l("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
                string = String.valueOf(Float.intBitsToFloat(Yf.b.k1(bArr[0], bArr[1], bArr[2], bArr[3])));
            } else if (i10 == 67) {
                m.l("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
                string = String.valueOf(Yf.b.k1(bArr[0], bArr[1], bArr[2], bArr[3]));
            } else if (i10 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(bArr[0]));
            } else if (i10 != 78) {
                string = d0.c0(bArr);
            } else {
                string = String.valueOf(new K(bArr).G());
            }
        } else if (str.equals("auxiliary.tracks.map")) {
            ArrayList arrayListB = b();
            StringBuilder sbC = G3.f.c("track types = ");
            new Tf.f(String.valueOf(',')).a(sbC, arrayListB.iterator());
            string = sbC.toString();
        } else {
            string = d0.c0(bArr);
        }
        return C1480w1.d("mdta: key=", str, ", value=", string);
    }
}
