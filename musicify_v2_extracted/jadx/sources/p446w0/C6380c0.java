package p446w0;

import C4.f;
import H.W0;
import I.C0;
import I.C1230b0;
import I.C1246j0;
import I.C1251m;
import I.E;
import I.P0;
import I.T0;
import I.i1;
import O0.i;
import O1.c;
import O1.q;
import S.C2062f1;
import S.O0;
import V0.C2545k;
import V0.C2546l;
import V0.C2558y;
import X0.e;
import X0.j;
import Z.g;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p020ai.n;
import p252m1.C5461o;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p447w1.C6557l;
import p486y0.A;
import p486y0.C6889i;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: w0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6380c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f78981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f78982b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f78983c;

    /* JADX INFO: renamed from: w0.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f78984a;

        static {
            int[] iArr = new int[p487y1.a.values().length];
            try {
                iArr[p487y1.a.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p487y1.a.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p487y1.a.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f78984a = iArr;
        }
    }

    static {
        float f10 = 2;
        f78981a = f10;
        f78983c = f10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void a(final boolean z10, final l lVar, i iVar, boolean z11, V v9, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        i iVar2;
        int i12;
        V vA;
        int i13;
        int i14;
        boolean z12;
        final boolean z13;
        final i iVar3;
        final V v10;
        S0 s0A0;
        boolean z14;
        p487y1.a aVar;
        p308oi.a aVar2;
        boolean z15;
        boolean z16;
        Object objA;
        C6994q c6994qI = interfaceC6988n.i(-1406741137);
        int i15 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.C(lVar) ? 32 : 16);
        int i16 = i11 & 4;
        if (i16 != 0) {
            i12 = i15 | BR.showDescription;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = i15 | (c6994qI.O(iVar2) ? 256 : 128);
        }
        int i17 = i12 | 3072;
        if ((i11 & 16) == 0) {
            vA = v9;
            if (c6994qI.O(vA)) {
                i13 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            }
            i14 = i17 | i13 | 196608;
            if ((74899 & i14) != 74898) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (c6994qI.s(i14 & 1, z12)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i16 != 0) {
                        iVar2 = i.a.f14365a;
                    }
                    if ((i11 & 16) != 0) {
                        float f10 = W.f78706a;
                        i14 &= -57345;
                        vA = W.a((C6464o0) c6994qI.y(C6478q0.f79637a));
                    }
                    z14 = true;
                } else {
                    c6994qI.I();
                    if ((i11 & 16) != 0) {
                        i14 &= -57345;
                    }
                    z14 = z11;
                }
                i iVar4 = iVar2;
                c6994qI.Z();
                float fFloor = (float) Math.floor(((c) c6994qI.y(C5675o0.f67966h)).A1(W.f78706a));
                if (z10) {
                    aVar = p487y1.a.On;
                } else {
                    aVar = p487y1.a.Off;
                }
                if (lVar != null) {
                    c6994qI.P(2066152950);
                    if ((i14 & 112) == 32) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    z16 = z15 | ((i14 & 14) == 4);
                    objA = c6994qI.A();
                    if (z16 || objA == InterfaceC6988n.a.f86081a) {
                        objA = new p308oi.a() { // from class: w0.X
                            @Override // p308oi.a
                            public final Object invoke() {
                                lVar.invoke(Boolean.valueOf(!z10));
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(objA);
                    }
                    aVar2 = (p308oi.a) objA;
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(2066218639);
                    c6994qI.Y(false);
                    aVar2 = null;
                }
                V v11 = vA;
                c(aVar, aVar2, new j(2, 0, fFloor, 0.0f, 26), new j(0, 0, fFloor, 0.0f, 30), iVar4, z14, v11, c6994qI, (i14 << 6) & 33546240);
                iVar3 = iVar4;
                z13 = z14;
                v10 = v11;
            } else {
                c6994qI.I();
                z13 = z11;
                iVar3 = iVar2;
                v10 = vA;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p(z10, lVar, iVar3, z13, v10, i10, i11) { // from class: w0.Y

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public final /* synthetic */ boolean f78777a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ l f78778b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    public final /* synthetic */ i f78779c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ boolean f78780d;

                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ V f78781e;

                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                    public final /* synthetic */ int f78782f;

                    {
                        this.f78782f = i11;
                    }

                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(1);
                        V v12 = this.f78781e;
                        int i18 = this.f78782f;
                        C6380c0.a(this.f78777a, this.f78778b, this.f78779c, this.f78780d, v12, (InterfaceC6988n) obj, iM, i18);
                        return Unit.f62964a;
                    }
                };
            }
        }
        vA = v9;
        i13 = C.ROLE_FLAG_EASY_TO_READ;
        i14 = i17 | i13 | 196608;
        if ((74899 & i14) != 74898) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (c6994qI.s(i14 & 1, z12)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i16 != 0) {
                    iVar2 = i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    float f11 = W.f78706a;
                    i14 &= -57345;
                    vA = W.a((C6464o0) c6994qI.y(C6478q0.f79637a));
                }
                z14 = true;
            } else {
                if (i16 != 0) {
                    iVar2 = i.a.f14365a;
                }
                if ((i11 & 16) != 0) {
                    float f12 = W.f78706a;
                    i14 &= -57345;
                    vA = W.a((C6464o0) c6994qI.y(C6478q0.f79637a));
                }
                z14 = true;
            }
            i iVar5 = iVar2;
            c6994qI.Z();
            float fFloor2 = (float) Math.floor(((c) c6994qI.y(C5675o0.f67966h)).A1(W.f78706a));
            if (z10) {
                aVar = p487y1.a.On;
            } else {
                aVar = p487y1.a.Off;
            }
            if (lVar != null) {
                c6994qI.P(2066152950);
                if ((i14 & 112) == 32) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                z16 = z15 | ((i14 & 14) == 4);
                objA = c6994qI.A();
                if (z16) {
                    objA = new p308oi.a() { // from class: w0.X
                        @Override // p308oi.a
                        public final Object invoke() {
                            lVar.invoke(Boolean.valueOf(!z10));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                } else {
                    objA = new p308oi.a() { // from class: w0.X
                        @Override // p308oi.a
                        public final Object invoke() {
                            lVar.invoke(Boolean.valueOf(!z10));
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                aVar2 = (p308oi.a) objA;
                c6994qI.Y(false);
            } else {
                c6994qI.P(2066218639);
                c6994qI.Y(false);
                aVar2 = null;
            }
            V v12 = vA;
            c(aVar, aVar2, new j(2, 0, fFloor2, 0.0f, 26), new j(0, 0, fFloor2, 0.0f, 30), iVar5, z14, v12, c6994qI, (i14 << 6) & 33546240);
            iVar3 = iVar5;
            z13 = z14;
            v10 = v12;
        } else {
            c6994qI.I();
            z13 = z11;
            iVar3 = iVar2;
            v10 = vA;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(z10, lVar, iVar3, z13, v10, i10, i11) { // from class: w0.Y

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f78777a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f78778b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ i f78779c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f78780d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ V f78781e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f78782f;

                {
                    this.f78782f = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    V v13 = this.f78781e;
                    int i18 = this.f78782f;
                    C6380c0.a(this.f78777a, this.f78778b, this.f78779c, this.f78780d, v13, (InterfaceC6988n) obj, iM, i18);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final boolean z10, final p487y1.a aVar, final i iVar, final V v9, final j jVar, final j jVar2, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        float f10;
        float f11;
        float f12;
        long j10;
        final D1 d1J;
        long j11;
        D1 d1J2;
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-891330208);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.e(aVar.ordinal()) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(iVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(v9) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(jVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(jVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if (c6994qI.s(i11 & 1, (74899 & i11) != 74898)) {
            C0 c0E = P0.e(aVar, null, c6994qI, (i11 >> 3) & 14, 2);
            E eB = U2.b(A.DefaultSpatial, c6994qI);
            T0 t9 = i1.f6768a;
            C1230b0 c1230b0 = c0E.f6558a;
            p487y1.a aVar2 = (p487y1.a) c1230b0.f6712b.getValue();
            c6994qI.P(-768316570);
            int[] iArr = a.f78984a;
            int i13 = iArr[aVar2.ordinal()];
            float f13 = 0.0f;
            if (i13 == 1) {
                f10 = 1.0f;
            } else if (i13 != 2) {
                if (i13 != 3) {
                    throw new n();
                }
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            c6994qI.Y(false);
            Float fValueOf = Float.valueOf(f10);
            p506z0.C0 c10 = c0E.f6561d;
            p487y1.a aVar3 = (p487y1.a) c10.getValue();
            c6994qI.P(-768316570);
            int i14 = iArr[aVar3.ordinal()];
            if (i14 == 1) {
                f11 = 1.0f;
            } else if (i14 != 2) {
                if (i14 != 3) {
                    throw new n();
                }
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            c6994qI.Y(false);
            Float fValueOf2 = Float.valueOf(f11);
            C0.b bVarE = c0E.e();
            c6994qI.P(1780794470);
            Object objE = bVarE.e();
            p487y1.a aVar4 = p487y1.a.Off;
            E c1246j0 = (objE != aVar4 && bVarE.b() == aVar4) ? new C1246j0(100) : eB;
            c6994qI.Y(false);
            final C0.d dVarC = P0.c(c0E, fValueOf, fValueOf2, c1246j0, t9, c6994qI, 0);
            p487y1.a aVar5 = (p487y1.a) c1230b0.f6712b.getValue();
            c6994qI.P(1840054703);
            int i15 = iArr[aVar5.ordinal()];
            if (i15 == 1 || i15 == 2) {
                f12 = 0.0f;
            } else {
                if (i15 != 3) {
                    throw new n();
                }
                f12 = 1.0f;
            }
            c6994qI.Y(false);
            Float fValueOf3 = Float.valueOf(f12);
            p487y1.a aVar6 = (p487y1.a) c10.getValue();
            c6994qI.P(1840054703);
            int i16 = iArr[aVar6.ordinal()];
            if (i16 != 1 && i16 != 2) {
                if (i16 != 3) {
                    throw new n();
                }
                f13 = 1.0f;
            }
            c6994qI.Y(false);
            Float fValueOf4 = Float.valueOf(f13);
            C0.b bVarE2 = c0E.e();
            c6994qI.P(630790831);
            if (bVarE2.e() == aVar4) {
                eB = C1251m.d();
            } else if (bVarE2.b() == aVar4) {
                eB = new C1246j0(100);
            }
            E e10 = eB;
            c6994qI.Y(false);
            final C0.d dVarC2 = P0.c(c0E, fValueOf3, fValueOf4, e10, t9, c6994qI, 0);
            c6994q = c6994qI;
            Object objA = c6994q.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new U(0);
                c6994q.t(objA);
            }
            final U u9 = (U) objA;
            v9.getClass();
            final D1 d1A = W0.a(aVar == aVar4 ? v9.f78664b : v9.f78663a, V.a(aVar, c6994q), c6994q);
            if (z10) {
                int i17 = V.a.f78674a[aVar.ordinal()];
                if (i17 == 1 || i17 == 2) {
                    j10 = v9.f78665c;
                } else {
                    if (i17 != 3) {
                        throw new n();
                    }
                    j10 = v9.f78666d;
                }
            } else {
                int i18 = V.a.f78674a[aVar.ordinal()];
                if (i18 == 1) {
                    j10 = v9.f78667e;
                } else if (i18 == 2) {
                    j10 = v9.f78669g;
                } else {
                    if (i18 != 3) {
                        throw new n();
                    }
                    j10 = v9.f78668f;
                }
            }
            if (z10) {
                c6994q.P(496051715);
                d1J = W0.a(j10, V.a(aVar, c6994q), c6994q);
                c6994q.Y(false);
            } else {
                c6994q.P(496141925);
                d1J = f.j(new C2558y(j10), c6994q);
                c6994q.Y(false);
            }
            if (z10) {
                int i19 = V.a.f78674a[aVar.ordinal()];
                if (i19 == 1 || i19 == 2) {
                    j11 = v9.f78670h;
                } else {
                    if (i19 != 3) {
                        throw new n();
                    }
                    j11 = v9.f78671i;
                }
            } else {
                int i20 = V.a.f78674a[aVar.ordinal()];
                if (i20 == 1) {
                    j11 = v9.f78672j;
                } else if (i20 == 2) {
                    j11 = v9.l;
                } else {
                    if (i20 != 3) {
                        throw new n();
                    }
                    j11 = v9.f78673k;
                }
            }
            if (z10) {
                c6994q.P(633231558);
                d1J2 = W0.a(j11, V.a(aVar, c6994q), c6994q);
                c6994q.Y(false);
            } else {
                c6994q.P(633321768);
                d1J2 = f.j(new C2558y(j11), c6994q);
                c6994q.Y(false);
            }
            i iVarK = C2062f1.k(C2062f1.w(iVar, O0.c.a.f14343e, 2), f78982b);
            boolean zO = c6994q.O(d1J) | c6994q.O(d1J2) | c6994q.C(jVar2) | c6994q.O(d1A) | c6994q.O(dVarC) | c6994q.O(dVarC2) | c6994q.C(jVar);
            Object objA2 = c6994q.A();
            if (zO || objA2 == c0912a) {
                final D1 d10 = d1J2;
                i12 = 0;
                objA2 = new l() { // from class: w0.a0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        float f14;
                        e eVar = (e) obj;
                        long j12 = ((C2558y) d1J.getValue()).f23313a;
                        long j13 = ((C2558y) d10.getValue()).f23313a;
                        float fA1 = eVar.A1(C6380c0.f78983c);
                        j jVar3 = jVar2;
                        float f15 = jVar3.f25383a;
                        float f16 = f15 / 2.0f;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
                        if (C2558y.c(j12, j13)) {
                            f14 = 0.0f;
                            e.f0(eVar, j12, 0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fA1)) << 32) | (((long) Float.floatToRawIntBits(fA1)) & 4294967295L), X0.i.f25382a, null, BR.isFloatingSearchBarHidden);
                        } else {
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L);
                            float f17 = fIntBitsToFloat - (2 * f15);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f17)) & 4294967295L) | (Float.floatToRawIntBits(f17) << 32);
                            float fMax = Math.max(0.0f, fA1 - f15);
                            f14 = 0.0f;
                            e.f0(eVar, j12, jFloatToRawIntBits, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fMax)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32), X0.i.f25382a, null, 224);
                            float f18 = fIntBitsToFloat - f15;
                            float f19 = fA1 - f16;
                            e.f0(eVar, j13, (((long) Float.floatToRawIntBits(f16)) & 4294967295L) | (Float.floatToRawIntBits(f16) << 32), (((long) Float.floatToRawIntBits(f18)) & 4294967295L) | (Float.floatToRawIntBits(f18) << 32), (((long) Float.floatToRawIntBits(f19)) & 4294967295L) | (Float.floatToRawIntBits(f19) << 32), jVar3, null, 224);
                        }
                        long j14 = ((C2558y) d1A.getValue()).f23313a;
                        float fFloatValue = ((Number) dVarC.f6585h.getValue()).floatValue();
                        float fFloatValue2 = ((Number) dVarC2.f6585h.getValue()).floatValue();
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() >> 32));
                        float fM = q.m(0.4f, 0.5f, fFloatValue2);
                        float fM2 = q.m(0.7f, 0.5f, fFloatValue2);
                        float fM3 = q.m(0.5f, 0.5f, fFloatValue2);
                        float fM4 = q.m(0.3f, 0.5f, fFloatValue2);
                        U u10 = u9;
                        u10.f78628a.t();
                        C2545k c2545k = u10.f78628a;
                        c2545k.J(0.2f * fIntBitsToFloat2, fM3 * fIntBitsToFloat2);
                        c2545k.M(fM * fIntBitsToFloat2, fM2 * fIntBitsToFloat2);
                        c2545k.M(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fM4);
                        C2546l c2546l = u10.f78629b;
                        c2546l.b(c2545k);
                        C2545k c2545k2 = u10.f78630c;
                        c2545k2.t();
                        c2546l.a(f14, c2546l.f23287a.getLength() * fFloatValue, c2545k2);
                        e.g0(eVar, u10.f78630c, j14, 0.0f, jVar, 52);
                        return Unit.f62964a;
                    }
                };
                c6994q.t(objA2);
            } else {
                i12 = 0;
            }
            H1.n.c(iVarK, (l) objA2, c6994q, i12);
        } else {
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.b0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    j jVar3 = jVar;
                    j jVar4 = jVar2;
                    C6380c0.b(z10, aVar, iVar, v9, jVar3, jVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final p487y1.a aVar, p308oi.a aVar2, final j jVar, final j jVar2, final i iVar, final boolean z10, final V v9, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        p308oi.a aVar3;
        i iVarC;
        C6994q c6994qI = interfaceC6988n.i(-406243761);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.e(aVar.ordinal()) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(aVar2) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(jVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(jVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(v9) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.O(null) ? 8388608 : 4194304;
        }
        if (c6994qI.s(i11 & 1, (4793491 & i11) != 4793490)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            i iVar2 = i.a.f14365a;
            if (aVar2 != null) {
                aVar3 = aVar2;
                iVarC = g.c(aVar3, C3.a(C6889i.f84550d / 2, 4, 0L, false), new C6557l(1), aVar, z10);
            } else {
                aVar3 = aVar2;
                iVarC = iVar2;
            }
            if (aVar3 != null) {
                C5461o c5461o = W1.f78708a;
                iVar2 = C6438k2.f79316a;
            }
            int i12 = i11 << 6;
            b(z10, aVar, O0.f(iVar.d1(iVar2).d1(iVarC), f78981a), v9, jVar, jVar2, c6994qI, ((i11 >> 15) & 14) | ((i11 << 3) & 112) | ((i11 >> 9) & 7168) | (57344 & i12) | (i12 & 458752));
        } else {
            aVar3 = aVar2;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final p308oi.a aVar4 = aVar3;
            s0A0.f85921d = new p() { // from class: w0.Z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    j jVar3 = jVar;
                    j jVar4 = jVar2;
                    boolean z11 = z10;
                    V v10 = v9;
                    C6380c0.c(aVar, aVar4, jVar3, jVar4, iVar, z11, v10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
