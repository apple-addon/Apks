package p312p1;

import Aj.C;
import K1.g;
import kotlin.jvm.internal.l;
import p507z1.Q;

/* JADX INFO: renamed from: p1.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5649c extends C {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static C5649c f67887d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f67888e = g.Rtl;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g f67889f = g.Ltr;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Q f67890c;

    @Override // Aj.C
    public final int[] e(int i10) {
        int iD;
        if (g().length() <= 0 || i10 >= g().length()) {
            return null;
        }
        g gVar = f67888e;
        if (i10 < 0) {
            Q q2 = this.f67890c;
            if (q2 == null) {
                l.m("layoutResult");
                throw null;
            }
            iD = q2.f86314b.d(0);
        } else {
            Q q10 = this.f67890c;
            if (q10 == null) {
                l.m("layoutResult");
                throw null;
            }
            int iD2 = q10.f86314b.d(i10);
            iD = j(iD2, gVar) == i10 ? iD2 : iD2 + 1;
        }
        Q q11 = this.f67890c;
        if (q11 == null) {
            l.m("layoutResult");
            throw null;
        }
        if (iD >= q11.f86314b.f86402f) {
            return null;
        }
        return f(j(iD, gVar), j(iD, f67889f) + 1);
    }

    @Override // Aj.C
    public final int[] h(int i10) {
        int iD;
        if (g().length() <= 0 || i10 <= 0) {
            return null;
        }
        int length = g().length();
        g gVar = f67889f;
        if (i10 > length) {
            Q q2 = this.f67890c;
            if (q2 == null) {
                l.m("layoutResult");
                throw null;
            }
            iD = q2.f86314b.d(g().length());
        } else {
            Q q10 = this.f67890c;
            if (q10 == null) {
                l.m("layoutResult");
                throw null;
            }
            int iD2 = q10.f86314b.d(i10);
            iD = j(iD2, gVar) + 1 == i10 ? iD2 : iD2 - 1;
        }
        if (iD < 0) {
            return null;
        }
        return f(j(iD, f67888e), j(iD, gVar) + 1);
    }

    public final int j(int i10, g gVar) {
        Q q2 = this.f67890c;
        if (q2 == null) {
            l.m("layoutResult");
            throw null;
        }
        int iH = q2.h(i10);
        Q q10 = this.f67890c;
        if (q10 == null) {
            l.m("layoutResult");
            throw null;
        }
        if (gVar != q10.i(iH)) {
            Q q11 = this.f67890c;
            if (q11 != null) {
                return q11.h(i10);
            }
            l.m("layoutResult");
            throw null;
        }
        Q q12 = this.f67890c;
        if (q12 != null) {
            return q12.f86314b.c(i10, false) - 1;
        }
        l.m("layoutResult");
        throw null;
    }
}
