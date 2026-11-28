package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Marketing/FetchMarketingItemTask.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/MarketingItemTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "options", "Lcom/apple/mediaservices/amskit/bindings/FetchMarketingItemTaskOptions;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"FetchMarketingItemTask"})
public final class FetchMarketingItemTaskBindings extends Pointer {
    public static final FetchMarketingItemTaskBindings INSTANCE = new FetchMarketingItemTaskBindings();

    private FetchMarketingItemTaskBindings() {
    }

    @ByVal
    public static final native MarketingItemTask perform(@ByVal Session session, @ByRef(true) FetchMarketingItemTaskOptions options);
}
