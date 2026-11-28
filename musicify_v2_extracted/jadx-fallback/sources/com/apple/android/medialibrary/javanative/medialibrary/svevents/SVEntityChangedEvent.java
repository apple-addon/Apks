package com.apple.android.medialibrary.javanative.medialibrary.svevents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"EntityChangedEvent.hpp"}, link = {"androidappmusic", "medialibrarycore"})
@org.bytedeco.javacpp.annotation.Namespace("")
public class SVEntityChangedEvent {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"EntityChangedEvent"})
    @org.bytedeco.javacpp.annotation.Namespace("mlcore")
    public static class EntityChangedEventNative extends org.bytedeco.javacpp.Pointer {
        public EntityChangedEventNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative added();

        public native int contentType();

        public native long entityNewPid();

        public native long entityPid();

        @org.bytedeco.javacpp.annotation.Cast({"uint8_t"})
        public native int playlistEventType();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.mediaservices.javanative.common.Int64Vector.Int64VectorNative removed();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<EntityChangedEvent>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class EntityChangedEventPtr extends org.bytedeco.javacpp.Pointer {
        public EntityChangedEventPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.svevents.SVEntityChangedEvent.EntityChangedEventNative get();
    }

    public SVEntityChangedEvent() {
            r0 = this;
            r0.<init>()
            return
    }
}
