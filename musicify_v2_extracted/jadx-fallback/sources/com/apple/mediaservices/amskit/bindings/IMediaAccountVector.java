package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::vector<std::unique_ptr<AMSCore::IMediaAccount> >"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMediaAccountVector extends org.bytedeco.javacpp.Pointer {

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
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IMediaAccountVector.Iterator r1);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"operator *"})
        @org.bytedeco.javacpp.annotation.UniquePtr
        public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor get();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.IMediaAccountVector.Iterator increment();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IMediaAccountVector() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public IMediaAccountVector(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    public com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor back() {
            r4 = this;
            long r0 = r4.size()
            r2 = 1
            long r0 = r0 - r2
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r4 = r4.get(r0)
            return r4
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.IMediaAccountVector.Iterator begin();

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
    public native com.apple.mediaservices.amskit.bindings.IMediaAccountVector.Iterator end();

    public com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor front() {
            r2 = this;
            r0 = 0
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = r2.get(r0)
            return r2
    }

    @org.bytedeco.javacpp.annotation.Index(function = "at")
    @org.bytedeco.javacpp.annotation.UniquePtr
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor get(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);

    public native long size();

    @org.bytedeco.javacpp.annotation.Adapter("AMSCore::UniqueToSharedPtrAdapter<AMSCore::IMediaAccount>")
    @org.bytedeco.javacpp.annotation.Name({"at"})
    public native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor toShared(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) long r1);
}
