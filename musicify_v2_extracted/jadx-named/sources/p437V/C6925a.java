package p437V;

import bi.C10083v;
import p022B0.C0212c;
import p293O.EnumC4150D0;
import p457W.C7325f0;

/* JADX INFO: renamed from: V.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6925a {

    /* JADX INFO: renamed from: c */
    public boolean f23405c;

    /* JADX INFO: renamed from: e */
    public float f23407e;

    /* JADX INFO: renamed from: a */
    public int f23403a = -1;

    /* JADX INFO: renamed from: b */
    public final C0212c<C7325f0.b> f23404b = new C0212c<>(0, new C7325f0.b[16]);

    /* JADX INFO: renamed from: d */
    public int f23406d = -1;

    /* JADX INFO: renamed from: a */
    public static int m9320a(InterfaceC6904E interfaceC6904E, boolean z10) {
        return z10 ? ((InterfaceC6942n) C10083v.m14456l0(interfaceC6904E.mo9285h())).getIndex() + 1 : ((InterfaceC6942n) C10083v.m14446b0(interfaceC6904E.mo9285h())).getIndex() - 1;
    }

    /* JADX INFO: renamed from: b */
    public static int m9321b(InterfaceC6904E interfaceC6904E, boolean z10) {
        if (z10) {
            InterfaceC6942n interfaceC6942n = (InterfaceC6942n) C10083v.m14456l0(interfaceC6904E.mo9285h());
            return (interfaceC6904E.mo9280a() == EnumC4150D0.Vertical ? interfaceC6942n.mo9293f() : interfaceC6942n.mo9294h()) + 1;
        }
        InterfaceC6942n interfaceC6942n2 = (InterfaceC6942n) C10083v.m14446b0(interfaceC6904E.mo9285h());
        return (interfaceC6904E.mo9280a() == EnumC4150D0.Vertical ? interfaceC6942n2.mo9293f() : interfaceC6942n2.mo9294h()) - 1;
    }
}
