package com.apple.android.medialibrary.javanative.medialibrary.query;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"Section.h"}, link = {"medialibrarycore"})
@Namespace("mlcore")
public class Section {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"Section"})
    public static class SectionNative extends Pointer {
        @StdString
        public native String localizedTitle();

        @ByRef
        @Const
        public native Range.RangeNative range();
    }
}
