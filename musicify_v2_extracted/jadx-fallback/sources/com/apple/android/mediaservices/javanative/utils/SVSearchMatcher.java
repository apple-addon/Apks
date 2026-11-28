package com.apple.android.mediaservices.javanative.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"SearchMatcher.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class SVSearchMatcher {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"SearchMatcher"})
    public static class SearchMatcherNative extends org.bytedeco.javacpp.Pointer {
        public SearchMatcherNative(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, int r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.allocate(r1, r2, r3, r4)
                return
        }

        private native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"mediaplatform::UnicodeSearch::Options"}) @org.bytedeco.javacpp.annotation.Const int r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Const boolean r4);

        public native boolean matches(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.Cast({"mediaplatform::UnicodeSearch::MatchType"}) int r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"std::shared_ptr<mediaplatform::SearchMatcher>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class SearchMatcherPtr extends org.bytedeco.javacpp.Pointer {
        public SearchMatcherPtr() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        public native void allocate();

        public native com.apple.android.mediaservices.javanative.utils.SVSearchMatcher.SearchMatcherNative get();
    }

    static {
            org.bytedeco.javacpp.Loader.load()
            return
    }

    public SVSearchMatcher() {
            r0 = this;
            r0.<init>()
            return
    }
}
