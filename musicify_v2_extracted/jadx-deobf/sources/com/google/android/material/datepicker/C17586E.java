package com.google.android.material.datepicker;

import android.annotation.TargetApi;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.material.datepicker.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17586E {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference<C17585D> f56084a = new AtomicReference<>();

    /* JADX INFO: renamed from: a */
    public static long m22358a(long j10) {
        Calendar calendarM22362e = m22362e(null);
        calendarM22362e.setTimeInMillis(j10);
        return m22360c(calendarM22362e).getTimeInMillis();
    }

    @TargetApi(24)
    /* JADX INFO: renamed from: b */
    public static DateFormat m22359b(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    /* JADX INFO: renamed from: c */
    public static Calendar m22360c(Calendar calendar) {
        Calendar calendarM22362e = m22362e(calendar);
        Calendar calendarM22362e2 = m22362e(null);
        calendarM22362e2.set(calendarM22362e.get(1), calendarM22362e.get(2), calendarM22362e.get(5));
        return calendarM22362e2;
    }

    /* JADX INFO: renamed from: d */
    public static Calendar m22361d() {
        f56084a.get();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        return calendar;
    }

    /* JADX INFO: renamed from: e */
    public static Calendar m22362e(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"));
        if (calendar == null) {
            calendar2.clear();
            return calendar2;
        }
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        return calendar2;
    }
}
