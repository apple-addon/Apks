package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Finance/FinanceRequestHandler.hpp", "AMSKit/Android/library/src/main/cpp/VirtualizeClassUtils.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0097 J\u0013\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\u0010H\u0097 J\u0013\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\f\u001a\u00020\u0013H\u0097 J\u0013\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0097 ¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "allocate", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"FinanceRequestHandler"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class FinanceRequestHandlerAdaptor extends com.apple.mediaservices.amskit.network.IHandlerAdaptor {
    public FinanceRequestHandlerAdaptor(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            return
    }

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aFinanceRequestHandler>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false)
    public native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthentication(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1);

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false)
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialog(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1);

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual
    public native com.apple.mediaservices.amskit.bindings.UnitTask handleOpenUrl(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::PageRequestResult>")
    @org.bytedeco.javacpp.annotation.Virtual(subclasses = false)
    public native com.apple.mediaservices.amskit.bindings.PageRequestResultTask handlePageRequest(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.PageRequest r1);
}
