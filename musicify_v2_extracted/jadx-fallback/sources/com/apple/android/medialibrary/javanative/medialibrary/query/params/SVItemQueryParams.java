package com.apple.android.medialibrary.javanative.medialibrary.query.params;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SVItemQueryParams.hpp"}, link = {"androidappmusic"})
public class SVItemQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<SVItemQueryParams>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SVItemQueryParamsPtr extends org.bytedeco.javacpp.Pointer {
        public SVItemQueryParamsPtr() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int r22, N6.l r23, N6.j r24, N6.g.a r25, N6.g.b r26, N6.d r27, boolean r28, boolean r29, int r30, boolean r31, boolean r32, boolean r33, boolean r34, int r35, boolean r36, com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r37, boolean r38, boolean r39, int r40, boolean r41, boolean r42) {
                r0 = r23
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r2 = r0.f13206a
                r0 = r24
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r3 = r0.f13202b
                int r4 = r25.a()
                int r5 = r26.a()
                r0 = r27
                com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r6 = r0.f13147a
                r1 = r22
                r7 = r28
                r8 = r29
                r9 = r30
                r10 = r31
                r11 = r32
                r12 = r33
                r13 = r34
                r14 = r35
                r15 = r36
                r16 = r37
                r17 = r38
                r18 = r39
                r19 = r40
                r20 = r41
                r21 = r42
                com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r0 = createSRef(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<SVItemQueryParams>"})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private static native com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"uint32_t"}) @org.bytedeco.javacpp.annotation.Const int r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.SVQueryRange r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @org.bytedeco.javacpp.annotation.Const int r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r4, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.params.ContentRestrictionsNative r5, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r6, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r7, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"SVMediaLibraryQueryParams::SVCollectionType"}) @org.bytedeco.javacpp.annotation.Const int r8, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r9, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r10, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r11, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r12, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r13, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r14, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector.ItemInfoVectorNative r15, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r16, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r17, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const int r18, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r19, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const boolean r20);
    }

    public SVItemQueryParams() {
            r0 = this;
            r0.<init>()
            return
    }
}
