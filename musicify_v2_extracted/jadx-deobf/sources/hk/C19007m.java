package hk;

import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: hk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19007m {

    /* JADX INFO: renamed from: a */
    public static final char[] f60920a = new char[C13449BR.downloaded];

    /* JADX INFO: renamed from: b */
    public static final byte[] f60921b = new byte[126];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 32; i11++) {
        }
        m25233a('b', 8);
        m25233a('t', 9);
        m25233a('n', 10);
        m25233a('f', 12);
        m25233a('r', 13);
        m25233a('/', 47);
        m25233a('\"', 34);
        m25233a('\\', 92);
        while (true) {
            byte[] bArr = f60921b;
            if (i10 >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i10] = 127;
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m25233a(char c10, int i10) {
        if (c10 != 'u') {
            f60920a[c10] = (char) i10;
        }
    }
}
