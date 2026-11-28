package com.google.android.gms.internal.play_billing;

import J3.C1334e;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4815t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4827w f54167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f54168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f54169c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f54170d;

    public C4815t(AbstractC4827w abstractC4827w) {
        if (abstractC4827w == null) {
            throw new NullPointerException("ticker");
        }
        this.f54167a = abstractC4827w;
    }

    public final void a() {
        if (this.f54168b) {
            throw new IllegalStateException("This stopwatch is already running.");
        }
        this.f54168b = true;
        this.f54170d = this.f54167a.a();
    }

    public final String toString() {
        String str;
        long jA = this.f54168b ? (this.f54167a.a() - this.f54170d) + this.f54169c : this.f54169c;
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(jA, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(jA, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(jA, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(jA, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(jA, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(jA, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jA / timeUnit2.convert(1L, timeUnit)));
        switch (C4811s.f54164a[timeUnit.ordinal()]) {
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
        return C1334e.a(str2, " ", str);
    }
}
