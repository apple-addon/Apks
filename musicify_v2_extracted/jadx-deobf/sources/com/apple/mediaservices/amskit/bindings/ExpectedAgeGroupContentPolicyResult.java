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
@Name({"AMSCore::Expected<AMSCore::AgeGroupContentPolicyResult, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedAgeGroupContentPolicyResult extends NativeExpected<AgeGroupContentPolicyResult> {
    public ExpectedAgeGroupContentPolicyResult(AgeGroupContentPolicyResult ageGroupContentPolicyResult) {
        allocate(ageGroupContentPolicyResult);
    }

    @Name({"AMSCore::createSharedExpected<AMSCore::AgeGroupContentPolicyResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) AgeGroupContentPolicyResult ageGroupContentPolicyResult);

    @Name({"AMSCore::createSharedExpectedError<AMSCore::AgeGroupContentPolicyResult, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::AgeGroupContentPolicyResult, AMSCore::Error>"})
    @Namespace("")
    public static native AgeGroupContentPolicyResult takeValue(@ByRef(true) ExpectedAgeGroupContentPolicyResult expectedAgeGroupContentPolicyResult);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public AgeGroupContentPolicyResult value() {
        return takeValue(this);
    }

    public ExpectedAgeGroupContentPolicyResult(Error error) {
        allocate(error);
    }
}
