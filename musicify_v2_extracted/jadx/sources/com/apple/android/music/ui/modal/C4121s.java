package com.apple.android.music.ui.modal;

import S.InterfaceC2050b1;
import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4121s implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f51013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f51014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f51015c;

    public C4121s(Context context, String str, boolean z10) {
        this.f51013a = str;
        this.f51014b = context;
        this.f51015c = z10;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        long jA;
        InterfaceC2050b1 TextButton = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String string = this.f51013a;
            if (string == null) {
                string = this.f51014b.getString(R.string.ok);
                kotlin.jvm.internal.l.f(string, "getString(...)");
            }
            if (this.f51015c) {
                interfaceC6988n2.P(-896555500);
                jA = p411u1.a.a(interfaceC6988n2, R.color.destructive_action_text_color);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-896442908);
                jA = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35623J;
                interfaceC6988n2.J();
            }
            S5.b(string, null, jA, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 261114);
        }
        return Unit.f62964a;
    }
}
