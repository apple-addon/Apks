package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Data.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class Data {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Data"})
    public static class DataNative extends org.bytedeco.javacpp.Pointer {
        public DataNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Name({"appendBytes"})
        public native void appendBytes(@org.bytedeco.javacpp.annotation.Cast({"const void*"}) byte[] r1, int r2);

        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.Name({"bytes"})
        public native org.bytedeco.javacpp.Pointer getBytes();

        @org.bytedeco.javacpp.annotation.Name({"length"})
        public native long getLength();

        public byte[] toBytes() {
                r4 = this;
                long r0 = r4.getLength()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L26
                long r0 = r4.getLength()
                int r0 = (int) r0
                byte[] r1 = new byte[r0]
                org.bytedeco.javacpp.Pointer r4 = r4.getBytes()
                org.bytedeco.javacpp.Pointer r4 = r4.position(r2)
                long r2 = (long) r0
                org.bytedeco.javacpp.Pointer r4 = r4.limit(r2)
                java.nio.ByteBuffer r4 = r4.asByteBuffer()
                r4.get(r1)
                return r1
            L26:
                r4 = 0
                return r4
        }

        @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
        public java.lang.String toString() {
                r4 = this;
                long r0 = r4.getLength()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto L2b
                long r0 = r4.getLength()
                int r0 = (int) r0
                byte[] r1 = new byte[r0]
                org.bytedeco.javacpp.Pointer r4 = r4.getBytes()
                org.bytedeco.javacpp.Pointer r4 = r4.position(r2)
                long r2 = (long) r0
                org.bytedeco.javacpp.Pointer r4 = r4.limit(r2)
                java.nio.ByteBuffer r4 = r4.asByteBuffer()
                r4.get(r1)
                java.lang.String r4 = new java.lang.String
                r4.<init>(r1)
                return r4
            L2b:
                r4 = 0
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::Data>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class DataPtr extends org.bytedeco.javacpp.Pointer {
        public DataPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"mediaplatform::Data::create"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.mediaservices.javanative.common.Data.DataPtr create();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"mediaplatform::Data::create"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.mediaservices.javanative.common.Data.DataPtr create(int r0);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"mediaplatform::Data::create"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.mediaservices.javanative.common.Data.DataPtr create(@org.bytedeco.javacpp.annotation.Cast({"const void*"}) byte[] r0, int r1, boolean r2);

        public native com.apple.android.mediaservices.javanative.common.Data.DataNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public Data() {
            r0 = this;
            r0.<init>()
            return
    }
}
