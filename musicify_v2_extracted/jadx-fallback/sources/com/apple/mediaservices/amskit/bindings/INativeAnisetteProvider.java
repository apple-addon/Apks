package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class INativeAnisetteProvider extends org.bytedeco.javacpp.Pointer {
    public static final long AnisetteV15DefaultMachineAccount = 0;
    public static final long AnisetteV30DefaultMachineAccount = 0;
    public static final long AnisetteV30DefaultMachineAccountQA1 = 0;
    public static final long AnisetteV30DefaultMachineAccountQA2 = 0;
    public static final byte disabled = 3;
    public static final byte none = 0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final byte f51803v1 = 1;
    public static final byte v1_5 = 2;
    public static final byte v3_0_prod = 4;
    public static final byte v3_0_qa1 = 5;
    public static final byte v3_0_qa2 = 6;

    /* JADX INFO: compiled from: MusicApp */
    public static class OTPResponse extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public OTPResponse() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public OTPResponse(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public OTPResponse(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = r0.getPointer(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.DataBuffer mid();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse mid(com.apple.mediaservices.amskit.bindings.DataBuffer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.DataBuffer otp();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse otp(com.apple.mediaservices.amskit.bindings.DataBuffer r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.OTPResponse) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$OTPResponse r0 = r0.position(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class StartProvisionResponse extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public StartProvisionResponse() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public StartProvisionResponse(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public StartProvisionResponse(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.DataBuffer cpim();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse cpim(com.apple.mediaservices.amskit.bindings.DataBuffer r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$StartProvisionResponse r0 = r0.position(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::ADISessionId"})
        public native long sessionId();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.StartProvisionResponse sessionId(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SyncResponse extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public SyncResponse() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public SyncResponse(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public SyncResponse(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = new com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r1 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = r0.getPointer(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.DataBuffer mid();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse mid(com.apple.mediaservices.amskit.bindings.DataBuffer r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = (com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider$SyncResponse r0 = r0.position(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.DataBuffer srm();

        public native com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.SyncResponse srm(com.apple.mediaservices.amskit.bindings.DataBuffer r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            long r0 = AnisetteV15DefaultMachineAccount()
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV15DefaultMachineAccount = r0
            long r0 = AnisetteV30DefaultMachineAccount()
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccount = r0
            long r0 = AnisetteV30DefaultMachineAccountQA1()
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA1 = r0
            long r0 = AnisetteV30DefaultMachineAccountQA2()
            com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA2 = r0
            return
    }

    public INativeAnisetteProvider() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public INativeAnisetteProvider(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"const std::uint64_t"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native long AnisetteV15DefaultMachineAccount();

    @org.bytedeco.javacpp.annotation.Cast({"const std::uint64_t"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native long AnisetteV30DefaultMachineAccount();

    @org.bytedeco.javacpp.annotation.Cast({"const std::uint64_t"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native long AnisetteV30DefaultMachineAccountQA1();

    @org.bytedeco.javacpp.annotation.Cast({"const std::uint64_t"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native long AnisetteV30DefaultMachineAccountQA2();

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void dispose(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"dispose"})
    public native void disposeNormally(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ExpectedUnit eraseProvisioning(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"eraseProvisioning"})
    public native com.apple.mediaservices.amskit.bindings.ExpectedUnit eraseProvisioningNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ExpectedUnit finishProvisioning(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"finishProvisioning"})
    public native com.apple.mediaservices.amskit.bindings.ExpectedUnit finishProvisioningNormally(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse request(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"request"})
    public native com.apple.mediaservices.amskit.bindings.ExpectedOTPResponse requestNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse startProvisioning(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"startProvisioning"})
    public native com.apple.mediaservices.amskit.bindings.ExpectedStartProvisionResponse startProvisioningNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse synchronize(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"synchronize"})
    public native com.apple.mediaservices.amskit.bindings.ExpectedSyncResponse synchronizeNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r3);
}
