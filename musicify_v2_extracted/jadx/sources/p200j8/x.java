package p200j8;

import android.icu.text.DateIntervalFormat;
import android.icu.util.DateInterval;
import android.icu.util.TimeZone;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Locale;
import kotlin.Pair;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pair<Long, Long> f60354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f60355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f60356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pair<String, String> f60357d;

    public x(Pair<Long, Long> pair, Integer num) {
        String str;
        this.f60354a = pair;
        this.f60355b = num;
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
        this.f60356c = str;
        this.f60357d = new Pair<>(z.a(pair.getFirst().longValue()), z.a(pair.getSecond().longValue()));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return l.c(this.f60354a, xVar.f60354a) && l.c(this.f60355b, xVar.f60355b);
    }

    public final int hashCode() {
        int iHashCode = this.f60354a.hashCode() * 31;
        Integer num = this.f60355b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "DateOption(utcMsRange=" + this.f60354a + ", resId=" + this.f60355b + ")";
    }
}
