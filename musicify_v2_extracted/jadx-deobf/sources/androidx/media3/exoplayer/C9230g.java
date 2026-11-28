package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.exoplayer.C9230g;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import p047C3.InterfaceC0546t;
import p112F3.C1255m;
import p174I3.C2202W;
import p174I3.C2213d0;
import p174I3.C2215e0;
import p195J3.InterfaceC2487a;
import p360R3.InterfaceC4999v;
import p434Uf.AbstractC6765E;
import p987z3.AbstractC25712M;
import p987z3.C25722a;

/* JADX INFO: renamed from: androidx.media3.exoplayer.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9230g {

    /* JADX INFO: renamed from: a */
    public final AbstractC25712M.b f32467a;

    /* JADX INFO: renamed from: b */
    public final AbstractC25712M.d f32468b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2487a f32469c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC0546t f32470d;

    /* JADX INFO: renamed from: e */
    public final C2202W f32471e;

    /* JADX INFO: renamed from: f */
    public long f32472f;

    /* JADX INFO: renamed from: g */
    public int f32473g;

    /* JADX INFO: renamed from: h */
    public boolean f32474h;

    /* JADX INFO: renamed from: i */
    public ExoPlayer.C9197c f32475i;

    /* JADX INFO: renamed from: j */
    public C2213d0 f32476j;

    /* JADX INFO: renamed from: k */
    public C2213d0 f32477k;

    /* JADX INFO: renamed from: l */
    public C2213d0 f32478l;

    /* JADX INFO: renamed from: m */
    public C2213d0 f32479m;

    /* JADX INFO: renamed from: n */
    public C2213d0 f32480n;

    /* JADX INFO: renamed from: o */
    public int f32481o;

    /* JADX INFO: renamed from: p */
    public Object f32482p;

    /* JADX INFO: renamed from: q */
    public long f32483q;

    /* JADX INFO: renamed from: r */
    public ArrayList f32484r;

    public C9230g(InterfaceC2487a interfaceC2487a, InterfaceC0546t interfaceC0546t, C2202W c2202w) {
        ExoPlayer.C9197c c9197c = ExoPlayer.C9197c.f32109a;
        this.f32469c = interfaceC2487a;
        this.f32470d = interfaceC0546t;
        this.f32471e = c2202w;
        this.f32475i = c9197c;
        this.f32467a = new AbstractC25712M.b();
        this.f32468b = new AbstractC25712M.d();
        this.f32484r = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0062 A[LOOP:0: B:3:0x0013->B:28:0x0062, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x006d A[EDGE_INSN: B:40:0x006d->B:29:0x006d BREAK  A[LOOP:0: B:3:0x0013->B:28:0x0062], SYNTHETIC] */
    /* JADX INFO: renamed from: q */
    public static InterfaceC4999v.b m13006q(AbstractC25712M abstractC25712M, Object obj, long j10, long j11, AbstractC25712M.d dVar, AbstractC25712M.b bVar) {
        abstractC25712M.mo3568g(obj, bVar);
        abstractC25712M.m32090n(bVar.f88426c, dVar);
        int iMo3564b = abstractC25712M.mo3564b(obj);
        Object obj2 = obj;
        while (true) {
            int i10 = bVar.f88430g.f88627a;
            if (i10 == 0) {
                break;
            }
            if ((i10 == 1 && bVar.m32098g(0)) || !bVar.m32099h(bVar.f88430g.f88630d)) {
                break;
            }
            long j12 = 0;
            if (bVar.m32094c(0L) != -1) {
                break;
            }
            if (bVar.f88427d == 0) {
                if (iMo3564b <= dVar.f88468p) {
                    break;
                    break;
                }
                abstractC25712M.mo3567f(iMo3564b, bVar, true);
                obj2 = bVar.f88425b;
                obj2.getClass();
                iMo3564b++;
            } else {
                int i11 = i10 - (bVar.m32098g(i10 + (-1)) ? 2 : 1);
                for (int i12 = 0; i12 <= i11; i12++) {
                    j12 += bVar.f88430g.m32122a(i12).f88654j;
                }
                if (bVar.f88427d > j12) {
                    break;
                }
                if (iMo3564b <= dVar.f88468p) {
                    break;
                }
                abstractC25712M.mo3567f(iMo3564b, bVar, true);
                obj2 = bVar.f88425b;
                obj2.getClass();
                iMo3564b++;
            }
        }
        abstractC25712M.mo3568g(obj2, bVar);
        int iM32094c = bVar.m32094c(j10);
        return iM32094c == -1 ? new InterfaceC4999v.b(obj2, j11, bVar.m32093b(j10)) : new InterfaceC4999v.b(obj2, iM32094c, bVar.m32097f(iM32094c), j11, -1);
    }

    /* JADX INFO: renamed from: a */
    public final C2213d0 m13007a() {
        C2213d0 c2213d0 = this.f32476j;
        if (c2213d0 == null) {
            return null;
        }
        if (c2213d0 == this.f32477k) {
            this.f32477k = c2213d0.f7099m;
        }
        if (c2213d0 == this.f32478l) {
            this.f32478l = c2213d0.f7099m;
        }
        c2213d0.m3589i();
        int i10 = this.f32481o - 1;
        this.f32481o = i10;
        if (i10 == 0) {
            this.f32479m = null;
            C2213d0 c2213d1 = this.f32476j;
            this.f32482p = c2213d1.f7088b;
            this.f32483q = c2213d1.f7093g.f7115a.f17041d;
        }
        this.f32476j = this.f32476j.f7099m;
        m13019m();
        return this.f32476j;
    }

    /* JADX INFO: renamed from: b */
    public final void m13008b() {
        if (this.f32481o == 0) {
            return;
        }
        C2213d0 c2213d0 = this.f32476j;
        c2213d0.getClass();
        this.f32482p = c2213d0.f7088b;
        this.f32483q = c2213d0.f7093g.f7115a.f17041d;
        while (c2213d0 != null) {
            c2213d0.m3589i();
            c2213d0 = c2213d0.f7099m;
        }
        this.f32476j = null;
        this.f32479m = null;
        this.f32477k = null;
        this.f32478l = null;
        this.f32481o = 0;
        m13019m();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6  */
    /* JADX INFO: renamed from: c */
    public final C2215e0 m13009c(AbstractC25712M abstractC25712M, C2213d0 c2213d0, long j10) {
        Object obj;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long jMax;
        C2215e0 c2215e0 = c2213d0.f7093g;
        InterfaceC4999v.b bVar = c2215e0.f7115a;
        int iM32087d = abstractC25712M.m32087d(abstractC25712M.mo3564b(bVar.f17038a), this.f32467a, this.f32468b, this.f32473g, this.f32474h);
        if (iM32087d == -1) {
            return null;
        }
        AbstractC25712M.b bVar2 = this.f32467a;
        boolean z10 = true;
        int i10 = abstractC25712M.mo3567f(iM32087d, bVar2, true).f88426c;
        Object obj2 = bVar2.f88425b;
        obj2.getClass();
        long j16 = bVar.f17041d;
        AbstractC25712M.d dVar = this.f32468b;
        if (abstractC25712M.mo3571m(i10, dVar, 0L).f88467o == iM32087d) {
            int i11 = bVar2.f88426c;
            if (bVar2.f88427d != C16311C.TIME_UNSET) {
                jMax = -9223372036854775807L;
            } else {
                abstractC25712M.m32090n(i11, dVar);
                if (!dVar.f88462j || dVar.f88464l) {
                    jMax = -9223372036854775807L;
                } else {
                    jMax = Math.max(0L, j10);
                }
            }
            Pair<Object, Long> pairM32089j = abstractC25712M.m32089j(this.f32468b, this.f32467a, i10, C16311C.TIME_UNSET, jMax);
            if (pairM32089j == null) {
                return null;
            }
            Object obj3 = pairM32089j.first;
            long jLongValue = ((Long) pairM32089j.second).longValue();
            C2213d0 c2213d1 = c2213d0.f7099m;
            if (c2213d1 == null || !c2213d1.f7088b.equals(obj3)) {
                long jM13024s = m13024s(obj3);
                if (jM13024s == -1) {
                    jM13024s = this.f32472f;
                    this.f32472f = 1 + jM13024s;
                }
                j16 = jM13024s;
            } else {
                j16 = c2213d1.f7093g.f7115a.f17041d;
            }
            obj = obj3;
            j11 = jLongValue;
            j12 = -9223372036854775807L;
            j13 = jMax;
        } else {
            obj = obj2;
            j11 = 0;
            j12 = 0;
            j13 = -9223372036854775807L;
        }
        InterfaceC4999v.b bVarM13006q = m13006q(abstractC25712M, obj, j11, j16, this.f32468b, this.f32467a);
        if (j12 != C16311C.TIME_UNSET) {
            j14 = c2215e0.f7118d;
            if (j14 != C16311C.TIME_UNSET) {
                int i12 = abstractC25712M.mo3568g(bVar.f17038a, bVar2).f88430g.f88627a;
                int i13 = bVar2.f88430g.f88630d;
                if (i12 <= 0 || !bVar2.m32099h(i13) || (i12 <= 1 && bVar2.m32095d(i13) == Long.MIN_VALUE)) {
                    z10 = false;
                }
                if (bVarM13006q.m7293b() && z10) {
                    j14 = j11;
                    j15 = j14;
                } else {
                    if (!z10) {
                        j14 = j11;
                    }
                    j15 = j12;
                }
            } else {
                j14 = j11;
                j15 = j12;
            }
        } else {
            j14 = j11;
            j15 = j12;
        }
        return m13011e(abstractC25712M, bVarM13006q, j15, j14, j13);
    }

    /* JADX INFO: renamed from: d */
    public final C2215e0 m13010d(AbstractC25712M abstractC25712M, C2213d0 c2213d0, long j10) {
        AbstractC25712M abstractC25712M2;
        C2215e0 c2215e0 = c2213d0.f7093g;
        long j11 = (c2213d0.f7102p + c2215e0.f7120f) - j10;
        if (c2215e0.f7123i) {
            return m13009c(abstractC25712M, c2213d0, j11);
        }
        InterfaceC4999v.b bVar = c2215e0.f7115a;
        Object obj = bVar.f17038a;
        AbstractC25712M.b bVar2 = this.f32467a;
        abstractC25712M.mo3568g(obj, bVar2);
        boolean zM7293b = bVar.m7293b();
        Object obj2 = bVar.f17038a;
        boolean z10 = c2215e0.f7122h;
        if (!zM7293b) {
            int i10 = bVar.f17042e;
            if (i10 != -1 && bVar2.m32098g(i10)) {
                return m13009c(abstractC25712M, c2213d0, j11);
            }
            int iM32097f = bVar2.m32097f(i10);
            boolean z11 = bVar2.m32099h(i10) && bVar2.m32096e(i10, iM32097f) == 3;
            if (iM32097f != bVar2.f88430g.m32122a(i10).f88646b && !z11) {
                return m13012f(abstractC25712M, bVar.f17038a, bVar.f17042e, iM32097f, c2215e0.f7120f, bVar.f17041d, z10);
            }
            abstractC25712M.mo3568g(obj2, bVar2);
            long jM32095d = bVar2.m32095d(i10);
            return m13013g(abstractC25712M, bVar.f17038a, jM32095d == Long.MIN_VALUE ? bVar2.f88427d : bVar2.f88430g.m32122a(i10).f88654j + jM32095d, C16311C.TIME_UNSET, c2215e0.f7120f, bVar.f17041d, false);
        }
        C25722a c25722a = bVar2.f88430g;
        int i11 = bVar.f17039b;
        int i12 = c25722a.m32122a(i11).f88646b;
        if (i12 == -1) {
            return null;
        }
        int iM32123a = bVar2.f88430g.m32122a(i11).m32123a(bVar.f17040c);
        if (iM32123a < i12) {
            return m13012f(abstractC25712M, bVar.f17038a, i11, iM32123a, c2215e0.f7118d, bVar.f17041d, z10);
        }
        long jLongValue = c2215e0.f7118d;
        long jMax = C16311C.TIME_UNSET;
        if (jLongValue == C16311C.TIME_UNSET) {
            int i13 = bVar2.f88426c;
            if (bVar2.f88427d == C16311C.TIME_UNSET) {
                AbstractC25712M.d dVar = this.f32468b;
                abstractC25712M.m32090n(i13, dVar);
                if (dVar.f88462j && !dVar.f88464l) {
                    jMax = Math.max(0L, j11);
                }
            }
            long j12 = jMax;
            abstractC25712M2 = abstractC25712M;
            Pair<Object, Long> pairM32089j = abstractC25712M2.m32089j(this.f32468b, bVar2, bVar2.f88426c, C16311C.TIME_UNSET, j12);
            if (pairM32089j == null) {
                return null;
            }
            jLongValue = ((Long) pairM32089j.second).longValue();
            jMax = j12;
        } else {
            abstractC25712M2 = abstractC25712M;
        }
        abstractC25712M2.mo3568g(obj2, bVar2);
        int i14 = bVar.f17039b;
        long jM32095d2 = bVar2.m32095d(i14);
        return m13013g(abstractC25712M2, bVar.f17038a, Math.max(jM32095d2 == Long.MIN_VALUE ? bVar2.f88427d : bVar2.f88430g.m32122a(i14).f88654j + jM32095d2, jLongValue), jMax, c2215e0.f7118d, bVar.f17041d, z10);
    }

    /* JADX INFO: renamed from: e */
    public final C2215e0 m13011e(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar, long j10, long j11, long j12) {
        abstractC25712M.mo3568g(bVar.f17038a, this.f32467a);
        if (bVar.m7293b()) {
            return m13012f(abstractC25712M, bVar.f17038a, bVar.f17039b, bVar.f17040c, j10, bVar.f17041d, false);
        }
        return m13013g(abstractC25712M, bVar.f17038a, j11, j12, j10, bVar.f17041d, false);
    }

    /* JADX INFO: renamed from: f */
    public final C2215e0 m13012f(AbstractC25712M abstractC25712M, Object obj, int i10, int i11, long j10, long j11, boolean z10) {
        InterfaceC4999v.b bVar = new InterfaceC4999v.b(obj, i10, i11, j11, -1);
        AbstractC25712M.b bVar2 = this.f32467a;
        long jM32092a = abstractC25712M.mo3568g(obj, bVar2).m32092a(i10, i11);
        long jMax = i11 == bVar2.m32097f(i10) ? bVar2.f88430g.f88628b : 0L;
        boolean zM32099h = bVar2.m32099h(i10);
        if (jM32092a != C16311C.TIME_UNSET && jMax >= jM32092a) {
            jMax = Math.max(0L, jM32092a - 1);
        }
        return new C2215e0(bVar, jMax, C16311C.TIME_UNSET, j10, C16311C.TIME_UNSET, jM32092a, z10, zM32099h, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX INFO: renamed from: g */
    public final C2215e0 m13013g(AbstractC25712M abstractC25712M, Object obj, long j10, long j11, long j12, long j13, boolean z10) {
        C25722a.a aVarM32122a;
        int i10;
        boolean z11;
        long j14;
        long jM32095d;
        long j15;
        long jMax;
        AbstractC25712M.b bVar = this.f32467a;
        abstractC25712M.mo3568g(obj, bVar);
        int iM32093b = bVar.m32093b(j10);
        int i11 = 1;
        if (iM32093b == -1) {
            C25722a c25722a = bVar.f88430g;
            if (c25722a.f88627a <= 0 || !bVar.m32099h(c25722a.f88630d)) {
                z11 = false;
                break;
            }
            z11 = true;
        } else {
            if (!bVar.m32099h(iM32093b) || bVar.m32095d(iM32093b) != bVar.f88427d || (i10 = (aVarM32122a = bVar.f88430g.m32122a(iM32093b)).f88646b) == -1) {
                z11 = false;
                break;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= i10) {
                    z11 = true;
                    iM32093b = -1;
                    break;
                }
                int i13 = aVarM32122a.f88650f[i12];
                if (i13 == 0 || i13 == 1) {
                    z11 = false;
                    break;
                }
                i12++;
            }
        }
        InterfaceC4999v.b bVar2 = new InterfaceC4999v.b(obj, j13, iM32093b);
        boolean z12 = !bVar2.m7293b() && iM32093b == -1;
        boolean zM13017k = m13017k(abstractC25712M, bVar2);
        boolean zM13016j = m13016j(abstractC25712M, bVar2, z12);
        boolean z13 = (iM32093b == -1 || !bVar.m32099h(iM32093b) || bVar.m32098g(iM32093b)) ? false : true;
        boolean z14 = iM32093b != -1 && bVar.m32098g(iM32093b) && bVar.m32099h(iM32093b);
        if (iM32093b == -1 || z14) {
            if (z11) {
                jM32095d = bVar.f88427d;
            } else {
                j14 = -9223372036854775807L;
            }
            if (j14 != C16311C.TIME_UNSET || j14 == Long.MIN_VALUE) {
                j15 = bVar.f88427d;
            } else {
                j15 = j14;
            }
            if (j15 != C16311C.TIME_UNSET || j10 < j15) {
                jMax = j10;
            } else {
                if (!zM13016j && z11) {
                    i11 = 0;
                }
                jMax = Math.max(0L, j15 - ((long) i11));
            }
            return new C2215e0(bVar2, jMax, j11, j12, j14, j15, z10, z13, z12, zM13017k, zM13016j);
        }
        jM32095d = bVar.m32095d(iM32093b);
        j14 = jM32095d;
        if (j14 != C16311C.TIME_UNSET) {
            j15 = bVar.f88427d;
        } else {
            j15 = bVar.f88427d;
        }
        if (j15 != C16311C.TIME_UNSET) {
            jMax = j10;
        } else {
            jMax = j10;
        }
        return new C2215e0(bVar2, jMax, j11, j12, j14, j15, z10, z13, z12, zM13017k, zM13016j);
    }

    /* JADX INFO: renamed from: h */
    public final C2213d0 m13014h() {
        return this.f32478l;
    }

    /* JADX INFO: renamed from: i */
    public final C2215e0 m13015i(AbstractC25712M abstractC25712M, C2215e0 c2215e0) {
        long jM32092a;
        boolean z10;
        InterfaceC4999v.b bVar = c2215e0.f7115a;
        boolean zM7293b = bVar.m7293b();
        boolean zM32099h = false;
        int i10 = bVar.f17042e;
        boolean z11 = !zM7293b && i10 == -1;
        boolean zM13017k = m13017k(abstractC25712M, bVar);
        boolean zM13016j = m13016j(abstractC25712M, bVar, z11);
        Object obj = bVar.f17038a;
        AbstractC25712M.b bVar2 = this.f32467a;
        abstractC25712M.mo3568g(obj, bVar2);
        long jM32095d = (bVar.m7293b() || i10 == -1) ? -9223372036854775807L : bVar2.m32095d(i10);
        boolean zM7293b2 = bVar.m7293b();
        int i11 = bVar.f17039b;
        if (zM7293b2) {
            jM32092a = bVar2.m32092a(i11, bVar.f17040c);
        } else {
            jM32092a = (jM32095d == C16311C.TIME_UNSET || jM32095d == Long.MIN_VALUE) ? bVar2.f88427d : jM32095d;
        }
        if (!bVar.m7293b()) {
            if (i10 != -1 && bVar2.m32099h(i10)) {
                z10 = true;
            }
            return new C2215e0(bVar, c2215e0.f7116b, c2215e0.f7117c, c2215e0.f7118d, jM32095d, jM32092a, c2215e0.f7121g, z10, z11, zM13017k, zM13016j);
        }
        zM32099h = bVar2.m32099h(i11);
        z10 = zM32099h;
        return new C2215e0(bVar, c2215e0.f7116b, c2215e0.f7117c, c2215e0.f7118d, jM32095d, jM32092a, c2215e0.f7121g, z10, z11, zM13017k, zM13016j);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m13016j(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar, boolean z10) {
        int iMo3564b = abstractC25712M.mo3564b(bVar.f17038a);
        if (!abstractC25712M.mo3571m(abstractC25712M.mo3567f(iMo3564b, this.f32467a, false).f88426c, this.f32468b, 0L).f88462j) {
            if (abstractC25712M.m32087d(iMo3564b, this.f32467a, this.f32468b, this.f32473g, this.f32474h) == -1 && z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m13017k(AbstractC25712M abstractC25712M, InterfaceC4999v.b bVar) {
        if (!bVar.m7293b() && bVar.f17042e == -1) {
            Object obj = bVar.f17038a;
            if (abstractC25712M.mo3571m(abstractC25712M.mo3568g(obj, this.f32467a).f88426c, this.f32468b, 0L).f88468p == abstractC25712M.mo3564b(obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m13018l() {
        C2213d0 c2213d0 = this.f32480n;
        if (c2213d0 == null || c2213d0.m3588h()) {
            this.f32480n = null;
            for (int i10 = 0; i10 < this.f32484r.size(); i10++) {
                C2213d0 c2213d1 = (C2213d0) this.f32484r.get(i10);
                if (!c2213d1.m3588h()) {
                    this.f32480n = c2213d1;
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m13019m() {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        final AbstractC6765E.a aVar = new AbstractC6765E.a();
        for (C2213d0 c2213d0 = this.f32476j; c2213d0 != null; c2213d0 = c2213d0.f7099m) {
            aVar.m9111c(c2213d0.f7093g.f7115a);
        }
        C2213d0 c2213d1 = this.f32477k;
        final InterfaceC4999v.b bVar2 = c2213d1 == null ? null : c2213d1.f7093g.f7115a;
        this.f32470d.post(new Runnable() { // from class: I3.f0
            @Override // java.lang.Runnable
            public final void run() {
                C9230g c9230g = this.f7131a;
                c9230g.getClass();
                c9230g.f32469c.mo3901k(aVar.m9128g(), bVar2);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [R3.K, java.lang.Object] */
    /* JADX INFO: renamed from: n */
    public final void m13020n(long j10) {
        C2213d0 c2213d0 = this.f32479m;
        if (c2213d0 != null) {
            C1255m.m2211y(c2213d0.f7099m == null);
            if (c2213d0.f7091e) {
                c2213d0.f7087a.reevaluateBuffer(j10 - c2213d0.f7102p);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m13021o(ArrayList arrayList) {
        for (int i10 = 0; i10 < this.f32484r.size(); i10++) {
            ((C2213d0) this.f32484r.get(i10)).m3589i();
        }
        this.f32484r = arrayList;
        this.f32480n = null;
        m13018l();
    }

    /* JADX INFO: renamed from: p */
    public final int m13022p(C2213d0 c2213d0) {
        c2213d0.getClass();
        int i10 = 0;
        if (c2213d0.equals(this.f32479m)) {
            return 0;
        }
        this.f32479m = c2213d0;
        while (true) {
            c2213d0 = c2213d0.f7099m;
            if (c2213d0 == null) {
                break;
            }
            if (c2213d0 == this.f32477k) {
                C2213d0 c2213d1 = this.f32476j;
                this.f32477k = c2213d1;
                this.f32478l = c2213d1;
                i10 = 3;
            }
            if (c2213d0 == this.f32478l) {
                this.f32478l = this.f32477k;
                i10 |= 2;
            }
            c2213d0.m3589i();
            this.f32481o--;
        }
        C2213d0 c2213d2 = this.f32479m;
        c2213d2.getClass();
        if (c2213d2.f7099m != null) {
            c2213d2.m3582b();
            c2213d2.f7099m = null;
            c2213d2.m3583c();
        }
        m13019m();
        return i10;
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC4999v.b m13023r(AbstractC25712M abstractC25712M, Object obj, long j10) {
        long jM13024s;
        int iMo3564b;
        Object obj2 = obj;
        AbstractC25712M.b bVar = this.f32467a;
        int i10 = abstractC25712M.mo3568g(obj2, bVar).f88426c;
        Object obj3 = this.f32482p;
        if (obj3 == null || (iMo3564b = abstractC25712M.mo3564b(obj3)) == -1 || abstractC25712M.mo3567f(iMo3564b, bVar, false).f88426c != i10) {
            C2213d0 c2213d0 = this.f32476j;
            while (true) {
                if (c2213d0 == null) {
                    C2213d0 c2213d1 = this.f32476j;
                    while (true) {
                        if (c2213d1 == null) {
                            jM13024s = m13024s(obj2);
                            if (jM13024s != -1) {
                                break;
                            }
                            jM13024s = this.f32472f;
                            this.f32472f = 1 + jM13024s;
                            if (this.f32476j != null) {
                                break;
                            }
                            this.f32482p = obj2;
                            this.f32483q = jM13024s;
                            break;
                        }
                        int iMo3564b2 = abstractC25712M.mo3564b(c2213d1.f7088b);
                        if (iMo3564b2 != -1 && abstractC25712M.mo3567f(iMo3564b2, bVar, false).f88426c == i10) {
                            jM13024s = c2213d1.f7093g.f7115a.f17041d;
                            break;
                        }
                        c2213d1 = c2213d1.f7099m;
                    }
                } else {
                    if (c2213d0.f7088b.equals(obj2)) {
                        jM13024s = c2213d0.f7093g.f7115a.f17041d;
                        break;
                    }
                    c2213d0 = c2213d0.f7099m;
                }
            }
        } else {
            jM13024s = this.f32483q;
        }
        abstractC25712M.mo3568g(obj2, bVar);
        int i11 = bVar.f88426c;
        AbstractC25712M.d dVar = this.f32468b;
        abstractC25712M.m32090n(i11, dVar);
        boolean z10 = false;
        for (int iMo3564b3 = abstractC25712M.mo3564b(obj); iMo3564b3 >= dVar.f88467o; iMo3564b3--) {
            abstractC25712M.mo3567f(iMo3564b3, bVar, true);
            boolean z11 = bVar.f88430g.f88627a > 0;
            z10 |= z11;
            if (bVar.m32094c(bVar.f88427d) != -1) {
                obj2 = bVar.f88425b;
                obj2.getClass();
            }
            if (z10 && (!z11 || bVar.f88427d != 0)) {
                break;
            }
        }
        return m13006q(abstractC25712M, obj2, j10, jM13024s, this.f32468b, this.f32467a);
    }

    /* JADX INFO: renamed from: s */
    public final long m13024s(Object obj) {
        for (int i10 = 0; i10 < this.f32484r.size(); i10++) {
            C2213d0 c2213d0 = (C2213d0) this.f32484r.get(i10);
            if (c2213d0.f7088b.equals(obj)) {
                return c2213d0.f7093g.f7115a.f17041d;
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: t */
    public final int m13025t(AbstractC25712M abstractC25712M) {
        AbstractC25712M abstractC25712M2;
        C2213d0 c2213d0;
        C2213d0 c2213d1 = this.f32476j;
        if (c2213d1 == null) {
            return 0;
        }
        int iMo3564b = abstractC25712M.mo3564b(c2213d1.f7088b);
        while (true) {
            abstractC25712M2 = abstractC25712M;
            iMo3564b = abstractC25712M2.m32087d(iMo3564b, this.f32467a, this.f32468b, this.f32473g, this.f32474h);
            while (true) {
                c2213d1.getClass();
                c2213d0 = c2213d1.f7099m;
                if (c2213d0 == null || c2213d1.f7093g.f7123i) {
                    break;
                }
                c2213d1 = c2213d0;
            }
            if (iMo3564b == -1 || c2213d0 == null || abstractC25712M2.mo3564b(c2213d0.f7088b) != iMo3564b) {
                break;
            }
            c2213d1 = c2213d0;
            abstractC25712M = abstractC25712M2;
        }
        int iM13022p = m13022p(c2213d1);
        c2213d1.f7093g = m13015i(abstractC25712M2, c2213d1.f7093g);
        return iM13022p;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX INFO: renamed from: u */
    public final int m13026u(AbstractC25712M abstractC25712M, long j10, long j11, long j12) {
        long j13;
        int i10;
        C2215e0 c2215e0M3593b;
        int i11;
        C2213d0 c2213d0 = this.f32476j;
        C2213d0 c2213d1 = null;
        while (c2213d0 != null) {
            C2215e0 c2215e0 = c2213d0.f7093g;
            if (c2213d1 != null) {
                C2215e0 c2215e0M13010d = m13010d(abstractC25712M, c2213d1, j10);
                if (c2215e0M13010d != null && c2215e0.f7115a.equals(c2215e0M13010d.f7115a)) {
                    long j14 = c2215e0.f7116b;
                    long j15 = c2215e0M13010d.f7116b;
                    j13 = C16311C.TIME_UNSET;
                    long j16 = c2215e0.f7117c;
                    if (j14 == j15) {
                        i10 = 0;
                    } else if (j16 != C16311C.TIME_UNSET) {
                        i10 = 0;
                        long j17 = c2215e0M13010d.f7117c;
                        if (j17 != C16311C.TIME_UNSET) {
                            if (Math.abs((j15 - j17) - (j14 - j16)) >= 5000000) {
                            }
                        }
                    }
                    c2215e0M3593b = j14 != j15 ? c2215e0M13010d.m3593b(j14, j16) : c2215e0M13010d;
                }
                return m13022p(c2213d1);
            }
            c2215e0M3593b = m13015i(abstractC25712M, c2215e0);
            j13 = C16311C.TIME_UNSET;
            i10 = 0;
            c2213d0.f7093g = c2215e0M3593b.m3592a(c2215e0.f7118d);
            long j18 = c2215e0.f7120f;
            long j19 = c2215e0M3593b.f7120f;
            if (j18 != j19) {
                c2213d0.m3591k();
                long j20 = j19 == j13 ? Long.MAX_VALUE : c2213d0.f7102p + j19;
                int i12 = (c2213d0 != this.f32477k || c2213d0.f7093g.f7122h || (j11 != Long.MIN_VALUE && j11 < j20)) ? i10 : 1;
                int i13 = (c2213d0 != this.f32478l || (j12 != Long.MIN_VALUE && j12 < j20)) ? i10 : 1;
                int iM13022p = m13022p(c2213d0);
                if (iM13022p != 0) {
                    return iM13022p;
                }
                if (j18 == j13 && c2215e0.f7119e == Long.MIN_VALUE) {
                    long j21 = c2215e0M3593b.f7119e;
                    if (j21 == j13 || j21 == Long.MIN_VALUE) {
                        i11 = i10;
                    } else {
                        i11 = 1;
                    }
                } else {
                    i11 = i10;
                }
                int i14 = (i12 == 0 || (j18 == j13 && i11 == 0)) ? i10 : 1;
                return i13 != 0 ? i14 | 2 : i14;
            }
            c2213d1 = c2213d0;
            c2213d0 = c2213d0.f7099m;
        }
        return 0;
    }
}
