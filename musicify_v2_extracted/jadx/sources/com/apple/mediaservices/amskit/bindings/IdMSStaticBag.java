package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.LongPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::IdMS::StaticBag"})
@Properties(inherit = {NativeLibraryConfig.class})
public class IdMSStaticBag extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class Env extends Pointer {
        static {
            Loader.load();
        }

        public Env() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native Env apsEnv(BytePointer bytePointer);

        @StdString
        public native BytePointer apsEnv();

        public native Env idmsEnv(BytePointer bytePointer);

        @StdString
        public native BytePointer idmsEnv();

        public Env(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Env getPointer(long j10) {
            return (Env) new Env(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Env position(long j10) {
            return (Env) super.position(j10);
        }

        public Env(Pointer pointer) {
            super(pointer);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Url extends Pointer {
        static {
            Loader.load();
        }

        public Url() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native Url baa(LongPointer longPointer);

        @Cast({"uint64_t*"})
        @Optional
        public native LongPointer baa();

        public native Url url(BytePointer bytePointer);

        @StdString
        public native BytePointer url();

        public Url(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Url getPointer(long j10) {
            return (Url) new Url(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public Url position(long j10) {
            return (Url) super.position(j10);
        }

        public Url(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    @ByRef
    @Const
    public native Env getEnv();

    @Cast({"AMSCore::IdMS::Environment"})
    public native byte getEnvironment();

    @ByVal
    public native ExpectedAMSURL getURL(@StdString String str);

    @ByVal
    public native ExpectedAMSURL getURL(@StdString BytePointer bytePointer);

    @ByRef
    @Const
    public native LoadURLMetricsEventConfig getUrlMetricsConfig();
}
