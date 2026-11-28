package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Opaque;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AuthContext extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class CIP extends Pointer {
        static {
            Loader.load();
        }

        public CIP() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native CIP token(String str);

        @ByRef
        @OptionalStringAdapter
        public native String token();

        public CIP(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public CIP getPointer(long j10) {
            return (CIP) new CIP(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public CIP position(long j10) {
            return (CIP) super.position(j10);
        }

        public CIP(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Opaque
    public static class Organic extends Pointer {
        public Organic() {
            super((Pointer) null);
        }

        public Organic(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class PurchaseOrFreeTrial extends Pointer {
        static {
            Loader.load();
        }

        public PurchaseOrFreeTrial() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native PurchaseOrFreeTrial code(String str);

        @ByRef
        @OptionalStringAdapter
        public native String code();

        public PurchaseOrFreeTrial(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public PurchaseOrFreeTrial getPointer(long j10) {
            return (PurchaseOrFreeTrial) new PurchaseOrFreeTrial(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public PurchaseOrFreeTrial position(long j10) {
            return (PurchaseOrFreeTrial) super.position(j10);
        }

        public PurchaseOrFreeTrial(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    @ByVal
    public static native AuthContext fromChannelLink(@StdString String str);

    @ByVal
    public static native AuthContext fromChannelLink(@StdString BytePointer bytePointer);

    @StdString
    public native BytePointer getAuthContextId();

    @ByVal
    public native AMSAnyMapImpl toAnyMap();
}
