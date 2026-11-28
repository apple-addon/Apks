package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p418U.InterfaceC6518d;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: Sb.i2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6069i2 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CharSequence f20468a;

    public C6069i2(CharSequence charSequence) {
        this.f20468a = charSequence;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "preference_summary", interfaceC25604n2), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8));
            C23995S5.m30326c((C25672c) this.f20468a, interfaceC4280iM8149g, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 262136);
        }
        return Unit.f64582a;
    }
}
