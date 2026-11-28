package p004A4;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p047C3.C0519d0;
import p047C3.C0532k;
import p047C3.C0550x;
import p112F3.C1255m;
import p512Yf.C7992b;

/* JADX INFO: renamed from: A4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0064c {

    /* JADX INFO: renamed from: a */
    public final String f237a;

    /* JADX INFO: renamed from: b */
    public final int f238b;

    /* JADX INFO: renamed from: c */
    public final Integer f239c;

    /* JADX INFO: renamed from: d */
    public final Integer f240d;

    /* JADX INFO: renamed from: e */
    public final float f241e;

    /* JADX INFO: renamed from: f */
    public final boolean f242f;

    /* JADX INFO: renamed from: g */
    public final boolean f243g;

    /* JADX INFO: renamed from: h */
    public final boolean f244h;

    /* JADX INFO: renamed from: i */
    public final boolean f245i;

    /* JADX INFO: renamed from: j */
    public final int f246j;

    /* JADX INFO: renamed from: A4.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f247a;

        /* JADX INFO: renamed from: b */
        public final int f248b;

        /* JADX INFO: renamed from: c */
        public final int f249c;

        /* JADX INFO: renamed from: d */
        public final int f250d;

        /* JADX INFO: renamed from: e */
        public final int f251e;

        /* JADX INFO: renamed from: f */
        public final int f252f;

        /* JADX INFO: renamed from: g */
        public final int f253g;

        /* JADX INFO: renamed from: h */
        public final int f254h;

        /* JADX INFO: renamed from: i */
        public final int f255i;

        /* JADX INFO: renamed from: j */
        public final int f256j;

        /* JADX INFO: renamed from: k */
        public final int f257k;

        public a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
            this.f247a = i10;
            this.f248b = i11;
            this.f249c = i12;
            this.f250d = i13;
            this.f251e = i14;
            this.f252f = i15;
            this.f253g = i16;
            this.f254h = i17;
            this.f255i = i18;
            this.f256j = i19;
            this.f257k = i20;
        }
    }

    /* JADX INFO: renamed from: A4.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final Pattern f258a = Pattern.compile("\\{([^}]*)\\}");

        /* JADX INFO: renamed from: b */
        public static final Pattern f259b;

        /* JADX INFO: renamed from: c */
        public static final Pattern f260c;

        /* JADX INFO: renamed from: d */
        public static final Pattern f261d;

        static {
            int i10 = C0519d0.f1713a;
            Locale locale = Locale.US;
            f259b = Pattern.compile(String.format(locale, "\\\\pos\\((%1$s),(%1$s)\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f260c = Pattern.compile(String.format(locale, "\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", "\\s*\\d+(?:\\.\\d+)?\\s*"));
            f261d = Pattern.compile("\\\\an(\\d+)");
        }

        /* JADX INFO: renamed from: a */
        public static PointF m187a(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f259b.matcher(str);
            Matcher matcher2 = f260c.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    C0550x.m1061f("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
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

    public C0064c(String str, int i10, Integer num, Integer num2, float f10, boolean z10, boolean z11, boolean z12, boolean z13, int i11) {
        this.f237a = str;
        this.f238b = i10;
        this.f239c = num;
        this.f240d = num2;
        this.f241e = f10;
        this.f242f = z10;
        this.f243g = z11;
        this.f244h = z12;
        this.f245i = z13;
        this.f246j = i11;
    }

    /* JADX INFO: renamed from: a */
    public static int m184a(String str) {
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
                    C0532k.m1029g("Ignoring unknown alignment: ", str);
                    return -1;
            }
        } catch (NumberFormatException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m185b(String str) {
        try {
            int i10 = Integer.parseInt(str);
            return i10 == 1 || i10 == -1;
        } catch (NumberFormatException e10) {
            C0550x.m1063h("Failed to parse boolean value: '" + str + "'", e10);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Integer m186c(String str) {
        try {
            long j10 = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            C1255m.m2200n(j10 <= 4294967295L);
            return Integer.valueOf(Color.argb(C7992b.m10449i1(((j10 >> 24) & 255) ^ 255), C7992b.m10449i1(j10 & 255), C7992b.m10449i1((j10 >> 8) & 255), C7992b.m10449i1((j10 >> 16) & 255)));
        } catch (IllegalArgumentException e10) {
            C0550x.m1063h("Failed to parse color expression: '" + str + "'", e10);
            return null;
        }
    }
}
