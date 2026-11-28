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
@Name({"AMSCore::Expected<AMSCore::MediaArtwork::Color, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMediaArtworkColor extends NativeExpected<MediaArtwork.Color> {
    public ExpectedMediaArtworkColor(MediaArtwork.Color color) {
        allocate(color);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::MediaArtwork::Color, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::MediaArtwork::Color, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) MediaArtwork.Color color);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::MediaArtwork::Color, AMSCore::Error>"})
    @Namespace("")
    public static native MediaArtwork.Color takeValue(@ByRef(true) ExpectedMediaArtworkColor expectedMediaArtworkColor);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MediaArtwork.Color value() {
        return takeValue(this);
    }

    public ExpectedMediaArtworkColor(Error error) {
        allocate(error);
    }
}
