package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;
import p149Gj.C1732w;

/* JADX INFO: renamed from: com.apple.android.music.player2.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13965g<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f48699a;

    public C13965g(String str) {
        this.f48699a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        String languageTag = ((MediaPlayerTrackInfo) t10).getLanguageTag();
        String str = this.f48699a;
        return C13017o.m16732g(Boolean.valueOf(C1732w.m2980y(str, languageTag, true)), Boolean.valueOf(C1732w.m2980y(str, ((MediaPlayerTrackInfo) t9).getLanguageTag(), true)));
    }
}
