package T0;

import p291o1.AbstractC5575m;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20706a;

        static {
            int[] iArr = new int[H.values().length];
            try {
                iArr[H.ActiveParent.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[H.Active.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[H.Captured.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[H.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20706a = iArr;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r0 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r4 <= r13) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r15 >= r12) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r14 <= r11) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r22 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r22 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r22 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r0 - r20.f21747c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r22 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r20.f21745a - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r22 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r15 - r20.f21748d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r22 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r20.f21746b - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r22 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r0 = r0 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r22 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r0 = r2 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r22 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r0 = r15 - r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r22 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r0 = r12 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r0 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r0 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0095, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x009b, code lost:
    
        throw new java.lang.IllegalStateException("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009c, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(U0.d r19, U0.d r20, U0.d r21, int r22) {
        /*
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            boolean r4 = b(r3, r2, r0)
            r5 = 0
            if (r4 != 0) goto La3
            boolean r4 = b(r3, r1, r0)
            if (r4 != 0) goto L17
            goto La3
        L17:
            java.lang.String r6 = "This function should only be used for 2-D focus search"
            r7 = 6
            r8 = 5
            r9 = 4
            r10 = 3
            float r11 = r2.f21746b
            float r12 = r2.f21748d
            float r13 = r2.f21745a
            float r2 = r2.f21747c
            float r14 = r0.f21748d
            float r15 = r0.f21746b
            r16 = 1
            float r4 = r0.f21747c
            float r0 = r0.f21745a
            if (r3 != r10) goto L36
            int r17 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r17 < 0) goto L9c
            goto L4a
        L36:
            if (r3 != r9) goto L3d
            int r17 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r17 > 0) goto L9c
            goto L4a
        L3d:
            if (r3 != r8) goto L44
            int r17 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r17 < 0) goto L9c
            goto L4a
        L44:
            if (r3 != r7) goto L9d
            int r17 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r17 > 0) goto L9c
        L4a:
            if (r3 != r10) goto L4d
            goto L4f
        L4d:
            if (r3 != r9) goto L50
        L4f:
            return r16
        L50:
            if (r3 != r10) goto L57
            float r1 = r1.f21747c
            float r1 = r0 - r1
            goto L69
        L57:
            if (r3 != r9) goto L5d
            float r1 = r1.f21745a
            float r1 = r1 - r4
            goto L69
        L5d:
            if (r3 != r8) goto L64
            float r1 = r1.f21748d
            float r1 = r15 - r1
            goto L69
        L64:
            if (r3 != r7) goto L96
            float r1 = r1.f21746b
            float r1 = r1 - r14
        L69:
            r17 = 0
            int r18 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r18 >= 0) goto L71
            r1 = r17
        L71:
            if (r3 != r10) goto L75
            float r0 = r0 - r13
            goto L83
        L75:
            if (r3 != r9) goto L7a
            float r0 = r2 - r4
            goto L83
        L7a:
            if (r3 != r8) goto L7f
            float r0 = r15 - r11
            goto L83
        L7f:
            if (r3 != r7) goto L90
            float r0 = r12 - r14
        L83:
            r2 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r3 >= 0) goto L8a
            r0 = r2
        L8a:
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r16
        L8f:
            return r5
        L90:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        L9c:
            return r16
        L9d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r6)
            throw r0
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.Q.a(U0.d, U0.d, U0.d, int):boolean");
    }

    public static final boolean b(int i10, U0.d dVar, U0.d dVar2) {
        if (i10 == 3 || i10 == 4) {
            return dVar.f21748d > dVar2.f21746b && dVar.f21746b < dVar2.f21748d;
        }
        if (i10 == 5 || i10 == 6) {
            return dVar.f21747c > dVar2.f21745a && dVar.f21745a < dVar2.f21747c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final void c(J j10, B0.c cVar) {
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitChildren called on an unattached node");
        }
        B0.c cVar2 = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar3 = j10.f14367a;
        O0.i.c cVar4 = cVar3.f14372f;
        if (cVar4 == null) {
            C5571k.a(cVar2, cVar3);
        } else {
            cVar2.e(cVar4);
        }
        while (true) {
            int i10 = cVar2.f757c;
            if (i10 == 0) {
                return;
            }
            O0.i.c cVarB = (O0.i.c) cVar2.t(i10 - 1);
            if ((cVarB.f14370d & 1024) == 0) {
                C5571k.a(cVar2, cVarB);
            } else {
                while (cVarB != null) {
                    if ((cVarB.f14369c & 1024) != 0) {
                        B0.c cVar5 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                J j11 = (J) cVarB;
                                if (j11.f14366H && !C5571k.g(j11).f66507t0) {
                                    if (j11.t2().f20746a) {
                                        cVar.e(j11);
                                    } else {
                                        c(j11, cVar);
                                    }
                                }
                            } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i11 = 0;
                                for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                    if ((cVar6.f14369c & 1024) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarB = cVar6;
                                        } else {
                                            if (cVar5 == null) {
                                                cVar5 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar5.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar5.e(cVar6);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar5);
                        }
                        break;
                    }
                    cVarB = cVarB.f14372f;
                }
            }
        }
    }

    public static final J d(B0.c<J> cVar, U0.d dVar, int i10) {
        U0.d dVarJ;
        if (i10 == 3) {
            dVarJ = dVar.j((dVar.f21747c - dVar.f21745a) + 1, 0.0f);
        } else if (i10 == 4) {
            dVarJ = dVar.j(-((dVar.f21747c - dVar.f21745a) + 1), 0.0f);
        } else if (i10 == 5) {
            dVarJ = dVar.j(0.0f, (dVar.f21748d - dVar.f21746b) + 1);
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            dVarJ = dVar.j(0.0f, -((dVar.f21748d - dVar.f21746b) + 1));
        }
        J[] jArr = cVar.f755a;
        int i11 = cVar.f757c;
        J j10 = null;
        for (int i12 = 0; i12 < i11; i12++) {
            J j11 = jArr[i12];
            if (L.d(j11)) {
                U0.d dVarB = L.b(j11);
                if (g(dVarB, dVarJ, dVar, i10)) {
                    j10 = j11;
                    dVarJ = dVarB;
                }
            }
        }
        return j10;
    }

    public static final boolean e(J j10, int i10, p308oi.l<? super J, Boolean> lVar) {
        U0.d dVar;
        B0.c cVar = new B0.c(0, new J[16]);
        c(j10, cVar);
        int i11 = cVar.f757c;
        if (i11 <= 1) {
            J j11 = (J) (i11 == 0 ? null : cVar.f755a[0]);
            if (j11 != null) {
                return lVar.invoke(j11).booleanValue();
            }
        } else {
            if (i10 == 7) {
                i10 = 4;
            }
            if (i10 == 4 || i10 == 6) {
                U0.d dVarB = L.b(j10);
                float f10 = dVarB.f21745a;
                float f11 = dVarB.f21746b;
                dVar = new U0.d(f10, f11, f10, f11);
            } else {
                if (i10 != 3 && i10 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                U0.d dVarB2 = L.b(j10);
                float f12 = dVarB2.f21747c;
                float f13 = dVarB2.f21748d;
                dVar = new U0.d(f12, f13, f12, f13);
            }
            J jD = d(cVar, dVar, i10);
            if (jD != null) {
                return lVar.invoke(jD).booleanValue();
            }
        }
        return false;
    }

    public static final boolean f(int i10, C2350s.b bVar, J j10, U0.d dVar) {
        if (j(i10, bVar, j10, dVar)) {
            return true;
        }
        Boolean bool = (Boolean) C2333a.a(j10, i10, new S(C5571k.h(j10).getFocusOwner().f(), j10, dVar, i10, bVar));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(U0.d dVar, U0.d dVar2, U0.d dVar3, int i10) {
        if (!h(i10, dVar, dVar3)) {
            return false;
        }
        if (h(i10, dVar2, dVar3) && !a(dVar3, dVar, dVar2, i10)) {
            return !a(dVar3, dVar2, dVar, i10) && i(i10, dVar3, dVar) < i(i10, dVar3, dVar2);
        }
        return true;
    }

    public static final boolean h(int i10, U0.d dVar, U0.d dVar2) {
        if (i10 == 3) {
            float f10 = dVar2.f21747c;
            float f11 = dVar.f21747c;
            float f12 = dVar2.f21745a;
            return (f10 > f11 || f12 >= f11) && f12 > dVar.f21745a;
        }
        if (i10 == 4) {
            float f13 = dVar2.f21745a;
            float f14 = dVar.f21745a;
            float f15 = dVar2.f21747c;
            return (f13 < f14 || f15 <= f14) && f15 < dVar.f21747c;
        }
        if (i10 == 5) {
            float f16 = dVar2.f21748d;
            float f17 = dVar.f21748d;
            float f18 = dVar2.f21746b;
            return (f16 > f17 || f18 >= f17) && f18 > dVar.f21746b;
        }
        if (i10 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f19 = dVar2.f21746b;
        float f20 = dVar.f21746b;
        float f21 = dVar2.f21748d;
        return (f19 < f20 || f21 <= f20) && f21 < dVar.f21748d;
    }

    public static final long i(int i10, U0.d dVar, U0.d dVar2) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        if (i10 == 3) {
            f10 = dVar.f21745a;
            f11 = dVar2.f21747c;
        } else if (i10 == 4) {
            f10 = dVar2.f21745a;
            f11 = dVar.f21747c;
        } else if (i10 == 5) {
            f10 = dVar.f21746b;
            f11 = dVar2.f21748d;
        } else {
            if (i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f10 = dVar2.f21746b;
            f11 = dVar.f21748d;
        }
        float f16 = f10 - f11;
        if (f16 < 0.0f) {
            f16 = 0.0f;
        }
        long j10 = (long) f16;
        if (i10 == 3 || i10 == 4) {
            float f17 = dVar.f21748d;
            float f18 = dVar.f21746b;
            f12 = 2;
            f13 = ((f17 - f18) / f12) + f18;
            f14 = dVar2.f21748d;
            f15 = dVar2.f21746b;
        } else {
            if (i10 != 5 && i10 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f19 = dVar.f21747c;
            float f20 = dVar.f21745a;
            f12 = 2;
            f13 = ((f19 - f20) / f12) + f20;
            f14 = dVar2.f21747c;
            f15 = dVar2.f21745a;
        }
        long j11 = (long) (f13 - (((f14 - f15) / f12) + f15));
        return (j11 * j11) + (((long) 13) * j10 * j10);
    }

    public static final boolean j(int i10, C2350s.b bVar, J j10, U0.d dVar) {
        J jD;
        B0.c cVar = new B0.c(0, new J[16]);
        if (!j10.f14367a.f14366H) {
            p234l1.a.b("visitChildren called on an unattached node");
        }
        B0.c cVar2 = new B0.c(0, new O0.i.c[16]);
        O0.i.c cVar3 = j10.f14367a;
        O0.i.c cVar4 = cVar3.f14372f;
        if (cVar4 == null) {
            C5571k.a(cVar2, cVar3);
        } else {
            cVar2.e(cVar4);
        }
        while (true) {
            int i11 = cVar2.f757c;
            if (i11 == 0) {
                break;
            }
            O0.i.c cVarB = (O0.i.c) cVar2.t(i11 - 1);
            if ((cVarB.f14370d & 1024) == 0) {
                C5571k.a(cVar2, cVarB);
            } else {
                while (cVarB != null) {
                    if ((cVarB.f14369c & 1024) != 0) {
                        B0.c cVar5 = null;
                        while (cVarB != null) {
                            if (cVarB instanceof J) {
                                J j11 = (J) cVarB;
                                if (j11.f14366H) {
                                    cVar.e(j11);
                                }
                            } else if ((cVarB.f14369c & 1024) != 0 && (cVarB instanceof AbstractC5575m)) {
                                int i12 = 0;
                                for (O0.i.c cVar6 = ((AbstractC5575m) cVarB).f66782M; cVar6 != null; cVar6 = cVar6.f14372f) {
                                    if ((cVar6.f14369c & 1024) != 0) {
                                        i12++;
                                        if (i12 == 1) {
                                            cVarB = cVar6;
                                        } else {
                                            if (cVar5 == null) {
                                                cVar5 = new B0.c(0, new O0.i.c[16]);
                                            }
                                            if (cVarB != null) {
                                                cVar5.e(cVarB);
                                                cVarB = null;
                                            }
                                            cVar5.e(cVar6);
                                        }
                                    }
                                }
                                if (i12 == 1) {
                                }
                            }
                            cVarB = C5571k.b(cVar5);
                        }
                        break;
                    }
                    cVarB = cVarB.f14372f;
                }
            }
        }
        while (cVar.f757c != 0 && (jD = d(cVar, dVar, i10)) != null) {
            if (jD.t2().f20746a) {
                return ((Boolean) bVar.invoke(jD)).booleanValue();
            }
            if (f(i10, bVar, jD, dVar)) {
                return true;
            }
            cVar.s(jD);
        }
        return false;
    }

    public static final Boolean k(int i10, C2350s.b bVar, J j10, U0.d dVar) {
        H H9 = j10.H();
        int[] iArr = a.f20706a;
        int i11 = iArr[H9.ordinal()];
        if (i11 != 1) {
            if (i11 == 2 || i11 == 3) {
                return Boolean.valueOf(e(j10, i10, bVar));
            }
            if (i11 != 4) {
                throw new p020ai.n();
            }
            if (j10.t2().f20746a) {
                return (Boolean) bVar.invoke(j10);
            }
            return dVar == null ? Boolean.valueOf(e(j10, i10, bVar)) : Boolean.valueOf(j(i10, bVar, j10, dVar));
        }
        J jC = L.c(j10);
        if (jC == null) {
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        int i12 = iArr[jC.H().ordinal()];
        if (i12 != 1) {
            if (i12 == 2 || i12 == 3) {
                if (dVar == null) {
                    dVar = L.b(jC);
                }
                return Boolean.valueOf(f(i10, bVar, j10, dVar));
            }
            if (i12 != 4) {
                throw new p020ai.n();
            }
            throw new IllegalStateException("ActiveParent must have a focusedChild");
        }
        Boolean boolK = k(i10, bVar, jC, dVar);
        if (!kotlin.jvm.internal.l.c(boolK, Boolean.FALSE)) {
            return boolK;
        }
        if (dVar == null) {
            if (jC.H() != H.ActiveParent) {
                throw new IllegalStateException("Searching for active node in inactive hierarchy");
            }
            J jA = L.a(jC);
            if (jA == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            dVar = L.b(jA);
        }
        return Boolean.valueOf(f(i10, bVar, j10, dVar));
    }
}
