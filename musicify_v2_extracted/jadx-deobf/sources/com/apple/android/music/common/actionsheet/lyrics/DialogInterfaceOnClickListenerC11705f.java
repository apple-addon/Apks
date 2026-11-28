package com.apple.android.music.common.actionsheet.lyrics;

import android.content.DialogInterface;
import com.apple.android.music.common.C11590T0;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.lyrics.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogInterfaceOnClickListenerC11705f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11590T0<InterfaceC21222a<Object>> f42269a;

    public DialogInterfaceOnClickListenerC11705f(C11590T0<InterfaceC21222a<Object>> c11590t0) {
        this.f42269a = c11590t0;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        InterfaceC21222a<Object> interfaceC21222a;
        if (i10 != -1 || (interfaceC21222a = this.f42269a.f41892c) == null) {
            return;
        }
        interfaceC21222a.invoke();
    }
}
