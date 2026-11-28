package p379S1;

import bi.C10086y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S1.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5716s implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5688L f19323a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ EnumC4300n f19324b;

    /* JADX INFO: renamed from: S1.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f19325a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final /* bridge */ /* synthetic */ Unit invoke(AbstractC20556y0.a aVar) {
            return Unit.f64582a;
        }
    }

    public C5716s(C5688L c5688l, EnumC4300n enumC4300n) {
        this.f19323a = c5688l;
        this.f19324b = enumC4300n;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        this.f19323a.setParentLayoutDirection(this.f19324b);
        return interfaceC20514d0.mo9770G0(0, 0, C10086y.f36820a, a.f19325a);
    }
}
