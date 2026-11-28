package p273N;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p389Sb.C5833B3;
import p581cb.C10215Y0;
import p731k8.C19844u1;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: N.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3775e implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f12753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f12754b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f12755c;

    public /* synthetic */ C3775e(int i10, int i11, Object obj, Object obj2) {
        this.f12753a = i11;
        this.f12754b = obj;
        this.f12755c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f12753a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((C3777g) this.f12754b).m5765a((C3774d) this.f12755c, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                C10215Y0.m14721c((String) this.f12754b, (String) this.f12755c, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m = C13017o.m16738m(7);
                C19844u1.m26328a((InterfaceC21233l) this.f12754b, (C5833B3) this.f12755c, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
