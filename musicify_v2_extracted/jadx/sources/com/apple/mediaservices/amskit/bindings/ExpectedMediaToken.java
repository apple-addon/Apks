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
@Name({"AMSCore::Expected<AMSCore::MediaToken, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMediaToken extends NativeExpected<MediaToken> {
    public ExpectedMediaToken(MediaToken mediaToken) {
        allocate(mediaToken);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::MediaToken, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::MediaToken, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) MediaToken mediaToken);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::MediaToken, AMSCore::Error>"})
    @Namespace("")
    public static native MediaToken takeValue(@ByRef(true) ExpectedMediaToken expectedMediaToken);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MediaToken value() {
        return takeValue(this);
    }

    public ExpectedMediaToken(Error error) {
        allocate(error);
    }
}
