package S0;

import kotlin.Unit;
import p291o1.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f18920a = p.f18936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p248lh.f f18921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public H f18922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d.a f18923d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<X0.c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<X0.e, Unit> f18924a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super X0.e, Unit> lVar) {
            super(1);
            this.f18924a = lVar;
        }

        @Override // p308oi.l
        public final Unit invoke(X0.c cVar) {
            X0.c cVar2 = cVar;
            this.f18924a.invoke(cVar2);
            cVar2.Z1();
            return Unit.f62964a;
        }
    }

    public final p248lh.f b(p308oi.l<? super X0.e, Unit> lVar) {
        return d(new a(lVar));
    }

    public final p248lh.f d(p308oi.l<? super X0.c, Unit> lVar) {
        p248lh.f fVar = new p248lh.f();
        fVar.f64508a = lVar;
        this.f18921b = fVar;
        return fVar;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f18920a.getDensity().getDensity();
    }

    @Override // O1.c
    public final float y1() {
        return this.f18920a.getDensity().y1();
    }
}
