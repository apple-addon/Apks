package com.apple.mediaservices.amskit.bindings.ratings;

import com.apple.mediaservices.amskit.bindings.ContentRating;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/ContentRatingHelpers.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001b\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0087 ¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ratings/ContentRatingHelpers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "hasValue", "", "rating", "Lcom/apple/mediaservices/amskit/bindings/ContentRating;", "valueOrDefault", "", "defaultValue", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContentRatingHelpers extends Pointer {
    public static final ContentRatingHelpers INSTANCE = new ContentRatingHelpers();

    private ContentRatingHelpers() {
    }

    @Name({"contentRatingHasValue"})
    @NoException(true)
    public static final native boolean hasValue(@ByRef @Const ContentRating rating);

    @Name({"contentRatingValueOrDefault"})
    @NoException(true)
    public static final native long valueOrDefault(@ByRef @Const ContentRating rating, long defaultValue);
}
