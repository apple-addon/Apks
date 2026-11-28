package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p419U0.C6544d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: k8.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19775b1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63930a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f63931b;

    public /* synthetic */ C19775b1(InterfaceC21233l interfaceC21233l, int i10) {
        this.f63930a = i10;
        this.f63931b = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC20458A coordinates = (InterfaceC20458A) obj;
        switch (this.f63930a) {
            case 0:
                C19981l.m26525g(coordinates, "coordinates");
                C6544d c6544dMo26996N = C1710a.m2899m(coordinates).mo26996N(coordinates, true);
                if (!c6544dMo26996N.m8826h()) {
                    this.f63931b.invoke(c6544dMo26996N);
                }
                break;
            default:
                this.f63931b.invoke(coordinates != null ? C1710a.m2899m(coordinates).mo26996N(coordinates, true) : null);
                break;
        }
        return Unit.f64582a;
    }
}
