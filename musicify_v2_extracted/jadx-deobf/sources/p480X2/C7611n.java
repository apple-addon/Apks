package p480X2;

import p651g3.C18653m;

/* JADX INFO: renamed from: X2.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7611n implements InterfaceC7608k {

    /* JADX INFO: renamed from: b */
    public InterfaceC7594E f25869b;

    /* JADX INFO: renamed from: c */
    public InterfaceC7604g f25870c;

    /* JADX INFO: renamed from: d */
    public Float f25871d;

    /* JADX INFO: renamed from: a */
    public InterfaceC7616s f25868a = InterfaceC7616s.a.f25880a;

    /* JADX INFO: renamed from: e */
    public int f25872e = 1;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f25868a;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C7611n c7611n = new C7611n();
        c7611n.f25868a = this.f25868a;
        c7611n.f25869b = this.f25869b;
        c7611n.f25870c = this.f25870c;
        c7611n.f25871d = this.f25871d;
        c7611n.f25872e = this.f25872e;
        return c7611n;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f25868a = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableImage(modifier=" + this.f25868a + ", provider=" + this.f25869b + ", colorFilterParams=" + this.f25870c + ", alpha=" + this.f25871d + ", contentScale=" + ((Object) C18653m.m24784a(this.f25872e)) + ')';
    }
}
