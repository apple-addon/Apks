package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {})
@org.bytedeco.javacpp.annotation.Namespace("")
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AnyMapReferenceWrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "get", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"::std::reference_wrapper<const AMSCore::AnyMap>"})
public final class AnyMapReferenceWrapper extends org.bytedeco.javacpp.Pointer {
    public AnyMapReferenceWrapper() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @com.apple.mediaservices.amskit.bindings.DangerousSharedMemoryApi
    public final native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl get();
}
