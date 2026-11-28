package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.EnumC4300n;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5710m extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f19305b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5695T f19306c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f19307d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC4300n f19308e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5710m(C5688L c5688l, InterfaceC21222a<Unit> interfaceC21222a, C5695T c5695t, String str, EnumC4300n enumC4300n) {
        super(1);
        this.f19304a = c5688l;
        this.f19305b = interfaceC21222a;
        this.f19306c = c5695t;
        this.f19307d = str;
        this.f19308e = enumC4300n;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        C5688L c5688l = this.f19304a;
        c5688l.f19243M.addView(c5688l, c5688l.f19244Q);
        c5688l.m8282l(this.f19305b, this.f19306c, this.f19307d, this.f19308e);
        return new C5709l(c5688l);
    }
}
