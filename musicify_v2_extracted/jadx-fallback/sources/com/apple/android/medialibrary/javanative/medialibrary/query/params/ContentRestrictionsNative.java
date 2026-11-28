package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ContentRestrictions.h"}, link = {"medialibrarycore"})
@org.bytedeco.javacpp.annotation.Name({"mlcore::ContentRestrictions"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class ContentRestrictionsNative extends org.bytedeco.javacpp.Pointer {
    public ContentRestrictionsNative() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private native void allocate();

    public native boolean restrictEroticContent();

    public native boolean restrictExplicitLyrics();

    public native int restrictedMoviesRank();

    public native int restrictedTVShowsRank();

    public native void setRestrictEroticContent(boolean r1);

    public native void setRestrictExplicitLyrics(boolean r1);

    public native void setRestrictedMoviesRank(@org.bytedeco.javacpp.annotation.Cast({"mlcore::TrackContentRating"}) int r1);

    public native void setRestrictedTVShowsRank(@org.bytedeco.javacpp.annotation.Cast({"mlcore::TrackContentRatingRank"}) int r1);
}
