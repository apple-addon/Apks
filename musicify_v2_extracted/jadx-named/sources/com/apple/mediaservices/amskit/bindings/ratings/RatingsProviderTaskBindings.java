package com.apple.mediaservices.amskit.bindings.ratings;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.mediaservices.amskit.bindings.BagService;
import com.apple.mediaservices.amskit.bindings.RatingsStorefrontTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.StringView;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Ratings/RatingsProviderTask.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 ¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/ratings/RatingsProviderTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "getVideo", "Lcom/apple/mediaservices/amskit/bindings/RatingsStorefrontTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", CastRemoteClient.STOREFRONT_KEY, "Lcom/apple/mediaservices/amskit/bindings/StringView;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"RatingsProviderTask"})
public final class RatingsProviderTaskBindings extends Pointer {
    public static final RatingsProviderTaskBindings INSTANCE = new RatingsProviderTaskBindings();

    private RatingsProviderTaskBindings() {
    }

    @ByVal
    @NoException(true)
    public static final native RatingsStorefrontTask getVideo(@ByVal Session session, @ByVal BagService bagService, @ByVal StringView storefront);
}
