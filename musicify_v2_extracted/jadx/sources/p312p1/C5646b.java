package p312p1;

import Aj.C;
import java.text.BreakIterator;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: p1.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5646b extends C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C5646b f67883d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BreakIterator f67884c;

    @Override // Aj.C
    public final int[] e(int i10) {
        int length = g().length();
        if (length <= 0 || i10 >= length) {
            return null;
        }
        if (i10 < 0) {
            i10 = 0;
        }
        do {
            BreakIterator breakIterator = this.f67884c;
            if (breakIterator == null) {
                l.m("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f67884c;
                if (breakIterator2 == null) {
                    l.m("impl");
                    throw null;
                }
                int iFollowing = breakIterator2.following(i10);
                if (iFollowing == -1) {
                    return null;
                }
                return f(i10, iFollowing);
            }
            BreakIterator breakIterator3 = this.f67884c;
            if (breakIterator3 == null) {
                l.m("impl");
                throw null;
            }
            i10 = breakIterator3.following(i10);
        } while (i10 != -1);
        return null;
    }

    @Override // Aj.C
    public final int[] h(int i10) {
        int length = g().length();
        if (length <= 0 || i10 <= 0) {
            return null;
        }
        if (i10 > length) {
            i10 = length;
        }
        do {
            BreakIterator breakIterator = this.f67884c;
            if (breakIterator == null) {
                l.m("impl");
                throw null;
            }
            if (breakIterator.isBoundary(i10)) {
                BreakIterator breakIterator2 = this.f67884c;
                if (breakIterator2 == null) {
                    l.m("impl");
                    throw null;
                }
                int iPreceding = breakIterator2.preceding(i10);
                if (iPreceding == -1) {
                    return null;
                }
                return f(iPreceding, i10);
            }
            BreakIterator breakIterator3 = this.f67884c;
            if (breakIterator3 == null) {
                l.m("impl");
                throw null;
            }
            i10 = breakIterator3.preceding(i10);
        } while (i10 != -1);
        return null;
    }
}
