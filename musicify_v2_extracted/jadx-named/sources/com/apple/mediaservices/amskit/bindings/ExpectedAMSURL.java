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
@Name({"AMSCore::Expected<AMSCore::URL, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAMSURL extends NativeExpected<AMSURL> {
    public ExpectedAMSURL(AMSURL amsurl) {
        allocate(amsurl);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::URL, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AMSURL amsurl);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::URL, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::URL, AMSCore::Error>"})
    @Namespace("")
    public static native AMSURL takeValue(@ByRef(true) ExpectedAMSURL expectedAMSURL);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AMSURL value() {
        return takeValue(this);
    }

    public ExpectedAMSURL(Error error) {
        allocate(error);
    }
}
