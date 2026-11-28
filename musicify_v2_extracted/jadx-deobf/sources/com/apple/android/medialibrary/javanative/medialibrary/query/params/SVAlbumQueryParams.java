package com.apple.android.medialibrary.javanative.medialibrary.query.params;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import p280N6.C3916d;
import p280N6.C3922j;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVAlbumQueryParams.hpp"}, link = {"androidappmusic"})
public class SVAlbumQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVAlbumQueryParams>"})
    @Namespace("")
    public static class SVAlbumQueryParamsPtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int i10, int i11, C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, InterfaceC3919g.a aVar2, C3916d c3916d, boolean z10, boolean z11, int i12, boolean z12, boolean z13, boolean z14, boolean z15) {
            return createSRef(i10, i11, c3924l.f13373a, c3922j.f13369b, aVar.m6007a(), aVar2.m6007a(), c3916d.f13312a, z10, z11, i12, z12, z13, z14, z15);
        }

        @ByVal
        @Name({"std::make_shared<SVAlbumQueryParams>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Cast({"uint32_t"}) @Const int i11, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i12, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i13, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, @ByRef @Const boolean z10, @ByRef @Const boolean z11, @ByRef @Cast({"uint32_t"}) @Const int i14, @ByRef @Const boolean z12, @ByRef @Const boolean z13, @ByRef @Const boolean z14, @ByRef @Const boolean z15);
    }
}
