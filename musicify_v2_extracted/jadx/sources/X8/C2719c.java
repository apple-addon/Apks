package X8;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: X8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2719c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f25979a;

    public C2719c(BlurTarget blurTarget) {
        this.f25979a = blurTarget;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, H0.i.c(1365126553, true, new C2718b(this.f25979a), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
