package N5;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 implements p308oi.l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.work.c f13097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Zf.q<Object> f13098b;

    public o0(androidx.work.c cVar, Zf.q<Object> qVar) {
        this.f13097a = cVar;
        this.f13098b = qVar;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        Throwable th3 = th2;
        if (th3 instanceof d0) {
            this.f13097a.stop(((d0) th3).f13026a);
        }
        this.f13098b.cancel(false);
        return Unit.f62964a;
    }
}
