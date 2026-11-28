package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements android.content.DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.T0<p308oi.a<java.lang.Object>> f41077a;

    public f(com.apple.android.music.common.T0<p308oi.a<java.lang.Object>> r1) {
            r0 = this;
            r0.<init>()
            r0.f41077a = r1
            return
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(android.content.DialogInterface r1, int r2) {
            r0 = this;
            r1 = -1
            if (r2 != r1) goto Le
            com.apple.android.music.common.T0<oi.a<java.lang.Object>> r0 = r0.f41077a
            T r0 = r0.f40704c
            oi.a r0 = (p308oi.a) r0
            if (r0 == 0) goto Le
            r0.invoke()
        Le:
            return
    }
}
