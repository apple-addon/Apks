package p437V;

import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p067D1.C0767v;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p356R.C4907d;
import p377S.C5584e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: V.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6935g implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23432a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f23433b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f23434c;

    public /* synthetic */ C6935g(int i10, InterfaceC4280i interfaceC4280i, String str) {
        this.f23433b = interfaceC4280i;
        this.f23434c = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23432a) {
            case 0:
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) obj;
                C4287a c4287a = (C4287a) obj2;
                if (C4287a.m6453h(c4287a.f14574a) == Integer.MAX_VALUE) {
                    C4907d.m7139a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iM6453h = C4287a.m6453h(c4287a.f14574a);
                C5584e.e eVar = (C5584e.e) this.f23434c;
                int[] iArrM14425L0 = C10083v.m14425L0(((InterfaceC6927b.a) this.f23433b).mo9322a(iM6453h, interfaceC4289c.mo6324x0(eVar.mo8189a())));
                int[] iArr = new int[iArrM14425L0.length];
                eVar.mo8187c(interfaceC4289c, iM6453h, iArrM14425L0, EnumC4300n.Ltr, iArr);
                return new C6915P(iArrM14425L0, iArr);
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                InterfaceC4280i interfaceC4280i = (InterfaceC4280i) this.f23433b;
                C0767v.m1391b((String) this.f23434c, interfaceC4280i, (InterfaceC25604n) obj, iM16738m);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C6935g(InterfaceC6927b.a aVar, C5584e.e eVar) {
        this.f23433b = aVar;
        this.f23434c = eVar;
    }
}
