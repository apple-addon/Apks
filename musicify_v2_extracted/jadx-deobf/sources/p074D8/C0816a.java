package p074D8;

import java.time.Period;
import java.time.temporal.ChronoUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p169Hj.C2035a;

/* JADX INFO: renamed from: D8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0816a {

    /* JADX INFO: renamed from: a */
    public static final C0816a f2755a = new C0816a();

    /* JADX INFO: renamed from: a */
    public static Long m1462a(String value) {
        C2035a c2035a;
        int i10 = C2035a.f6615d;
        C19981l.m26525g(value, "value");
        try {
            c2035a = new C2035a(C1710a.m2890d(value));
        } catch (IllegalArgumentException unused) {
            c2035a = null;
        }
        if (c2035a != null) {
            return Long.valueOf(C2035a.m3373n(c2035a.f6616a));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static long m1463b(String str) {
        Period period;
        try {
            period = Period.parse(str);
        } catch (Exception e10) {
            e10.getMessage();
            period = Period.ZERO;
        }
        return (ChronoUnit.DAYS.getDuration().toMillis() * ((long) period.getDays())) + (ChronoUnit.MONTHS.getDuration().toMillis() * ((long) period.getMonths())) + (ChronoUnit.YEARS.getDuration().toMillis() * ((long) period.getYears()));
    }
}
