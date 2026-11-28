package p654g6;

import p775n6.C20753b;

/* JADX INFO: renamed from: g6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18678d implements InterfaceC18676b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18681g f60192a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18682h f60193b;

    public C18678d(InterfaceC18681g interfaceC18681g, InterfaceC18682h interfaceC18682h) {
        this.f60192a = interfaceC18681g;
        this.f60193b = interfaceC18682h;
    }

    @Override // p654g6.InterfaceC18676b
    /* JADX INFO: renamed from: a */
    public final void mo24803a(int i10) {
        this.f60192a.mo24800a(i10);
        this.f60193b.mo24809a(i10);
    }

    @Override // p654g6.InterfaceC18676b
    /* JADX INFO: renamed from: b */
    public final InterfaceC18676b.b mo24804b(InterfaceC18676b.a aVar) {
        InterfaceC18676b.b bVarMo24801b = this.f60192a.mo24801b(aVar);
        return bVarMo24801b == null ? this.f60193b.mo24810b(aVar) : bVarMo24801b;
    }

    @Override // p654g6.InterfaceC18676b
    /* JADX INFO: renamed from: c */
    public final void mo24805c(InterfaceC18676b.a aVar, InterfaceC18676b.b bVar) {
        this.f60192a.mo24802c(new InterfaceC18676b.a(aVar.f60186a, C20753b.m27345b(aVar.f60187b)), bVar.f60188a, C20753b.m27345b(bVar.f60189b));
    }
}
