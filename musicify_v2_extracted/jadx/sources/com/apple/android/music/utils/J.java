package com.apple.android.music.utils;

import J3.C1334e;
import android.content.Context;
import android.text.format.DateFormat;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class J extends Bj.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f51137b = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DAY_MONTH_DAY;
        public static final a MONTH_AND_DAY;
        public static final a MONTH_DAY_YEAR;
        public static final a SHORT_DAY_AND_TIME;
        public static final a SHORT_DAY_MONTH_DAY;
        public static final a SHORT_TIME;

        static {
            a aVar = new a("SHORT_TIME", 0);
            SHORT_TIME = aVar;
            a aVar2 = new a("SHORT_DAY_AND_TIME", 1);
            SHORT_DAY_AND_TIME = aVar2;
            a aVar3 = new a("MONTH_AND_DAY", 2);
            MONTH_AND_DAY = aVar3;
            a aVar4 = new a("MONTH_DAY_YEAR", 3);
            MONTH_DAY_YEAR = aVar4;
            a aVar5 = new a("SHORT_DAY_MONTH_DAY", 4);
            SHORT_DAY_MONTH_DAY = aVar5;
            a aVar6 = new a("DAY_MONTH_DAY", 5);
            DAY_MONTH_DAY = aVar6;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51138a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SHORT_TIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.SHORT_DAY_AND_TIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.MONTH_AND_DAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.MONTH_DAY_YEAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.SHORT_DAY_MONTH_DAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.DAY_MONTH_DAY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f51138a = iArr;
        }
    }

    static {
        new J(4);
    }

    public static final String q(Context ctx, int i10, int i11, int i12) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        String quantityString = ctx.getResources().getQuantityString(R.plurals.ax_song_duration_hours, i10, Integer.valueOf(i10));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        String quantityString2 = ctx.getResources().getQuantityString(R.plurals.ax_song_duration_minutes, i11, Integer.valueOf(i11));
        kotlin.jvm.internal.l.f(quantityString2, "getQuantityString(...)");
        String quantityString3 = ctx.getResources().getQuantityString(R.plurals.ax_song_duration_seconds, i12, Integer.valueOf(i12));
        kotlin.jvm.internal.l.f(quantityString3, "getQuantityString(...)");
        String string = ctx.getString(R.string.ax_song_duration_hours_pattern);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return String.format(string, Arrays.copyOf(new Object[]{quantityString, quantityString2, quantityString3}, 3));
    }

    public static final String r(Context ctx, int i10, int i11) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        String quantityString = ctx.getResources().getQuantityString(R.plurals.ax_song_duration_minutes, i10, Integer.valueOf(i10));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        String quantityString2 = ctx.getResources().getQuantityString(R.plurals.ax_song_duration_seconds, i11, Integer.valueOf(i11));
        kotlin.jvm.internal.l.f(quantityString2, "getQuantityString(...)");
        String string = ctx.getString(R.string.ax_song_duration_minutes_pattern);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return String.format(string, Arrays.copyOf(new Object[]{quantityString, quantityString2}, 2));
    }

    public static final String s(Context ctx, Date date, a formatStyle, ZoneId zoneId) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        kotlin.jvm.internal.l.g(formatStyle, "formatStyle");
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMM d");
        String bestDateTimePattern2 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "MMMM d yyyy");
        String bestDateTimePattern3 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEEE, MMM d");
        String bestDateTimePattern4 = DateFormat.getBestDateTimePattern(Locale.getDefault(), "EEE, MMM d");
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        LocalDateTime localDateTimeOf = LocalDateTime.of(calendar.get(1), calendar.get(2) + 1, calendar.get(5), calendar.get(11), calendar.get(12), calendar.get(13));
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        LocalDate localDate = date.toInstant().atZone(zoneId).toLocalDate();
        DateTimeFormatter dateTimeFormatterWithDecimalStyle = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT).withDecimalStyle(DecimalStyle.of(Locale.getDefault()));
        switch (b.f51138a[formatStyle.ordinal()]) {
            case 1:
                String str = localDateTimeOf.format(dateTimeFormatterWithDecimalStyle);
                kotlin.jvm.internal.l.d(str);
                return str;
            case 2:
                return C1334e.a(localDateTimeOf.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.getDefault()), " ", localDateTimeOf.format(dateTimeFormatterWithDecimalStyle));
            case 3:
                String str2 = localDate.format(DateTimeFormatter.ofPattern(bestDateTimePattern, Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
                kotlin.jvm.internal.l.d(str2);
                return str2;
            case 4:
                String str3 = localDate.format(DateTimeFormatter.ofPattern(bestDateTimePattern2, Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
                kotlin.jvm.internal.l.d(str3);
                return str3;
            case 5:
                String str4 = localDate.format(DateTimeFormatter.ofPattern(bestDateTimePattern4, Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
                kotlin.jvm.internal.l.d(str4);
                return str4;
            case 6:
                String str5 = localDate.format(DateTimeFormatter.ofPattern(bestDateTimePattern3, Locale.getDefault()).withDecimalStyle(DecimalStyle.of(Locale.getDefault())));
                kotlin.jvm.internal.l.d(str5);
                return str5;
            default:
                throw new p020ai.n();
        }
    }

    public static final String t(Context ctx, Date date, ZoneId zoneId) {
        kotlin.jvm.internal.l.g(ctx, "ctx");
        ZonedDateTime zonedDateTimeAtZone = date.toInstant().atZone(zoneId);
        String displayName = zonedDateTimeAtZone.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.getDefault());
        try {
            return displayName + " • " + zonedDateTimeAtZone.toLocalTime().format(DateTimeFormatter.ofPattern(DateFormat.getBestDateTimePattern(Locale.getDefault(), DateFormat.is24HourFormat(ctx) ? "HH:mm" : "h:mm a"), Locale.getDefault()));
        } catch (IllegalArgumentException unused) {
            kotlin.jvm.internal.l.d(displayName);
            return displayName;
        } catch (DateTimeException unused2) {
            kotlin.jvm.internal.l.d(displayName);
            return displayName;
        }
    }
}
