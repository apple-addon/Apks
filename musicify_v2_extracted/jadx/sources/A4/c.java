package A4;

import C3.C0993k;
import C3.C1005x;
import C3.d0;
import F3.m;
import android.graphics.Color;
import android.graphics.PointF;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f283j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f284a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f285b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f286c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f287d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f288e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f289f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f290g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f291h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f292i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f293j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f294k;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f284a = i10;
            this.f285b = i11;
            this.f286c = i12;
            this.f287d = i13;
            this.f288e = i14;
            this.f289f = i15;
            this.f290g = i16;
            this.f291h = i17;
            this.f292i = i18;
            this.f293j = i19;
            this.f294k = i20;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Pattern f295a = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Pattern f296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Pattern f297c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Pattern f298d;

        static {
            int i10 = d0.f1720a;
            Locale locale = Locale.US;
            f296b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f297c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f298d = Pattern.compile("\\\\an(\\d+)");
        }

        public static PointF a(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f296b.matcher(str);
            Matcher matcher2 = f297c.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    C1005x.f("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            strGroup.getClass();
            float f10 = Float.parseFloat(strGroup.trim());
            strGroup2.getClass();
            return new PointF(f10, Float.parseFloat(strGroup2.trim()));
        }
    }

    public c(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f274a = str;
        this.f275b = i10;
        this.f276c = num;
        this.f277d = num2;
        this.f278e = f10;
        this.f279f = z10;
        this.f280g = z11;
        this.f281h = z12;
        this.f282i = z13;
        this.f283j = i11;
    }

    public static int a(String str) {
        try {
            int i10 = Integer.parseInt(str.trim());
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return i10;
                default:
                    C0993k.g("Ignoring unknown alignment: ", str);
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    public static boolean b(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            C1005x.h("Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    public static Integer c(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            m.n(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(Yf.b.i1(((j10 >> 24) & 255) ^ 255), Yf.b.i1(j10 & 255), Yf.b.i1((j10 >> 8) & 255), Yf.b.i1((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            C1005x.h("Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
