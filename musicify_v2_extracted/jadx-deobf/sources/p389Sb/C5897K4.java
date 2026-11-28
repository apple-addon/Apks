package p389Sb;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p880t7.C23295e;

/* JADX INFO: renamed from: Sb.K4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5897K4 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19854a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f19855b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19856c;

    public /* synthetic */ C5897K4(InterfaceC21233l interfaceC21233l, boolean z10) {
        this.f19856c = interfaceC21233l;
        this.f19855b = z10;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10;
        switch (this.f19854a) {
            case 0:
                ((InterfaceC21233l) this.f19856c).invoke(Boolean.valueOf(!this.f19855b));
                return Unit.f64582a;
            default:
                if (this.f19855b) {
                    C23295e c23295e = (C23295e) this.f19856c;
                    if (c23295e.m29605a() > 0.0f) {
                        z10 = ((Number) c23295e.f77865e.getValue()).floatValue() >= c23295e.f77866f.m29603a() * c23295e.m29605a();
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ C5897K4(boolean z10, C23295e c23295e) {
        this.f19855b = z10;
        this.f19856c = c23295e;
    }
}
