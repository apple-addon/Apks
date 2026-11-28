package com.apple.android.music.settings2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p089E1.C0953M;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14976x extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
        int i10 = DownloadedMusicFragment.f50731b;
        if (downloadedMusicFragment.isAdded()) {
            C0953M.m1666g(downloadedMusicFragment).m6721f();
        }
        return Unit.f64582a;
    }
}
