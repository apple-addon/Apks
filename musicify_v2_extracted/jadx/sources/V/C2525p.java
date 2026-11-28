package V;

import W.C2641g;
import W.y0;
import com.apple.applemediaservices.onboardingkit.PrivacyBottomSheetTopBarKt;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: V.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2525p implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23150c;

    public /* synthetic */ C2525p(int i10, int i11, Object obj) {
        this.f23148a = i11;
        this.f23150c = obj;
        this.f23149b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f23148a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i10) {
            case 0:
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    y0<C2518i> y0Var = ((r) this.f23150c).f23156b.f23146b;
                    int i11 = this.f23149b;
                    C2641g<C2518i> c2641gB = y0Var.b(i11);
                    ((C2518i) c2641gB.f24505c).f23140d.invoke(C2531w.f23163a, Integer.valueOf(i11 - c2641gB.f24503a), interfaceC6988n, 6);
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                return PrivacyBottomSheetTopBarKt.xButton$lambda$6((p308oi.a) this.f23150c, this.f23149b, interfaceC6988n, iIntValue);
        }
    }
}
