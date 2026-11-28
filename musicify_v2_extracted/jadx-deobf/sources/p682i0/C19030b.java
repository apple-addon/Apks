package p682i0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Concert;
import kotlin.Unit;
import la.C20238f2;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: i0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C19030b implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f60952a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f60953b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f60954c;

    public /* synthetic */ C19030b(int i10, int i11, Object obj, Object obj2) {
        this.f60952a = i11;
        this.f60953b = obj;
        this.f60954c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f60952a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                ((C19031c) this.f60953b).m25253b((InterfaceC21222a) this.f60954c, interfaceC25604n, C13017o.m16738m(7));
                break;
            default:
                C20238f2.m26745a((Concert) this.f60953b, (InterfaceC4280i) this.f60954c, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
