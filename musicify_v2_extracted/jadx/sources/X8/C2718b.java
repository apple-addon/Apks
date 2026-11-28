package X8;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: X8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C2718b implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f25977a;

    public C2718b(BlurTarget blurTarget) {
        this.f25977a = blurTarget;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p506z0.F.a(Rb.n.f17006a.b(this.f25977a), C2717a.f25973a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
