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
@Platform(include = {"SVMediaLibraryQueryParamsBase.hpp"}, link = {"androidappmusic"})
public class SVMediaLibraryQueryParamsBase {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVMediaLibraryQueryParamsBase>"})
    @Namespace("")
    public static class SVMediaLibraryQueryParamsBasePtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(InterfaceC3919g.d dVar, int i10, C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, InterfaceC3919g.b bVar, C3916d c3916d, boolean z10) {
            return createSRef(dVar.m6010a(), i10, c3924l.f13373a, c3922j.f13369b, aVar.m6007a(), bVar.m6008a(), c3916d.f13312a, z10);
        }

        @ByVal
        @Name({"std::make_shared<SVMediaLibraryQueryParamsBase>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"SVMediaLibraryQueryParams::SVMediaLibraryQueryParamsType"}) @Const int i10, @ByRef @Cast({"uint32_t"}) @Const int i11, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i12, @ByRef @Const int i13, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, boolean z10);
    }
}
