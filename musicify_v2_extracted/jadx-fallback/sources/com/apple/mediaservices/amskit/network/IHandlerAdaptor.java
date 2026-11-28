package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::ExecuteHTTPRequestTask")
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0097 J\u0013\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0097 ¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "allocate", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IHandler"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IHandlerAdaptor extends org.bytedeco.javacpp.Pointer {
    public IHandlerAdaptor(com.apple.mediaservices.amskit.AMSKit r2) {
            r1 = this;
            java.lang.String r0 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.Session r2 = r2.getSessionOrThrow()
            r1.allocate(r2)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aExecuteHTTPRequestTask_0003a_0003aIHandler>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @org.bytedeco.javacpp.annotation.Virtual
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialog(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual
    public native com.apple.mediaservices.amskit.bindings.UnitTask handleOpenUrl(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);
}
