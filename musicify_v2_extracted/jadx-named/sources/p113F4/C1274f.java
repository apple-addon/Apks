package p113F4;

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
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.C16311C;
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
import p003A3.C0051f;
import p025B3.C0229a;
import p025B3.C0233e;
import p025B3.C0235g;
import p025B3.C0236h;
import p025B3.C0238j;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.C0550x;
import p112F3.C1255m;

/* JADX INFO: renamed from: F4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1274f {

    /* JADX INFO: renamed from: a */
    public static final Pattern f3859a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");

    /* JADX INFO: renamed from: b */
    public static final Pattern f3860b = Pattern.compile("(\\S+?):(\\S+)");

    /* JADX INFO: renamed from: c */
    public static final Map<String, Integer> f3861c;

    /* JADX INFO: renamed from: d */
    public static final Map<String, Integer> f3862d;

    /* JADX INFO: renamed from: F4.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: c */
        public static final C1273e f3863c = new C1273e();

        /* JADX INFO: renamed from: a */
        public final b f3864a;

        /* JADX INFO: renamed from: b */
        public final int f3865b;

        public a(b bVar, int i10) {
            this.f3864a = bVar;
            this.f3865b = i10;
        }
    }

    /* JADX INFO: renamed from: F4.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f3866a;

        /* JADX INFO: renamed from: b */
        public final int f3867b;

        /* JADX INFO: renamed from: c */
        public final String f3868c;

        /* JADX INFO: renamed from: d */
        public final Set<String> f3869d;

        public b(String str, int i10, String str2, Set<String> set) {
            this.f3867b = i10;
            this.f3866a = str;
            this.f3868c = str2;
            this.f3869d = set;
        }
    }

    /* JADX INFO: renamed from: F4.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Comparable<c> {

        /* JADX INFO: renamed from: a */
        public final int f3870a;

        /* JADX INFO: renamed from: b */
        public final C1271c f3871b;

        public c(int i10, C1271c c1271c) {
            this.f3870a = i10;
            this.f3871b = c1271c;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            return Integer.compare(this.f3870a, cVar.f3870a);
        }
    }

    /* JADX INFO: renamed from: F4.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: c */
        public CharSequence f3874c;

        /* JADX INFO: renamed from: a */
        public long f3872a = 0;

        /* JADX INFO: renamed from: b */
        public long f3873b = 0;

        /* JADX INFO: renamed from: d */
        public int f3875d = 2;

        /* JADX INFO: renamed from: e */
        public float f3876e = -3.4028235E38f;

        /* JADX INFO: renamed from: f */
        public int f3877f = 1;

        /* JADX INFO: renamed from: g */
        public int f3878g = 0;

        /* JADX INFO: renamed from: h */
        public float f3879h = -3.4028235E38f;

        /* JADX INFO: renamed from: i */
        public int f3880i = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: j */
        public float f3881j = 1.0f;

        /* JADX INFO: renamed from: k */
        public int f3882k = Integer.MIN_VALUE;

        /* JADX WARN: Code duplicated, block: B:20:0x0032  */
        /* JADX WARN: Code duplicated, block: B:21:0x0034  */
        /* JADX WARN: Code duplicated, block: B:29:0x004d  */
        /* JADX WARN: Code duplicated, block: B:31:0x0053  */
        /* JADX WARN: Code duplicated, block: B:39:0x0069  */
        /* JADX INFO: renamed from: a */
        public final C0229a.a m2234a() {
            Layout.Alignment alignment;
            float f10 = this.f3879h;
            float f11 = -3.4028235E38f;
            if (f10 == -3.4028235E38f) {
                int i10 = this.f3875d;
                if (i10 != 4) {
                    f10 = i10 != 5 ? 0.5f : 1.0f;
                } else {
                    f10 = 0.0f;
                }
            }
            int i11 = this.f3880i;
            if (i11 == Integer.MIN_VALUE) {
                int i12 = this.f3875d;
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
            C0229a.a aVar = new C0229a.a();
            int i13 = this.f3875d;
            if (i13 == 1) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 == 2) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (i13 == 3) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i13 == 4) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i13 != 5) {
                C0051f.m134f(i13, "Unknown textAlignment: ");
                alignment = null;
            } else {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            }
            aVar.f833c = alignment;
            float f12 = this.f3876e;
            int i14 = this.f3877f;
            if (f12 != -3.4028235E38f && i14 == 0 && (f12 < 0.0f || f12 > 1.0f)) {
                f11 = 1.0f;
            } else if (f12 != -3.4028235E38f) {
                f11 = f12;
            } else if (i14 == 0) {
                f11 = 1.0f;
            }
            aVar.f835e = f11;
            aVar.f836f = i14;
            aVar.f837g = this.f3878g;
            aVar.f838h = f10;
            aVar.f839i = i11;
            float f13 = this.f3881j;
            if (i11 == 0) {
                f10 = 1.0f - f10;
            } else if (i11 == 1) {
                f10 = f10 <= 0.5f ? f10 * 2.0f : (1.0f - f10) * 2.0f;
            } else if (i11 != 2) {
                throw new IllegalStateException(String.valueOf(i11));
            }
            aVar.f842l = Math.min(f13, f10);
            aVar.f846p = this.f3882k;
            CharSequence charSequence = this.f3874c;
            if (charSequence != null) {
                aVar.m478b(charSequence);
            }
            return aVar;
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
        f3861c = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        map2.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        map2.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        map2.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        map2.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        map2.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        map2.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        map2.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        f3862d = Collections.unmodifiableMap(map2);
    }

    /* JADX INFO: renamed from: a */
    public static void m2227a(String str, b bVar, List<a> list, SpannableStringBuilder spannableStringBuilder, List<C1271c> list2) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14 = bVar.f3867b;
        int length = spannableStringBuilder.length();
        String str2 = bVar.f3866a;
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
                for (String str3 : bVar.f3869d) {
                    Map<String, Integer> map = f3861c;
                    if (map.containsKey(str3)) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(map.get(str3).intValue()), i14, length, 33);
                    } else {
                        Map<String, Integer> map2 = f3862d;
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
                spannableStringBuilder.setSpan(new C0238j(bVar.f3868c), i14, length, 33);
                break;
            case "ruby":
                int iM2229c = m2229c(list2, str, bVar);
                ArrayList arrayList = new ArrayList(list.size());
                arrayList.addAll(list);
                Collections.sort(arrayList, a.f3863c);
                int i16 = bVar.f3867b;
                int i17 = 0;
                int length2 = 0;
                while (i17 < arrayList.size()) {
                    if ("rt".equals(((a) arrayList.get(i17)).f3864a.f3866a)) {
                        a aVar = (a) arrayList.get(i17);
                        int iM2229c2 = m2229c(list2, str, aVar.f3864a);
                        if (iM2229c2 == i15) {
                            iM2229c2 = iM2229c != i15 ? iM2229c : 1;
                        }
                        int i18 = aVar.f3864a.f3867b - length2;
                        int i19 = aVar.f3865b - length2;
                        CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i18, i19);
                        spannableStringBuilder.delete(i18, i19);
                        spannableStringBuilder.setSpan(new C0235g(charSequenceSubSequence.toString(), iM2229c2), i16, i18, 33);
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
        ArrayList arrayListM2228b = m2228b(list2, str, bVar);
        for (int i20 = 0; i20 < arrayListM2228b.size(); i20 += i12) {
            C1271c c1271c = ((c) arrayListM2228b.get(i20)).f3871b;
            int i21 = c1271c.f3850l;
            if (i21 == -1 && c1271c.f3851m == -1) {
                i10 = -1;
            } else {
                i10 = (c1271c.f3851m == 1 ? (char) 2 : (char) 0) | (i21 == 1 ? (char) 1 : (char) 0);
            }
            if (i10 != -1) {
                int i22 = c1271c.f3850l;
                if (i22 == -1 && c1271c.f3851m == -1) {
                    i13 = -1;
                    i11 = 1;
                } else {
                    i11 = 1;
                    i13 = (i22 == 1 ? 1 : 0) | (c1271c.f3851m == 1 ? 2 : 0);
                }
                C0236h.m485f(spannableStringBuilder, new StyleSpan(i13), i14, length);
            } else {
                i11 = 1;
            }
            if (c1271c.f3848j == i11) {
                spannableStringBuilder.setSpan(new StrikethroughSpan(), i14, length, 33);
            }
            if (c1271c.f3849k == i11) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i14, length, 33);
            }
            if (c1271c.f3845g) {
                if (!c1271c.f3845g) {
                    throw new IllegalStateException("Font color not defined");
                }
                C0236h.m485f(spannableStringBuilder, new ForegroundColorSpan(c1271c.f3844f), i14, length);
            }
            if (c1271c.f3847i) {
                if (!c1271c.f3847i) {
                    throw new IllegalStateException("Background color not defined.");
                }
                C0236h.m485f(spannableStringBuilder, new BackgroundColorSpan(c1271c.f3846h), i14, length);
            }
            if (c1271c.f3843e != null) {
                C0236h.m485f(spannableStringBuilder, new TypefaceSpan(c1271c.f3843e), i14, length);
            }
            int i23 = c1271c.f3852n;
            if (i23 != 1) {
                if (i23 == 2) {
                    C0236h.m485f(spannableStringBuilder, new RelativeSizeSpan(c1271c.f3853o), i14, length);
                } else if (i23 == 3) {
                    C0236h.m485f(spannableStringBuilder, new RelativeSizeSpan(c1271c.f3853o / 100.0f), i14, length);
                }
                i12 = 1;
            } else {
                i12 = 1;
                C0236h.m485f(spannableStringBuilder, new AbsoluteSizeSpan((int) c1271c.f3853o, true), i14, length);
            }
            if (c1271c.f3855q) {
                spannableStringBuilder.setSpan(new C0233e(), i14, length, 33);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: b */
    public static ArrayList m2228b(List list, String str, b bVar) {
        ?? size;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < list.size(); i10++) {
            C1271c c1271c = (C1271c) list.get(i10);
            String str2 = bVar.f3866a;
            if (c1271c.f3839a.isEmpty() && c1271c.f3840b.isEmpty() && c1271c.f3841c.isEmpty() && c1271c.f3842d.isEmpty()) {
                size = TextUtils.isEmpty(str2);
            } else {
                int iM2226a = C1271c.m2226a(C1271c.m2226a(C1271c.m2226a(0, c1271c.f3839a, str, C16311C.BUFFER_FLAG_ENCRYPTED), c1271c.f3840b, str2, 2), c1271c.f3842d, bVar.f3868c, 4);
                if (iM2226a != -1) {
                    if (bVar.f3869d.containsAll(c1271c.f3841c)) {
                        size = iM2226a + (c1271c.f3841c.size() * 4);
                    } else {
                        size = 0;
                    }
                } else {
                    size = 0;
                }
            }
            if (size > 0) {
                arrayList.add(new c(size, c1271c));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static int m2229c(List<C1271c> list, String str, b bVar) {
        ArrayList arrayListM2228b = m2228b(list, str, bVar);
        for (int i10 = 0; i10 < arrayListM2228b.size(); i10++) {
            int i11 = ((c) arrayListM2228b.get(i10)).f3871b.f3854p;
            if (i11 != -1) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static C1272d m2230d(String str, Matcher matcher, C0497K c0497k, ArrayList arrayList) {
        d dVar = new d();
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            dVar.f3872a = C1276h.m2237c(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            dVar.f3873b = C1276h.m2237c(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            m2231e(strGroup3, dVar);
            StringBuilder sb2 = new StringBuilder();
            c0497k.getClass();
            String strM895n = c0497k.m895n(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strM895n)) {
                if (sb2.length() > 0) {
                    sb2.append("\n");
                }
                sb2.append(strM895n.trim());
                strM895n = c0497k.m895n(StandardCharsets.UTF_8);
            }
            dVar.f3874c = m2232f(str, sb2.toString(), arrayList);
            return new C1272d(dVar.m2234a().m477a(), dVar.f3872a, dVar.f3873b);
        } catch (IllegalArgumentException unused) {
            C0550x.m1062g("Skipping cue with bad header: " + matcher.group());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: e */
    public static void m2231e(String str, d dVar) {
        int i10;
        int i11;
        int i12;
        Matcher matcher = f3860b.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    m2233g(strGroup2, dVar);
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
                            C0550x.m1062g("Invalid alignment value: ".concat(strGroup2));
                            i10 = 2;
                            break;
                    }
                    dVar.f3875d = i10;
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
                                C0550x.m1062g("Invalid anchor value: ".concat(strSubstring));
                                i11 = Integer.MIN_VALUE;
                                break;
                        }
                        dVar.f3880i = i11;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    dVar.f3879h = C1276h.m2236b(strGroup2);
                } else if (PlayerConstants.KEY_PLAYBACK_ASSET_SIZE.equals(strGroup)) {
                    dVar.f3881j = C1276h.m2236b(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    if (strGroup2.equals("lr")) {
                        i12 = 2;
                    } else if (strGroup2.equals("rl")) {
                        i12 = 1;
                    } else {
                        C0550x.m1062g("Invalid 'vertical' value: ".concat(strGroup2));
                        i12 = Integer.MIN_VALUE;
                    }
                    dVar.f3882k = i12;
                } else {
                    C0550x.m1062g("Unknown cue setting " + strGroup + ":" + strGroup2);
                }
            } catch (NumberFormatException unused) {
                C0550x.m1062g("Skipping bad cue setting: " + matcher.group());
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:69:0x0105. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static SpannedString m2232f(String str, String str2, List<C1271c> list) {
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
                    m2227a(str, (b) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
                }
                m2227a(str, new b("", 0, "", Collections.EMPTY_SET), Collections.EMPTY_LIST, spannableStringBuilder, list);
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
                            C0550x.m1062g("ignoring unsupported entity: '&" + strSubstring + ";'");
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
                        C1255m.m2200n(!strTrim2.isEmpty());
                        int i15 = C0519d0.f1713a;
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
                            case C13449BR.downloaded /* 117 */:
                                i10 = str3.equals("u") ? 3 : -1;
                                break;
                            case C13449BR.drawableResId /* 118 */:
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
                                        m2227a(str, bVar, arrayList, spannableStringBuilder, list);
                                        if (arrayDeque.isEmpty()) {
                                            arrayList.clear();
                                        } else {
                                            arrayList.add(new a(bVar, spannableStringBuilder.length()));
                                        }
                                        if (bVar.f3866a.equals(str3)) {
                                            break;
                                        }
                                    }
                                } else if (!z11) {
                                    int length2 = spannableStringBuilder.length();
                                    String strTrim3 = strSubstring2.trim();
                                    C1255m.m2200n(!strTrim3.isEmpty());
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

    /* JADX INFO: renamed from: g */
    public static void m2233g(String str, d dVar) {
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
                    C0550x.m1062g("Invalid anchor value: ".concat(strSubstring));
                    i10 = Integer.MIN_VALUE;
                    break;
            }
            dVar.f3878g = i10;
            str = str.substring(0, iIndexOf);
        }
        if (str.endsWith("%")) {
            dVar.f3876e = C1276h.m2236b(str);
            dVar.f3877f = 0;
        } else {
            dVar.f3876e = Integer.parseInt(str);
            dVar.f3877f = 1;
        }
    }
}
