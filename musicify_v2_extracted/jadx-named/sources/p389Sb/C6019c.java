package p389Sb;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4294h;
import p295O1.C4296j;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5589f1;
import p377S.InterfaceC5635v;
import p419U0.C6544d;
import p438V0.C7017y;
import p539a0.C8364g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p837qi.C22829a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6019c implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5966U4 f20312H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ EnumC4300n f20313L;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f20314a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f20315b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4289c f20316c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21222a<Unit> f20317d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f20318e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f20319f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C6544d f20320g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f20321h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f20322j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ float f20323k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C7017y f20324l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C4294h f20325x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ C8364g f20326y;

    public C6019c(float f10, float f11, InterfaceC4289c interfaceC4289c, InterfaceC21222a interfaceC21222a, String str, String str2, C6544d c6544d, float f12, float f13, float f14, C7017y c7017y, C4294h c4294h, C8364g c8364g, C5966U4 c5966u4, EnumC4300n enumC4300n) {
        this.f20314a = f10;
        this.f20315b = f11;
        this.f20316c = interfaceC4289c;
        this.f20317d = interfaceC21222a;
        this.f20318e = str;
        this.f20319f = str2;
        this.f20320g = c6544d;
        this.f20321h = f12;
        this.f20322j = f13;
        this.f20323k = f14;
        this.f20324l = c7017y;
        this.f20325x = c4294h;
        this.f20326y = c8364g;
        this.f20312H = c5966u4;
        this.f20313L = enumC4300n;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5635v BoxWithConstraints = interfaceC5635v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float fMo8236d = BoxWithConstraints.mo8236d() * this.f20314a;
            float f10 = this.f20315b;
            float f11 = fMo8236d - (2 * f10);
            EnumC4300n enumC4300n = EnumC4300n.Ltr;
            EnumC4300n enumC4300n2 = this.f20313L;
            InterfaceC4289c interfaceC4289c = this.f20316c;
            float fMo6312A1 = enumC4300n2 == enumC4300n ? interfaceC4289c.mo6312A1((BoxWithConstraints.mo8236d() - fMo8236d) + f10) : interfaceC4289c.mo6312A1(f10);
            InterfaceC4280i interfaceC4280iMo8226a = BoxWithConstraints.mo8226a(InterfaceC4280i.a.f14547a, InterfaceC4274c.a.f14522c);
            interfaceC25604n2.mo31810P(-270440553);
            final C6544d c6544d = this.f20320g;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c6544d);
            final float f12 = this.f20321h;
            boolean zMo31814d = zMo31809O | interfaceC25604n2.mo31814d(f12);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31814d || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.b
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC4289c offset = (InterfaceC4289c) obj;
                        C19981l.m26525g(offset, "$this$offset");
                        return new C4296j((((long) (offset.mo6324x0(f12) + C22829a.m29134b(c6544d.f22024d))) & 4294967295L) | (((long) 0) << 32));
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(C5550O0.m8152j(C5522D0.m8127a(interfaceC4280iMo8226a, (InterfaceC21233l) objMo31795A), 0.0f, 0.0f, this.f20315b, 0.0f, 11), f11);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (c6544d.m8822d() >> 32)) - fMo6312A1;
            float f13 = this.f20322j;
            C5844D0.m8321a(this.f20317d, this.f20318e, this.f20319f, Integer.valueOf(R.drawable.ic_classical_tooltip), interfaceC4280iM8208s, new C5934Q(fIntBitsToFloat, f13, this.f20323k), C5550O0.m8144b(0.0f, f13, 0.0f, 0.0f, 13), this.f20324l, this.f20325x, this.f20326y, this.f20312H, interfaceC25604n2, 0, 0);
        }
        return Unit.f64582a;
    }
}
