package p743l3;

import p195J3.C2533x;
import p480X2.AbstractC7614q;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: l3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20120a extends AbstractC7614q {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f65031d = InterfaceC7616s.a.f25880a;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f65031d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C20120a c20120a = new C20120a();
        c20120a.f65031d = this.f65031d;
        c20120a.f25877a = this.f25877a;
        c20120a.f25878b = this.f25878b;
        c20120a.f25879c = this.f25879c;
        return c20120a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f65031d = interfaceC7616s;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableText(");
        sb2.append(this.f25877a);
        sb2.append(", style=");
        sb2.append(this.f25878b);
        sb2.append(", modifier=");
        sb2.append(this.f65031d);
        sb2.append(", maxLines=");
        return C2533x.m4043d(sb2, this.f25879c, ')');
    }
}
