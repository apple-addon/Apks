package Nd;

import Ei.S;
import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements Jd.b<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Jd.c f13417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Zh.a<Id.e> f13418b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Zh.a<Od.d> f13419c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S f13420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zh.a<Executor> f13421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Zh.a<Pd.b> f13422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Zh.a<Od.c> f13423g;

    public m(Jd.c cVar, Zh.a aVar, Zh.a aVar2, S s10, Zh.a aVar3, Zh.a aVar4, Zh.a aVar5) {
        this.f13417a = cVar;
        this.f13418b = aVar;
        this.f13419c = aVar2;
        this.f13420d = s10;
        this.f13421e = aVar3;
        this.f13422f = aVar4;
        this.f13423g = aVar5;
    }

    @Override // Zh.a
    public final Object get() {
        return new l((Context) this.f13417a.f9321a, this.f13418b.get(), this.f13419c.get(), (q) this.f13420d.get(), this.f13421e.get(), this.f13422f.get(), new B3.h(), new Qd.b(0), this.f13423g.get());
    }
}
