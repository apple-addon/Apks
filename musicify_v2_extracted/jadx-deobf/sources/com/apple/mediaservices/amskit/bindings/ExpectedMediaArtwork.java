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
@Name({"AMSCore::Expected<AMSCore::MediaArtwork, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMediaArtwork extends NativeExpected<MediaArtwork> {
    public ExpectedMediaArtwork(MediaArtwork mediaArtwork) {
        allocate(mediaArtwork);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::MediaArtwork, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::MediaArtwork, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) MediaArtwork mediaArtwork);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::MediaArtwork, AMSCore::Error>"})
    @Namespace("")
    public static native MediaArtwork takeValue(@ByRef(true) ExpectedMediaArtwork expectedMediaArtwork);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MediaArtwork value() {
        return takeValue(this);
    }

    public ExpectedMediaArtwork(Error error) {
        allocate(error);
    }
}
