package p740l0;

import android.graphics.PointF;
import p292Nj.C4130u0;
import p419U0.C6543c;
import p419U0.C6544d;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p757m1.InterfaceC20458A;
import p808p1.InterfaceC21475p1;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25688s;
import p985z1.InterfaceC25657O;

/* JADX INFO: renamed from: l0.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20081l0 {
    /* JADX INFO: renamed from: a */
    public static final long m26601a(long j10, CharSequence charSequence) {
        int i10 = C25664W.f88246c;
        int iCharCount = (int) (j10 >> 32);
        int iCharCount2 = (int) (4294967295L & j10);
        int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(charSequence, iCharCount) : 10;
        int iCodePointAt = iCharCount2 < charSequence.length() ? Character.codePointAt(charSequence, iCharCount2) : 10;
        if (m26614n(iCodePointBefore) && (m26613m(iCodePointAt) || m26612l(iCodePointAt))) {
            do {
                iCharCount -= Character.charCount(iCodePointBefore);
                if (iCharCount == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            } while (m26614n(iCodePointBefore));
            return C4130u0.m6260d(iCharCount, iCharCount2);
        }
        if (!m26614n(iCodePointAt)) {
            return j10;
        }
        if (!m26613m(iCodePointBefore) && !m26612l(iCodePointBefore)) {
            return j10;
        }
        do {
            iCharCount2 += Character.charCount(iCodePointAt);
            if (iCharCount2 == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        } while (m26614n(iCodePointAt));
        return C4130u0.m6260d(iCharCount, iCharCount2);
    }

    /* JADX INFO: renamed from: b */
    public static final long m26602b(C25659Q c25659q, long j10, long j11, InterfaceC20458A interfaceC20458A, InterfaceC21475p1 interfaceC21475p1) {
        if (c25659q == null || interfaceC20458A == null) {
            return C25664W.f88245b;
        }
        long jMo27000m = interfaceC20458A.mo27000m(j10);
        long jMo27000m2 = interfaceC20458A.mo27000m(j11);
        C25688s c25688s = c25659q.f88232b;
        int iM26608h = m26608h(c25688s, jMo27000m, interfaceC21475p1);
        int iM26608h2 = m26608h(c25688s, jMo27000m2, interfaceC21475p1);
        if (iM26608h != -1) {
            if (iM26608h2 != -1) {
                iM26608h = Math.min(iM26608h, iM26608h2);
            }
            iM26608h2 = iM26608h;
        } else if (iM26608h2 == -1) {
            return C25664W.f88245b;
        }
        float fM32037b = (c25688s.m32037b(iM26608h2) + c25688s.m32041f(iM26608h2)) / 2;
        int i10 = (int) (jMo27000m >> 32);
        int i11 = (int) (jMo27000m2 >> 32);
        return c25688s.m32043h(new C6544d(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fM32037b - 0.1f, Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), fM32037b + 0.1f), 0, InterfaceC25657O.a.f88219a);
    }

    /* JADX INFO: renamed from: c */
    public static final long m26603c(C9641U0 c9641u0, C6544d c6544d, C6544d c6544d2, int i10) {
        long jM26610j = m26610j(c9641u0, c6544d, i10);
        if (C25664W.m31988d(jM26610j)) {
            return C25664W.f88245b;
        }
        long jM26610j2 = m26610j(c9641u0, c6544d2, i10);
        if (C25664W.m31988d(jM26610j2)) {
            return C25664W.f88245b;
        }
        int i11 = (int) (jM26610j >> 32);
        int i12 = (int) (jM26610j2 & 4294967295L);
        return C4130u0.m6260d(Math.min(i11, i11), Math.max(i12, i12));
    }

    /* JADX INFO: renamed from: d */
    public static final long m26604d(C20082l1 c20082l1, C6544d c6544d, C6544d c6544d2, int i10) {
        long jM26611k = m26611k(c20082l1, c6544d, i10);
        if (C25664W.m31988d(jM26611k)) {
            return C25664W.f88245b;
        }
        long jM26611k2 = m26611k(c20082l1, c6544d2, i10);
        if (C25664W.m31988d(jM26611k2)) {
            return C25664W.f88245b;
        }
        int i11 = (int) (jM26611k >> 32);
        int i12 = (int) (jM26611k2 & 4294967295L);
        return C4130u0.m6260d(Math.min(i11, i11), Math.max(i12, i12));
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m26605e(C25659Q c25659q, int i10) {
        C25688s c25688s = c25659q.f88232b;
        int iM32039d = c25688s.m32039d(i10);
        return i10 == c25659q.m31977h(iM32039d) || i10 == c25688s.m32038c(iM32039d, false) ? c25659q.m31978i(i10) != c25659q.m31970a(i10) : c25659q.m31970a(i10) != c25659q.m31970a(i10 - 1);
    }

    /* JADX INFO: renamed from: f */
    public static final long m26606f(int i10, CharSequence charSequence) {
        int iCharCount = i10;
        while (iCharCount > 0) {
            int iCodePointBefore = Character.codePointBefore(charSequence, iCharCount);
            if (!m26613m(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i10 < charSequence.length()) {
            int iCodePointAt = Character.codePointAt(charSequence, i10);
            if (!m26613m(iCodePointAt)) {
                break;
            }
            i10 += Character.charCount(iCodePointAt);
        }
        return C4130u0.m6260d(iCharCount, i10);
    }

    /* JADX INFO: renamed from: g */
    public static final long m26607g(PointF pointF) {
        float f10 = pointF.x;
        float f11 = pointF.y;
        return (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L);
    }

    /* JADX INFO: renamed from: h */
    public static final int m26608h(C25688s c25688s, long j10, InterfaceC21475p1 interfaceC21475p1) {
        float fMo28162h = interfaceC21475p1 != null ? interfaceC21475p1.mo28162h() : 0.0f;
        int i10 = (int) (4294967295L & j10);
        int iM32040e = c25688s.m32040e(Float.intBitsToFloat(i10));
        if (Float.intBitsToFloat(i10) < c25688s.m32041f(iM32040e) - fMo28162h || Float.intBitsToFloat(i10) > c25688s.m32037b(iM32040e) + fMo28162h) {
            return -1;
        }
        int i11 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i11) < (-fMo28162h) || Float.intBitsToFloat(i11) > c25688s.f88318d + fMo28162h) {
            return -1;
        }
        return iM32040e;
    }

    /* JADX INFO: renamed from: i */
    public static final int m26609i(C25688s c25688s, long j10, InterfaceC20458A interfaceC20458A, InterfaceC21475p1 interfaceC21475p1) {
        long jMo27000m;
        int iM26608h;
        if (interfaceC20458A == null || (iM26608h = m26608h(c25688s, (jMo27000m = interfaceC20458A.mo27000m(j10)), interfaceC21475p1)) == -1) {
            return -1;
        }
        return c25688s.m32042g(C6543c.m8811a(jMo27000m, (c25688s.m32037b(iM26608h) + c25688s.m32041f(iM26608h)) / 2.0f, 1));
    }

    /* JADX INFO: renamed from: j */
    public static final long m26610j(C9641U0 c9641u0, C6544d c6544d, int i10) {
        C9625O1 c9625o1M14004d = c9641u0.m14004d();
        C25688s c25688s = c9625o1M14004d != null ? c9625o1M14004d.f34860a.f88232b : null;
        InterfaceC20458A interfaceC20458AM14003c = c9641u0.m14003c();
        return (c25688s == null || interfaceC20458AM14003c == null) ? C25664W.f88245b : c25688s.m32043h(c6544d.m8829k(interfaceC20458AM14003c.mo27000m(0L)), i10, InterfaceC25657O.a.f88220b);
    }

    /* JADX INFO: renamed from: k */
    public static final long m26611k(C20082l1 c20082l1, C6544d c6544d, int i10) {
        C25659Q c25659qM26617c = c20082l1.m26617c();
        C25688s c25688s = c25659qM26617c != null ? c25659qM26617c.f88232b : null;
        InterfaceC20458A interfaceC20458AM26619e = c20082l1.m26619e();
        return (c25688s == null || interfaceC20458AM26619e == null) ? C25664W.f88245b : c25688s.m32043h(c6544d.m8829k(interfaceC20458AM26619e.mo27000m(0L)), i10, InterfaceC25657O.a.f88220b);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m26612l(int i10) {
        int type = Character.getType(i10);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m26613m(int i10) {
        return Character.isWhitespace(i10) || i10 == 160;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m26614n(int i10) {
        int type;
        return (!m26613m(i10) || (type = Character.getType(i10)) == 14 || type == 13 || i10 == 10) ? false : true;
    }
}
