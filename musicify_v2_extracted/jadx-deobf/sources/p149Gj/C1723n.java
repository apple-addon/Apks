package p149Gj;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p128Fj.C1458g;
import p195J3.C2495e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Gj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1723n implements Serializable {

    /* JADX INFO: renamed from: a */
    public final Pattern f5612a;

    /* JADX INFO: renamed from: Gj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final String f5613a;

        /* JADX INFO: renamed from: b */
        public final int f5614b;

        public a(String str, int i10) {
            this.f5613a = str;
            this.f5614b = i10;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.f5613a, this.f5614b);
            C19981l.m26524f(patternCompile, "compile(...)");
            return new C1723n(patternCompile);
        }
    }

    public C1723n(Pattern pattern) {
        this.f5612a = pattern;
    }

    /* JADX INFO: renamed from: c */
    public static C1458g m2934c(C1723n c1723n, String input) {
        c1723n.getClass();
        C19981l.m26525g(input, "input");
        if (input.length() < 0) {
            StringBuilder sbM3981c = C2495e.m3981c(0, "Start index out of bounds: ", ", input length: ");
            sbM3981c.append(input.length());
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        C1722m c1722m = new C1722m(c1723n, 0, input);
        C1724o nextFunction = C1724o.f5615a;
        C19981l.m26525g(nextFunction, "nextFunction");
        return new C1458g(c1722m, nextFunction);
    }

    private final Object writeReplace() {
        Pattern pattern = this.f5612a;
        String strPattern = pattern.pattern();
        C19981l.m26524f(strPattern, "pattern(...)");
        return new a(strPattern, pattern.flags());
    }

    /* JADX INFO: renamed from: a */
    public final boolean m2935a(CharSequence input) {
        C19981l.m26525g(input, "input");
        return this.f5612a.matcher(input).find();
    }

    /* JADX INFO: renamed from: b */
    public final C1720k m2936b(String input) {
        C19981l.m26525g(input, "input");
        Matcher matcher = this.f5612a.matcher(input);
        C19981l.m26524f(matcher, "matcher(...)");
        return C1725p.m2944d(matcher, 0, input);
    }

    /* JADX INFO: renamed from: d */
    public final C1720k m2937d(CharSequence input) {
        C19981l.m26525g(input, "input");
        Matcher matcher = this.f5612a.matcher(input);
        C19981l.m26524f(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new C1720k(matcher, input);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2938e(CharSequence input) {
        C19981l.m26525g(input, "input");
        return this.f5612a.matcher(input).matches();
    }

    /* JADX INFO: renamed from: f */
    public final String m2939f(String str, String str2) {
        String strReplaceAll = this.f5612a.matcher(str).replaceAll(str2);
        C19981l.m26524f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: g */
    public final String m2940g(String input, InterfaceC21233l interfaceC21233l) {
        C19981l.m26525g(input, "input");
        C1720k c1720kM2936b = m2936b(input);
        if (c1720kM2936b == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i10 = 0;
        do {
            sb2.append((CharSequence) input, i10, c1720kM2936b.mo2931a().f78732a);
            sb2.append((CharSequence) interfaceC21233l.invoke(c1720kM2936b));
            i10 = c1720kM2936b.mo2931a().f78733b + 1;
            c1720kM2936b = c1720kM2936b.next();
            if (i10 >= length) {
                break;
            }
        } while (c1720kM2936b != null);
        if (i10 < length) {
            sb2.append((CharSequence) input, i10, length);
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final List m2941h(int i10, CharSequence input) {
        C19981l.m26525g(input, "input");
        C1708A.m2868Y(i10);
        Matcher matcher = this.f5612a.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            return C0354c.m568l(input.toString());
        }
        int i11 = 10;
        if (i10 > 0 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i12 >= 0 && arrayList.size() == i12) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String string = this.f5612a.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    public C1723n(String pattern) {
        C19981l.m26525g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        C19981l.m26524f(patternCompile, "compile(...)");
        this.f5612a = patternCompile;
    }

    public C1723n(String pattern, EnumC1726q option) {
        C19981l.m26525g(pattern, "pattern");
        C19981l.m26525g(option, "option");
        int iM2951a = option.m2951a();
        Pattern patternCompile = Pattern.compile(pattern, (iM2951a & 2) != 0 ? iM2951a | 64 : iM2951a);
        C19981l.m26524f(patternCompile, "compile(...)");
        this.f5612a = patternCompile;
    }
}
