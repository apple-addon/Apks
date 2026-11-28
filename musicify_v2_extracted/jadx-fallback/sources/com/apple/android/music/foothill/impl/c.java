package com.apple.android.music.foothill.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final int a() {
            r2 = this;
            org.bytedeco.javacpp.IntPointer r2 = new org.bytedeco.javacpp.IntPointer
            r0 = 1
            int[] r1 = new int[]{r0}
            r2.<init>(r1)
            org.bytedeco.javacpp.IntPointer r1 = new org.bytedeco.javacpp.IntPointer
            int[] r0 = new int[]{r0}
            r1.<init>(r0)
            com.apple.android.music.foothill.javanative.FootHillPublic$Companion r0 = com.apple.android.music.foothill.javanative.FootHillPublic.Companion
            int r0 = r0.FairPlayGetDeviceSupportInfo(r2, r1)
            H1.a.n(r0)
            int r2 = r2.get()
            return r2
    }
}
