package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class FPDIInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.foothill.javanative.FPDIInterface.Companion f43123a = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {"FPDIInterfacePublic.h", "FPDIStructuresPublic.h"}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fH\u0086 ¢\u0006\u0004\b\u0010\u0010\u000fJ\"\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0012\u0010\u0013J\"\u0010\u0015\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0015\u0010\u0013J\"\u0010\u0017\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u0016\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0017\u0010\u0013J:\u0010\u001d\u001a\u00020\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\f2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b\u001d\u0010\u001eJD\u0010$\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\u00042\n\b\u0001\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010#\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b$\u0010%J,\u0010(\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010&\u001a\u0004\u0018\u00010\u001f2\u0006\u0010'\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b(\u0010)JD\u0010.\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0001\u0010*\u001a\u0004\u0018\u00010\u001f2\u0006\u0010+\u001a\u00020\u00042\n\b\u0001\u0010,\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010-\u001a\u0004\u0018\u00010\u0006H\u0086 ¢\u0006\u0004\b.\u0010%J\u001a\u0010/\u001a\u00020\u00042\b\b\u0001\u0010\u0019\u001a\u00020\u0018H\u0086 ¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00042\b\b\u0001\u00101\u001a\u00020\u001aH\u0086 ¢\u0006\u0004\b2\u00103J\u0018\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204H\u0086 ¢\u0006\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$Companion;", "", "<init>", "()V", "", "type", "Lorg/bytedeco/javacpp/IntPointer;", "major", "minor", "revision", "FPDIGetVersion", "(ILorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;Lorg/bytedeco/javacpp/IntPointer;)I", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;", "attr", "FPDIAttrInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;)I", "FPDIAttrDestroy", "privacyLevel", "FPDIAttrSetPrivacyLevel", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;I)I", "attestationMode", "FPDIAttrSetAttestationMode", "primeMode", "FPDIAttrSetPrimeMode", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;", "session", "Lorg/bytedeco/javacpp/BytePointer;", "initRequest", "initRequestLength", "FPDICreate", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "", "initResponse", "initResponseLength", "setupRequest", "setupRequestLength", "FPDIInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I", "setupResponse", "setupResponseLength", "FPDISetup", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;[BI)I", "message", "messageLength", "signature", "signatureLength", "FPDISign", "FPDIDestroy", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;)I", "data", "FPDIDataDestroy", "(Lorg/bytedeco/javacpp/BytePointer;)I", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;", "functionPointerTable", "FPDIPlatformInit", "(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;)I", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final native int FPDIAttrDestroy(@org.bytedeco.javacpp.annotation.Cast({"FPDIAttrRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r1);

        public final native int FPDIAttrInit(@org.bytedeco.javacpp.annotation.Cast({"FPDIAttrRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r1);

        public final native int FPDIAttrSetAttestationMode(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r1, @org.bytedeco.javacpp.annotation.Cast({"FPDIAttestationMode"}) int r2);

        public final native int FPDIAttrSetPrimeMode(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r1, @org.bytedeco.javacpp.annotation.Cast({"FPDIPrimeMode"}) int r2);

        public final native int FPDIAttrSetPrivacyLevel(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r1, @org.bytedeco.javacpp.annotation.Cast({"FPDIPrivacyLevel"}) int r2);

        public final native int FPDICreate(@org.bytedeco.javacpp.annotation.Cast({"FPDIContextRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r1, com.apple.android.music.foothill.javanative.FPDIInterface.FPDIAttrRef r2, @org.bytedeco.javacpp.annotation.Cast({"FPDIDataRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r4);

        public final native int FPDIDataDestroy(@org.bytedeco.javacpp.annotation.Cast({"FPDIDataRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r1);

        public final native int FPDIDestroy(@org.bytedeco.javacpp.annotation.Cast({"FPDIContextRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r1);

        public final native int FPDIGetVersion(@org.bytedeco.javacpp.annotation.Cast({"FPDIVersionType"}) int r1, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r2, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r3, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r4);

        public final native int FPDIInit(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r1, @org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) byte[] r2, int r3, @org.bytedeco.javacpp.annotation.Cast({"FPDIDataRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r5);

        public final native int FPDIPlatformInit(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIFunctionPointers r1);

        public final native int FPDISetup(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r1, @org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) byte[] r2, int r3);

        public final native int FPDISign(com.apple.android.music.foothill.javanative.FPDIInterface.FPDIContextRef r1, @org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) byte[] r2, int r3, @org.bytedeco.javacpp.annotation.Cast({"FPDIDataRef *"}) @org.bytedeco.javacpp.annotation.ByPtrPtr org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.Cast({"UInt32*"}) org.bytedeco.javacpp.IntPointer r5);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIAttrRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"FPDIAttrRef"})
    public static final class FPDIAttrRef extends org.bytedeco.javacpp.Pointer {
        public FPDIAttrRef() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 ¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIContextRef;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"FPDIContextRef"})
    public static final class FPDIContextRef extends org.bytedeco.javacpp.Pointer {
        public FPDIContextRef() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {"FPDI3PLibraryInterface.h"}, link = {"storeapi"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0087 J\u0013\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\u0007\u001a\u00020\nH\u0087 ¨\u0006\r"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "getPlatformID", "value", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;", "getDRMLicenseChallenge", "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;", "PlatformIDCallback", "DRMLicenseChallengeCallback", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"FPDIFunctionPointers"})
    public static final class FPDIFunctionPointers extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J0\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "", "pushBox", "Lorg/bytedeco/javacpp/BytePointer;", "pushBoxSize", "drmLicenseChallenge", "drmLicenseChallengeSize", "Lorg/bytedeco/javacpp/IntPointer;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class DRMLicenseChallengeCallback extends org.bytedeco.javacpp.FunctionPointer {
            public DRMLicenseChallengeCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            public final native void allocate();

            public abstract int call(@org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) org.bytedeco.javacpp.BytePointer r1, int r2, @org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) org.bytedeco.javacpp.BytePointer r3, org.bytedeco.javacpp.IntPointer r4);
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J\u001c\u0010\u0006\u001a\u00020\u00072\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH&¨\u0006\f"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;", "Lorg/bytedeco/javacpp/FunctionPointer;", "<init>", "()V", "allocate", "", "call", "", "uniqueId", "Lorg/bytedeco/javacpp/BytePointer;", "uniqueIdLength", "Lorg/bytedeco/javacpp/IntPointer;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class PlatformIDCallback extends org.bytedeco.javacpp.FunctionPointer {
            public PlatformIDCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            public final native void allocate();

            public abstract int call(@org.bytedeco.javacpp.annotation.Cast({"UInt8 *"}) org.bytedeco.javacpp.BytePointer r1, org.bytedeco.javacpp.IntPointer r2);
        }

        public FPDIFunctionPointers() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();

        @org.bytedeco.javacpp.annotation.MemberSetter
        public final native void getDRMLicenseChallenge(@org.bytedeco.javacpp.annotation.Cast({"fpdi_function_pointer_get_drm_license_challenge*"}) com.apple.android.music.foothill.javanative.FPDIInterface.FPDIFunctionPointers.DRMLicenseChallengeCallback r1);

        @org.bytedeco.javacpp.annotation.MemberSetter
        public final native void getPlatformID(@org.bytedeco.javacpp.annotation.Cast({"fpdi_function_pointer_get_platform_id*"}) com.apple.android.music.foothill.javanative.FPDIInterface.FPDIFunctionPointers.PlatformIDCallback r1);
    }

    static {
            com.apple.android.music.foothill.javanative.FPDIInterface$Companion r0 = new com.apple.android.music.foothill.javanative.FPDIInterface$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.foothill.javanative.FPDIInterface.f43123a = r0
            return
    }
}
