package com.apple.android.mediaservices.javanative.http;

import android.util.Pair;
import com.apple.android.mediaservices.javanative.common.AndroidMediaServices;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.android.mediaservices.javanative.common.Data;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"HTTPMessage.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class HTTPMessage {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HTTPMessage"})
    public static class HTTPMessageNative extends Pointer {
        public String getBody() {
            Data.DataPtr bodyPtr = getBodyPtr();
            return (bodyPtr == null || bodyPtr.get() == null || bodyPtr.get().getLength() <= 0) ? "" : bodyPtr.get().toString();
        }

        @ByVal
        @Name({"bodyCFData"})
        public native CFTypes.CFDataRPtr getBodyCFData();

        @Const
        @Name({"bodyData"})
        public native BytePointer getBodyData();

        @ByRef
        @Const
        @Name({TtmlNode.TAG_BODY})
        public native Data.DataPtr getBodyPtr();

        @Const
        @Name({"bodySize"})
        public native long getBodySize();

        @ByRef
        @Const
        @Name({"headers"})
        public native Headers getHeaders();

        @Const
        @Name({"method"})
        @StdString
        public native String getMethod();

        @Const
        @Name({"URL"})
        @StdString
        public native String getURL();

        @ByVal
        public native HTTPResponse.HTTPResponsePtr responseWithStatus(int i10);

        public native void setBody(@StdString String str);

        public native void setBodyData(@Cast({" char*"}) BytePointer bytePointer, @Cast({"size_t"}) long j10);

        public native void setHeader(@StdString String str, @StdString String str2);

        public native void setHeaders(@ByRef @Const Headers headers);

        public native void setMethod(@StdString String str);

        public native void setURL(@StdString String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::HTTPMessage>"})
    @Namespace("")
    public static class HTTPMessagePtr extends Pointer {
        public static HTTPMessagePtr create(String str, String str2) {
            return createSharedPtr(str, str2);
        }

        @ByVal
        @Name({"std::make_shared<mediaplatform::HTTPMessage>"})
        @Namespace("")
        private static native HTTPMessagePtr createSharedPtr(@StdString String str, @StdString String str2);

        public native HTTPMessageNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Headers"})
    @Namespace("HTTPMessage")
    public static class Headers extends Pointer {
        public Headers() {
            allocate();
        }

        private native void allocate();

        public List<Pair<String, String>> getEntries() {
            return AndroidMediaServices.HeaderUtil.headersToPairs(this);
        }

        public int intForHeader(String str, int i10) {
            return Integer.parseInt(stringForHeader(str, Integer.toString(i10)).trim().replace("\n", "").replace("\r", ""));
        }

        public String stringForHeader(String str, String str2) {
            for (Pair<String, String> pair : getEntries()) {
                if (((String) pair.first).compareToIgnoreCase(str) == 0) {
                    return (String) pair.second;
                }
            }
            return str2;
        }
    }

    static {
        Loader.load();
    }
}
