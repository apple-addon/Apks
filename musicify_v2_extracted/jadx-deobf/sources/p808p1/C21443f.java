package p808p1;

import java.text.BreakIterator;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;

/* JADX INFO: renamed from: p1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21443f extends AbstractC0144C {

    /* JADX INFO: renamed from: d */
    public static C21443f f69591d;

    /* JADX INFO: renamed from: c */
    public BreakIterator f69592c;

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: e */
    public final int[] mo324e(int i10) {
        if (m326g().length() > 0 && i10 < m326g().length()) {
            if (i10 < 0) {
                i10 = 0;
            }
            while (!m28185k(i10) && (!m28185k(i10) || (i10 != 0 && m28185k(i10 - 1)))) {
                BreakIterator breakIterator = this.f69592c;
                if (breakIterator == null) {
                    C19981l.m26531m("impl");
                    throw null;
                }
                i10 = breakIterator.following(i10);
                if (i10 == -1) {
                }
            }
            BreakIterator breakIterator2 = this.f69592c;
            if (breakIterator2 == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            int iFollowing = breakIterator2.following(i10);
            if (iFollowing != -1 && m28184j(iFollowing)) {
                return m325f(i10, iFollowing);
            }
        }
        return null;
    }

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: h */
    public final int[] mo327h(int i10) {
        int length = m326g().length();
        if (length > 0 && i10 > 0) {
            if (i10 > length) {
                i10 = length;
            }
            while (i10 > 0 && !m28185k(i10 - 1) && !m28184j(i10)) {
                BreakIterator breakIterator = this.f69592c;
                if (breakIterator == null) {
                    C19981l.m26531m("impl");
                    throw null;
                }
                i10 = breakIterator.preceding(i10);
                if (i10 == -1) {
                }
            }
            BreakIterator breakIterator2 = this.f69592c;
            if (breakIterator2 == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            int iPreceding = breakIterator2.preceding(i10);
            if (iPreceding != -1 && m28185k(iPreceding) && (iPreceding == 0 || !m28185k(iPreceding - 1))) {
                return m325f(iPreceding, i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m28184j(int i10) {
        if (i10 <= 0 || !m28185k(i10 - 1)) {
            return false;
        }
        return i10 == m326g().length() || !m28185k(i10);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m28185k(int i10) {
        if (i10 < 0 || i10 >= m326g().length()) {
            return false;
        }
        return Character.isLetterOrDigit(m326g().codePointAt(i10));
    }
}
