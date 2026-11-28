package com.apple.android.music.foothill.javanative;

import kotlin.Metadata;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtrPtr;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class FPDIInterface {

    /* JADX INFO: renamed from: a */
    public static final Companion f44337a = new Companion(0);

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"FPDIInterfacePublic.h", "FPDIStructuresPublic.h"}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u0010\u0010\u000fJ\"\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0015\u0010\u0013J\"\u0010\u0017\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0017\u0010\u0013J:\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b\u001d\u0010\u001eJD\u0010$\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00042\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b$\u0010%J,\u0010(\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u001f2\u0006\u0010'\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b(\u0010)JD\u0010.\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\u001f2\u0006\u0010+\u001a\u00020\u00042\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b.\u0010%J\u001a\u0010/\u001a\u00020\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00042\b\b\u0001\u00101\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b2\u00103J\u0018\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204H\u0086 ¢\u0006\u0004\b6\u00107¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;", "", "<init>", "()V", "", "type", "Lorg/bytedeco/javacpp/IntPointer;", "major", "minor", "revision", "FPDIGetVersion", "(ILorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;", "attr", "FPDIAttrInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;)I", "FPDIAttrDestroy", "privacyLevel", "FPDIAttrSetPrivacyLevel", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;I)I", "attestationMode", "FPDIAttrSetAttestationMode", "primeMode", "FPDIAttrSetPrimeMode", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;", "session", "Lorg/bytedeco/javacpp/BytePointer;", "initRequest", "initRequestLength", "FPDICreate", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "", "initResponse", "initResponseLength", "setupRequest", "setupRequestLength", "FPDIInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "setupResponse", "setupResponseLength", "FPDISetup", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BI)I", "message", "messageLength", "signature", "signatureLength", "FPDISign", "FPDIDestroy", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;)I", "data", "FPDIDataDestroy", "(Lorg/bytedeco/javacpp/BytePointer;)I", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;", "functionPointerTable", "FPDIPlatformInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;)I", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i10) {
            this();
        }

        public final native int FPDIAttrDestroy(@Cast({"FPDIAttrRef *"}) @ByPtrPtr FPDIAttrRef attr);

        public final native int FPDIAttrInit(@Cast({"FPDIAttrRef *"}) @ByPtrPtr FPDIAttrRef attr);

        public final native int FPDIAttrSetAttestationMode(FPDIAttrRef attr, @Cast({"FPDIAttestationMode"}) int attestationMode);

        public final native int FPDIAttrSetPrimeMode(FPDIAttrRef attr, @Cast({"FPDIPrimeMode"}) int primeMode);

        public final native int FPDIAttrSetPrivacyLevel(FPDIAttrRef attr, @Cast({"FPDIPrivacyLevel"}) int privacyLevel);

        public final native int FPDICreate(@Cast({"FPDIContextRef *"}) @ByPtrPtr FPDIContextRef session, FPDIAttrRef attr, @Cast({"FPDIDataRef *"}) @ByPtrPtr BytePointer initRequest, @Cast({"UInt32*"}) IntPointer initRequestLength);

        public final native int FPDIDataDestroy(@Cast({"FPDIDataRef *"}) @ByPtrPtr BytePointer data);

        public final native int FPDIDestroy(@Cast({"FPDIContextRef *"}) @ByPtrPtr FPDIContextRef session);

        public final native int FPDIGetVersion(@Cast({"FPDIVersionType"}) int type, @Cast({"UInt32*"}) IntPointer major, @Cast({"UInt32*"}) IntPointer minor, @Cast({"UInt32*"}) IntPointer revision);

        public final native int FPDIInit(FPDIContextRef session, @Cast({"UInt8 *"}) byte[] initResponse, int initResponseLength, @Cast({"FPDIDataRef *"}) @ByPtrPtr BytePointer setupRequest, @Cast({"UInt32*"}) IntPointer setupRequestLength);

        public final native int FPDIPlatformInit(FPDIFunctionPointers functionPointerTable);

        public final native int FPDISetup(FPDIContextRef session, @Cast({"UInt8 *"}) byte[] setupResponse, int setupResponseLength);

        public final native int FPDISign(FPDIContextRef session, @Cast({"UInt8 *"}) byte[] message, int messageLength, @Cast({"FPDIDataRef *"}) @ByPtrPtr BytePointer signature, @Cast({"UInt32*"}) IntPointer signatureLength);

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"FPDIAttrRef"})
    public static final class FPDIAttrRef extends Pointer {
        public FPDIAttrRef() {
            allocate();
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"FPDIContextRef"})
    public static final class FPDIContextRef extends Pointer {
        public FPDIContextRef() {
            allocate();
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Platform(include = {"FPDI3PLibraryInterface.h"}, link = {"storeapi"})
    @Namespace("")
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0087 J\u0013\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\nH\u0087 ¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getPlatformID", "value", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;", "getDRMLicenseChallenge", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;", "PlatformIDCallback", "DRMLicenseChallengeCallback", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"FPDIFunctionPointers"})
    public static final class FPDIFunctionPointers extends Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J0\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "", "pushBox", "Lorg/bytedeco/javacpp/BytePointer;", "pushBoxSize", "drmLicenseChallenge", "drmLicenseChallengeSize", "Lorg/bytedeco/javacpp/IntPointer;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static abstract class DRMLicenseChallengeCallback extends FunctionPointer {
            public DRMLicenseChallengeCallback() {
                allocate();
            }

            public final native void allocate();

            public abstract int call(@Cast({"UInt8 *"}) BytePointer pushBox, int pushBoxSize, @Cast({"UInt8 *"}) BytePointer drmLicenseChallenge, IntPointer drmLicenseChallengeSize);
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J\u001c\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "", "uniqueId", "Lorg/bytedeco/javacpp/BytePointer;", "uniqueIdLength", "Lorg/bytedeco/javacpp/IntPointer;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static abstract class PlatformIDCallback extends FunctionPointer {
            public PlatformIDCallback() {
                allocate();
            }

            public final native void allocate();

            public abstract int call(@Cast({"UInt8 *"}) BytePointer uniqueId, IntPointer uniqueIdLength);
        }

        public FPDIFunctionPointers() {
            allocate();
        }

        private final native void allocate();

        @MemberSetter
        public final native void getDRMLicenseChallenge(@Cast({"fpdi_function_pointer_get_drm_license_challenge*"}) DRMLicenseChallengeCallback value);

        @MemberSetter
        public final native void getPlatformID(@Cast({"fpdi_function_pointer_get_platform_id*"}) PlatformIDCallback value);
    }
}
