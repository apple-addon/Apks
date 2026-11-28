package p958xh;

import kotlin.jvm.internal.AbstractC19983n;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: xh.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25182v extends AbstractC19983n implements InterfaceC21233l<Integer, InterfaceC25158Y<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f85956a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4289c f85957b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25150P<Object> f85958c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25182v(int i10, InterfaceC4289c interfaceC4289c, C25150P<Object> c25150p) {
        super(1);
        this.f85956a = i10;
        this.f85957b = interfaceC4289c;
        this.f85958c = c25150p;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25158Y<Object> invoke(Integer num) {
        C25156W<Object> c25156w = new C25156W<>(this.f85956a, num.intValue(), this.f85957b);
        this.f85958c.f85823a.f85826b.invoke(c25156w);
        if (c25156w.f85847d.isEmpty()) {
            throw new IllegalArgumentException("No bottom sheet values provided!");
        }
        C25181u c25181u = new C25181u(c25156w);
        C25159Z<Object> c25159z = new C25159Z<>();
        c25181u.invoke(c25159z);
        return new C25161a0(c25159z.f85851a);
    }
}
