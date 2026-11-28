package com.apple.mediaservices.amskit.network;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.AuthenticateRequest;
import com.apple.mediaservices.amskit.bindings.AuthenticateResultTask;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import com.apple.mediaservices.amskit.bindings.PageRequest;
import com.apple.mediaservices.amskit.bindings.PageRequestResultTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Finance/FinanceRequestHandler.hpp", "AMSKit/Android/library/src/main/cpp/VirtualizeClassUtils.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0097 J\u0013\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\f\u001a\u00020\u0010H\u0097 J\u0013\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\f\u001a\u00020\u0013H\u0097 J\u0013\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0097 ¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/network/FinanceRequestHandlerAdaptor;", "Lcom/apple/mediaservices/amskit/network/IHandlerAdaptor;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSKit;)V", "allocate", "", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleAuthentication", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateResultTask;", "Lcom/apple/mediaservices/amskit/bindings/AuthenticateRequest;", "handlePageRequest", "Lcom/apple/mediaservices/amskit/bindings/PageRequestResultTask;", "Lcom/apple/mediaservices/amskit/bindings/PageRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"FinanceRequestHandler"})
@Properties(inherit = {NativeLibraryConfig.class})
public class FinanceRequestHandlerAdaptor extends IHandlerAdaptor {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinanceRequestHandlerAdaptor(AMSKit amsKit) {
        super(amsKit);
        C19981l.m26525g(amsKit, "amsKit");
    }

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aFinanceRequestHandler>"})
    @SharedPtr
    public native void allocate(@ByVal Session session);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::AuthenticateResult>")
    @Virtual(subclasses = false)
    public native AuthenticateResultTask handleAuthentication(@ByVal AuthenticateRequest request);

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @ByVal
    @StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @Virtual(subclasses = false)
    public native DialogResultTask handleDialog(@ByVal DialogRequest request);

    @Override // com.apple.mediaservices.amskit.network.IHandlerAdaptor
    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual
    public native UnitTask handleOpenUrl(@ByVal AMSURL url);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::PageRequestResult>")
    @Virtual(subclasses = false)
    public native PageRequestResultTask handlePageRequest(@ByVal PageRequest request);
}
