package p209jh;

import java.lang.reflect.Array;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[][] f61246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61247b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61248c;

    public b(int i10, int i11) {
        this.f61246a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i11, i10);
        this.f61247b = i10;
        this.f61248c = i11;
    }

    public final byte a(int i10, int i11) {
        return this.f61246a[i11][i10];
    }

    public final void b(int i10, int i11, int i12) {
        this.f61246a[i11][i10] = (byte) i12;
    }

    public final String toString() {
        int i10 = this.f61247b;
        int i11 = this.f61248c;
        StringBuilder sb2 = new StringBuilder((i10 * 2 * i11) + 2);
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr = this.f61246a[i12];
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
