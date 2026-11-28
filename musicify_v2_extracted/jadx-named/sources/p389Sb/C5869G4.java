package p389Sb;

import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p064Ck.C0660H;
import p151H0.C1852h;
import p151H0.C1853i;
import p293O.InterfaceC4259v1;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p477X.C7513A;
import p477X.C7541d;
import p568bc.C9927l;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.G4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5869G4 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f19760a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f19761b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5876H4 f19762c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f19763d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC4259v1 f19764e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<MediaEntity> f19765f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f19766g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f19767h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, ClickEvent.ClickTargetType, Unit> f19768j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f19769k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f19770l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ float f19771x;

    public C5869G4(float f10, C7541d c7541d, C5876H4 c5876h4, float f11, InterfaceC4259v1 interfaceC4259v1, List list, int i10, String str, InterfaceC21238q interfaceC21238q, InterfaceC21237p interfaceC21237p, boolean z10, float f12) {
        this.f19760a = f10;
        this.f19761b = c7541d;
        this.f19762c = c5876h4;
        this.f19763d = f11;
        this.f19764e = interfaceC4259v1;
        this.f19765f = list;
        this.f19766g = i10;
        this.f19767h = str;
        this.f19768j = interfaceC21238q;
        this.f19769k = interfaceC21237p;
        this.f19770l = z10;
        this.f19771x = f12;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C4276e.b bVar = InterfaceC4274c.a.f14529j;
            C5559T0 c5559t0M8144b = C5550O0.m8144b(this.f19760a, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 10);
            interfaceC25604n2.mo31810P(-1680982577);
            List<MediaEntity> list = this.f19765f;
            boolean zMo31797C = interfaceC25604n2.mo31797C(list);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C0660H(list, 1);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C1852h c1852hM3073c = C1853i.m3073c(-945719059, true, new C5862F4(this.f19766g, this.f19765f, this.f19767h, this.f19768j, this.f19769k, this.f19770l, this.f19771x), interfaceC25604n2);
            C5876H4 c5876h4 = this.f19762c;
            C7513A.m9964a(this.f19761b, null, c5559t0M8144b, c5876h4, 0, this.f19763d, bVar, this.f19764e, false, (InterfaceC21233l) objMo31795A, null, null, null, c1852hM3073c, interfaceC25604n2, 1572864, 15122);
        }
        return Unit.f64582a;
    }
}
