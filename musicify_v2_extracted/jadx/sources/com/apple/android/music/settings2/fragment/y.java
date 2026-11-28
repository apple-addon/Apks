package com.apple.android.music.settings2.fragment;

import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        ((DownloadedMusicViewModel) this.receiver).deleteSelected();
        return Unit.f62964a;
    }
}
