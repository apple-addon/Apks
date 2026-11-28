package p212K;

import kotlin.Unit;
import p743l3.C20120a;
import p757m1.InterfaceC20547u;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3036o1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9865a;

    public /* synthetic */ C3036o1(int i10) {
        this.f9865a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f9865a) {
            case 0:
                return Integer.valueOf(((C3039p1) obj2).f9871a.mo31950p());
            case 1:
                ((C20120a) obj).f25879c = ((Integer) obj2).intValue();
                return Unit.f64582a;
            default:
                return Integer.valueOf(((InterfaceC20547u) obj).mo27067o(((Integer) obj2).intValue()));
        }
    }
}
