package com.apple.mediaservices.amskit.purchase;

import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AuthenticateRequest;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import com.apple.mediaservices.amskit.bindings.PurchaseTaskOptions;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::PurchaseTask")
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u001d\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\b\u001a\u00020\u000e2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u001d\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 ¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/purchase/PurchaseHandlerAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "options", "Lcom/apple/mediaservices/amskit/bindings/PurchaseTaskOptions;", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IHandler"})
@Properties(inherit = {NativeLibraryConfig.class})
public class PurchaseHandlerAdaptor extends Pointer {
    public PurchaseHandlerAdaptor() {
        allocate();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aPurchaseTask_0003a_0003aIHandler>"})
    @SharedPtr
    public final native void allocate();

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @Virtual(true)
    public native AuthenticateResultTask handleAuthentication(@ByVal AuthenticateRequest request, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @SharedPtr("const AMSCore::PurchaseTask::Options") PurchaseTaskOptions options);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @Virtual(true)
    public native DialogResultTask handleDialog(@ByVal DialogRequest request, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @SharedPtr("const AMSCore::PurchaseTask::Options") PurchaseTaskOptions options);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask handleOpenUrl(@ByVal AMSURL url, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::PurchaseTask::Options>"}) @SharedPtr("const AMSCore::PurchaseTask::Options") PurchaseTaskOptions options);
}
