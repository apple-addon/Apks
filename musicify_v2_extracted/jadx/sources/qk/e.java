package qk;

import J3.B;
import wk.C6719i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f74523a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C6719i f74524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f74525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f74526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f74527e;

    static {
        C6719i c6719i = C6719i.f82416d;
        f74524b = C6719i.a.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f74525c = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f74526d = new String[64];
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            kotlin.jvm.internal.l.f(binaryString, "toBinaryString(it)");
            strArr[i10] = Gj.w.C(kk.b.i("%8s", binaryString), ' ', '0');
        }
        f74527e = strArr;
        String[] strArr2 = f74526d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = B.a(new StringBuilder(), strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f74526d;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i14]);
            sb2.append('|');
            strArr3[i15 | 8] = B.a(sb2, strArr3[i13], "|PADDED");
        }
        int length = f74526d.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f74526d;
            if (strArr4[i16] == null) {
                strArr4[i16] = f74527e[i16];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    public static String a(boolean z10, int i10, int i11, int i12, int i13) {
        String strB;
        String str;
        String[] strArr = f74525c;
        String strI = i12 < strArr.length ? strArr[i12] : kk.b.i("0x%02x", Integer.valueOf(i12));
        if (i13 == 0) {
            strB = "";
        } else {
            String[] strArr2 = f74527e;
            if (i12 == 2 || i12 == 3) {
                strB = strArr2[i13];
            } else if (i12 == 4 || i12 == 6) {
                strB = i13 == 1 ? "ACK" : strArr2[i13];
            } else if (i12 == 7 || i12 == 8) {
                strB = strArr2[i13];
            } else {
                String[] strArr3 = f74526d;
                if (i13 < strArr3.length) {
                    str = strArr3[i13];
                    kotlin.jvm.internal.l.d(str);
                } else {
                    str = strArr2[i13];
                }
                if (i12 != 5 || (i13 & 4) == 0) {
                    strB = (i12 != 0 || (i13 & 32) == 0) ? str : Gj.w.B(str, "PRIORITY", "COMPRESSED");
                } else {
                    strB = Gj.w.B(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return kk.b.i("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), strI, strB);
    }
}
