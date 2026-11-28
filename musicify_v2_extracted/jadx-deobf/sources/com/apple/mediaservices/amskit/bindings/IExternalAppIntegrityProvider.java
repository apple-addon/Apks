package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IExternalAppIntegrityProvider extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class AppIntegrityData extends Pointer {
        static {
            Loader.load();
        }

        public AppIntegrityData() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native AppIntegrityData appIntegrityToken(BytePointer bytePointer);

        @StdString
        public native BytePointer appIntegrityToken();

        public native AppIntegrityData integrityApiContextString(BytePointer bytePointer);

        @StdString
        public native BytePointer integrityApiContextString();

        public AppIntegrityData(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public AppIntegrityData getPointer(long j10) {
            return (AppIntegrityData) new AppIntegrityData(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public AppIntegrityData position(long j10) {
            return (AppIntegrityData) super.position(j10);
        }

        public AppIntegrityData(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    public IExternalAppIntegrityProvider(Pointer pointer) {
        super(pointer);
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIExternalAppIntegrityProvider>"})
    @SharedPtr
    private native void allocate();

    @ByVal
    @StdMove
    @Virtual(true)
    public native AppIntegrityDataOptionalTask getAppIntegrityToken();

    public IExternalAppIntegrityProvider() {
        super((Pointer) null);
        allocate();
    }
}
