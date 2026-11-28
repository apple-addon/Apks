package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0097 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IInterruptHandler"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IInterruptHandlerAdaptor extends org.bytedeco.javacpp.Pointer {
    public IInterruptHandlerAdaptor() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIInterruptHandler>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialog(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask handleOpenUrl(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);
}
