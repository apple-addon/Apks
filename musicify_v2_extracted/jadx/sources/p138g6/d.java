package p138g6;

import p276n6.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f58637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f58638b;

    public d(g gVar, h hVar) {
        this.f58637a = gVar;
        this.f58638b = hVar;
    }

    @Override // p138g6.b
    public final void a(int i10) {
        this.f58637a.a(i10);
        this.f58638b.a(i10);
    }

    @Override // p138g6.b
    public final b.C0694b b(b.a aVar) {
        b.C0694b c0694bB = this.f58637a.b(aVar);
        return c0694bB == null ? this.f58638b.b(aVar) : c0694bB;
    }

    @Override // p138g6.b
    public final void c(b.a aVar, b.C0694b c0694b) {
        this.f58637a.c(new b.a(aVar.f58631a, b.b(aVar.f58632b)), c0694b.f58633a, b.b(c0694b.f58634b));
    }
}
