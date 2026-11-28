package p041Bj;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17109Z4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import com.google.android.gms.internal.measurement.InterfaceC17102Y4;
import dj.C18164c;
import dj.C18165d;
import dj.C18167f;
import fj.C18507y;
import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p106Ei.InterfaceC1150k;
import p149Gj.C1732w;
import p168Hi.C1990N;
import p195J3.C2495e;
import p271Mi.EnumC3767c;
import p371Re.InterfaceC5193Q;
import p782nj.AbstractC20886a;
import p782nj.InterfaceC20897l;
import p821q.C21686N;

/* JADX INFO: renamed from: Bj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C0433a implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1544a;

    public /* synthetic */ C0433a(int i10) {
        this.f1544a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final String m806b(String str) {
        char cCharAt;
        C19981l.m26525g(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    public static String m807c(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Etc/UTC"));
        return simpleDateFormat.format(Long.valueOf(j10));
    }

    /* JADX INFO: renamed from: d */
    public static String m808d(int i10, StringBuilder sb2) {
        long j10;
        long j11;
        if (i10 >= 3600) {
            j10 = i10 / 3600;
            i10 = (int) (((long) i10) - (3600 * j10));
        } else {
            j10 = 0;
        }
        if (i10 >= 60) {
            j11 = i10 / 60;
            i10 = (int) (((long) i10) - (60 * j11));
        } else {
            j11 = 0;
        }
        long j12 = i10;
        sb2.setLength(0);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getString(R.string.player_time_divider);
        Formatter formatter = new Formatter(sb2, Locale.getDefault());
        return j10 > 0 ? formatter.format("%01d%s%02d%s%02d", Long.valueOf(j10), string, Long.valueOf(j11), string, Long.valueOf(j12)).toString() : formatter.format("%01d%s%02d", Long.valueOf(j11), string, Long.valueOf(j12)).toString();
    }

    /* JADX INFO: renamed from: e */
    public static String m809e(Context context, int i10) {
        int i11;
        int i12 = 0;
        if (i10 >= 3600) {
            i11 = i10 / 3600;
            i10 -= 3600 * i11;
        } else {
            i11 = 0;
        }
        if (i10 >= 60) {
            i12 = i10 / 60;
            i10 -= 60 * i12;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getString(R.string.player_time_divider);
        if (i11 > 0) {
            return String.format("%s %d%s%02d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i11), string, Integer.valueOf(i12), context.getResources().getQuantityString(R.plurals.hour_string, i11 + i12));
        }
        return i12 > 0 ? String.format("%s %d%s%02d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i12), string, Integer.valueOf(i10), context.getResources().getQuantityString(R.plurals.minute_string, i12 + i10)) : String.format("%s %d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i10), context.getResources().getQuantityString(R.plurals.second_string, i10));
    }

    /* JADX INFO: renamed from: f */
    public static Drawable m810f(Context context, int i10) {
        return C21686N.m28361b().m28365d(context, i10);
    }

    /* JADX INFO: renamed from: g */
    public static String m811g(Context context, int i10) {
        int i11;
        int i12 = i10 / 60;
        int i13 = i10 % 60;
        if (i12 >= 60) {
            i11 = i12 / 60;
            i12 %= 60;
        } else {
            i11 = 0;
        }
        if (i11 <= 0) {
            return C2495e.m3980a(context.getResources().getQuantityString(R.plurals.minute, i12, Integer.valueOf(i12)), " ", context.getResources().getQuantityString(R.plurals.second, i13, Integer.valueOf(i13)));
        }
        return context.getResources().getQuantityString(R.plurals.hour, i11, Integer.valueOf(i11)) + " " + context.getResources().getQuantityString(R.plurals.minute, i12, Integer.valueOf(i12)) + " " + context.getResources().getQuantityString(R.plurals.second, i13, Integer.valueOf(i13));
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC1144h m812h(InterfaceC1150k interfaceC1150k) {
        C19981l.m26525g(interfaceC1150k, "<this>");
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1150k.mo1223d();
        if (interfaceC1150kMo1223d == null || (interfaceC1150k instanceof InterfaceC1113I)) {
            return null;
        }
        if (!(interfaceC1150kMo1223d.mo1223d() instanceof InterfaceC1113I)) {
            return m812h(interfaceC1150kMo1223d);
        }
        if (interfaceC1150kMo1223d instanceof InterfaceC1144h) {
            return (InterfaceC1144h) interfaceC1150kMo1223d;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m813i(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m814j(int i10, String str) {
        char cCharAt = str.charAt(i10);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    /* JADX INFO: renamed from: k */
    public static final String m815k(C18167f c18167f) {
        C19981l.m26525g(c18167f, "<this>");
        String strM24185e = c18167f.m24185e();
        C19981l.m26524f(strM24185e, "asString(...)");
        if (!C18507y.f59806a.contains(strM24185e)) {
            for (int i10 = 0; i10 < strM24185e.length(); i10++) {
                char cCharAt = strM24185e.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strM24185e.length() != 0 && Character.isJavaIdentifierStart(strM24185e.codePointAt(0))) {
                String strM24185e2 = c18167f.m24185e();
                C19981l.m26524f(strM24185e2, "asString(...)");
                return strM24185e2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strM24185e3 = c18167f.m24185e();
        C19981l.m26524f(strM24185e3, "asString(...)");
        sb2.append("`".concat(strM24185e3));
        sb2.append('`');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: l */
    public static final String m816l(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C18167f c18167f = (C18167f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(m815k(c18167f));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: m */
    public static final String m817m(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        C19981l.m26525g(lowerRendered, "lowerRendered");
        C19981l.m26525g(lowerPrefix, "lowerPrefix");
        C19981l.m26525g(upperRendered, "upperRendered");
        C19981l.m26525g(upperPrefix, "upperPrefix");
        C19981l.m26525g(foldedPrefix, "foldedPrefix");
        if (!C1732w.m2973E(lowerRendered, lowerPrefix, false) || !C1732w.m2973E(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        C19981l.m26524f(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        C19981l.m26524f(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!m820p(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC1138e m818n(C1990N c1990n, C18164c fqName, EnumC3767c lookupLocation) {
        InterfaceC20897l interfaceC20897lMo1869S;
        C19981l.m26525g(c1990n, "<this>");
        C19981l.m26525g(fqName, "fqName");
        C19981l.m26525g(lookupLocation, "lookupLocation");
        C18165d c18165d = fqName.f58406a;
        if (!c18165d.m24175c()) {
            InterfaceC1144h interfaceC1144hMo8065g = ((AbstractC20886a) c1990n.mo1817o0(fqName.m24169b()).mo1840l()).mo8065g(c18165d.m24177f(), lookupLocation);
            InterfaceC1138e interfaceC1138e = interfaceC1144hMo8065g instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1144hMo8065g : null;
            if (interfaceC1138e != null) {
                return interfaceC1138e;
            }
            InterfaceC1138e interfaceC1138eM818n = m818n(c1990n, fqName.m24169b(), lookupLocation);
            InterfaceC1144h interfaceC1144hMo8065g2 = (interfaceC1138eM818n == null || (interfaceC20897lMo1869S = interfaceC1138eM818n.mo1869S()) == null) ? null : interfaceC20897lMo1869S.mo8065g(c18165d.m24177f(), lookupLocation);
            if (interfaceC1144hMo8065g2 instanceof InterfaceC1138e) {
                return (InterfaceC1138e) interfaceC1144hMo8065g2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static final String m819o(String str) {
        C19981l.m26525g(str, "<this>");
        StringBuilder sb2 = new StringBuilder(str.length());
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = Character.toLowerCase(cCharAt);
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m820p(String lower, String upper) {
        C19981l.m26525g(lower, "lower");
        C19981l.m26525g(upper, "upper");
        if (lower.equals(C1732w.m2970B(upper, "?", ""))) {
            return true;
        }
        if (C1732w.m2979x(upper, "?", false) && C19981l.m26521c(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(lower);
        sb2.append(")?");
        return C19981l.m26521c(sb2.toString(), upper);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f1544a) {
            case 2:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20956y());
            default:
                return Boolean.valueOf(((InterfaceC17102Y4) C17109Z4.f55115b.get()).mo21389f());
        }
    }
}
