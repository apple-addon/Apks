package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IExternalAppIntegrityProvider extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class AppIntegrityData extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public AppIntegrityData() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public AppIntegrityData(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public AppIntegrityData(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        public native com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData appIntegrityToken(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer appIntegrityToken();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r0 = new com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r1 = (com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r0 = r0.getPointer(r1)
                return r0
        }

        public native com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData integrityApiContextString(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer integrityApiContextString();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r0 = (com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider.AppIntegrityData) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IExternalAppIntegrityProvider$AppIntegrityData r0 = r0.position(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IExternalAppIntegrityProvider() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public IExternalAppIntegrityProvider(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIExternalAppIntegrityProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.AppIntegrityDataOptionalTask getAppIntegrityToken();
}
