package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p438V0.C7017y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23957N1;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6066i {
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m8408a(final C1852h c1852h, final InterfaceC21222a onClick, boolean z10, long j10, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        long j11;
        int i14;
        final boolean z12;
        long jM9469b;
        int i15;
        boolean z13;
        Object objMo31795A;
        final boolean z14;
        final long j12;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(699477404);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(c1852h) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    j11 = j10;
                    if (c25613qMo31819i.mo31816f(j11)) {
                        i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !c25613qMo31819i.mo31820j()) {
                    if (i16 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
                    } else {
                        jM9469b = j11;
                    }
                    InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                    c25613qMo31819i.mo31810P(295002225);
                    i15 = i12 & 896;
                    if (i15 == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z13 || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                                C19981l.m26525g(semantics, "$this$semantics");
                                if (!z12) {
                                    C24249H.m30461a(semantics);
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C23957N1.m30300b(onClick, C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                    z14 = z12;
                    j12 = jM9469b;
                } else {
                    c25613qMo31819i.mo31803I();
                    z14 = z11;
                    j12 = j11;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.f
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C1852h c1852h2 = c1852h;
                            long j13 = j12;
                            C6066i.m8408a(c1852h2, onClick, z14, j13, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 3072;
            j11 = j10;
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
                } else {
                    jM9469b = j11;
                }
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                c25613qMo31819i.mo31810P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C23957N1.m30300b(onClick, C24281v.m30493b(aVar2, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jM9469b;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
                } else {
                    jM9469b = j11;
                }
                InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
                c25613qMo31819i.mo31810P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C23957N1.m30300b(onClick, C24281v.m30493b(aVar3, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jM9469b;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.f
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        long j13 = j12;
                        C6066i.m8408a(c1852h2, onClick, z14, j13, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        z11 = z10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                j11 = j10;
                if (c25613qMo31819i.mo31816f(j11)) {
                    i14 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) == 1170) {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
                } else {
                    jM9469b = j11;
                }
                InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
                c25613qMo31819i.mo31810P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C23957N1.m30300b(onClick, C24281v.m30493b(aVar4, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jM9469b;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
                } else {
                    jM9469b = j11;
                }
                InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
                c25613qMo31819i.mo31810P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC24253L semantics = (InterfaceC24253L) obj;
                            C19981l.m26525g(semantics, "$this$semantics");
                            if (!z12) {
                                C24249H.m30461a(semantics);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C23957N1.m30300b(onClick, C24281v.m30493b(aVar5, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jM9469b;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.f
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        C1852h c1852h2 = c1852h;
                        long j13 = j12;
                        C6066i.m8408a(c1852h2, onClick, z14, j13, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        j11 = j10;
        if ((i12 & 1171) == 1170) {
            if (i16 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
            } else {
                jM9469b = j11;
            }
            InterfaceC4280i.a aVar6 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(295002225);
            i15 = i12 & 896;
            if (i15 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L semantics = (InterfaceC24253L) obj;
                        C19981l.m26525g(semantics, "$this$semantics");
                        if (!z12) {
                            C24249H.m30461a(semantics);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L semantics = (InterfaceC24253L) obj;
                        C19981l.m26525g(semantics, "$this$semantics");
                        if (!z12) {
                            C24249H.m30461a(semantics);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23957N1.m30300b(onClick, C24281v.m30493b(aVar6, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
            z14 = z12;
            j12 = jM9469b;
        } else {
            if (i16 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                jM9469b = C7017y.m9469b(C7017y.f23611h, 0.2f);
            } else {
                jM9469b = j11;
            }
            InterfaceC4280i.a aVar7 = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(295002225);
            i15 = i12 & 896;
            if (i15 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L semantics = (InterfaceC24253L) obj;
                        C19981l.m26525g(semantics, "$this$semantics");
                        if (!z12) {
                            C24249H.m30461a(semantics);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21233l() { // from class: Sb.e
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC24253L semantics = (InterfaceC24253L) obj;
                        C19981l.m26525g(semantics, "$this$semantics");
                        if (!z12) {
                            C24249H.m30461a(semantics);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23957N1.m30300b(onClick, C24281v.m30493b(aVar7, false, (InterfaceC21233l) objMo31795A), z12, null, null, C1853i.m3073c(-57779910, true, new C6059h(jM9469b, c1852h), c25613qMo31819i), c25613qMo31819i, ((i12 >> 3) & 14) | 1572864 | i15, 56);
            z14 = z12;
            j12 = jM9469b;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Sb.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    long j13 = j12;
                    C6066i.m8408a(c1852h2, onClick, z14, j13, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
