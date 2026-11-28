package p291o1;

import O1.b;
import p252m1.C5455l;
import p252m1.C5481z;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface B extends InterfaceC5569j {
    default int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5455l(interfaceC5472u, EnumC5568i0.Min, EnumC5570j0.Width, 1), b.b(0, i10, 7)).g();
    }

    default int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5455l(interfaceC5472u, EnumC5568i0.Min, EnumC5570j0.Height, 1), b.b(i10, 0, 13)).e();
    }

    default int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5455l(interfaceC5472u, EnumC5568i0.Max, EnumC5570j0.Height, 1), b.b(i10, 0, 13)).e();
    }

    InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10);

    default int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return o(new C5481z(l, l.getLayoutDirection()), new C5455l(interfaceC5472u, EnumC5568i0.Max, EnumC5570j0.Width, 1), b.b(0, i10, 7)).g();
    }
}
