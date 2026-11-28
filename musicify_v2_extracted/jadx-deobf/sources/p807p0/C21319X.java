package p807p0;

import p170I.C2079T0;
import p170I.C2126l0;
import p170I.C2137p;
import p298O4.C4368a;
import p419U0.C6543c;
import p558b0.C9733x1;

/* JADX INFO: renamed from: p0.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21319X {

    /* JADX INFO: renamed from: a */
    public static final C2137p f69248a = new C2137p(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b */
    public static final C2079T0 f69249b = new C2079T0(new C9733x1(3), new C4368a(6));

    /* JADX INFO: renamed from: c */
    public static final long f69250c;

    /* JADX INFO: renamed from: d */
    public static final C2126l0<C6543c> f69251d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        f69250c = jFloatToRawIntBits;
        f69251d = new C2126l0<>(new C6543c(jFloatToRawIntBits), 3);
    }
}
