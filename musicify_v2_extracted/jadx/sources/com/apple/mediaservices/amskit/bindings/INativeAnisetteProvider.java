package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class INativeAnisetteProvider extends Pointer {
    public static final long AnisetteV15DefaultMachineAccount;
    public static final long AnisetteV30DefaultMachineAccount;
    public static final long AnisetteV30DefaultMachineAccountQA1;
    public static final long AnisetteV30DefaultMachineAccountQA2;
    public static final byte disabled = 3;
    public static final byte none = 0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final byte f51803v1 = 1;
    public static final byte v1_5 = 2;
    public static final byte v3_0_prod = 4;
    public static final byte v3_0_qa1 = 5;
    public static final byte v3_0_qa2 = 6;

    /* JADX INFO: compiled from: MusicApp */
    public static class OTPResponse extends Pointer {
        static {
            Loader.load();
        }

        public OTPResponse() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        @ByRef
        public native DataBuffer mid();

        public native OTPResponse mid(DataBuffer dataBuffer);

        @ByRef
        public native DataBuffer otp();

        public native OTPResponse otp(DataBuffer dataBuffer);

        public OTPResponse(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public OTPResponse getPointer(long j10) {
            return (OTPResponse) new OTPResponse(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public OTPResponse position(long j10) {
            return (OTPResponse) super.position(j10);
        }

        public OTPResponse(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class StartProvisionResponse extends Pointer {
        static {
            Loader.load();
        }

        public StartProvisionResponse() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        @ByRef
        public native DataBuffer cpim();

        public native StartProvisionResponse cpim(DataBuffer dataBuffer);

        @Cast({"AMSCore::INativeAnisetteProvider::ADISessionId"})
        public native long sessionId();

        public native StartProvisionResponse sessionId(long j10);

        public StartProvisionResponse(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public StartProvisionResponse getPointer(long j10) {
            return (StartProvisionResponse) new StartProvisionResponse(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public StartProvisionResponse position(long j10) {
            return (StartProvisionResponse) super.position(j10);
        }

        public StartProvisionResponse(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class SyncResponse extends Pointer {
        static {
            Loader.load();
        }

        public SyncResponse() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        @ByRef
        public native DataBuffer mid();

        public native SyncResponse mid(DataBuffer dataBuffer);

        @ByRef
        public native DataBuffer srm();

        public native SyncResponse srm(DataBuffer dataBuffer);

        public SyncResponse(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public SyncResponse getPointer(long j10) {
            return (SyncResponse) new SyncResponse(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public SyncResponse position(long j10) {
            return (SyncResponse) super.position(j10);
        }

        public SyncResponse(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
        AnisetteV15DefaultMachineAccount = AnisetteV15DefaultMachineAccount();
        AnisetteV30DefaultMachineAccount = AnisetteV30DefaultMachineAccount();
        AnisetteV30DefaultMachineAccountQA1 = AnisetteV30DefaultMachineAccountQA1();
        AnisetteV30DefaultMachineAccountQA2 = AnisetteV30DefaultMachineAccountQA2();
    }

    public INativeAnisetteProvider() {
        super((Pointer) null);
        allocate();
    }

    @Cast({"const std::uint64_t"})
    @MemberGetter
    public static native long AnisetteV15DefaultMachineAccount();

    @Cast({"const std::uint64_t"})
    @MemberGetter
    public static native long AnisetteV30DefaultMachineAccount();

    @Cast({"const std::uint64_t"})
    @MemberGetter
    public static native long AnisetteV30DefaultMachineAccountQA1();

    @Cast({"const std::uint64_t"})
    @MemberGetter
    public static native long AnisetteV30DefaultMachineAccountQA2();

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aINativeAnisetteProvider>"})
    @SharedPtr
    private native void allocate();

    @ByVal
    @Virtual(true)
    public native void dispose(@Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long j10);

    @ByVal
    @Name({"dispose"})
    public native void disposeNormally(@Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long j10);

    @ByVal
    @Virtual(true)
    public native ExpectedUnit eraseProvisioning(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @Name({"eraseProvisioning"})
    public native ExpectedUnit eraseProvisioningNormally(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @Virtual(true)
    public native ExpectedUnit finishProvisioning(@Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long j10, @ByVal DataBufferView dataBufferView, @ByVal DataBufferView dataBufferView2);

    @ByVal
    @Name({"finishProvisioning"})
    public native ExpectedUnit finishProvisioningNormally(@Cast({"AMSCore::IAnisetteProvider::ADISessionId"}) long j10, @ByVal DataBufferView dataBufferView, @ByVal DataBufferView dataBufferView2);

    @ByVal
    @Virtual(true)
    public native ExpectedOTPResponse request(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @Name({"request"})
    public native ExpectedOTPResponse requestNormally(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @Virtual(true)
    public native ExpectedStartProvisionResponse startProvisioning(@Cast({"std::uint64_t"}) long j10, @ByVal DataBufferView dataBufferView);

    @ByVal
    @Name({"startProvisioning"})
    public native ExpectedStartProvisionResponse startProvisioningNormally(@Cast({"std::uint64_t"}) long j10, @ByVal DataBufferView dataBufferView);

    @ByVal
    @Virtual(true)
    public native ExpectedSyncResponse synchronize(@Cast({"std::uint64_t"}) long j10, @ByVal DataBufferView dataBufferView);

    @ByVal
    @Name({"synchronize"})
    public native ExpectedSyncResponse synchronizeNormally(@Cast({"std::uint64_t"}) long j10, @ByVal DataBufferView dataBufferView);

    public INativeAnisetteProvider(Pointer pointer) {
        super(pointer);
    }
}
