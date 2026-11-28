package Bj;

import Ei.I;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1075h;
import Ei.InterfaceC1078k;
import Gj.w;
import J3.C1334e;
import Re.Q;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import com.google.android.gms.internal.measurement.Y4;
import com.google.android.gms.internal.measurement.Z4;
import java.text.SimpleDateFormat;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.l;
import p087dj.c;
import p087dj.d;
import p087dj.f;
import p130fj.y;
import p330q.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1553a;

    public /* synthetic */ a(int i10) {
        this.f1553a = i10;
    }

    public static final String b(String str) {
        char cCharAt;
        l.g(str, "<this>");
        if (str.length() == 0 || 'a' > (cCharAt = str.charAt(0)) || cCharAt >= '{') {
            return str;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        sb2.append(Character.toUpperCase(cCharAt));
        sb2.append((CharSequence) str, 1, str.length());
        return sb2.toString();
    }

    public static String c(long j10) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Etc/UTC"));
        return simpleDateFormat.format(Long.valueOf(j10));
    }

    public static String d(int i10, StringBuilder sb2) {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getString(R.string.player_time_divider);
        Formatter formatter = new Formatter(sb2, Locale.getDefault());
        return j10 > 0 ? formatter.format("%01d%s%02d%s%02d", Long.valueOf(j10), string, Long.valueOf(j11), string, Long.valueOf(j12)).toString() : formatter.format("%01d%s%02d", Long.valueOf(j11), string, Long.valueOf(j12)).toString();
    }

    public static String e(Context context, int i10) {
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
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getString(R.string.player_time_divider);
        if (i11 > 0) {
            return String.format("%s %d%s%02d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i11), string, Integer.valueOf(i12), context.getResources().getQuantityString(R.plurals.hour_string, i11 + i12));
        }
        return i12 > 0 ? String.format("%s %d%s%02d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i12), string, Integer.valueOf(i10), context.getResources().getQuantityString(R.plurals.minute_string, i12 + i10)) : String.format("%s %d %s", context.getString(R.string.sleeptimer_time_left), Integer.valueOf(i10), context.getResources().getQuantityString(R.plurals.second_string, i10));
    }

    public static Drawable f(Context context, int i10) {
        return N.b().d(context, i10);
    }

    public static String g(Context context, int i10) {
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
            return C1334e.a(context.getResources().getQuantityString(R.plurals.minute, i12, Integer.valueOf(i12)), " ", context.getResources().getQuantityString(R.plurals.second, i13, Integer.valueOf(i13)));
        }
        return context.getResources().getQuantityString(R.plurals.hour, i11, Integer.valueOf(i11)) + " " + context.getResources().getQuantityString(R.plurals.minute, i12, Integer.valueOf(i12)) + " " + context.getResources().getQuantityString(R.plurals.second, i13, Integer.valueOf(i13));
    }

    public static final InterfaceC1075h h(InterfaceC1078k interfaceC1078k) {
        l.g(interfaceC1078k, "<this>");
        InterfaceC1078k interfaceC1078kD = interfaceC1078k.d();
        if (interfaceC1078kD == null || (interfaceC1078k instanceof I)) {
            return null;
        }
        if (!(interfaceC1078kD.d() instanceof I)) {
            return h(interfaceC1078kD);
        }
        if (interfaceC1078kD instanceof InterfaceC1075h) {
            return (InterfaceC1075h) interfaceC1078kD;
        }
        return null;
    }

    public static final boolean i(KeyEvent keyEvent) {
        return (keyEvent.getFlags() & 2) == 2;
    }

    public static final boolean j(int i10, String str) {
        char cCharAt = str.charAt(i10);
        return 'A' <= cCharAt && cCharAt < '[';
    }

    public static final String k(f fVar) {
        l.g(fVar, "<this>");
        String strE = fVar.e();
        l.f(strE, "asString(...)");
        if (!y.f58256a.contains(strE)) {
            for (int i10 = 0; i10 < strE.length(); i10++) {
                char cCharAt = strE.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strE.length() != 0 && Character.isJavaIdentifierStart(strE.codePointAt(0))) {
                String strE2 = fVar.e();
                l.f(strE2, "asString(...)");
                return strE2;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        String strE3 = fVar.e();
        l.f(strE3, "asString(...)");
        sb2.append("`".concat(strE3));
        sb2.append('`');
        return sb2.toString();
    }

    public static final String l(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(k(fVar));
        }
        return sb2.toString();
    }

    public static final String m(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        l.g(lowerRendered, "lowerRendered");
        l.g(lowerPrefix, "lowerPrefix");
        l.g(upperRendered, "upperRendered");
        l.g(upperPrefix, "upperPrefix");
        l.g(foldedPrefix, "foldedPrefix");
        if (!w.E(lowerRendered, lowerPrefix, false) || !w.E(upperRendered, upperPrefix, false)) {
            return null;
        }
        String strSubstring = lowerRendered.substring(lowerPrefix.length());
        l.f(strSubstring, "substring(...)");
        String strSubstring2 = upperRendered.substring(upperPrefix.length());
        l.f(strSubstring2, "substring(...)");
        String strConcat = foldedPrefix.concat(strSubstring);
        if (strSubstring.equals(strSubstring2)) {
            return strConcat;
        }
        if (!p(strSubstring, strSubstring2)) {
            return null;
        }
        return strConcat + '!';
    }

    public static final InterfaceC1072e n(Hi.N n10, c fqName, Mi.c lookupLocation) {
        p288nj.l lVarS;
        l.g(n10, "<this>");
        l.g(fqName, "fqName");
        l.g(lookupLocation, "lookupLocation");
        d dVar = fqName.f56897a;
        if (!dVar.c()) {
            InterfaceC1075h interfaceC1075hG = ((p288nj.a) n10.o0(fqName.b()).l()).g(dVar.f(), lookupLocation);
            InterfaceC1072e interfaceC1072e = interfaceC1075hG instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1075hG : null;
            if (interfaceC1072e != null) {
                return interfaceC1072e;
            }
            InterfaceC1072e interfaceC1072eN = n(n10, fqName.b(), lookupLocation);
            InterfaceC1075h interfaceC1075hG2 = (interfaceC1072eN == null || (lVarS = interfaceC1072eN.S()) == null) ? null : lVarS.g(dVar.f(), lookupLocation);
            if (interfaceC1075hG2 instanceof InterfaceC1072e) {
                return (InterfaceC1072e) interfaceC1075hG2;
            }
        }
        return null;
    }

    public static final String o(String str) {
        l.g(str, "<this>");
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
        l.f(string, "toString(...)");
        return string;
    }

    public static final boolean p(String lower, String upper) {
        l.g(lower, "lower");
        l.g(upper, "upper");
        if (lower.equals(w.B(upper, "?", ""))) {
            return true;
        }
        if (w.x(upper, "?", false) && l.c(lower.concat("?"), upper)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(lower);
        sb2.append(")?");
        return l.c(sb2.toString(), upper);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f1553a) {
            case 2:
                return Integer.valueOf((int) ((L4) I4.f53457b.get()).y());
            default:
                return Boolean.valueOf(((Y4) Z4.f53671b.get()).f());
        }
    }
}
