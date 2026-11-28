package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p731k8.C19729M0;
import p757m1.InterfaceC20458A;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9696l0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35119a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35120b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l f35121c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f35122d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f35123e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f35124f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f35125g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f35126h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f35127j;

    public /* synthetic */ C9696l0(String str, boolean z10, Set set, InterfaceC21233l interfaceC21233l, MediaEntity[] mediaEntityArr, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        this.f35123e = str;
        this.f35120b = z10;
        this.f35124f = set;
        this.f35121c = interfaceC21233l;
        this.f35125g = mediaEntityArr;
        this.f35126h = interfaceC21222a;
        this.f35127j = interfaceC21222a2;
        this.f35122d = i10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00dd  */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        switch (this.f35119a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C9641U0 c9641u0 = (C9641U0) this.f35124f;
                    C9729w0 c9729w0 = new C9729w0(c9641u0, this.f35121c, (C0952L) this.f35125g, (InterfaceC0942B) this.f35126h, (InterfaceC4289c) this.f35127j, this.f35122d);
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n.mo31801G();
                    if (interfaceC25604n.mo31817g()) {
                        interfaceC25604n.mo31802H(aVar2);
                    } else {
                        interfaceC25604n.mo31828r();
                    }
                    C25528H1.m31692c(c9729w0, InterfaceC21000g.a.f68445f, interfaceC25604n);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
                    C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
                    interfaceC25604n.mo31831u();
                    EnumC9600G0 enumC9600G0M14001a = c9641u0.m14001a();
                    EnumC9600G0 enumC9600G0 = EnumC9600G0.None;
                    boolean z11 = this.f35120b;
                    if (enumC9600G0M14001a != enumC9600G0 && c9641u0.m14003c() != null) {
                        InterfaceC20458A interfaceC20458AM14003c = c9641u0.m14003c();
                        C19981l.m26522d(interfaceC20458AM14003c);
                        z10 = interfaceC20458AM14003c.mo26998b() && z11;
                    }
                    C21353p0 c21353p0 = (C21353p0) this.f35123e;
                    C9585B0.m13962c(c21353p0, z10, interfaceC25604n, 0);
                    if (c9641u0.m14001a() == EnumC9600G0.Cursor && z11) {
                        interfaceC25604n.mo31810P(-714666198);
                        C9585B0.m13963d(c21353p0, interfaceC25604n, 0);
                    } else {
                        interfaceC25604n.mo31810P(-747377894);
                    }
                    interfaceC25604n.mo31804J();
                } else {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                ((Integer) obj2).intValue();
                C19729M0.m26282a((String) this.f35123e, this.f35120b, (Set) this.f35124f, this.f35121c, (MediaEntity[]) this.f35125g, (InterfaceC21222a) this.f35126h, (InterfaceC21222a) this.f35127j, (InterfaceC25604n) obj, C13017o.m16738m(this.f35122d | 1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C9696l0(C21353p0 c21353p0, C9641U0 c9641u0, boolean z10, InterfaceC21233l interfaceC21233l, C0952L c0952l, InterfaceC0942B interfaceC0942B, InterfaceC4289c interfaceC4289c, int i10) {
        this.f35123e = c21353p0;
        this.f35124f = c9641u0;
        this.f35120b = z10;
        this.f35121c = interfaceC21233l;
        this.f35125g = c0952l;
        this.f35126h = interfaceC0942B;
        this.f35127j = interfaceC4289c;
        this.f35122d = i10;
    }
}
