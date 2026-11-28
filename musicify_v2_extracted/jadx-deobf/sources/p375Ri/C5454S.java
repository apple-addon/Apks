package p375Ri;

import java.util.Collection;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0904a;
import p106Ei.InterfaceC1138e;
import p782nj.InterfaceC20897l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ri.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5454S extends C0904a.b<InterfaceC1138e, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5471n f18597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Set<Object> f18598b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<InterfaceC20897l, Collection<Object>> f18599c;

    public C5454S(C5471n c5471n, Set set, InterfaceC21233l interfaceC21233l) {
        this.f18597a = c5471n;
        this.f18598b = set;
        this.f18599c = interfaceC21233l;
    }

    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo1555a() {
        return Unit.f64582a;
    }

    @Override // p085Dj.C0904a.d
    /* JADX INFO: renamed from: c */
    public final boolean mo1556c(Object obj) {
        InterfaceC1138e current = (InterfaceC1138e) obj;
        C19981l.m26525g(current, "current");
        if (current == this.f18597a) {
            return true;
        }
        InterfaceC20897l interfaceC20897lMo1228j0 = current.mo1228j0();
        C19981l.m26524f(interfaceC20897lMo1228j0, "getStaticScope(...)");
        if (!(interfaceC20897lMo1228j0 instanceof AbstractC5456U)) {
            return true;
        }
        this.f18598b.addAll(this.f18599c.invoke(interfaceC20897lMo1228j0));
        return false;
    }
}
