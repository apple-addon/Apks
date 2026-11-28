package F4;

import C3.C1005x;
import C3.K;
import C3.d0;
import F3.m;
import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.C;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f3846a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f3847b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, Integer> f3848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map<String, Integer> f3849d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final e f3850c = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f3851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3852b;

        public a(b bVar, int i10) {
            this.f3851a = bVar;
            this.f3852b = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f3853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f3855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Set<String> f3856d;

        public b(String str, int i10, String str2, Set<String> set) {
            this.f3854b = i10;
            this.f3853a = str;
            this.f3855c = str2;
            this.f3856d = set;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final F4.c f3858b;

        public c(int i10, F4.c cVar) {
            this.f3857a = i10;
            this.f3858b = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            return Integer.compare(this.f3857a, cVar.f3857a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f3861c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3859a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3860b = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3862d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f3863e = -3.4028235E38f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3864f = 1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f3865g = 0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f3866h = -3.4028235E38f;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3867i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f3868j = 1.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f3869k = Integer.MIN_VALUE;

        /* JADX WARN: Code duplicated, block: B:20:0x0032  */
        /* JADX WARN: Code duplicated, block: B:21:0x0034  */
        /* JADX WARN: Code duplicated, block: B:29:0x004d  */
        /* JADX WARN: Code duplicated, block: B:31:0x0053  */
        /* JADX WARN: Code duplicated, block: B:39:0x0069  */
        public final B3.a.C0012a a() {
            Layout.Alignment alignment;
            float f10 = this.f3866h;
            float f11 = -3.4028235E38f;
            if (f10 == -3.4028235E38f) {
                int i10 = this.f3862d;
                if (i10 != 4) {
                    f10 = i10 != 5 ? 0.5f : 1.0f;
                } else {
                    f10 = 0.0f;
                }
            }
            int i11 = this.f3867i;
            if (i11 == Integer.MIN_VALUE) {
                int i12 = this.f3862d;
                if (i12 == 1) {
                    i11 = 0;
                } else if (i12 == 3) {
                    i11 = 2;
                } else if (i12 == 4) {
                    i11 = 0;
                } else if (i12 != 5) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
            }
            B3.a.C0012a c0012a = new B3.a.C0012a();
            int i13 = this.f3862d;
            if (i13 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (i13 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i13 == 4) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 != 5) {
                A3.f.f(i13, "Unknown textAlignment: ");
                alignment = null;
            } else {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            c0012a.f853c = alignment;
            float f12 = this.f3863e;
            int i14 = this.f3864f;
            if (f12 != -3.4028235E38f && i14 == 0 && (f12 < 0.0f || f12 > 1.0f)) {
                f11 = 1.0f;
            } else if (f12 != -3.4028235E38f) {
                f11 = f12;
            } else if (i14 == 0) {
                f11 = 1.0f;
            }
            c0012a.f855e = f11;
            c0012a.f856f = i14;
            c0012a.f857g = this.f3865g;
            c0012a.f858h = f10;
            c0012a.f859i = i11;
            float f13 = this.f3868j;
            if (i11 == 0) {
                f10 = 1.0f - f10;
            } else if (i11 == 1) {
                f10 = f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            } else if (i11 != 2) {
                throw new IllegalStateException(String.valueOf(i11));
            }
            c0012a.l = Math.min(f13, f10);
            c0012a.f865p = this.f3869k;
            CharSequence charSequence = this.f3861c;
            if (charSequence != null) {
                c0012a.b(charSequence);
            }
            return c0012a;
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f3848c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f3849d = Collections.unmodifiableMap(map2);
    }

    public static void a(String str, b bVar, List<a> list, SpannableStringBuilder spannableStringBuilder, List<F4.c> list2) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = bVar.f3854b;
        int length = spannableStringBuilder.length();
        String str2 = bVar.f3853a;
        str2.getClass();
        int i15 = -1;
        switch (str2) {
            case "":
            case "lang":
                break;
            case "b":
                spannableStringBuilder.setSpan(new StyleSpan(1), i14, length, 33);
                break;
            case "c":
                for (String str3 : bVar.f3856d) {
                    Map<String, Integer> map = f3848c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str3).intValue()), i14, length, 33);
                    } else {
                        Map<String, Integer> map2 = f3849d;
                        if (map2.containsKey(str3)) {
                            spannableStringBuilder.setSpan(new BackgroundColorSpan(map2.get(str3).intValue()), i14, length, 33);
                        }
                    }
                }
                break;
            case "i":
                spannableStringBuilder.setSpan(new StyleSpan(2), i14, length, 33);
                break;
            case "u":
                spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
                break;
            case "v":
                spannableStringBuilder.setSpan(new B3.j(bVar.f3855c), i14, length, 33);
                break;
            case "ruby":
                int iC = c(list2, str, bVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, a.f3850c);
                int i16 = bVar.f3854b;
                int i17 = 0;
                int length2 = 0;
                while (i17 < arrayList.size()) {
                    if ("rt".equals(((a) arrayList.get(i17)).f3851a.f3853a)) {
                        a aVar = (a) arrayList.get(i17);
                        int iC2 = c(list2, str, aVar.f3851a);
                        if (iC2 == i15) {
                            iC2 = iC != i15 ? iC : 1;
                        }
                        int i18 = aVar.f3851a.f3854b - length2;
                        int i19 = aVar.f3852b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i18, i19);
                        spannableStringBuilder.delete(i18, i19);
                        spannableStringBuilder.setSpan(new B3.g(charSequenceSubSequence.toString(), iC2), i16, i18, 33);
                        length2 = charSequenceSubSequence.length() + length2;
                        i16 = i18;
                    }
                    i17++;
                    i15 = -1;
                }
                break;
            default:
                return;
        }
        ArrayList arrayListB = b(list2, str, bVar);
        for (int i20 = 0; i20 < arrayListB.size(); i20 += i12) {
            F4.c cVar = ((c) arrayListB.get(i20)).f3858b;
            int i21 = cVar.l;
            if (i21 == -1 && cVar.f3838m == -1) {
                i10 = -1;
            } else {
                i10 = (cVar.f3838m == 1 ? (char) 2 : (char) 0) | (i21 == 1 ? (char) 1 : (char) 0);
            }
            if (i10 != -1) {
                int i22 = cVar.l;
                if (i22 == -1 && cVar.f3838m == -1) {
                    i13 = -1;
                    i11 = 1;
                } else {
                    i11 = 1;
                    i13 = (i22 == 1 ? 1 : 0) | (cVar.f3838m == 1 ? 2 : 0);
                }
                B3.h.f(spannableStringBuilder, new StyleSpan(i13), i14, length);
            } else {
                i11 = 1;
            }
            if (cVar.f3836j == i11) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i14, length, 33);
            }
            if (cVar.f3837k == i11) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
            }
            if (cVar.f3833g) {
                if (!cVar.f3833g) {
                    throw new IllegalStateException("Font color not defined");
                }
                B3.h.f(spannableStringBuilder, new ForegroundColorSpan(cVar.f3832f), i14, length);
            }
            if (cVar.f3835i) {
                if (!cVar.f3835i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                B3.h.f(spannableStringBuilder, new BackgroundColorSpan(cVar.f3834h), i14, length);
            }
            if (cVar.f3831e != null) {
                B3.h.f(spannableStringBuilder, new TypefaceSpan(cVar.f3831e), i14, length);
            }
            int i23 = cVar.f3839n;
            if (i23 != 1) {
                if (i23 == 2) {
                    B3.h.f(spannableStringBuilder, new RelativeSizeSpan(cVar.f3840o), i14, length);
                } else if (i23 == 3) {
                    B3.h.f(spannableStringBuilder, new RelativeSizeSpan(cVar.f3840o / 100.0f), i14, length);
                }
                i12 = 1;
            } else {
                i12 = 1;
                B3.h.f(spannableStringBuilder, new AbsoluteSizeSpan((int) cVar.f3840o, true), i14, length);
            }
            if (cVar.f3842q) {
                spannableStringBuilder.setSpan(new B3.e(), i14, length, 33);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static ArrayList b(List list, String str, b bVar) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            F4.c cVar = (F4.c) list.get(i10);
            String str2 = bVar.f3853a;
            if (cVar.f3827a.isEmpty() && cVar.f3828b.isEmpty() && cVar.f3829c.isEmpty() && cVar.f3830d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iA = F4.c.a(F4.c.a(F4.c.a(0, cVar.f3827a, str, C.BUFFER_FLAG_ENCRYPTED), cVar.f3828b, str2, 2), cVar.f3830d, bVar.f3855c, 4);
                if (iA != -1) {
                    if (bVar.f3856d.containsAll(cVar.f3829c)) {
                        size = iA + (cVar.f3829c.size() * 4);
                    } else {
                        size = 0;
                    }
                } else {
                    size = 0;
                }
            }
            if (size > 0) {
                arrayList.add(new c(size, cVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static int c(List<F4.c> list, String str, b bVar) {
        ArrayList arrayListB = b(list, str, bVar);
        for (int i10 = 0; i10 < arrayListB.size(); i10++) {
            int i11 = ((c) arrayListB.get(i10)).f3858b.f3841p;
            if (i11 != -1) {
                return i11;
            }
        }
        return -1;
    }

    public static F4.d d(String str, Matcher matcher, K k10, ArrayList arrayList) {
        d dVar = new d();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            dVar.f3859a = h.c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            dVar.f3860b = h.c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            e(strGroup3, dVar);
            StringBuilder sb2 = new StringBuilder();
            k10.getClass();
            String strN = k10.n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strN)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strN.trim());
                strN = k10.n(StandardCharsets.UTF_8);
            }
            dVar.f3861c = f(str, sb2.toString(), arrayList);
            return new F4.d(dVar.a().a(), dVar.f3859a, dVar.f3860b);
        } catch (IllegalArgumentException unused) {
            C1005x.g("Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void e(String str, d dVar) {
        int i10;
        int i11;
        int i12;
        Matcher matcher = f3847b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    g(strGroup2, dVar);
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            i10 = 2;
                            break;
                        case "end":
                            i10 = 3;
                            break;
                        case "left":
                            i10 = 4;
                            break;
                        case "right":
                            i10 = 5;
                            break;
                        case "start":
                            i10 = 1;
                            break;
                        default:
                            C1005x.g("Invalid alignment value: ".concat(strGroup2));
                            i10 = 2;
                            break;
                    }
                    dVar.f3862d = i10;
                } else if ("position".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        strSubstring.getClass();
                        switch (strSubstring) {
                            case "line-left":
                            case "start":
                                i11 = 0;
                                break;
                            case "center":
                            case "middle":
                                i11 = 1;
                                break;
                            case "line-right":
                            case "end":
                                i11 = 2;
                                break;
                            default:
                                C1005x.g("Invalid anchor value: ".concat(strSubstring));
                                i11 = Integer.MIN_VALUE;
                                break;
                        }
                        dVar.f3867i = i11;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    dVar.f3866h = h.b(strGroup2);
                } else if (PlayerConstants.KEY_PLAYBACK_ASSET_SIZE.equals(strGroup)) {
                    dVar.f3868j = h.b(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    if (strGroup2.equals("lr")) {
                        i12 = 2;
                    } else if (strGroup2.equals("rl")) {
                        i12 = 1;
                    } else {
                        C1005x.g("Invalid 'vertical' value: ".concat(strGroup2));
                        i12 = Integer.MIN_VALUE;
                    }
                    dVar.f3869k = i12;
                } else {
                    C1005x.g("Unknown cue setting " + strGroup + ":" + strGroup2);
                }
            } catch (NumberFormatException unused) {
                C1005x.g("Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:69:0x0105. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static SpannedString f(String str, String str2, List<F4.c> list) {
        int i10;
        char c10;
        int i11 = 2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        while (true) {
            String strTrim = "";
            if (i12 >= str2.length()) {
                while (!arrayDeque.isEmpty()) {
                    a(str, (b) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                a(str, new b("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
                return SpannedString.valueOf(spannableStringBuilder);
            }
            char cCharAt = str2.charAt(i12);
            if (cCharAt == '&') {
                i12++;
                int iIndexOf = str2.indexOf(59, i12);
                int iIndexOf2 = str2.indexOf(32, i12);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(i12, iIndexOf);
                    strSubstring.getClass();
                    switch (strSubstring) {
                        case "gt":
                            spannableStringBuilder.append('>');
                            break;
                        case "lt":
                            spannableStringBuilder.append('<');
                            break;
                        case "amp":
                            spannableStringBuilder.append('&');
                            break;
                        case "nbsp":
                            spannableStringBuilder.append(' ');
                            break;
                        default:
                            C1005x.g("ignoring unsupported entity: '&" + strSubstring + ";'");
                            break;
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i12 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
                i12++;
            } else {
                int length = i12 + 1;
                if (length < str2.length()) {
                    boolean z10 = str2.charAt(length) == '/';
                    int iIndexOf3 = str2.indexOf(62, length);
                    length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                    int i13 = length - 2;
                    boolean z11 = str2.charAt(i13) == '/';
                    int i14 = i12 + (z10 ? i11 : 1);
                    if (!z11) {
                        i13 = length - 1;
                    }
                    String strSubstring2 = str2.substring(i14, i13);
                    if (!strSubstring2.trim().isEmpty()) {
                        String strTrim2 = strSubstring2.trim();
                        m.n(!strTrim2.isEmpty());
                        int i15 = d0.f1720a;
                        String str3 = strTrim2.split("[ \\.]", i11)[0];
                        str3.getClass();
                        switch (str3.hashCode()) {
                            case 98:
                                i10 = str3.equals("b") ? 0 : -1;
                                break;
                            case 99:
                                i10 = str3.equals("c") ? 1 : -1;
                                break;
                            case 105:
                                i10 = str3.equals("i") ? i11 : -1;
                                break;
                            case BR.downloaded /* 117 */:
                                i10 = str3.equals("u") ? 3 : -1;
                                break;
                            case BR.drawableResId /* 118 */:
                                i10 = str3.equals("v") ? 4 : -1;
                                break;
                            case 3650:
                                i10 = str3.equals("rt") ? 5 : -1;
                                break;
                            case 3314158:
                                i10 = str3.equals("lang") ? 6 : -1;
                                break;
                            case 3511770:
                                i10 = str3.equals("ruby") ? 7 : -1;
                                break;
                            default:
                                i10 = -1;
                                break;
                        }
                        switch (i10) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                if (z10) {
                                    while (!arrayDeque.isEmpty()) {
                                        b bVar = (b) arrayDeque.pop();
                                        a(str, bVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                        }
                                        if (bVar.f3853a.equals(str3)) {
                                            break;
                                        }
                                    }
                                } else if (!z11) {
                                    int length2 = spannableStringBuilder.length();
                                    String strTrim3 = strSubstring2.trim();
                                    m.n(!strTrim3.isEmpty());
                                    int iIndexOf4 = strTrim3.indexOf(" ");
                                    if (iIndexOf4 == -1) {
                                        c10 = 0;
                                    } else {
                                        strTrim = strTrim3.substring(iIndexOf4).trim();
                                        c10 = 0;
                                        strTrim3 = strTrim3.substring(0, iIndexOf4);
                                    }
                                    String[] strArrSplit = strTrim3.split("\\.", -1);
                                    String str4 = strArrSplit[c10];
                                    HashSet hashSet = new HashSet();
                                    for (int i16 = 1; i16 < strArrSplit.length; i16++) {
                                        hashSet.add(strArrSplit[i16]);
                                    }
                                    arrayDeque.push(new b(str4, length2, strTrim, hashSet));
                                }
                                break;
                            default:
                                break;
                        }
                    }
                    i12 = length;
                }
                i12 = length;
            }
            i11 = 2;
        }
    }

    public static void g(String str, d dVar) {
        int i10 = 2;
        int iIndexOf = str.indexOf(44);
        if (iIndexOf != -1) {
            String strSubstring = str.substring(iIndexOf + 1);
            strSubstring.getClass();
            switch (strSubstring) {
                case "center":
                case "middle":
                    i10 = 1;
                    break;
                case "end":
                    break;
                case "start":
                    i10 = 0;
                    break;
                default:
                    C1005x.g("Invalid anchor value: ".concat(strSubstring));
                    i10 = Integer.MIN_VALUE;
                    break;
            }
            dVar.f3865g = i10;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            dVar.f3863e = h.b(str);
            dVar.f3864f = 0;
        } else {
            dVar.f3863e = Integer.parseInt(str);
            dVar.f3864f = 1;
        }
    }
}
