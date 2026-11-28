package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.network.IHandlerAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::CampaignAttributionTask")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class OptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public OptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal AMSURL amsurl, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService);

    private native void allocate(@ByVal AMSURL amsurl, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @Cast({"bool"}) boolean z10);

    private native void allocate(@ByRef @Const Options options);

    @ByRef(true)
    public native Options build();

    @ByRef
    @Const
    public native Options peek();

    @ByRef
    public native OptionsBuilder withHandler(@ByVal @SharedPtr IHandlerAdaptor iHandlerAdaptor);

    public OptionsBuilder(@ByVal AMSURL amsurl, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @Cast({"bool"}) boolean z10) {
        super((Pointer) null);
        allocate(amsurl, mediaAccountAdaptor, bagService, z10);
    }

    public OptionsBuilder(@ByVal AMSURL amsurl, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService) {
        super((Pointer) null);
        allocate(amsurl, mediaAccountAdaptor, bagService);
    }

    public OptionsBuilder(@ByRef @Const Options options) {
        super((Pointer) null);
        allocate(options);
    }
}
