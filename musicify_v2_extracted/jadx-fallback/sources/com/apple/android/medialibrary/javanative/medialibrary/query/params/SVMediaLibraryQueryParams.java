package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryQueryParams.h"}, link = {"androidappmusic"})
public class SVMediaLibraryQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SVMediaLibraryQueryParams"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVMediaLibraryQueryParamsNative extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryQueryParamsNative() {
                r0 = this;
                r0.<init>()
                return
        }

        public native void setContentRestrictions(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r1);

        public native void setDownloadState(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r1);

        public native void setItemInfo(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo.SVItemInfoNativePtr r1);

        public native void setQueryRange(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r1);

        public native void setSortDescriptor(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r1);

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"})
        public native int type();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVMediaLibraryQueryParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVMediaLibraryQueryParamsPtr extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryQueryParamsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsNative get();
    }

    public SVMediaLibraryQueryParams() {
            r0 = this;
            r0.<init>()
            return
    }
}
