package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"CloudServiceNotificationEvent.h"}, link = {"medialibrarycore"})
public class CloudServiceNotificationEvent {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::CloudServiceEntityChangeEvent"})
    public static class CloudServiceEntityChangeEvent extends com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative {
        public CloudServiceEntityChangeEvent() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError error();

        @Override // com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative
        @org.bytedeco.javacpp.annotation.Cast({"uint8_t"})
        public native int eventType();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaCloudEntityChangeResult.CloudEntityChangeResult result();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mlcore::CloudServiceEntityChangeEvent>"})
    public static class CloudServiceEntityChangeEventSRef extends org.bytedeco.javacpp.Pointer {
        public CloudServiceEntityChangeEventSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::static_pointer_cast<mlcore::CloudServiceEntityChangeEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceEntityChangeEventSRef castToEntityChangeEvent(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventSRef r0);

        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceEntityChangeEvent get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::CloudServiceNotificationEvent"})
    public static class CloudServiceNotificationEventNative extends org.bytedeco.javacpp.Pointer {
        public CloudServiceNotificationEventNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Cast({"uint8_t"})
        public native int eventType();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mlcore::CloudServiceNotificationEvent>"})
    public static class CloudServiceNotificationEventSRef extends org.bytedeco.javacpp.Pointer {
        public CloudServiceNotificationEventSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative get();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::CloudServiceRevisionNumberUpdateEvent"})
    public static class CloudServiceRevisionNumberUpdateEvent extends com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative {
        public CloudServiceRevisionNumberUpdateEvent() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventNative
        @org.bytedeco.javacpp.annotation.Cast({"uint8_t"})
        public native int eventType();

        public native long lastCloudSyncDate();

        public native int newRevisionNumber();

        public native int oldRevisionNumber();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mlcore::CloudServiceRevisionNumberUpdateEvent>"})
    public static class CloudServiceRevisionNumberUpdateEventSRef extends org.bytedeco.javacpp.Pointer {
        public CloudServiceRevisionNumberUpdateEventSRef() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::static_pointer_cast<mlcore::CloudServiceRevisionNumberUpdateEvent>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        public static native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEventSRef castToRevisionNumberUpdateEvent(@org.bytedeco.javacpp.annotation.ByVal com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceNotificationEventSRef r0);

        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.CloudServiceNotificationEvent.CloudServiceRevisionNumberUpdateEvent get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public CloudServiceNotificationEvent() {
            r0 = this;
            r0.<init>()
            return
    }
}
