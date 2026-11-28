package Sb;

import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2208i {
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
    public static final void a(final H0.h hVar, final p308oi.a onClick, boolean z10, long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        long j11;
        int i14;
        final boolean z12;
        long jB;
        int i15;
        boolean z13;
        Object objA;
        final boolean z14;
        final long j12;
        p506z0.S0 s0A0;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(699477404);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(onClick) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    j11 = j10;
                    if (c6994qI.f(j11)) {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i14 = 1024;
                    }
                    i12 |= i14;
                }
                if ((i12 & 1171) == 1170 || !c6994qI.j()) {
                    if (i16 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        jB = C2558y.b(C2558y.f23310h, 0.2f);
                    } else {
                        jB = j11;
                    }
                    O0.i.a aVar = O0.i.a.f14365a;
                    c6994qI.P(295002225);
                    i15 = i12 & 896;
                    if (i15 == 256) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objA = c6994qI.A();
                    if (z13 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new p308oi.l() { // from class: Sb.e
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                p447w1.L semantics = (p447w1.L) obj;
                                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                                if (!z12) {
                                    p447w1.H.a(semantics);
                                }
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    p446w0.N1.b(onClick, p447w1.v.b(aVar, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                    z14 = z12;
                    j12 = jB;
                } else {
                    c6994qI.I();
                    z14 = z11;
                    j12 = j11;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Sb.f
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            H0.h hVar2 = hVar;
                            long j13 = j12;
                            C2208i.a(hVar2, onClick, z14, j13, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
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
                    jB = C2558y.b(C2558y.f23310h, 0.2f);
                } else {
                    jB = j11;
                }
                O0.i.a aVar2 = O0.i.a.f14365a;
                c6994qI.P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p446w0.N1.b(onClick, p447w1.v.b(aVar2, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jB;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jB = C2558y.b(C2558y.f23310h, 0.2f);
                } else {
                    jB = j11;
                }
                O0.i.a aVar3 = O0.i.a.f14365a;
                c6994qI.P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p446w0.N1.b(onClick, p447w1.v.b(aVar3, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jB;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.f
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        long j13 = j12;
                        C2208i.a(hVar2, onClick, z14, j13, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z11 = z10;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                j11 = j10;
                if (c6994qI.f(j11)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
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
                    jB = C2558y.b(C2558y.f23310h, 0.2f);
                } else {
                    jB = j11;
                }
                O0.i.a aVar4 = O0.i.a.f14365a;
                c6994qI.P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p446w0.N1.b(onClick, p447w1.v.b(aVar4, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jB;
            } else {
                if (i16 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    jB = C2558y.b(C2558y.f23310h, 0.2f);
                } else {
                    jB = j11;
                }
                O0.i.a aVar5 = O0.i.a.f14365a;
                c6994qI.P(295002225);
                i15 = i12 & 896;
                if (i15 == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13) {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    objA = new p308oi.l() { // from class: Sb.e
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            p447w1.L semantics = (p447w1.L) obj;
                            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                            if (!z12) {
                                p447w1.H.a(semantics);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                p446w0.N1.b(onClick, p447w1.v.b(aVar5, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
                z14 = z12;
                j12 = jB;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.f
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        long j13 = j12;
                        C2208i.a(hVar2, onClick, z14, j13, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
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
                jB = C2558y.b(C2558y.f23310h, 0.2f);
            } else {
                jB = j11;
            }
            O0.i.a aVar6 = O0.i.a.f14365a;
            c6994qI.P(295002225);
            i15 = i12 & 896;
            if (i15 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new p308oi.l() { // from class: Sb.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L semantics = (p447w1.L) obj;
                        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                        if (!z12) {
                            p447w1.H.a(semantics);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            } else {
                objA = new p308oi.l() { // from class: Sb.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L semantics = (p447w1.L) obj;
                        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                        if (!z12) {
                            p447w1.H.a(semantics);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p446w0.N1.b(onClick, p447w1.v.b(aVar6, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
            z14 = z12;
            j12 = jB;
        } else {
            if (i16 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                jB = C2558y.b(C2558y.f23310h, 0.2f);
            } else {
                jB = j11;
            }
            O0.i.a aVar7 = O0.i.a.f14365a;
            c6994qI.P(295002225);
            i15 = i12 & 896;
            if (i15 == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new p308oi.l() { // from class: Sb.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L semantics = (p447w1.L) obj;
                        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                        if (!z12) {
                            p447w1.H.a(semantics);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            } else {
                objA = new p308oi.l() { // from class: Sb.e
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        p447w1.L semantics = (p447w1.L) obj;
                        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                        if (!z12) {
                            p447w1.H.a(semantics);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p446w0.N1.b(onClick, p447w1.v.b(aVar7, false, (p308oi.l) objA), z12, null, null, H0.i.c(-57779910, true, new C2201h(jB, hVar), c6994qI), c6994qI, ((i12 >> 3) & 14) | 1572864 | i15, 56);
            z14 = z12;
            j12 = jB;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.f
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    long j13 = j12;
                    C2208i.a(hVar2, onClick, z14, j13, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
