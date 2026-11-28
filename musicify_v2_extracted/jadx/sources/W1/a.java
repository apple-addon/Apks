package W1;

import A.c;
import G3.f;
import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f24729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f24732d;

    public static String a(int i10) {
        String str = "00000000" + Integer.toHexString(i10);
        return "#" + str.substring(str.length() - 8);
    }

    public final String toString() {
        String strF = C1151a.f(new StringBuilder(), this.f24729a, ':');
        switch (this.f24730b) {
            case 900:
                StringBuilder sbC = f.c(strF);
                sbC.append(this.f24731c);
                return sbC.toString();
            case 901:
                StringBuilder sbC2 = f.c(strF);
                sbC2.append(this.f24732d);
                return sbC2.toString();
            case 902:
                StringBuilder sbC3 = f.c(strF);
                sbC3.append(a(this.f24731c));
                return sbC3.toString();
            case 903:
                return c.d(strF, null);
            default:
                return c.d(strF, "????");
        }
    }
}
