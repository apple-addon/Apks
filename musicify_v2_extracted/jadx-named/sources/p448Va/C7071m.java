package p448Va;

import com.apple.android.music.library3.librarypin.C13017o;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p408Ta.C6418k0;
import p408Ta.C6425o;
import p438V0.C7006n;
import p803oi.InterfaceC21237p;
import p920w0.C23900F0;
import p920w0.C24004U0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Va.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7071m implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23918a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f23919b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f23920c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f23921d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f23922e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f23923f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f23924g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f23925h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f23926j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f23927k;

    public /* synthetic */ C7071m(InterfaceC4280i interfaceC4280i, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C23900F0 c23900f0, C25665X c25665x, float f10, C1852h c1852h4, int i10) {
        this.f23921d = interfaceC4280i;
        this.f23922e = c1852h;
        this.f23923f = c1852h2;
        this.f23924g = c1852h3;
        this.f23925h = c23900f0;
        this.f23926j = c25665x;
        this.f23919b = f10;
        this.f23927k = c1852h4;
        this.f23920c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23918a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f23920c | 1);
                Pair pair = (Pair) this.f23921d;
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.f23923f;
                C6425o c6425o = (C6425o) this.f23924g;
                C6418k0 c6418k0 = (C6418k0) this.f23925h;
                Pair pair2 = (Pair) this.f23922e;
                C7006n c7006n = (C7006n) this.f23926j;
                C7006n c7006n2 = (C7006n) this.f23927k;
                C7079u.m9612a(pair, linkedHashMap, c6425o, c6418k0, pair2, this.f23919b, c7006n, c7006n2, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f23920c | 1);
                C23900F0 c23900f0 = (C23900F0) this.f23925h;
                C1852h c1852h = (C1852h) this.f23927k;
                C24004U0.m30338a((InterfaceC4280i) this.f23921d, (C1852h) this.f23922e, (C1852h) this.f23923f, (C1852h) this.f23924g, c23900f0, (C25665X) this.f23926j, this.f23919b, c1852h, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C7071m(Pair pair, LinkedHashMap linkedHashMap, C6425o c6425o, C6418k0 c6418k0, Pair pair2, float f10, C7006n c7006n, C7006n c7006n2, int i10) {
        this.f23921d = pair;
        this.f23923f = linkedHashMap;
        this.f23924g = c6425o;
        this.f23925h = c6418k0;
        this.f23922e = pair2;
        this.f23919b = f10;
        this.f23926j = c7006n;
        this.f23927k = c7006n2;
        this.f23920c = i10;
    }
}
