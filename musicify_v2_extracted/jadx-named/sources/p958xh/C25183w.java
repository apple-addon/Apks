package p958xh;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p295O1.InterfaceC4289c;
import p438V0.InterfaceC6991f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25183w extends AbstractC19983n implements InterfaceC21238q<Integer, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25150P<Object> f85959a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4289c f85960b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f85961c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f85962d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC6991f0 f85963e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ long f85964f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f85965g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ float f85966h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ float f85967j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ C1852h f85968k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C1852h f85969l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25183w(C25150P c25150p, InterfaceC4289c interfaceC4289c, float f10, boolean z10, InterfaceC6991f0 interfaceC6991f0, long j10, long j11, float f11, float f12, C1852h c1852h, C1852h c1852h2) {
        super(3);
        this.f85959a = c25150p;
        this.f85960b = interfaceC4289c;
        this.f85961c = f10;
        this.f85962d = z10;
        this.f85963e = interfaceC6991f0;
        this.f85964f = j10;
        this.f85965g = j11;
        this.f85966h = f11;
        this.f85967j = f12;
        this.f85968k = c1852h;
        this.f85969l = c1852h2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
        int iIntValue = num.intValue();
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 14) == 0) {
            iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 4 : 2;
        }
        if ((iIntValue2 & 91) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31836z(-1811412425);
            C25150P<Object> c25150p = this.f85959a;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c25150p) | interfaceC25604n2.mo31815e(iIntValue);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C25180t(c25150p, iIntValue);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31808N();
            C25549S c25549s = C25555V.f87862a;
            interfaceC25604n2.mo31798D((InterfaceC21222a) objMo31795A);
            C25151Q<Object> c25151q = c25150p.f85823a;
            interfaceC25604n2.mo31836z(-1811412120);
            boolean zMo31815e = interfaceC25604n2.mo31815e(iIntValue);
            InterfaceC4289c interfaceC4289c = this.f85960b;
            boolean zMo31809O2 = zMo31815e | interfaceC25604n2.mo31809O(interfaceC4289c) | interfaceC25604n2.mo31809O(c25150p);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C25182v(iIntValue, interfaceC4289c, c25150p);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31808N();
            C25148N.m31285c(c25151q, (InterfaceC21233l) objMo31795A2, this.f85961c, this.f85962d, this.f85963e, this.f85964f, this.f85965g, this.f85966h, this.f85967j, this.f85968k, this.f85969l, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
