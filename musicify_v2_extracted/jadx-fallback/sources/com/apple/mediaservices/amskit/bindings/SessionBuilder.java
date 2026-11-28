package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSKit")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class SessionBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public SessionBuilder() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public SessionBuilder(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public SessionBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.SessionBuilder getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.SessionBuilder r0 = new com.apple.mediaservices.amskit.bindings.SessionBuilder
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.SessionBuilder r1 = (com.apple.mediaservices.amskit.bindings.SessionBuilder) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.SessionBuilder r0 = r0.getPointer(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedSession make(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r11, java.lang.String r12, java.lang.String r13, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r14, @org.bytedeco.javacpp.annotation.Cast({"uint8_t"}) byte r15, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r16);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedSession make(@org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r5, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r6, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r7, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r8, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r9, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r10, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r11, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r12, @org.bytedeco.javacpp.annotation.Cast({"const char*"}) org.bytedeco.javacpp.BytePointer r13, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r14, @org.bytedeco.javacpp.annotation.Cast({"uint8_t"}) byte r15, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r16);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.SessionBuilder position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.SessionBuilder r0 = (com.apple.mediaservices.amskit.bindings.SessionBuilder) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.SessionBuilder r0 = r0.position(r1)
            return r0
    }

    public native void setAccountProvider(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl r1);

    public native void setExternalAppIntegrityProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider r1);

    public native void setFairPlayCoreProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.FairPlayCoreProviderImpl r1);

    public native void setFairPlayDeviceIdentityProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.FairPlayDeviceIdentityProviderImpl r1);

    public native void setHTTPProvider(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider r1);

    public native void setMescalProvider(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.MescalProviderImpl r1);
}
