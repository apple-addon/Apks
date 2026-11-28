package p069D3;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0519d0;
import p112F3.C1255m;
import p133G3.C1491f;
import p195J3.C2448C;
import p196J4.C2802w1;
import p413Tf.C6464f;
import p512Yf.C7992b;
import p987z3.C25747z;

/* JADX INFO: renamed from: D3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0774b implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final String f2541a;

    /* JADX INFO: renamed from: b */
    public final byte[] f2542b;

    /* JADX INFO: renamed from: c */
    public final int f2543c;

    /* JADX INFO: renamed from: d */
    public final int f2544d;

    public C0774b(String str, byte[] bArr, int i10, int i11) {
        byte b10;
        boolean z10 = true;
        str.getClass();
        switch (str) {
            case "com.android.capture.fps":
                C1255m.m2200n(i11 == 23 && bArr.length == 4);
                break;
            case "auxiliary.tracks.interleaved":
                if (i11 != 75 || bArr.length != 1 || ((b10 = bArr[0]) != 0 && b10 != 1)) {
                    z10 = false;
                }
                C1255m.m2200n(z10);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                C1255m.m2200n(i11 == 78 && bArr.length == 8);
                break;
            case "auxiliary.tracks.map":
                C1255m.m2200n(i11 == 0);
                break;
        }
        this.f2541a = str;
        this.f2542b = bArr;
        this.f2543c = i10;
        this.f2544d = i11;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m1406b() {
        C1255m.m2210x("Metadata is not an auxiliary tracks map", this.f2541a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.f2542b;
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
        if (obj != null && C0774b.class == obj.getClass()) {
            C0774b c0774b = (C0774b) obj;
            if (this.f2541a.equals(c0774b.f2541a) && Arrays.equals(this.f2542b, c0774b.f2542b) && this.f2543c == c0774b.f2543c && this.f2544d == c0774b.f2544d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f2542b) + C2448C.m3853a(527, 31, this.f2541a)) * 31) + this.f2543c) * 31) + this.f2544d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    public final String toString() {
        String string;
        String str = this.f2541a;
        byte[] bArr = this.f2542b;
        int i10 = this.f2544d;
        if (i10 != 0) {
            if (i10 == 1) {
                int i11 = C0519d0.f1713a;
                string = new String(bArr, StandardCharsets.UTF_8);
            } else if (i10 == 23) {
                C1255m.m2198l("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
                string = String.valueOf(Float.intBitsToFloat(C7992b.m10451k1(bArr[0], bArr[1], bArr[2], bArr[3])));
            } else if (i10 == 67) {
                C1255m.m2198l("array too small: %s < %s", bArr.length, 4, bArr.length >= 4);
                string = String.valueOf(C7992b.m10451k1(bArr[0], bArr[1], bArr[2], bArr[3]));
            } else if (i10 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(bArr[0]));
            } else if (i10 != 78) {
                string = C0519d0.m987c0(bArr);
            } else {
                string = String.valueOf(new C0497K(bArr).m876G());
            }
        } else if (str.equals("auxiliary.tracks.map")) {
            ArrayList arrayListM1406b = m1406b();
            StringBuilder sbM2562c = C1491f.m2562c("track types = ");
            new C6464f(String.valueOf(',')).m8697a(sbM2562c, arrayListM1406b.iterator());
            string = sbM2562c.toString();
        } else {
            string = C0519d0.m987c0(bArr);
        }
        return C2802w1.m4655d("mdta: key=", str, ", value=", string);
    }
}
