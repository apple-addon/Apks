package com.apple.android.mediaservices.javanative.content;

import com.apple.android.mediaservices.javanative.FilePath;
import com.apple.android.mediaservices.javanative.common.StringVector;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"ContentBundle.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class ContentBundle extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mediaplatform::ContentBundle"})
    @Namespace("")
    public static class ContentBundleNative extends Pointer {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::ContentBundle>"})
    @Namespace("")
    public static class ContentBundlePtr extends Pointer {
        public static ContentBundlePtr create(FilePath filePath, FilePath filePath2, FilePath filePath3, String[] strArr) {
            StringVector.StringVectorNative stringVectorNative = new StringVector.StringVectorNative(strArr);
            ContentBundlePtr contentBundlePtrCreateSharedPtr = createSharedPtr(filePath, filePath2, filePath3, stringVectorNative);
            stringVectorNative.deallocate();
            return contentBundlePtrCreateSharedPtr;
        }

        @ByVal
        @Name({"std::make_shared<mediaplatform::ContentBundle>"})
        @Namespace("")
        private static native ContentBundlePtr createSharedPtr(@ByRef @Const FilePath filePath, @ByRef @Const FilePath filePath2, @ByRef @Const FilePath filePath3, @ByRef @Const StringVector.StringVectorNative stringVectorNative);

        public native ContentBundleNative get();
    }
}
