package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::ChannelLinkTask::ChannelLinkParams, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedChannelLinkParams extends NativeExpected<ChannelLinkParams> {
    public ExpectedChannelLinkParams(ChannelLinkParams channelLinkParams) {
        allocate(channelLinkParams);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::ChannelLinkTask::ChannelLinkParams, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) ChannelLinkParams channelLinkParams);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::ChannelLinkTask::ChannelLinkParams, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::ChannelLinkTask::ChannelLinkParams, AMSCore::Error>"})
    @Namespace("")
    public static native ChannelLinkParams takeValue(@ByRef(true) ExpectedChannelLinkParams expectedChannelLinkParams);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public ChannelLinkParams value() {
        return takeValue(this);
    }

    public ExpectedChannelLinkParams(Error error) {
        allocate(error);
    }
}
