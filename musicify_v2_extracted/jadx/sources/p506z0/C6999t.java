package p506z0;

import H0.o;
import kotlin.Unit;
import p308oi.p;

/* JADX INFO: renamed from: z0.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6999t implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f86182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o1 f86183b;

    public /* synthetic */ C6999t(o oVar, o1 o1Var) {
        this.f86182a = oVar;
        this.f86183b = o1Var;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        boolean z10 = obj2 instanceof InterfaceC6980j;
        o oVar = this.f86182a;
        if (z10) {
            oVar.f5958f.e((InterfaceC6980j) obj2);
        } else if (!(obj2 instanceof C6973g1)) {
            boolean z11 = obj2 instanceof C6964d1;
            o1 o1Var = this.f86183b;
            if (z11) {
                C7001u.e(o1Var, iIntValue, obj2);
                oVar.e((C6964d1) obj2);
            } else if (obj2 instanceof S0) {
                C7001u.e(o1Var, iIntValue, obj2);
                ((S0) obj2).d();
            }
        }
        return Unit.f62964a;
    }
}
