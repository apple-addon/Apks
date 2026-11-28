package com.apple.android.music.player2;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: renamed from: com.apple.android.music.player2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13967h<T> implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13965g f48711a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f48712b;

    public C13967h(C13965g c13965g, String str) {
        this.f48711a = c13965g;
        this.f48712b = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        boolean z10;
        int iCompare = this.f48711a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        String languageTag = ((MediaPlayerTrackInfo) t10).getLanguageTag();
        boolean z11 = false;
        String str = this.f48712b;
        if (languageTag != null) {
            C19981l.m26522d(str);
            if (C1732w.m2973E(languageTag, str, true)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z10);
        String languageTag2 = ((MediaPlayerTrackInfo) t9).getLanguageTag();
        if (languageTag2 != null) {
            C19981l.m26522d(str);
            if (C1732w.m2973E(languageTag2, str, true)) {
                z11 = true;
            }
        }
        return C13017o.m16732g(boolValueOf, Boolean.valueOf(z11));
    }
}
