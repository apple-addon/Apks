package com.apple.android.music.ttml.javanative;

import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/timingengine/SongInfoTimeProcessor.hpp"}, link = {"androidappmusic"})
public class SongInfoTimeProcessorJavaCpp {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SongInfoTimeProcessor"})
    public static class SongInfoTimeProcessorNative extends Pointer {

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnBgWordEventCallback extends FunctionPointer {
            public OnBgWordEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsWordVector lyricsWordVector, long j11);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnLineEventCallback extends FunctionPointer {
            public OnLineEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsLineVector lyricsLineVector, long j11);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnPrBgWordEventCallback extends FunctionPointer {
            public OnPrBgWordEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsWordVector lyricsWordVector, long j11);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnPrWordEventCallback extends FunctionPointer {
            public OnPrWordEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsWordVector lyricsWordVector, long j11);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnWordEventCallback extends FunctionPointer {
            public OnWordEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsWordVector lyricsWordVector, long j11);
        }

        public SongInfoTimeProcessorNative() {
            allocate();
        }

        private native void allocate();

        @Name({"applyLyricsOffset"})
        public native void applyLyricsOffset_(boolean z10);

        public native int getSuggestedLineOffset();

        public native int getSuggestedWordOffset();

        @Name({"processEvents"})
        public native long processEvents_(@ByVal SongInfo.SongInfoPtr songInfoPtr, long j10, @ByVal OnLineEventCallback onLineEventCallback, @ByVal OnWordEventCallback onWordEventCallback, @ByVal OnBgWordEventCallback onBgWordEventCallback, @ByVal OnPrWordEventCallback onPrWordEventCallback, @ByVal OnPrBgWordEventCallback onPrBgWordEventCallback);

        public native void suggestLineOffset(int i10);

        public native void suggestWordOffset(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SongInfoTimeProcessor>"})
    @Namespace("")
    public static class SongInfoTimeProcessorPtr extends Pointer {
        public native SongInfoTimeProcessorNative get();
    }
}
