package p206Je;

/* JADX INFO: renamed from: Je.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2866A {

    /* JADX INFO: renamed from: a */
    public static final char[] f9434a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: a */
    public abstract int mo4712a();

    /* JADX INFO: renamed from: b */
    public abstract int mo4713b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo4714c(AbstractC2866A abstractC2866A);

    /* JADX INFO: renamed from: d */
    public byte[] mo4715d() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AbstractC2866A)) {
            return false;
        }
        AbstractC2866A abstractC2866A = (AbstractC2866A) obj;
        return mo4713b() == abstractC2866A.mo4713b() && mo4714c(abstractC2866A);
    }

    public final int hashCode() {
        if (mo4713b() >= 32) {
            return mo4712a();
        }
        byte[] bArrMo4715d = mo4715d();
        int i10 = bArrMo4715d[0] & 255;
        for (int i11 = 1; i11 < bArrMo4715d.length; i11++) {
            i10 |= (bArrMo4715d[i11] & 255) << (i11 * 8);
        }
        return i10;
    }

    public final String toString() {
        byte[] bArrMo4715d = mo4715d();
        int length = bArrMo4715d.length;
        StringBuilder sb2 = new StringBuilder(length + length);
        for (byte b10 : bArrMo4715d) {
            char[] cArr = f9434a;
            sb2.append(cArr[(b10 >> 4) & 15]);
            sb2.append(cArr[b10 & 15]);
        }
        return sb2.toString();
    }
}
