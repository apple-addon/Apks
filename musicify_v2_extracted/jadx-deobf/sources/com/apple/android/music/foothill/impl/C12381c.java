package com.apple.android.music.foothill.impl;

import com.apple.android.music.foothill.javanative.FootHillPublic;
import org.bytedeco.javacpp.IntPointer;
import p152H1.C1865a;

/* JADX INFO: renamed from: com.apple.android.music.foothill.impl.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12381c {
    /* JADX INFO: renamed from: a */
    public final int m16343a() {
        IntPointer intPointer = new IntPointer(1);
        C1865a.m3098n(FootHillPublic.INSTANCE.FairPlayGetDeviceSupportInfo(intPointer, new IntPointer(1)));
        return intPointer.get();
    }
}
