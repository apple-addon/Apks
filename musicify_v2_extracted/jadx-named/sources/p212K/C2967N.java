package p212K;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p152H1.C1878n;
import p294O0.InterfaceC4280i;
import p648g0.C18602h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: K.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2967N implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9617a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f9618b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f9619c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8529f f9620d;

    public /* synthetic */ C2967N(InterfaceC4280i interfaceC4280i, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f9617a = i11;
        this.f9618b = interfaceC4280i;
        this.f9620d = interfaceC8529f;
        this.f9619c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f9617a) {
            case 0:
                num.intValue();
                C1878n.m3120c(this.f9618b, (InterfaceC21233l) this.f9620d, interfaceC25604n, C13017o.m16738m(this.f9619c | 1));
                break;
            default:
                num.getClass();
                int iM16738m = C13017o.m16738m(this.f9619c | 1);
                C18602h.m24733a(this.f9618b, (C1852h) this.f9620d, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
