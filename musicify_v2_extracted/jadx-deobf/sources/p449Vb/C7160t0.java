package p449Vb;

import bi.C10076o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1343z;
import p377S.InterfaceC5512A;
import p377S.InterfaceC5635v;
import p388Sa.C5778O;
import p388Sa.C5796d0;
import p389Sb.C6160v2;
import p389Sb.C6164w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7160t0 implements InterfaceC21238q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24374a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24375b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24376c;

    public /* synthetic */ C7160t0(Object obj, int i10, Object obj2) {
        this.f24374a = i10;
        this.f24375b = obj;
        this.f24376c = obj2;
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    @Override // p803oi.InterfaceC21238q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f24374a) {
            case 0:
                InterfaceC5635v BoxWithConstraints = (InterfaceC5635v) obj;
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj2;
                int iIntValue = ((Number) obj3).intValue();
                C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((iIntValue & 6) == 0) {
                    iIntValue |= interfaceC25604n.mo31809O(BoxWithConstraints) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && interfaceC25604n.mo31820j()) {
                    interfaceC25604n.mo31803I();
                } else {
                    C6160v2.m8450a((String) this.f24375b, (String) this.f24376c, BoxWithConstraints.mo8236d(), null, interfaceC25604n, 0);
                }
                return Unit.f64582a;
            default:
                InterfaceC5512A GroupedSection = (InterfaceC5512A) obj;
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                C19981l.m26525g(GroupedSection, "$this$GroupedSection");
                if ((iIntValue2 & 17) == 16 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    C5796d0 c5796d0 = (C5796d0) this.f24375b;
                    int i10 = 0;
                    for (Object obj4 : (Iterable) c5796d0.f19526g) {
                        int i11 = i10 + 1;
                        if (i10 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        C5778O c5778o = (C5778O) obj4;
                        ?? r10 = c5796d0.f19526g;
                        boolean z10 = r10.size() > 1;
                        interfaceC25604n2.mo31810P(-1711866194);
                        boolean zMo31809O = interfaceC25604n2.mo31809O(c5778o);
                        C6164w c6164w = (C6164w) this.f24376c;
                        boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(c6164w);
                        Object objMo31795A = interfaceC25604n2.mo31795A();
                        if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C1343z(c5778o, 2, c6164w);
                            interfaceC25604n2.mo31830t(objMo31795A);
                        }
                        interfaceC25604n2.mo31804J();
                        AccountSettingsSubscriptionFragmentKt.m18990c(c5778o, z10, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
                        interfaceC25604n2.mo31810P(2066961222);
                        if (i10 != C10076o.m14389s(r10)) {
                            AccountSettingsSubscriptionFragmentKt.m18991d(interfaceC25604n2, 0);
                        }
                        interfaceC25604n2.mo31804J();
                        i10 = i11;
                    }
                }
                return Unit.f64582a;
        }
    }
}
