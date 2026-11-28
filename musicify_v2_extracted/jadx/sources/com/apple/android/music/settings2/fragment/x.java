package com.apple.android.music.settings2.fragment;

import E1.M;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
        int i10 = DownloadedMusicFragment.f49362b;
        if (downloadedMusicFragment.isAdded()) {
            M.g(downloadedMusicFragment).f();
        }
        return Unit.f62964a;
    }
}
