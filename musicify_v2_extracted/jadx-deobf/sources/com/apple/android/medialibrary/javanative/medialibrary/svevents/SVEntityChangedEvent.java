package com.apple.android.medialibrary.javanative.medialibrary.svevents;

import com.apple.android.mediaservices.javanative.common.Int64Vector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"EntityChangedEvent.hpp"}, link = {"androidappmusic", "medialibrarycore"})
@Namespace("")
public class SVEntityChangedEvent {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"EntityChangedEvent"})
    @Namespace("mlcore")
    public static class EntityChangedEventNative extends Pointer {
        @ByVal
        @Const
        public native Int64Vector.Int64VectorNative added();

        public native int contentType();

        public native long entityNewPid();

        public native long entityPid();

        @Cast({"uint8_t"})
        public native int playlistEventType();

        @ByVal
        @Const
        public native Int64Vector.Int64VectorNative removed();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<EntityChangedEvent>"})
    @Namespace("")
    public static class EntityChangedEventPtr extends Pointer {
        public native EntityChangedEventNative get();
    }
}
