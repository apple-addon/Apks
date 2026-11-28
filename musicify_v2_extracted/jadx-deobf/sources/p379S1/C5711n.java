package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.EnumC4300n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: S1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5711n extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19309a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f19310b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5695T f19311c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f19312d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ EnumC4300n f19313e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5711n(C5688L c5688l, InterfaceC21222a<Unit> interfaceC21222a, C5695T c5695t, String str, EnumC4300n enumC4300n) {
        super(0);
        this.f19309a = c5688l;
        this.f19310b = interfaceC21222a;
        this.f19311c = c5695t;
        this.f19312d = str;
        this.f19313e = enumC4300n;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f19309a.m8282l(this.f19310b, this.f19311c, this.f19312d, this.f19313e);
        return Unit.f64582a;
    }
}
