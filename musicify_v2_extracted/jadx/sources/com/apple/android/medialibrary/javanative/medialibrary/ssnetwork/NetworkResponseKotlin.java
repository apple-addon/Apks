package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

import com.apple.android.mediaservices.javanative.common.Data;
import com.apple.android.mediaservices.javanative.common.StringVector;
import java.util.Map;
import java.util.function.BiConsumer;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"NetworkResponseKotlin.h"}, link = {"medialibrarycore"})
public class NetworkResponseKotlin {
    static {
        Loader.load();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::NetworkResponseKotlin"})
    public static class NetworkResponseKotlinNative extends Pointer {
        public NetworkResponseKotlinNative() {
            allocate();
        }

        private native void allocate();

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(String str, Object obj) {
            if (obj != null) {
                setHeader(str, obj.toString());
            }
        }

        @ByVal
        @Const
        public native Data.DataPtr getBodyResponse();

        public native int getBodySize();

        @ByVal
        @Const
        public native StringVector.StringVectorNative getHeadersKeys();

        @ByVal
        @Const
        public native StringVector.StringVectorNative getHeadersValues();

        public native int getHttpStatusCode();

        public native void setBodyResponse(@ByVal Data.DataPtr dataPtr);

        public native void setHeader(@StdString String str, @StdString String str2);

        public native void setHttpStatusCode(int i10);

        public NetworkResponseKotlinNative(int i10, Data.DataPtr dataPtr, Map<String, Object> map) {
            allocate();
            map.forEach(new BiConsumer() { // from class: z6.a
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    this.f87243a.lambda$new$0((String) obj, obj2);
                }
            });
            setHttpStatusCode(i10);
            setBodyResponse(dataPtr);
        }
    }
}
