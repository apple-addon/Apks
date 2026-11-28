package com.apple.android.music.ui.modal;

import S.InterfaceC2050b1;
import android.content.Context;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.S5;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4127v implements p308oi.q<InterfaceC2050b1, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f51027a;

    public C4127v(Context context) {
        this.f51027a = context;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2050b1 interfaceC2050b1, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2050b1 TextButton = interfaceC2050b1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(TextButton, "$this$TextButton");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String string = this.f51027a.getString(R.string.cancel);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            S5.b(string, null, 0L, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, null, interfaceC6988n2, 0, 0, 261118);
        }
        return Unit.f62964a;
    }
}
