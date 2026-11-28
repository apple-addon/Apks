package p378S0;

import p108F.C1181H;
import p108F.C1190Q;
import p438V0.InterfaceC6963I;
import p498Y0.C7880e;
import p540a1.InterfaceC8376k;
import p741l1.C20115a;

/* JADX INFO: renamed from: S0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5670t implements InterfaceC6963I {

    /* JADX INFO: renamed from: a */
    public C1181H<C7880e> f19195a;

    /* JADX INFO: renamed from: b */
    public InterfaceC6963I f19196b;

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: a */
    public final void mo8264a(C7880e c7880e) {
        InterfaceC6963I interfaceC6963I = this.f19196b;
        if (interfaceC6963I != null) {
            interfaceC6963I.mo8264a(c7880e);
        }
    }

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: b */
    public final InterfaceC8376k mo8265b() {
        InterfaceC6963I interfaceC6963I = this.f19196b;
        if (interfaceC6963I == null) {
            C20115a.m26657b("GraphicsContext not provided");
        }
        return interfaceC6963I.mo8265b();
    }

    @Override // p438V0.InterfaceC6963I
    /* JADX INFO: renamed from: c */
    public final C7880e mo8266c() {
        InterfaceC6963I interfaceC6963I = this.f19196b;
        if (interfaceC6963I == null) {
            C20115a.m26657b("GraphicsContext not provided");
        }
        C7880e c7880eMo8266c = interfaceC6963I.mo8266c();
        C1181H<C7880e> c1181h = this.f19195a;
        if (c1181h != null) {
            c1181h.m2024g(c7880eMo8266c);
            return c7880eMo8266c;
        }
        Object[] objArr = C1190Q.f3539a;
        C1181H<C7880e> c1181h2 = new C1181H<>(1);
        c1181h2.m2024g(c7880eMo8266c);
        this.f19195a = c1181h2;
        return c7880eMo8266c;
    }

    /* JADX INFO: renamed from: d */
    public final void m8267d() {
        C1181H<C7880e> c1181h = this.f19195a;
        if (c1181h != null) {
            Object[] objArr = c1181h.f3536a;
            int i10 = c1181h.f3537b;
            for (int i11 = 0; i11 < i10; i11++) {
                mo8264a((C7880e) objArr[i11]);
            }
            c1181h.m2027j();
        }
    }
}
