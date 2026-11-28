package p268mh;

import H.C1151a;
import M0.g;
import O1.m;
import U0.f;
import V0.AbstractC2555v;
import V0.I;
import V0.r;
import X0.a;
import X0.b;
import X0.c;
import Y0.e;
import Y0.h;
import com.apple.android.music.collection.mediaapi.fragment.C3295k0;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p291o1.C5567i;
import p291o1.InterfaceC5565h;
import p312p1.C5675o0;

/* JADX INFO: renamed from: mh.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5507d {
    public static final e a(c cVar, final C5514k node, final float f10, long j10, final long j11) {
        l.g(node, "node");
        long jA = m.a(f.f(j10, f10));
        if (((int) (jA >> 32)) <= 0 || ((int) (4294967295L & jA)) <= 0) {
            return null;
        }
        e eVarC = ((I) C5567i.a(node, C5675o0.f67965g)).c();
        cVar.h1(jA, eVarC, new p308oi.l() { // from class: mh.c
            /* JADX WARN: Code duplicated, block: B:111:0x0209  */
            /* JADX WARN: Code duplicated, block: B:131:0x0247  */
            /* JADX WARN: Code duplicated, block: B:46:0x0117  */
            /* JADX WARN: Code duplicated, block: B:66:0x0154  */
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                float f11 = f10;
                long j12 = j11;
                X0.e record = (X0.e) obj;
                l.g(record, "$this$record");
                C5514k c5514k = node;
                long jD = C5516m.d(c5514k);
                if (jD != 16) {
                    X0.e.u1(record, jD, 0L, 0L, 0.0f, 0, 126);
                }
                a.b bVarE1 = record.E1();
                long jD2 = bVarE1.d();
                bVarE1.a().save();
                try {
                    long j13 = 0;
                    bVarE1.f25374a.b(f11, f11, 0L);
                    long jE = U0.c.e(j12, c5514k.f65570W);
                    if (((((jE & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || U0.c.b(jE, 0L)) {
                        for (C5510g c5510g : c5514k.f65584k0) {
                            if (c5510g.f65560g) {
                                throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                            }
                            g gVarA = g.a.a();
                            p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
                            g gVarB = g.a.b(gVarA);
                            try {
                                long jB = c5510g.b();
                                if ((jB & 9223372034707292159L) == 9205357640488583168L) {
                                    jB = 0;
                                }
                                g.a.d(gVarA, gVarB, lVarE);
                                if (((((jB & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || U0.c.b(jB, 0L)) {
                                    e eVarA = c5510g.a();
                                    if (eVarA == null) {
                                        eVarA = null;
                                    } else {
                                        if (eVarA.f26559s) {
                                            eVarA = null;
                                        }
                                        if (eVarA != null) {
                                            long j14 = eVarA.f26561u;
                                            if (((int) (j14 >> 32)) <= 0 || ((int) (j14 & 4294967295L)) <= 0) {
                                                eVarA = null;
                                            }
                                        } else {
                                            eVarA = null;
                                        }
                                    }
                                    if (eVarA != null) {
                                        Y0.g.a(record, eVarA);
                                    }
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L));
                                    record.E1().f25374a.a(fIntBitsToFloat, fIntBitsToFloat2);
                                    try {
                                        e eVarA2 = c5510g.a();
                                        if (eVarA2 == null) {
                                            eVarA2 = null;
                                        } else {
                                            if (eVarA2.f26559s) {
                                                eVarA2 = null;
                                            }
                                            if (eVarA2 != null) {
                                                long j15 = eVarA2.f26561u;
                                                if (((int) (j15 >> 32)) <= 0 || ((int) (j15 & 4294967295L)) <= 0) {
                                                    eVarA2 = null;
                                                }
                                            } else {
                                                eVarA2 = null;
                                            }
                                        }
                                        if (eVarA2 != null) {
                                            Y0.g.a(record, eVarA2);
                                        }
                                        record.E1().f25374a.a(-fIntBitsToFloat, -fIntBitsToFloat2);
                                    } catch (Throwable th2) {
                                        record.E1().f25374a.a(-fIntBitsToFloat, -fIntBitsToFloat2);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                g.a.d(gVarA, gVarB, lVarE);
                                throw th3;
                            }
                        }
                    } else {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jE >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jE & 4294967295L));
                        record.E1().f25374a.a(fIntBitsToFloat3, fIntBitsToFloat4);
                        try {
                            for (C5510g c5510g2 : c5514k.f65584k0) {
                                if (c5510g2.f65560g) {
                                    throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                                }
                                g gVarA2 = g.a.a();
                                p308oi.l<Object, Unit> lVarE2 = gVarA2 != null ? gVarA2.e() : null;
                                g gVarB2 = g.a.b(gVarA2);
                                try {
                                    long jB2 = c5510g2.b();
                                    if ((jB2 & 9223372034707292159L) != 9205357640488583168L) {
                                        j13 = jB2;
                                    }
                                    g.a.d(gVarA2, gVarB2, lVarE2);
                                    if (((((j13 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != j13 || U0.c.b(j13, j13)) {
                                        e eVarA3 = c5510g2.a();
                                        if (eVarA3 == null) {
                                            eVarA3 = null;
                                        } else {
                                            if (eVarA3.f26559s) {
                                                eVarA3 = null;
                                            }
                                            if (eVarA3 != null) {
                                                long j16 = eVarA3.f26561u;
                                                if (((int) (j16 >> 32)) <= 0 || ((int) (j16 & 4294967295L)) <= 0) {
                                                    eVarA3 = null;
                                                }
                                            } else {
                                                eVarA3 = null;
                                            }
                                        }
                                        if (eVarA3 != null) {
                                            Y0.g.a(record, eVarA3);
                                        }
                                    } else {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j13 >> 32));
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j13 & 4294967295L));
                                        record.E1().f25374a.a(fIntBitsToFloat5, fIntBitsToFloat6);
                                        try {
                                            e eVarA4 = c5510g2.a();
                                            if (eVarA4 == null) {
                                                eVarA4 = null;
                                            } else {
                                                if (eVarA4.f26559s) {
                                                    eVarA4 = null;
                                                }
                                                if (eVarA4 != null) {
                                                    long j17 = eVarA4.f26561u;
                                                    if (((int) (j17 >> 32)) <= 0 || ((int) (j17 & 4294967295L)) <= 0) {
                                                        eVarA4 = null;
                                                    }
                                                } else {
                                                    eVarA4 = null;
                                                }
                                            }
                                            if (eVarA4 != null) {
                                                Y0.g.a(record, eVarA4);
                                            }
                                            record.E1().f25374a.a(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                        } catch (Throwable th4) {
                                            record.E1().f25374a.a(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                            throw th4;
                                        }
                                    }
                                    j13 = 0;
                                } catch (Throwable th5) {
                                    g.a.d(gVarA2, gVarB2, lVarE2);
                                    throw th5;
                                }
                            }
                            record.E1().f25374a.a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        } catch (Throwable th6) {
                            record.E1().f25374a.a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                            throw th6;
                        }
                    }
                    C1151a.i(bVarE1, jD2);
                    return Unit.f62964a;
                } catch (Throwable th7) {
                    C1151a.i(bVarE1, jD2);
                    throw th7;
                }
            }
        });
        return eVarC;
    }

    public static final void b(X0.e drawScaledContent, long j10, long j11, boolean z10, p308oi.l<? super X0.e, Unit> lVar) {
        l.g(drawScaledContent, "$this$drawScaledContent");
        float fMax = Math.max(Float.intBitsToFloat((int) (drawScaledContent.c() >> 32)) / Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (drawScaledContent.c() & 4294967295L)) / Float.intBitsToFloat((int) (j11 & 4294967295L)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScaledContent.c() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScaledContent.c() & 4294967295L));
        a.b bVarE1 = drawScaledContent.E1();
        long jD = bVarE1.d();
        bVarE1.a().save();
        try {
            b bVar = bVarE1.f25374a;
            if (z10) {
                bVar.g(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
            }
            if ((((9187343241974906880L ^ (j10 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0 || U0.c.b(j10, 0L)) {
                a.b bVarE2 = drawScaledContent.E1();
                long jD2 = bVarE2.d();
                bVarE2.a().save();
                try {
                    bVarE2.f25374a.b(fMax, fMax, 0L);
                    lVar.invoke(drawScaledContent);
                    bVarE2.a().g();
                    bVarE2.h(jD2);
                } catch (Throwable th2) {
                    bVarE2.a().g();
                    bVarE2.h(jD2);
                    throw th2;
                }
            } else {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                drawScaledContent.E1().f25374a.a(fIntBitsToFloat3, fIntBitsToFloat4);
                try {
                    a.b bVarE3 = drawScaledContent.E1();
                    long jD3 = bVarE3.d();
                    bVarE3.a().save();
                    try {
                        bVarE3.f25374a.b(fMax, fMax, 0L);
                        lVar.invoke(drawScaledContent);
                        bVarE3.a().g();
                        bVarE3.h(jD3);
                        drawScaledContent.E1().f25374a.a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    } catch (Throwable th3) {
                        bVarE3.a().g();
                        bVarE3.h(jD3);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    drawScaledContent.E1().f25374a.a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    throw th4;
                }
            }
            C1151a.i(bVarE1, jD);
        } catch (Throwable th5) {
            C1151a.i(bVarE1, jD);
            throw th5;
        }
    }

    public static final void c(final X0.e drawScrim, final z tint, InterfaceC5565h node, final long j10, long j11, final AbstractC2555v abstractC2555v) {
        l.g(drawScrim, "$this$drawScrim");
        l.g(tint, "tint");
        l.g(node, "node");
        AbstractC2555v abstractC2555v2 = tint.f65623c;
        if (abstractC2555v2 != null) {
            if (abstractC2555v != null) {
                p133g1.c.m(node, new p308oi.l() { // from class: mh.b
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e layer = (e) obj;
                        l.g(layer, "layer");
                        h hVar = layer.f26542a;
                        if (hVar.f26588y != 1) {
                            hVar.f26588y = 1;
                            hVar.f();
                        }
                        X0.e eVar = drawScrim;
                        eVar.h1(m.b(eVar.c()), layer, new C3295k0(tint, 3, abstractC2555v));
                        long j12 = j10;
                        if ((((9187343241974906880L ^ (j12 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0 || U0.c.b(j12, 0L)) {
                            Y0.g.a(eVar, layer);
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
                            eVar.E1().f25374a.a(fIntBitsToFloat, fIntBitsToFloat2);
                            try {
                                Y0.g.a(eVar, layer);
                            } finally {
                                eVar.E1().f25374a.a(-fIntBitsToFloat, -fIntBitsToFloat2);
                            }
                        }
                        return Unit.f62964a;
                    }
                });
                return;
            } else {
                X0.e.J1(drawScrim, abstractC2555v2, j10, drawScrim.c(), 0.0f, null, null, tint.f65622b, 56);
                return;
            }
        }
        if (abstractC2555v != null) {
            X0.e.J1(drawScrim, abstractC2555v, j10, drawScrim.c(), 0.0f, null, new r(tint.f65621a, 5), 0, 88);
        } else {
            X0.e.u1(drawScrim, tint.f65621a, 0L, j11, 0.0f, tint.f65622b, 58);
        }
    }
}
