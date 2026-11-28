package p312p1;

import androidx.lifecycle.AbstractC2922u;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends n implements a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC2922u f67956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m1 f67957b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(AbstractC2922u abstractC2922u, m1 m1Var) {
        super(0);
        this.f67956a = abstractC2922u;
        this.f67957b = m1Var;
    }

    @Override // p308oi.a
    public final Unit invoke() {
        this.f67956a.d(this.f67957b);
        return Unit.f62964a;
    }
}
