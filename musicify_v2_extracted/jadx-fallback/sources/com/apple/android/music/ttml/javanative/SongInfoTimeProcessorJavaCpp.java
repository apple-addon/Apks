package com.apple.android.music.ttml.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Lyrics/timingengine/SongInfoTimeProcessor.hpp"}, link = {"androidappmusic"})
public class SongInfoTimeProcessorJavaCpp {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SongInfoTimeProcessor"})
    public static class SongInfoTimeProcessorNative extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnBgWordEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnBgWordEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r3, long r4);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnLineEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnLineEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsLineVector r3, long r4);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnPrBgWordEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnPrBgWordEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r3, long r4);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnPrWordEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnPrWordEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r3, long r4);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnWordEventCallback extends org.bytedeco.javacpp.FunctionPointer {
            public OnWordEventCallback() {
                    r0 = this;
                    r0.<init>()
                    r0.allocate()
                    return
            }

            private native void allocate();

            public abstract void call(long r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.LyricsWordVector r3, long r4);
        }

        public SongInfoTimeProcessorNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.Name({"applyLyricsOffset"})
        public native void applyLyricsOffset_(boolean r1);

        public native int getSuggestedLineOffset();

        public native int getSuggestedWordOffset();

        @org.bytedeco.javacpp.annotation.Name({"processEvents"})
        public native long processEvents_(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r1, long r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnLineEventCallback r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnWordEventCallback r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnBgWordEventCallback r6, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrWordEventCallback r7, @org.bytedeco.javacpp.annotation.ByVal com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative.OnPrBgWordEventCallback r8);

        public native void suggestLineOffset(int r1);

        public native void suggestWordOffset(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SongInfoTimeProcessor>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SongInfoTimeProcessorPtr extends org.bytedeco.javacpp.Pointer {
        public SongInfoTimeProcessorPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.music.ttml.javanative.SongInfoTimeProcessorJavaCpp.SongInfoTimeProcessorNative get();
    }

    public SongInfoTimeProcessorJavaCpp() {
            r0 = this;
            r0.<init>()
            return
    }
}
