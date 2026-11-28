package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class J0 {
    public static final O0.i a(O0.i iVar, float f10, boolean z10) {
        return iVar.d1(new C2060f(f10, z10, p312p1.G0.f67799a));
    }

    public static long b(long j10, EnumC2098w0 enumC2098w0) {
        EnumC2098w0 enumC2098w1 = EnumC2098w0.Horizontal;
        return O1.b.a(enumC2098w0 == enumC2098w1 ? O1.a.j(j10) : O1.a.i(j10), enumC2098w0 == enumC2098w1 ? O1.a.h(j10) : O1.a.g(j10), enumC2098w0 == enumC2098w1 ? O1.a.i(j10) : O1.a.j(j10), enumC2098w0 == enumC2098w1 ? O1.a.g(j10) : O1.a.h(j10));
    }

    public static long c(int i10, long j10) {
        return O1.b.a(0, O1.a.h(j10), (i10 & 4) != 0 ? O1.a.i(j10) : 0, O1.a.g(j10));
    }

    public static final boolean d(int i10, int i11, long j10) {
        int iJ = O1.a.j(j10);
        if (i10 > O1.a.h(j10) || iJ > i10) {
            return false;
        }
        return i11 <= O1.a.g(j10) && O1.a.i(j10) <= i11;
    }

    public static final long e(long j10, EnumC2098w0 enumC2098w0) {
        return enumC2098w0 == EnumC2098w0.Horizontal ? O1.b.a(O1.a.j(j10), O1.a.h(j10), O1.a.i(j10), O1.a.g(j10)) : O1.b.a(O1.a.i(j10), O1.a.g(j10), O1.a.j(j10), O1.a.h(j10));
    }
}
