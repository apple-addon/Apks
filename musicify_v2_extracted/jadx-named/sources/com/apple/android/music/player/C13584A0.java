package com.apple.android.music.player;

import com.apple.android.medialibrary.results.SVMediaError;
import p394Sh.AbstractC6206b;

/* JADX INFO: renamed from: com.apple.android.music.player.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13584A0 extends AbstractC6206b {
    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable th2) {
        th2.toString();
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(Object obj) {
        ((SVMediaError) obj).code().toString();
    }
}
