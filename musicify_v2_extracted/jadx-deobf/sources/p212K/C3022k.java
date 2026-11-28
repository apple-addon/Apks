package p212K;

import ai.C8541r;
import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Unit;
import p112F3.C1255m;
import p194J2.C2443a;
import p210Ji.C2933e;
import p293O.C4214g1;
import p293O.C4226k1;
import p293O.C4232m1;
import p295O1.C4305s;
import p295O1.InterfaceC4289c;
import p377S.C5559T0;
import p419U0.C6543c;
import p419U0.C6546f;
import p683i1.C19051M;
import p683i1.C19057T;
import p786o1.AbstractC21012m;
import p786o1.InterfaceC21006j;
import p837qi.C22829a;
import p984z0.C25512C0;
import p984z0.C25629v0;

/* JADX INFO: renamed from: K.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3022k implements InterfaceC2987X0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4289c f9823a;

    /* JADX INFO: renamed from: b */
    public long f9824b = 9205357640488583168L;

    /* JADX INFO: renamed from: c */
    public final C3011g0 f9825c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f9826d;

    /* JADX INFO: renamed from: e */
    public final boolean f9827e;

    /* JADX INFO: renamed from: f */
    public boolean f9828f;

    /* JADX INFO: renamed from: g */
    public long f9829g;

    /* JADX INFO: renamed from: h */
    public long f9830h;

    /* JADX INFO: renamed from: i */
    public final AbstractC21012m f9831i;

    public C3022k(Context context, InterfaceC4289c interfaceC4289c, long j10, C5559T0 c5559t0) {
        this.f9823a = interfaceC4289c;
        C3011g0 c3011g0 = new C3011g0(context, C1255m.m2187L(j10));
        this.f9825c = c3011g0;
        this.f9826d = new C25512C0(Unit.f64582a, C25629v0.f88111a);
        this.f9827e = true;
        this.f9829g = 0L;
        this.f9830h = -1L;
        C19057T c19057tM25264a = C19051M.m25264a(new C3019j(this));
        this.f9831i = Build.VERSION.SDK_INT >= 31 ? new C3054u1(c19057tM25264a, this, c3011g0) : new C3038p0(c19057tM25264a, this, c3011g0, c5559t0);
    }

    /* JADX INFO: renamed from: a */
    public final void m4851a() {
        boolean z10;
        C3011g0 c3011g0 = this.f9825c;
        EdgeEffect edgeEffect = c3011g0.f9792d;
        boolean z11 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = !edgeEffect.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = c3011g0.f9793e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 = !edgeEffect2.isFinished() || z10;
        }
        EdgeEffect edgeEffect3 = c3011g0.f9794f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 = !edgeEffect3.isFinished() || z10;
        }
        EdgeEffect edgeEffect4 = c3011g0.f9795g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z10) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            m4853c();
        }
    }

    /* JADX INFO: renamed from: b */
    public final long m4852b() {
        long jM3844g = this.f9824b;
        if ((9223372034707292159L & jM3844g) == 9205357640488583168L) {
            jM3844g = C2443a.m3844g(this.f9829g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jM3844g >> 32)) / Float.intBitsToFloat((int) (this.f9829g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jM3844g & 4294967295L)) / Float.intBitsToFloat((int) (this.f9829g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    /* JADX INFO: renamed from: c */
    public final void m4853c() {
        if (this.f9827e) {
            this.f9826d.setValue(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: d */
    public final float m4854d(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m4852b() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9829g & 4294967295L));
        EdgeEffect edgeEffectM4842b = this.f9825c.m4842b();
        float fM4879c = -fIntBitsToFloat2;
        float f10 = 1 - fIntBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fM4879c = C3052u.m4879c(edgeEffectM4842b, fM4879c, f10);
        } else {
            edgeEffectM4842b.onPull(fM4879c, f10);
        }
        return (i11 >= 31 ? C3052u.m4878b(edgeEffectM4842b) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.f9829g)) * (-fM4879c) : Float.intBitsToFloat(i10);
    }

    /* JADX INFO: renamed from: e */
    public final float m4855e(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m4852b() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9829g >> 32));
        EdgeEffect edgeEffectM4843c = this.f9825c.m4843c();
        float f10 = 1 - fIntBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fIntBitsToFloat2 = C3052u.m4879c(edgeEffectM4843c, fIntBitsToFloat2, f10);
        } else {
            edgeEffectM4843c.onPull(fIntBitsToFloat2, f10);
        }
        return (i11 >= 31 ? C3052u.m4878b(edgeEffectM4843c) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9829g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    /* JADX INFO: renamed from: f */
    public final float m4856f(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m4852b() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9829g >> 32));
        EdgeEffect edgeEffectM4844d = this.f9825c.m4844d();
        float fM4879c = -fIntBitsToFloat2;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fM4879c = C3052u.m4879c(edgeEffectM4844d, fM4879c, fIntBitsToFloat);
        } else {
            edgeEffectM4844d.onPull(fM4879c, fIntBitsToFloat);
        }
        return (i11 >= 31 ? C3052u.m4878b(edgeEffectM4844d) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9829g >> 32)) * (-fM4879c) : Float.intBitsToFloat(i10);
    }

    @Override // p212K.InterfaceC2987X0
    /* JADX INFO: renamed from: g */
    public final InterfaceC21006j mo4810g() {
        return this.f9831i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0206  */
    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:104:0x021b  */
    /* JADX WARN: Code duplicated, block: B:105:0x021f  */
    /* JADX WARN: Code duplicated, block: B:108:0x022f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0234  */
    /* JADX WARN: Code duplicated, block: B:112:0x023c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0240  */
    /* JADX WARN: Code duplicated, block: B:115:0x0243 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:118:0x0249  */
    /* JADX WARN: Code duplicated, block: B:121:0x0251  */
    /* JADX WARN: Code duplicated, block: B:132:0x028c  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:142:0x02be  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:155:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:157:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:158:0x0300  */
    /* JADX WARN: Code duplicated, block: B:164:0x0310  */
    /* JADX WARN: Code duplicated, block: B:171:0x032d  */
    /* JADX WARN: Code duplicated, block: B:173:0x033e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0342  */
    /* JADX WARN: Code duplicated, block: B:180:0x0352  */
    /* JADX WARN: Code duplicated, block: B:187:0x035c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0102  */
    /* JADX WARN: Code duplicated, block: B:64:0x0134 A[PHI: r7
      0x0134: PHI (r7v9 float) = (r7v8 float), (r7v12 float) binds: [B:73:0x0162, B:62:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x013f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0180  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7  */
    @Override // p212K.InterfaceC2987X0
    /* JADX INFO: renamed from: h */
    public final long mo4811h(long j10, int i10, C4214g1 c4214g1) {
        long j11;
        float fIntBitsToFloat;
        int i11;
        float fM4856f;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jM8815e;
        long jM8815e2;
        boolean z10;
        boolean zM4839f;
        EdgeEffect edgeEffectM4842b;
        float fIntBitsToFloat3;
        C3035o0 c3035o0;
        float f10;
        EdgeEffect edgeEffectM4845e;
        float fIntBitsToFloat4;
        C3035o0 c3035o1;
        float f11;
        EdgeEffect edgeEffectM4844d;
        float fIntBitsToFloat5;
        C3035o0 c3035o2;
        float f12;
        int i12;
        long j12;
        boolean z11;
        int i13;
        boolean z12;
        if (C6546f.m8836e(this.f9829g)) {
            c4214g1.getClass();
            C4232m1 c4232m1 = (C4232m1) c4214g1.f14181b;
            return new C6543c(c4232m1.m6388c(c4232m1.f14278k, j10, c4232m1.f14277j)).f22019a;
        }
        boolean z13 = this.f9828f;
        boolean z14 = true;
        C3011g0 c3011g0 = this.f9825c;
        if (!z13) {
            if (C3011g0.m4840g(c3011g0.f9794f)) {
                m4855e(0L);
            }
            if (C3011g0.m4840g(c3011g0.f9795g)) {
                m4856f(0L);
            }
            if (C3011g0.m4840g(c3011g0.f9792d)) {
                m4857k(0L);
            }
            if (C3011g0.m4840g(c3011g0.f9793e)) {
                m4854d(0L);
            }
            this.f9828f = true;
        }
        int i14 = C3049t.f9911a;
        float f13 = i10 == 2 ? 4.0f : 1.0f;
        long jM8817g = C6543c.m8817g(j10, f13);
        int i15 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i15) != 0.0f) {
            if (!C3011g0.m4840g(c3011g0.f9792d) || Float.intBitsToFloat(i15) >= 0.0f) {
                j11 = 4294967295L;
                if (C3011g0.m4840g(c3011g0.f9793e) && Float.intBitsToFloat(i15) > 0.0f) {
                    float fM4854d = m4854d(jM8817g);
                    if (!C3011g0.m4840g(c3011g0.f9793e)) {
                        c3011g0.m4842b().finish();
                    }
                    fIntBitsToFloat = fM4854d == Float.intBitsToFloat((int) (jM8817g & 4294967295L)) ? Float.intBitsToFloat(i15) : fM4854d / f13;
                }
            } else {
                float fM4857k = m4857k(jM8817g);
                j11 = 4294967295L;
                if (!C3011g0.m4840g(c3011g0.f9792d)) {
                    c3011g0.m4845e().finish();
                }
                fIntBitsToFloat = fM4857k == Float.intBitsToFloat((int) (jM8817g & 4294967295L)) ? Float.intBitsToFloat(i15) : fM4857k / f13;
            }
            i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!C3011g0.m4840g(c3011g0.f9794f) && Float.intBitsToFloat(i11) < 0.0f) {
                fM4856f = m4855e(jM8817g);
                if (!C3011g0.m4840g(c3011g0.f9794f)) {
                    c3011g0.m4843c().finish();
                }
                if (fM4856f == Float.intBitsToFloat((int) (jM8817g >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i11);
                } else {
                    fIntBitsToFloat2 = fM4856f / f13;
                }
            } else if (C3011g0.m4840g(c3011g0.f9795g) || Float.intBitsToFloat(i11) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fM4856f = m4856f(jM8817g);
                if (!C3011g0.m4840g(c3011g0.f9795g)) {
                    c3011g0.m4844d().finish();
                }
                if (fM4856f == Float.intBitsToFloat((int) (jM8817g >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i11);
                } else {
                    fIntBitsToFloat2 = fM4856f / f13;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j11);
            if (!C6543c.m8812b(jFloatToRawIntBits, 0L)) {
                m4853c();
            }
            jM8815e = C6543c.m8815e(j10, jFloatToRawIntBits);
            c4214g1.getClass();
            C4232m1 c4232m2 = (C4232m1) c4214g1.f14181b;
            long j13 = new C6543c(c4232m2.m6388c(c4232m2.f14278k, jM8815e, c4232m2.f14277j)).f22019a;
            jM8815e2 = C6543c.m8815e(jM8815e, j13);
            if ((Float.intBitsToFloat((int) (jM8815e >> 32)) == 0.0f || Float.intBitsToFloat((int) (jM8815e & j11)) != 0.0f) && ((Float.intBitsToFloat((int) (j13 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j13 & j11)) != 0.0f) && (C3011g0.m4840g(c3011g0.f9794f) || C3011g0.m4840g(c3011g0.f9792d) || C3011g0.m4840g(c3011g0.f9795g) || C3011g0.m4840g(c3011g0.f9793e)))) {
                m4851a();
            }
            if (i10 == 1) {
                i12 = (int) (jM8815e2 >> 32);
                if (Float.intBitsToFloat(i12) > 0.5f) {
                    j12 = jM8815e2;
                    m4855e(j12);
                } else {
                    j12 = jM8815e2;
                    if (Float.intBitsToFloat(i12) < -0.5f) {
                        m4856f(j12);
                    } else {
                        z11 = false;
                    }
                    i13 = (int) (j12 & j11);
                    if (Float.intBitsToFloat(i13) > 1056964608) {
                        m4857k(j12);
                    } else {
                        if (Float.intBitsToFloat(i13) < -1090519040) {
                            m4854d(j12);
                        } else {
                            z12 = false;
                        }
                        if (!z11 || z12) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    z12 = true;
                    if (z11) {
                    }
                    z10 = true;
                }
                z11 = true;
                i13 = (int) (j12 & j11);
                if (Float.intBitsToFloat(i13) > 1056964608) {
                    m4857k(j12);
                } else {
                    if (Float.intBitsToFloat(i13) < -1090519040) {
                        m4854d(j12);
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                    }
                    z10 = true;
                }
                z12 = true;
                if (z11) {
                }
                z10 = true;
            } else {
                z10 = false;
            }
            if (!C6543c.m8812b(jM8815e, 0L)) {
                if (C3011g0.m4839f(c3011g0.f9794f) || Float.intBitsToFloat(i11) >= 0.0f) {
                    zM4839f = false;
                } else {
                    EdgeEffect edgeEffectM4843c = c3011g0.m4843c();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
                    if (edgeEffectM4843c instanceof C3035o0) {
                        C3035o0 c3035o3 = (C3035o0) edgeEffectM4843c;
                        float f14 = c3035o3.f9864b + fIntBitsToFloat6;
                        c3035o3.f9864b = f14;
                        if (Math.abs(f14) > c3035o3.f9863a) {
                            c3035o3.onRelease();
                        }
                    } else {
                        edgeEffectM4843c.onRelease();
                    }
                    zM4839f = C3011g0.m4839f(c3011g0.f9794f);
                }
                if (C3011g0.m4839f(c3011g0.f9795g) && Float.intBitsToFloat(i11) > 0.0f) {
                    edgeEffectM4844d = c3011g0.m4844d();
                    fIntBitsToFloat5 = Float.intBitsToFloat(i11);
                    if (edgeEffectM4844d instanceof C3035o0) {
                        c3035o2 = (C3035o0) edgeEffectM4844d;
                        f12 = c3035o2.f9864b + fIntBitsToFloat5;
                        c3035o2.f9864b = f12;
                        if (Math.abs(f12) > c3035o2.f9863a) {
                            c3035o2.onRelease();
                        }
                    } else {
                        edgeEffectM4844d.onRelease();
                    }
                    if (!zM4839f || C3011g0.m4839f(c3011g0.f9795g)) {
                        zM4839f = true;
                    } else {
                        zM4839f = false;
                    }
                }
                if (C3011g0.m4839f(c3011g0.f9792d) && Float.intBitsToFloat(i15) < 0.0f) {
                    edgeEffectM4845e = c3011g0.m4845e();
                    fIntBitsToFloat4 = Float.intBitsToFloat(i15);
                    if (edgeEffectM4845e instanceof C3035o0) {
                        c3035o1 = (C3035o0) edgeEffectM4845e;
                        f11 = c3035o1.f9864b + fIntBitsToFloat4;
                        c3035o1.f9864b = f11;
                        if (Math.abs(f11) > c3035o1.f9863a) {
                            c3035o1.onRelease();
                        }
                    } else {
                        edgeEffectM4845e.onRelease();
                    }
                    if (!zM4839f || C3011g0.m4839f(c3011g0.f9792d)) {
                        zM4839f = true;
                    } else {
                        zM4839f = false;
                    }
                }
                if (C3011g0.m4839f(c3011g0.f9793e) && Float.intBitsToFloat(i15) > 0.0f) {
                    edgeEffectM4842b = c3011g0.m4842b();
                    fIntBitsToFloat3 = Float.intBitsToFloat(i15);
                    if (edgeEffectM4842b instanceof C3035o0) {
                        c3035o0 = (C3035o0) edgeEffectM4842b;
                        f10 = c3035o0.f9864b + fIntBitsToFloat3;
                        c3035o0.f9864b = f10;
                        if (Math.abs(f10) > c3035o0.f9863a) {
                            c3035o0.onRelease();
                        }
                    } else {
                        edgeEffectM4842b.onRelease();
                    }
                    if (!zM4839f || C3011g0.m4839f(c3011g0.f9793e)) {
                        zM4839f = true;
                    } else {
                        zM4839f = false;
                    }
                }
                if (!zM4839f && !z10) {
                    z14 = false;
                }
                z10 = z14;
            }
            if (z10) {
                m4853c();
            }
            return C6543c.m8816f(jFloatToRawIntBits, j13);
        }
        j11 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i11 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i11) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!C3011g0.m4840g(c3011g0.f9794f)) {
            if (C3011g0.m4840g(c3011g0.f9795g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (C3011g0.m4840g(c3011g0.f9795g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j11);
        if (!C6543c.m8812b(jFloatToRawIntBits, 0L)) {
            m4853c();
        }
        jM8815e = C6543c.m8815e(j10, jFloatToRawIntBits);
        c4214g1.getClass();
        C4232m1 c4232m3 = (C4232m1) c4214g1.f14181b;
        long j14 = new C6543c(c4232m3.m6388c(c4232m3.f14278k, jM8815e, c4232m3.f14277j)).f22019a;
        jM8815e2 = C6543c.m8815e(jM8815e, j14);
        if (Float.intBitsToFloat((int) (jM8815e >> 32)) == 0.0f) {
            m4851a();
        } else {
            m4851a();
        }
        if (i10 == 1) {
            i12 = (int) (jM8815e2 >> 32);
            if (Float.intBitsToFloat(i12) > 0.5f) {
                j12 = jM8815e2;
                m4855e(j12);
            } else {
                j12 = jM8815e2;
                if (Float.intBitsToFloat(i12) < -0.5f) {
                    m4856f(j12);
                } else {
                    z11 = false;
                }
                i13 = (int) (j12 & j11);
                if (Float.intBitsToFloat(i13) > 1056964608) {
                    m4857k(j12);
                } else {
                    if (Float.intBitsToFloat(i13) < -1090519040) {
                        m4854d(j12);
                    } else {
                        z12 = false;
                    }
                    if (z11) {
                    }
                    z10 = true;
                }
                z12 = true;
                if (z11) {
                }
                z10 = true;
            }
            z11 = true;
            i13 = (int) (j12 & j11);
            if (Float.intBitsToFloat(i13) > 1056964608) {
                m4857k(j12);
            } else {
                if (Float.intBitsToFloat(i13) < -1090519040) {
                    m4854d(j12);
                } else {
                    z12 = false;
                }
                if (z11) {
                }
                z10 = true;
            }
            z12 = true;
            if (z11) {
            }
            z10 = true;
        } else {
            z10 = false;
        }
        if (!C6543c.m8812b(jM8815e, 0L)) {
            if (C3011g0.m4839f(c3011g0.f9794f)) {
                zM4839f = false;
            } else {
                zM4839f = false;
            }
            if (C3011g0.m4839f(c3011g0.f9795g)) {
                edgeEffectM4844d = c3011g0.m4844d();
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
                if (edgeEffectM4844d instanceof C3035o0) {
                    c3035o2 = (C3035o0) edgeEffectM4844d;
                    f12 = c3035o2.f9864b + fIntBitsToFloat5;
                    c3035o2.f9864b = f12;
                    if (Math.abs(f12) > c3035o2.f9863a) {
                        c3035o2.onRelease();
                    }
                } else {
                    edgeEffectM4844d.onRelease();
                }
                if (zM4839f) {
                    zM4839f = true;
                } else {
                    zM4839f = true;
                }
            }
            if (C3011g0.m4839f(c3011g0.f9792d)) {
                edgeEffectM4845e = c3011g0.m4845e();
                fIntBitsToFloat4 = Float.intBitsToFloat(i15);
                if (edgeEffectM4845e instanceof C3035o0) {
                    c3035o1 = (C3035o0) edgeEffectM4845e;
                    f11 = c3035o1.f9864b + fIntBitsToFloat4;
                    c3035o1.f9864b = f11;
                    if (Math.abs(f11) > c3035o1.f9863a) {
                        c3035o1.onRelease();
                    }
                } else {
                    edgeEffectM4845e.onRelease();
                }
                if (zM4839f) {
                    zM4839f = true;
                } else {
                    zM4839f = true;
                }
            }
            if (C3011g0.m4839f(c3011g0.f9793e)) {
                edgeEffectM4842b = c3011g0.m4842b();
                fIntBitsToFloat3 = Float.intBitsToFloat(i15);
                if (edgeEffectM4842b instanceof C3035o0) {
                    c3035o0 = (C3035o0) edgeEffectM4842b;
                    f10 = c3035o0.f9864b + fIntBitsToFloat3;
                    c3035o0.f9864b = f10;
                    if (Math.abs(f10) > c3035o0.f9863a) {
                        c3035o0.onRelease();
                    }
                } else {
                    edgeEffectM4842b.onRelease();
                }
                if (zM4839f) {
                    zM4839f = true;
                } else {
                    zM4839f = true;
                }
            }
            if (!zM4839f) {
                z14 = false;
            }
            z10 = z14;
        }
        if (z10) {
            m4853c();
        }
        return C6543c.m8816f(jFloatToRawIntBits, j14);
    }

    @Override // p212K.InterfaceC2987X0
    /* JADX INFO: renamed from: i */
    public final boolean mo4812i() {
        C3011g0 c3011g0 = this.f9825c;
        EdgeEffect edgeEffect = c3011g0.f9792d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C3052u.m4878b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c3011g0.f9793e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C3052u.m4878b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c3011g0.f9794f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C3052u.m4878b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c3011g0.f9795g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? C3052u.m4878b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.invokeSuspend(kotlin.Unit.f64582a) == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013a, code lost:
    
        if (r4 == r6) goto L51;
     */
    @Override // p212K.InterfaceC2987X0
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo4813j(long j10, C4226k1 c4226k1, AbstractC18775c abstractC18775c) {
        C3016i c3016i;
        float fM4838a;
        float fM4838a2;
        long jM6528d;
        if (abstractC18775c instanceof C3016i) {
            c3016i = (C3016i) abstractC18775c;
            int i10 = c3016i.f9811d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3016i.f9811d = i10 - Integer.MIN_VALUE;
            } else {
                c3016i = new C3016i(this, abstractC18775c);
            }
        } else {
            c3016i = new C3016i(this, abstractC18775c);
        }
        Object objInvokeSuspend = c3016i.f9809b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3016i.f9811d;
        C3011g0 c3011g0 = this.f9825c;
        if (i11 == 0) {
            C8541r.m11034b(objInvokeSuspend);
            if (C6546f.m8836e(this.f9829g)) {
                c3016i.f9811d = 1;
                c4226k1.getClass();
                C4226k1 c4226k2 = new C4226k1(c4226k1.f14253d, c3016i);
                c4226k2.f14252c = j10;
            } else {
                boolean zM4840g = C3011g0.m4840g(c3011g0.f9794f);
                InterfaceC4289c interfaceC4289c = this.f9823a;
                if (!zM4840g || C4305s.m6526b(j10) >= 0.0f) {
                    fM4838a = (!C3011g0.m4840g(c3011g0.f9795g) || C4305s.m6526b(j10) <= 0.0f) ? 0.0f : -C3005e0.m4838a(c3011g0.m4844d(), -C4305s.m6526b(j10), Float.intBitsToFloat((int) (this.f9829g >> 32)), interfaceC4289c);
                } else {
                    fM4838a = C3005e0.m4838a(c3011g0.m4843c(), C4305s.m6526b(j10), Float.intBitsToFloat((int) (this.f9829g >> 32)), interfaceC4289c);
                }
                if (!C3011g0.m4840g(c3011g0.f9792d) || C4305s.m6527c(j10) >= 0.0f) {
                    fM4838a2 = (!C3011g0.m4840g(c3011g0.f9793e) || C4305s.m6527c(j10) <= 0.0f) ? 0.0f : -C3005e0.m4838a(c3011g0.m4842b(), -C4305s.m6527c(j10), Float.intBitsToFloat((int) (this.f9829g & 4294967295L)), interfaceC4289c);
                } else {
                    fM4838a2 = C3005e0.m4838a(c3011g0.m4845e(), C4305s.m6527c(j10), Float.intBitsToFloat((int) (this.f9829g & 4294967295L)), interfaceC4289c);
                }
                long jM4756b = C2933e.m4756b(fM4838a, fM4838a2);
                if (jM4756b != 0) {
                    m4853c();
                }
                jM6528d = C4305s.m6528d(j10, jM4756b);
                c3016i.f9808a = jM6528d;
                c3016i.f9811d = 2;
                c4226k1.getClass();
                C4226k1 c4226k3 = new C4226k1(c4226k1.f14253d, c3016i);
                c4226k3.f14252c = jM6528d;
                objInvokeSuspend = c4226k3.invokeSuspend(Unit.f64582a);
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            C8541r.m11034b(objInvokeSuspend);
            return Unit.f64582a;
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jM6528d = c3016i.f9808a;
        C8541r.m11034b(objInvokeSuspend);
        long jM6528d2 = C4305s.m6528d(jM6528d, ((C4305s) objInvokeSuspend).f14596a);
        this.f9828f = false;
        if (C4305s.m6526b(jM6528d2) > 0.0f) {
            EdgeEffect edgeEffectM4843c = c3011g0.m4843c();
            int iM29134b = C22829a.m29134b(C4305s.m6526b(jM6528d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM4843c.isFinished()) {
                edgeEffectM4843c.onAbsorb(iM29134b);
            }
        } else if (C4305s.m6526b(jM6528d2) < 0.0f) {
            EdgeEffect edgeEffectM4844d = c3011g0.m4844d();
            int i12 = -C22829a.m29134b(C4305s.m6526b(jM6528d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM4844d.isFinished()) {
                edgeEffectM4844d.onAbsorb(i12);
            }
        }
        if (C4305s.m6527c(jM6528d2) > 0.0f) {
            EdgeEffect edgeEffectM4845e = c3011g0.m4845e();
            int iM29134b2 = C22829a.m29134b(C4305s.m6527c(jM6528d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM4845e.isFinished()) {
                edgeEffectM4845e.onAbsorb(iM29134b2);
            }
        } else if (C4305s.m6527c(jM6528d2) < 0.0f) {
            EdgeEffect edgeEffectM4842b = c3011g0.m4842b();
            int i13 = -C22829a.m29134b(C4305s.m6527c(jM6528d2));
            if (Build.VERSION.SDK_INT >= 31 || edgeEffectM4842b.isFinished()) {
                edgeEffectM4842b.onAbsorb(i13);
            }
        }
        m4851a();
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: k */
    public final float m4857k(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (m4852b() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9829g & 4294967295L));
        EdgeEffect edgeEffectM4845e = this.f9825c.m4845e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fIntBitsToFloat2 = C3052u.m4879c(edgeEffectM4845e, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectM4845e.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i11 >= 31 ? C3052u.m4878b(edgeEffectM4845e) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9829g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    /* JADX INFO: renamed from: l */
    public final void m4858l(long j10) {
        boolean zM8832a = C6546f.m8832a(this.f9829g, 0L);
        boolean zM8832a2 = C6546f.m8832a(j10, this.f9829g);
        this.f9829g = j10;
        if (!zM8832a2) {
            int iM29134b = C22829a.m29134b(Float.intBitsToFloat((int) (j10 >> 32)));
            long jM29134b = (((long) C22829a.m29134b(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iM29134b) << 32);
            C3011g0 c3011g0 = this.f9825c;
            c3011g0.f9791c = jM29134b;
            EdgeEffect edgeEffect = c3011g0.f9792d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jM29134b >> 32), (int) (jM29134b & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c3011g0.f9793e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jM29134b >> 32), (int) (jM29134b & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c3011g0.f9794f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jM29134b & 4294967295L), (int) (jM29134b >> 32));
            }
            EdgeEffect edgeEffect4 = c3011g0.f9795g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jM29134b & 4294967295L), (int) (jM29134b >> 32));
            }
            EdgeEffect edgeEffect5 = c3011g0.f9796h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jM29134b >> 32), (int) (jM29134b & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c3011g0.f9797i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jM29134b >> 32), (int) (jM29134b & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c3011g0.f9798j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jM29134b & 4294967295L), (int) (jM29134b >> 32));
            }
            EdgeEffect edgeEffect8 = c3011g0.f9799k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jM29134b), (int) (jM29134b >> 32));
            }
        }
        if (zM8832a || zM8832a2) {
            return;
        }
        m4851a();
    }
}
