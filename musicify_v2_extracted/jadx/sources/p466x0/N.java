package p466x0;

import Gj.A;
import Gj.h;
import Gj.k;
import Gj.p;
import Gj.w;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.gms.internal.measurement.C4609h0;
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
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N extends M {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ZoneId f82548e = ZoneId.of("UTC");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f82550d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static DateTimeFormatter a(String str, Locale locale, LinkedHashMap linkedHashMap) {
            String str2 = "P:" + str + locale.toLanguageTag();
            Object objWithDecimalStyle = linkedHashMap.get(str2);
            if (objWithDecimalStyle == null) {
                objWithDecimalStyle = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
                linkedHashMap.put(str2, objWithDecimalStyle);
            }
            l.e(objWithDecimalStyle, "null cannot be cast to non-null type java.time.format.DateTimeFormatter");
            return (DateTimeFormatter) objWithDecimalStyle;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ p169hi.b f82551a = C4609h0.e(DayOfWeek.values());
    }

    public N(Locale locale) {
        super(locale);
        this.f82549c = WeekFields.of(locale).getFirstDayOfWeek().getValue();
        p169hi.b bVar = b.f82551a;
        ArrayList arrayList = new ArrayList(bVar.d());
        int iD = bVar.d();
        for (int i10 = 0; i10 < iD; i10++) {
            DayOfWeek dayOfWeek = (DayOfWeek) bVar.get(i10);
            arrayList.add(new Pair(dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, locale), dayOfWeek.getDisplayName(TextStyle.NARROW_STANDALONE, locale)));
        }
        this.f82550d = arrayList;
    }

    @Override // p466x0.M
    public final String a(long j10, String str, Locale locale) {
        return Instant.ofEpochMilli(j10).atZone(f82548e).toLocalDate().format(a.a(str, locale, this.f82547b));
    }

    @Override // p466x0.M
    public final L b(long j10) {
        LocalDate localDate = Instant.ofEpochMilli(j10).atZone(f82548e).toLocalDate();
        return new L(localDate.getYear(), localDate.getMonthValue(), ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE) * localDate.atStartOfDay().toEpochSecond(ZoneOffset.UTC), localDate.getDayOfMonth());
    }

    @Override // p466x0.M
    public final T c(Locale locale) {
        String input = DateTimeFormatterBuilder.getLocalizedDateTimePattern(FormatStyle.SHORT, null, Chronology.ofLocale(locale), locale);
        Pattern patternCompile = Pattern.compile("[^dMy/\\-.]");
        l.f(patternCompile, "compile(...)");
        l.g(input, "input");
        String strReplaceAll = patternCompile.matcher(input).replaceAll("");
        l.f(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("d{1,2}");
        l.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("dd");
        l.f(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("M{1,2}");
        l.f(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("MM");
        l.f(strReplaceAll3, "replaceAll(...)");
        Pattern patternCompile4 = Pattern.compile("y{1,4}");
        l.f(patternCompile4, "compile(...)");
        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("yyyy");
        l.f(strReplaceAll4, "replaceAll(...)");
        String strW = A.W(w.B(strReplaceAll4, "My", "M/y"), ".");
        Pattern patternCompile5 = Pattern.compile("[/\\-.]");
        l.f(patternCompile5, "compile(...)");
        Matcher matcher = patternCompile5.matcher(strW);
        l.f(matcher, "matcher(...)");
        k kVarD = p.d(matcher, 0, strW);
        l.d(kVarD);
        h hVarE = kVarD.f5557c.e(0);
        l.d(hVarE);
        return new T(strW, hVarE.f5553a.charAt(0));
    }

    @Override // p466x0.M
    public final int d() {
        return this.f82549c;
    }

    @Override // p466x0.M
    public final P e(int i10, int i11) {
        return k(LocalDate.of(i10, i11, 1));
    }

    @Override // p466x0.M
    public final P f(long j10) {
        return k(Instant.ofEpochMilli(j10).atZone(f82548e).withDayOfMonth(1).toLocalDate());
    }

    @Override // p466x0.M
    public final L g() {
        LocalDate localDateNow = LocalDate.now();
        return new L(localDateNow.getYear(), localDateNow.getMonthValue(), localDateNow.atTime(LocalTime.MIDNIGHT).atZone(f82548e).toInstant().toEpochMilli(), localDateNow.getDayOfMonth());
    }

    @Override // p466x0.M
    public final List<Pair<String, String>> h() {
        return this.f82550d;
    }

    @Override // p466x0.M
    public final L i(String str, String str2, Locale locale) {
        try {
            LocalDate localDate = LocalDate.parse(str, a.a(str2, locale, this.f82547b));
            return new L(localDate.getYear(), localDate.getMonth().getValue(), localDate.atTime(LocalTime.MIDNIGHT).atZone(f82548e).toInstant().toEpochMilli(), localDate.getDayOfMonth());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    @Override // p466x0.M
    public final P j(P p8, int i10) {
        return i10 <= 0 ? p8 : k(Instant.ofEpochMilli(p8.f82556e).atZone(f82548e).toLocalDate().plusMonths(i10));
    }

    public final P k(LocalDate localDate) {
        int value = localDate.getDayOfWeek().getValue() - this.f82549c;
        if (value < 0) {
            value += 7;
        }
        return new P(localDate.getYear(), localDate.getMonthValue(), localDate.lengthOfMonth(), value, localDate.atTime(LocalTime.MIDNIGHT).atZone(f82548e).toInstant().toEpochMilli());
    }

    public final String toString() {
        return "CalendarModel";
    }
}
