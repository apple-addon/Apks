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
@Name({"AMSCore::Expected<AMSCore::ChannelLinkTask::ChannelLinkResult, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedChannelLinkResult extends NativeExpected<ChannelLinkResult> {
    public ExpectedChannelLinkResult(ChannelLinkResult channelLinkResult) {
        allocate(channelLinkResult);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::ChannelLinkTask::ChannelLinkResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) ChannelLinkResult channelLinkResult);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::ChannelLinkTask::ChannelLinkResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::ChannelLinkTask::ChannelLinkResult, AMSCore::Error>"})
    @Namespace("")
    public static native ChannelLinkResult takeValue(@ByRef(true) ExpectedChannelLinkResult expectedChannelLinkResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public ChannelLinkResult value() {
        return takeValue(this);
    }

    public ExpectedChannelLinkResult(Error error) {
        allocate(error);
    }
}
