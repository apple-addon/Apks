package p391t1;

import O1.m;
import U0.d;
import kotlin.jvm.internal.n;
import p291o1.AbstractC5558d0;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements a<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a<d> f75822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC5558d0 f75823b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, AbstractC5558d0 abstractC5558d0) {
        super(0);
        this.f75822a = aVar;
        this.f75823b = abstractC5558d0;
    }

    @Override // p308oi.a
    public final d invoke() {
        d dVarInvoke;
        a<d> aVar = this.f75822a;
        if (aVar != null && (dVarInvoke = aVar.invoke()) != null) {
            return dVarInvoke;
        }
        AbstractC5558d0 abstractC5558d0 = this.f75823b;
        if (!abstractC5558d0.n1().f14366H) {
            abstractC5558d0 = null;
        }
        if (abstractC5558d0 != null) {
            return L0.a.e(0L, m.c(abstractC5558d0.f65021c));
        }
        return null;
    }
}
