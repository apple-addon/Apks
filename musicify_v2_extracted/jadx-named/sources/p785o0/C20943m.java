package p785o0;

import p757m1.InterfaceC20458A;
import p786o1.AbstractC20995d0;
import p985z1.C25659Q;

/* JADX INFO: renamed from: o0.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20943m {

    /* JADX INFO: renamed from: c */
    public static final C20943m f68053c = new C20943m(null, null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC20458A f68054a;

    /* JADX INFO: renamed from: b */
    public final C25659Q f68055b;

    public C20943m(InterfaceC20458A interfaceC20458A, C25659Q c25659q) {
        this.f68054a = interfaceC20458A;
        this.f68055b = c25659q;
    }

    /* JADX INFO: renamed from: a */
    public static C20943m m27534a(C20943m c20943m, AbstractC20995d0 abstractC20995d0, C25659Q c25659q, int i10) {
        InterfaceC20458A interfaceC20458A = abstractC20995d0;
        if ((i10 & 1) != 0) {
            interfaceC20458A = c20943m.f68054a;
        }
        if ((i10 & 2) != 0) {
            c25659q = c20943m.f68055b;
        }
        return new C20943m(interfaceC20458A, c25659q);
    }
}
