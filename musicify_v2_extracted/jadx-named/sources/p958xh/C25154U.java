package p958xh;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: xh.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25154U extends AbstractC19983n implements InterfaceC21233l<Object, Boolean> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<C25175o<Object>> f85836a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4052G f85837b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<C25151Q<Object>, Object, Boolean> f85838c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19964F<C25151Q<Object>> f85839d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25614q0 f85840e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f85841f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C25154U(C19964F<C25175o<Object>> c19964f, InterfaceC4052G interfaceC4052G, InterfaceC21237p<? super C25151Q<Object>, Object, Boolean> interfaceC21237p, C19964F<C25151Q<Object>> c19964f2, InterfaceC25614q0 interfaceC25614q0, InterfaceC25623t0<Boolean> interfaceC25623t0) {
        super(1);
        this.f85836a = c19964f;
        this.f85837b = interfaceC4052G;
        this.f85838c = interfaceC21237p;
        this.f85839d = c19964f2;
        this.f85840e = interfaceC25614q0;
        this.f85841f = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Boolean invoke(Object value) {
        Boolean boolValueOf;
        C19981l.m26525g(value, "value");
        C25175o<Object> c25175o = this.f85836a.f64587a;
        if (c25175o == null) {
            C19981l.m26531m("draggableState");
            throw null;
        }
        C25175o<Object> c25175o2 = c25175o;
        float fM31303g = c25175o2.m31303g();
        InterfaceC25614q0 interfaceC25614q0 = this.f85840e;
        float fMo31756a = interfaceC25614q0.mo31756a();
        boolean zBooleanValue = false;
        InterfaceC25623t0<Boolean> interfaceC25623t0 = this.f85841f;
        if (fMo31756a == fM31303g) {
            boolValueOf = interfaceC25623t0.getValue();
        } else {
            boolValueOf = Boolean.valueOf(interfaceC25614q0.mo31756a() < fM31303g);
        }
        interfaceC25623t0.setValue(boolValueOf);
        interfaceC25614q0.mo31896o(fM31303g);
        if (c25175o2.m31301e().mo31295f(value)) {
            C25151Q<Object> c25151q = this.f85839d.f64587a;
            if (c25151q == null) {
                C19981l.m26531m("state");
                throw null;
            }
            zBooleanValue = this.f85838c.invoke(c25151q, value).booleanValue();
        } else {
            Object objMo31290a = boolValueOf != null ? c25175o2.m31301e().mo31290a(fM31303g, boolValueOf.booleanValue()) : c25175o2.m31301e().mo31291b(fM31303g);
            if (objMo31290a != null) {
                C4101g.m6221c(this.f85837b, null, null, new C25153T(c25175o2, objMo31290a, null), 3);
            }
        }
        return Boolean.valueOf(zBooleanValue);
    }
}
