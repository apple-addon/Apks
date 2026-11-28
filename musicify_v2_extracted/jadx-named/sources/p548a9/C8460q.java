package p548a9;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: a9.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8460q implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29317a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f29318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29319c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f29320d;

    public /* synthetic */ C8460q(InterfaceC4280i interfaceC4280i, C1852h c1852h, int i10, int i11) {
        this.f29319c = interfaceC4280i;
        this.f29320d = c1852h;
        this.f29318b = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29317a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(49);
                C1852h c1852h = (C1852h) this.f29320d;
                int i10 = this.f29318b;
                C8462s.m10969a((InterfaceC4280i) this.f29319c, c1852h, (InterfaceC25604n) obj, iM16738m, i10);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) this.f29319c).f65533h.mo3070k("FEATURED_CONTENT", (String) this.f29320d, list, Integer.valueOf(this.f29318b), num);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C8460q(C20227d c20227d, String str, int i10) {
        this.f29319c = c20227d;
        this.f29320d = str;
        this.f29318b = i10;
    }
}
