package p581cb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p389Sb.C5883I4;
import p466W8.EnumC7426c;
import p550ab.AbstractC8472f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.G0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10180G0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC8472f.e f37280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f37281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<String, Unit> f37282c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21237p<Integer, List<? extends MediaEntity>, Unit> f37283d;

    public C10180G0(AbstractC8472f.e eVar, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, InterfaceC21237p interfaceC21237p) {
        this.f37280a = eVar;
        this.f37281b = interfaceC21233l;
        this.f37282c = interfaceC21233l2;
        this.f37283d = interfaceC21237p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21222a interfaceC21222a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            AbstractC8472f.e eVar = this.f37280a;
            String str = eVar.f29368a;
            EnumC7426c enumC7426c = EnumC7426c.f25139c;
            interfaceC25604n2.mo31810P(1944221411);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (eVar.f29371d) {
                interfaceC25604n2.mo31810P(1944223529);
                InterfaceC21233l<String, Unit> interfaceC21233l = this.f37281b;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(eVar);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C10176E0(interfaceC21233l, eVar);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC21222a = null;
            }
            InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1944228426);
            InterfaceC21233l<String, Unit> interfaceC21233l2 = this.f37282c;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l2);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C10178F0(interfaceC21233l2);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C5883I4.m8336a(null, str, null, eVar.f29369b, enumC7426c, 0, false, false, false, null, null, interfaceC21222a2, (InterfaceC21238q) objMo31795A2, this.f37283d, false, interfaceC25604n2, 196608, 0, 36813);
        }
        return Unit.f64582a;
    }
}
