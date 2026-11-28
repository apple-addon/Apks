package com.apple.android.medialibrary.javanative.medialibrary.query.params;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"ContentRestrictions.h"}, link = {"medialibrarycore"})
@Name({"mlcore::ContentRestrictions"})
@Namespace("")
public class ContentRestrictionsNative extends Pointer {
    public ContentRestrictionsNative() {
        allocate();
    }

    private native void allocate();

    public native boolean restrictEroticContent();

    public native boolean restrictExplicitLyrics();

    public native int restrictedMoviesRank();

    public native int restrictedTVShowsRank();

    public native void setRestrictEroticContent(boolean z10);

    public native void setRestrictExplicitLyrics(boolean z10);

    public native void setRestrictedMoviesRank(@Cast({"mlcore::TrackContentRating"}) int i10);

    public native void setRestrictedTVShowsRank(@Cast({"mlcore::TrackContentRatingRank"}) int i10);
}
