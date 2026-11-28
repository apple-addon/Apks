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
@Name({"AMSCore::Expected<AMSCore::RatingsStorefront, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedRatingsStorefront extends NativeExpected<RatingsStorefront> {
    public ExpectedRatingsStorefront(RatingsStorefront ratingsStorefront) {
        allocate(ratingsStorefront);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::RatingsStorefront, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::RatingsStorefront, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) RatingsStorefront ratingsStorefront);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::RatingsStorefront, AMSCore::Error>"})
    @Namespace("")
    public static native RatingsStorefront takeValue(@ByRef(true) ExpectedRatingsStorefront expectedRatingsStorefront);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public RatingsStorefront value() {
        return takeValue(this);
    }

    public ExpectedRatingsStorefront(Error error) {
        allocate(error);
    }
}
