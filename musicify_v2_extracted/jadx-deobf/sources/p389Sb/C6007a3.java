package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p212K.InterfaceC2987X0;
import p293O.C4147C;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p377S.C5584e;
import p418U.C6509L;
import p418U.C6517c;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p902ui.C23535f;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.a3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6007a3 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20283a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f20284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l f20285c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f20286d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f20287e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC4280i f20288f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f20289g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f20290h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f20291j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f20292k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20293l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ Object f20294x;

    public /* synthetic */ C6007a3(InterfaceC4280i.a aVar, C6509L c6509l, C5559T0 c5559t0, C5584e.e eVar, C4276e.b bVar, C4147C c4147c, boolean z10, InterfaceC2987X0 interfaceC2987X0, InterfaceC21233l interfaceC21233l, int i10, int i11) {
        this.f20288f = aVar;
        this.f20289g = c6509l;
        this.f20290h = c5559t0;
        this.f20291j = eVar;
        this.f20292k = bVar;
        this.f20293l = c4147c;
        this.f20284b = z10;
        this.f20294x = interfaceC2987X0;
        this.f20285c = interfaceC21233l;
        this.f20286d = i10;
        this.f20287e = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20283a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(this.f20287e | 1);
                C6047f3.m8399a(this.f20288f, this.f20286d, (C23535f) this.f20289g, (String) this.f20290h, (String) this.f20291j, (String) this.f20292k, (String) this.f20293l, (String) this.f20294x, this.f20284b, this.f20285c, interfaceC25604n, iM16738m);
                break;
            default:
                int iM16738m2 = C13017o.m16738m(this.f20286d | 1);
                C6517c.m8769b((InterfaceC4280i.a) this.f20288f, (C6509L) this.f20289g, (C5559T0) this.f20290h, (C5584e.e) this.f20291j, (C4276e.b) this.f20292k, (C4147C) this.f20293l, this.f20284b, (InterfaceC2987X0) this.f20294x, this.f20285c, interfaceC25604n, iM16738m2, this.f20287e);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C6007a3(InterfaceC4280i interfaceC4280i, int i10, C23535f c23535f, String str, String str2, String str3, String str4, String str5, boolean z10, InterfaceC21233l interfaceC21233l, int i11) {
        this.f20288f = interfaceC4280i;
        this.f20286d = i10;
        this.f20289g = c23535f;
        this.f20290h = str;
        this.f20291j = str2;
        this.f20292k = str3;
        this.f20293l = str4;
        this.f20294x = str5;
        this.f20284b = z10;
        this.f20285c = interfaceC21233l;
        this.f20287e = i11;
    }
}
