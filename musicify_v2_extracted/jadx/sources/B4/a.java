package B4;

import C3.C1005x;
import C3.InterfaceC0997o;
import C3.K;
import Uf.E;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p450w4.c;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f891d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Pattern f892e = Pattern.compile("\\{\\\\.*?\\}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f893a = new StringBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<String> f894b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final K f895c = new K();

    public static B3.a c(Spanned spanned, String str) {
        byte b10;
        byte b11;
        float f10;
        B3.a.C0012a c0012a = new B3.a.C0012a();
        c0012a.f851a = spanned;
        c0012a.f852b = null;
        if (str == null) {
            return c0012a.a();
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
            c0012a.f859i = 0;
        } else if (b10 == 3 || b10 == 4 || b10 == 5) {
            c0012a.f859i = 2;
        } else {
            c0012a.f859i = 1;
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
            c0012a.f857g = 2;
        } else if (b11 == 3 || b11 == 4 || b11 == 5) {
            c0012a.f857g = 0;
        } else {
            c0012a.f857g = 1;
        }
        int i10 = c0012a.f859i;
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
        c0012a.f858h = f10;
        int i11 = c0012a.f857g;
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
        c0012a.f855e = f11;
        c0012a.f856f = 0;
        return c0012a.a();
    }

    public static long d(Matcher matcher, int i10) {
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

    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<c> interfaceC0997o) {
        String str;
        a aVar = this;
        K k10 = aVar.f895c;
        k10.L(bArr, i10 + i11);
        k10.N(i10);
        Charset charsetJ = k10.J();
        if (charsetJ == null) {
            charsetJ = StandardCharsets.UTF_8;
        }
        long j10 = bVar.f80235a;
        long j11 = C.TIME_UNSET;
        ArrayList arrayList = (j10 == C.TIME_UNSET || !bVar.f80236b) ? null : new ArrayList();
        while (true) {
            String strN = k10.n(charsetJ);
            if (strN == null) {
                break;
            }
            if (!strN.isEmpty()) {
                try {
                    Integer.parseInt(strN);
                    String strN2 = k10.n(charsetJ);
                    if (strN2 == null) {
                        C1005x.g("Unexpected end");
                        break;
                    }
                    Matcher matcher = f891d.matcher(strN2);
                    if (matcher.matches()) {
                        long jD = d(matcher, 1);
                        long jD2 = d(matcher, 6);
                        StringBuilder sb2 = aVar.f893a;
                        sb2.setLength(0);
                        long j12 = j11;
                        ArrayList<String> arrayList2 = aVar.f894b;
                        arrayList2.clear();
                        String strN3 = k10.n(charsetJ);
                        while (!TextUtils.isEmpty(strN3)) {
                            if (sb2.length() > 0) {
                                sb2.append("<br>");
                            }
                            String strTrim = strN3.trim();
                            StringBuilder sb3 = new StringBuilder(strTrim);
                            Matcher matcher2 = f892e.matcher(strTrim);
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
                            strN3 = k10.n(charsetJ);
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
                        if (j13 == j12 || jD2 >= j13) {
                            interfaceC0997o.accept(new c(E.E(c(spannedFromHtml, str)), jD, jD2 - jD));
                        } else if (arrayList != null) {
                            arrayList.add(new c(E.E(c(spannedFromHtml, str)), jD, jD2 - jD));
                        }
                        aVar = this;
                        j11 = j12;
                        j10 = j13;
                    } else {
                        C1005x.g("Skipping invalid timing: ".concat(strN2));
                        aVar = this;
                    }
                } catch (NumberFormatException unused) {
                    C1005x.g("Skipping invalid index: ".concat(strN));
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0997o.accept((c) it.next());
            }
        }
    }
}
