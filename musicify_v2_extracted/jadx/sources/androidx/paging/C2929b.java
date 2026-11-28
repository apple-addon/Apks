package androidx.paging;

import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: renamed from: androidx.paging.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2929b extends C5267k implements p308oi.p<T4.D, AbstractC2950x, Unit> {
    public C2929b(C2930c c2930c) {
        super(2, c2930c, T.e.class, "setState", "setState(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", 0);
    }

    @Override // p308oi.p
    public final Unit invoke(T4.D d10, AbstractC2950x abstractC2950x) {
        T4.D p8 = d10;
        AbstractC2950x p10 = abstractC2950x;
        kotlin.jvm.internal.l.g(p8, "p0");
        kotlin.jvm.internal.l.g(p10, "p1");
        ((T.e) this.receiver).b(p8, p10);
        return Unit.f62964a;
    }
}
