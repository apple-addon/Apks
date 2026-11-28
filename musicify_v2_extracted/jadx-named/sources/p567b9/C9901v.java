package p567b9;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9901v implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36114a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f36115b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f36116c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f36117d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f36118e;

    public /* synthetic */ C9901v(InterfaceC4280i interfaceC4280i, String str, String str2, String str3, int i10) {
        this.f36117d = interfaceC4280i;
        this.f36115b = str;
        this.f36116c = str2;
        this.f36118e = str3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36114a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                String str = this.f36116c;
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) this.f36117d;
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f36118e;
                C9902w.m14183a(this.f36115b, str, interfaceC21233l, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                String str2 = this.f36116c;
                String str3 = (String) this.f36118e;
                C24637v.m30676e((InterfaceC4280i) this.f36117d, this.f36115b, str2, str3, (InterfaceC25604n) obj, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9901v(String str, String str2, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, int i10) {
        this.f36115b = str;
        this.f36116c = str2;
        this.f36117d = interfaceC21233l;
        this.f36118e = interfaceC21222a;
    }
}
