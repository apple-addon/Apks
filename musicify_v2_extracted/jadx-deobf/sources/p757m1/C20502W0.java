package p757m1;

import p108F.C1175B;

/* JADX INFO: renamed from: m1.W0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20502W0 {

    /* JADX INFO: renamed from: a */
    public static final C1175B f66586a;

    /* JADX INFO: renamed from: b */
    public static final InterfaceC20498U0[] f66587b;

    static {
        C1175B c1175b = new C1175B(8);
        InterfaceC20498U0.f66568a.getClass();
        C20500V0 c20500v0 = InterfaceC20498U0.a.f66575g;
        c1175b.m2002i(1, c20500v0);
        C20500V0 c20500v1 = InterfaceC20498U0.a.f66574f;
        c1175b.m2002i(2, c20500v1);
        C20500V0 c20500v2 = InterfaceC20498U0.a.f66570b;
        c1175b.m2002i(4, c20500v2);
        C20500V0 c20500v3 = InterfaceC20498U0.a.f66572d;
        c1175b.m2002i(8, c20500v3);
        C20500V0 c20500v4 = InterfaceC20498U0.a.f66576h;
        c1175b.m2002i(16, c20500v4);
        C20500V0 c20500v5 = InterfaceC20498U0.a.f66573e;
        c1175b.m2002i(32, c20500v5);
        C20500V0 c20500v6 = InterfaceC20498U0.a.f66577i;
        c1175b.m2002i(64, c20500v6);
        C20500V0 c20500v7 = InterfaceC20498U0.a.f66571c;
        c1175b.m2002i(128, c20500v7);
        f66586a = c1175b;
        f66587b = new InterfaceC20498U0[]{c20500v0, c20500v1, c20500v2, c20500v6, c20500v4, c20500v5, c20500v3, InterfaceC20498U0.a.f66578j, c20500v7};
    }

    /* JADX INFO: renamed from: a */
    public static final void m27054a(InterfaceC20473H0 interfaceC20473H0, InterfaceC20459A0 interfaceC20459A0, long j10, int i10, int i11) {
        if (C20489P0.m27050a(j10, -1L)) {
            return;
        }
        interfaceC20473H0.mo27018C0(interfaceC20459A0.mo27005a(), (int) ((j10 >>> 48) & 65535));
        interfaceC20473H0.mo27018C0(interfaceC20459A0.mo27006b(), (int) ((j10 >>> 32) & 65535));
        interfaceC20473H0.mo27018C0(interfaceC20459A0.mo27008d(), i10 - ((int) ((j10 >>> 16) & 65535)));
        interfaceC20473H0.mo27018C0(interfaceC20459A0.mo27007c(), i11 - ((int) (j10 & 65535)));
    }
}
