package p233l0;

import Nj.C1727u0;
import U0.c;
import U0.d;
import android.graphics.PointF;
import p024b0.O1;
import p024b0.U0;
import p252m1.A;
import p312p1.p1;
import p507z1.C7030s;
import p507z1.O;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: l0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5291l0 {
    public static final long a(long j10, CharSequence charSequence) {
        int i10 = W.f86328c;
        int iCharCount = (int) (j10 >> 32);
        int iCharCount2 = (int) (4294967295L & j10);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (n(iCodePointBefore) && (m(iCodePointAt) || l(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (n(iCodePointBefore));
            return C1727u0.d(iCharCount, iCharCount2);
        }
        if (!n(iCodePointAt)) {
            return j10;
        }
        if (!m(iCodePointBefore) && !l(iCodePointBefore)) {
            return j10;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (n(iCodePointAt));
        return C1727u0.d(iCharCount, iCharCount2);
    }

    public static final long b(Q q2, long j10, long j11, A a10, p1 p1Var) {
        if (q2 == null || a10 == null) {
            return W.f86327b;
        }
        long jM = a10.m(j10);
        long jM2 = a10.m(j11);
        C7030s c7030s = q2.f86314b;
        int iH = h(c7030s, jM, p1Var);
        int iH2 = h(c7030s, jM2, p1Var);
        if (iH != -1) {
            if (iH2 != -1) {
                iH = Math.min(iH, iH2);
            }
            iH2 = iH;
        } else if (iH2 == -1) {
            return W.f86327b;
        }
        float fB = (c7030s.b(iH2) + c7030s.f(iH2)) / 2;
        int i10 = (int) (jM >> 32);
        int i11 = (int) (jM2 >> 32);
        return c7030s.h(new d(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fB - 0.1f, Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fB + 0.1f), 0, O.a.f86301a);
    }

    public static final long c(U0 u9, d dVar, d dVar2, int i10) {
        long j10 = j(u9, dVar, i10);
        if (W.d(j10)) {
            return W.f86327b;
        }
        long j11 = j(u9, dVar2, i10);
        if (W.d(j11)) {
            return W.f86327b;
        }
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        return C1727u0.d(Math.min(i11, i11), Math.max(i12, i12));
    }

    public static final long d(l1 l1Var, d dVar, d dVar2, int i10) {
        long jK = k(l1Var, dVar, i10);
        if (W.d(jK)) {
            return W.f86327b;
        }
        long jK2 = k(l1Var, dVar2, i10);
        if (W.d(jK2)) {
            return W.f86327b;
        }
        int i11 = (int) (jK >> 32);
        int i12 = (int) (jK2 & 4294967295L);
        return C1727u0.d(Math.min(i11, i11), Math.max(i12, i12));
    }

    public static final boolean e(Q q2, int i10) {
        C7030s c7030s = q2.f86314b;
        int iD = c7030s.d(i10);
        return i10 == q2.h(iD) || i10 == c7030s.c(iD, false) ? q2.i(i10) != q2.a(i10) : q2.a(i10) != q2.a(i10 - 1);
    }

    public static final long f(int i10, CharSequence charSequence) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!m(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i10 < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i10);
            if (!m(iCodePointAt)) {
                break;
            }
            i10 += Character.charCount(iCodePointAt);
        }
        return C1727u0.d(iCharCount, i10);
    }

    public static final long g(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    public static final int h(C7030s c7030s, long j10, p1 p1Var) {
        float fH = p1Var != null ? p1Var.h() : 0.0f;
        int i10 = (int) (4294967295L & j10);
        int iE = c7030s.e(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) < c7030s.f(iE) - fH || Float.intBitsToFloat(i10) > c7030s.b(iE) + fH) {
            return -1;
        }
        int i11 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i11) < (-fH) || Float.intBitsToFloat(i11) > c7030s.f86400d + fH) {
            return -1;
        }
        return iE;
    }

    public static final int i(C7030s c7030s, long j10, A a10, p1 p1Var) {
        long jM;
        int iH;
        if (a10 == null || (iH = h(c7030s, (jM = a10.m(j10)), p1Var)) == -1) {
            return -1;
        }
        return c7030s.g(c.a(jM, (c7030s.b(iH) + c7030s.f(iH)) / 2.0f, 1));
    }

    public static final long j(U0 u9, d dVar, int i10) {
        O1 o1D = u9.d();
        C7030s c7030s = o1D != null ? o1D.f34333a.f86314b : null;
        A aC = u9.c();
        return (c7030s == null || aC == null) ? W.f86327b : c7030s.h(dVar.k(aC.m(0L)), i10, O.a.f86302b);
    }

    public static final long k(l1 l1Var, d dVar, int i10) {
        Q qC = l1Var.c();
        C7030s c7030s = qC != null ? qC.f86314b : null;
        A aE = l1Var.e();
        return (c7030s == null || aE == null) ? W.f86327b : c7030s.h(dVar.k(aE.m(0L)), i10, O.a.f86302b);
    }

    public static final boolean l(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final boolean m(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    public static final boolean n(int i10) {
        int type;
        return (!m(i10) || (type = Character.getType(i10)) == 14 || type == 13 || i10 == 10) ? false : true;
    }
}
