package com.google.android.gms.internal.cast;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4526v6 extends U1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Logger f53347d = Logger.getLogger(AbstractC4526v6.class.getName());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53348e = C4416i.f53154e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C4534w6 f53349c;

    public AbstractC4526v6() {
        throw null;
    }

    public static int b(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    public static int c(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    public static int d(String str) {
        int length;
        try {
            length = C4432k.a(str);
        } catch (C4424j unused) {
            length = str.getBytes(Q6.f52973a).length;
        }
        return b(length) + length;
    }
}
