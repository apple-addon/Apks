package com.apple.android.mediaservices.javanative.http;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(link = {"mediaplatform"})
@Namespace("mediaplatform")
public class HTTPResponse {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"HTTPResponse"})
    public static class HTTPResponseNative extends HTTPMessage.HTTPMessageNative {
        @Name({EmojiClass.COLUMN_EMOJI_STATUS})
        public native int getStatus();

        public native void setStatus(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::HTTPResponse>"})
    @Namespace("")
    public static class HTTPResponsePtr extends Pointer {
        private HTTPResponseNative context;

        public HTTPResponsePtr(HTTPResponseNative hTTPResponseNative) {
            this.context = hTTPResponseNative;
            allocate(hTTPResponseNative);
        }

        private native void allocate(HTTPResponseNative hTTPResponseNative);

        public native HTTPResponseNative get();
    }

    static {
        Loader.load();
    }
}
