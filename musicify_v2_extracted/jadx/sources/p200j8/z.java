package p200j8;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Pair;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f60358a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.Tomorrow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.ThisWeekend.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[y.NextWeekend.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[y.ThisMonth.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f60358a = iArr;
        }
    }

    public static String a(long j10) {
        String str = DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneOffset.UTC).format(Instant.ofEpochMilli(j10));
        l.f(str, "format(...)");
        return str;
    }

    public static x b() {
        LocalDate localDateNow = LocalDate.now(ZoneId.systemDefault());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        int value = ((DayOfWeek.FRIDAY.getValue() - localDateNow.getDayOfWeek().getValue()) + 7) % 7;
        LocalDate localDatePlusDays = localDateNow.plusDays(value != 0 ? 7 + ((long) value) : 7L);
        LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(2L);
        ZonedDateTime zonedDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDatePlusDays2.atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(y.NextWeekend.e()));
    }

    public static x c() {
        LocalDate localDateNow = LocalDate.now(ZoneId.systemDefault());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        ZonedDateTime zonedDateTimeAtStartOfDay = localDateNow.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDateNow.withDayOfMonth(localDateNow.lengthOfMonth()).atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(y.ThisMonth.e()));
    }

    public static x d() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDate localDateNow = LocalDate.now(zoneIdSystemDefault);
        LocalDate localDatePlusDays = localDateNow.plusDays(((DayOfWeek.FRIDAY.getValue() - localDateNow.getDayOfWeek().getValue()) + 7) % 7);
        LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(2L);
        ZonedDateTime zonedDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDatePlusDays2.atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(y.ThisWeekend.e()));
    }

    public static x e() {
        long epochMilli = LocalDate.now(ZoneId.systemDefault()).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
        return new x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(y.Today.e()));
    }

    public static x f() {
        long epochMilli = LocalDate.now(ZoneId.systemDefault()).plusDays(1L).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
        return new x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(y.Tomorrow.e()));
    }
}
