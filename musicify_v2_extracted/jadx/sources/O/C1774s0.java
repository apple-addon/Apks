package O;

import Sb.D3;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: O.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1774s0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f14235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f14236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f14237f;

    public /* synthetic */ C1774s0(int i10, Serializable serializable, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f14232a = i10;
        this.f14233b = obj;
        this.f14234c = obj2;
        this.f14235d = serializable;
        this.f14236e = obj3;
        this.f14237f = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [O.o0$a, T] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14232a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C1767o0 c1767o0 = (C1767o0) this.f14233b;
                C1767o0.a aVarE = C1767o0.e(c1767o0.f14149e);
                if (aVarE != null) {
                    c1767o0.f(aVarE);
                    kotlin.jvm.internal.F f10 = (kotlin.jvm.internal.F) this.f14234c;
                    ?? A2 = ((C1767o0.a) f10.f62969a).a(aVarE);
                    f10.f62969a = A2;
                    m1 m1Var = (m1) this.f14236e;
                    float fI = m1Var.i(m1Var.e(A2.f14153a));
                    ((kotlin.jvm.internal.C) this.f14235d).f62966a = fI;
                    ((kotlin.jvm.internal.B) this.f14237f).f62965a = !C1763m0.a(fI - fFloatValue);
                }
                return Boolean.valueOf(aVarE != null);
            default:
                V.M LazyVerticalGrid = (V.M) obj;
                kotlin.jvm.internal.l.g(LazyVerticalGrid, "$this$LazyVerticalGrid");
                p308oi.l lVar = (p308oi.l) this.f14233b;
                if (lVar != null) {
                    lVar.invoke(LazyVerticalGrid);
                }
                List list = (List) this.f14234c;
                LazyVerticalGrid.h(list.size(), null, null, V.L.f23042a, new H0.h(-400696223, new D3(list, (String) this.f14235d, (p308oi.q) this.f14236e, (p308oi.p) this.f14237f), true));
                return Unit.f62964a;
        }
    }
}
