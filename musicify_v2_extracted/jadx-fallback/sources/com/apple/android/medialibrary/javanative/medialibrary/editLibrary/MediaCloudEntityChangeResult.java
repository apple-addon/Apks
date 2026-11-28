package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"CloudEntityChangeResult.hpp"}, link = {"medialibrarycore"})
public class MediaCloudEntityChangeResult {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::CloudEntityChangeResult"})
    public class CloudEntityChangeResult extends org.bytedeco.javacpp.Pointer {
        final /* synthetic */ com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaCloudEntityChangeResult this$0;

        public CloudEntityChangeResult(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaCloudEntityChangeResult r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Const
        public native long getCloudCommandID();

        @org.bytedeco.javacpp.annotation.Const
        public native int getEventType();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public MediaCloudEntityChangeResult() {
            r0 = this;
            r0.<init>()
            return
    }
}
