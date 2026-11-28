package p023B1;

import androidx.emoji2.text.C8975c;
import java.text.BreakIterator;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p002A1.C0031l;
import p110F1.C1235a;

/* JADX INFO: renamed from: B1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0219d {

    /* JADX INFO: renamed from: a */
    public final CharSequence f755a;

    /* JADX INFO: renamed from: b */
    public final int f756b;

    /* JADX INFO: renamed from: c */
    public final int f757c;

    /* JADX INFO: renamed from: d */
    public final BreakIterator f758d;

    /* JADX INFO: renamed from: B1.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m438a(int i10) {
            int type = Character.getType(i10);
            return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
        }
    }

    public C0219d(CharSequence charSequence, int i10, Locale locale) {
        this.f755a = charSequence;
        if (charSequence.length() < 0) {
            C1235a.m2146a("input start index is outside the CharSequence");
        }
        if (i10 < 0 || i10 > charSequence.length()) {
            C1235a.m2146a("input end index is outside the CharSequence");
        }
        BreakIterator wordInstance = BreakIterator.getWordInstance(locale);
        this.f758d = wordInstance;
        this.f756b = Math.max(0, -50);
        this.f757c = Math.min(charSequence.length(), i10 + 50);
        wordInstance.setText(new C0031l(i10, charSequence));
    }

    /* JADX INFO: renamed from: a */
    public final void m429a(int i10) {
        boolean z10 = false;
        int i11 = this.f756b;
        int i12 = this.f757c;
        if (i10 <= i12 && i11 <= i10) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbM31d = C0004e.m31d("Invalid offset: ", i10, ". Valid range is [", i11, " , ");
        sbM31d.append(i12);
        sbM31d.append(']');
        C1235a.m2146a(sbM31d.toString());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m430b(int i10) {
        int i11 = this.f756b + 1;
        if (i10 > this.f757c || i11 > i10) {
            return false;
        }
        CharSequence charSequence = this.f755a;
        if (!Character.isLetterOrDigit(Character.codePointBefore(charSequence, i10))) {
            int i12 = i10 - 1;
            if (!Character.isSurrogate(charSequence.charAt(i12))) {
                if (!C8975c.m12122d()) {
                    return false;
                }
                C8975c c8975cM12121a = C8975c.m12121a();
                if (c8975cM12121a.m12124c() != 1 || c8975cM12121a.m12123b(i12, charSequence) == -1) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m431c(int i10) {
        int i11 = this.f756b + 1;
        if (i10 > this.f757c || i11 > i10) {
            return false;
        }
        return a.m438a(Character.codePointBefore(this.f755a, i10));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m432d(int i10) {
        m429a(i10);
        if (!this.f758d.isBoundary(i10)) {
            return false;
        }
        if (m434f(i10) && m434f(i10 - 1) && m434f(i10 + 1)) {
            return false;
        }
        return i10 <= 0 || i10 >= this.f755a.length() - 1 || !(m433e(i10) || m433e(i10 + 1));
    }

    /* JADX INFO: renamed from: e */
    public final boolean m433e(int i10) {
        int i11 = i10 - 1;
        CharSequence charSequence = this.f755a;
        Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(charSequence.charAt(i11));
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.HIRAGANA;
        if (C19981l.m26521c(unicodeBlockOf, unicodeBlock) && C19981l.m26521c(Character.UnicodeBlock.of(charSequence.charAt(i10)), Character.UnicodeBlock.KATAKANA)) {
            return true;
        }
        return C19981l.m26521c(Character.UnicodeBlock.of(charSequence.charAt(i10)), unicodeBlock) && C19981l.m26521c(Character.UnicodeBlock.of(charSequence.charAt(i11)), Character.UnicodeBlock.KATAKANA);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m434f(int i10) {
        if (i10 >= this.f757c || this.f756b > i10) {
            return false;
        }
        CharSequence charSequence = this.f755a;
        if (!Character.isLetterOrDigit(Character.codePointAt(charSequence, i10)) && !Character.isSurrogate(charSequence.charAt(i10))) {
            if (!C8975c.m12122d()) {
                return false;
            }
            C8975c c8975cM12121a = C8975c.m12121a();
            if (c8975cM12121a.m12124c() != 1 || c8975cM12121a.m12123b(i10, charSequence) == -1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m435g(int i10) {
        if (i10 >= this.f757c || this.f756b > i10) {
            return false;
        }
        return a.m438a(Character.codePointAt(this.f755a, i10));
    }

    /* JADX INFO: renamed from: h */
    public final int m436h(int i10) {
        m429a(i10);
        int iFollowing = this.f758d.following(i10);
        return (m434f(iFollowing + (-1)) && m434f(iFollowing) && !m433e(iFollowing)) ? m436h(iFollowing) : iFollowing;
    }

    /* JADX INFO: renamed from: i */
    public final int m437i(int i10) {
        m429a(i10);
        int iPreceding = this.f758d.preceding(i10);
        return (m434f(iPreceding) && m430b(iPreceding) && !m433e(iPreceding)) ? m437i(iPreceding) : iPreceding;
    }
}
