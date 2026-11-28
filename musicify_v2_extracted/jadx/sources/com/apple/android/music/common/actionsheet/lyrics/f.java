package com.apple.android.music.common.actionsheet.lyrics;

import android.content.DialogInterface;
import com.apple.android.music.common.T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0<p308oi.a<Object>> f41077a;

    public f(T0<p308oi.a<Object>> t9) {
        this.f41077a = t9;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        p308oi.a<Object> aVar;
        if (i10 != -1 || (aVar = this.f41077a.f40704c) == null) {
            return;
        }
        aVar.invoke();
    }
}
