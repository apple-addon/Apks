package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Expected<double, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ExpectedDouble extends com.apple.mediaservices.amskit.bindings.NativeExpected<java.lang.Double> {
    public ExpectedDouble(com.apple.mediaservices.amskit.bindings.Error r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    public ExpectedDouble(java.lang.Double r3) {
            r2 = this;
            r2.<init>()
            double r0 = r3.doubleValue()
            r2.allocate(r0)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpected<double, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) double r1);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::createSharedExpectedError<double, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.Error r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"AMSCore::moveValue<double, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static native double takeValue(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedDouble r0);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @org.bytedeco.javacpp.annotation.Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public java.lang.Double value() {
            r2 = this;
            double r0 = takeValue(r2)
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public /* bridge */ /* synthetic */ java.lang.Double value() {
            r0 = this;
            java.lang.Double r0 = r0.value()
            return r0
    }
}
