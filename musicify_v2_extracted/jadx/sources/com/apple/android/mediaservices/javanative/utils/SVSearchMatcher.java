package com.apple.android.mediaservices.javanative.utils;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"SearchMatcher.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class SVSearchMatcher {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"SearchMatcher"})
    public static class SearchMatcherNative extends Pointer {
        public SearchMatcherNative(@StdString String str, @StdString String str2, int i10, boolean z10) {
            allocate(str, str2, i10, z10);
        }

        private native void allocate(@ByVal @Const @StdString String str, @ByVal @Const @StdString String str2, @ByVal @Cast({"mediaplatform::UnicodeSearch::Options"}) @Const int i10, @ByVal @Const boolean z10);

        public native boolean matches(@StdString String str, @Cast({"mediaplatform::UnicodeSearch::MatchType"}) int i10);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"std::shared_ptr<mediaplatform::SearchMatcher>"})
    @Namespace("")
    public static class SearchMatcherPtr extends Pointer {
        public SearchMatcherPtr() {
            allocate();
        }

        public native void allocate();

        public native SearchMatcherNative get();
    }

    static {
        Loader.load();
    }
}
