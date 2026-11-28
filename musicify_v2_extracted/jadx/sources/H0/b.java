package H0;

import kotlin.Unit;
import kotlin.jvm.internal.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c.a f5912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f5913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f5914c;

    public /* synthetic */ b(c.a aVar, c cVar, D d10) {
        this.f5912a = aVar;
        this.f5913b = cVar;
        this.f5914c = d10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10;
        this.f5912a.a();
        a aVar = this.f5913b.f5917c;
        int i11 = this.f5914c.f62967a;
        do {
            i10 = aVar.get();
        } while (!aVar.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        return Unit.f62964a;
    }
}
