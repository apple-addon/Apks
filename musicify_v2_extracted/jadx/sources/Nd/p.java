package Nd;

import Ei.S;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements Jd.b<o> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zh.a<Executor> f13429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zh.a<Od.d> f13430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f13431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zh.a<Pd.b> f13432d;

    public p(Zh.a aVar, Zh.a aVar2, S s10, Zh.a aVar3) {
        this.f13429a = aVar;
        this.f13430b = aVar2;
        this.f13431c = s10;
        this.f13432d = aVar3;
    }

    @Override // Zh.a
    public final Object get() {
        return new o(this.f13429a.get(), this.f13430b.get(), (q) this.f13431c.get(), this.f13432d.get());
    }
}
