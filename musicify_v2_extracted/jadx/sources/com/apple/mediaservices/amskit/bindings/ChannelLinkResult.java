package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::ChannelLinkTask")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ChannelLinkResult extends Pointer {
    static {
        Loader.load();
    }

    public ChannelLinkResult(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @OptionalStringAdapter String str, @ByVal ChannelLinkParams channelLinkParams, @StdString String str2, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal StringSet stringSet);

    private native void allocate(@ByVal @OptionalStringAdapter String str, @ByVal ChannelLinkParams channelLinkParams, @StdString BytePointer bytePointer, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal StringSet stringSet);

    @ByRef
    @Const
    @OptionalStringAdapter
    public native String getChannelCustomerId();

    @ByRef
    @Const
    public native ChannelLinkParams getLinkParams();

    @StdString
    public native BytePointer getProductCode();

    @ByRef
    @Const
    public native AMSAnyMapImpl getResponse();

    @ByRef
    @Const
    public native StringSet getSupplementaryFields();

    public ChannelLinkResult(@ByVal @OptionalStringAdapter String str, @ByVal ChannelLinkParams channelLinkParams, @StdString BytePointer bytePointer, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal StringSet stringSet) {
        super((Pointer) null);
        allocate(str, channelLinkParams, bytePointer, aMSAnyMapImpl, stringSet);
    }

    public ChannelLinkResult(@ByVal @OptionalStringAdapter String str, @ByVal ChannelLinkParams channelLinkParams, @StdString String str2, @ByVal AMSAnyMapImpl aMSAnyMapImpl, @ByVal StringSet stringSet) {
        super((Pointer) null);
        allocate(str, channelLinkParams, str2, aMSAnyMapImpl, stringSet);
    }
}
