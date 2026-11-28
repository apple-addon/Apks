package R1;

import kotlin.Unit;
import kotlin.jvm.internal.F;
import p252m1.C5479x0;
import p252m1.InterfaceC5477w0;
import p291o1.C5567i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<InterfaceC5477w0> f16419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f16420b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(F<InterfaceC5477w0> f10, n nVar) {
        super(0);
        this.f16419a = f10;
        this.f16420b = nVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
    @Override // p308oi.a
    public final Unit invoke() {
        this.f16419a.f62969a = C5567i.a(this.f16420b, C5479x0.f65013a);
        return Unit.f62964a;
    }
}
