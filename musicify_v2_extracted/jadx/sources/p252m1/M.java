package p252m1;

import O0.i;
import O1.b;
import p291o1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface M extends i.b {
    default int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5444f0(interfaceC5472u, EnumC5448h0.Min, EnumC5450i0.Width), b.b(0, i10, 7)).g();
    }

    default int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5444f0(interfaceC5472u, EnumC5448h0.Min, EnumC5450i0.Height), b.b(i10, 0, 13)).e();
    }

    default int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5444f0(interfaceC5472u, EnumC5448h0.Max, EnumC5450i0.Height), b.b(i10, 0, 13)).e();
    }

    InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10);

    default int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5444f0(interfaceC5472u, EnumC5448h0.Max, EnumC5450i0.Width), b.b(0, i10, 7)).g();
    }
}
