package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/FairPlay/FairPlayCoreProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\t\u0010\u0006\u001a\u00020\u0007H\u0097 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getDeviceType", "Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IFairPlayCoreProvider"})
public class FairPlayCoreProviderImpl extends org.bytedeco.javacpp.Pointer {
    public FairPlayCoreProviderImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIFairPlayCoreProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.Const({false, false, true})
    public native com.apple.mediaservices.amskit.bindings.ExpectedInteger getDeviceType();
}
