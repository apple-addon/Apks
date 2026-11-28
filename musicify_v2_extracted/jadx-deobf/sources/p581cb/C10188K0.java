package p581cb;

import ai.C8537n;
import com.apple.android.music.playback.C13449BR;
import java.util.ArrayList;
import kotlin.Unit;
import p089E1.C0953M;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C5883I4;
import p418U.InterfaceC6518d;
import p466W8.EnumC7426c;
import p550ab.AbstractC8472f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10188K0 implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f37307a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f37308b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a f37309c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a f37310d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l f37311e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21238q f37312f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21237p f37313g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C10197P f37314h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21222a f37315j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21233l f37316k;

    public C10188K0(ArrayList arrayList, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, InterfaceC21222a interfaceC21222a3, InterfaceC21233l interfaceC21233l, InterfaceC21238q interfaceC21238q, InterfaceC21237p interfaceC21237p, C10197P c10197p, InterfaceC21222a interfaceC21222a4, InterfaceC21233l interfaceC21233l2) {
        this.f37307a = arrayList;
        this.f37308b = interfaceC21222a;
        this.f37309c = interfaceC21222a2;
        this.f37310d = interfaceC21222a3;
        this.f37311e = interfaceC21233l;
        this.f37312f = interfaceC21238q;
        this.f37313g = interfaceC21237p;
        this.f37314h = c10197p;
        this.f37315j = interfaceC21222a4;
        this.f37316k = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21239r
    public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int i10;
        InterfaceC21222a interfaceC21222a;
        InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
        }
        if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            AbstractC8472f abstractC8472f = (AbstractC8472f) this.f37307a.get(iIntValue);
            interfaceC25604n2.mo31810P(525578015);
            if (abstractC8472f instanceof AbstractC8472f.c) {
                interfaceC25604n2.mo31810P(-1507066689);
                C10190L0.m14714d(((AbstractC8472f.c) abstractC8472f).f29366a, this.f37308b, this.f37309c, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else if (abstractC8472f instanceof AbstractC8472f.d) {
                interfaceC25604n2.mo31810P(-1507057233);
                C10190L0.m14712b(this.f37310d, ((AbstractC8472f.d) abstractC8472f).f29367a, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                boolean z10 = abstractC8472f instanceof AbstractC8472f.a;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC21233l interfaceC21233l = this.f37311e;
                if (z10) {
                    interfaceC25604n2.mo31810P(526122901);
                    AbstractC8472f.a aVar2 = (AbstractC8472f.a) abstractC8472f;
                    String str = aVar2.f29361a;
                    EnumC7426c enumC7426c = EnumC7426c.f25137b;
                    interfaceC25604n2.mo31810P(-1507040164);
                    if (aVar2.f29364d) {
                        interfaceC25604n2.mo31810P(-1507038166);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(abstractC8472f);
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C10174D0(interfaceC21233l, (AbstractC8472f.a) abstractC8472f);
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        interfaceC21222a = (InterfaceC21222a) objMo31795A;
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC21222a = null;
                    }
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    interfaceC25604n2.mo31804J();
                    C5883I4.m8336a(null, str, null, aVar2.f29362b, enumC7426c, 0, false, false, false, null, null, interfaceC21222a2, this.f37312f, this.f37313g, false, interfaceC25604n2, 196608, 0, 36813);
                    interfaceC25604n2 = interfaceC25604n2;
                    C0953M.m1662c(C5589f1.m8195f(aVar, C10167A.f37229o), interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else if (abstractC8472f instanceof AbstractC8472f.e) {
                    interfaceC25604n2.mo31810P(526943378);
                    C25520F.m31681a(C5068n.f17229h.mo31680b(this.f37314h), C1853i.m3073c(1020492027, true, new C10180G0((AbstractC8472f.e) abstractC8472f, interfaceC21233l, this.f37316k, this.f37313g), interfaceC25604n2), interfaceC25604n2, 56);
                    C0953M.m1662c(C5589f1.m8195f(aVar, C10167A.f37229o), interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                } else if (abstractC8472f instanceof AbstractC8472f.b) {
                    interfaceC25604n2.mo31810P(-1506983973);
                    C10190L0.m14711a(this.f37315j, interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                } else {
                    if (!(abstractC8472f instanceof AbstractC8472f.f)) {
                        interfaceC25604n2.mo31810P(-1507066524);
                        interfaceC25604n2.mo31804J();
                        throw new C8537n();
                    }
                    interfaceC25604n2.mo31810P(-1506977797);
                    C10190L0.m14713c(interfaceC25604n2, 0);
                    interfaceC25604n2.mo31804J();
                }
            }
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
