package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.FootHillPublic;
import org.bytedeco.javacpp.IntPointer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final int a() {
        IntPointer intPointer = new IntPointer(1);
        H1.a.n(FootHillPublic.INSTANCE.FairPlayGetDeviceSupportInfo(intPointer, new IntPointer(1)));
        return intPointer.get();
    }
}
