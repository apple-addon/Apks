package com.apple.mediaservices.amskit.bindings.accounts;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"IMediaAccount"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toShared", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaAccountAdaptorUptr extends Pointer {
    public final MediaAccountAdaptor toShared() {
        return MediaAccountAdaptor.INSTANCE.from(this);
    }
}
