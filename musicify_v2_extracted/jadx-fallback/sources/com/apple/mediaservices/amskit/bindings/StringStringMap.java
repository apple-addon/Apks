package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"std::map<std::string,std::string>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class StringStringMap extends org.bytedeco.javacpp.Pointer {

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
        public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.StringStringMap.Iterator r1);

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator *().first"})
        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer first();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Name({"operator ++"})
        public native com.apple.mediaservices.amskit.bindings.StringStringMap.Iterator increment();

        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"operator *().second"})
        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer second();
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public StringStringMap() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public StringStringMap(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.StringStringMap.Iterator begin();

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
    public native com.apple.mediaservices.amskit.bindings.StringStringMap.Iterator end();

    public native void erase(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringStringMap.Iterator r1);

    @org.bytedeco.javacpp.annotation.Index
    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer get(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.StringStringMap put(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.StringStringMap r1);

    @org.bytedeco.javacpp.annotation.ValueSetter
    @org.bytedeco.javacpp.annotation.Index
    public native com.apple.mediaservices.amskit.bindings.StringStringMap put(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    public native com.apple.mediaservices.amskit.bindings.StringStringMap put(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, org.bytedeco.javacpp.BytePointer r2);

    public native long size();
}
