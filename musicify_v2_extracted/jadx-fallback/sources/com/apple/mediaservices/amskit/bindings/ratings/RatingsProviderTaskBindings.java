package com.apple.mediaservices.amskit.bindings.ratings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Ratings/RatingsProviderTask.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/ratings/RatingsProviderTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getVideo", "Lcom/apple/mediaservices/amskit/bindings/RatingsStorefrontTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "storefront", "Lcom/apple/mediaservices/amskit/bindings/StringView;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"RatingsProviderTask"})
public final class RatingsProviderTaskBindings extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings r0 = new com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.ratings.RatingsProviderTaskBindings.INSTANCE = r0
            return
    }

    private RatingsProviderTaskBindings() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    public static final native com.apple.mediaservices.amskit.bindings.RatingsStorefrontTask getVideo(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r2);
}
