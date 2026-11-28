package p378S0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p170I.C2081U0;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p786o1.C20962H;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5657g extends AbstractC19983n implements InterfaceC21233l<InterfaceC7568e, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2081U0 f19168a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20962H f19169b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5656f f19170c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ EnumC4300n f19171d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4289c f19172e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ EnumC4300n f19173f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5657g(C2081U0 c2081u0, C20962H c20962h, C5656f c5656f, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c, EnumC4300n enumC4300n2) {
        super(1);
        this.f19168a = c2081u0;
        this.f19169b = c20962h;
        this.f19170c = c5656f;
        this.f19171d = enumC4300n;
        this.f19172e = interfaceC4289c;
        this.f19173f = enumC4300n2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC7568e interfaceC7568e) {
        C7564a.b bVarMo10004E1;
        InterfaceC7568e interfaceC7568e2 = interfaceC7568e;
        EnumC4300n enumC4300n = this.f19173f;
        InterfaceC4289c interfaceC4289c = this.f19172e;
        C7564a.b bVarMo10004E2 = interfaceC7568e2.mo10004E1();
        bVarMo10004E2.m10024f(this.f19170c);
        bVarMo10004E2.m10025g(this.f19171d);
        try {
            this.f19168a.invoke(this.f19169b);
            return Unit.f64582a;
        } finally {
            bVarMo10004E1 = interfaceC7568e2.mo10004E1();
            bVarMo10004E1.m10024f(interfaceC4289c);
            bVarMo10004E1.m10025g(enumC4300n);
        }
    }
}
