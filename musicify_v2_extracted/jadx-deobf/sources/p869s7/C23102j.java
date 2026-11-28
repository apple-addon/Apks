package p869s7;

import com.apple.android.music.R;
import kotlin.Unit;
import p064Ck.C0687e0;
import p212K.C2980U;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5589f1;
import p377S.C5605l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: s7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23102j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77108a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f77109b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f77110c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f77111d;

    /* JADX WARN: Multi-variable type inference failed */
    public C23102j(String str, boolean z10, InterfaceC21233l<? super String, Unit> interfaceC21233l, long j10) {
        this.f77108a = str;
        this.f77109b = z10;
        this.f77110c = interfaceC21233l;
        this.f77111d = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f77108a.length() > 0) {
            C4276e c4276e = InterfaceC4274c.a.f14524e;
            InterfaceC4280i interfaceC4280iM8192c = InterfaceC4280i.a.f14547a;
            if (this.f77109b) {
                interfaceC4280iM8192c = C5589f1.m8192c(interfaceC4280iM8192c, 1.0f);
            }
            InterfaceC4280i interfaceC4280i = interfaceC4280iM8192c;
            interfaceC25604n2.mo31810P(805593474);
            InterfaceC21233l<String, Unit> interfaceC21233l = this.f77110c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0687e0(interfaceC21233l, 13);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280i, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C23984R1.m30321b(C23398c.m29691a(R.drawable.upsell_close_btn, interfaceC25604n2, 6), null, null, this.f77111d, interfaceC25604n2, 56, 4);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
