package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Expected<std::string, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExpectedString extends com.apple.mediaservices.amskit.bindings.NativeExpected<java.lang.String> {
    public ExpectedString(com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public ExpectedString(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpectedError<std::string, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpected<std::string, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("")
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::moveValue<std::string, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.StdString
    public static native java.lang.String takeValue(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedString r0);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.Name({"has_value"})
    public native boolean hasValue();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public /* bridge */ /* synthetic */ java.lang.String value() {
            r0 = this;
            java.lang.String r0 = r0.value2()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    /* JADX INFO: renamed from: value, reason: avoid collision after fix types in other method */
    public java.lang.String value2() {
            r0 = this;
            java.lang.String r0 = takeValue(r0)
            return r0
    }
}
