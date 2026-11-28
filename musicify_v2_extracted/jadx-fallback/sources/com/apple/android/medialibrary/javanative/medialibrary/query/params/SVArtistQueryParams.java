package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVArtistQueryParams.hpp"}, link = {"androidappmusic"})
public class SVArtistQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVArtistQueryParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVArtistQueryParamsPtr extends org.bytedeco.javacpp.Pointer {
        public SVArtistQueryParamsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int r0, N6.l r1, N6.j r2, N6.g.a r3, N6.d r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9) {
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r1 = r1.f13206a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r2 = r2.f13202b
                int r3 = r3.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r4 = r4.f13147a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = createSRef(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVArtistQueryParams>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9);
    }

    public SVArtistQueryParams() {
            r0 = this;
            r0.<init>()
            return
    }
}
