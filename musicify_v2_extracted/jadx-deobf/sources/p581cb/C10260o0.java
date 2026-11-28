package p581cb;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import sc.C23175p;

/* JADX INFO: renamed from: cb.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10260o0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37675a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f37676b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f37677c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37678d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f37679e;

    public /* synthetic */ C10260o0(int i10, InterfaceC4280i.a aVar, String str, String str2, List list) {
        this.f37676b = str;
        this.f37678d = list;
        this.f37679e = aVar;
        this.f37677c = str2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37675a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f37678d;
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) this.f37679e;
                C10262p0.m14750b(this.f37676b, this.f37677c, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                String str = this.f37676b;
                C23175p.m29476a(iM16738m2, (InterfaceC4280i.a) this.f37679e, str, this.f37677c, (List) this.f37678d, (InterfaceC25604n) obj);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10260o0(String str, String str2, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        this.f37676b = str;
        this.f37677c = str2;
        this.f37678d = interfaceC21222a;
        this.f37679e = interfaceC21222a2;
    }
}
