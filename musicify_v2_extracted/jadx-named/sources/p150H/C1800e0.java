package p150H;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p170I.C2046C0;
import p420U1.C6552F;
import p420U1.C6554H;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: H.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1800e0 extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5832a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5833b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1800e0(Object obj, int i10) {
        super(1);
        this.f5832a = i10;
        this.f5833b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f5832a) {
            case 0:
                return Boolean.valueOf(!C19981l.m26521c(obj, ((C2046C0) this.f5833b).f6625d.getValue()));
            default:
                C6554H.m8848a((InterfaceC24253L) obj, (C6552F) this.f5833b);
                return Unit.f64582a;
        }
    }
}
