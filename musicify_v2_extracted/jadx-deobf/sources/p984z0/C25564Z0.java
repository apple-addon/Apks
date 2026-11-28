package p984z0;

import kotlin.jvm.internal.C19968J;
import kotlin.jvm.internal.C19981l;
import p108F.C1174A;
import p108F.C1181H;
import p151H0.C1859o;
import p803oi.InterfaceC21237p;
import p806p.AbstractC21289b;

/* JADX INFO: renamed from: z0.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25564Z0<N> implements InterfaceC25571c<N> {

    /* JADX INFO: renamed from: a */
    public final C1174A f87901a = new C1174A();

    /* JADX INFO: renamed from: b */
    public final C1181H<Object> f87902b = new C1181H<>((Object) null);

    /* JADX INFO: renamed from: c */
    public final N f87903c;

    public C25564Z0(N n10) {
        this.f87903c = n10;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: a */
    public final void mo31759a(Object obj, InterfaceC21237p interfaceC21237p) {
        this.f87901a.m1991e(7);
        C1181H<Object> c1181h = this.f87902b;
        c1181h.m2024g(interfaceC21237p);
        c1181h.m2024g(obj);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: b */
    public final N mo28048b() {
        return this.f87903c;
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: c */
    public final void mo10096c(int i10, int i11, int i12) {
        C1174A c1174a = this.f87901a;
        c1174a.m1991e(3);
        c1174a.m1991e(i10);
        c1174a.m1991e(i11);
        c1174a.m1991e(i12);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: d */
    public final void mo10097d(int i10, int i11) {
        C1174A c1174a = this.f87901a;
        c1174a.m1991e(2);
        c1174a.m1991e(i10);
        c1174a.m1991e(i11);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: e */
    public final void mo10098e(int i10, N n10) {
        C1174A c1174a = this.f87901a;
        c1174a.m1991e(6);
        c1174a.m1991e(i10);
        this.f87902b.m2024g(n10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public final void m31760f(AbstractC21289b abstractC21289b, C1859o c1859o) {
        Exception exc;
        int i10;
        C1174A c1174a = this.f87901a;
        int i11 = c1174a.f3647b;
        C1181H c1181h = new C1181H((Object) null);
        abstractC21289b.getClass();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            C1181H<Object> c1181h2 = this.f87902b;
            if (i12 >= i11) {
                if (i13 != c1181h2.f3537b) {
                    C25628v.m31960a("Applier operation size mismatch");
                }
                c1181h2.m2027j();
                c1174a.f3647b = 0;
                abstractC21289b.mo27647g();
                return;
            }
            int i14 = i12 + 1;
            try {
                try {
                    switch (c1174a.m2115b(i12)) {
                        case 0:
                            abstractC21289b.mo28050l();
                            i12 = i14;
                            break;
                        case 1:
                            int i15 = i13 + 1;
                            abstractC21289b.mo28049j(c1181h2.m2061b(i13));
                            i13 = i15;
                            i12 = i14;
                            break;
                        case 2:
                            int i16 = i12 + 2;
                            i12 += 3;
                            abstractC21289b.mo10097d(c1174a.m2115b(i14), c1174a.m2115b(i16));
                            break;
                        case 3:
                            int i17 = i12 + 2;
                            try {
                                int i18 = i12 + 3;
                                try {
                                    i12 += 4;
                                    abstractC21289b.mo10096c(c1174a.m2115b(i14), c1174a.m2115b(i17), c1174a.m2115b(i18));
                                } catch (Exception e10) {
                                    exc = e10;
                                    i12 = i18;
                                }
                            } catch (Exception e11) {
                                exc = e11;
                                i12 = i17;
                            }
                            break;
                        case 4:
                            abstractC21289b.clear();
                            i12 = i14;
                            break;
                        case 5:
                            i12 += 2;
                            i10 = i13 + 1;
                            abstractC21289b.mo10099i(c1174a.m2115b(i14), c1181h2.m2061b(i13));
                            i13 = i10;
                            break;
                        case 6:
                            i12 += 2;
                            try {
                                i10 = i13 + 1;
                                abstractC21289b.mo10098e(c1174a.m2115b(i14), c1181h2.m2061b(i13));
                                i13 = i10;
                            } catch (Exception e12) {
                                exc = e12;
                            }
                            break;
                        case 7:
                            int i19 = i13 + 1;
                            Object objM2061b = c1181h2.m2061b(i13);
                            C19981l.m26523e(objM2061b, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            C19968J.m26506d(2, objM2061b);
                            i13 += 2;
                            abstractC21289b.mo31759a(c1181h2.m2061b(i19), (InterfaceC21237p) objM2061b);
                            i12 = i14;
                            break;
                        case 8:
                            Object obj = abstractC21289b.f69155c;
                            if (obj instanceof InterfaceC25592j) {
                                InterfaceC25592j interfaceC25592j = (InterfaceC25592j) obj;
                                if (c1859o.f6004f.m411s(interfaceC25592j)) {
                                    interfaceC25592j.mo7158e();
                                }
                            }
                            c1181h.m2024g(obj);
                            abstractC21289b.mo27648k();
                            i12 = i14;
                            break;
                        default:
                            i12 = i14;
                            break;
                    }
                } catch (Exception e13) {
                    exc = e13;
                    i12 = i14;
                }
            } catch (Throwable th2) {
                abstractC21289b.mo27647g();
                throw th2;
            }
            exc = e12;
            throw new C25598l(c1181h2, c1181h, c1174a, i12 - 1, exc);
        }
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: i */
    public final void mo10099i(int i10, N n10) {
        C1174A c1174a = this.f87901a;
        c1174a.m1991e(5);
        c1174a.m1991e(i10);
        this.f87902b.m2024g(n10);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: j */
    public final void mo28049j(N n10) {
        this.f87901a.m1991e(1);
        this.f87902b.m2024g(n10);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: k */
    public final void mo27648k() {
        this.f87901a.m1991e(8);
    }

    @Override // p984z0.InterfaceC25571c
    /* JADX INFO: renamed from: l */
    public final void mo28050l() {
        this.f87901a.m1991e(0);
    }
}
