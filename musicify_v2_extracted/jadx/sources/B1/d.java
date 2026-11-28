package B1;

import A1.l;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BreakIterator f781d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static boolean a(int i10) {
            int type = Character.getType(i10);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }
    }

    public d(CharSequence charSequence, int i10, Locale locale) {
        this.f778a = charSequence;
        if (charSequence.length() < 0) {
            F1.a.a("input start index is outside the CharSequence");
        }
        if (i10 < 0 || i10 > charSequence.length()) {
            F1.a.a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f781d = wordInstance;
        this.f779b = Math.max(0, -50);
        this.f780c = Math.min(charSequence.length(), i10 + 50);
        wordInstance.setText(new l(i10, charSequence));
    }

    public final void a(int i10) {
        boolean z10 = false;
        int i11 = this.f779b;
        int i12 = this.f780c;
        if (i10 <= i12 && i11 <= i10) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbD = A.e.d("Invalid offset: ", i10, ". Valid range is [", i11, " , ");
        sbD.append(i12);
        sbD.append(']');
        F1.a.a(sbD.toString());
    }

    public final boolean b(int i10) {
        int i11 = this.f779b + 1;
        if (i10 > this.f780c || i11 > i10) {
            return false;
        }
        CharSequence charSequence = this.f778a;
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i10))) {
            int i12 = i10 - 1;
            if (!Character.isSurrogate(charSequence.charAt(i12))) {
                if (!androidx.emoji2.text.c.d()) {
                    return false;
                }
                androidx.emoji2.text.c cVarA = androidx.emoji2.text.c.a();
                if (cVarA.c() != 1 || cVarA.b(i12, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean c(int i10) {
        int i11 = this.f779b + 1;
        if (i10 > this.f780c || i11 > i10) {
            return false;
        }
        return a.a(Character.codePointBefore(this.f778a, i10));
    }

    public final boolean d(int i10) {
        a(i10);
        if (!this.f781d.isBoundary(i10)) {
            return false;
        }
        if (f(i10) && f(i10 - 1) && f(i10 + 1)) {
            return false;
        }
        return i10 <= 0 || i10 >= this.f778a.length() - 1 || !(e(i10) || e(i10 + 1));
    }

    public final boolean e(int i10) {
        int i11 = i10 - 1;
        CharSequence charSequence = this.f778a;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i11));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (kotlin.jvm.internal.l.c(unicodeBlockOf, unicodeBlock) && kotlin.jvm.internal.l.c(Character.UnicodeBlock.of(charSequence.charAt(i10)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return kotlin.jvm.internal.l.c(Character.UnicodeBlock.of(charSequence.charAt(i10)), unicodeBlock) && kotlin.jvm.internal.l.c(Character.UnicodeBlock.of(charSequence.charAt(i11)), Character.UnicodeBlock.KATAKANA);
    }

    public final boolean f(int i10) {
        if (i10 >= this.f780c || this.f779b > i10) {
            return false;
        }
        CharSequence charSequence = this.f778a;
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i10)) && !Character.isSurrogate(charSequence.charAt(i10))) {
            if (!androidx.emoji2.text.c.d()) {
                return false;
            }
            androidx.emoji2.text.c cVarA = androidx.emoji2.text.c.a();
            if (cVarA.c() != 1 || cVarA.b(i10, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    public final boolean g(int i10) {
        if (i10 >= this.f780c || this.f779b > i10) {
            return false;
        }
        return a.a(Character.codePointAt(this.f778a, i10));
    }

    public final int h(int i10) {
        a(i10);
        int iFollowing = this.f781d.following(i10);
        return (f(iFollowing + (-1)) && f(iFollowing) && !e(iFollowing)) ? h(iFollowing) : iFollowing;
    }

    public final int i(int i10) {
        a(i10);
        int iPreceding = this.f781d.preceding(i10);
        return (f(iPreceding) && b(iPreceding) && !e(iPreceding)) ? i(iPreceding) : iPreceding;
    }
}
