package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore::ChannelLinkTask")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ChannelLinkParams extends Pointer {
    static {
        Loader.load();
    }

    public ChannelLinkParams(Pointer pointer) {
        super(pointer);
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByVal
    public static native ExpectedChannelLinkParams make(@StdString String str);

    @ByVal
    public static native ExpectedChannelLinkParams make(@StdString BytePointer bytePointer);

    @Cast({"bool"})
    public native boolean empty();

    @Optional
    public native StringView getAdamId();

    @StdString
    public native BytePointer getLinkParamsString();

    @Optional
    public native StringView getToken();

    public ChannelLinkParams(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ChannelLinkParams getPointer(long j10) {
        return (ChannelLinkParams) new ChannelLinkParams(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public ChannelLinkParams position(long j10) {
        return (ChannelLinkParams) super.position(j10);
    }

    public ChannelLinkParams() {
        super((Pointer) null);
        allocate();
    }
}
