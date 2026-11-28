package p378S0;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p438V0.C6981a0;
import p438V0.C7013u;
import p438V0.InterfaceC6967M;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: S0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5651a extends AbstractC19983n implements InterfaceC21233l<InterfaceC6967M, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f19151a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f19152b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19153c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6981a0.a f19154d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f19155e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5651a(float f10, float f11, int i10, C6981a0.a aVar, boolean z10) {
        super(1);
        this.f19151a = f10;
        this.f19152b = f11;
        this.f19153c = i10;
        this.f19154d = aVar;
        this.f19155e = z10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(InterfaceC6967M interfaceC6967M) {
        InterfaceC6967M interfaceC6967M2 = interfaceC6967M;
        float fMo6312A1 = interfaceC6967M2.mo6312A1(this.f19151a);
        float fMo6312A2 = interfaceC6967M2.mo6312A1(this.f19152b);
        interfaceC6967M2.mo9342L((fMo6312A1 <= 0.0f || fMo6312A2 <= 0.0f) ? null : new C7013u(fMo6312A1, fMo6312A2, this.f19153c));
        C6981a0.a aVar = this.f19154d;
        if (aVar == null) {
            aVar = C6981a0.f23513a;
        }
        interfaceC6967M2.mo9339B1(aVar);
        interfaceC6967M2.mo9356v0(this.f19155e);
        return Unit.f64582a;
    }
}
