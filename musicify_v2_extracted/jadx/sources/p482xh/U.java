package p482xh;

import Nj.C1699g;
import Nj.G;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.p;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U extends n implements l<Object, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F<C6870o<Object>> f83978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f83979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<Q<Object>, Object, Boolean> f83980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<Q<Object>> f83981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f83982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f83983f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public U(F<C6870o<Object>> f10, G g10, p<? super Q<Object>, Object, Boolean> pVar, F<Q<Object>> f11, InterfaceC6995q0 interfaceC6995q0, InterfaceC7000t0<Boolean> interfaceC7000t0) {
        super(1);
        this.f83978a = f10;
        this.f83979b = g10;
        this.f83980c = pVar;
        this.f83981d = f11;
        this.f83982e = interfaceC6995q0;
        this.f83983f = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Boolean invoke(Object value) {
        Boolean boolValueOf;
        kotlin.jvm.internal.l.g(value, "value");
        C6870o<Object> c6870o = this.f83978a.f62969a;
        if (c6870o == null) {
            kotlin.jvm.internal.l.m("draggableState");
            throw null;
        }
        C6870o<Object> c6870o2 = c6870o;
        float fG = c6870o2.g();
        InterfaceC6995q0 interfaceC6995q0 = this.f83982e;
        float fA = interfaceC6995q0.a();
        boolean zBooleanValue = false;
        InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f83983f;
        if (fA == fG) {
            boolValueOf = interfaceC7000t0.getValue();
        } else {
            boolValueOf = Boolean.valueOf(interfaceC6995q0.a() < fG);
        }
        interfaceC7000t0.setValue(boolValueOf);
        interfaceC6995q0.o(fG);
        if (c6870o2.e().f(value)) {
            Q<Object> q2 = this.f83981d.f62969a;
            if (q2 == null) {
                kotlin.jvm.internal.l.m("state");
                throw null;
            }
            zBooleanValue = this.f83980c.invoke(q2, value).booleanValue();
        } else {
            Object objA = boolValueOf != null ? c6870o2.e().a(fG, boolValueOf.booleanValue()) : c6870o2.e().b(fG);
            if (objA != null) {
                C1699g.c(this.f83979b, null, null, new T(c6870o2, objA, null), 3);
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
