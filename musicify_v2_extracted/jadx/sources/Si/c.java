package Si;

import Ei.InterfaceC1075h;
import Ei.g0;
import Ui.j;
import p426uj.Y;
import p426uj.c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f20661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f20662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f20663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Y f20664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j f20665e;

    public c(d dVar, g0 g0Var, a aVar, Y y10, j jVar) {
        this.f20661a = dVar;
        this.f20662b = g0Var;
        this.f20663c = aVar;
        this.f20664d = y10;
        this.f20665e = jVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        c0 c0Var = this.f20661a.f20669d;
        InterfaceC1075h interfaceC1075hD = this.f20664d.d();
        return c0Var.b(this.f20662b, a.a(a.a(this.f20663c, null, false, null, interfaceC1075hD != null ? interfaceC1075hD.m() : null, 31), null, this.f20665e.n(), null, null, 59));
    }
}
