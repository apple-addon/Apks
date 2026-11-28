package p756m0;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import ni.C20883a;
import p127Fi.C1443i;
import p214K1.EnumC3075g;
import p253M0.AbstractC3574g;
import p292Nj.C4130u0;
import p419U0.C6544d;
import p723k0.C19632b;
import p740l0.C20009G0;
import p740l0.C20085m1;
import p740l0.EnumC20094p1;
import p803oi.InterfaceC21233l;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25688s;

/* JADX INFO: renamed from: m0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20435d {

    /* JADX INFO: renamed from: a */
    public final C20085m1 f66332a;

    /* JADX INFO: renamed from: b */
    public final C25659Q f66333b;

    /* JADX INFO: renamed from: c */
    public final boolean f66334c;

    /* JADX INFO: renamed from: d */
    public final float f66335d;

    /* JADX INFO: renamed from: e */
    public final C20441j f66336e;

    /* JADX INFO: renamed from: f */
    public final C19632b f66337f;

    /* JADX INFO: renamed from: g */
    public final C20009G0 f66338g;

    /* JADX INFO: renamed from: h */
    public long f66339h;

    /* JADX INFO: renamed from: i */
    public EnumC20094p1 f66340i;

    /* JADX INFO: renamed from: j */
    public final String f66341j;

    /* JADX WARN: Multi-variable type inference failed */
    public C20435d(C20085m1 c20085m1, C25659Q c25659q, boolean z10, float f10, C20441j c20441j) {
        this.f66332a = c20085m1;
        this.f66333b = c25659q;
        this.f66334c = z10;
        this.f66335d = f10;
        this.f66336e = c20441j;
        AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
        AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
        try {
            C19632b c19632bM26627d = c20085m1.m26627d();
            this.f66337f = c19632bM26627d;
            this.f66338g = (C20009G0) c20085m1.f64952e.getValue();
            Unit unit = Unit.f64582a;
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            this.f66339h = c19632bM26627d.f63341d;
            this.f66341j = c19632bM26627d.f63340c.toString();
        } catch (Throwable th2) {
            AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m26935a() {
        if (this.f66341j.length() > 0) {
            C19632b c19632b = this.f66337f;
            boolean zM31988d = C25664W.m31988d(c19632b.f63341d);
            C20085m1 c20085m1 = this.f66332a;
            if (zM31988d) {
                C20085m1.m26623i(this.f66332a, "", C4130u0.m6260d((int) (c19632b.f63341d >> 32), (int) (this.f66339h & 4294967295L)), !this.f66334c, 4);
            } else {
                c20085m1.m26626c();
            }
            this.f66339h = c20085m1.m26627d().f63341d;
            this.f66340i = EnumC20094p1.Start;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m26936b() {
        C25659Q c25659q = this.f66333b;
        if (c25659q != null) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            EnumC3075g enumC3075gM31978i = c25659q.m31978i((int) (j10 & 4294967295L));
            return enumC3075gM31978i == null || enumC3075gM31978i == EnumC3075g.Ltr;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final int m26937c(C25659Q c25659q, int i10) {
        long j10 = this.f66339h;
        int i11 = C25664W.f88246c;
        int i12 = (int) (j10 & 4294967295L);
        C20441j c20441j = this.f66336e;
        if (Float.isNaN(c20441j.f66365a)) {
            c20441j.f66365a = c25659q.m31972c(i12).f22021a;
        }
        int iM32039d = c25659q.f88232b.m32039d(i12) + i10;
        if (iM32039d < 0) {
            return Integer.MIN_VALUE;
        }
        C25688s c25688s = c25659q.f88232b;
        if (iM32039d >= c25688s.f88320f) {
            return Log.LOG_LEVEL_OFF;
        }
        float fM32037b = c25688s.m32037b(iM32039d) - 1;
        float f10 = c20441j.f66365a;
        if ((m26936b() && f10 >= c25659q.m31976g(iM32039d)) || (!m26936b() && f10 <= c25659q.m31975f(iM32039d))) {
            return c25688s.m32038c(iM32039d, true);
        }
        return c25688s.m32042g((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fM32037b)) & 4294967295L));
    }

    /* JADX INFO: renamed from: d */
    public final int m26938d(int i10) {
        long j10 = this.f66337f.f63341d;
        int i11 = C25664W.f88246c;
        int i12 = (int) (j10 & 4294967295L);
        C25659Q c25659q = this.f66333b;
        if (c25659q != null) {
            float f10 = this.f66335d;
            if (!Float.isNaN(f10)) {
                C6544d c6544dM8828j = c25659q.m31972c(i12).m8828j(0.0f, f10 * i10);
                C25688s c25688s = c25659q.f88232b;
                float f11 = c6544dM8828j.f22022b;
                float fM32037b = c25688s.m32037b(c25688s.m32040e(f11));
                float fAbs = Math.abs(f11 - fM32037b);
                float f12 = c6544dM8828j.f22024d;
                if (fAbs > Math.abs(f12 - fM32037b)) {
                    return c25688s.m32042g(c6544dM8828j.m8824f());
                }
                return c25688s.m32042g((((long) Float.floatToRawIntBits(c6544dM8828j.f22021a)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f12))));
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: e */
    public final void m26939e() {
        C25659Q c25659q = this.f66333b;
        int iM26937c = c25659q != null ? m26937c(c25659q, 1) : Integer.MAX_VALUE;
        if (iM26937c == Integer.MAX_VALUE) {
            this.f66336e.f66365a = Float.NaN;
        }
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            int length = str.length();
            if (iM26937c > length) {
                iM26937c = length;
            }
            long jM26932a = C20430K.m26932a(iM26937c, i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m26940f() {
        if (this.f66341j.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(m26938d(1), i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m26941g() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(C1443i.m2487g(i11, str), i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m26942h() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = (int) (4294967295L & j10);
            int iM27447d = C20883a.m27447d(C25664W.m31990f(j10), str);
            if (iM27447d == C25664W.m31990f(this.f66339h) && iM27447d != str.length()) {
                iM27447d = C20883a.m27447d(iM27447d + 1, str);
            }
            long jM26932a = C20430K.m26932a(iM27447d, i10, this.f66332a);
            int i11 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i11 != i10 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i11, i11);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m26943i() {
        int length;
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            C25659Q c25659q = this.f66333b;
            if (c25659q != null) {
                int i12 = i11;
                while (true) {
                    C19632b c19632b = this.f66337f;
                    if (i12 < c19632b.f63340c.length()) {
                        int length2 = str.length() - 1;
                        if (i12 <= length2) {
                            length2 = i12;
                        }
                        long jM31980k = c25659q.m31980k(length2);
                        int i13 = C25664W.f88246c;
                        int i14 = (int) (jM31980k & 4294967295L);
                        if (i14 > i12) {
                            length = i14;
                            break;
                        }
                        i12++;
                    } else {
                        length = c19632b.f63340c.length();
                        break;
                    }
                }
            } else {
                length = str.length();
            }
            long jM26932a = C20430K.m26932a(length, i11, this.f66332a);
            int i15 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i15 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i15, i15);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m26944j() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(C1443i.m2488h(i11, str), i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m26945k() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = (int) (4294967295L & j10);
            int iM27448e = C20883a.m27448e(C25664W.m31991g(j10), str);
            if (iM27448e == C25664W.m31991g(this.f66339h) && iM27448e != 0) {
                iM27448e = C20883a.m27448e(iM27448e - 1, str);
            }
            long jM26932a = C20430K.m26932a(iM27448e, i10, this.f66332a);
            int i11 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i11 != i10 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i11, i11);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m26946l() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            int i12 = 0;
            C25659Q c25659q = this.f66333b;
            if (c25659q != null) {
                for (int i13 = i11; i13 > 0; i13--) {
                    int length = str.length() - 1;
                    if (i13 <= length) {
                        length = i13;
                    }
                    long jM31980k = c25659q.m31980k(length);
                    int i14 = C25664W.f88246c;
                    int i15 = (int) (jM31980k >> 32);
                    if (i15 < i13) {
                        i12 = i15;
                        break;
                    }
                }
            }
            long jM26932a = C20430K.m26932a(i12, i11, this.f66332a);
            int i16 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i16 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i16, i16);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m26947m() {
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(str.length(), i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m26948n() {
        this.f66336e.f66365a = Float.NaN;
        if (this.f66341j.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(0, i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m26949o() {
        int length;
        this.f66336e.f66365a = Float.NaN;
        String str = this.f66341j;
        if (str.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (4294967295L & j10);
            C25659Q c25659q = this.f66333b;
            if (c25659q != null) {
                int iM31990f = C25664W.m31990f(j10);
                C25688s c25688s = c25659q.f88232b;
                length = c25688s.m32038c(c25688s.m32039d(iM31990f), true);
            } else {
                length = str.length();
            }
            long jM26932a = C20430K.m26932a(length, i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m26950p() {
        int iM31977h;
        this.f66336e.f66365a = Float.NaN;
        if (this.f66341j.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (4294967295L & j10);
            C25659Q c25659q = this.f66333b;
            if (c25659q != null) {
                iM31977h = c25659q.m31977h(c25659q.f88232b.m32039d(C25664W.m31991g(j10)));
            } else {
                iM31977h = 0;
            }
            long jM26932a = C20430K.m26932a(iM31977h, i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m26951q() {
        C25659Q c25659q = this.f66333b;
        int iM26937c = c25659q != null ? m26937c(c25659q, -1) : Integer.MIN_VALUE;
        if (iM26937c == Integer.MIN_VALUE) {
            this.f66336e.f66365a = Float.NaN;
        }
        if (this.f66341j.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            if (iM26937c < 0) {
                iM26937c = 0;
            }
            long jM26932a = C20430K.m26932a(iM26937c, i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m26952r() {
        if (this.f66341j.length() > 0) {
            long j10 = this.f66339h;
            int i10 = C25664W.f88246c;
            int i11 = (int) (j10 & 4294967295L);
            long jM26932a = C20430K.m26932a(m26938d(-1), i11, this.f66332a);
            int i12 = (int) (jM26932a >> 32);
            EnumC20094p1 enumC20094p1M26933a = C20433b.m26933a(jM26932a);
            if (i12 != i11 || !C25664W.m31988d(this.f66339h)) {
                this.f66339h = C4130u0.m6260d(i12, i12);
            }
            if (enumC20094p1M26933a != null) {
                this.f66340i = enumC20094p1M26933a;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m26953s() {
        if (this.f66341j.length() > 0) {
            long j10 = this.f66337f.f63341d;
            int i10 = C25664W.f88246c;
            this.f66339h = C4130u0.m6260d((int) (j10 >> 32), (int) (this.f66339h & 4294967295L));
        }
    }
}
