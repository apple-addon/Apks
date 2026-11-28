package Md;

import Ei.S;
import Nd.q;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Jd.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zh.a<Executor> f12451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zh.a<Id.e> f12452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final S f12453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zh.a<Od.d> f12454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zh.a<Pd.b> f12455e;

    public d(Zh.a aVar, Zh.a aVar2, S s10, Zh.a aVar3, Zh.a aVar4) {
        this.f12451a = aVar;
        this.f12452b = aVar2;
        this.f12453c = s10;
        this.f12454d = aVar3;
        this.f12455e = aVar4;
    }

    @Override // Zh.a
    public final Object get() {
        return new c(this.f12451a.get(), this.f12452b.get(), (q) this.f12453c.get(), this.f12454d.get(), this.f12455e.get());
    }
}
