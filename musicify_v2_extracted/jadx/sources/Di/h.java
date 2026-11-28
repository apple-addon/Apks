package Di;

import Hi.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p408tj.c f2929b;

    public h(k kVar, p408tj.c cVar) {
        this.f2928a = kVar;
        this.f2929b = cVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        k kVar = this.f2928a;
        N nL = kVar.l();
        kotlin.jvm.internal.l.f(nL, "getBuiltInsModule(...)");
        return new t(nL, this.f2929b, new j(kVar, 0));
    }
}
