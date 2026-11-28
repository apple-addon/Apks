package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class LoadURLMetricsEventConfig extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class MetricsPerformanceKeys extends org.bytedeco.javacpp.Pointer {
        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public MetricsPerformanceKeys() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate()
                return
        }

        public MetricsPerformanceKeys(long r2) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocateArray(r2)
                return
        }

        public MetricsPerformanceKeys(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private native void allocate();

        private native void allocateArray(long r1);

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys getPointer(long r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys r0 = new com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys
                r0.<init>(r1)
                org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys r1 = (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys) r1
                return r1
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys r0 = r0.getPointer(r1)
                return r0
        }

        public native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys loadURLTopic(com.apple.mediaservices.amskit.bindings.StringView r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.StringView loadURLTopic();

        @Override // org.bytedeco.javacpp.Pointer
        public com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys position(long r1) {
                r0 = this;
                org.bytedeco.javacpp.Pointer r0 = super.position(r1)
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys r0 = (com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys) r0
                return r0
        }

        @Override // org.bytedeco.javacpp.Pointer
        public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig$MetricsPerformanceKeys r0 = r0.position(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public LoadURLMetricsEventConfig() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys commerceMetricsPerformanceKeys();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedLoadURLMetricsEventConfig fromAnyMap(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedLoadURLMetricsEventConfig fromAnyMap(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0, @org.bytedeco.javacpp.annotation.ByVal(nullValue = "AMSCore::LoadURLMetricsEventConfig::MetricsPerformanceKeys(AMSCore::LoadURLMetricsEventConfig::commerceMetricsPerformanceKeys)") com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfig.MetricsPerformanceKeys r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedLoadURLMetricsEventConfig fromBag(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IBag r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.LoadURLMetricsEventConfigTask fromBagService(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r0);
}
