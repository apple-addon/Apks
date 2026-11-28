package Bi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Hi.N;
import Vi.C2611h;
import Vi.Q;
import Vi.Z;
import kotlin.Unit;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1459b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f1458a = i10;
        this.f1459b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1458a) {
            case 0:
                p087dj.f fVar = (p087dj.f) obj;
                N nL = ((m) this.f1459b).l();
                p087dj.c cVar = s.l;
                p288nj.l lVarL = nL.o0(cVar).l();
                if (lVarL == null) {
                    m.a(11);
                    throw null;
                }
                InterfaceC1075h interfaceC1075hG = ((p288nj.a) lVarL).g(fVar, Mi.c.FROM_BUILTINS);
                if (interfaceC1075hG == null) {
                    throw new AssertionError("Built-in class " + cVar.a(fVar) + " is not found");
                }
                if (interfaceC1075hG instanceof InterfaceC1072e) {
                    return (InterfaceC1072e) interfaceC1075hG;
                }
                throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + interfaceC1075hG);
            case 1:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                C2611h c2611h = Q.f24269b;
                function.a((String) this.f1459b, c2611h, c2611h, c2611h);
                return Unit.f62964a;
            default:
                AbstractC6333z abstractC6333z = (AbstractC6333z) obj;
                kotlin.jvm.internal.l.d(abstractC6333z);
                return ((p130fj.q) this.f1459b).Y(abstractC6333z);
        }
    }
}
