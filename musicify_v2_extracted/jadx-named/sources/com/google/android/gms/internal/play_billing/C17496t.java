package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17496t {

    /* JADX INFO: renamed from: a */
    public final AbstractC17508w f55612a;

    /* JADX INFO: renamed from: b */
    public boolean f55613b;

    /* JADX INFO: renamed from: c */
    public long f55614c;

    /* JADX INFO: renamed from: d */
    public long f55615d;

    public C17496t(AbstractC17508w abstractC17508w) {
        if (abstractC17508w == null) {
            throw new NullPointerException("ticker");
        }
        this.f55612a = abstractC17508w;
    }

    /* JADX INFO: renamed from: a */
    public final void m22153a() {
        if (this.f55613b) {
            throw new IllegalStateException("This stopwatch is already running.");
        }
        this.f55613b = true;
        this.f55615d = this.f55612a.mo22123a();
    }

    public final String toString() {
        String str;
        long jMo22123a = this.f55613b ? (this.f55612a.mo22123a() - this.f55615d) + this.f55614c : this.f55614c;
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jMo22123a, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jMo22123a / timeUnit2.convert(1L, timeUnit)));
        switch (C17492s.f55609a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return C2495e.m3980a(str2, " ", str);
    }
}
