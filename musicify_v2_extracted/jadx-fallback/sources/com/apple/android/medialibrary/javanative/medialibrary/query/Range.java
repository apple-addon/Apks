package com.apple.android.medialibrary.javanative.medialibrary.query;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"MediaLibraryCoreCommon.h"}, link = {"medialibrarycore"})
public class Range {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"mlcore::Range"})
    public static class RangeNative extends org.bytedeco.javacpp.Pointer {
        public RangeNative() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private native void allocate();

        @org.bytedeco.javacpp.annotation.Cast({"size_t"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"location"})
        public native int location();

        public native com.apple.android.medialibrary.javanative.medialibrary.query.Range.RangeNative location(int r1);

        @org.bytedeco.javacpp.annotation.Cast({"size_t"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Name({"offset"})
        public native int offset();

        @org.bytedeco.javacpp.annotation.MemberSetter
        @org.bytedeco.javacpp.annotation.Name({"offset"})
        public native com.apple.android.medialibrary.javanative.medialibrary.query.Range.RangeNative offset(@org.bytedeco.javacpp.annotation.Cast({"size_t"}) int r1);
    }

    public Range() {
            r0 = this;
            r0.<init>()
            return
    }
}
