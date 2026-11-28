package p379S1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.EnumC4300n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: S1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5700c extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC5686J f19283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f19284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5684H f19285c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ EnumC4300n f19286d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5700c(DialogC5686J dialogC5686J, InterfaceC21222a<Unit> interfaceC21222a, C5684H c5684h, EnumC4300n enumC4300n) {
        super(0);
        this.f19283a = dialogC5686J;
        this.f19284b = interfaceC21222a;
        this.f19285c = c5684h;
        this.f19286d = enumC4300n;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        this.f19283a.m8279d(this.f19284b, this.f19285c, this.f19286d);
        return Unit.f64582a;
    }
}
