package p377S;

import ni.InterfaceC20884b;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4288b;
import p808p1.C21390G0;

/* JADX INFO: renamed from: S.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC20884b
public final class C5540J0 {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m8136a(InterfaceC4280i interfaceC4280i, float f10, boolean z10) {
        return interfaceC4280i.mo6436d1(new C5587f(f10, z10, C21390G0.f69483a));
    }

    /* JADX INFO: renamed from: b */
    public static long m8137b(long j10, EnumC5639w0 enumC5639w0) {
        EnumC5639w0 enumC5639w1 = EnumC5639w0.Horizontal;
        return C4288b.m6459a(enumC5639w0 == enumC5639w1 ? C4287a.m6455j(j10) : C4287a.m6454i(j10), enumC5639w0 == enumC5639w1 ? C4287a.m6453h(j10) : C4287a.m6452g(j10), enumC5639w0 == enumC5639w1 ? C4287a.m6454i(j10) : C4287a.m6455j(j10), enumC5639w0 == enumC5639w1 ? C4287a.m6452g(j10) : C4287a.m6453h(j10));
    }

    /* JADX INFO: renamed from: c */
    public static long m8138c(int i10, long j10) {
        return C4288b.m6459a(0, C4287a.m6453h(j10), (i10 & 4) != 0 ? C4287a.m6454i(j10) : 0, C4287a.m6452g(j10));
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m8139d(int i10, int i11, long j10) {
        int iM6455j = C4287a.m6455j(j10);
        if (i10 > C4287a.m6453h(j10) || iM6455j > i10) {
            return false;
        }
        return i11 <= C4287a.m6452g(j10) && C4287a.m6454i(j10) <= i11;
    }

    /* JADX INFO: renamed from: e */
    public static final long m8140e(long j10, EnumC5639w0 enumC5639w0) {
        return enumC5639w0 == EnumC5639w0.Horizontal ? C4288b.m6459a(C4287a.m6455j(j10), C4287a.m6453h(j10), C4287a.m6454i(j10), C4287a.m6452g(j10)) : C4288b.m6459a(C4287a.m6454i(j10), C4287a.m6452g(j10), C4287a.m6455j(j10), C4287a.m6453h(j10));
    }
}
