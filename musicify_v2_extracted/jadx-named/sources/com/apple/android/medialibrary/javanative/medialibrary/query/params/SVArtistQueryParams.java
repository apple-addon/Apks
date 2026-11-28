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
@Platform(include = {"SVArtistQueryParams.hpp"}, link = {"androidappmusic"})
public class SVArtistQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVArtistQueryParams>"})
    @Namespace("")
    public static class SVArtistQueryParamsPtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int i10, C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, C3916d c3916d, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
            return createSRef(i10, c3924l.f13373a, c3922j.f13369b, aVar.m6007a(), c3916d.f13312a, z10, z11, z12, z13, z14);
        }

        @ByVal
        @Name({"std::make_shared<SVArtistQueryParams>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i11, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14);
    }
}
