package p757m1;

import bi.C10075n;

/* JADX INFO: renamed from: m1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20543s implements InterfaceC20459A0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20459A0[] f66647a;

    /* JADX INFO: renamed from: b */
    public final C20496T0 f66648b;

    /* JADX INFO: renamed from: c */
    public final C20541r f66649c;

    /* JADX INFO: renamed from: d */
    public final C20496T0 f66650d;

    /* JADX INFO: renamed from: e */
    public final C20541r f66651e;

    public C20543s(InterfaceC20459A0[] interfaceC20459A0Arr) {
        this.f66647a = interfaceC20459A0Arr;
        int length = interfaceC20459A0Arr.length;
        C20496T0[] c20496t0Arr = new C20496T0[length];
        for (int i10 = 0; i10 < length; i10++) {
            c20496t0Arr[i10] = this.f66647a[i10].mo27005a();
        }
        this.f66648b = new C20496T0(new C20492R0(c20496t0Arr));
        int length2 = this.f66647a.length;
        C20541r[] c20541rArr = new C20541r[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            c20541rArr[i11] = this.f66647a[i11].mo27006b();
        }
        this.f66649c = new C20541r(new C20537p(c20541rArr));
        int length3 = this.f66647a.length;
        C20496T0[] c20496t0Arr2 = new C20496T0[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            c20496t0Arr2[i12] = this.f66647a[i12].mo27008d();
        }
        this.f66650d = new C20496T0(new C20494S0(c20496t0Arr2));
        int length4 = this.f66647a.length;
        C20541r[] c20541rArr2 = new C20541r[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            c20541rArr2[i13] = this.f66647a[i13].mo27007c();
        }
        this.f66651e = new C20541r(new C20539q(c20541rArr2));
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: a */
    public final C20496T0 mo27005a() {
        return this.f66648b;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: b */
    public final C20541r mo27006b() {
        return this.f66649c;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: c */
    public final C20541r mo27007c() {
        return this.f66651e;
    }

    @Override // p757m1.InterfaceC20459A0
    /* JADX INFO: renamed from: d */
    public final C20496T0 mo27008d() {
        return this.f66650d;
    }

    public final String toString() {
        return C10075n.m14368b0(this.f66647a, null, "innermostOf(", ")", null, 57);
    }
}
