package p047C3;

import java.util.Arrays;
import p112F3.C1255m;

/* JADX INFO: renamed from: C3.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0505T<V> {

    /* JADX INFO: renamed from: a */
    public long[] f1683a = new long[10];

    /* JADX INFO: renamed from: b */
    public V[] f1684b = (V[]) new Object[10];

    /* JADX INFO: renamed from: c */
    public int f1685c;

    /* JADX INFO: renamed from: d */
    public int f1686d;

    /* JADX INFO: renamed from: a */
    public final synchronized void m921a(long j10, V v9) {
        int i10 = this.f1686d;
        if (i10 > 0) {
            if (j10 <= this.f1683a[((this.f1685c + i10) - 1) % this.f1684b.length]) {
                m922b();
            }
        }
        m923c();
        int i11 = this.f1685c;
        int i12 = this.f1686d;
        V[] vArr = this.f1684b;
        int length = (i11 + i12) % vArr.length;
        this.f1683a[length] = j10;
        vArr[length] = v9;
        this.f1686d = i12 + 1;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m922b() {
        this.f1685c = 0;
        this.f1686d = 0;
        Arrays.fill(this.f1684b, (Object) null);
    }

    /* JADX INFO: renamed from: c */
    public final void m923c() {
        int length = this.f1684b.length;
        if (this.f1686d < length) {
            return;
        }
        int i10 = length * 2;
        long[] jArr = new long[i10];
        V[] vArr = (V[]) new Object[i10];
        int i11 = this.f1685c;
        int i12 = length - i11;
        System.arraycopy(this.f1683a, i11, jArr, 0, i12);
        System.arraycopy(this.f1684b, this.f1685c, vArr, 0, i12);
        int i13 = this.f1685c;
        if (i13 > 0) {
            System.arraycopy(this.f1683a, 0, jArr, i12, i13);
            System.arraycopy(this.f1684b, 0, vArr, i12, this.f1685c);
        }
        this.f1683a = jArr;
        this.f1684b = vArr;
        this.f1685c = 0;
    }

    /* JADX INFO: renamed from: d */
    public final V m924d(long j10, boolean z10) {
        V vM927g = null;
        long j11 = Long.MAX_VALUE;
        while (this.f1686d > 0) {
            long j12 = j10 - this.f1683a[this.f1685c];
            if (j12 < 0 && (z10 || (-j12) >= j11)) {
                break;
            }
            vM927g = m927g();
            j11 = j12;
        }
        return vM927g;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized V m925e() {
        return this.f1686d == 0 ? null : m927g();
    }

    /* JADX INFO: renamed from: f */
    public final synchronized V m926f(long j10) {
        return m924d(j10, true);
    }

    /* JADX INFO: renamed from: g */
    public final V m927g() {
        C1255m.m2211y(this.f1686d > 0);
        V[] vArr = this.f1684b;
        int i10 = this.f1685c;
        V v9 = vArr[i10];
        vArr[i10] = null;
        this.f1685c = (i10 + 1) % vArr.length;
        this.f1686d--;
        return v9;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized int m928h() {
        return this.f1686d;
    }
}
