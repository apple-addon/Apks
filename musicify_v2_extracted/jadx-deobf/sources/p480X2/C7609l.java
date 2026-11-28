package p480X2;

import p195J3.C2533x;

/* JADX INFO: renamed from: X2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7609l extends AbstractC7614q {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f25866d = InterfaceC7616s.a.f25880a;

    /* JADX INFO: renamed from: e */
    public boolean f25867e = true;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f25866d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C7609l c7609l = new C7609l();
        c7609l.f25866d = this.f25866d;
        c7609l.f25877a = this.f25877a;
        c7609l.f25878b = this.f25878b;
        c7609l.f25867e = this.f25867e;
        c7609l.f25879c = this.f25879c;
        return c7609l;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f25866d = interfaceC7616s;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EmittableButton('");
        sb2.append(this.f25877a);
        sb2.append("', enabled=");
        sb2.append(this.f25867e);
        sb2.append(", style=");
        sb2.append(this.f25878b);
        sb2.append(", colors=null modifier=");
        sb2.append(this.f25866d);
        sb2.append(", maxLines=");
        return C2533x.m4043d(sb2, this.f25879c, ')');
    }
}
