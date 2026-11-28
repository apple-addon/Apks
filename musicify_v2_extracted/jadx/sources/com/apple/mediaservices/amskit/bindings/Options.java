package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::CampaignAttributionTask")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class Options extends Pointer {
    static {
        Loader.load();
    }

    public Options(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef(true) Options options);

    @ByVal
    @ByPtr
    @SharedPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @Const
    public native BagService getBagService();

    @ByVal
    @SharedPtr
    public native IHandlerAdaptor getHandler();

    @Cast({"bool"})
    public native boolean getIgnoreMarketing();

    @ByRef
    @Const
    public native AMSURL getURL();

    @ByRef
    @Name({"operator ="})
    public native Options put(@ByRef(true) Options options);

    public Options(@ByRef(true) Options options) {
        super((Pointer) null);
        allocate(options);
    }
}
