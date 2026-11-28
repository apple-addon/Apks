package com.apple.mediaservices.amskit.authentication;

import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.DialogRequest;
import com.apple.mediaservices.amskit.bindings.DialogResultTask;
import com.apple.mediaservices.amskit.bindings.NativeLibraryConfig;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\tH\u0097 J\u0013\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0097 ¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/IInterruptHandlerAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "handleDialog", "Lcom/apple/mediaservices/amskit/bindings/DialogResultTask;", "request", "Lcom/apple/mediaservices/amskit/bindings/DialogRequest;", "handleOpenUrl", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "url", "Lcom/apple/mediaservices/amskit/bindings/AMSURL;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IInterruptHandler"})
@Properties(inherit = {NativeLibraryConfig.class})
public class IInterruptHandlerAdaptor extends Pointer {
    public IInterruptHandlerAdaptor() {
        allocate();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIInterruptHandler>"})
    @SharedPtr
    public final native void allocate();

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::DialogResult>")
    @Virtual(true)
    public native DialogResultTask handleDialog(@ByVal DialogRequest request);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask handleOpenUrl(@ByVal AMSURL url);
}
