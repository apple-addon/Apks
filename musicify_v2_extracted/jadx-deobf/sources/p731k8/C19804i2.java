package p731k8;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.DataProvider;
import java.util.List;
import kotlin.Unit;
import p029B7.C0258c;
import p029B7.C0261f;
import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p912v7.C23680E;
import p912v7.C23681F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19804i2 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63997a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f63998b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f63999c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f64000d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC8529f f64001e;

    public /* synthetic */ C19804i2(Object obj, Object obj2, Object obj3, InterfaceC8529f interfaceC8529f, int i10, int i11) {
        this.f63997a = i11;
        this.f63998b = obj;
        this.f63999c = obj2;
        this.f64000d = obj3;
        this.f64001e = interfaceC8529f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f63997a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f64000d;
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) this.f64001e;
                C19808j2.m26312a((List) this.f63998b, (DataProvider) this.f63999c, interfaceC21233l, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(3121);
                C23681F c23681f = (C23681F) this.f63998b;
                C0261f c0261f = (C0261f) this.f64000d;
                C1852h c1852h = (C1852h) this.f64001e;
                C23680E.m30049d(c23681f, (C0258c) this.f63999c, c0261f, c1852h, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
