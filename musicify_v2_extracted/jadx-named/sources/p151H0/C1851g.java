package p151H0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p273N.C3774d;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p912v7.C23680E;
import p912v7.C23681F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1851g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5978a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f5979b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f5980c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5981d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5982e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f5983f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f5984g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f5985h;

    public /* synthetic */ C1851g(C1852h c1852h, String str, Boolean bool, C3774d c3774d, Object obj, Object obj2, int i10) {
        this.f5979b = c1852h;
        this.f5981d = str;
        this.f5982e = bool;
        this.f5983f = c3774d;
        this.f5984g = obj;
        this.f5985h = obj2;
        this.f5980c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5978a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f5980c) | 1;
                Boolean bool = (Boolean) this.f5982e;
                Object obj3 = this.f5985h;
                this.f5979b.m3065d((String) this.f5981d, bool, (C3774d) this.f5983f, this.f5984g, obj3, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f5980c | 1);
                C23681F c23681f = (C23681F) this.f5982e;
                C1852h c1852h = this.f5979b;
                C1852h c1852h2 = (C1852h) this.f5983f;
                C1852h c1852h3 = (C1852h) this.f5984g;
                C1852h c1852h4 = (C1852h) this.f5985h;
                C23680E.m30055j((InterfaceC4280i) this.f5981d, c23681f, c1852h, c1852h2, c1852h3, c1852h4, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C1851g(InterfaceC4280i interfaceC4280i, C23681F c23681f, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, int i10) {
        this.f5981d = interfaceC4280i;
        this.f5982e = c23681f;
        this.f5979b = c1852h;
        this.f5983f = c1852h2;
        this.f5984g = c1852h3;
        this.f5985h = c1852h4;
        this.f5980c = i10;
    }
}
