package p252m1;

import p042bi.n;

/* JADX INFO: renamed from: m1.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5468s implements A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A0[] f64996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T0 f64997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f64998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T0 f64999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f65000e;

    public C5468s(A0[] a0Arr) {
        this.f64996a = a0Arr;
        int length = a0Arr.length;
        T0[] t0Arr = new T0[length];
        for (int i10 = 0; i10 < length; i10++) {
            t0Arr[i10] = this.f64996a[i10].a();
        }
        this.f64997b = new T0(new R0(t0Arr));
        int length2 = this.f64996a.length;
        r[] rVarArr = new r[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            rVarArr[i11] = this.f64996a[i11].b();
        }
        this.f64998c = new r(new C5463p(rVarArr));
        int length3 = this.f64996a.length;
        T0[] t0Arr2 = new T0[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            t0Arr2[i12] = this.f64996a[i12].d();
        }
        this.f64999d = new T0(new S0(t0Arr2));
        int length4 = this.f64996a.length;
        r[] rVarArr2 = new r[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            rVarArr2[i13] = this.f64996a[i13].c();
        }
        this.f65000e = new r(new C5465q(rVarArr2));
    }

    @Override // p252m1.A0
    public final T0 a() {
        return this.f64997b;
    }

    @Override // p252m1.A0
    public final r b() {
        return this.f64998c;
    }

    @Override // p252m1.A0
    public final r c() {
        return this.f65000e;
    }

    @Override // p252m1.A0
    public final T0 d() {
        return this.f64999d;
    }

    public final String toString() {
        return n.b0(this.f64996a, null, "innermostOf(", ")", null, 57);
    }
}
