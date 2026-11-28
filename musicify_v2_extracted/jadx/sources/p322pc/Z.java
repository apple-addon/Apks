package p322pc;

import O1.f;
import X2.s;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.o;
import p135g3.B;
import p135g3.D;
import p135g3.k;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Z implements q<k, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q<Object, InterfaceC6988n, Integer, Unit> f68455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f68456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f68457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List<Object> f68459e;

    /* JADX WARN: Multi-variable type inference failed */
    public Z(q<Object, ? super InterfaceC6988n, ? super Integer, Unit> qVar, Object obj, f fVar, int i10, List<Object> list) {
        this.f68455a = qVar;
        this.f68456b = obj;
        this.f68457c = fVar;
        this.f68458d = i10;
        this.f68459e = list;
    }

    @Override // p308oi.q
    public final Unit invoke(k kVar, InterfaceC6988n interfaceC6988n, Integer num) {
        k Column = kVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        l.g(Column, "$this$Column");
        this.f68455a.invoke(this.f68456b, interfaceC6988n2, 0);
        f fVar = this.f68457c;
        if (fVar != null) {
            float f10 = fVar.f14397a;
            if (f.a(f10, 0) > 0) {
                if (this.f68458d < o.s(this.f68459e)) {
                    D.a(B.d(s.a.f25535a, f10), interfaceC6988n2, 0);
                }
            }
        }
        return Unit.f62964a;
    }
}
