package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import mh.C20704w;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p869s7.C23094b;
import p869s7.C23113u;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6029d1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20362a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f20363b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f20364c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f20365d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f20366e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f20367f;

    public /* synthetic */ C6029d1(InterfaceC4280i interfaceC4280i, Object obj, Object obj2, InterfaceC21222a interfaceC21222a, int i10, int i11) {
        this.f20362a = i11;
        this.f20363b = interfaceC4280i;
        this.f20366e = obj;
        this.f20367f = obj2;
        this.f20364c = interfaceC21222a;
        this.f20365d = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20362a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f20365d | 1);
                String str = (String) this.f20367f;
                InterfaceC21222a interfaceC21222a = this.f20364c;
                C6045f1.m8395a(this.f20363b, (String) this.f20366e, str, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f20365d | 1);
                C20704w c20704w = (C20704w) this.f20366e;
                C23094b c23094b = (C23094b) this.f20367f;
                InterfaceC21222a interfaceC21222a2 = this.f20364c;
                C23113u.m29402d(this.f20363b, c20704w, c23094b, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
