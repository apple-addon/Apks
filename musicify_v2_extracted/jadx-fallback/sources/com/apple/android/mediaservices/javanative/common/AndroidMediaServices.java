package com.apple.android.mediaservices.javanative.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AndroidMediaServices.h"}, link = {"androidappmusic"})
@org.bytedeco.javacpp.annotation.Namespace("androidmediaservices")
public class AndroidMediaServices {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"HeaderUtil"})
    public static class HeaderUtil extends org.bytedeco.javacpp.Pointer {
        public HeaderUtil() {
                r0 = this;
                r0.<init>()
                return
        }

        public static java.util.List<android.util.Pair<java.lang.String, java.lang.String>> headersToPairs(com.apple.android.mediaservices.javanative.http.HTTPMessage.Headers r6) {
                java.util.LinkedList r0 = new java.util.LinkedList
                r0.<init>()
                if (r6 == 0) goto L39
                long r1 = r6.address()
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                if (r1 != 0) goto L12
                goto L39
            L12:
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r6 = headersToVectors(r6)
                r1 = 0
            L17:
                long r2 = (long) r1
                long r4 = r6.size()
                int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r4 >= 0) goto L36
                java.lang.String r2 = r6.get(r2)
                int r3 = r1 + 1
                long r3 = (long) r3
                java.lang.String r3 = r6.get(r3)
                android.util.Pair r4 = new android.util.Pair
                r4.<init>(r2, r3)
                r0.add(r4)
                int r1 = r1 + 2
                goto L17
            L36:
                r6.deallocate()
            L39:
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        private static native com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative headersToVectors(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.http.HTTPMessage.Headers r0);

        @org.bytedeco.javacpp.annotation.Const
        public static native org.bytedeco.javacpp.BytePointer responseBytes(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.http.HTTPMessage.HTTPMessageNative r0, org.bytedeco.javacpp.IntPointer r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVMediaServices"})
    public static class SVMediaServices extends org.bytedeco.javacpp.Pointer {
        public SVMediaServices() {
                r0 = this;
                r0.<init>()
                return
        }

        public static native void init();

        public static native void reset();
    }

    public AndroidMediaServices() {
            r0 = this;
            r0.<init>()
            return
    }
}
