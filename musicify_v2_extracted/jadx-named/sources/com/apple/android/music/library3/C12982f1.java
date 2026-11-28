package com.apple.android.music.library3;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p389Sb.C5958T3;
import p418U.InterfaceC6518d;
import p568bc.C9927l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12982f1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20704w f45854a;

    public C12982f1(C20704w c20704w) {
        this.f45854a = c20704w;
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
            C5958T3.m8364a(C5550O0.m8150h(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2), C4303q.m6520s(interfaceC25604n2, R.string.setting_library), false, true, this.f45854a, interfaceC25604n2, 3456, 0);
        }
        return Unit.f64582a;
    }
}
