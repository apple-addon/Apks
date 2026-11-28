package p312p1;

import Aj.C;
import java.text.BreakIterator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5656f extends C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C5656f f67906d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BreakIterator f67907c;

    @Override // Aj.C
    public final int[] e(int i10) {
        if (g().length() > 0 && i10 < g().length()) {
            if (i10 < 0) {
                i10 = 0;
            }
            while (!k(i10) && (!k(i10) || (i10 != 0 && k(i10 - 1)))) {
                BreakIterator breakIterator = this.f67907c;
                if (breakIterator == null) {
                    l.m("impl");
                    throw null;
                }
                i10 = breakIterator.following(i10);
                if (i10 == -1) {
                }
            }
            BreakIterator breakIterator2 = this.f67907c;
            if (breakIterator2 == null) {
                l.m("impl");
                throw null;
            }
            int iFollowing = breakIterator2.following(i10);
            if (iFollowing != -1 && j(iFollowing)) {
                return f(i10, iFollowing);
            }
        }
        return null;
    }

    @Override // Aj.C
    public final int[] h(int i10) {
        int length = g().length();
        if (length > 0 && i10 > 0) {
            if (i10 > length) {
                i10 = length;
            }
            while (i10 > 0 && !k(i10 - 1) && !j(i10)) {
                BreakIterator breakIterator = this.f67907c;
                if (breakIterator == null) {
                    l.m("impl");
                    throw null;
                }
                i10 = breakIterator.preceding(i10);
                if (i10 == -1) {
                }
            }
            BreakIterator breakIterator2 = this.f67907c;
            if (breakIterator2 == null) {
                l.m("impl");
                throw null;
            }
            int iPreceding = breakIterator2.preceding(i10);
            if (iPreceding != -1 && k(iPreceding) && (iPreceding == 0 || !k(iPreceding - 1))) {
                return f(iPreceding, i10);
            }
        }
        return null;
    }

    public final boolean j(int i10) {
        if (i10 <= 0 || !k(i10 - 1)) {
            return false;
        }
        return i10 == g().length() || !k(i10);
    }

    public final boolean k(int i10) {
        if (i10 < 0 || i10 >= g().length()) {
            return false;
        }
        return Character.isLetterOrDigit(g().codePointAt(i10));
    }
}
