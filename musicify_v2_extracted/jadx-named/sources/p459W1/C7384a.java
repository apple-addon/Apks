package p459W1;

import p000A.C0002c;
import p133G3.C1491f;
import p150H.C1787a;

/* JADX INFO: renamed from: W1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7384a {

    /* JADX INFO: renamed from: a */
    public String f25054a;

    /* JADX INFO: renamed from: b */
    public int f25055b;

    /* JADX INFO: renamed from: c */
    public int f25056c;

    /* JADX INFO: renamed from: d */
    public float f25057d;

    /* JADX INFO: renamed from: a */
    public static String m9832a(int i10) {
        String str = "00000000" + Integer.toHexString(i10);
        return "#" + str.substring(str.length() - 8);
    }

    public final String toString() {
        String strM3020f = C1787a.m3020f(new StringBuilder(), this.f25054a, ':');
        switch (this.f25055b) {
            case 900:
                StringBuilder sbM2562c = C1491f.m2562c(strM3020f);
                sbM2562c.append(this.f25056c);
                return sbM2562c.toString();
            case 901:
                StringBuilder sbM2562c2 = C1491f.m2562c(strM3020f);
                sbM2562c2.append(this.f25057d);
                return sbM2562c2.toString();
            case 902:
                StringBuilder sbM2562c3 = C1491f.m2562c(strM3020f);
                sbM2562c3.append(m9832a(this.f25056c));
                return sbM2562c3.toString();
            case 903:
                return C0002c.m10d(strM3020f, null);
            default:
                return C0002c.m10d(strM3020f, "????");
        }
    }
}
