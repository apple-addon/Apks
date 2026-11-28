package p869s7;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p559b1.C9743d;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: s7.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23111s implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f77163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f77164b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f77165c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f77166d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f77167e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C25665X f77168f;

    public C23111s(float f10, String str, long j10, float f11, String str2, C25665X c25665x) {
        this.f77163a = f10;
        this.f77164b = str;
        this.f77165c = j10;
        this.f77166d = f11;
        this.f77167e = str2;
        this.f77168f = c25665x;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i contentModifier = interfaceC4280i;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(contentModifier, "contentModifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(contentModifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8193d(contentModifier, 1.0f), this.f77163a, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18976e, InterfaceC4274c.a.f14530k, interfaceC25604n2, 54);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            C9743d c9743dM29694b = C23401f.m29694b(R.drawable.button_icon_play_knockout, interfaceC25604n2, 6);
            String str = this.f77164b;
            long j10 = this.f77165c;
            C23984R1.m30322c(c9743dM29694b, str, null, j10, interfaceC25604n2, 0, 4);
            C0953M.m1662c(C5589f1.m8208s(InterfaceC4280i.a.f14547a, this.f77166d), interfaceC25604n2);
            C23995S5.m30325b(this.f77167e, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f77168f, interfaceC25604n2, 0, 0, 131066);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
