package p252m1;

import O1.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J0 extends y0.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f64839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f64841e;

    public J0(int i10, n nVar, float f10, float f11) {
        this.f64838b = i10;
        this.f64839c = nVar;
        this.f64840d = f10;
        this.f64841e = f11;
    }

    @Override // m1.y0.a
    public final n f() {
        return this.f64839c;
    }

    @Override // m1.y0.a
    public final int g() {
        return this.f64838b;
    }

    @Override // m1.y0.a, O1.c
    public final float getDensity() {
        return this.f64840d;
    }

    @Override // m1.y0.a, O1.c
    public final float y1() {
        return this.f64841e;
    }
}
