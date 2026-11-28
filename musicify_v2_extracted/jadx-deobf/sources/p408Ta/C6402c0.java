package p408Ta;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import p477X.C7526N;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ta.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6402c0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21540a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21541b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21542c;

    public /* synthetic */ C6402c0(C6427q c6427q, C6421m c6421m, int i10) {
        this.f21541b = c6427q;
        this.f21542c = c6421m;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f21540a) {
            case 0:
                ((Integer) obj2).getClass();
                C6416j0.m8664b((C6427q) this.f21541b, (C6421m) this.f21542c, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            default:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                C19961C c19961c = (C19961C) this.f21541b;
                c19961c.f64584a += ((C7526N) this.f21542c).f25544a.mo6310c(fFloatValue - c19961c.f64584a);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6402c0(C19961C c19961c, C7526N c7526n) {
        this.f21541b = c19961c;
        this.f21542c = c7526n;
    }
}
