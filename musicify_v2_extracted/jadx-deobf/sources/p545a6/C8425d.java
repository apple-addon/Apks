package p545a6;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p334Pj.C4677c;
import p803oi.InterfaceC21233l;
import p808p1.C21501y0;

/* JADX INFO: renamed from: a6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8425d extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29225b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8425d(Object obj, int i10) {
        super(1);
        this.f29224a = i10;
        this.f29225b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f29224a) {
            case 0:
                ((C8423b) this.f29225b).f29203l = true;
                break;
            default:
                if (C21501y0.f69746b.compareAndSet(false, true)) {
                    ((C4677c) this.f29225b).mo6950e(Unit.f64582a);
                }
                break;
        }
        return Unit.f64582a;
    }
}
