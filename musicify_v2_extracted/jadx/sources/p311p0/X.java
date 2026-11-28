package p311p0;

import I.C1250l0;
import I.C1257p;
import I.T0;
import O4.C1791a;
import U0.c;
import p024b0.C3056x1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1257p f67568a = new C1257p(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final T0 f67569b = new T0(new C3056x1(3), new C1791a(6));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f67570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1250l0<c> f67571d;

    static {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L);
        f67570c = jFloatToRawIntBits;
        f67571d = new C1250l0<>(new c(jFloatToRawIntBits), 3);
    }
}
