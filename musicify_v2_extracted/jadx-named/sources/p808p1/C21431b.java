package p808p1;

import java.text.BreakIterator;
import kotlin.jvm.internal.C19981l;
import p019Aj.AbstractC0144C;

/* JADX INFO: renamed from: p1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21431b extends AbstractC0144C {

    /* JADX INFO: renamed from: d */
    public static C21431b f69568d;

    /* JADX INFO: renamed from: c */
    public BreakIterator f69569c;

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: e */
    public final int[] mo324e(int i10) {
        int length = m326g().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        do {
            BreakIterator breakIterator = this.f69569c;
            if (breakIterator == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f69569c;
                if (breakIterator2 == null) {
                    C19981l.m26531m("impl");
                    throw null;
                }
                int iFollowing = breakIterator2.following(i10);
                if (iFollowing == -1) {
                    return null;
                }
                return m325f(i10, iFollowing);
            }
            BreakIterator breakIterator3 = this.f69569c;
            if (breakIterator3 == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            i10 = breakIterator3.following(i10);
        } while (i10 != -1);
        return null;
    }

    @Override // p019Aj.AbstractC0144C
    /* JADX INFO: renamed from: h */
    public final int[] mo327h(int i10) {
        int length = m326g().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        do {
            BreakIterator breakIterator = this.f69569c;
            if (breakIterator == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f69569c;
                if (breakIterator2 == null) {
                    C19981l.m26531m("impl");
                    throw null;
                }
                int iPreceding = breakIterator2.preceding(i10);
                if (iPreceding == -1) {
                    return null;
                }
                return m325f(iPreceding, i10);
            }
            BreakIterator breakIterator3 = this.f69569c;
            if (breakIterator3 == null) {
                C19981l.m26531m("impl");
                throw null;
            }
            i10 = breakIterator3.preceding(i10);
        } while (i10 != -1);
        return null;
    }
}
