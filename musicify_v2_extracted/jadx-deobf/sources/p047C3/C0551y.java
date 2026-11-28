package p047C3;

import java.util.Arrays;
import p195J3.C2495e;

/* JADX INFO: renamed from: C3.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0551y {

    /* JADX INFO: renamed from: a */
    public int f1827a;

    /* JADX INFO: renamed from: b */
    public long[] f1828b;

    public C0551y(int i10) {
        this.f1828b = new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m1064a(long j10) {
        int i10 = this.f1827a;
        long[] jArr = this.f1828b;
        if (i10 == jArr.length) {
            this.f1828b = Arrays.copyOf(jArr, i10 * 2);
        }
        long[] jArr2 = this.f1828b;
        int i11 = this.f1827a;
        this.f1827a = i11 + 1;
        jArr2[i11] = j10;
    }

    /* JADX INFO: renamed from: b */
    public final void m1065b(long[] jArr) {
        int length = this.f1827a + jArr.length;
        long[] jArr2 = this.f1828b;
        if (length > jArr2.length) {
            this.f1828b = Arrays.copyOf(jArr2, Math.max(jArr2.length * 2, length));
        }
        System.arraycopy(jArr, 0, this.f1828b, this.f1827a, jArr.length);
        this.f1827a = length;
    }

    /* JADX INFO: renamed from: c */
    public final long m1066c(int i10) {
        if (i10 >= 0 && i10 < this.f1827a) {
            return this.f1828b[i10];
        }
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Invalid index ", ", size is ");
        sbM3981c.append(this.f1827a);
        throw new IndexOutOfBoundsException(sbM3981c.toString());
    }
}
