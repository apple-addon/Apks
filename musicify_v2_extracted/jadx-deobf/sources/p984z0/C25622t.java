package p984z0;

import kotlin.Unit;
import p151H0.C1859o;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C25622t implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1859o f88097a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25609o1 f88098b;

    public /* synthetic */ C25622t(C1859o c1859o, C25609o1 c25609o1) {
        this.f88097a = c1859o;
        this.f88098b = c25609o1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        boolean z10 = obj2 instanceof InterfaceC25592j;
        C1859o c1859o = this.f88097a;
        if (z10) {
            c1859o.f6004f.m403e((InterfaceC25592j) obj2);
        } else if (!(obj2 instanceof C25585g1)) {
            boolean z11 = obj2 instanceof C25576d1;
            C25609o1 c25609o1 = this.f88098b;
            if (z11) {
                C25625u.m31959e(c25609o1, iIntValue, obj2);
                c1859o.m3084e((C25576d1) obj2);
            } else if (obj2 instanceof C25550S0) {
                C25625u.m31959e(c25609o1, iIntValue, obj2);
                ((C25550S0) obj2).m31708d();
            }
        }
        return Unit.f64582a;
    }
}
