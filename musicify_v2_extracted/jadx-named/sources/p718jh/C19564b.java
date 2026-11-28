package p718jh;

import java.lang.reflect.Array;

/* JADX INFO: renamed from: jh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19564b {

    /* JADX INFO: renamed from: a */
    public final byte[][] f62835a;

    /* JADX INFO: renamed from: b */
    public final int f62836b;

    /* JADX INFO: renamed from: c */
    public final int f62837c;

    public C19564b(int i10, int i11) {
        this.f62835a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f62836b = i10;
        this.f62837c = i11;
    }

    /* JADX INFO: renamed from: a */
    public final byte m25943a(int i10, int i11) {
        return this.f62835a[i11][i10];
    }

    /* JADX INFO: renamed from: b */
    public final void m25944b(int i10, int i11, int i12) {
        this.f62835a[i11][i10] = (byte) i12;
    }

    public final String toString() {
        int i10 = this.f62836b;
        int i11 = this.f62837c;
        StringBuilder sb2 = new StringBuilder((i10 * 2 * i11) + 2);
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr = this.f62835a[i12];
            for (int i13 = 0; i13 < i10; i13++) {
                byte b10 = bArr[i13];
                if (b10 == 0) {
                    sb2.append(" 0");
                } else if (b10 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
