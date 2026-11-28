package p446w0;

import Ck.J;
import H.C1151a;
import H1.n;
import I.C1251m;
import I.C1270w;
import I.D;
import I.O;
import I.V;
import I.X;
import K.f1;
import O0.i;
import O1.c;
import S.C2062f1;
import S.o1;
import V0.C2558y;
import X0.a;
import X0.e;
import X0.j;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.ui.modal.r;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p447w1.v;
import p466x0.C6730e;
import p486y0.B;
import p486y0.C6890j;
import p486y0.C6903x;
import p486y0.G;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: w0.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6522w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79914a = 240;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f79916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1270w f79917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C1270w f79918e;

    static {
        float f10 = C6903x.f84778a;
        f79915b = C6903x.f84778a;
        float f11 = C6890j.f84553a;
        f79916c = C6890j.f84553a;
        C1270w c1270w = B.f84180a;
        f79917d = B.f84180a;
        f79918e = B.f84182c;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0130  */
    /* JADX WARN: Code duplicated, block: B:102:0x0135  */
    /* JADX WARN: Code duplicated, block: B:105:0x022e  */
    /* JADX WARN: Code duplicated, block: B:106:0x0230  */
    /* JADX WARN: Code duplicated, block: B:109:0x0239  */
    /* JADX WARN: Code duplicated, block: B:110:0x023b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0243  */
    /* JADX WARN: Code duplicated, block: B:114:0x0245  */
    /* JADX WARN: Code duplicated, block: B:137:0x0295  */
    /* JADX WARN: Code duplicated, block: B:140:0x02be  */
    /* JADX WARN: Code duplicated, block: B:143:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00df  */
    /* JADX WARN: Code duplicated, block: B:86:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0120  */
    /* JADX WARN: Code duplicated, block: B:97:0x0128  */
    /* JADX WARN: Code duplicated, block: B:99:0x012b  */
    public static final void a(i iVar, long j10, float f10, long j11, int i10, float f11, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        i iVar2;
        int i13;
        long jE;
        float f12;
        long j12;
        int i14;
        int i15;
        float f13;
        int i16;
        boolean z10;
        final float f14;
        final long j13;
        C6994q c6994q;
        final long j14;
        final int i17;
        final float f15;
        final i iVar3;
        S0 s0A0;
        float f16;
        long j15;
        final float f17;
        final int i18;
        final j jVar;
        final O.a aVarA;
        final O.a aVarA2;
        final float f18;
        final O.a aVarA3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean zO;
        Object objA;
        final long j16;
        final long j17;
        C6994q c6994qI = interfaceC6988n.i(333154241);
        int i19 = i12 & 1;
        if (i19 != 0) {
            i13 = i11 | 6;
            iVar2 = iVar;
        } else if ((i11 & 6) == 0) {
            iVar2 = iVar;
            i13 = (c6994qI.O(iVar2) ? 4 : 2) | i11;
        } else {
            iVar2 = iVar;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if ((i12 & 2) == 0) {
                jE = j10;
                int i20 = c6994qI.f(jE) ? 32 : 16;
                i13 |= i20;
            } else {
                jE = j10;
            }
            i13 |= i20;
        } else {
            jE = j10;
        }
        int i21 = i12 & 4;
        if (i21 != 0) {
            i13 |= BR.showDescription;
            f12 = f10;
        } else if ((i11 & BR.showDescription) == 0) {
            f12 = f10;
            i13 |= c6994qI.d(f12) ? 256 : 128;
        } else {
            f12 = f10;
        }
        if ((i11 & 3072) == 0) {
            j12 = j11;
            i13 |= ((i12 & 8) == 0 && c6994qI.f(j12)) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            j12 = j11;
        }
        int i22 = i12 & 16;
        if (i22 == 0) {
            if ((i11 & 24576) == 0) {
                i14 = i10;
                i13 |= c6994qI.e(i14) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            i15 = i12 & 32;
            if (i15 != 0) {
                i13 |= 196608;
                f13 = f11;
            } else {
                f13 = f11;
                if ((i11 & 196608) == 0) {
                    if (c6994qI.d(f13)) {
                        i16 = 131072;
                    } else {
                        i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i16;
                }
            }
            if ((i13 & 74899) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i13 & 1, z10)) {
                c6994qI.z0();
                if ((i11 & 1) != 0 || c6994qI.g0()) {
                    if (i19 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    if ((i12 & 2) != 0) {
                        float f19 = C6460n3.f79424a;
                        jE = C6478q0.e(G.f84266a, c6994qI);
                        i13 &= -113;
                    }
                    if (i21 != 0) {
                        f16 = C6460n3.f79424a;
                    } else {
                        f16 = f12;
                    }
                    if ((i12 & 8) != 0) {
                        float f20 = C6460n3.f79424a;
                        j15 = C2558y.f23310h;
                        i13 &= -7169;
                    } else {
                        j15 = j12;
                    }
                    if (i22 != 0) {
                        i14 = C6460n3.f79427d;
                    }
                    if (i15 != 0) {
                        f17 = C6460n3.f79428e;
                    } else {
                        f17 = f13;
                    }
                } else {
                    c6994qI.I();
                    if ((i12 & 2) != 0) {
                        i13 &= -113;
                    }
                    if ((i12 & 8) != 0) {
                        i13 &= -7169;
                    }
                    f16 = f12;
                    f17 = f13;
                    j15 = j12;
                }
                i18 = i14;
                c6994qI.Z();
                jVar = new j(i18, 0, ((c) c6994qI.y(C5675o0.f67966h)).A1(f16), 0.0f, 26);
                O oC = V.c(null, c6994qI, 1);
                aVarA = V.a(oC, 0.0f, 1080.0f, C1251m.a(C1251m.f(6000, 0, D.f6597d, 2), null, 6), null, c6994qI, 4536, 8);
                aVarA2 = V.a(oC, 0.0f, 360.0f, C1251m.a(C1251m.b(new J(8)), null, 6), null, c6994qI, 4536, 8);
                X.b bVar = new X.b();
                bVar.f6689a = 6000;
                f18 = f16;
                bVar.b(3000, Float.valueOf(0.87f)).f500b = f79918e;
                bVar.b(6000, Float.valueOf(0.1f));
                Unit unit = Unit.f62964a;
                aVarA3 = V.a(oC, 0.1f, 0.87f, C1251m.a(new X(bVar), null, 6), null, c6994qI, 4536, 8);
                i iVarN = C2062f1.n(v.b(iVar2, true, new f1(0)), f79916c);
                boolean zO2 = c6994qI.O(aVarA3);
                if ((57344 & i13) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean z14 = z11 | zO2;
                if ((458752 & i13) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z15 = z14 | z12;
                if ((i13 & 896) == 256) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                zO = z15 | z13 | c6994qI.O(aVarA) | c6994qI.O(aVarA2) | ((((i13 & 7168) ^ 3072) <= 2048 && c6994qI.f(j15)) || (i13 & 3072) == 2048) | c6994qI.C(jVar) | ((((i13 & 112) ^ 48) <= 32 && c6994qI.f(jE)) || (i13 & 48) == 32);
                objA = c6994qI.A();
                if (!zO || objA == InterfaceC6988n.a.f86081a) {
                    j16 = j15;
                    j17 = jE;
                    objA = new l() { // from class: w0.o3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            long j18 = j16;
                            j jVar2 = jVar;
                            long j19 = j17;
                            e eVar = (e) obj;
                            float fFloatValue = ((Number) aVarA3.f6645d.getValue()).floatValue() * 360.0f;
                            int i23 = i18;
                            float f21 = f17;
                            if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                                f21 += f18;
                            }
                            float fR1 = (f21 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                            float fFloatValue2 = ((Number) aVarA2.f6645d.getValue()).floatValue() + ((Number) aVarA.f6645d.getValue()).floatValue();
                            long jT = eVar.t();
                            a.b bVarE1 = eVar.E1();
                            long jD = bVarE1.d();
                            bVarE1.a().save();
                            try {
                                bVarE1.f25374a.d(jT, fFloatValue2);
                                C6522w3.e(eVar, Math.min(fFloatValue, fR1) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2), j18, jVar2);
                                C6522w3.e(eVar, 0.0f, fFloatValue, j19, jVar2);
                                return Unit.f62964a;
                            } finally {
                                C1151a.i(bVarE1, jD);
                            }
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    j16 = j15;
                    j17 = jE;
                }
                n.c(iVarN, (l) objA, c6994qI, 0);
                c6994q = c6994qI;
                i17 = i18;
                f14 = f17;
                f15 = f18;
                j13 = j16;
                j14 = j17;
            } else {
                c6994qI.I();
                f14 = f13;
                j13 = j12;
                c6994q = c6994qI;
                j14 = jE;
                i17 = i14;
                f15 = f12;
            }
            iVar3 = iVar2;
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.r3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        float f21 = f14;
                        C6522w3.a(iVar3, j14, f15, j13, i17, f21, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 24576;
        i14 = i10;
        i15 = i12 & 32;
        if (i15 != 0) {
            i13 |= 196608;
            f13 = f11;
        } else {
            f13 = f11;
            if ((i11 & 196608) == 0) {
                if (c6994qI.d(f13)) {
                    i16 = 131072;
                } else {
                    i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i16;
            }
        }
        if ((i13 & 74899) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i13 & 1, z10)) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    iVar2 = i.a.f14365a;
                }
                if ((i12 & 2) != 0) {
                    float f110 = C6460n3.f79424a;
                    jE = C6478q0.e(G.f84266a, c6994qI);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    f16 = C6460n3.f79424a;
                } else {
                    f16 = f12;
                }
                if ((i12 & 8) != 0) {
                    float f21 = C6460n3.f79424a;
                    j15 = C2558y.f23310h;
                    i13 &= -7169;
                } else {
                    j15 = j12;
                }
                if (i22 != 0) {
                    i14 = C6460n3.f79427d;
                }
                if (i15 != 0) {
                    f17 = C6460n3.f79428e;
                } else {
                    f17 = f13;
                }
            } else {
                if (i19 != 0) {
                    iVar2 = i.a.f14365a;
                }
                if ((i12 & 2) != 0) {
                    float f111 = C6460n3.f79424a;
                    jE = C6478q0.e(G.f84266a, c6994qI);
                    i13 &= -113;
                }
                if (i21 != 0) {
                    f16 = C6460n3.f79424a;
                } else {
                    f16 = f12;
                }
                if ((i12 & 8) != 0) {
                    float f22 = C6460n3.f79424a;
                    j15 = C2558y.f23310h;
                    i13 &= -7169;
                } else {
                    j15 = j12;
                }
                if (i22 != 0) {
                    i14 = C6460n3.f79427d;
                }
                if (i15 != 0) {
                    f17 = C6460n3.f79428e;
                } else {
                    f17 = f13;
                }
            }
            i18 = i14;
            c6994qI.Z();
            jVar = new j(i18, 0, ((c) c6994qI.y(C5675o0.f67966h)).A1(f16), 0.0f, 26);
            O oC2 = V.c(null, c6994qI, 1);
            aVarA = V.a(oC2, 0.0f, 1080.0f, C1251m.a(C1251m.f(6000, 0, D.f6597d, 2), null, 6), null, c6994qI, 4536, 8);
            aVarA2 = V.a(oC2, 0.0f, 360.0f, C1251m.a(C1251m.b(new J(8)), null, 6), null, c6994qI, 4536, 8);
            X.b bVar2 = new X.b();
            bVar2.f6689a = 6000;
            f18 = f16;
            bVar2.b(3000, Float.valueOf(0.87f)).f500b = f79918e;
            bVar2.b(6000, Float.valueOf(0.1f));
            Unit unit2 = Unit.f62964a;
            aVarA3 = V.a(oC2, 0.1f, 0.87f, C1251m.a(new X(bVar2), null, 6), null, c6994qI, 4536, 8);
            i iVarN2 = C2062f1.n(v.b(iVar2, true, new f1(0)), f79916c);
            boolean zO3 = c6994qI.O(aVarA3);
            if ((57344 & i13) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z16 = z11 | zO3;
            if ((458752 & i13) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z17 = z16 | z12;
            if ((i13 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            zO = z17 | z13 | c6994qI.O(aVarA) | c6994qI.O(aVarA2) | ((((i13 & 7168) ^ 3072) <= 2048 && c6994qI.f(j15)) || (i13 & 3072) == 2048) | c6994qI.C(jVar) | ((((i13 & 112) ^ 48) <= 32 && c6994qI.f(jE)) || (i13 & 48) == 32);
            objA = c6994qI.A();
            if (zO) {
                j16 = j15;
                j17 = jE;
                objA = new l() { // from class: w0.o3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        long j18 = j16;
                        j jVar2 = jVar;
                        long j19 = j17;
                        e eVar = (e) obj;
                        float fFloatValue = ((Number) aVarA3.f6645d.getValue()).floatValue() * 360.0f;
                        int i23 = i18;
                        float f23 = f17;
                        if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            f23 += f18;
                        }
                        float fR1 = (f23 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) aVarA2.f6645d.getValue()).floatValue() + ((Number) aVarA.f6645d.getValue()).floatValue();
                        long jT = eVar.t();
                        a.b bVarE1 = eVar.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            bVarE1.f25374a.d(jT, fFloatValue2);
                            C6522w3.e(eVar, Math.min(fFloatValue, fR1) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2), j18, jVar2);
                            C6522w3.e(eVar, 0.0f, fFloatValue, j19, jVar2);
                            return Unit.f62964a;
                        } finally {
                            C1151a.i(bVarE1, jD);
                        }
                    }
                };
                c6994qI.t(objA);
            } else {
                j16 = j15;
                j17 = jE;
                objA = new l() { // from class: w0.o3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        long j18 = j16;
                        j jVar2 = jVar;
                        long j19 = j17;
                        e eVar = (e) obj;
                        float fFloatValue = ((Number) aVarA3.f6645d.getValue()).floatValue() * 360.0f;
                        int i23 = i18;
                        float f23 = f17;
                        if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            f23 += f18;
                        }
                        float fR1 = (f23 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fFloatValue2 = ((Number) aVarA2.f6645d.getValue()).floatValue() + ((Number) aVarA.f6645d.getValue()).floatValue();
                        long jT = eVar.t();
                        a.b bVarE1 = eVar.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            bVarE1.f25374a.d(jT, fFloatValue2);
                            C6522w3.e(eVar, Math.min(fFloatValue, fR1) + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2), j18, jVar2);
                            C6522w3.e(eVar, 0.0f, fFloatValue, j19, jVar2);
                            return Unit.f62964a;
                        } finally {
                            C1151a.i(bVarE1, jD);
                        }
                    }
                };
                c6994qI.t(objA);
            }
            n.c(iVarN2, (l) objA, c6994qI, 0);
            c6994q = c6994qI;
            i17 = i18;
            f14 = f17;
            f15 = f18;
            j13 = j16;
            j14 = j17;
        } else {
            c6994qI.I();
            f14 = f13;
            j13 = j12;
            c6994q = c6994qI;
            j14 = jE;
            i17 = i14;
            f15 = f12;
        }
        iVar3 = iVar2;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.r3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    float f23 = f14;
                    C6522w3.a(iVar3, j14, f15, j13, i17, f23, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0159  */
    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0163  */
    /* JADX WARN: Code duplicated, block: B:105:0x0165  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:40:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:78:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:93:0x012b  */
    /* JADX WARN: Code duplicated, block: B:96:0x014e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0150  */
    public static final void b(final p308oi.a<Float> aVar, final i iVar, final long j10, float f10, final long j11, int i10, float f11, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        float f12;
        int i14;
        int i15;
        int i16;
        int i17;
        final float f13;
        int i18;
        boolean z10;
        final float f14;
        final int i19;
        S0 s0A0;
        float f15;
        final int i20;
        boolean z11;
        Object objA;
        final p308oi.a aVar2;
        final j jVar;
        boolean zO;
        Object objA2;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean zC;
        Object objA3;
        final float f16;
        final float f17;
        int i21;
        C6994q c6994qI = interfaceC6988n.i(-1798883595);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.C(aVar) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i13 |= c6994qI.f(j10) ? 256 : 128;
        }
        int i22 = i12 & 8;
        if (i22 == 0) {
            if ((i11 & 3072) == 0) {
                f12 = f10;
                i13 |= c6994qI.d(f12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i11 & 24576) == 0) {
                if (c6994qI.f(j11)) {
                    i21 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i21 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i21;
            }
            i14 = i12 & 32;
            if (i14 != 0) {
                i13 |= 196608;
                i15 = i10;
            } else {
                i15 = i10;
                if ((i11 & 196608) == 0) {
                    if (c6994qI.e(i15)) {
                        i16 = 131072;
                    } else {
                        i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i16;
                }
            }
            i17 = i12 & 64;
            if (i17 != 0) {
                i13 |= 1572864;
                f13 = f11;
            } else {
                f13 = f11;
                if ((i11 & 1572864) == 0) {
                    if (c6994qI.d(f13)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i13 |= i18;
                }
            }
            if ((i13 & 599187) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i13 & 1, z10)) {
                c6994qI.z0();
                if ((i11 & 1) != 0 || c6994qI.g0()) {
                    if (i22 != 0) {
                        f15 = C6460n3.f79424a;
                    } else {
                        f15 = f12;
                    }
                    if (i14 != 0) {
                        i20 = C6460n3.f79426c;
                    } else {
                        i20 = i15;
                    }
                    if (i17 != 0) {
                        f13 = C6460n3.f79428e;
                    }
                } else {
                    c6994qI.I();
                    f15 = f12;
                    i20 = i15;
                }
                c6994qI.Z();
                if ((i13 & 14) == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (z11 || objA == c0912a) {
                    objA = new r(1, aVar);
                    c6994qI.t(objA);
                }
                aVar2 = (p308oi.a) objA;
                jVar = new j(i20, 0, ((c) c6994qI.y(C5675o0.f67966h)).A1(f15), 0.0f, 26);
                zO = c6994qI.O(aVar2);
                objA2 = c6994qI.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new o1(aVar2, 10);
                    c6994qI.t(objA2);
                }
                i iVarN = C2062f1.n(v.b(iVar, true, (l) objA2), f79916c);
                boolean zO2 = c6994qI.O(aVar2);
                if ((i13 & 458752) == 131072) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z15 = z12 | zO2;
                if ((3670016 & i13) == 1048576) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z16 = z15 | z13;
                if ((i13 & 7168) == 2048) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                zC = z16 | z14 | ((((57344 & i13) ^ 24576) <= 16384 && c6994qI.f(j11)) || (i13 & 24576) == 16384) | c6994qI.C(jVar) | ((((i13 & 896) ^ BR.showDescription) <= 256 && c6994qI.f(j10)) || (i13 & BR.showDescription) == 256);
                objA3 = c6994qI.A();
                if (!zC || objA3 == c0912a) {
                    f16 = f15;
                    f17 = f13;
                    l lVar = new l() { // from class: w0.p3
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            e eVar = (e) obj;
                            float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                            int i23 = i20;
                            float f18 = f17;
                            if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                                f18 += f16;
                            }
                            float fR1 = (f18 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                            float fMin = Math.min(fFloatValue, fR1) + 270.0f + fFloatValue;
                            float fMin2 = (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2);
                            j jVar2 = jVar;
                            C6522w3.e(eVar, fMin, fMin2, j11, jVar2);
                            C6522w3.e(eVar, 270.0f, fFloatValue, j10, jVar2);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(lVar);
                    objA3 = lVar;
                } else {
                    f16 = f15;
                    f17 = f13;
                }
                n.c(iVarN, (l) objA3, c6994qI, 0);
                i19 = i20;
                f13 = f17;
                f14 = f16;
            } else {
                c6994qI.I();
                f14 = f12;
                i19 = i15;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.q3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        float f18 = f13;
                        C6522w3.b(aVar, iVar, j10, f14, j11, i19, f18, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 3072;
        f12 = f10;
        if ((i11 & 24576) == 0) {
            if (c6994qI.f(j11)) {
                i21 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i21 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i21;
        }
        i14 = i12 & 32;
        if (i14 != 0) {
            i13 |= 196608;
            i15 = i10;
        } else {
            i15 = i10;
            if ((i11 & 196608) == 0) {
                if (c6994qI.e(i15)) {
                    i16 = 131072;
                } else {
                    i16 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i16;
            }
        }
        i17 = i12 & 64;
        if (i17 != 0) {
            i13 |= 1572864;
            f13 = f11;
        } else {
            f13 = f11;
            if ((i11 & 1572864) == 0) {
                if (c6994qI.d(f13)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i13 |= i18;
            }
        }
        if ((i13 & 599187) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i13 & 1, z10)) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i22 != 0) {
                    f15 = C6460n3.f79424a;
                } else {
                    f15 = f12;
                }
                if (i14 != 0) {
                    i20 = C6460n3.f79426c;
                } else {
                    i20 = i15;
                }
                if (i17 != 0) {
                    f13 = C6460n3.f79428e;
                }
            } else {
                if (i22 != 0) {
                    f15 = C6460n3.f79424a;
                } else {
                    f15 = f12;
                }
                if (i14 != 0) {
                    i20 = C6460n3.f79426c;
                } else {
                    i20 = i15;
                }
                if (i17 != 0) {
                    f13 = C6460n3.f79428e;
                }
            }
            c6994qI.Z();
            if ((i13 & 14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (z11) {
                objA = new r(1, aVar);
                c6994qI.t(objA);
            } else {
                objA = new r(1, aVar);
                c6994qI.t(objA);
            }
            aVar2 = (p308oi.a) objA;
            jVar = new j(i20, 0, ((c) c6994qI.y(C5675o0.f67966h)).A1(f15), 0.0f, 26);
            zO = c6994qI.O(aVar2);
            objA2 = c6994qI.A();
            if (zO) {
                objA2 = new o1(aVar2, 10);
                c6994qI.t(objA2);
            } else {
                objA2 = new o1(aVar2, 10);
                c6994qI.t(objA2);
            }
            i iVarN2 = C2062f1.n(v.b(iVar, true, (l) objA2), f79916c);
            boolean zO3 = c6994qI.O(aVar2);
            if ((i13 & 458752) == 131072) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z17 = z12 | zO3;
            if ((3670016 & i13) == 1048576) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z18 = z17 | z13;
            if ((i13 & 7168) == 2048) {
                z14 = true;
            } else {
                z14 = false;
            }
            zC = z18 | z14 | ((((57344 & i13) ^ 24576) <= 16384 && c6994qI.f(j11)) || (i13 & 24576) == 16384) | c6994qI.C(jVar) | ((((i13 & 896) ^ BR.showDescription) <= 256 && c6994qI.f(j10)) || (i13 & BR.showDescription) == 256);
            objA3 = c6994qI.A();
            if (zC) {
                f16 = f15;
                f17 = f13;
                l lVar2 = new l() { // from class: w0.p3
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e eVar = (e) obj;
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        int i23 = i20;
                        float f18 = f17;
                        if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            f18 += f16;
                        }
                        float fR1 = (f18 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fMin = Math.min(fFloatValue, fR1) + 270.0f + fFloatValue;
                        float fMin2 = (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2);
                        j jVar2 = jVar;
                        C6522w3.e(eVar, fMin, fMin2, j11, jVar2);
                        C6522w3.e(eVar, 270.0f, fFloatValue, j10, jVar2);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar2);
                objA3 = lVar2;
            } else {
                f16 = f15;
                f17 = f13;
                l lVar3 = new l() { // from class: w0.p3
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e eVar = (e) obj;
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue() * 360.0f;
                        int i23 = i20;
                        float f18 = f17;
                        if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            f18 += f16;
                        }
                        float fR1 = (f18 / ((float) (((double) eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
                        float fMin = Math.min(fFloatValue, fR1) + 270.0f + fFloatValue;
                        float fMin2 = (360.0f - fFloatValue) - (Math.min(fFloatValue, fR1) * 2);
                        j jVar2 = jVar;
                        C6522w3.e(eVar, fMin, fMin2, j11, jVar2);
                        C6522w3.e(eVar, 270.0f, fFloatValue, j10, jVar2);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(lVar3);
                objA3 = lVar3;
            }
            n.c(iVarN2, (l) objA3, c6994qI, 0);
            i19 = i20;
            f13 = f17;
            f14 = f16;
        } else {
            c6994qI.I();
            f14 = f12;
            i19 = i15;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.q3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    float f18 = f13;
                    C6522w3.b(aVar, iVar, j10, f14, j11, i19, f18, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final p308oi.a aVar, final i iVar, final long j10, final long j11, int i10, final float f10, final l lVar, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        int i13;
        Object obj;
        final int i14;
        C6994q c6994qI = interfaceC6988n.i(-339970038);
        int i15 = i11 | (c6994qI.C(aVar) ? 4 : 2) | (c6994qI.O(iVar) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.f(j11) ? 2048 : 1024) | 24576;
        boolean z10 = true;
        if (c6994qI.s(i15 & 1, (599187 & i15) != 599186)) {
            c6994qI.z0();
            int i16 = i11 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i16 == 0 || c6994qI.g0()) {
                i13 = C6460n3.f79425b;
            } else {
                c6994qI.I();
                i13 = i10;
            }
            c6994qI.Z();
            boolean z11 = (i15 & 14) == 4;
            Object objA = c6994qI.A();
            if (z11 || objA == c0912a) {
                objA = new Ck.D(aVar, 7);
                c6994qI.t(objA);
            }
            final p308oi.a aVar2 = (p308oi.a) objA;
            i iVarD1 = iVar.d1(C6730e.f82600d);
            boolean zO = c6994qI.O(aVar2);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new p397t7.c(1, aVar2);
                c6994qI.t(objA2);
            }
            i iVarP = C2062f1.p(v.b(iVarD1, true, (l) objA2), f79914a, f79915b);
            boolean zO2 = c6994qI.O(aVar2) | ((((i15 & 7168) ^ 3072) > 2048 && c6994qI.f(j11)) || (i15 & 3072) == 2048);
            if ((((i15 & 896) ^ BR.showDescription) <= 256 || !c6994qI.f(j10)) && (i15 & BR.showDescription) != 256) {
                z10 = false;
            }
            boolean z12 = zO2 | z10;
            Object objA3 = c6994qI.A();
            if (z12 || objA3 == c0912a) {
                i14 = i13;
                obj = new l() { // from class: w0.s3
                    @Override // p308oi.l
                    public final Object invoke(Object obj2) {
                        e eVar = (e) obj2;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                        int i17 = i14;
                        float fR1 = f10;
                        if (i17 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            fR1 += eVar.r1(fIntBitsToFloat);
                        }
                        float fR2 = fR1 / eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                        float fFloatValue = ((Number) aVar2.invoke()).floatValue();
                        float fMin = Math.min(fFloatValue, fR2) + fFloatValue;
                        if (fMin <= 1.0f) {
                            C6522w3.f(eVar, fMin, 1.0f, j11, fIntBitsToFloat, i17);
                        }
                        C6522w3.f(eVar, 0.0f, fFloatValue, j10, fIntBitsToFloat, i17);
                        lVar.invoke(eVar);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(obj);
            } else {
                obj = objA3;
                i14 = i13;
            }
            n.c(iVarP, (l) obj, c6994qI, 0);
            i12 = i14;
        } else {
            c6994qI.I();
            i12 = i10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(iVar, j10, j11, i12, f10, lVar, i11) { // from class: w0.t3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f79764b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f79765c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f79766d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f79767e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f79768f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ l f79769g;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(1769473);
                    float f11 = this.f79768f;
                    l lVar2 = this.f79769g;
                    C6522w3.c(this.f79763a, this.f79764b, this.f79765c, this.f79766d, this.f79767e, f11, lVar2, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    /* JADX WARN: Code duplicated, block: B:71:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x021a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0227  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void d(final i iVar, long j10, long j11, int i10, final float f10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        long jE;
        long jE2;
        int i14;
        int i15;
        boolean z10;
        final int i16;
        final long j12;
        final long j13;
        S0 s0A0;
        final int i17;
        long j14;
        final long j15;
        final O.a aVarA;
        final O.a aVarA2;
        final O.a aVarA3;
        final O.a aVarA4;
        boolean zO;
        Object objA;
        final long j16;
        long j17;
        C6994q c6994qI = interfaceC6988n.i(567589233);
        if ((i11 & 6) == 0) {
            i13 = i11 | (c6994qI.O(iVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i12 & 2) == 0) {
            jE = j10;
            int i18 = c6994qI.f(jE) ? 32 : 16;
            int i19 = i13 | i18;
            jE2 = j11;
            if ((i12 & 4) == 0 || !c6994qI.f(jE2)) {
                i14 = 128;
            } else {
                i14 = 256;
            }
            i15 = i19 | i14 | 3072;
            if ((i15 & 9363) != 9362) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i15 & 1, z10)) {
                c6994qI.z0();
                if ((i11 & 1) != 0 || c6994qI.g0()) {
                    if ((i12 & 2) != 0) {
                        float f11 = C6460n3.f79424a;
                        jE = C6478q0.e(G.f84266a, c6994qI);
                        i15 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        float f12 = C6460n3.f79424a;
                        i15 &= -897;
                        jE2 = C6478q0.e(G.f84267b, c6994qI);
                    }
                    i17 = C6460n3.f79425b;
                } else {
                    c6994qI.I();
                    if ((i12 & 2) != 0) {
                        i15 &= -113;
                    }
                    if ((i12 & 4) != 0) {
                        i15 &= -897;
                    }
                    i17 = i10;
                }
                j14 = jE;
                j15 = jE2;
                c6994qI.Z();
                O oC = V.c(null, c6994qI, 1);
                X.b bVar = new X.b();
                bVar.f6689a = 1750;
                X.a aVarB = bVar.b(0, Float.valueOf(0.0f));
                C1270w c1270w = f79917d;
                aVarB.f500b = c1270w;
                bVar.b(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, Float.valueOf(1.0f));
                Unit unit = Unit.f62964a;
                aVarA = V.a(oC, 0.0f, 1.0f, C1251m.a(new X(bVar), null, 6), null, c6994qI, 4536, 8);
                X.b bVar2 = new X.b();
                bVar2.f6689a = 1750;
                bVar2.b(BR.isSeeAllInvisible, Float.valueOf(0.0f)).f500b = c1270w;
                bVar2.b(1250, Float.valueOf(1.0f));
                aVarA2 = V.a(oC, 0.0f, 1.0f, C1251m.a(new X(bVar2), null, 6), null, c6994qI, 4536, 8);
                X.b bVar3 = new X.b();
                bVar3.f6689a = 1750;
                bVar3.b(650, Float.valueOf(0.0f)).f500b = c1270w;
                bVar3.b(1500, Float.valueOf(1.0f));
                aVarA3 = V.a(oC, 0.0f, 1.0f, C1251m.a(new X(bVar3), null, 6), null, c6994qI, 4536, 8);
                X.b bVar4 = new X.b();
                bVar4.f6689a = 1750;
                bVar4.b(900, Float.valueOf(0.0f)).f500b = c1270w;
                bVar4.b(1750, Float.valueOf(1.0f));
                aVarA4 = V.a(oC, 0.0f, 1.0f, C1251m.a(new X(bVar4), null, 6), null, c6994qI, 4536, 8);
                boolean z11 = true;
                i iVarP = C2062f1.p(v.b(iVar.d1(C6730e.f82600d), true, new f1(0)), f79914a, f79915b);
                boolean zO2 = c6994qI.O(aVarA) | ((((i15 & 896) ^ BR.showDescription) <= 256 && c6994qI.f(j15)) || (i15 & BR.showDescription) == 256) | c6994qI.O(aVarA2);
                if ((((i15 & 112) ^ 48) > 32 || !c6994qI.f(j14)) && (i15 & 48) != 32) {
                }
                zO = zO2 | z11 | c6994qI.O(aVarA3) | c6994qI.O(aVarA4);
                objA = c6994qI.A();
                if (!zO || objA == InterfaceC6988n.a.f86081a) {
                    j16 = j14;
                    objA = new l() { // from class: w0.u3
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            long j18;
                            e eVar = (e) obj;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                            int i20 = i17;
                            float fR1 = f10;
                            if (i20 != 0 && Float.intBitsToFloat((int) (4294967295L & eVar.c())) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                                fR1 += eVar.r1(fIntBitsToFloat);
                            }
                            float fR2 = fR1 / eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                            O.a aVar = aVarA;
                            float fFloatValue = ((Number) aVar.f6645d.getValue()).floatValue();
                            float f13 = 1.0f - fR2;
                            C0 c10 = aVar.f6645d;
                            long j19 = j15;
                            if (fFloatValue < f13) {
                                C6522w3.f(eVar, ((Number) c10.getValue()).floatValue() > 0.0f ? ((Number) c10.getValue()).floatValue() + fR2 : 0.0f, 1.0f, j19, fIntBitsToFloat, i20);
                            }
                            long j20 = j19;
                            float fFloatValue2 = ((Number) c10.getValue()).floatValue();
                            O.a aVar2 = aVarA2;
                            float fFloatValue3 = fFloatValue2 - ((Number) aVar2.f6645d.getValue()).floatValue();
                            C0 c11 = aVar2.f6645d;
                            long j21 = j16;
                            if (fFloatValue3 > 0.0f) {
                                C6522w3.f(eVar, ((Number) c10.getValue()).floatValue(), ((Number) c11.getValue()).floatValue(), j21, fIntBitsToFloat, i20);
                                j18 = j21;
                            } else {
                                j18 = j21;
                            }
                            float fFloatValue4 = ((Number) c11.getValue()).floatValue();
                            O.a aVar3 = aVarA3;
                            if (fFloatValue4 > fR2) {
                                C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue() > 0.0f ? ((Number) aVar3.f6645d.getValue()).floatValue() + fR2 : 0.0f, ((Number) c11.getValue()).floatValue() < 1.0f ? ((Number) c11.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                                j20 = j20;
                            }
                            float fFloatValue5 = ((Number) aVar3.f6645d.getValue()).floatValue();
                            O.a aVar4 = aVarA4;
                            float fFloatValue6 = fFloatValue5 - ((Number) aVar4.f6645d.getValue()).floatValue();
                            C0 c12 = aVar4.f6645d;
                            if (fFloatValue6 > 0.0f) {
                                C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue(), ((Number) c12.getValue()).floatValue(), j18, fIntBitsToFloat, i20);
                                eVar = eVar;
                                fIntBitsToFloat = fIntBitsToFloat;
                            }
                            if (((Number) c12.getValue()).floatValue() > fR2) {
                                C6522w3.f(eVar, 0.0f, ((Number) c12.getValue()).floatValue() < 1.0f ? ((Number) c12.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                            }
                            return Unit.f62964a;
                        }
                    };
                    j17 = j15;
                    c6994qI.t(objA);
                } else {
                    j16 = j14;
                    j17 = j15;
                }
                n.c(iVarP, (l) objA, c6994qI, 0);
                i16 = i17;
                j12 = j16;
                j13 = j17;
            } else {
                c6994qI.I();
                i16 = i10;
                j12 = jE;
                j13 = jE2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.v3
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        float f13 = f10;
                        C6522w3.d(iVar, j12, j13, i16, f13, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        jE = j10;
        int i110 = i13 | i18;
        jE2 = j11;
        if ((i12 & 4) == 0) {
            i14 = 128;
        } else {
            i14 = 128;
        }
        i15 = i110 | i14 | 3072;
        if ((i15 & 9363) != 9362) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i15 & 1, z10)) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if ((i12 & 2) != 0) {
                    float f13 = C6460n3.f79424a;
                    jE = C6478q0.e(G.f84266a, c6994qI);
                    i15 &= -113;
                }
                if ((i12 & 4) != 0) {
                    float f14 = C6460n3.f79424a;
                    i15 &= -897;
                    jE2 = C6478q0.e(G.f84267b, c6994qI);
                }
                i17 = C6460n3.f79425b;
            } else {
                if ((i12 & 2) != 0) {
                    float f15 = C6460n3.f79424a;
                    jE = C6478q0.e(G.f84266a, c6994qI);
                    i15 &= -113;
                }
                if ((i12 & 4) != 0) {
                    float f16 = C6460n3.f79424a;
                    i15 &= -897;
                    jE2 = C6478q0.e(G.f84267b, c6994qI);
                }
                i17 = C6460n3.f79425b;
            }
            j14 = jE;
            j15 = jE2;
            c6994qI.Z();
            O oC2 = V.c(null, c6994qI, 1);
            X.b bVar5 = new X.b();
            bVar5.f6689a = 1750;
            X.a aVarB2 = bVar5.b(0, Float.valueOf(0.0f));
            C1270w c1270w2 = f79917d;
            aVarB2.f500b = c1270w2;
            bVar5.b(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, Float.valueOf(1.0f));
            Unit unit2 = Unit.f62964a;
            aVarA = V.a(oC2, 0.0f, 1.0f, C1251m.a(new X(bVar5), null, 6), null, c6994qI, 4536, 8);
            X.b bVar6 = new X.b();
            bVar6.f6689a = 1750;
            bVar6.b(BR.isSeeAllInvisible, Float.valueOf(0.0f)).f500b = c1270w2;
            bVar6.b(1250, Float.valueOf(1.0f));
            aVarA2 = V.a(oC2, 0.0f, 1.0f, C1251m.a(new X(bVar6), null, 6), null, c6994qI, 4536, 8);
            X.b bVar7 = new X.b();
            bVar7.f6689a = 1750;
            bVar7.b(650, Float.valueOf(0.0f)).f500b = c1270w2;
            bVar7.b(1500, Float.valueOf(1.0f));
            aVarA3 = V.a(oC2, 0.0f, 1.0f, C1251m.a(new X(bVar7), null, 6), null, c6994qI, 4536, 8);
            X.b bVar8 = new X.b();
            bVar8.f6689a = 1750;
            bVar8.b(900, Float.valueOf(0.0f)).f500b = c1270w2;
            bVar8.b(1750, Float.valueOf(1.0f));
            aVarA4 = V.a(oC2, 0.0f, 1.0f, C1251m.a(new X(bVar8), null, 6), null, c6994qI, 4536, 8);
            boolean z12 = true;
            i iVarP2 = C2062f1.p(v.b(iVar.d1(C6730e.f82600d), true, new f1(0)), f79914a, f79915b);
            boolean zO3 = c6994qI.O(aVarA) | ((((i15 & 896) ^ BR.showDescription) <= 256 && c6994qI.f(j15)) || (i15 & BR.showDescription) == 256) | c6994qI.O(aVarA2);
            z12 = ((i15 & 112) ^ 48) > 32 ? false : false;
            zO = zO3 | z12 | c6994qI.O(aVarA3) | c6994qI.O(aVarA4);
            objA = c6994qI.A();
            if (zO) {
                j16 = j14;
                objA = new l() { // from class: w0.u3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        long j18;
                        e eVar = (e) obj;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                        int i20 = i17;
                        float fR1 = f10;
                        if (i20 != 0 && Float.intBitsToFloat((int) (4294967295L & eVar.c())) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            fR1 += eVar.r1(fIntBitsToFloat);
                        }
                        float fR2 = fR1 / eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                        O.a aVar = aVarA;
                        float fFloatValue = ((Number) aVar.f6645d.getValue()).floatValue();
                        float f17 = 1.0f - fR2;
                        C0 c10 = aVar.f6645d;
                        long j19 = j15;
                        if (fFloatValue < f17) {
                            C6522w3.f(eVar, ((Number) c10.getValue()).floatValue() > 0.0f ? ((Number) c10.getValue()).floatValue() + fR2 : 0.0f, 1.0f, j19, fIntBitsToFloat, i20);
                        }
                        long j20 = j19;
                        float fFloatValue2 = ((Number) c10.getValue()).floatValue();
                        O.a aVar2 = aVarA2;
                        float fFloatValue3 = fFloatValue2 - ((Number) aVar2.f6645d.getValue()).floatValue();
                        C0 c11 = aVar2.f6645d;
                        long j21 = j16;
                        if (fFloatValue3 > 0.0f) {
                            C6522w3.f(eVar, ((Number) c10.getValue()).floatValue(), ((Number) c11.getValue()).floatValue(), j21, fIntBitsToFloat, i20);
                            j18 = j21;
                        } else {
                            j18 = j21;
                        }
                        float fFloatValue4 = ((Number) c11.getValue()).floatValue();
                        O.a aVar3 = aVarA3;
                        if (fFloatValue4 > fR2) {
                            C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue() > 0.0f ? ((Number) aVar3.f6645d.getValue()).floatValue() + fR2 : 0.0f, ((Number) c11.getValue()).floatValue() < 1.0f ? ((Number) c11.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                            j20 = j20;
                        }
                        float fFloatValue5 = ((Number) aVar3.f6645d.getValue()).floatValue();
                        O.a aVar4 = aVarA4;
                        float fFloatValue6 = fFloatValue5 - ((Number) aVar4.f6645d.getValue()).floatValue();
                        C0 c12 = aVar4.f6645d;
                        if (fFloatValue6 > 0.0f) {
                            C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue(), ((Number) c12.getValue()).floatValue(), j18, fIntBitsToFloat, i20);
                            eVar = eVar;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) c12.getValue()).floatValue() > fR2) {
                            C6522w3.f(eVar, 0.0f, ((Number) c12.getValue()).floatValue() < 1.0f ? ((Number) c12.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                        }
                        return Unit.f62964a;
                    }
                };
                j17 = j15;
                c6994qI.t(objA);
            } else {
                j16 = j14;
                objA = new l() { // from class: w0.u3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        long j18;
                        e eVar = (e) obj;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
                        int i20 = i17;
                        float fR1 = f10;
                        if (i20 != 0 && Float.intBitsToFloat((int) (4294967295L & eVar.c())) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            fR1 += eVar.r1(fIntBitsToFloat);
                        }
                        float fR2 = fR1 / eVar.r1(Float.intBitsToFloat((int) (eVar.c() >> 32)));
                        O.a aVar = aVarA;
                        float fFloatValue = ((Number) aVar.f6645d.getValue()).floatValue();
                        float f17 = 1.0f - fR2;
                        C0 c10 = aVar.f6645d;
                        long j19 = j15;
                        if (fFloatValue < f17) {
                            C6522w3.f(eVar, ((Number) c10.getValue()).floatValue() > 0.0f ? ((Number) c10.getValue()).floatValue() + fR2 : 0.0f, 1.0f, j19, fIntBitsToFloat, i20);
                        }
                        long j20 = j19;
                        float fFloatValue2 = ((Number) c10.getValue()).floatValue();
                        O.a aVar2 = aVarA2;
                        float fFloatValue3 = fFloatValue2 - ((Number) aVar2.f6645d.getValue()).floatValue();
                        C0 c11 = aVar2.f6645d;
                        long j21 = j16;
                        if (fFloatValue3 > 0.0f) {
                            C6522w3.f(eVar, ((Number) c10.getValue()).floatValue(), ((Number) c11.getValue()).floatValue(), j21, fIntBitsToFloat, i20);
                            j18 = j21;
                        } else {
                            j18 = j21;
                        }
                        float fFloatValue4 = ((Number) c11.getValue()).floatValue();
                        O.a aVar3 = aVarA3;
                        if (fFloatValue4 > fR2) {
                            C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue() > 0.0f ? ((Number) aVar3.f6645d.getValue()).floatValue() + fR2 : 0.0f, ((Number) c11.getValue()).floatValue() < 1.0f ? ((Number) c11.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                            j20 = j20;
                        }
                        float fFloatValue5 = ((Number) aVar3.f6645d.getValue()).floatValue();
                        O.a aVar4 = aVarA4;
                        float fFloatValue6 = fFloatValue5 - ((Number) aVar4.f6645d.getValue()).floatValue();
                        C0 c12 = aVar4.f6645d;
                        if (fFloatValue6 > 0.0f) {
                            C6522w3.f(eVar, ((Number) aVar3.f6645d.getValue()).floatValue(), ((Number) c12.getValue()).floatValue(), j18, fIntBitsToFloat, i20);
                            eVar = eVar;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        if (((Number) c12.getValue()).floatValue() > fR2) {
                            C6522w3.f(eVar, 0.0f, ((Number) c12.getValue()).floatValue() < 1.0f ? ((Number) c12.getValue()).floatValue() - fR2 : 1.0f, j20, fIntBitsToFloat, i20);
                        }
                        return Unit.f62964a;
                    }
                };
                j17 = j15;
                c6994qI.t(objA);
            }
            n.c(iVarP2, (l) objA, c6994qI, 0);
            i16 = i17;
            j12 = j16;
            j13 = j17;
        } else {
            c6994qI.I();
            i16 = i10;
            j12 = jE;
            j13 = jE2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.v3
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    float f17 = f10;
                    C6522w3.d(iVar, j12, j13, i16, f17, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(e eVar, float f10, float f11, long j10, j jVar) {
        float f12 = 2;
        float f13 = jVar.f25383a / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) - (f12 * f13);
        e.w1(eVar, j10, f10, f11, false, (((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), 0.0f, jVar, 0, 832);
    }

    public static final void f(e eVar, float f10, float f11, long j10, float f12, int i10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L));
        float f13 = 2;
        float f14 = fIntBitsToFloat2 / f13;
        boolean z10 = eVar.getLayoutDirection() == O1.n.Ltr;
        float f15 = (z10 ? f10 : 1.0f - f11) * fIntBitsToFloat;
        float f16 = (z10 ? f11 : 1.0f - f10) * fIntBitsToFloat;
        if (i10 == 0 || fIntBitsToFloat2 > fIntBitsToFloat) {
            eVar.M(j10, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), f12, (480 & 16) != 0 ? 0 : 0);
            return;
        }
        float f17 = f12 / f13;
        float f18 = fIntBitsToFloat - f17;
        if (f15 < f17) {
            f15 = f17;
        }
        if (f15 > f18) {
            f15 = f18;
        }
        if (f16 < f17) {
            f16 = f17;
        }
        if (f16 <= f18) {
            f18 = f16;
        }
        if (Math.abs(f11 - f10) > 0.0f) {
            eVar.M(j10, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), f12, (480 & 16) != 0 ? 0 : i10);
        }
    }
}
