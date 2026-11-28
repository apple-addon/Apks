package p941x0;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C17167h0;
import java.time.DayOfWeek;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.chrono.Chronology;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.DecimalStyle;
import java.time.format.FormatStyle;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1717h;
import p149Gj.C1720k;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p679hi.C18962b;

/* JADX INFO: renamed from: x0.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24787N extends AbstractC24786M {

    /* JADX INFO: renamed from: e */
    public static final ZoneId f84393e = ZoneId.of("UTC");

    /* JADX INFO: renamed from: c */
    public final int f84394c;

    /* JADX INFO: renamed from: d */
    public final ArrayList f84395d;

    /* JADX INFO: renamed from: x0.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static DateTimeFormatter m30874a(String str, Locale locale, LinkedHashMap linkedHashMap) {
            String str2 = "P:" + str + locale.toLanguageTag();
            Object objWithDecimalStyle = linkedHashMap.get(str2);
            if (objWithDecimalStyle == null) {
                objWithDecimalStyle = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
                linkedHashMap.put(str2, objWithDecimalStyle);
            }
            C19981l.m26523e(objWithDecimalStyle, "null cannot be cast to non-null type java.time.format.DateTimeFormatter");
            return (DateTimeFormatter) objWithDecimalStyle;
        }
    }

    /* JADX INFO: renamed from: x0.N$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ C18962b f84396a = C17167h0.m21477e(DayOfWeek.values());
    }

    public C24787N(Locale locale) {
        super(locale);
        this.f84394c = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        C18962b c18962b = b.f84396a;
        ArrayList arrayList = new ArrayList(c18962b.mo822d());
        int iMo822d = c18962b.mo822d();
        for (int i10 = 0; i10 < iMo822d; i10++) {
            DayOfWeek dayOfWeek = (DayOfWeek) c18962b.get(i10);
            arrayList.add(new Pair(dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, locale), dayOfWeek.getDisplayName(TextStyle.NARROW_STANDALONE, locale)));
        }
        this.f84395d = arrayList;
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: a */
    public final String mo30863a(long j10, String str, Locale locale) {
        return Instant.ofEpochMilli(j10).atZone(f84393e).toLocalDate().format(a.m30874a(str, locale, this.f84392b));
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: b */
    public final C24785L mo30864b(long j10) {
        LocalDate localDate = Instant.ofEpochMilli(j10).atZone(f84393e).toLocalDate();
        return new C24785L(localDate.getYear(), localDate.getMonthValue(), ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC), localDate.getDayOfMonth());
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: c */
    public final C24792T mo30865c(Locale locale) {
        String input = DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale);
        Pattern patternCompile = Pattern.compile("[^dMy/\\-.]");
        C19981l.m26524f(patternCompile, "compile(...)");
        C19981l.m26525g(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("d{1,2}");
        C19981l.m26524f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("dd");
        C19981l.m26524f(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("M{1,2}");
        C19981l.m26524f(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("MM");
        C19981l.m26524f(strReplaceAll3, "replaceAll(...)");
        Pattern patternCompile4 = Pattern.compile("y{1,4}");
        C19981l.m26524f(patternCompile4, "compile(...)");
        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("yyyy");
        C19981l.m26524f(strReplaceAll4, "replaceAll(...)");
        String strM2866W = C1708A.m2866W(C1732w.m2970B(strReplaceAll4, "My", "M/y"), ".");
        Pattern patternCompile5 = Pattern.compile("[/\\-.]");
        C19981l.m26524f(patternCompile5, "compile(...)");
        Matcher matcher = patternCompile5.matcher(strM2866W);
        C19981l.m26524f(matcher, "matcher(...)");
        C1720k c1720kM2944d = C1725p.m2944d(matcher, 0, strM2866W);
        C19981l.m26522d(c1720kM2944d);
        C1717h c1717hM2933e = c1720kM2944d.f5603c.m2933e(0);
        C19981l.m26522d(c1717hM2933e);
        return new C24792T(strM2866W, c1717hM2933e.f5599a.charAt(0));
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: d */
    public final int mo30866d() {
        return this.f84394c;
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: e */
    public final C24789P mo30867e(int i10, int i11) {
        return m30873k(LocalDate.of(i10, i11, 1));
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: f */
    public final C24789P mo30868f(long j10) {
        return m30873k(Instant.ofEpochMilli(j10).atZone(f84393e).withDayOfMonth(1).toLocalDate());
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: g */
    public final C24785L mo30869g() {
        LocalDate localDateNow = LocalDate.now();
        return new C24785L(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.atTime(LocalTime.MIDNIGHT).atZone(f84393e).toInstant().toEpochMilli(), localDateNow.getDayOfMonth());
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: h */
    public final List<Pair<String, String>> mo30870h() {
        return this.f84395d;
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: i */
    public final C24785L mo30871i(String str, String str2, Locale locale) {
        try {
            LocalDate localDate = LocalDate.parse(str, a.m30874a(str2, locale, this.f84392b));
            return new C24785L(localDate.getYear(), localDate.getMonth().getValue(), localDate.atTime(LocalTime.MIDNIGHT).atZone(f84393e).toInstant().toEpochMilli(), localDate.getDayOfMonth());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    @Override // p941x0.AbstractC24786M
    /* JADX INFO: renamed from: j */
    public final C24789P mo30872j(C24789P c24789p, int i10) {
        return i10 <= 0 ? c24789p : m30873k(Instant.ofEpochMilli(c24789p.f84401e).atZone(f84393e).toLocalDate().plusMonths(i10));
    }

    /* JADX INFO: renamed from: k */
    public final C24789P m30873k(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f84394c;
        if (value < 0) {
            value += 7;
        }
        return new C24789P(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.atTime(LocalTime.MIDNIGHT).atZone(f84393e).toInstant().toEpochMilli());
    }

    public final String toString() {
        return "CalendarModel";
    }
}
