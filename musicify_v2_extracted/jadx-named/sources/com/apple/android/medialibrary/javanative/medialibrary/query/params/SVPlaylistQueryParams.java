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
import p280N6.C3921i;
import p280N6.C3922j;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SVPlaylistQueryParams.hpp"}, link = {"androidappmusic"})
public class SVPlaylistQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVPlaylistQueryParams>"})
    @Namespace("")
    public static class SVPlaylistQueryParamsPtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int i10, long j10, boolean z10, C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, C3916d c3916d, boolean z11, C3921i.c cVar, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
            return createSRef(i10, j10, z10, c3924l.f13373a, c3922j.f13369b, aVar.m6007a(), c3916d.f13312a, z11, cVar.m6015a(), z12, z13, z14, z15, z16);
        }

        @ByVal
        @Name({"std::make_shared<SVPlaylistQueryParams>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Const long j10, boolean z10, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i11, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, boolean z11, @ByRef @Cast({""}) @Const int i12, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16);
    }
}
