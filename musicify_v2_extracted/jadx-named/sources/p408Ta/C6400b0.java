package p408Ta;

import com.apple.android.music.library3.C12991i1;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.widget.charts.C15643a;
import kotlin.Unit;
import mh.C20704w;
import p581cb.C10262p0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ta.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6400b0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21537a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21538b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21539c;

    public /* synthetic */ C6400b0(int i10, int i11, Object obj, Object obj2) {
        this.f21537a = i11;
        this.f21538b = obj;
        this.f21539c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f21538b;
        Object obj4 = this.f21539c;
        int i10 = this.f21537a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C6416j0.m8666d((InterfaceC21222a) obj3, (InterfaceC21222a) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                C10262p0.m14749a((String) obj3, (String) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 2:
                C12991i1.m16710a((C20704w) obj4, (InterfaceC21222a) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                C15643a c15643a = (C15643a) obj3;
                c15643a.m19507f1((String) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6400b0(C20704w c20704w, InterfaceC21222a interfaceC21222a, int i10) {
        this.f21537a = 2;
        this.f21539c = c20704w;
        this.f21538b = interfaceC21222a;
    }
}
