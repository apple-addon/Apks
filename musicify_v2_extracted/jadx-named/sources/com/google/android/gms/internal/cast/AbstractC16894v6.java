package com.google.android.gms.internal.cast;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16894v6 extends C16652U1 {

    /* JADX INFO: renamed from: d */
    public static final Logger f54788d = Logger.getLogger(AbstractC16894v6.class.getName());

    /* JADX INFO: renamed from: e */
    public static final boolean f54789e = C16770i.f54593e;

    /* JADX INFO: renamed from: c */
    public C16903w6 f54790c;

    public AbstractC16894v6() {
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public static int m20712b(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: c */
    public static int m20713c(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: d */
    public static int m20714d(String str) {
        int length;
        try {
            length = C16788k.m20575a(str);
        } catch (C16779j unused) {
            length = str.getBytes(C16626Q6.f54409a).length;
        }
        return m20712b(length) + length;
    }
}
