package p702j0;

import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p683i1.C19048J;
import p786o1.C21020q;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: j0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19255b {

    /* JADX INFO: renamed from: a */
    public static final C21020q f61539a;

    static {
        float f10 = 40;
        float f11 = 10;
        f61539a = new C21020q(f11, f10, f11, f10);
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m25611a(InterfaceC4280i interfaceC4280i, boolean z10, boolean z11, InterfaceC21222a<Unit> interfaceC21222a) {
        if (!z10 || !C19257d.f61549a) {
            return interfaceC4280i;
        }
        if (z11) {
            interfaceC4280i = interfaceC4280i.mo6436d1(new C19048J(f61539a));
        }
        return interfaceC4280i.mo6436d1(new C19254a(interfaceC21222a));
    }
}
