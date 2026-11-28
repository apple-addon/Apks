package p507z1;

import A.e;
import A1.D;
import F1.a;
import F9.h;
import J3.C1334e;
import K1.g;
import Nj.C1727u0;
import O1.l;
import U0.d;
import V0.C2545k;
import V0.C2547m;
import V0.X;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.Layout;
import com.apple.android.music.library3.Q0;
import java.util.ArrayList;
import kotlin.Unit;
import p042bi.o;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f86313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C7030s f86314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f86316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f86317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f86318f;

    public Q(P p8, C7030s c7030s, long j10) {
        this.f86313a = p8;
        this.f86314b = c7030s;
        this.f86315c = j10;
        ArrayList arrayList = c7030s.f86404h;
        float f10 = 0.0f;
        this.f86316d = arrayList.isEmpty() ? 0.0f : ((C7032u) arrayList.get(0)).f86410a.c();
        if (!arrayList.isEmpty()) {
            C7032u c7032u = (C7032u) v.l0(arrayList);
            f10 = c7032u.f86410a.f() + c7032u.f86415f;
        }
        this.f86317e = f10;
        this.f86318f = c7030s.f86403g;
    }

    public final g a(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.l(i10);
        int length = c7030s.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(i10 == length ? o.s(arrayList) : Q0.r(i10, arrayList));
        return c7032u.f86410a.b(c7032u.d(i10));
    }

    public final d b(int i10) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        C7030s c7030s = this.f86314b;
        c7030s.k(i10);
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.r(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int iD = c7032u.d(i10);
        CharSequence charSequence = c7014b.f86341e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbC = C1334e.c(iD, "offset(", ") is out of bounds [0,");
            sbC.append(charSequence.length());
            sbC.append(')');
            a.a(sbC.toString());
        }
        D d10 = c7014b.f86340d;
        Layout layout = d10.f124f;
        int lineForOffset = layout.getLineForOffset(iD);
        float fG = d10.g(lineForOffset);
        float fE = d10.e(lineForOffset);
        boolean z10 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z10 || zIsRtlCharAt) {
            if (z10 && zIsRtlCharAt) {
                fH = d10.i(iD, false);
                fH2 = d10.i(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fH = d10.h(iD, false);
                fH2 = d10.h(iD + 1, true);
            } else {
                fI = d10.i(iD, false);
                fI2 = d10.i(iD + 1, true);
            }
            float f10 = fH;
            fI = fH2;
            fI2 = f10;
        } else {
            fI = d10.h(iD, false);
            fI2 = d10.h(iD + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        return c7032u.a(new d(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final d c(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.l(i10);
        int length = c7030s.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(i10 == length ? o.s(arrayList) : Q0.r(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int iD = c7032u.d(i10);
        CharSequence charSequence = c7014b.f86341e;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbC = C1334e.c(iD, "offset(", ") is out of bounds [0,");
            sbC.append(charSequence.length());
            sbC.append(']');
            a.a(sbC.toString());
        }
        D d10 = c7014b.f86340d;
        float fH = d10.h(iD, false);
        int lineForOffset = d10.f124f.getLineForOffset(iD);
        return c7032u.a(new d(fH, d10.g(lineForOffset), fH, d10.e(lineForOffset)));
    }

    public final boolean d() {
        long j10 = this.f86315c;
        float f10 = (int) (j10 >> 32);
        C7030s c7030s = this.f86314b;
        return f10 < c7030s.f86400d || c7030s.f86399c || ((float) ((int) (j10 & 4294967295L))) < c7030s.f86401e;
    }

    public final float e(int i10, boolean z10) {
        C7030s c7030s = this.f86314b;
        c7030s.l(i10);
        int length = c7030s.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(i10 == length ? o.s(arrayList) : Q0.r(i10, arrayList));
        return c7032u.f86410a.e(c7032u.d(i10), z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q)) {
            return false;
        }
        Q q2 = (Q) obj;
        return this.f86313a.equals(q2.f86313a) && this.f86314b.equals(q2.f86314b) && l.b(this.f86315c, q2.f86315c) && this.f86316d == q2.f86316d && this.f86317e == q2.f86317e && kotlin.jvm.internal.l.c(this.f86318f, q2.f86318f);
    }

    public final float f(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.m(i10);
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int i11 = i10 - c7032u.f86413d;
        D d10 = c7014b.f86340d;
        return d10.f124f.getLineLeft(i11) + (i11 == d10.f125g + (-1) ? d10.f128j : 0.0f);
    }

    public final float g(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.m(i10);
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int i11 = i10 - c7032u.f86413d;
        D d10 = c7014b.f86340d;
        return d10.f124f.getLineRight(i11) + (i11 == d10.f125g + (-1) ? d10.f129k : 0.0f);
    }

    public final int h(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.m(i10);
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(Q0.s(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        return c7014b.f86340d.f124f.getLineStart(i10 - c7032u.f86413d) + c7032u.f86411b;
    }

    public final int hashCode() {
        return this.f86318f.hashCode() + F9.g.b(this.f86317e, F9.g.b(this.f86316d, h.b((this.f86314b.hashCode() + (this.f86313a.hashCode() * 31)) * 31, 31, this.f86315c), 31), 31);
    }

    public final g i(int i10) {
        C7030s c7030s = this.f86314b;
        c7030s.l(i10);
        int length = c7030s.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(i10 == length ? o.s(arrayList) : Q0.r(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int iD = c7032u.d(i10);
        D d10 = c7014b.f86340d;
        return d10.f124f.getParagraphDirection(d10.f124f.getLineForOffset(iD)) == 1 ? g.Ltr : g.Rtl;
    }

    public final C2545k j(final int i10, final int i11) {
        C7030s c7030s = this.f86314b;
        C7031t c7031t = c7030s.f86397a;
        if (i10 < 0 || i10 > i11 || i11 > c7031t.f86405a.f86347b.length()) {
            StringBuilder sbD = e.d("Start(", i10, ") or End(", i11, ") is out of range [0..");
            sbD.append(c7031t.f86405a.f86347b.length());
            sbD.append("), or start > end!");
            a.a(sbD.toString());
        }
        if (i10 == i11) {
            return C2547m.a();
        }
        final C2545k c2545kA = C2547m.a();
        Q0.u(c7030s.f86404h, C1727u0.d(i10, i11), new p308oi.l() { // from class: z1.r
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                C7032u c7032u = (C7032u) obj;
                C7014b c7014b = c7032u.f86410a;
                int iD = c7032u.d(i10);
                int iD2 = c7032u.d(i11);
                CharSequence charSequence = c7014b.f86341e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    StringBuilder sbD2 = e.d("start(", iD, ") or end(", iD2, ") is out of range [0..");
                    sbD2.append(charSequence.length());
                    sbD2.append("], or start > end!");
                    a.a(sbD2.toString());
                }
                Path path = new Path();
                D d10 = c7014b.f86340d;
                d10.f124f.getSelectionPath(iD, iD2, path);
                int i12 = d10.f126h;
                if (i12 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i12);
                }
                C2545k c2545k = new C2545k(path);
                c2545k.C((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(c7032u.f86415f)) & 4294967295L));
                X.B(c2545kA, c2545k);
                return Unit.f62964a;
            }
        });
        return c2545kA;
    }

    public final long k(int i10) {
        int i11;
        int iH;
        int iH2;
        C7030s c7030s = this.f86314b;
        c7030s.l(i10);
        int length = c7030s.f86397a.f86405a.f86347b.length();
        ArrayList arrayList = c7030s.f86404h;
        C7032u c7032u = (C7032u) arrayList.get(i10 == length ? o.s(arrayList) : Q0.r(i10, arrayList));
        C7014b c7014b = c7032u.f86410a;
        int iD = c7032u.d(i10);
        B1.d dVarJ = c7014b.f86340d.j();
        if (dVarJ.g(dVarJ.i(iD))) {
            dVarJ.a(iD);
            i11 = iD;
            while (i11 != -1 && (!dVarJ.g(i11) || dVarJ.c(i11))) {
                i11 = dVarJ.i(i11);
            }
        } else {
            dVarJ.a(iD);
            if (dVarJ.f(iD)) {
                i11 = (!dVarJ.d(iD) || dVarJ.b(iD)) ? dVarJ.i(iD) : iD;
            } else {
                i11 = dVarJ.b(iD) ? dVarJ.i(iD) : -1;
            }
        }
        if (i11 == -1) {
            i11 = iD;
        }
        if (dVarJ.c(dVarJ.h(iD))) {
            dVarJ.a(iD);
            iH = iD;
            while (iH != -1 && (dVarJ.g(iH) || !dVarJ.c(iH))) {
                iH = dVarJ.h(iH);
            }
        } else {
            dVarJ.a(iD);
            if (dVarJ.b(iD)) {
                if (!dVarJ.d(iD) || dVarJ.f(iD)) {
                    iH2 = dVarJ.h(iD);
                    iH = iH2;
                } else {
                    iH = iD;
                }
            } else if (dVarJ.f(iD)) {
                iH2 = dVarJ.h(iD);
                iH = iH2;
            } else {
                iH = -1;
            }
        }
        if (iH != -1) {
            iD = iH;
        }
        return c7032u.b(C1727u0.d(i11, iD), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f86313a + ", multiParagraph=" + this.f86314b + ", size=" + ((Object) l.c(this.f86315c)) + ", firstBaseline=" + this.f86316d + ", lastBaseline=" + this.f86317e + ", placeholderRects=" + this.f86318f + ')';
    }
}
