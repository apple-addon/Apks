package com.apple.mediaservices.amskit.bindings.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/ContentRatingHelpers.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0087 ¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "hasValue", "", "rating", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "valueOrDefault", "", "defaultValue", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentRatingHelpers extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers r0 = new com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ratings.ContentRatingHelpers.INSTANCE = r0
            return
    }

    private ContentRatingHelpers() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"contentRatingHasValue"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native boolean hasValue(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ContentRating r0);

    @org.bytedeco.javacpp.annotation.Name({"contentRatingValueOrDefault"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native long valueOrDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.ContentRating r0, long r1);
}
