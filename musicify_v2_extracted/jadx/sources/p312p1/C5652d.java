package p312p1;

import Aj.C;
import K1.g;
import U0.d;
import kotlin.jvm.internal.l;
import p447w1.y;
import p507z1.C7030s;
import p507z1.Q;

/* JADX INFO: renamed from: p1.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5652d extends C {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C5652d f67893e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f67894f = g.Rtl;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f67895g = g.Ltr;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q f67896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f67897d;

    @Override // Aj.C
    public final int[] e(int i10) {
        int iE;
        if (g().length() <= 0 || i10 >= g().length()) {
            return null;
        }
        try {
            y yVar = this.f67897d;
            if (yVar == null) {
                l.m("node");
                throw null;
            }
            d dVarG = yVar.g();
            int iRound = Math.round(dVarG.f21748d - dVarG.f21746b);
            if (i10 <= 0) {
                i10 = 0;
            }
            Q q2 = this.f67896c;
            if (q2 == null) {
                l.m("layoutResult");
                throw null;
            }
            int iD = q2.f86314b.d(i10);
            Q q10 = this.f67896c;
            if (q10 == null) {
                l.m("layoutResult");
                throw null;
            }
            float f10 = q10.f86314b.f(iD) + iRound;
            Q q11 = this.f67896c;
            if (q11 == null) {
                l.m("layoutResult");
                throw null;
            }
            if (q11 == null) {
                l.m("layoutResult");
                throw null;
            }
            C7030s c7030s = q11.f86314b;
            if (f10 < c7030s.f(c7030s.f86402f - 1)) {
                Q q12 = this.f67896c;
                if (q12 == null) {
                    l.m("layoutResult");
                    throw null;
                }
                iE = q12.f86314b.e(f10);
            } else {
                Q q13 = this.f67896c;
                if (q13 == null) {
                    l.m("layoutResult");
                    throw null;
                }
                iE = q13.f86314b.f86402f;
            }
            return f(i10, j(iE - 1, f67895g) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // Aj.C
    public final int[] h(int i10) {
        int iE;
        if (g().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            y yVar = this.f67897d;
            if (yVar == null) {
                l.m("node");
                throw null;
            }
            d dVarG = yVar.g();
            int iRound = Math.round(dVarG.f21748d - dVarG.f21746b);
            int length = g().length();
            if (length <= i10) {
                i10 = length;
            }
            Q q2 = this.f67896c;
            if (q2 == null) {
                l.m("layoutResult");
                throw null;
            }
            int iD = q2.f86314b.d(i10);
            Q q10 = this.f67896c;
            if (q10 == null) {
                l.m("layoutResult");
                throw null;
            }
            float f10 = q10.f86314b.f(iD) - iRound;
            if (f10 > 0.0f) {
                Q q11 = this.f67896c;
                if (q11 == null) {
                    l.m("layoutResult");
                    throw null;
                }
                iE = q11.f86314b.e(f10);
            } else {
                iE = 0;
            }
            if (i10 == g().length() && iE < iD) {
                iE++;
            }
            return f(j(iE, f67894f), i10);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int j(int i10, g gVar) {
        Q q2 = this.f67896c;
        if (q2 == null) {
            l.m("layoutResult");
            throw null;
        }
        int iH = q2.h(i10);
        Q q10 = this.f67896c;
        if (q10 == null) {
            l.m("layoutResult");
            throw null;
        }
        if (gVar != q10.i(iH)) {
            Q q11 = this.f67896c;
            if (q11 != null) {
                return q11.h(i10);
            }
            l.m("layoutResult");
            throw null;
        }
        Q q12 = this.f67896c;
        if (q12 != null) {
            return q12.f86314b.c(i10, false) - 1;
        }
        l.m("layoutResult");
        throw null;
    }
}
