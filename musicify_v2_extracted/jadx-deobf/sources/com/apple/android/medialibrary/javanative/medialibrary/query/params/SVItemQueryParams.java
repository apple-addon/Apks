package com.apple.android.medialibrary.javanative.medialibrary.query.params;

import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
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
@Platform(include = {"SVItemQueryParams.hpp"}, link = {"androidappmusic"})
public class SVItemQueryParams {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<SVItemQueryParams>"})
    @Namespace("")
    public static class SVItemQueryParamsPtr extends Pointer {
        public static SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr create(int i10, C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, InterfaceC3919g.b bVar, C3916d c3916d, boolean z10, boolean z11, int i11, boolean z12, boolean z13, boolean z14, boolean z15, int i12, boolean z16, ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, boolean z17, boolean z18, int i13, boolean z19, boolean z20) {
            return createSRef(i10, c3924l.f13373a, c3922j.f13369b, aVar.m6007a(), bVar.m6008a(), c3916d.f13312a, z10, z11, i11, z12, z13, z14, z15, i12, z16, itemInfoVectorNative, z17, z18, i13, z19, z20);
        }

        @ByVal
        @Name({"std::make_shared<SVItemQueryParams>"})
        @Namespace("")
        private static native SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr createSRef(@ByRef @Cast({"uint32_t"}) @Const int i10, @ByRef @Const SVSortDescriptor sVSortDescriptor, @ByRef @Const SVQueryRange sVQueryRange, @ByRef @Cast({"SVMediaLibraryQueryParams::SVEntityDownloadState"}) @Const int i11, @ByRef @Const int i12, @ByRef @Const ContentRestrictionsNative contentRestrictionsNative, @ByRef @Const boolean z10, @ByRef @Const boolean z11, @ByRef @Cast({"SVMediaLibraryQueryParams::SVCollectionType"}) @Const int i13, @ByRef @Const boolean z12, @ByRef @Const boolean z13, @ByRef @Const boolean z14, @ByRef @Const boolean z15, @ByRef @Const int i14, @ByRef @Const boolean z16, @ByVal @Const ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative, @ByRef @Const boolean z17, @ByRef @Const boolean z18, @ByRef @Const int i15, @ByRef @Const boolean z19, @ByRef @Const boolean z20);
    }
}
