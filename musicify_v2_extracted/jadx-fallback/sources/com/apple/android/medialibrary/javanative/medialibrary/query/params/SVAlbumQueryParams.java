package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVAlbumQueryParams.hpp"}, link = {"androidappmusic"})
public class SVAlbumQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVAlbumQueryParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVAlbumQueryParamsPtr extends org.bytedeco.javacpp.Pointer {
        public SVAlbumQueryParamsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int r0, int r1, N6.l r2, N6.j r3, N6.g.a r4, N6.g.a r5, N6.d r6, boolean r7, boolean r8, int r9, boolean r10, boolean r11, boolean r12, boolean r13) {
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r2 = r2.f13206a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r3 = r3.f13202b
                int r4 = r4.a()
                int r5 = r5.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6 = r6.f13147a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = createSRef(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVAlbumQueryParams>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r7, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r8, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r9, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r10, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r11, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r12, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r13);
    }

    public SVAlbumQueryParams() {
            r0 = this;
            r0.<init>()
            return
    }
}
