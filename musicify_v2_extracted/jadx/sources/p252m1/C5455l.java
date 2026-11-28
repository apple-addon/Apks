package p252m1;

import O1.a;
import p291o1.EnumC5568i0;
import p291o1.EnumC5570j0;

/* JADX INFO: renamed from: m1.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5455l implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC5472u f64988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Enum f64989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Enum f64990d;

    public /* synthetic */ C5455l(InterfaceC5472u interfaceC5472u, Enum r10, Enum r11, int i10) {
        this.f64987a = i10;
        this.f64988b = interfaceC5472u;
        this.f64989c = r10;
        this.f64990d = r11;
    }

    @Override // p252m1.InterfaceC5472u
    public final Object d() {
        switch (this.f64987a) {
            case 0:
                break;
        }
        return this.f64988b.d();
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        switch (this.f64987a) {
            case 0:
                break;
        }
        return this.f64988b.f(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        switch (this.f64987a) {
            case 0:
                break;
        }
        return this.f64988b.o(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        switch (this.f64987a) {
            case 0:
                break;
        }
        return this.f64988b.v(i10);
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        switch (this.f64987a) {
            case 0:
                break;
        }
        return this.f64988b.x(i10);
    }

    @Override // p252m1.Z
    public final y0 z(long j10) {
        switch (this.f64987a) {
            case 0:
                EnumC5478x enumC5478x = EnumC5478x.Width;
                EnumC5478x enumC5478x2 = (EnumC5478x) this.f64990d;
                EnumC5476w enumC5476w = (EnumC5476w) this.f64989c;
                InterfaceC5472u interfaceC5472u = this.f64988b;
                if (enumC5478x2 == enumC5478x) {
                    return new C5459n(enumC5476w == EnumC5476w.Max ? interfaceC5472u.x(a.g(j10)) : interfaceC5472u.v(a.g(j10)), a.c(j10) ? a.g(j10) : 32767, 0);
                }
                return new C5459n(a.d(j10) ? a.h(j10) : 32767, enumC5476w == EnumC5476w.Max ? interfaceC5472u.f(a.h(j10)) : interfaceC5472u.o(a.h(j10)), 0);
            default:
                EnumC5570j0 enumC5570j0 = EnumC5570j0.Width;
                EnumC5570j0 enumC5570j1 = (EnumC5570j0) this.f64990d;
                EnumC5568i0 enumC5568i0 = (EnumC5568i0) this.f64989c;
                InterfaceC5472u interfaceC5472u2 = this.f64988b;
                if (enumC5570j1 == enumC5570j0) {
                    return new C5459n(enumC5568i0 == EnumC5568i0.Max ? interfaceC5472u2.x(a.g(j10)) : interfaceC5472u2.v(a.g(j10)), a.c(j10) ? a.g(j10) : 32767, 1);
                }
                return new C5459n(a.d(j10) ? a.h(j10) : 32767, enumC5568i0 == EnumC5568i0.Max ? interfaceC5472u2.f(a.h(j10)) : interfaceC5472u2.o(a.h(j10)), 1);
        }
    }
}
