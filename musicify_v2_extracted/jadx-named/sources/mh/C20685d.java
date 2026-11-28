package mh;

import com.apple.android.music.collection.mediaapi.fragment.C10996k0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p253M0.AbstractC3574g;
import p295O1.C4299m;
import p419U0.C6543c;
import p419U0.C6546f;
import p438V0.AbstractC7014v;
import p438V0.C7010r;
import p438V0.InterfaceC6963I;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.C7883h;
import p649g1.C18623c;
import p786o1.C21004i;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;

/* JADX INFO: renamed from: mh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20685d {
    /* JADX INFO: renamed from: a */
    public static final C7880e m27233a(InterfaceC7566c interfaceC7566c, final C20692k node, final float f10, long j10, final long j11) {
        C19981l.m26525g(node, "node");
        long jM6493a = C4299m.m6493a(C6546f.m8837f(j10, f10));
        if (((int) (jM6493a >> 32)) <= 0 || ((int) (4294967295L & jM6493a)) <= 0) {
            return null;
        }
        C7880e c7880eMo8266c = ((InterfaceC6963I) C21004i.m27763a(node, C21471o0.f69650g)).mo8266c();
        interfaceC7566c.mo10051h1(jM6493a, c7880eMo8266c, new InterfaceC21233l() { // from class: mh.c
            /* JADX WARN: Code duplicated, block: B:111:0x0209  */
            /* JADX WARN: Code duplicated, block: B:131:0x0247  */
            /* JADX WARN: Code duplicated, block: B:46:0x0117  */
            /* JADX WARN: Code duplicated, block: B:66:0x0154  */
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                float f11 = f10;
                long j12 = j11;
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C20692k c20692k = node;
                long jM27258d = C20694m.m27258d(c20692k);
                if (jM27258d != 16) {
                    InterfaceC7568e.m10047u1(record, jM27258d, 0L, 0L, 0.0f, 0, 126);
                }
                C7564a.b bVarMo10004E1 = record.mo10004E1();
                long jM10022d = bVarMo10004E1.m10022d();
                bVarMo10004E1.m10019a().save();
                try {
                    long j13 = 0;
                    bVarMo10004E1.f25717a.mo10028b(f11, f11, 0L);
                    long jM8815e = C6543c.m8815e(j12, c20692k.f67226W);
                    if (((((jM8815e & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || C6543c.m8812b(jM8815e, 0L)) {
                        for (C20688g c20688g : c20692k.f67240k0) {
                            if (c20688g.f67216g) {
                                throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                            }
                            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
                            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
                            try {
                                long jM27238b = c20688g.m27238b();
                                if ((jM27238b & 9223372034707292159L) == 9205357640488583168L) {
                                    jM27238b = 0;
                                }
                                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                                if (((((jM27238b & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || C6543c.m8812b(jM27238b, 0L)) {
                                    C7880e c7880eM27237a = c20688g.m27237a();
                                    if (c7880eM27237a == null) {
                                        c7880eM27237a = null;
                                    } else {
                                        if (c7880eM27237a.f26914s) {
                                            c7880eM27237a = null;
                                        }
                                        if (c7880eM27237a != null) {
                                            long j14 = c7880eM27237a.f26916u;
                                            if (((int) (j14 >> 32)) <= 0 || ((int) (j14 & 4294967295L)) <= 0) {
                                                c7880eM27237a = null;
                                            }
                                        } else {
                                            c7880eM27237a = null;
                                        }
                                    }
                                    if (c7880eM27237a != null) {
                                        C7882g.m10332a(record, c7880eM27237a);
                                    }
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM27238b >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM27238b & 4294967295L));
                                    record.mo10004E1().f25717a.mo10027a(fIntBitsToFloat, fIntBitsToFloat2);
                                    try {
                                        C7880e c7880eM27237a2 = c20688g.m27237a();
                                        if (c7880eM27237a2 == null) {
                                            c7880eM27237a2 = null;
                                        } else {
                                            if (c7880eM27237a2.f26914s) {
                                                c7880eM27237a2 = null;
                                            }
                                            if (c7880eM27237a2 != null) {
                                                long j15 = c7880eM27237a2.f26916u;
                                                if (((int) (j15 >> 32)) <= 0 || ((int) (j15 & 4294967295L)) <= 0) {
                                                    c7880eM27237a2 = null;
                                                }
                                            } else {
                                                c7880eM27237a2 = null;
                                            }
                                        }
                                        if (c7880eM27237a2 != null) {
                                            C7882g.m10332a(record, c7880eM27237a2);
                                        }
                                        record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat, -fIntBitsToFloat2);
                                    } catch (Throwable th2) {
                                        record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat, -fIntBitsToFloat2);
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                                throw th3;
                            }
                        }
                    } else {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM8815e >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM8815e & 4294967295L));
                        record.mo10004E1().f25717a.mo10027a(fIntBitsToFloat3, fIntBitsToFloat4);
                        try {
                            for (C20688g c20688g2 : c20692k.f67240k0) {
                                if (c20688g2.f67216g) {
                                    throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                                }
                                AbstractC3574g abstractC3574gM5511a2 = AbstractC3574g.a.m5511a();
                                InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e2 = abstractC3574gM5511a2 != null ? abstractC3574gM5511a2.mo5485e() : null;
                                AbstractC3574g abstractC3574gM5512b2 = AbstractC3574g.a.m5512b(abstractC3574gM5511a2);
                                try {
                                    long jM27238b2 = c20688g2.m27238b();
                                    if ((jM27238b2 & 9223372034707292159L) != 9205357640488583168L) {
                                        j13 = jM27238b2;
                                    }
                                    AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                                    if (((((j13 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != j13 || C6543c.m8812b(j13, j13)) {
                                        C7880e c7880eM27237a3 = c20688g2.m27237a();
                                        if (c7880eM27237a3 == null) {
                                            c7880eM27237a3 = null;
                                        } else {
                                            if (c7880eM27237a3.f26914s) {
                                                c7880eM27237a3 = null;
                                            }
                                            if (c7880eM27237a3 != null) {
                                                long j16 = c7880eM27237a3.f26916u;
                                                if (((int) (j16 >> 32)) <= 0 || ((int) (j16 & 4294967295L)) <= 0) {
                                                    c7880eM27237a3 = null;
                                                }
                                            } else {
                                                c7880eM27237a3 = null;
                                            }
                                        }
                                        if (c7880eM27237a3 != null) {
                                            C7882g.m10332a(record, c7880eM27237a3);
                                        }
                                    } else {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j13 >> 32));
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j13 & 4294967295L));
                                        record.mo10004E1().f25717a.mo10027a(fIntBitsToFloat5, fIntBitsToFloat6);
                                        try {
                                            C7880e c7880eM27237a4 = c20688g2.m27237a();
                                            if (c7880eM27237a4 == null) {
                                                c7880eM27237a4 = null;
                                            } else {
                                                if (c7880eM27237a4.f26914s) {
                                                    c7880eM27237a4 = null;
                                                }
                                                if (c7880eM27237a4 != null) {
                                                    long j17 = c7880eM27237a4.f26916u;
                                                    if (((int) (j17 >> 32)) <= 0 || ((int) (j17 & 4294967295L)) <= 0) {
                                                        c7880eM27237a4 = null;
                                                    }
                                                } else {
                                                    c7880eM27237a4 = null;
                                                }
                                            }
                                            if (c7880eM27237a4 != null) {
                                                C7882g.m10332a(record, c7880eM27237a4);
                                            }
                                            record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                        } catch (Throwable th4) {
                                            record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                            throw th4;
                                        }
                                    }
                                    j13 = 0;
                                } catch (Throwable th5) {
                                    AbstractC3574g.a.m5514d(abstractC3574gM5511a2, abstractC3574gM5512b2, interfaceC21233lMo5485e2);
                                    throw th5;
                                }
                            }
                            record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        } catch (Throwable th6) {
                            record.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                            throw th6;
                        }
                    }
                    C1787a.m3023i(bVarMo10004E1, jM10022d);
                    return Unit.f64582a;
                } catch (Throwable th7) {
                    C1787a.m3023i(bVarMo10004E1, jM10022d);
                    throw th7;
                }
            }
        });
        return c7880eMo8266c;
    }

    /* JADX INFO: renamed from: b */
    public static final void m27234b(InterfaceC7568e drawScaledContent, long j10, long j11, boolean z10, InterfaceC21233l<? super InterfaceC7568e, Unit> interfaceC21233l) {
        C19981l.m26525g(drawScaledContent, "$this$drawScaledContent");
        float fMax = Math.max(Float.intBitsToFloat((int) (drawScaledContent.mo10050c() >> 32)) / Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (drawScaledContent.mo10050c() & 4294967295L)) / Float.intBitsToFloat((int) (j11 & 4294967295L)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScaledContent.mo10050c() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScaledContent.mo10050c() & 4294967295L));
        C7564a.b bVarMo10004E1 = drawScaledContent.mo10004E1();
        long jM10022d = bVarMo10004E1.m10022d();
        bVarMo10004E1.m10019a().save();
        try {
            C7565b c7565b = bVarMo10004E1.f25717a;
            if (z10) {
                c7565b.m10032g(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
            }
            if ((((9187343241974906880L ^ (j10 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0 || C6543c.m8812b(j10, 0L)) {
                C7564a.b bVarMo10004E2 = drawScaledContent.mo10004E1();
                long jM10022d2 = bVarMo10004E2.m10022d();
                bVarMo10004E2.m10019a().save();
                try {
                    bVarMo10004E2.f25717a.mo10028b(fMax, fMax, 0L);
                    interfaceC21233l.invoke(drawScaledContent);
                    bVarMo10004E2.m10019a().mo9412g();
                    bVarMo10004E2.m10026h(jM10022d2);
                } catch (Throwable th2) {
                    bVarMo10004E2.m10019a().mo9412g();
                    bVarMo10004E2.m10026h(jM10022d2);
                    throw th2;
                }
            } else {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j10 >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                drawScaledContent.mo10004E1().f25717a.mo10027a(fIntBitsToFloat3, fIntBitsToFloat4);
                try {
                    C7564a.b bVarMo10004E3 = drawScaledContent.mo10004E1();
                    long jM10022d3 = bVarMo10004E3.m10022d();
                    bVarMo10004E3.m10019a().save();
                    try {
                        bVarMo10004E3.f25717a.mo10028b(fMax, fMax, 0L);
                        interfaceC21233l.invoke(drawScaledContent);
                        bVarMo10004E3.m10019a().mo9412g();
                        bVarMo10004E3.m10026h(jM10022d3);
                        drawScaledContent.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    } catch (Throwable th3) {
                        bVarMo10004E3.m10019a().mo9412g();
                        bVarMo10004E3.m10026h(jM10022d3);
                        throw th3;
                    }
                } catch (Throwable th4) {
                    drawScaledContent.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat3, -fIntBitsToFloat4);
                    throw th4;
                }
            }
            C1787a.m3023i(bVarMo10004E1, jM10022d);
        } catch (Throwable th5) {
            C1787a.m3023i(bVarMo10004E1, jM10022d);
            throw th5;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m27235c(final InterfaceC7568e drawScrim, final C20707z tint, InterfaceC21002h node, final long j10, long j11, final AbstractC7014v abstractC7014v) {
        C19981l.m26525g(drawScrim, "$this$drawScrim");
        C19981l.m26525g(tint, "tint");
        C19981l.m26525g(node, "node");
        AbstractC7014v abstractC7014v2 = tint.f67279c;
        if (abstractC7014v2 != null) {
            if (abstractC7014v != null) {
                C18623c.m24758m(node, new InterfaceC21233l() { // from class: mh.b
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C7880e layer = (C7880e) obj;
                        C19981l.m26525g(layer, "layer");
                        C7883h c7883h = layer.f26896a;
                        if (c7883h.f26946y != 1) {
                            c7883h.f26946y = 1;
                            c7883h.m10339f();
                        }
                        InterfaceC7568e interfaceC7568e = drawScrim;
                        interfaceC7568e.mo10051h1(C4299m.m6494b(interfaceC7568e.mo10050c()), layer, new C10996k0(tint, 3, abstractC7014v));
                        long j12 = j10;
                        if ((((9187343241974906880L ^ (j12 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0 || C6543c.m8812b(j12, 0L)) {
                            C7882g.m10332a(interfaceC7568e, layer);
                        } else {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (j12 >> 32));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j12 & 4294967295L));
                            interfaceC7568e.mo10004E1().f25717a.mo10027a(fIntBitsToFloat, fIntBitsToFloat2);
                            try {
                                C7882g.m10332a(interfaceC7568e, layer);
                            } finally {
                                interfaceC7568e.mo10004E1().f25717a.mo10027a(-fIntBitsToFloat, -fIntBitsToFloat2);
                            }
                        }
                        return Unit.f64582a;
                    }
                });
                return;
            } else {
                InterfaceC7568e.m10037J1(drawScrim, abstractC7014v2, j10, drawScrim.mo10050c(), 0.0f, null, null, tint.f67278b, 56);
                return;
            }
        }
        if (abstractC7014v != null) {
            InterfaceC7568e.m10037J1(drawScrim, abstractC7014v, j10, drawScrim.mo10050c(), 0.0f, null, new C7010r(tint.f67277a, 5), 0, 88);
        } else {
            InterfaceC7568e.m10047u1(drawScrim, tint.f67277a, 0L, j11, 0.0f, tint.f67278b, 58);
        }
    }
}
