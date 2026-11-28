package th;

import java.util.Arrays;

/* JADX INFO: renamed from: th.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23343a {

    /* JADX INFO: renamed from: d */
    public static final char[] f78029d;

    /* JADX INFO: renamed from: e */
    public static final char[] f78030e;

    /* JADX INFO: renamed from: f */
    public static final int[] f78031f;

    /* JADX INFO: renamed from: g */
    public static final int[] f78032g;

    /* JADX INFO: renamed from: h */
    public static final int f78033h;

    /* JADX INFO: renamed from: i */
    public static final C23343a f78034i;

    /* JADX INFO: renamed from: j */
    public static final C23343a f78035j;

    /* JADX INFO: renamed from: a */
    public final boolean f78036a;

    /* JADX INFO: renamed from: b */
    public final char[] f78037b;

    /* JADX INFO: renamed from: c */
    public final int[] f78038c;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f78029d = charArray;
        f78030e = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        int[] iArr = new int[256];
        f78031f = iArr;
        int[] iArr2 = new int[256];
        f78032g = iArr2;
        f78033h = iArr.length - 1;
        Arrays.fill(iArr, -1);
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int length = charArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            f78031f[f78029d[i10]] = i10;
            f78032g[f78030e[i10]] = i10;
        }
        f78031f[61] = 0;
        f78032g[61] = 0;
        f78034i = new C23343a(false);
        f78035j = new C23343a(true);
    }

    public C23343a(boolean z10) {
        this.f78036a = z10;
        this.f78037b = z10 ? f78030e : f78029d;
        this.f78038c = z10 ? f78032g : f78031f;
    }

    /* JADX INFO: renamed from: a */
    public final int m29650a(char c10) {
        int i10 = c10 > f78033h ? -1 : this.f78038c[c10];
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder("Illegal ");
        sb2.append(this.f78036a ? "base64url" : "base64");
        sb2.append(" character: '");
        sb2.append(c10);
        sb2.append("'");
        throw new C23348f(sb2.toString());
    }
}
