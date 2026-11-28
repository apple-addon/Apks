package p057cb;

import M0.q;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;

/* JADX INFO: renamed from: cb.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3157d0 implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q<p079db.a> f36958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f36959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p079db.a f36960c;

    public C3157d0(q<p079db.a> qVar, int i10, p079db.a aVar) {
        this.f36958a = qVar;
        this.f36959b = i10;
        this.f36960c = aVar;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        p079db.a aVar = this.f36960c;
        boolean z10 = !aVar.f56689e;
        String id2 = aVar.f56685a;
        l.g(id2, "id");
        String title = aVar.f56686b;
        l.g(title, "title");
        this.f36958a.set(this.f36959b, new p079db.a(id2, title, aVar.f56687c, z10, aVar.f56688d));
        return Unit.f62964a;
    }
}
