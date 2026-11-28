package com.apple.android.mediaservices.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FilePath.h"}, link = {"mediaplatform"})
@org.bytedeco.javacpp.annotation.Namespace("mediaplatform")
public class FilePath extends org.bytedeco.javacpp.Pointer {
    public FilePath(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.allocate(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
}
