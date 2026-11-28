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
@Platform(include = {"SVMediaLibraryQueryParamsBase.hpp"}, link = {"androidappmusic"})
public class SVMediaLibraryQueryParamsBase {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibraryQueryParamsBase>"})
    @Namespace("")
    public static class SVMediaLibraryQueryParamsBasePtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(g.d dVar, int i10, l lVar, j jVar, g.a aVar, g.b bVar, d dVar2, boolean z10) {
            return createSRef(dVar.a(), i10, lVar.f13206a, jVar.f13202b, aVar.a(), bVar.a(), dVar2.f13147a, z10);
        }

        @ByVal
        @Name({"std::make_shared<SVMediaLibraryQueryParamsBase>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"}) @Const int i10, @ByRef @Cast({"uint32_t"}) @Const int i11, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i12, @ByRef @Const int i13, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, boolean z10);
    }
}
