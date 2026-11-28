package com.apple.android.medialibrary.javanative.medialibrary.query.params;

import N6.d;
import N6.g;
import N6.j;
import N6.l;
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
@Platform(include = {"SVArtistQueryParams.hpp"}, link = {"androidappmusic"})
public class SVArtistQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVArtistQueryParams>"})
    @Namespace("")
    public static class SVArtistQueryParamsPtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int i10, l lVar, j jVar, g.a aVar, d dVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
            return createSRef(i10, lVar.f13206a, jVar.f13202b, aVar.a(), dVar.f13147a, z10, z11, z12, z13, z14);
        }

        @ByVal
        @Name({"std::make_shared<SVArtistQueryParams>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i11, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14);
    }
}
