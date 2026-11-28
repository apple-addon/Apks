package com.apple.android.mediaservices.javanative.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"ContentBundle.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class ContentBundle extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mediaplatform::ContentBundle"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class ContentBundleNative extends org.bytedeco.javacpp.Pointer {
        public ContentBundleNative() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::ContentBundle>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class ContentBundlePtr extends org.bytedeco.javacpp.Pointer {
        public ContentBundlePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr create(com.apple.android.mediaservices.javanative.FilePath r1, com.apple.android.mediaservices.javanative.FilePath r2, com.apple.android.mediaservices.javanative.FilePath r3, java.lang.String[] r4) {
                com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative r0 = new com.apple.android.mediaservices.javanative.common.StringVector$StringVectorNative
                r0.<init>(r4)
                com.apple.android.mediaservices.javanative.content.ContentBundle$ContentBundlePtr r1 = createSharedPtr(r1, r2, r3, r0)
                r0.deallocate()
                return r1
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<mediaplatform::ContentBundle>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundlePtr createSharedPtr(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.FilePath r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.FilePath r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.FilePath r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.mediaservices.javanative.common.StringVector.StringVectorNative r3);

        public native com.apple.android.mediaservices.javanative.content.ContentBundle.ContentBundleNative get();
    }

    public ContentBundle() {
            r0 = this;
            r0.<init>()
            return
    }
}
