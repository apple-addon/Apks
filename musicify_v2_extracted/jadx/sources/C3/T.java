package C3;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f1690a = new long[10];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V[] f1691b = (V[]) new Object[10];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1693d;

    public final synchronized void a(long j10, V v9) {
        int i10 = this.f1693d;
        if (i10 > 0) {
            if (j10 <= this.f1690a[((this.f1692c + i10) - 1) % this.f1691b.length]) {
                b();
            }
        }
        c();
        int i11 = this.f1692c;
        int i12 = this.f1693d;
        V[] vArr = this.f1691b;
        int length = (i11 + i12) % vArr.length;
        this.f1690a[length] = j10;
        vArr[length] = v9;
        this.f1693d = i12 + 1;
    }

    public final synchronized void b() {
        this.f1692c = 0;
        this.f1693d = 0;
        Arrays.fill(this.f1691b, (Object) null);
    }

    public final void c() {
        int length = this.f1691b.length;
        if (this.f1693d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) new Object[i10];
        int i11 = this.f1692c;
        int i12 = length - i11;
        System.arraycopy(this.f1690a, i11, jArr, 0, i12);
        System.arraycopy(this.f1691b, this.f1692c, vArr, 0, i12);
        int i13 = this.f1692c;
        if (i13 > 0) {
            System.arraycopy(this.f1690a, 0, jArr, i12, i13);
            System.arraycopy(this.f1691b, 0, vArr, i12, this.f1692c);
        }
        this.f1690a = jArr;
        this.f1691b = vArr;
        this.f1692c = 0;
    }

    public final V d(long j10, boolean z10) {
        V vG = null;
        long j11 = Long.MAX_VALUE;
        while (this.f1693d > 0) {
            long j12 = j10 - this.f1690a[this.f1692c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vG = g();
            j11 = j12;
        }
        return vG;
    }

    public final synchronized V e() {
        return this.f1693d == 0 ? null : g();
    }

    public final synchronized V f(long j10) {
        return d(j10, true);
    }

    public final V g() {
        F3.m.y(this.f1693d > 0);
        V[] vArr = this.f1691b;
        int i10 = this.f1692c;
        V v9 = vArr[i10];
        vArr[i10] = null;
        this.f1692c = (i10 + 1) % vArr.length;
        this.f1693d--;
        return v9;
    }

    public final synchronized int h() {
        return this.f1693d;
    }
}
