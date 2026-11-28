package com.apple.android.music.player2;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import java.util.Comparator;

/* JADX INFO: renamed from: com.apple.android.music.player2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3991h<T> implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3990g f47425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f47426b;

    public C3991h(C3990g c3990g, String str) {
        this.f47425a = c3990g;
        this.f47426b = str;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t9, T t10) {
        boolean z10;
        int iCompare = this.f47425a.compare(t9, t10);
        if (iCompare != 0) {
            return iCompare;
        }
        String languageTag = ((MediaPlayerTrackInfo) t10).getLanguageTag();
        boolean z11 = false;
        String str = this.f47426b;
        if (languageTag != null) {
            kotlin.jvm.internal.l.d(str);
            if (Gj.w.E(languageTag, str, true)) {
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
            kotlin.jvm.internal.l.d(str);
            if (Gj.w.E(languageTag2, str, true)) {
                z11 = true;
            }
        }
        return com.apple.android.music.library3.librarypin.o.g(boolValueOf, Boolean.valueOf(z11));
    }
}
