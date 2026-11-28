package p839qk;

import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p195J3.C2446B;
import p739kk.C19958b;
import p939wk.C24745i;

/* JADX INFO: renamed from: qk.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22875e {

    /* JADX INFO: renamed from: a */
    public static final C22875e f76239a = new C22875e();

    /* JADX INFO: renamed from: b */
    public static final C24745i f76240b;

    /* JADX INFO: renamed from: c */
    public static final String[] f76241c;

    /* JADX INFO: renamed from: d */
    public static final String[] f76242d;

    /* JADX INFO: renamed from: e */
    public static final String[] f76243e;

    static {
        C24745i c24745i = C24745i.f84261d;
        f76240b = C24745i.a.m30820c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f76241c = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f76242d = new String[64];
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            C19981l.m26524f(binaryString, "toBinaryString(it)");
            strArr[i10] = C1732w.m2971C(C19958b.m26467i("%8s", binaryString), ' ', '0');
        }
        f76243e = strArr;
        String[] strArr2 = f76242d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = C2446B.m3847a(new StringBuilder(), strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f76242d;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i14]);
            sb2.append('|');
            strArr3[i15 | 8] = C2446B.m3847a(sb2, strArr3[i13], "|PADDED");
        }
        int length = f76242d.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f76242d;
            if (strArr4[i16] == null) {
                strArr4[i16] = f76243e[i16];
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX INFO: renamed from: a */
    public static String m29182a(boolean z10, int i10, int i11, int i12, int i13) {
        String strM2970B;
        String str;
        String[] strArr = f76241c;
        String strM26467i = i12 < strArr.length ? strArr[i12] : C19958b.m26467i("0x%02x", Integer.valueOf(i12));
        if (i13 == 0) {
            strM2970B = "";
        } else {
            String[] strArr2 = f76243e;
            if (i12 == 2 || i12 == 3) {
                strM2970B = strArr2[i13];
            } else if (i12 == 4 || i12 == 6) {
                strM2970B = i13 == 1 ? "ACK" : strArr2[i13];
            } else if (i12 == 7 || i12 == 8) {
                strM2970B = strArr2[i13];
            } else {
                String[] strArr3 = f76242d;
                if (i13 < strArr3.length) {
                    str = strArr3[i13];
                    C19981l.m26522d(str);
                } else {
                    str = strArr2[i13];
                }
                if (i12 != 5 || (i13 & 4) == 0) {
                    strM2970B = (i12 != 0 || (i13 & 32) == 0) ? str : C1732w.m2970B(str, "PRIORITY", "COMPRESSED");
                } else {
                    strM2970B = C1732w.m2970B(str, "HEADERS", "PUSH_PROMISE");
                }
            }
        }
        return C19958b.m26467i("%s 0x%08x %5d %-13s %s", z10 ? "<<" : ">>", Integer.valueOf(i10), Integer.valueOf(i11), strM26467i, strM2970B);
    }
}
