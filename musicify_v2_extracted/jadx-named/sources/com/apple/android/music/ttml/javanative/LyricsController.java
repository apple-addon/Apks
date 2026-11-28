package com.apple.android.music.ttml.javanative;

import com.apple.android.music.ttml.C15350g;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import org.bytedeco.javacpp.FunctionPointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"Lyrics/LyricsController.hpp"}, link = {"androidappmusic"})
public class LyricsController {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"LyricsController"})
    public static class LyricsControllerNative extends Pointer {
        public static C15350g mVisualState;

        /* JADX INFO: compiled from: MusicApp */
        public static abstract class OnLineEventCallback extends FunctionPointer {
            public OnLineEventCallback() {
                allocate();
            }

            private native void allocate();

            public abstract void call(long j10, @ByVal LyricsLineVector lyricsLineVector, @ByVal LyricsWordVector lyricsWordVector, @ByVal LyricsWordVector lyricsWordVector2, @ByVal LyricsWordVector lyricsWordVector3, @ByVal LyricsWordVector lyricsWordVector4, long j11);
        }

        @ByVal
        public static native LyricsControllerPtr instance();

        @ByVal
        public native SongInfo.SongInfoPtr DO_NOT_USE___UNIT_TEST_ONLY___parseTTML(@StdString String str);

        public native void addLineEventCallback(@ByVal OnLineEventCallback onLineEventCallback);

        @ByVal
        @Const
        public native LyricsLineVector getLinesAtPosition(@ByRef SongInfo.SongInfoPtr songInfoPtr, long j10);

        public C15350g getVisualState() {
            if (mVisualState == null) {
                mVisualState = new C15350g();
            }
            return mVisualState;
        }

        public native long processEvents(@ByRef SongInfo.SongInfoPtr songInfoPtr, long j10);

        public native void removeLineEventCallbacks();

        public native void suggestLineOffset(int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<LyricsController>"})
    @Namespace("")
    public static class LyricsControllerPtr extends Pointer {
        public native LyricsControllerNative get();
    }
}
