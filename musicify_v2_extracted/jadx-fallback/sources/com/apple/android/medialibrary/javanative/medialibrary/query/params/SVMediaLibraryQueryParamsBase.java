package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVMediaLibraryQueryParamsBase.hpp"}, link = {"androidappmusic"})
public class SVMediaLibraryQueryParamsBase {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVMediaLibraryQueryParamsBase>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVMediaLibraryQueryParamsBasePtr extends org.bytedeco.javacpp.Pointer {
        public SVMediaLibraryQueryParamsBasePtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(N6.g.d r0, int r1, N6.l r2, N6.j r3, N6.g.a r4, N6.g.b r5, N6.d r6, boolean r7) {
                int r0 = r0.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r2 = r2.f13206a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r3 = r3.f13202b
                int r4 = r4.a()
                int r5 = r5.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6 = r6.f13147a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = createSRef(r0, r1, r2, r3, r4, r5, r6, r7)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVMediaLibraryQueryParamsBase>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6, boolean r7);
    }

    public SVMediaLibraryQueryParamsBase() {
            r0 = this;
            r0.<init>()
            return
    }
}
