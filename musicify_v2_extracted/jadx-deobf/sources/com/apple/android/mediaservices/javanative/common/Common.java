package com.apple.android.mediaservices.javanative.common;

import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Platform(include = {"Common.h"}, link = {"mediaplatform"})
@Namespace("mediaplatform")
public class Common {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"TimeInterval"})
    public static class TimeInterval extends Pointer {
        public TimeInterval(double d10) {
            allocate(d10);
        }

        private native void allocate(double d10);
    }

    static {
        Loader.load();
    }
}
