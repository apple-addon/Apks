package p710j8;

import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j8.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19363z {

    /* JADX INFO: renamed from: j8.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61929a;

        static {
            int[] iArr = new int[EnumC19362y.values().length];
            try {
                iArr[EnumC19362y.Today.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC19362y.Tomorrow.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC19362y.ThisWeekend.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC19362y.NextWeekend.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC19362y.ThisMonth.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f61929a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m25666a(long j10) {
        String str = DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneOffset.UTC).format(Instant.ofEpochMilli(j10));
        C19981l.m26524f(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static C19361x m25667b() {
        LocalDate localDateNow = LocalDate.now(ZoneId.systemDefault());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        int value = ((DayOfWeek.FRIDAY.getValue() - localDateNow.getDayOfWeek().getValue()) + 7) % 7;
        LocalDate localDatePlusDays = localDateNow.plusDays(value != 0 ? 7 + ((long) value) : 7L);
        LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(2L);
        ZonedDateTime zonedDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDatePlusDays2.atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new C19361x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(EnumC19362y.NextWeekend.m25665e()));
    }

    /* JADX INFO: renamed from: c */
    public static C19361x m25668c() {
        LocalDate localDateNow = LocalDate.now(ZoneId.systemDefault());
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        ZonedDateTime zonedDateTimeAtStartOfDay = localDateNow.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDateNow.withDayOfMonth(localDateNow.lengthOfMonth()).atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new C19361x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(EnumC19362y.ThisMonth.m25665e()));
    }

    /* JADX INFO: renamed from: d */
    public static C19361x m25669d() {
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        LocalDate localDateNow = LocalDate.now(zoneIdSystemDefault);
        LocalDate localDatePlusDays = localDateNow.plusDays(((DayOfWeek.FRIDAY.getValue() - localDateNow.getDayOfWeek().getValue()) + 7) % 7);
        LocalDate localDatePlusDays2 = localDatePlusDays.plusDays(2L);
        ZonedDateTime zonedDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay(zoneIdSystemDefault);
        ZonedDateTime zonedDateTimeAtStartOfDay2 = localDatePlusDays2.atStartOfDay(zoneIdSystemDefault);
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        return new C19361x(new Pair(Long.valueOf(zonedDateTimeAtStartOfDay.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli()), Long.valueOf(zonedDateTimeAtStartOfDay2.withZoneSameLocal((ZoneId) zoneOffset).toInstant().toEpochMilli())), Integer.valueOf(EnumC19362y.ThisWeekend.m25665e()));
    }

    /* JADX INFO: renamed from: e */
    public static C19361x m25670e() {
        long epochMilli = LocalDate.now(ZoneId.systemDefault()).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
        return new C19361x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(EnumC19362y.Today.m25665e()));
    }

    /* JADX INFO: renamed from: f */
    public static C19361x m25671f() {
        long epochMilli = LocalDate.now(ZoneId.systemDefault()).plusDays(1L).atStartOfDay(ZoneId.systemDefault()).withZoneSameLocal((ZoneId) ZoneOffset.UTC).toInstant().toEpochMilli();
        return new C19361x(new Pair(Long.valueOf(epochMilli), Long.valueOf(epochMilli)), Integer.valueOf(EnumC19362y.Tomorrow.m25665e()));
    }
}
