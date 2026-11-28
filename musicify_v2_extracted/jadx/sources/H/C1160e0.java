package H;

import kotlin.Unit;

/* JADX INFO: renamed from: H.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1160e0 extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5787b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1160e0(Object obj, int i10) {
        super(1);
        this.f5786a = i10;
        this.f5787b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f5786a) {
            case 0:
                return Boolean.valueOf(!kotlin.jvm.internal.l.c(obj, ((I.C0) this.f5787b).f6561d.getValue()));
            default:
                U1.H.a((p447w1.L) obj, (U1.F) this.f5787b);
                return Unit.f62964a;
        }
    }
}
