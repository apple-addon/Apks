package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"CloudServiceNotificationEvent.h"}, link = {"medialibrarycore"})
public class CloudServiceNotificationEvent {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::CloudServiceEntityChangeEvent"})
    public static class CloudServiceEntityChangeEvent extends CloudServiceNotificationEventNative {
        @ByVal
        public native MediaErr.MediaError error();

        @Override // com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative
        @Cast({"uint8_t"})
        public native int eventType();

        @ByVal
        public native MediaCloudEntityChangeResult.CloudEntityChangeResult result();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mlcore::CloudServiceEntityChangeEvent>"})
    public static class CloudServiceEntityChangeEventSRef extends Pointer {
        @ByVal
        @Name({"std::static_pointer_cast<mlcore::CloudServiceEntityChangeEvent>"})
        @Namespace("")
        public static native CloudServiceEntityChangeEventSRef castToEntityChangeEvent(@ByVal CloudServiceNotificationEventSRef cloudServiceNotificationEventSRef);

        public native CloudServiceEntityChangeEvent get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::CloudServiceNotificationEvent"})
    public static class CloudServiceNotificationEventNative extends Pointer {
        @Cast({"uint8_t"})
        public native int eventType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mlcore::CloudServiceNotificationEvent>"})
    public static class CloudServiceNotificationEventSRef extends Pointer {
        public native CloudServiceNotificationEventNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::CloudServiceRevisionNumberUpdateEvent"})
    public static class CloudServiceRevisionNumberUpdateEvent extends CloudServiceNotificationEventNative {
        @Override // com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative
        @Cast({"uint8_t"})
        public native int eventType();

        public native long lastCloudSyncDate();

        public native int newRevisionNumber();

        public native int oldRevisionNumber();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mlcore::CloudServiceRevisionNumberUpdateEvent>"})
    public static class CloudServiceRevisionNumberUpdateEventSRef extends Pointer {
        @ByVal
        @Name({"std::static_pointer_cast<mlcore::CloudServiceRevisionNumberUpdateEvent>"})
        @Namespace("")
        public static native CloudServiceRevisionNumberUpdateEventSRef castToRevisionNumberUpdateEvent(@ByVal CloudServiceNotificationEventSRef cloudServiceNotificationEventSRef);

        public native CloudServiceRevisionNumberUpdateEvent get();
    }

    static {
        Loader.load();
    }
}
