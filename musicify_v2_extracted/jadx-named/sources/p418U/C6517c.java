package p418U;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p150H.C1801e1;
import p170I.InterfaceC2164y;
import p212K.C2994a1;
import p212K.InterfaceC2987X0;
import p293O.C4147C;
import p294O0.C4276e;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5559T0;
import p377S.C5584e;
import p389Sb.C6007a3;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6517c {
    /* JADX WARN: Code duplicated, block: B:101:0x0129  */
    /* JADX WARN: Code duplicated, block: B:103:0x0130  */
    /* JADX WARN: Code duplicated, block: B:106:0x0141  */
    /* JADX WARN: Code duplicated, block: B:108:0x0145  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:90:0x0109 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0113  */
    /* JADX WARN: Code duplicated, block: B:97:0x011d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    /* JADX INFO: renamed from: a */
    public static final void m8768a(InterfaceC4280i interfaceC4280i, C6509L c6509l, C5559T0 c5559t0, C5584e.m mVar, C4276e.a aVar, C4147C c4147c, boolean z10, InterfaceC2987X0 interfaceC2987X0, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        InterfaceC4280i interfaceC4280i2;
        int i12;
        C6509L c6509lM8762a;
        C5559T0 c5559t1;
        int i13;
        C5584e.m mVar2;
        int i14;
        C4276e.a aVar2;
        int i15;
        int i16;
        InterfaceC21233l interfaceC21233l2;
        boolean z11;
        C25613q c25613q;
        final InterfaceC2987X0 interfaceC2987X1;
        final InterfaceC4280i interfaceC4280i3;
        final C6509L c6509l2;
        final C5559T0 c5559t2;
        final C5584e.m mVar3;
        final C4276e.a aVar3;
        final C4147C c4147c2;
        final boolean z12;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        C5559T0 c5559t3;
        InterfaceC2164y interfaceC2164yM3035a;
        boolean zMo31809O;
        Object objMo31795A;
        InterfaceC4280i interfaceC4280i5;
        C4147C c4147c3;
        InterfaceC2987X0 interfaceC2987X0M4818a;
        int i17;
        boolean z13;
        C5559T0 c5559t4;
        int i18;
        int i19;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(53695811);
        int i20 = i11 & 1;
        if (i20 != 0) {
            i12 = i10 | 6;
            interfaceC4280i2 = interfaceC4280i;
        } else if ((i10 & 6) == 0) {
            interfaceC4280i2 = interfaceC4280i;
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i2) ? 4 : 2) | i10;
        } else {
            interfaceC4280i2 = interfaceC4280i;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                c6509lM8762a = c6509l;
                int i21 = c25613qMo31819i.mo31809O(c6509lM8762a) ? 32 : 16;
                i12 |= i21;
            } else {
                c6509lM8762a = c6509l;
            }
            i12 |= i21;
        } else {
            c6509lM8762a = c6509l;
        }
        int i22 = i11 & 4;
        if (i22 == 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                c5559t1 = c5559t0;
                i12 |= c25613qMo31819i.mo31809O(c5559t1) ? 256 : 128;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    mVar2 = mVar;
                    if (c25613qMo31819i.mo31809O(mVar2)) {
                        i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i19;
                } else {
                    mVar2 = mVar;
                }
                i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i19;
            } else {
                mVar2 = mVar;
            }
            i14 = i11 & 32;
            if (i14 != 0) {
                if ((196608 & i10) == 0) {
                    aVar2 = aVar;
                    if (c25613qMo31819i.mo31809O(aVar2)) {
                        i15 = 131072;
                    } else {
                        i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i13 |= i15;
                }
                if ((1572864 & i10) == 0) {
                    i13 |= 524288;
                }
                i16 = 12582912 | i13;
                if ((100663296 & i10) == 0) {
                    i16 = 46137344 | i13;
                }
                if ((805306368 & i10) == 0) {
                    interfaceC21233l2 = interfaceC21233l;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i16 |= i18;
                } else {
                    interfaceC21233l2 = interfaceC21233l;
                }
                if ((306783379 & i16) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                    c25613qMo31819i.m31941z0();
                    if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                        if (i20 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        if ((i11 & 2) != 0) {
                            i16 &= -113;
                            c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                        }
                        if (i22 != 0) {
                            float f10 = 0;
                            c5559t3 = new C5559T0(f10, f10, f10, f10);
                        } else {
                            c5559t3 = c5559t1;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                            mVar2 = C5584e.f18974c;
                        }
                        if (i14 != 0) {
                            aVar2 = InterfaceC4274c.a.f14532m;
                        }
                        interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                        zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C4147C(interfaceC2164yM3035a);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        C4147C c4147c4 = (C4147C) objMo31795A;
                        int i23 = i16 & (-238551041);
                        interfaceC4280i5 = interfaceC4280i4;
                        c4147c3 = c4147c4;
                        interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                        i17 = i23;
                        z13 = true;
                        c5559t4 = c5559t3;
                    } else {
                        c25613qMo31819i.mo31803I();
                        if ((i11 & 2) != 0) {
                            i16 &= -113;
                        }
                        if ((i11 & 16) != 0) {
                            i16 &= -57345;
                        }
                        i17 = i16 & (-238551041);
                        c4147c3 = c4147c;
                        z13 = z10;
                        interfaceC2987X0M4818a = interfaceC2987X0;
                        interfaceC4280i5 = interfaceC4280i2;
                        c5559t4 = c5559t1;
                    }
                    C6509L c6509l3 = c6509lM8762a;
                    C5584e.m mVar4 = mVar2;
                    C4276e.a aVar4 = aVar2;
                    c25613qMo31819i.m31918Z();
                    c25613q = c25613qMo31819i;
                    C6536v.m8793a(interfaceC4280i5, c6509l3, c5559t4, true, c4147c3, z13, interfaceC2987X0M4818a, aVar4, mVar4, null, null, interfaceC21233l2, c25613q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                    interfaceC4280i3 = interfaceC4280i5;
                    c6509l2 = c6509l3;
                    c5559t2 = c5559t4;
                    c4147c2 = c4147c3;
                    z12 = z13;
                    interfaceC2987X1 = interfaceC2987X0M4818a;
                    aVar3 = aVar4;
                    mVar3 = mVar4;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    interfaceC2987X1 = interfaceC2987X0;
                    interfaceC4280i3 = interfaceC4280i2;
                    c6509l2 = c6509lM8762a;
                    c5559t2 = c5559t1;
                    mVar3 = mVar2;
                    aVar3 = aVar2;
                    c4147c2 = c4147c;
                    z12 = z10;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: U.b
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                            C6517c.m8768a(interfaceC4280i3, c6509l2, c5559t2, mVar3, aVar3, c4147c2, z12, interfaceC2987X1, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i13 |= 196608;
            aVar2 = aVar;
            if ((1572864 & i10) == 0) {
                i13 |= 524288;
            }
            i16 = 12582912 | i13;
            if ((100663296 & i10) == 0) {
                i16 = 46137344 | i13;
            }
            if ((805306368 & i10) == 0) {
                interfaceC21233l2 = interfaceC21233l;
                if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            } else {
                interfaceC21233l2 = interfaceC21233l;
            }
            if ((306783379 & i16) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    }
                    if (i22 != 0) {
                        float f11 = 0;
                        c5559t3 = new C5559T0(f11, f11, f11, f11);
                    } else {
                        c5559t3 = c5559t1;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C5584e.f18974c;
                    }
                    if (i14 != 0) {
                        aVar2 = InterfaceC4274c.a.f14532m;
                    }
                    interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                    zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    C4147C c4147c5 = (C4147C) objMo31795A;
                    int i24 = i16 & (-238551041);
                    interfaceC4280i5 = interfaceC4280i4;
                    c4147c3 = c4147c5;
                    interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                    i17 = i24;
                    z13 = true;
                    c5559t4 = c5559t3;
                } else {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    }
                    if (i22 != 0) {
                        float f12 = 0;
                        c5559t3 = new C5559T0(f12, f12, f12, f12);
                    } else {
                        c5559t3 = c5559t1;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C5584e.f18974c;
                    }
                    if (i14 != 0) {
                        aVar2 = InterfaceC4274c.a.f14532m;
                    }
                    interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                    zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    C4147C c4147c6 = (C4147C) objMo31795A;
                    int i25 = i16 & (-238551041);
                    interfaceC4280i5 = interfaceC4280i4;
                    c4147c3 = c4147c6;
                    interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                    i17 = i25;
                    z13 = true;
                    c5559t4 = c5559t3;
                }
                C6509L c6509l4 = c6509lM8762a;
                C5584e.m mVar5 = mVar2;
                C4276e.a aVar5 = aVar2;
                c25613qMo31819i.m31918Z();
                c25613q = c25613qMo31819i;
                C6536v.m8793a(interfaceC4280i5, c6509l4, c5559t4, true, c4147c3, z13, interfaceC2987X0M4818a, aVar5, mVar5, null, null, interfaceC21233l2, c25613q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                interfaceC4280i3 = interfaceC4280i5;
                c6509l2 = c6509l4;
                c5559t2 = c5559t4;
                c4147c2 = c4147c3;
                z12 = z13;
                interfaceC2987X1 = interfaceC2987X0M4818a;
                aVar3 = aVar5;
                mVar3 = mVar5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                interfaceC2987X1 = interfaceC2987X0;
                interfaceC4280i3 = interfaceC4280i2;
                c6509l2 = c6509lM8762a;
                c5559t2 = c5559t1;
                mVar3 = mVar2;
                aVar3 = aVar2;
                c4147c2 = c4147c;
                z12 = z10;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: U.b
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                        C6517c.m8768a(interfaceC4280i3, c6509l2, c5559t2, mVar3, aVar3, c4147c2, z12, interfaceC2987X1, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        c5559t1 = c5559t0;
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                mVar2 = mVar;
                if (c25613qMo31819i.mo31809O(mVar2)) {
                    i19 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i19;
            } else {
                mVar2 = mVar;
            }
            i19 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i19;
        } else {
            mVar2 = mVar;
        }
        i14 = i11 & 32;
        if (i14 != 0) {
            if ((196608 & i10) == 0) {
                aVar2 = aVar;
                if (c25613qMo31819i.mo31809O(aVar2)) {
                    i15 = 131072;
                } else {
                    i15 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i13 |= i15;
            }
            if ((1572864 & i10) == 0) {
                i13 |= 524288;
            }
            i16 = 12582912 | i13;
            if ((100663296 & i10) == 0) {
                i16 = 46137344 | i13;
            }
            if ((805306368 & i10) == 0) {
                interfaceC21233l2 = interfaceC21233l;
                if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i16 |= i18;
            } else {
                interfaceC21233l2 = interfaceC21233l;
            }
            if ((306783379 & i16) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0) {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    }
                    if (i22 != 0) {
                        float f13 = 0;
                        c5559t3 = new C5559T0(f13, f13, f13, f13);
                    } else {
                        c5559t3 = c5559t1;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C5584e.f18974c;
                    }
                    if (i14 != 0) {
                        aVar2 = InterfaceC4274c.a.f14532m;
                    }
                    interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                    zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    C4147C c4147c7 = (C4147C) objMo31795A;
                    int i26 = i16 & (-238551041);
                    interfaceC4280i5 = interfaceC4280i4;
                    c4147c3 = c4147c7;
                    interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                    i17 = i26;
                    z13 = true;
                    c5559t4 = c5559t3;
                } else {
                    if (i20 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    if ((i11 & 2) != 0) {
                        i16 &= -113;
                        c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    }
                    if (i22 != 0) {
                        float f14 = 0;
                        c5559t3 = new C5559T0(f14, f14, f14, f14);
                    } else {
                        c5559t3 = c5559t1;
                    }
                    if ((i11 & 16) != 0) {
                        i16 &= -57345;
                        mVar2 = C5584e.f18974c;
                    }
                    if (i14 != 0) {
                        aVar2 = InterfaceC4274c.a.f14532m;
                    }
                    interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                    zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O) {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    C4147C c4147c8 = (C4147C) objMo31795A;
                    int i27 = i16 & (-238551041);
                    interfaceC4280i5 = interfaceC4280i4;
                    c4147c3 = c4147c8;
                    interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                    i17 = i27;
                    z13 = true;
                    c5559t4 = c5559t3;
                }
                C6509L c6509l5 = c6509lM8762a;
                C5584e.m mVar6 = mVar2;
                C4276e.a aVar6 = aVar2;
                c25613qMo31819i.m31918Z();
                c25613q = c25613qMo31819i;
                C6536v.m8793a(interfaceC4280i5, c6509l5, c5559t4, true, c4147c3, z13, interfaceC2987X0M4818a, aVar6, mVar6, null, null, interfaceC21233l2, c25613q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
                interfaceC4280i3 = interfaceC4280i5;
                c6509l2 = c6509l5;
                c5559t2 = c5559t4;
                c4147c2 = c4147c3;
                z12 = z13;
                interfaceC2987X1 = interfaceC2987X0M4818a;
                aVar3 = aVar6;
                mVar3 = mVar6;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                interfaceC2987X1 = interfaceC2987X0;
                interfaceC4280i3 = interfaceC4280i2;
                c6509l2 = c6509lM8762a;
                c5559t2 = c5559t1;
                mVar3 = mVar2;
                aVar3 = aVar2;
                c4147c2 = c4147c;
                z12 = z10;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: U.b
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                        C6517c.m8768a(interfaceC4280i3, c6509l2, c5559t2, mVar3, aVar3, c4147c2, z12, interfaceC2987X1, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= 196608;
        aVar2 = aVar;
        if ((1572864 & i10) == 0) {
            i13 |= 524288;
        }
        i16 = 12582912 | i13;
        if ((100663296 & i10) == 0) {
            i16 = 46137344 | i13;
        }
        if ((805306368 & i10) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            if (c25613qMo31819i.mo31797C(interfaceC21233l2)) {
                i18 = 536870912;
            } else {
                i18 = 268435456;
            }
            i16 |= i18;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((306783379 & i16) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c25613qMo31819i.mo31829s(i16 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 2) != 0) {
                    i16 &= -113;
                    c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                }
                if (i22 != 0) {
                    float f15 = 0;
                    c5559t3 = new C5559T0(f15, f15, f15, f15);
                } else {
                    c5559t3 = c5559t1;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    mVar2 = C5584e.f18974c;
                }
                if (i14 != 0) {
                    aVar2 = InterfaceC4274c.a.f14532m;
                }
                interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C4147C c4147c9 = (C4147C) objMo31795A;
                int i28 = i16 & (-238551041);
                interfaceC4280i5 = interfaceC4280i4;
                c4147c3 = c4147c9;
                interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                i17 = i28;
                z13 = true;
                c5559t4 = c5559t3;
            } else {
                if (i20 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                if ((i11 & 2) != 0) {
                    i16 &= -113;
                    c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                }
                if (i22 != 0) {
                    float f16 = 0;
                    c5559t3 = new C5559T0(f16, f16, f16, f16);
                } else {
                    c5559t3 = c5559t1;
                }
                if ((i11 & 16) != 0) {
                    i16 &= -57345;
                    mVar2 = C5584e.f18974c;
                }
                if (i14 != 0) {
                    aVar2 = InterfaceC4274c.a.f14532m;
                }
                interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                C4147C c4147c10 = (C4147C) objMo31795A;
                int i29 = i16 & (-238551041);
                interfaceC4280i5 = interfaceC4280i4;
                c4147c3 = c4147c10;
                interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                i17 = i29;
                z13 = true;
                c5559t4 = c5559t3;
            }
            C6509L c6509l6 = c6509lM8762a;
            C5584e.m mVar7 = mVar2;
            C4276e.a aVar7 = aVar2;
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C6536v.m8793a(interfaceC4280i5, c6509l6, c5559t4, true, c4147c3, z13, interfaceC2987X0M4818a, aVar7, mVar7, null, null, interfaceC21233l2, c25613q, (i17 & 14) | 24576 | (i17 & 112) | (i17 & 896) | (i17 & 7168) | ((i17 >> 3) & 3670016) | ((i17 << 12) & 1879048192), ((i17 >> 12) & 14) | ((i17 >> 18) & 7168), 6400);
            interfaceC4280i3 = interfaceC4280i5;
            c6509l2 = c6509l6;
            c5559t2 = c5559t4;
            c4147c2 = c4147c3;
            z12 = z13;
            interfaceC2987X1 = interfaceC2987X0M4818a;
            aVar3 = aVar7;
            mVar3 = mVar7;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            interfaceC2987X1 = interfaceC2987X0;
            interfaceC4280i3 = interfaceC4280i2;
            c6509l2 = c6509lM8762a;
            c5559t2 = c5559t1;
            mVar3 = mVar2;
            aVar3 = aVar2;
            c4147c2 = c4147c;
            z12 = z10;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: U.b
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                    C6517c.m8768a(interfaceC4280i3, c6509l2, c5559t2, mVar3, aVar3, c4147c2, z12, interfaceC2987X1, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m8769b(InterfaceC4280i.a aVar, C6509L c6509l, C5559T0 c5559t0, C5584e.e eVar, C4276e.b bVar, C4147C c4147c, boolean z10, InterfaceC2987X0 interfaceC2987X0, InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        C6509L c6509lM8762a;
        int i12;
        int i13;
        C5584e.e eVar2;
        int i14;
        int i15;
        boolean z11;
        C25613q c25613q;
        InterfaceC4280i.a aVar2;
        C4276e.b bVar2;
        C4147C c4147c2;
        boolean z12;
        InterfaceC2987X0 interfaceC2987X1;
        C5584e.e eVar3;
        C25550S0 c25550s0M31919a0;
        InterfaceC2164y interfaceC2164yM3035a;
        boolean zMo31809O;
        Object objMo31795A;
        int i16;
        boolean z13;
        C4276e.b bVar3;
        C4147C c4147c3;
        InterfaceC2987X0 interfaceC2987X0M4818a;
        InterfaceC4280i.a aVar3;
        int i17;
        int i18;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1884325601);
        int i19 = i10 | 6;
        if ((i11 & 2) == 0) {
            c6509lM8762a = c6509l;
            int i20 = c25613qMo31819i.mo31809O(c6509lM8762a) ? 32 : 16;
            i12 = i19 | i20;
            if ((i10 & C13449BR.showDescription) == 0) {
                if (c25613qMo31819i.mo31809O(c5559t0)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            i13 = i12 | 3072;
            if ((i10 & 24576) == 0) {
                if ((i11 & 16) == 0) {
                    eVar2 = eVar;
                    if (c25613qMo31819i.mo31809O(eVar2)) {
                        i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    }
                    i13 |= i17;
                } else {
                    eVar2 = eVar;
                }
                i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
                i13 |= i17;
            } else {
                eVar2 = eVar;
            }
            int i21 = i13 | 46858240;
            if (c25613qMo31819i.mo31797C(interfaceC21233l)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i15 = i21 | i14;
            if ((306783379 & i15) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
                c25613qMo31819i.m31941z0();
                if ((i10 & 1) != 0 || c25613qMo31819i.m31925g0()) {
                    InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
                    if ((i11 & 2) != 0) {
                        c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                        i15 &= -113;
                    }
                    if ((i11 & 16) != 0) {
                        eVar2 = C5584e.f18972a;
                        i15 &= -57345;
                    }
                    C4276e.b bVar4 = InterfaceC4274c.a.f14529j;
                    interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                    zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C4147C(interfaceC2164yM3035a);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    i16 = i15 & (-238551041);
                    z13 = true;
                    bVar3 = bVar4;
                    c4147c3 = (C4147C) objMo31795A;
                    interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                    aVar3 = aVar4;
                } else {
                    c25613qMo31819i.mo31803I();
                    if ((i11 & 2) != 0) {
                        i15 &= -113;
                    }
                    if ((i11 & 16) != 0) {
                        i15 &= -57345;
                    }
                    i16 = i15 & (-238551041);
                    aVar3 = aVar;
                    bVar3 = bVar;
                    c4147c3 = c4147c;
                    z13 = z10;
                    interfaceC2987X0M4818a = interfaceC2987X0;
                }
                C6509L c6509l2 = c6509lM8762a;
                C5584e.e eVar4 = eVar2;
                c25613qMo31819i.m31918Z();
                c25613q = c25613qMo31819i;
                C6536v.m8793a(aVar3, c6509l2, c5559t0, false, c4147c3, z13, interfaceC2987X0M4818a, null, null, bVar3, eVar4, interfaceC21233l, c25613q, (i16 & 112) | 24582 | (i16 & 896) | 1575936, ((i16 >> 6) & 896) | 48 | ((i16 >> 18) & 7168), 1792);
                aVar2 = aVar3;
                c6509lM8762a = c6509l2;
                c4147c2 = c4147c3;
                z12 = z13;
                interfaceC2987X1 = interfaceC2987X0M4818a;
                bVar2 = bVar3;
                eVar3 = eVar4;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                aVar2 = aVar;
                bVar2 = bVar;
                c4147c2 = c4147c;
                z12 = z10;
                interfaceC2987X1 = interfaceC2987X0;
                eVar3 = eVar2;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new C6007a3(aVar2, c6509lM8762a, c5559t0, eVar3, bVar2, c4147c2, z12, interfaceC2987X1, interfaceC21233l, i10, i11);
            }
        }
        c6509lM8762a = c6509l;
        i12 = i19 | i20;
        if ((i10 & C13449BR.showDescription) == 0) {
            if (c25613qMo31819i.mo31809O(c5559t0)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        i13 = i12 | 3072;
        if ((i10 & 24576) == 0) {
            if ((i11 & 16) == 0) {
                eVar2 = eVar;
                if (c25613qMo31819i.mo31809O(eVar2)) {
                    i17 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                }
                i13 |= i17;
            } else {
                eVar2 = eVar;
            }
            i17 = C16311C.ROLE_FLAG_EASY_TO_READ;
            i13 |= i17;
        } else {
            eVar2 = eVar;
        }
        int i22 = i13 | 46858240;
        if (c25613qMo31819i.mo31797C(interfaceC21233l)) {
            i14 = 536870912;
        } else {
            i14 = 268435456;
        }
        i15 = i22 | i14;
        if ((306783379 & i15) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c25613qMo31819i.mo31829s(i15 & 1, z11)) {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) != 0) {
                InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
                if ((i11 & 2) != 0) {
                    c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    i15 &= -113;
                }
                if ((i11 & 16) != 0) {
                    eVar2 = C5584e.f18972a;
                    i15 &= -57345;
                }
                C4276e.b bVar5 = InterfaceC4274c.a.f14529j;
                interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                i16 = i15 & (-238551041);
                z13 = true;
                bVar3 = bVar5;
                c4147c3 = (C4147C) objMo31795A;
                interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                aVar3 = aVar5;
            } else {
                InterfaceC4280i.a aVar6 = InterfaceC4280i.a.f14547a;
                if ((i11 & 2) != 0) {
                    c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                    i15 &= -113;
                }
                if ((i11 & 16) != 0) {
                    eVar2 = C5584e.f18972a;
                    i15 &= -57345;
                }
                C4276e.b bVar6 = InterfaceC4274c.a.f14529j;
                interfaceC2164yM3035a = C1801e1.m3035a(c25613qMo31819i);
                zMo31809O = c25613qMo31819i.mo31809O(interfaceC2164yM3035a);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C4147C(interfaceC2164yM3035a);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                i16 = i15 & (-238551041);
                z13 = true;
                bVar3 = bVar6;
                c4147c3 = (C4147C) objMo31795A;
                interfaceC2987X0M4818a = C2994a1.m4818a(c25613qMo31819i);
                aVar3 = aVar6;
            }
            C6509L c6509l3 = c6509lM8762a;
            C5584e.e eVar5 = eVar2;
            c25613qMo31819i.m31918Z();
            c25613q = c25613qMo31819i;
            C6536v.m8793a(aVar3, c6509l3, c5559t0, false, c4147c3, z13, interfaceC2987X0M4818a, null, null, bVar3, eVar5, interfaceC21233l, c25613q, (i16 & 112) | 24582 | (i16 & 896) | 1575936, ((i16 >> 6) & 896) | 48 | ((i16 >> 18) & 7168), 1792);
            aVar2 = aVar3;
            c6509lM8762a = c6509l3;
            c4147c2 = c4147c3;
            z12 = z13;
            interfaceC2987X1 = interfaceC2987X0M4818a;
            bVar2 = bVar3;
            eVar3 = eVar5;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            aVar2 = aVar;
            bVar2 = bVar;
            c4147c2 = c4147c;
            z12 = z10;
            interfaceC2987X1 = interfaceC2987X0;
            eVar3 = eVar2;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6007a3(aVar2, c6509lM8762a, c5559t0, eVar3, bVar2, c4147c2, z12, interfaceC2987X1, interfaceC21233l, i10, i11);
        }
    }
}
