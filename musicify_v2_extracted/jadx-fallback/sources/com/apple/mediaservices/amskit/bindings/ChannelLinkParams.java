package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore::ChannelLinkTask")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ChannelLinkParams extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ChannelLinkParams() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public ChannelLinkParams(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public ChannelLinkParams(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedChannelLinkParams make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedChannelLinkParams make(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean empty();

    @org.bytedeco.javacpp.annotation.Optional
    public native com.apple.mediaservices.amskit.bindings.StringView getAdamId();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getLinkParamsString();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ChannelLinkParams getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = new com.apple.mediaservices.amskit.bindings.ChannelLinkParams
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r1 = (com.apple.mediaservices.amskit.bindings.ChannelLinkParams) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Optional
    public native com.apple.mediaservices.amskit.bindings.StringView getToken();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.ChannelLinkParams position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = (com.apple.mediaservices.amskit.bindings.ChannelLinkParams) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.ChannelLinkParams r0 = r0.position(r1)
            return r0
    }
}
