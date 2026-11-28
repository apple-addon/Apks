package p026B4;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0550x;
import p047C3.InterfaceC0540o;
import p434Uf.AbstractC6765E;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: B4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0239a implements InterfaceC24308n {

    /* JADX INFO: renamed from: d */
    public static final Pattern f872d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e */
    public static final Pattern f873e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a */
    public final StringBuilder f874a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    public final ArrayList<String> f875b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final C0497K f876c = new C0497K();

    /* JADX INFO: renamed from: c */
    public static C0229a m502c(Spanned spanned, String str) {
        byte b10;
        byte b11;
        float f10;
        C0229a.a aVar = new C0229a.a();
        aVar.f831a = spanned;
        aVar.f832b = null;
        if (str == null) {
            return aVar.m477a();
        }
        switch (str) {
            case "{\an1}":
                b10 = 0;
                break;
            case "{\an2}":
                b10 = 6;
                break;
            case "{\an3}":
                b10 = 3;
                break;
            case "{\an4}":
                b10 = 1;
                break;
            case "{\an5}":
                b10 = 7;
                break;
            case "{\an6}":
                b10 = 4;
                break;
            case "{\an7}":
                b10 = 2;
                break;
            case "{\an8}":
                b10 = 8;
                break;
            case "{\an9}":
                b10 = 5;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0 || b10 == 1 || b10 == 2) {
            aVar.f839i = 0;
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            aVar.f839i = 2;
        } else {
            aVar.f839i = 1;
        }
        switch (str) {
            case "{\an1}":
                b11 = 0;
                break;
            case "{\an2}":
                b11 = 1;
                break;
            case "{\an3}":
                b11 = 2;
                break;
            case "{\an4}":
                b11 = 6;
                break;
            case "{\an5}":
                b11 = 7;
                break;
            case "{\an6}":
                b11 = 8;
                break;
            case "{\an7}":
                b11 = 3;
                break;
            case "{\an8}":
                b11 = 4;
                break;
            case "{\an9}":
                b11 = 5;
                break;
            default:
                b11 = -1;
                break;
        }
        if (b11 == 0 || b11 == 1 || b11 == 2) {
            aVar.f837g = 2;
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            aVar.f837g = 0;
        } else {
            aVar.f837g = 1;
        }
        int i10 = aVar.f839i;
        float f11 = 0.08f;
        if (i10 == 0) {
            f10 = 0.08f;
        } else if (i10 == 1) {
            f10 = 0.5f;
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            f10 = 0.92f;
        }
        aVar.f838h = f10;
        int i11 = aVar.f837g;
        if (i11 != 0) {
            if (i11 == 1) {
                f11 = 0.5f;
            } else {
                if (i11 != 2) {
                    throw new IllegalArgumentException();
                }
                f11 = 0.92f;
            }
        }
        aVar.f835e = f11;
        aVar.f836f = 0;
        return aVar.m477a();
    }

    /* JADX INFO: renamed from: d */
    public static long m503d(Matcher matcher, int i10) {
        String strGroup = matcher.group(i10 + 1);
        long j10 = strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L;
        String strGroup2 = matcher.group(i10 + 2);
        strGroup2.getClass();
        long j11 = (Long.parseLong(strGroup2) * DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS) + j10;
        String strGroup3 = matcher.group(i10 + 3);
        strGroup3.getClass();
        long j12 = (Long.parseLong(strGroup3) * 1000) + j11;
        String strGroup4 = matcher.group(i10 + 4);
        if (strGroup4 != null) {
            j12 += Long.parseLong(strGroup4);
        }
        return j12 * 1000;
    }

    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        String str;
        C0239a c0239a = this;
        C0497K c0497k = c0239a.f876c;
        c0497k.m881L(bArr, i10 + i11);
        c0497k.m883N(i10);
        Charset charsetM879J = c0497k.m879J();
        if (charsetM879J == null) {
            charsetM879J = StandardCharsets.UTF_8;
        }
        long j10 = bVar.f82062a;
        long j11 = C16311C.TIME_UNSET;
        ArrayList arrayList = (j10 == C16311C.TIME_UNSET || !bVar.f82063b) ? null : new ArrayList();
        while (true) {
            String strM895n = c0497k.m895n(charsetM879J);
            if (strM895n == null) {
                break;
            }
            if (!strM895n.isEmpty()) {
                try {
                    Integer.parseInt(strM895n);
                    String strM895n2 = c0497k.m895n(charsetM879J);
                    if (strM895n2 == null) {
                        C0550x.m1062g("Unexpected end");
                        break;
                    }
                    Matcher matcher = f872d.matcher(strM895n2);
                    if (matcher.matches()) {
                        long jM503d = m503d(matcher, 1);
                        long jM503d2 = m503d(matcher, 6);
                        StringBuilder sb2 = c0239a.f874a;
                        sb2.setLength(0);
                        long j12 = j11;
                        ArrayList<String> arrayList2 = c0239a.f875b;
                        arrayList2.clear();
                        String strM895n3 = c0497k.m895n(charsetM879J);
                        while (!TextUtils.isEmpty(strM895n3)) {
                            if (sb2.length() > 0) {
                                sb2.append("<br>");
                            }
                            String strTrim = strM895n3.trim();
                            StringBuilder sb3 = new StringBuilder(strTrim);
                            Matcher matcher2 = f873e.matcher(strTrim);
                            int i12 = 0;
                            while (matcher2.find()) {
                                String strGroup = matcher2.group();
                                arrayList2.add(strGroup);
                                int iStart = matcher2.start() - i12;
                                int length = strGroup.length();
                                sb3.replace(iStart, iStart + length, "");
                                i12 += length;
                                j10 = j10;
                            }
                            sb2.append(sb3.toString());
                            strM895n3 = c0497k.m895n(charsetM879J);
                            j10 = j10;
                        }
                        long j13 = j10;
                        Spanned spannedFromHtml = Html.fromHtml(sb2.toString());
                        int i13 = 0;
                        while (true) {
                            if (i13 >= arrayList2.size()) {
                                str = null;
                                break;
                            }
                            str = arrayList2.get(i13);
                            if (str.matches("\\{\\\\an[1-9]\\}")) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        if (j13 == j12 || jM503d2 >= j13) {
                            interfaceC0540o.accept(new C24297c(AbstractC6765E.m9119E(m502c(spannedFromHtml, str)), jM503d, jM503d2 - jM503d));
                        } else if (arrayList != null) {
                            arrayList.add(new C24297c(AbstractC6765E.m9119E(m502c(spannedFromHtml, str)), jM503d, jM503d2 - jM503d));
                        }
                        c0239a = this;
                        j11 = j12;
                        j10 = j13;
                    } else {
                        C0550x.m1062g("Skipping invalid timing: ".concat(strM895n2));
                        c0239a = this;
                    }
                } catch (NumberFormatException unused) {
                    C0550x.m1062g("Skipping invalid index: ".concat(strM895n));
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0540o.accept((C24297c) it.next());
            }
        }
    }
}
