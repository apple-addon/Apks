package com.apple.android.music.p586ui.modal;

import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p377S.InterfaceC5577b1;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15470v implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f52404a;

    public C15470v(Context context) {
        this.f52404a = context;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5577b1 TextButton = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String string = this.f52404a.getString(R.string.cancel);
            C19981l.m26524f(string, "getString(...)");
            C23995S5.m30325b(string, null, 0L, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 261118);
        }
        return Unit.f64582a;
    }
}
