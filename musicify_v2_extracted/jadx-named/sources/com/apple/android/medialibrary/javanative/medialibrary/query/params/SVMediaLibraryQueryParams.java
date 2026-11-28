package com.apple.android.medialibrary.javanative.medialibrary.query.params;

import com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVMediaLibraryQueryParams.h"}, link = {"androidappmusic"})
public class SVMediaLibraryQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SVMediaLibraryQueryParams"})
    @Namespace("")
    public static class SVMediaLibraryQueryParamsNative extends Pointer {
        public native void setContentRestrictions(@ByRef @Const ContentRestrictionsNative contentRestrictionsNative);

        public native void setDownloadState(@ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i10);

        public native void setItemInfo(@ByRef @Const SVItemInfo.SVItemInfoNativePtr sVItemInfoNativePtr);

        public native void setQueryRange(@ByRef @Const SVQueryRange sVQueryRange);

        public native void setSortDescriptor(@ByRef @Const SVSortDescriptor sVSortDescriptor);

        @ByVal
        @Cast({"SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"})
        public native int type();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibraryQueryParams>"})
    @Namespace("")
    public static class SVMediaLibraryQueryParamsPtr extends Pointer {
        public native SVMediaLibraryQueryParamsNative get();
    }
}
