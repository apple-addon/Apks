package p389Sb;

import android.graphics.drawable.Icon;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15362A0;
import kotlin.Unit;
import la.C20143B1;
import la.C20176M1;
import mh.C20704w;
import p294O0.InterfaceC4280i;
import p388Sa.C5776M;
import p648g0.C18592B;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.a2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6006a2 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20282c;

    public /* synthetic */ C6006a2(int i10, int i11, Object obj, Object obj2) {
        this.f20280a = i11;
        this.f20281b = obj;
        this.f20282c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20280a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C6014b2.m8390a((C5776M) this.f20281b, (InterfaceC4280i) this.f20282c, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 1:
                C15362A0.m19242a((String) this.f20281b, (InterfaceC21222a) this.f20282c, interfaceC25604n, C13017o.m16738m(1));
                break;
            case 2:
                ((C18592B) this.f20281b).m24727b((Icon) this.f20282c, interfaceC25604n, C13017o.m16738m(49));
                break;
            case 3:
                int iM16738m = C13017o.m16738m(1);
                C20143B1.m26669a((C20176M1) this.f20281b, (C20704w) this.f20282c, interfaceC25604n, iM16738m);
                break;
            default:
                C24637v.m30672a(C13017o.m16738m(1), (InterfaceC4280i.a) this.f20281b, (String) this.f20282c, interfaceC25604n);
                break;
        }
        return Unit.f64582a;
    }
}
