package p206Je;

import java.util.logging.Level;
import java.util.logging.Logger;
import p195J3.C2495e;
import p195J3.C2505j;

/* JADX INFO: renamed from: Je.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2901l {
    /* JADX INFO: renamed from: a */
    public static String m4735a(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String strM3999e;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            length = objArr.length;
            if (i11 >= length) {
                break;
            }
            Object obj = objArr[i11];
            if (obj == null) {
                strM3999e = "null";
            } else {
                try {
                    strM3999e = obj.toString();
                } catch (Exception e10) {
                    String strM3980a = C2495e.m3980a(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strM3980a), (Throwable) e10);
                    strM3999e = C2505j.m3999e("<", strM3980a, " threw ", e10.getClass().getName(), ">");
                }
            }
            objArr[i11] = strM3999e;
            i11++;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + (length * 16));
        int i12 = 0;
        while (true) {
            length2 = objArr.length;
            if (i10 >= length2 || (iIndexOf = str.indexOf("%s", i12)) == -1) {
                break;
            }
            sb2.append((CharSequence) str, i12, iIndexOf);
            sb2.append(objArr[i10]);
            i10++;
            i12 = iIndexOf + 2;
        }
        sb2.append((CharSequence) str, i12, str.length());
        if (i10 < length2) {
            sb2.append(" [");
            sb2.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb2.append(", ");
                sb2.append(objArr[i13]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
