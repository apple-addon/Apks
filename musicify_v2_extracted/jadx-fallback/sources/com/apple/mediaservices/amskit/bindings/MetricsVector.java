package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MetricsVector extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"iterator"})
    @org.bytedeco.javacpp.annotation.NoOffset
    public static class Iterator extends org.bytedeco.javacpp.Pointer {
        public Iterator() {
                r0 = this;
                r0.<init>()
                return
        }

        public Iterator(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"operator =="})
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.MetricsVector.Iterator r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdMove
        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        public native com.apple.mediaservices.amskit.bindings.EventUPtr get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.MetricsVector.Iterator increment();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MetricsVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public MetricsVector(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    public com.apple.mediaservices.amskit.bindings.EventUPtr back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            com.apple.mediaservices.amskit.bindings.EventUPtr r4 = r4.get(r0)
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.MetricsVector.Iterator begin();

    public native void emplace_back(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EventUPtr r1);

    public boolean empty() {
            r4 = this;
            long r0 = r4.size()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto Lc
            r4 = 1
            return r4
        Lc:
            r4 = 0
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.MetricsVector.Iterator end();

    public com.apple.mediaservices.amskit.bindings.EventUPtr front() {
            r2 = this;
            r0 = 0
            com.apple.mediaservices.amskit.bindings.EventUPtr r2 = r2.get(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Index(function = "at")
    public native com.apple.mediaservices.amskit.bindings.EventUPtr get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public native void reserve(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public native long size();
}
