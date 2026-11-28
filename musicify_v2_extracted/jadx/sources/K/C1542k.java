package K;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import kotlin.Unit;
import p291o1.AbstractC5575m;
import p291o1.InterfaceC5569j;
import p506z0.C7004v0;

/* JADX INFO: renamed from: K.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1542k implements X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1.c f9711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9712b = 9205357640488583168L;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C1535g0 f9713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f9714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f9718h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AbstractC5575m f9719i;

    public C1542k(Context context, O1.c cVar, long j10, S.T0 t9) {
        this.f9711a = cVar;
        C1535g0 c1535g0 = new C1535g0(context, F3.m.L(j10));
        this.f9713c = c1535g0;
        this.f9714d = new p506z0.C0(Unit.f62964a, C7004v0.f86196a);
        this.f9715e = true;
        this.f9717g = 0L;
        this.f9718h = -1L;
        p173i1.T tA = p173i1.M.a(new C1540j(this));
        this.f9719i = Build.VERSION.SDK_INT >= 31 ? new u1(tA, this, c1535g0) : new C1553p0(tA, this, c1535g0, t9);
    }

    public final void a() {
        boolean z10;
        C1535g0 c1535g0 = this.f9713c;
        EdgeEffect edgeEffect = c1535g0.f9680d;
        boolean z11 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = !edgeEffect.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = c1535g0.f9681e;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 = !edgeEffect2.isFinished() || z10;
        }
        EdgeEffect edgeEffect3 = c1535g0.f9682f;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 = !edgeEffect3.isFinished() || z10;
        }
        EdgeEffect edgeEffect4 = c1535g0.f9683g;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z10) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            c();
        }
    }

    public final long b() {
        long jG = this.f9712b;
        if ((9223372034707292159L & jG) == 9205357640488583168L) {
            jG = J2.a.g(this.f9717g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32)) / Float.intBitsToFloat((int) (this.f9717g >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jG & 4294967295L)) / Float.intBitsToFloat((int) (this.f9717g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public final void c() {
        if (this.f9715e) {
            this.f9714d.setValue(Unit.f62964a);
        }
    }

    public final float d(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9717g & 4294967295L));
        EdgeEffect edgeEffectB = this.f9713c.b();
        float fC = -fIntBitsToFloat2;
        float f10 = 1 - fIntBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fC = C1561u.c(edgeEffectB, fC, f10);
        } else {
            edgeEffectB.onPull(fC, f10);
        }
        return (i11 >= 31 ? C1561u.b(edgeEffectB) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (4294967295L & this.f9717g)) * (-fC) : Float.intBitsToFloat(i10);
    }

    public final float e(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9717g >> 32));
        EdgeEffect edgeEffectC = this.f9713c.c();
        float f10 = 1 - fIntBitsToFloat;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fIntBitsToFloat2 = C1561u.c(edgeEffectC, fIntBitsToFloat2, f10);
        } else {
            edgeEffectC.onPull(fIntBitsToFloat2, f10);
        }
        return (i11 >= 31 ? C1561u.b(edgeEffectC) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9717g >> 32)) * fIntBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    public final float f(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9717g >> 32));
        EdgeEffect edgeEffectD = this.f9713c.d();
        float fC = -fIntBitsToFloat2;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fC = C1561u.c(edgeEffectD, fC, fIntBitsToFloat);
        } else {
            edgeEffectD.onPull(fC, fIntBitsToFloat);
        }
        return (i11 >= 31 ? C1561u.b(edgeEffectD) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9717g >> 32)) * (-fC) : Float.intBitsToFloat(i10);
    }

    @Override // K.X0
    public final InterfaceC5569j g() {
        return this.f9719i;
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
    @Override // K.X0
    public final long h(long j10, int i10, O.g1 g1Var) {
        long j11;
        float fIntBitsToFloat;
        int i11;
        float f10;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jE;
        long jE2;
        boolean z10;
        boolean zF;
        EdgeEffect edgeEffectB;
        float fIntBitsToFloat3;
        C1551o0 c1551o0;
        float f11;
        EdgeEffect edgeEffectE;
        float fIntBitsToFloat4;
        C1551o0 c1551o1;
        float f12;
        EdgeEffect edgeEffectD;
        float fIntBitsToFloat5;
        C1551o0 c1551o2;
        float f13;
        int i12;
        long j12;
        boolean z11;
        int i13;
        boolean z12;
        if (U0.f.e(this.f9717g)) {
            g1Var.getClass();
            O.m1 m1Var = (O.m1) g1Var.f14005b;
            return new U0.c(m1Var.c(m1Var.f14100k, j10, m1Var.f14099j)).f21743a;
        }
        boolean z13 = this.f9716f;
        boolean z14 = true;
        C1535g0 c1535g0 = this.f9713c;
        if (!z13) {
            if (C1535g0.g(c1535g0.f9682f)) {
                e(0L);
            }
            if (C1535g0.g(c1535g0.f9683g)) {
                f(0L);
            }
            if (C1535g0.g(c1535g0.f9680d)) {
                k(0L);
            }
            if (C1535g0.g(c1535g0.f9681e)) {
                d(0L);
            }
            this.f9716f = true;
        }
        int i14 = C1559t.f9799a;
        float f14 = i10 == 2 ? 4.0f : 1.0f;
        long jG = U0.c.g(j10, f14);
        int i15 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i15) != 0.0f) {
            if (!C1535g0.g(c1535g0.f9680d) || Float.intBitsToFloat(i15) >= 0.0f) {
                j11 = 4294967295L;
                if (C1535g0.g(c1535g0.f9681e) && Float.intBitsToFloat(i15) > 0.0f) {
                    float fD = d(jG);
                    if (!C1535g0.g(c1535g0.f9681e)) {
                        c1535g0.b().finish();
                    }
                    fIntBitsToFloat = fD == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i15) : fD / f14;
                }
            } else {
                float fK = k(jG);
                j11 = 4294967295L;
                if (!C1535g0.g(c1535g0.f9680d)) {
                    c1535g0.e().finish();
                }
                fIntBitsToFloat = fK == Float.intBitsToFloat((int) (jG & 4294967295L)) ? Float.intBitsToFloat(i15) : fK / f14;
            }
            i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!C1535g0.g(c1535g0.f9682f) && Float.intBitsToFloat(i11) < 0.0f) {
                f10 = e(jG);
                if (!C1535g0.g(c1535g0.f9682f)) {
                    c1535g0.c().finish();
                }
                if (f10 == Float.intBitsToFloat((int) (jG >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i11);
                } else {
                    fIntBitsToFloat2 = f10 / f14;
                }
            } else if (C1535g0.g(c1535g0.f9683g) || Float.intBitsToFloat(i11) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                f10 = f(jG);
                if (!C1535g0.g(c1535g0.f9683g)) {
                    c1535g0.d().finish();
                }
                if (f10 == Float.intBitsToFloat((int) (jG >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i11);
                } else {
                    fIntBitsToFloat2 = f10 / f14;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j11);
            if (!U0.c.b(jFloatToRawIntBits, 0L)) {
                c();
            }
            jE = U0.c.e(j10, jFloatToRawIntBits);
            g1Var.getClass();
            O.m1 m1Var2 = (O.m1) g1Var.f14005b;
            long j13 = new U0.c(m1Var2.c(m1Var2.f14100k, jE, m1Var2.f14099j)).f21743a;
            jE2 = U0.c.e(jE, j13);
            if ((Float.intBitsToFloat((int) (jE >> 32)) == 0.0f || Float.intBitsToFloat((int) (jE & j11)) != 0.0f) && ((Float.intBitsToFloat((int) (j13 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j13 & j11)) != 0.0f) && (C1535g0.g(c1535g0.f9682f) || C1535g0.g(c1535g0.f9680d) || C1535g0.g(c1535g0.f9683g) || C1535g0.g(c1535g0.f9681e)))) {
                a();
            }
            if (i10 == 1) {
                i12 = (int) (jE2 >> 32);
                if (Float.intBitsToFloat(i12) > 0.5f) {
                    j12 = jE2;
                    e(j12);
                } else {
                    j12 = jE2;
                    if (Float.intBitsToFloat(i12) < -0.5f) {
                        f(j12);
                    } else {
                        z11 = false;
                    }
                    i13 = (int) (j12 & j11);
                    if (Float.intBitsToFloat(i13) > 1056964608) {
                        k(j12);
                    } else {
                        if (Float.intBitsToFloat(i13) < -1090519040) {
                            d(j12);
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
                    k(j12);
                } else {
                    if (Float.intBitsToFloat(i13) < -1090519040) {
                        d(j12);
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
            if (!U0.c.b(jE, 0L)) {
                if (C1535g0.f(c1535g0.f9682f) || Float.intBitsToFloat(i11) >= 0.0f) {
                    zF = false;
                } else {
                    EdgeEffect edgeEffectC = c1535g0.c();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i11);
                    if (edgeEffectC instanceof C1551o0) {
                        C1551o0 c1551o3 = (C1551o0) edgeEffectC;
                        float f15 = c1551o3.f9752b + fIntBitsToFloat6;
                        c1551o3.f9752b = f15;
                        if (Math.abs(f15) > c1551o3.f9751a) {
                            c1551o3.onRelease();
                        }
                    } else {
                        edgeEffectC.onRelease();
                    }
                    zF = C1535g0.f(c1535g0.f9682f);
                }
                if (C1535g0.f(c1535g0.f9683g) && Float.intBitsToFloat(i11) > 0.0f) {
                    edgeEffectD = c1535g0.d();
                    fIntBitsToFloat5 = Float.intBitsToFloat(i11);
                    if (edgeEffectD instanceof C1551o0) {
                        c1551o2 = (C1551o0) edgeEffectD;
                        f13 = c1551o2.f9752b + fIntBitsToFloat5;
                        c1551o2.f9752b = f13;
                        if (Math.abs(f13) > c1551o2.f9751a) {
                            c1551o2.onRelease();
                        }
                    } else {
                        edgeEffectD.onRelease();
                    }
                    if (!zF || C1535g0.f(c1535g0.f9683g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (C1535g0.f(c1535g0.f9680d) && Float.intBitsToFloat(i15) < 0.0f) {
                    edgeEffectE = c1535g0.e();
                    fIntBitsToFloat4 = Float.intBitsToFloat(i15);
                    if (edgeEffectE instanceof C1551o0) {
                        c1551o1 = (C1551o0) edgeEffectE;
                        f12 = c1551o1.f9752b + fIntBitsToFloat4;
                        c1551o1.f9752b = f12;
                        if (Math.abs(f12) > c1551o1.f9751a) {
                            c1551o1.onRelease();
                        }
                    } else {
                        edgeEffectE.onRelease();
                    }
                    if (!zF || C1535g0.f(c1535g0.f9680d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (C1535g0.f(c1535g0.f9681e) && Float.intBitsToFloat(i15) > 0.0f) {
                    edgeEffectB = c1535g0.b();
                    fIntBitsToFloat3 = Float.intBitsToFloat(i15);
                    if (edgeEffectB instanceof C1551o0) {
                        c1551o0 = (C1551o0) edgeEffectB;
                        f11 = c1551o0.f9752b + fIntBitsToFloat3;
                        c1551o0.f9752b = f11;
                        if (Math.abs(f11) > c1551o0.f9751a) {
                            c1551o0.onRelease();
                        }
                    } else {
                        edgeEffectB.onRelease();
                    }
                    if (!zF || C1535g0.f(c1535g0.f9681e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF && !z10) {
                    z14 = false;
                }
                z10 = z14;
            }
            if (z10) {
                c();
            }
            return U0.c.f(jFloatToRawIntBits, j13);
        }
        j11 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i11 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i11) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!C1535g0.g(c1535g0.f9682f)) {
            if (C1535g0.g(c1535g0.f9683g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (C1535g0.g(c1535g0.f9683g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j11);
        if (!U0.c.b(jFloatToRawIntBits, 0L)) {
            c();
        }
        jE = U0.c.e(j10, jFloatToRawIntBits);
        g1Var.getClass();
        O.m1 m1Var3 = (O.m1) g1Var.f14005b;
        long j14 = new U0.c(m1Var3.c(m1Var3.f14100k, jE, m1Var3.f14099j)).f21743a;
        jE2 = U0.c.e(jE, j14);
        if (Float.intBitsToFloat((int) (jE >> 32)) == 0.0f) {
            a();
        } else {
            a();
        }
        if (i10 == 1) {
            i12 = (int) (jE2 >> 32);
            if (Float.intBitsToFloat(i12) > 0.5f) {
                j12 = jE2;
                e(j12);
            } else {
                j12 = jE2;
                if (Float.intBitsToFloat(i12) < -0.5f) {
                    f(j12);
                } else {
                    z11 = false;
                }
                i13 = (int) (j12 & j11);
                if (Float.intBitsToFloat(i13) > 1056964608) {
                    k(j12);
                } else {
                    if (Float.intBitsToFloat(i13) < -1090519040) {
                        d(j12);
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
                k(j12);
            } else {
                if (Float.intBitsToFloat(i13) < -1090519040) {
                    d(j12);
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
        if (!U0.c.b(jE, 0L)) {
            if (C1535g0.f(c1535g0.f9682f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (C1535g0.f(c1535g0.f9683g)) {
                edgeEffectD = c1535g0.d();
                fIntBitsToFloat5 = Float.intBitsToFloat(i11);
                if (edgeEffectD instanceof C1551o0) {
                    c1551o2 = (C1551o0) edgeEffectD;
                    f13 = c1551o2.f9752b + fIntBitsToFloat5;
                    c1551o2.f9752b = f13;
                    if (Math.abs(f13) > c1551o2.f9751a) {
                        c1551o2.onRelease();
                    }
                } else {
                    edgeEffectD.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (C1535g0.f(c1535g0.f9680d)) {
                edgeEffectE = c1535g0.e();
                fIntBitsToFloat4 = Float.intBitsToFloat(i15);
                if (edgeEffectE instanceof C1551o0) {
                    c1551o1 = (C1551o0) edgeEffectE;
                    f12 = c1551o1.f9752b + fIntBitsToFloat4;
                    c1551o1.f9752b = f12;
                    if (Math.abs(f12) > c1551o1.f9751a) {
                        c1551o1.onRelease();
                    }
                } else {
                    edgeEffectE.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (C1535g0.f(c1535g0.f9681e)) {
                edgeEffectB = c1535g0.b();
                fIntBitsToFloat3 = Float.intBitsToFloat(i15);
                if (edgeEffectB instanceof C1551o0) {
                    c1551o0 = (C1551o0) edgeEffectB;
                    f11 = c1551o0.f9752b + fIntBitsToFloat3;
                    c1551o0.f9752b = f11;
                    if (Math.abs(f11) > c1551o0.f9751a) {
                        c1551o0.onRelease();
                    }
                } else {
                    edgeEffectB.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (!zF) {
                z14 = false;
            }
            z10 = z14;
        }
        if (z10) {
            c();
        }
        return U0.c.f(jFloatToRawIntBits, j14);
    }

    @Override // K.X0
    public final boolean i() {
        C1535g0 c1535g0 = this.f9713c;
        EdgeEffect edgeEffect = c1535g0.f9680d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C1561u.b(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = c1535g0.f9681e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C1561u.b(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = c1535g0.f9682f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? C1561u.b(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = c1535g0.f9683g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? C1561u.b(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.invokeSuspend(kotlin.Unit.f62964a) == r6) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x013a, code lost:
    
        if (r4 == r6) goto L51;
     */
    @Override // K.X0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(long r18, O.k1 r20, p150gi.c r21) {
        /*
            Method dump skipped, instruction units count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.C1542k.j(long, O.k1, gi.c):java.lang.Object");
    }

    public final float k(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (b() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f9717g & 4294967295L));
        EdgeEffect edgeEffectE = this.f9713c.e();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            fIntBitsToFloat2 = C1561u.c(edgeEffectE, fIntBitsToFloat2, fIntBitsToFloat);
        } else {
            edgeEffectE.onPull(fIntBitsToFloat2, fIntBitsToFloat);
        }
        return (i11 >= 31 ? C1561u.b(edgeEffectE) : 0.0f) == 0.0f ? Float.intBitsToFloat((int) (this.f9717g & 4294967295L)) * fIntBitsToFloat2 : Float.intBitsToFloat(i10);
    }

    public final void l(long j10) {
        boolean zA = U0.f.a(this.f9717g, 0L);
        boolean zA2 = U0.f.a(j10, this.f9717g);
        this.f9717g = j10;
        if (!zA2) {
            int iB = p347qi.a.b(Float.intBitsToFloat((int) (j10 >> 32)));
            long jB = (((long) p347qi.a.b(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iB) << 32);
            C1535g0 c1535g0 = this.f9713c;
            c1535g0.f9679c = jB;
            EdgeEffect edgeEffect = c1535g0.f9680d;
            if (edgeEffect != null) {
                edgeEffect.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect2 = c1535g0.f9681e;
            if (edgeEffect2 != null) {
                edgeEffect2.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect3 = c1535g0.f9682f;
            if (edgeEffect3 != null) {
                edgeEffect3.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect4 = c1535g0.f9683g;
            if (edgeEffect4 != null) {
                edgeEffect4.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect5 = c1535g0.f9684h;
            if (edgeEffect5 != null) {
                edgeEffect5.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect6 = c1535g0.f9685i;
            if (edgeEffect6 != null) {
                edgeEffect6.setSize((int) (jB >> 32), (int) (jB & 4294967295L));
            }
            EdgeEffect edgeEffect7 = c1535g0.f9686j;
            if (edgeEffect7 != null) {
                edgeEffect7.setSize((int) (jB & 4294967295L), (int) (jB >> 32));
            }
            EdgeEffect edgeEffect8 = c1535g0.f9687k;
            if (edgeEffect8 != null) {
                edgeEffect8.setSize((int) (4294967295L & jB), (int) (jB >> 32));
            }
        }
        if (zA || zA2) {
            return;
        }
        a();
    }
}
