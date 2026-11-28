package p506z0;

import F.A;
import F.H;
import H0.o;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.l;
import p308oi.p;
import p310p.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0<N> implements InterfaceC6959c<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f85992a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H<Object> f85993b = new H<>((Object) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f85994c;

    public Z0(N n10) {
        this.f85994c = n10;
    }

    @Override // p506z0.InterfaceC6959c
    public final void a(Object obj, p pVar) {
        this.f85992a.e(7);
        H<Object> h3 = this.f85993b;
        h3.g(pVar);
        h3.g(obj);
    }

    @Override // p506z0.InterfaceC6959c
    public final N b() {
        return this.f85994c;
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int i10, int i11, int i12) {
        A a10 = this.f85992a;
        a10.e(3);
        a10.e(i10);
        a10.e(i11);
        a10.e(i12);
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int i10, int i11) {
        A a10 = this.f85992a;
        a10.e(2);
        a10.e(i10);
        a10.e(i11);
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int i10, N n10) {
        A a10 = this.f85992a;
        a10.e(6);
        a10.e(i10);
        this.f85993b.g(n10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(b bVar, o oVar) {
        Exception exc;
        int i10;
        A a10 = this.f85992a;
        int i11 = a10.f3637b;
        H h3 = new H((Object) null);
        bVar.getClass();
        int i12 = 0;
        int i13 = 0;
        while (true) {
            H<Object> h10 = this.f85993b;
            if (i12 >= i11) {
                if (i13 != h10.f3527b) {
                    C7003v.a("Applier operation size mismatch");
                }
                h10.j();
                a10.f3637b = 0;
                bVar.g();
                return;
            }
            int i14 = i12 + 1;
            try {
                try {
                    switch (a10.b(i12)) {
                        case 0:
                            bVar.l();
                            i12 = i14;
                            break;
                        case 1:
                            int i15 = i13 + 1;
                            bVar.j(h10.b(i13));
                            i13 = i15;
                            i12 = i14;
                            break;
                        case 2:
                            int i16 = i12 + 2;
                            i12 += 3;
                            bVar.d(a10.b(i14), a10.b(i16));
                            break;
                        case 3:
                            int i17 = i12 + 2;
                            try {
                                int i18 = i12 + 3;
                                try {
                                    i12 += 4;
                                    bVar.c(a10.b(i14), a10.b(i17), a10.b(i18));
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
                            bVar.clear();
                            i12 = i14;
                            break;
                        case 5:
                            i12 += 2;
                            i10 = i13 + 1;
                            bVar.i(a10.b(i14), h10.b(i13));
                            i13 = i10;
                            break;
                        case 6:
                            i12 += 2;
                            try {
                                i10 = i13 + 1;
                                bVar.e(a10.b(i14), h10.b(i13));
                                i13 = i10;
                            } catch (Exception e12) {
                                exc = e12;
                            }
                            break;
                        case 7:
                            int i19 = i13 + 1;
                            Object objB = h10.b(i13);
                            l.e(objB, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            J.d(2, objB);
                            i13 += 2;
                            bVar.a(h10.b(i19), (p) objB);
                            i12 = i14;
                            break;
                        case 8:
                            Object obj = bVar.f67475c;
                            if (obj instanceof InterfaceC6980j) {
                                InterfaceC6980j interfaceC6980j = (InterfaceC6980j) obj;
                                if (oVar.f5958f.s(interfaceC6980j)) {
                                    interfaceC6980j.e();
                                }
                            }
                            h3.g(obj);
                            bVar.k();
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
                bVar.g();
                throw th2;
            }
            exc = e12;
            throw new C6984l(h10, h3, a10, i12 - 1, exc);
        }
    }

    @Override // p506z0.InterfaceC6959c
    public final void i(int i10, N n10) {
        A a10 = this.f85992a;
        a10.e(5);
        a10.e(i10);
        this.f85993b.g(n10);
    }

    @Override // p506z0.InterfaceC6959c
    public final void j(N n10) {
        this.f85992a.e(1);
        this.f85993b.g(n10);
    }

    @Override // p506z0.InterfaceC6959c
    public final void k() {
        this.f85992a.e(8);
    }

    @Override // p506z0.InterfaceC6959c
    public final void l() {
        this.f85992a.e(0);
    }
}
