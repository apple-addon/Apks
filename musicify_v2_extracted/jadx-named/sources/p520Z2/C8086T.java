package p520Z2;

import p195J3.C2533x;
import p480X2.AbstractC7610m;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8086T extends AbstractC7610m {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f28075d;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28075d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8086T c8086t = new C8086T();
        c8086t.f28075d = InterfaceC7616s.a.f25880a;
        c8086t.f28075d = this.f28075d;
        c8086t.f25877a = this.f25877a;
        c8086t.f25878b = this.f25878b;
        c8086t.f25879c = this.f25879c;
        return c8086t;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28075d = interfaceC7616s;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableSwitch(");
        sb2.append(this.f25877a);
        sb2.append(", modifier=");
        sb2.append(this.f28075d);
        sb2.append(", checked=false, style=");
        sb2.append(this.f25878b);
        sb2.append(", colors=null, maxLines=");
        return C2533x.m4043d(sb2, this.f25879c, ')');
    }
}
