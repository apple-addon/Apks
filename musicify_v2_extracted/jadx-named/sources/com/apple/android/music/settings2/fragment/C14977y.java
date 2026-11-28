package com.apple.android.music.settings2.fragment;

import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C14977y extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        ((DownloadedMusicViewModel) this.receiver).deleteSelected();
        return Unit.f64582a;
    }
}
