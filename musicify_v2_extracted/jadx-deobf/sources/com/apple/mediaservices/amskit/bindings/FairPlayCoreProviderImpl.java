package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/FairPlay/FairPlayCoreProvider.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J\t\u0010\u0006\u001a\u00020\u0007H\u0097 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayCoreProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getDeviceType", "Lcom/apple/mediaservices/amskit/bindings/ExpectedInteger;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IFairPlayCoreProvider"})
public class FairPlayCoreProviderImpl extends Pointer {
    public FairPlayCoreProviderImpl() {
        allocate();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIFairPlayCoreProvider>"})
    @SharedPtr
    private final native void allocate();

    @ByVal
    @NoException(true)
    @Virtual(true)
    @Const({false, false, true})
    public native ExpectedInteger getDeviceType();
}
