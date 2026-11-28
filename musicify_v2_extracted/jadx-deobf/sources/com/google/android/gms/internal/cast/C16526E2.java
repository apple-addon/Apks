package com.google.android.gms.internal.cast;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16526E2 {

    /* JADX INFO: renamed from: a */
    public static final C16526E2 f54327a = new C16526E2();

    /* JADX INFO: renamed from: a */
    public static int m20382a(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i11 <= i10) {
            return i10;
        }
        int i12 = i10 + (i10 >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        return i12 < 0 ? Log.LOG_LEVEL_OFF : i12;
    }
}
