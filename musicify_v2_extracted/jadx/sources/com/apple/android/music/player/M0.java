package com.apple.android.music.player;

import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 extends Sh.b {
    @Override // p522zh.o
    public final void onError(Throwable e10) {
        kotlin.jvm.internal.l.g(e10, "e");
        L0 l10 = L0.f45981a;
        e10.getMessage();
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(Object obj) {
        SVMediaError svMediaError = (SVMediaError) obj;
        kotlin.jvm.internal.l.g(svMediaError, "svMediaError");
        L0 l10 = L0.f45981a;
        Objects.toString(svMediaError.code());
    }
}
