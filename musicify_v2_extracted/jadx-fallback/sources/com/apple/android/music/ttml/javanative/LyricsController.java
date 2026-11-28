package com.apple.android.music.ttml.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/LyricsController.hpp"}, link = {"androidappmusic"})
public class LyricsController {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"LyricsController"})
    public static class LyricsControllerNative extends org.bytedeco.javacpp.Pointer {
        public static com.apple.android.music.ttml.g mVisualState;

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnLineEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnLineEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsLineVector r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r7, long r8);
        }

        public LyricsControllerNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static native com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerPtr instance();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr DO_NOT_USE___UNIT_TEST_ONLY___parseTTML(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        public native void addLineEventCallback(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative.OnLineEventCallback r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.music.ttml.javanative.model.LyricsLineVector getLinesAtPosition(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1, long r2);

        public com.apple.android.music.ttml.g getVisualState() {
                r0 = this;
                com.apple.android.music.ttml.g r0 = com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative.mVisualState
                if (r0 != 0) goto Lb
                com.apple.android.music.ttml.g r0 = new com.apple.android.music.ttml.g
                r0.<init>()
                com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative.mVisualState = r0
            Lb:
                com.apple.android.music.ttml.g r0 = com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative.mVisualState
                return r0
        }

        public native long processEvents(@org.bytedeco.javacpp.annotation.ByRef com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1, long r2);

        public native void removeLineEventCallbacks();

        public native void suggestLineOffset(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<LyricsController>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class LyricsControllerPtr extends org.bytedeco.javacpp.Pointer {
        public LyricsControllerPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.ttml.javanative.LyricsController.LyricsControllerNative get();
    }

    public LyricsController() {
            r0 = this;
            r0.<init>()
            return
    }
}
