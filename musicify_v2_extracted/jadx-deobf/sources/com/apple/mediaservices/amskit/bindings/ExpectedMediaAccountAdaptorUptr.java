package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.UniquePtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMediaAccountAdaptorUptr extends NativeExpected<MediaAccountAdaptorUptr> {
    public ExpectedMediaAccountAdaptorUptr(MediaAccountAdaptorUptr mediaAccountAdaptorUptr) {
        allocate(mediaAccountAdaptorUptr);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @UniquePtr("AMSCore::IMediaAccount") MediaAccountAdaptorUptr mediaAccountAdaptorUptr);

    @ByVal
    @Namespace("")
    @UniquePtr("AMSCore::IMediaAccount")
    @Name({"AMSCore::moveValue<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    public static native MediaAccountAdaptorUptr takeValue(@ByRef(true) ExpectedMediaAccountAdaptorUptr expectedMediaAccountAdaptorUptr);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MediaAccountAdaptorUptr value() {
        return takeValue(this);
    }

    public ExpectedMediaAccountAdaptorUptr() {
        allocate();
    }

    public ExpectedMediaAccountAdaptorUptr(Error error) {
        allocate(error);
    }
}
