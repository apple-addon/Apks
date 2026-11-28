package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::AgeGroupContentPolicyTask::OptionsBuilder"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeGroupContentPolicyTaskOptionsBuilder extends Pointer {
    static {
        Loader.load();
    }

    public AgeGroupContentPolicyTaskOptionsBuilder(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @Cast({"AMSCore::AgeGroupContentPolicyMediaType"}) byte b10);

    @ByRef(true)
    public native AgeGroupContentPolicyTaskOptions build();

    @ByRef
    @Const
    public native AgeGroupContentPolicyTaskOptions peek();

    public AgeGroupContentPolicyTaskOptionsBuilder(@ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal BagService bagService, @Cast({"AMSCore::AgeGroupContentPolicyMediaType"}) byte b10) {
        super((Pointer) null);
        allocate(mediaAccountAdaptor, bagService, b10);
    }
}
