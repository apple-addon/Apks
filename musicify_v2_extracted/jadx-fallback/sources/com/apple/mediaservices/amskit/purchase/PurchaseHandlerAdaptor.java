package com.apple.mediaservices.amskit.purchase;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::PurchaseTask")
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u001d\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\b\u001a\u00020\u000e2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 ¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "options", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IHandler"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class PurchaseHandlerAdaptor extends org.bytedeco.javacpp.Pointer {
    public PurchaseHandlerAdaptor() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aPurchaseTask_0003a_0003aIHandler>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AuthenticateResultTask handleAuthentication(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AuthenticateRequest r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::PurchaseTask::Options") com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.DialogResultTask handleDialog(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DialogRequest r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::PurchaseTask::Options") com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask handleOpenUrl(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::PurchaseTask::Options") com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions r2);
}
