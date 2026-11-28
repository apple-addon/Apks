package p252m1;

import O1.a;

/* JADX INFO: renamed from: m1.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5444f0 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC5472u f64971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EnumC5448h0 f64972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC5450i0 f64973c;

    public C5444f0(InterfaceC5472u interfaceC5472u, EnumC5448h0 enumC5448h0, EnumC5450i0 enumC5450i0) {
        this.f64971a = interfaceC5472u;
        this.f64972b = enumC5448h0;
        this.f64973c = enumC5450i0;
    }

    @Override // p252m1.InterfaceC5472u
    public final Object d() {
        return this.f64971a.d();
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        return this.f64971a.f(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        return this.f64971a.o(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        return this.f64971a.v(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        return this.f64971a.x(i10);
    }

    @Override // p252m1.Z
    public final y0 z(long j10) {
        EnumC5450i0 enumC5450i0 = EnumC5450i0.Width;
        EnumC5450i0 enumC5450i1 = this.f64973c;
        EnumC5448h0 enumC5448h0 = this.f64972b;
        InterfaceC5472u interfaceC5472u = this.f64971a;
        if (enumC5450i1 == enumC5450i0) {
            return new C5446g0(enumC5448h0 == EnumC5448h0.Max ? interfaceC5472u.x(a.g(j10)) : interfaceC5472u.v(a.g(j10)), a.c(j10) ? a.g(j10) : 32767);
        }
        return new C5446g0(a.d(j10) ? a.h(j10) : 32767, enumC5448h0 == EnumC5448h0.Max ? interfaceC5472u.f(a.h(j10)) : interfaceC5472u.o(a.h(j10)));
    }
}
