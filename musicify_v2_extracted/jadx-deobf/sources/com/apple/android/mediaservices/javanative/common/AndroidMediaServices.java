package com.apple.android.mediaservices.javanative.common;

import android.util.Pair;
import com.apple.android.mediaservices.javanative.http.HTTPMessage;
import java.util.LinkedList;
import java.util.List;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.IntPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"AndroidMediaServices.h"}, link = {"androidappmusic"})
@Namespace("androidmediaservices")
public class AndroidMediaServices {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HeaderUtil"})
    public static class HeaderUtil extends Pointer {
        public static List<Pair<String, String>> headersToPairs(HTTPMessage.Headers headers) {
            LinkedList linkedList = new LinkedList();
            if (headers != null && headers.address() != 0) {
                StringVector.StringVectorNative stringVectorNativeHeadersToVectors = headersToVectors(headers);
                int i10 = 0;
                while (true) {
                    long j10 = i10;
                    if (j10 >= stringVectorNativeHeadersToVectors.size()) {
                        break;
                    }
                    linkedList.add(new Pair(stringVectorNativeHeadersToVectors.get(j10), stringVectorNativeHeadersToVectors.get(i10 + 1)));
                    i10 += 2;
                }
                stringVectorNativeHeadersToVectors.deallocate();
            }
            return linkedList;
        }

        @ByVal
        private static native StringVector.StringVectorNative headersToVectors(@ByVal @Const HTTPMessage.Headers headers);

        @Const
        public static native BytePointer responseBytes(@ByRef @Const HTTPMessage.HTTPMessageNative hTTPMessageNative, IntPointer intPointer);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVMediaServices"})
    public static class SVMediaServices extends Pointer {
        public static native void init();

        public static native void reset();
    }
}
