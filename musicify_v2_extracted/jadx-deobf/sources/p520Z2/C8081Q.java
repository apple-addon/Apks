package p520Z2;

import p138G8.C1592m;
import p480X2.AbstractC7610m;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8081Q extends AbstractC7610m {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f28068d;

    /* JADX INFO: renamed from: e */
    public boolean f28069e;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28068d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8081Q c8081q = new C8081Q();
        c8081q.f28068d = InterfaceC7616s.a.f25880a;
        c8081q.f28069e = true;
        c8081q.f28068d = this.f28068d;
        c8081q.f28069e = this.f28069e;
        c8081q.f25877a = this.f25877a;
        c8081q.f25878b = this.f25878b;
        c8081q.f25879c = this.f25879c;
        return c8081q;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28068d = interfaceC7616s;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableRadioButton(");
        sb2.append(this.f25877a);
        sb2.append(", modifier=");
        sb2.append(this.f28068d);
        sb2.append(", checked=false, enabled=");
        sb2.append(this.f28069e);
        sb2.append(", text=");
        sb2.append(this.f25877a);
        sb2.append(", style=");
        sb2.append(this.f25878b);
        sb2.append(", colors=null, maxLines=");
        return C1592m.m2677b(this.f25879c, ", )", sb2);
    }
}
