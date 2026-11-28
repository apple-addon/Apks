package p446w0;

import S.T0;
import V0.C2558y;
import p486y0.C6887g;
import p486y0.C6888h;
import p486y0.EnumC6893m;
import p486y0.S;
import p486y0.r;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f78010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0 f78011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f78012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f78013d;

    static {
        float f10 = C6887g.f84543a;
        float f11 = C6887g.f84544b;
        float f12 = 16;
        float f13 = C6888h.f84545a;
        float f14 = 8;
        f78010a = new T0(f10, f14, f11, f14);
        new T0(f12, f14, f11, f14);
        float f15 = 12;
        f78011b = new T0(f15, f14, f15, f14);
        new T0(f15, f14, f12, f14);
        f78012c = 58;
        f78013d = C6888h.f84545a;
    }

    public static B a(long j10, long j11, long j12, long j13, InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 2) != 0) {
            j11 = C2558y.f23311i;
        }
        return c((C6464o0) interfaceC6988n.y(C6478q0.f79637a)).a(j10, j11, (i10 & 4) != 0 ? C2558y.f23311i : j12, (i10 & 8) != 0 ? C2558y.f23311i : j13);
    }

    public static F b(float f10, int i10) {
        if ((i10 & 1) != 0) {
            f10 = r.f84684b;
        }
        return new F(f10, r.f84693k, r.f84690h, r.f84691i, r.f84686d);
    }

    public static B c(C6464o0 c6464o0) {
        B b10 = c6464o0.f79507W;
        if (b10 != null) {
            return b10;
        }
        B b11 = new B(C6478q0.d(c6464o0, r.f84683a), C6478q0.d(c6464o0, r.f84692j), C2558y.b(C6478q0.d(c6464o0, r.f84685c), r.f84687e), C2558y.b(C6478q0.d(c6464o0, r.f84688f), r.f84689g));
        c6464o0.f79507W = b11;
        return b11;
    }

    public static B d(C6464o0 c6464o0) {
        B b10 = c6464o0.f79510Z;
        if (b10 != null) {
            return b10;
        }
        long j10 = C2558y.f23310h;
        B b11 = new B(j10, C6478q0.d(c6464o0, EnumC6893m.Primary), j10, C2558y.b(C6478q0.d(c6464o0, S.f84347a), S.f84348b));
        c6464o0.f79510Z = b11;
        return b11;
    }
}
