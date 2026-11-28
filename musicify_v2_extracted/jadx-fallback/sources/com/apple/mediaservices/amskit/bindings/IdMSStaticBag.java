package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::IdMS::StaticBag"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IdMSStaticBag extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class Env extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Env() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public Env(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public Env(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        public native com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env apsEnv(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer apsEnv();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env r0 = new com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env r1 = (com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env r0 = r0.getPointer(r1)
                return r0
        }

        public native com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env idmsEnv(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer idmsEnv();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env r0 = (com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Env r0 = r0.position(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class Url extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Url() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public Url(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public Url(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        public native com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url baa(org.bytedeco.javacpp.LongPointer r1);

        @org.bytedeco.javacpp.annotation.Cast({"uint64_t*"})
        @org.bytedeco.javacpp.annotation.Optional
        public native org.bytedeco.javacpp.LongPointer baa();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url r0 = new com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url r1 = (com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url r0 = r0.getPointer(r1)
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url r0 = (com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.IdMSStaticBag$Url r0 = r0.position(r1)
                return r0
        }

        public native com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Url url(org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer url();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IdMSStaticBag() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IdMSStaticBag.Env getEnv();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IdMS::Environment"})
    public native byte getEnvironment();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedAMSURL getURL(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedAMSURL getURL(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig getUrlMetricsConfig();
}
