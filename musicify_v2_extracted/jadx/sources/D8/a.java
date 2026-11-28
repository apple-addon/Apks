package D8;

import Gj.C1149a;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2753a = new a();

    public static Long a(String value) {
        Hj.a aVar;
        int i10 = Hj.a.f6551d;
        l.g(value, "value");
        try {
            aVar = new Hj.a(C1149a.d(value));
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        if (aVar != null) {
            return Long.valueOf(Hj.a.n(aVar.f6552a));
        }
        return null;
    }

    public static long b(String str) {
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
