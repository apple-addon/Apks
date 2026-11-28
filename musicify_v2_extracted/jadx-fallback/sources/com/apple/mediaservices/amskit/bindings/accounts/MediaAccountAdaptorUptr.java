package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"IMediaAccount"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toShared", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaAccountAdaptorUptr extends org.bytedeco.javacpp.Pointer {
    public MediaAccountAdaptorUptr() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor toShared() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r0.from(r1)
            return r1
    }
}
