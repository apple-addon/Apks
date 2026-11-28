package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVPlaylistQueryParams.hpp"}, link = {"androidappmusic"})
public class SVPlaylistQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVPlaylistQueryParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVPlaylistQueryParamsPtr extends org.bytedeco.javacpp.Pointer {
        public SVPlaylistQueryParamsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int r0, long r1, boolean r3, N6.l r4, N6.j r5, N6.g.a r6, N6.d r7, boolean r8, N6.i.c r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14) {
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r4 = r4.f13206a
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r5 = r5.f13202b
                int r6 = r6.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r7 = r7.f13147a
                int r9 = r9.a()
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = createSRef(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVPlaylistQueryParams>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const long r1, boolean r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r7, boolean r8, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({""}) @org.bytedeco.javacpp.annotation.Const int r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14);
    }

    public SVPlaylistQueryParams() {
            r0 = this;
            r0.<init>()
            return
    }
}
