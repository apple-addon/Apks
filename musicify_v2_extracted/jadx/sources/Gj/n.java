package Gj;

import J3.C1334e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pattern f5566a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5567a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f5568b;

        public a(String str, int i10) {
            this.f5567a = str;
            this.f5568b = i10;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.f5567a, this.f5568b);
            kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
            return new n(patternCompile);
        }
    }

    public n(Pattern pattern) {
        this.f5566a = pattern;
    }

    public static Fj.g c(n nVar, String input) {
        nVar.getClass();
        kotlin.jvm.internal.l.g(input, "input");
        if (input.length() < 0) {
            StringBuilder sbC = C1334e.c(0, "Start index out of bounds: ", ", input length: ");
            sbC.append(input.length());
            throw new IndexOutOfBoundsException(sbC.toString());
        }
        m mVar = new m(nVar, 0, input);
        o nextFunction = o.f5569a;
        kotlin.jvm.internal.l.g(nextFunction, "nextFunction");
        return new Fj.g(mVar, nextFunction);
    }

    private final Object writeReplace() {
        Pattern pattern = this.f5566a;
        String strPattern = pattern.pattern();
        kotlin.jvm.internal.l.f(strPattern, "pattern(...)");
        return new a(strPattern, pattern.flags());
    }

    public final boolean a(CharSequence input) {
        kotlin.jvm.internal.l.g(input, "input");
        return this.f5566a.matcher(input).find();
    }

    public final k b(String input) {
        kotlin.jvm.internal.l.g(input, "input");
        Matcher matcher = this.f5566a.matcher(input);
        kotlin.jvm.internal.l.f(matcher, "matcher(...)");
        return p.d(matcher, 0, input);
    }

    public final k d(CharSequence input) {
        kotlin.jvm.internal.l.g(input, "input");
        Matcher matcher = this.f5566a.matcher(input);
        kotlin.jvm.internal.l.f(matcher, "matcher(...)");
        if (matcher.matches()) {
            return new k(matcher, input);
        }
        return null;
    }

    public final boolean e(CharSequence input) {
        kotlin.jvm.internal.l.g(input, "input");
        return this.f5566a.matcher(input).matches();
    }

    public final String f(String str, String str2) {
        String strReplaceAll = this.f5566a.matcher(str).replaceAll(str2);
        kotlin.jvm.internal.l.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final String g(String input, p308oi.l lVar) {
        kotlin.jvm.internal.l.g(input, "input");
        k kVarB = b(input);
        if (kVarB == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        int i10 = 0;
        do {
            sb2.append((CharSequence) input, i10, kVarB.a().f76976a);
            sb2.append((CharSequence) lVar.invoke(kVarB));
            i10 = kVarB.a().f76977b + 1;
            kVarB = kVarB.next();
            if (i10 >= length) {
                break;
            }
        } while (kVarB != null);
        if (i10 < length) {
            sb2.append((CharSequence) input, i10, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public final List h(int i10, CharSequence input) {
        kotlin.jvm.internal.l.g(input, "input");
        A.Y(i10);
        Matcher matcher = this.f5566a.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            return Bd.c.l(input.toString());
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
        String string = this.f5566a.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }

    public n(String pattern) {
        kotlin.jvm.internal.l.g(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
        this.f5566a = patternCompile;
    }

    public n(String pattern, q option) {
        kotlin.jvm.internal.l.g(pattern, "pattern");
        kotlin.jvm.internal.l.g(option, "option");
        int iA = option.a();
        Pattern patternCompile = Pattern.compile(pattern, (iA & 2) != 0 ? iA | 64 : iA);
        kotlin.jvm.internal.l.f(patternCompile, "compile(...)");
        this.f5566a = patternCompile;
    }
}
