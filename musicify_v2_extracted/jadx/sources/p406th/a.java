package p406th;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char[] f76283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f76284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f76285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f76286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f76287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f76288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f76289j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f76290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f76291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f76292c;

    static {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
        f76283d = charArray;
        f76284e = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
        int[] iArr = new int[256];
        f76285f = iArr;
        int[] iArr2 = new int[256];
        f76286g = iArr2;
        f76287h = iArr.length - 1;
        Arrays.fill(iArr, -1);
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        int length = charArray.length;
        for (int i10 = 0; i10 < length; i10++) {
            f76285f[f76283d[i10]] = i10;
            f76286g[f76284e[i10]] = i10;
        }
        f76285f[61] = 0;
        f76286g[61] = 0;
        f76288i = new a(false);
        f76289j = new a(true);
    }

    public a(boolean z10) {
        this.f76290a = z10;
        this.f76291b = z10 ? f76284e : f76283d;
        this.f76292c = z10 ? f76286g : f76285f;
    }

    public final int a(char c10) {
        int i10 = c10 > f76287h ? -1 : this.f76292c[c10];
        if (i10 >= 0) {
            return i10;
        }
        StringBuilder sb2 = new StringBuilder("Illegal ");
        sb2.append(this.f76290a ? "base64url" : "base64");
        sb2.append(" character: '");
        sb2.append(c10);
        sb2.append("'");
        throw new f(sb2.toString());
    }
}
