package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class LoadURLMetricsEventConfig extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    public static class MetricsPerformanceKeys extends Pointer {
        static {
            Loader.load();
        }

        public MetricsPerformanceKeys() {
            super((Pointer) null);
            allocate();
        }

        private native void allocate();

        private native void allocateArray(long j10);

        public native MetricsPerformanceKeys loadURLTopic(StringView stringView);

        @ByRef
        public native StringView loadURLTopic();

        public MetricsPerformanceKeys(long j10) {
            super((Pointer) null);
            allocateArray(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public MetricsPerformanceKeys getPointer(long j10) {
            return (MetricsPerformanceKeys) new MetricsPerformanceKeys(this).offsetAddress(j10);
        }

        @Override // org.bytedeco.javacpp.Pointer
        public MetricsPerformanceKeys position(long j10) {
            return (MetricsPerformanceKeys) super.position(j10);
        }

        public MetricsPerformanceKeys(Pointer pointer) {
            super(pointer);
        }
    }

    static {
        Loader.load();
    }

    @ByRef
    @Const
    @MemberGetter
    public static native MetricsPerformanceKeys commerceMetricsPerformanceKeys();

    @ByVal
    public static native ExpectedLoadURLMetricsEventConfig fromAnyMap(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl);

    @ByVal
    public static native ExpectedLoadURLMetricsEventConfig fromAnyMap(@ByRef @Const AMSAnyMapImpl aMSAnyMapImpl, @ByVal(nullValue = "AMSCore::LoadURLMetricsEventConfig::MetricsPerformanceKeys(AMSCore::LoadURLMetricsEventConfig::commerceMetricsPerformanceKeys)") MetricsPerformanceKeys metricsPerformanceKeys);

    @ByVal
    public static native ExpectedLoadURLMetricsEventConfig fromBag(@ByRef IBag iBag);

    @ByVal
    public static native LoadURLMetricsEventConfigTask fromBagService(@ByVal BagService bagService);
}
