package p757m1;

import p294O0.InterfaceC4280i;
import p295O1.C4288b;
import p786o1.AbstractC20970L;

/* JADX INFO: renamed from: m1.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20482M extends InterfaceC4280i.b {
    /* JADX INFO: renamed from: h */
    default int m27025h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo10391o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20518f0(interfaceC20547u, EnumC20522h0.Min, EnumC20524i0.Width), C4288b.m6460b(0, i10, 7)).mo8764g();
    }

    /* JADX INFO: renamed from: k */
    default int m27026k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo10391o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20518f0(interfaceC20547u, EnumC20522h0.Min, EnumC20524i0.Height), C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: n */
    default int m27027n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo10391o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20518f0(interfaceC20547u, EnumC20522h0.Max, EnumC20524i0.Height), C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: o */
    InterfaceC20510b0 mo10391o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10);

    /* JADX INFO: renamed from: s */
    default int m27028s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo10391o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20518f0(interfaceC20547u, EnumC20522h0.Max, EnumC20524i0.Width), C4288b.m6460b(0, i10, 7)).mo8764g();
    }
}
