package com.apple.android.medialibrary.javanative.medialibrary.editLibrary;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ChangeRequestResult.h"}, link = {"medialibrarycore"})
public class MediaChangeRequestResult {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::ChangeRequestResult"})
    public class ChangeRequestResult extends org.bytedeco.javacpp.Pointer {
        final /* synthetic */ com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult this$0;

        public ChangeRequestResult(com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaChangeRequestResult r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.Const
        public native long getCloudCommandID();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.MediaError getMediaError();

        public com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a getMediaErrorCode() {
                r5 = this;
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r5 = r5.getMediaError()
                int r5 = r5.errorCode()
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a[] r0 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.values()
                int r1 = r0.length
                r2 = 0
            Le:
                if (r2 >= r1) goto L1c
                r3 = r0[r2]
                int r4 = r3.e()
                if (r4 != r5) goto L19
                return r3
            L19:
                int r2 = r2 + 1
                goto Le
            L1c:
                com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$a r5 = com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr.a.Unknown
                return r5
        }

        @org.bytedeco.javacpp.annotation.Const
        public native boolean hasCloudCommandID();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public MediaChangeRequestResult() {
            r0 = this;
            r0.<init>()
            return
    }
}
