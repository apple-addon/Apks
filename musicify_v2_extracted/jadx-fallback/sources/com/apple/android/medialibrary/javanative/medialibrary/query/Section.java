package com.apple.android.medialibrary.javanative.medialibrary.query;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"Section.h"}, link = {"medialibrarycore"})
@org.bytedeco.javacpp.annotation.Namespace("mlcore")
public class Section {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"Section"})
    public static class SectionNative extends org.bytedeco.javacpp.Pointer {
        public SectionNative() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.StdString
        public native java.lang.String localizedTitle();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.android.medialibrary.javanative.medialibrary.query.Range.RangeNative range();
    }

    public Section() {
            r0 = this;
            r0.<init>()
            return
    }
}
