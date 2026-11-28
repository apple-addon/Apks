package com.apple.android.medialibrary.javanative.medialibrary.query;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"MediaLibraryCoreCommon.h"}, link = {"medialibrarycore"})
public class Range {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"mlcore::Range"})
    public static class RangeNative extends Pointer {
        public RangeNative() {
            allocate();
        }

        private native void allocate();

        @Cast({"size_t"})
        @MemberGetter
        @Name({"location"})
        public native int location();

        public native RangeNative location(int i10);

        @Cast({"size_t"})
        @MemberGetter
        @Name({"offset"})
        public native int offset();

        @MemberSetter
        @Name({"offset"})
        public native RangeNative offset(@Cast({"size_t"}) int i10);
    }
}
