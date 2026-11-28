package p429Ua;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1852h;
import p408Ta.C6427q;
import p558b0.C9608J;
import p731k8.C19782d0;
import p803oi.InterfaceC21237p;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ua.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6711h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22722b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22723c;

    public /* synthetic */ C6711h(int i10, int i11, Object obj, Object obj2) {
        this.f22721a = i11;
        this.f22722b = obj;
        this.f22723c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22721a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C6677B.m9043d((Pair) this.f22722b, (C6427q) this.f22723c, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                int iM16738m = C13017o.m16738m(7);
                ((C9608J.a) this.f22722b).mo13977a((C1852h) this.f22723c, interfaceC25604n, iM16738m);
                break;
            default:
                C19782d0.m26303b((InterfaceC25623t0) this.f22722b, (C24167p1) this.f22723c, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
