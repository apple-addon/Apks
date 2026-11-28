package p558b0;

import p089E1.InterfaceC0942B;

/* JADX INFO: renamed from: b0.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9661a2 implements InterfaceC0942B {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0942B f34996a;

    /* JADX INFO: renamed from: b */
    public final int f34997b;

    /* JADX INFO: renamed from: c */
    public final int f34998c;

    public C9661a2(InterfaceC0942B interfaceC0942B, int i10, int i11) {
        this.f34996a = interfaceC0942B;
        this.f34997b = i10;
        this.f34998c = i11;
    }

    @Override // p089E1.InterfaceC0942B
    /* JADX INFO: renamed from: a */
    public final int mo1644a(int i10) {
        int iMo1644a = this.f34996a.mo1644a(i10);
        if (i10 >= 0 && i10 <= this.f34998c) {
            C9665b2.m14017c(iMo1644a, this.f34997b, i10);
        }
        return iMo1644a;
    }

    @Override // p089E1.InterfaceC0942B
    /* JADX INFO: renamed from: b */
    public final int mo1645b(int i10) {
        int iMo1645b = this.f34996a.mo1645b(i10);
        if (i10 >= 0 && i10 <= this.f34997b) {
            C9665b2.m14016b(iMo1645b, this.f34998c, i10);
        }
        return iMo1645b;
    }
}
