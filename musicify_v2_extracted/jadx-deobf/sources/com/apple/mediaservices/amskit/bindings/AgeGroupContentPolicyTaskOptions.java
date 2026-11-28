package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::AgeGroupContentPolicyTask::Options"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AgeGroupContentPolicyTaskOptions extends Pointer {
    static {
        Loader.load();
    }

    public AgeGroupContentPolicyTaskOptions(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef(true) AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptions);

    @ByRef
    @SharedPtr
    @Const
    @ByPtr
    public native MediaAccountAdaptor getAccount();

    @ByRef
    @Const
    public native BagService getBagService();

    @Cast({"AMSCore::AgeGroupContentPolicyMediaType"})
    public native byte getMediaType();

    @ByRef
    @Name({"operator ="})
    public native AgeGroupContentPolicyTaskOptions put(@ByRef(true) AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptions);

    public AgeGroupContentPolicyTaskOptions(@ByRef(true) AgeGroupContentPolicyTaskOptions ageGroupContentPolicyTaskOptions) {
        super((Pointer) null);
        allocate(ageGroupContentPolicyTaskOptions);
    }
}
