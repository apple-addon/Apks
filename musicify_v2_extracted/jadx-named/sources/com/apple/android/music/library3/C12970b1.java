package com.apple.android.music.library3;

import com.apple.android.music.R;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p437V.InterfaceC6950v;
import p568bc.C9916a;
import p568bc.C9922g;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12970b1 implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f45799a;

    public C12970b1(String str) {
        this.f45799a = str;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6950v item = interfaceC6950v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(ExtensionsKt.m19296b(InterfaceC4280i.a.f14547a, "recently_added_header", interfaceC25604n2), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.padding_14), 5);
            C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36252f.m24823d(interfaceC25604n2);
            C23995S5.m30325b(this.f45799a, interfaceC4280iM8152j, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 131064);
        }
        return Unit.f64582a;
    }
}
