package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<std::shared_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedMediaAccountAdaptor extends NativeExpected<MediaAccountAdaptor> {
    public ExpectedMediaAccountAdaptor(MediaAccountAdaptor mediaAccountAdaptor) {
        allocate(mediaAccountAdaptor);
    }

    private native void allocate();

    @Name({"AMSCore::createSharedExpectedError<std::shared_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<std::shared_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) @SharedPtr("AMSCore::IMediaAccount") MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    @Namespace("")
    @SharedPtr("AMSCore::IMediaAccount")
    @Name({"AMSCore::moveValue<std::shared_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    public static native MediaAccountAdaptor takeValue(@ByRef(true) ExpectedMediaAccountAdaptor expectedMediaAccountAdaptor);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public MediaAccountAdaptor value() {
        return takeValue(this);
    }

    public ExpectedMediaAccountAdaptor() {
        allocate();
    }

    public ExpectedMediaAccountAdaptor(Error error) {
        allocate(error);
    }
}
