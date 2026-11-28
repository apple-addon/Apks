package com.apple.android.music.p586ui.modal;

import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p368Rb.C5068n;
import p377S.InterfaceC5577b1;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p888u1.C23396a;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15464s implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f52390a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f52391b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f52392c;

    public C15464s(Context context, String str, boolean z10) {
        this.f52390a = str;
        this.f52391b = context;
        this.f52392c = z10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
        long jM29690a;
        InterfaceC5577b1 TextButton = interfaceC5577b1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String string = this.f52390a;
            if (string == null) {
                string = this.f52391b.getString(R.string.ok);
                C19981l.m26524f(string, "getString(...)");
            }
            if (this.f52392c) {
                interfaceC25604n2.mo31810P(-896555500);
                jM29690a = C23396a.m29690a(interfaceC25604n2, R.color.destructive_action_text_color);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-896442908);
                jM29690a = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                interfaceC25604n2.mo31804J();
            }
            C23995S5.m30325b(string, null, jM29690a, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, null, interfaceC25604n2, 0, 0, 261114);
        }
        return Unit.f64582a;
    }
}
