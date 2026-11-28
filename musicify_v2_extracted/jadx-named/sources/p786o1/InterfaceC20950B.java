package p786o1;

import p295O1.C4288b;
import p757m1.C20529l;
import p757m1.C20557z;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;

/* JADX INFO: renamed from: o1.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20950B extends InterfaceC21006j {
    /* JADX INFO: renamed from: h */
    default int mo3007h(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo2988o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20529l(interfaceC20547u, EnumC21005i0.Min, EnumC21007j0.Width, 1), C4288b.m6460b(0, i10, 7)).mo8764g();
    }

    /* JADX INFO: renamed from: k */
    default int mo3008k(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo2988o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20529l(interfaceC20547u, EnumC21005i0.Min, EnumC21007j0.Height, 1), C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: n */
    default int mo3009n(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo2988o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20529l(interfaceC20547u, EnumC21005i0.Max, EnumC21007j0.Height, 1), C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: o */
    InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10);

    /* JADX INFO: renamed from: s */
    default int mo3010s(AbstractC20970L abstractC20970L, InterfaceC20547u interfaceC20547u, int i10) {
        return mo2988o(new C20557z(abstractC20970L, abstractC20970L.getLayoutDirection()), new C20529l(interfaceC20547u, EnumC21005i0.Max, EnumC21007j0.Width, 1), C4288b.m6460b(0, i10, 7)).mo8764g();
    }
}
