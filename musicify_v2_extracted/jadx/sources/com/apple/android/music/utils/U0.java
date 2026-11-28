package com.apple.android.music.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f51189a;

    public U0(long j10) {
        int i10 = Hj.a.f6551d;
        long jT = Hj.a.t(j10, Hj.c.HOURS);
        int iO = Hj.a.o(j10);
        Hj.a.q(j10);
        Hj.a.p(j10);
        this.f51189a = jT > 0 ? "%01d%s%02d%s%02d" : iO > 9 ? "%02d%s%02d" : "%01d%s%02d";
    }
}
