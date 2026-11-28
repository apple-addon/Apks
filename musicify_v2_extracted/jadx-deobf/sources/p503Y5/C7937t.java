package p503Y5;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p108F.C1175B;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.C24284y;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Y5.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7937t extends AbstractC19983n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f27145a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f27146b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7937t(Object obj, int i10) {
        super(1);
        this.f27145a = i10;
        this.f27146b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f27145a) {
            case 0:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                C24249H.m30468h((String) this.f27146b, interfaceC24253L);
                C24249H.m30474n(interfaceC24253L, 5);
                return Unit.f64582a;
            default:
                return Boolean.valueOf(((C1175B) this.f27146b).m2117a(((C24284y) obj).f82019g));
        }
    }
}
