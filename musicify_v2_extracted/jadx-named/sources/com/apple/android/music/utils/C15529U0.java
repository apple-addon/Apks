package com.apple.android.music.utils;

import p169Hj.C2035a;
import p169Hj.EnumC2037c;

/* JADX INFO: renamed from: com.apple.android.music.utils.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15529U0 {

    /* JADX INFO: renamed from: a */
    public final String f52570a;

    public C15529U0(long j10) {
        int i10 = C2035a.f6615d;
        long jM3379t = C2035a.m3379t(j10, EnumC2037c.HOURS);
        int iM3374o = C2035a.m3374o(j10);
        C2035a.m3376q(j10);
        C2035a.m3375p(j10);
        this.f52570a = jM3379t > 0 ? "%01d%s%02d%s%02d" : iM3374o > 9 ? "%02d%s%02d" : "%01d%s%02d";
    }
}
