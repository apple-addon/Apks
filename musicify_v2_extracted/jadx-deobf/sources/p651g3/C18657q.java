package p651g3;

import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: g3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18657q implements InterfaceC7608k {

    /* JADX INFO: renamed from: a */
    public InterfaceC7616s f60135a = InterfaceC7616s.a.f25880a;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f60135a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C18657q c18657q = new C18657q();
        c18657q.f60135a = this.f60135a;
        return c18657q;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f60135a = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableSpacer(modifier=" + this.f60135a + ')';
    }
}
