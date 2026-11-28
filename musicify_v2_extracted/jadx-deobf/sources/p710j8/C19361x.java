package p710j8;

import android.icu.text.DateIntervalFormat;
import android.icu.util.DateInterval;
import android.icu.util.TimeZone;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j8.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19361x {

    /* JADX INFO: renamed from: a */
    public final Pair<Long, Long> f61925a;

    /* JADX INFO: renamed from: b */
    public final Integer f61926b;

    /* JADX INFO: renamed from: c */
    public final String f61927c;

    /* JADX INFO: renamed from: d */
    public final Pair<String, String> f61928d;

    public C19361x(Pair<Long, Long> pair, Integer num) {
        String str;
        this.f61925a = pair;
        this.f61926b = num;
        Instant instantOfEpochMilli = Instant.ofEpochMilli(pair.getFirst().longValue());
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        ZonedDateTime zonedDateTimeAtZone = instantOfEpochMilli.atZone(zoneOffset);
        ZonedDateTime zonedDateTimeAtZone2 = Instant.ofEpochMilli(pair.getSecond().longValue()).atZone(zoneOffset);
        if (LocalDate.now().getYear() == zonedDateTimeAtZone.getYear() && zonedDateTimeAtZone.getYear() == zonedDateTimeAtZone2.getYear()) {
            DateIntervalFormat dateIntervalFormat = DateIntervalFormat.getInstance("MMMd", Locale.getDefault());
            dateIntervalFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = dateIntervalFormat.format(new DateInterval(pair.getFirst().longValue(), pair.getSecond().longValue()));
        } else {
            DateIntervalFormat dateIntervalFormat2 = DateIntervalFormat.getInstance("yMMMd", Locale.getDefault());
            dateIntervalFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
            str = dateIntervalFormat2.format(new DateInterval(pair.getFirst().longValue(), pair.getSecond().longValue()));
        }
        this.f61927c = str;
        this.f61928d = new Pair<>(C19363z.m25666a(pair.getFirst().longValue()), C19363z.m25666a(pair.getSecond().longValue()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19361x)) {
            return false;
        }
        C19361x c19361x = (C19361x) obj;
        return C19981l.m26521c(this.f61925a, c19361x.f61925a) && C19981l.m26521c(this.f61926b, c19361x.f61926b);
    }

    public final int hashCode() {
        int iHashCode = this.f61925a.hashCode() * 31;
        Integer num = this.f61926b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "DateOption(utcMsRange=" + this.f61925a + ", resId=" + this.f61926b + ")";
    }
}
