package p567b9;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4303q;
import p377S.InterfaceC5512A;
import p389Sb.C5952S4;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p920w0.C24022W4;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b9.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9905z implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC9903x f36135a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24022W4 f36136b;

    public C9905z(AbstractC9903x abstractC9903x, C24022W4 c24022w4) {
        this.f36135a = abstractC9903x;
        this.f36136b = c24022w4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21222a interfaceC21222a;
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.t_and_c_send_email);
            AbstractC9903x abstractC9903x = this.f36135a;
            boolean z10 = ((String) abstractC9903x.f36126g.getValue()) != null;
            String str = (String) abstractC9903x.f36126g.getValue();
            interfaceC25604n2.mo31810P(616357121);
            if (str == null) {
                interfaceC21222a = null;
            } else {
                interfaceC25604n2.mo31810P(-2112916168);
                boolean zMo31809O = interfaceC25604n2.mo31809O(abstractC9903x);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C9904y(abstractC9903x, 0, this.f36136b);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
            }
            InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
            interfaceC25604n2.mo31804J();
            C5952S4.m8363a(null, strM6520s, null, z10, false, false, false, interfaceC21222a2, null, null, interfaceC25604n2, 0, 885);
        }
        return Unit.f64582a;
    }
}
