package com.google.protobuf;

import J3.C1344j;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4899l0<T> implements A0<T> {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int[] f55909r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Unsafe f55910s = R0.j();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f55911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f55912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f55913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f55914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final InterfaceC4889g0 f55915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f55916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f55917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f55919i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f55920j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f55921k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final InterfaceC4903n0 f55922m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final S f55923n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final L0<?, ?> f55924o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AbstractC4920y<?> f55925p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Z f55926q;

    public C4899l0(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC4889g0 interfaceC4889g0, boolean z10, int[] iArr2, int i12, int i13, InterfaceC4903n0 interfaceC4903n0, S s10, L0 l10, AbstractC4920y abstractC4920y, Z z11) {
        this.f55911a = iArr;
        this.f55912b = objArr;
        this.f55913c = i10;
        this.f55914d = i11;
        this.f55917g = interfaceC4889g0 instanceof H;
        this.f55918h = z10;
        this.f55916f = abstractC4920y != null && abstractC4920y.e(interfaceC4889g0);
        this.f55919i = true;
        this.f55920j = iArr2;
        this.f55921k = i12;
        this.l = i13;
        this.f55922m = interfaceC4903n0;
        this.f55923n = s10;
        this.f55924o = l10;
        this.f55925p = abstractC4920y;
        this.f55915e = interfaceC4889g0;
        this.f55926q = z11;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    /* JADX WARN: Code duplicated, block: B:72:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x013d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:81:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0150  */
    /* JADX WARN: Code duplicated, block: B:83:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0157  */
    /* JADX WARN: Code duplicated, block: B:85:0x0161  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:95:0x017c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    public static C4899l0 B(InterfaceC4885e0 interfaceC4885e0, InterfaceC4903n0 interfaceC4903n0, S s10, L0 l10, AbstractC4920y abstractC4920y, Z z10) {
        int i10;
        int i11;
        int[] iArr;
        int[] iArr2;
        Object[] objArr;
        int iM;
        int iE;
        long jM;
        int iM2;
        int iNumberOfTrailingZeros;
        int i12;
        int i13;
        int i14;
        Class<?> type;
        K.e eVar;
        Object obj;
        int i15;
        if (interfaceC4885e0 instanceof x0) {
            throw null;
        }
        F0 f10 = (F0) interfaceC4885e0;
        boolean z11 = f10.f55674a == EnumC4916u0.PROTO3;
        C[] cArr = f10.f55677d;
        if (cArr.length == 0) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = cArr[0].f55622d;
            i11 = cArr[cArr.length - 1].f55622d;
        }
        int length = cArr.length;
        int[] iArr3 = new int[length * 3];
        Object[] objArr2 = new Object[length * 2];
        int i16 = 0;
        int i17 = 0;
        for (C c10 : cArr) {
            E e10 = c10.f55620b;
            if (e10 == E.MAP) {
                i16++;
            } else if (e10.e() >= 18 && c10.f55620b.e() <= 49) {
                i17++;
            }
        }
        int[] iArr4 = i16 > 0 ? new int[i16] : null;
        int[] iArr5 = i17 > 0 ? new int[i17] : null;
        int[] iArr6 = f55909r;
        int[] iArr7 = f10.f55676c;
        if (iArr7 == null) {
            iArr7 = iArr6;
        }
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i18 < cArr.length) {
            C c11 = cArr[i18];
            int i23 = c11.f55622d;
            C[] cArr2 = cArr;
            Field field = c11.f55619a;
            int[] iArr8 = iArr4;
            E e11 = c11.f55620b;
            int[] iArr9 = iArr5;
            C4910r0 c4910r0 = c11.f55627j;
            if (c4910r0 != null) {
                iE = e11.e() + 51;
                iArr = iArr6;
                R0.e eVar2 = R0.f55808c;
                iArr2 = iArr3;
                objArr = objArr2;
                iM = (int) eVar2.m(c4910r0.f56456b);
                jM = eVar2.m(c4910r0.f56455a);
            } else {
                iArr = iArr6;
                iArr2 = iArr3;
                objArr = objArr2;
                R0.e eVar3 = R0.f55808c;
                iM = (int) eVar3.m(field);
                iE = e11.e();
                if (e11.g() || e11.n()) {
                    Field field2 = c11.f55628k;
                    if (field2 == null) {
                        iM2 = 0;
                    } else {
                        jM = eVar3.m(field2);
                    }
                    iNumberOfTrailingZeros = 0;
                } else {
                    Field field3 = c11.f55623e;
                    iM2 = field3 == null ? 1048575 : (int) eVar3.m(field3);
                    iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(c11.f55624f);
                }
                iArr2[i19] = c11.f55622d;
                int i24 = i19 + 1;
                int i25 = iM2;
                if (c11.f55626h) {
                    i12 = 536870912;
                } else {
                    i12 = 0;
                }
                if (c11.f55625g) {
                    i13 = 268435456;
                } else {
                    i13 = 0;
                }
                iArr2[i24] = i12 | i13 | (iE << 20) | iM;
                iArr2[i19 + 2] = (iNumberOfTrailingZeros << 20) | i25;
                i14 = C.a.f55631a[e11.ordinal()];
                if (i14 == 1 && i14 != 2) {
                    type = (i14 == 3 || i14 == 4) ? c11.f55621c : null;
                } else if (field != null) {
                    type = field.getType();
                } else {
                    type = c11.l;
                }
                eVar = c11.f55630y;
                obj = c11.f55629x;
                if (obj != null) {
                    i15 = (i19 / 3) * 2;
                    objArr[i15] = obj;
                    if (type != null) {
                        objArr[i15 + 1] = type;
                    } else if (eVar != null) {
                        objArr[i15 + 1] = eVar;
                    }
                } else if (type != null) {
                    objArr[J3.J.b(i19, 3, 2, 1)] = type;
                } else if (eVar != null) {
                    objArr[J3.J.b(i19, 3, 2, 1)] = eVar;
                }
                if (i20 < iArr7.length && iArr7[i20] == i23) {
                    iArr7[i20] = i19;
                    i20++;
                }
                if (e11 == E.MAP) {
                    iArr8[i21] = i19;
                    i21++;
                } else if (e11.e() < 18 && e11.e() <= 49) {
                    iArr9[i22] = (int) R0.f55808c.m(field);
                    i22++;
                }
                i18++;
                i19 += 3;
                cArr = cArr2;
                iArr4 = iArr8;
                iArr5 = iArr9;
                iArr6 = iArr;
                iArr3 = iArr2;
                objArr2 = objArr;
            }
            iM2 = (int) jM;
            iNumberOfTrailingZeros = 0;
            iArr2[i19] = c11.f55622d;
            int i26 = i19 + 1;
            int i27 = iM2;
            if (c11.f55626h) {
                i12 = 536870912;
            } else {
                i12 = 0;
            }
            if (c11.f55625g) {
                i13 = 268435456;
            } else {
                i13 = 0;
            }
            iArr2[i26] = i12 | i13 | (iE << 20) | iM;
            iArr2[i19 + 2] = (iNumberOfTrailingZeros << 20) | i27;
            i14 = C.a.f55631a[e11.ordinal()];
            if (i14 == 1) {
                if (field != null) {
                    type = field.getType();
                } else {
                    type = c11.l;
                }
            } else if (field != null) {
                type = field.getType();
            } else {
                type = c11.l;
            }
            eVar = c11.f55630y;
            obj = c11.f55629x;
            if (obj != null) {
                i15 = (i19 / 3) * 2;
                objArr[i15] = obj;
                if (type != null) {
                    objArr[i15 + 1] = type;
                } else if (eVar != null) {
                    objArr[i15 + 1] = eVar;
                }
            } else if (type != null) {
                objArr[J3.J.b(i19, 3, 2, 1)] = type;
            } else if (eVar != null) {
                objArr[J3.J.b(i19, 3, 2, 1)] = eVar;
            }
            if (i20 < iArr7.length) {
                iArr7[i20] = i19;
                i20++;
            }
            if (e11 == E.MAP) {
                iArr8[i21] = i19;
                i21++;
            } else if (e11.e() < 18) {
            }
            i18++;
            i19 += 3;
            cArr = cArr2;
            iArr4 = iArr8;
            iArr5 = iArr9;
            iArr6 = iArr;
            iArr3 = iArr2;
            objArr2 = objArr;
        }
        int[] iArr10 = iArr4;
        int[] iArr11 = iArr5;
        int[] iArr12 = iArr6;
        int[] iArr13 = iArr3;
        Object[] objArr3 = objArr2;
        int[] iArr14 = iArr10 == null ? iArr12 : iArr10;
        int[] iArr15 = iArr11 == null ? iArr12 : iArr11;
        int[] iArr16 = new int[iArr7.length + iArr14.length + iArr15.length];
        System.arraycopy(iArr7, 0, iArr16, 0, iArr7.length);
        System.arraycopy(iArr14, 0, iArr16, iArr7.length, iArr14.length);
        System.arraycopy(iArr15, 0, iArr16, iArr7.length + iArr14.length, iArr15.length);
        return new C4899l0(iArr13, objArr3, i10, i11, f10.f55678e, z11, iArr16, iArr7.length, iArr7.length + iArr14.length, interfaceC4903n0, s10, l10, abstractC4920y, z10);
    }

    public static long C(int i10) {
        return i10 & 1048575;
    }

    public static int D(long j10, Object obj) {
        return ((Integer) R0.f55808c.k(j10, obj)).intValue();
    }

    public static long E(long j10, Object obj) {
        return ((Long) R0.f55808c.k(j10, obj)).longValue();
    }

    public static int O(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void S(int i10, Object obj, U0 u9) throws IOException {
        if (obj instanceof String) {
            ((C4898l) u9).f55908a.O(i10, (String) obj);
        } else {
            ((C4898l) u9).b(i10, (AbstractC4890h) obj);
        }
    }

    public static void k(Object obj) {
        if (!s(obj)) {
            throw new IllegalArgumentException(G4.A.b(obj, "Mutating immutable message: "));
        }
    }

    public static boolean s(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((obj instanceof H) && (((H) obj).f55697a & Integer.MIN_VALUE) == 0) ? false : true;
    }

    public static List u(AbstractC4878b abstractC4878b, long j10) {
        return (List) R0.f55808c.k(j10, abstractC4878b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object A(int i10, int i11, Object obj) {
        A0 a0O = o(i11);
        if (!t(i10, i11, obj)) {
            return a0O.d();
        }
        Object object = f55910s.getObject(obj, P(i11) & 1048575);
        if (s(object)) {
            return object;
        }
        Object objD = a0O.d();
        if (object != null) {
            a0O.a(objD, object);
        }
        return objD;
    }

    public final int F(int i10) {
        if (i10 < this.f55913c || i10 > this.f55914d) {
            return -1;
        }
        int i11 = 0;
        int[] iArr = this.f55911a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E> void G(Object obj, long j10, y0 y0Var, A0<E> a10, C4919x c4919x) throws IOException {
        y0Var.J(this.f55923n.c(j10, obj), a10, c4919x);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final <E> void H(Object obj, int i10, y0 y0Var, A0<E> a10, C4919x c4919x) throws IOException {
        y0Var.K(this.f55923n.c(i10 & 1048575, obj), a10, c4919x);
    }

    public final void I(Object obj, int i10, y0 y0Var) throws IOException {
        if ((536870912 & i10) != 0) {
            R0.p(i10 & 1048575, obj, y0Var.I());
        } else if (this.f55917g) {
            R0.p(i10 & 1048575, obj, y0Var.z());
        } else {
            R0.p(i10 & 1048575, obj, y0Var.o());
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void J(Object obj, int i10, y0 y0Var) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        S s10 = this.f55923n;
        if (z10) {
            y0Var.n(s10.c(i10 & 1048575, obj));
        } else {
            y0Var.B(s10.c(i10 & 1048575, obj));
        }
    }

    public final void K(int i10, Object obj) {
        int i11 = this.f55911a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        R0.n((1 << (i11 >>> 20)) | R0.f55808c.i(j10, obj), j10, obj);
    }

    public final void L(int i10, int i11, Object obj) {
        R0.n(i10, this.f55911a[i11 + 2] & 1048575, obj);
    }

    public final void M(T t9, int i10, Object obj) {
        f55910s.putObject(t9, P(i10) & 1048575, obj);
        K(i10, t9);
    }

    public final void N(int i10, int i11, Object obj, Object obj2) {
        f55910s.putObject(obj, P(i11) & 1048575, obj2);
        L(i10, i11, obj);
    }

    public final int P(int i10) {
        return this.f55911a[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    public final void Q(T t9, U0 u9) throws IOException {
        Iterator itP;
        Map.Entry<?, ?> entry;
        boolean z10;
        int i10;
        boolean z11 = this.f55916f;
        AbstractC4920y<?> abstractC4920y = this.f55925p;
        if (z11) {
            D<T> dC = abstractC4920y.c(t9);
            if (dC.f55637a.isEmpty()) {
                itP = null;
                entry = null;
            } else {
                itP = dC.p();
                entry = (Map.Entry) itP.next();
            }
        } else {
            itP = null;
            entry = null;
        }
        int[] iArr = this.f55911a;
        int length = iArr.length;
        Unsafe unsafe = f55910s;
        int i11 = 0;
        int i12 = 1048575;
        int i13 = 0;
        while (i11 < length) {
            int iP = P(i11);
            int i14 = iArr[i11];
            int iO = O(iP);
            Iterator it = itP;
            if (iO <= 17) {
                int i15 = iArr[i11 + 2];
                z10 = true;
                int i16 = i15 & 1048575;
                if (i16 != i12) {
                    i13 = unsafe.getInt(t9, i16);
                    i12 = i16;
                }
                i10 = 1 << (i15 >>> 20);
            } else {
                z10 = true;
                i10 = 0;
            }
            while (entry != null && abstractC4920y.a(entry) <= i14) {
                abstractC4920y.j(u9, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            int i17 = iP & 1048575;
            Map.Entry<?, ?> entry2 = entry;
            int[] iArr2 = iArr;
            long j10 = i17;
            switch (iO) {
                case 0:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).c(i14, R0.f55808c.g(j10, t9));
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 1:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).i(R0.f55808c.h(j10, t9), i14);
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 2:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).l(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 3:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).u(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 4:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).k(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 5:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).g(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 6:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).e(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 7:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).a(i14, R0.f55808c.d(j10, t9));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 8:
                    if ((i10 & i13) != 0) {
                        S(i14, unsafe.getObject(t9, j10), u9);
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 9:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).n(i14, unsafe.getObject(t9, j10), o(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 10:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).b(i14, (AbstractC4890h) unsafe.getObject(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 11:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).t(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 12:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).d(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 13:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).p(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 14:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).q(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 15:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).r(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 16:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).s(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 17:
                    if ((i10 & i13) != 0) {
                        ((C4898l) u9).j(i14, unsafe.getObject(t9, j10), o(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 18:
                    B0.E(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 19:
                    B0.I(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 20:
                    B0.L(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 21:
                    B0.T(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 22:
                    B0.K(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 23:
                    B0.H(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 24:
                    B0.G(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 25:
                    B0.C(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 26:
                    B0.R(iArr2[i11], (List) unsafe.getObject(t9, j10), u9);
                    break;
                case 27:
                    B0.M(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, o(i11));
                    break;
                case 28:
                    B0.D(iArr2[i11], (List) unsafe.getObject(t9, j10), u9);
                    break;
                case 29:
                    B0.S(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 30:
                    B0.F(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 31:
                    B0.N(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 32:
                    B0.O(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 33:
                    B0.P(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 34:
                    B0.Q(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itP = it;
                    entry = entry2;
                    break;
                case 35:
                    B0.E(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 36:
                    B0.I(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 37:
                    B0.L(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 38:
                    B0.T(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 39:
                    B0.K(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 40:
                    B0.H(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 41:
                    B0.G(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 42:
                    B0.C(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 43:
                    B0.S(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 44:
                    B0.F(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 45:
                    B0.N(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 46:
                    B0.O(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 47:
                    B0.P(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 48:
                    B0.Q(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, z10);
                    break;
                case 49:
                    B0.J(iArr2[i11], (List) unsafe.getObject(t9, j10), u9, o(i11));
                    break;
                case 50:
                    R(u9, i14, unsafe.getObject(t9, j10), i11);
                    break;
                case 51:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).c(i14, ((Double) R0.f55808c.k(j10, t9)).doubleValue());
                    }
                    break;
                case 52:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).i(((Float) R0.f55808c.k(j10, t9)).floatValue(), i14);
                    }
                    break;
                case 53:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).l(i14, E(j10, t9));
                    }
                    break;
                case 54:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).u(i14, E(j10, t9));
                    }
                    break;
                case 55:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).k(i14, D(j10, t9));
                    }
                    break;
                case 56:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).g(i14, E(j10, t9));
                    }
                    break;
                case 57:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).e(i14, D(j10, t9));
                    }
                    break;
                case 58:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).a(i14, ((Boolean) R0.f55808c.k(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (t(i14, i11, t9)) {
                        S(i14, unsafe.getObject(t9, j10), u9);
                    }
                    break;
                case 60:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).n(i14, unsafe.getObject(t9, j10), o(i11));
                    }
                    break;
                case 61:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).b(i14, (AbstractC4890h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).t(i14, D(j10, t9));
                    }
                    break;
                case 63:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).d(i14, D(j10, t9));
                    }
                    break;
                case 64:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).p(i14, D(j10, t9));
                    }
                    break;
                case 65:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).q(i14, E(j10, t9));
                    }
                    break;
                case 66:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).r(i14, D(j10, t9));
                    }
                    break;
                case 67:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).s(i14, E(j10, t9));
                    }
                    break;
                case 68:
                    if (t(i14, i11, t9)) {
                        ((C4898l) u9).j(i14, unsafe.getObject(t9, j10), o(i11));
                    }
                    break;
            }
            i11 += 3;
            iArr = iArr2;
            itP = it;
            entry = entry2;
        }
        Iterator it2 = itP;
        while (entry != null) {
            abstractC4920y.j(u9, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        L0<?, ?> l10 = this.f55924o;
        l10.s(l10.g(t9), u9);
    }

    public final <K, V> void R(U0 u9, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objN = n(i11);
            Z z10 = this.f55926q;
            z10.b(objN);
            Map<?, ?> mapD = z10.d(obj);
            AbstractC4896k abstractC4896k = ((C4898l) u9).f55908a;
            abstractC4896k.getClass();
            Iterator<Map.Entry<?, ?>> it = mapD.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                abstractC4896k.Q(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.protobuf.A0
    public final void a(T t9, T t10) {
        T t11;
        k(t9);
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f55911a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = B0.f55615a;
                L0<?, ?> l10 = this.f55924o;
                l10.o(t12, l10.k(l10.g(t12), l10.g(t10)));
                if (this.f55916f) {
                    B0.z(this.f55925p, t12, t10);
                    return;
                }
                return;
            }
            int iP = P(i10);
            long j10 = 1048575 & iP;
            int i11 = iArr[i10];
            switch (O(iP)) {
                case 0:
                    if (!r(i10, t10)) {
                        t11 = t9;
                    } else {
                        R0.e eVar = R0.f55808c;
                        t11 = t9;
                        eVar.p(t11, j10, eVar.g(j10, t10));
                        K(i10, t11);
                    }
                    break;
                case 1:
                    if (r(i10, t10)) {
                        R0.e eVar2 = R0.f55808c;
                        eVar2.q(t9, j10, eVar2.h(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (r(i10, t10)) {
                        R0.o(t9, j10, R0.f55808c.j(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (r(i10, t10)) {
                        R0.o(t9, j10, R0.f55808c.j(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (r(i10, t10)) {
                        R0.o(t9, j10, R0.f55808c.j(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (r(i10, t10)) {
                        R0.e eVar3 = R0.f55808c;
                        eVar3.n(eVar3.d(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (r(i10, t10)) {
                        R0.p(j10, t9, R0.f55808c.k(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    x(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (r(i10, t10)) {
                        R0.p(j10, t9, R0.f55808c.k(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (r(i10, t10)) {
                        R0.o(t9, j10, R0.f55808c.j(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (r(i10, t10)) {
                        R0.n(R0.f55808c.i(j10, t10), j10, t9);
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (r(i10, t10)) {
                        R0.o(t9, j10, R0.f55808c.j(j10, t10));
                        K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    x(t9, i10, t10);
                    t11 = t9;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f55923n.b(j10, t9, t10);
                    t11 = t9;
                    break;
                case 50:
                    Class<?> cls2 = B0.f55615a;
                    R0.e eVar4 = R0.f55808c;
                    R0.p(j10, t9, this.f55926q.a(eVar4.k(j10, t9), eVar4.k(j10, t10)));
                    t11 = t9;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (t(i11, i10, t10)) {
                        R0.p(j10, t9, R0.f55808c.k(j10, t10));
                        L(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    y(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (t(i11, i10, t10)) {
                        R0.p(j10, t9, R0.f55808c.k(j10, t10));
                        L(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    y(t9, i10, t10);
                    t11 = t9;
                    break;
                default:
                    t11 = t9;
                    break;
            }
            i10 += 3;
            t9 = t11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.A0
    public final void b(T t9) {
        if (s(t9)) {
            if (t9 instanceof H) {
                H h3 = (H) t9;
                h3.setMemoizedSerializedSize(Log.LOG_LEVEL_OFF);
                h3.memoizedHashCode = 0;
                h3.f55697a = Integer.MAX_VALUE & h3.f55697a;
            }
            int length = this.f55911a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iP = P(i10);
                long j10 = 1048575 & iP;
                int iO = O(iP);
                if (iO != 9) {
                    switch (iO) {
                        case 17:
                            if (r(i10, t9)) {
                                o(i10).b(f55910s.getObject(t9, j10));
                            }
                            break;
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            this.f55923n.a(j10, t9);
                            break;
                        case 50:
                            Unsafe unsafe = f55910s;
                            Object object = unsafe.getObject(t9, j10);
                            if (object != null) {
                                unsafe.putObject(t9, j10, this.f55926q.e(object));
                            }
                            break;
                    }
                } else if (r(i10, t9)) {
                    o(i10).b(f55910s.getObject(t9, j10));
                }
            }
            this.f55924o.j(t9);
            if (this.f55916f) {
                this.f55925p.f(t9);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:77:0x0102 A[EDGE_INSN: B:77:0x0102->B:70:0x0102 BREAK  A[LOOP:0: B:3:0x0007->B:65:0x00ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.A0
    public final boolean c(T t9) {
        int iO;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            boolean zR = true;
            if (i11 < this.f55921k) {
                int i13 = this.f55920j[i11];
                int[] iArr = this.f55911a;
                int i14 = iArr[i13];
                int iP = P(i13);
                int i15 = iArr[i13 + 2];
                int i16 = i15 & 1048575;
                int i17 = 1 << (i15 >>> 20);
                if (i16 != i10) {
                    if (i16 != 1048575) {
                        i12 = f55910s.getInt(t9, i16);
                    }
                    i10 = i16;
                }
                if ((268435456 & iP) == 0) {
                    iO = O(iP);
                    if (iO != 9 || iO == 17) {
                        if (i10 == 1048575) {
                            zR = r(i13, t9);
                        } else if ((i17 & i12) == 0) {
                            zR = false;
                        }
                        if (zR) {
                            if (!o(i13).c(R0.f55808c.k(iP & 1048575, t9))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i11++;
                    } else {
                        if (iO != 27) {
                            if (iO == 60 || iO == 68) {
                                if (t(i14, i13, t9)) {
                                    if (!o(i13).c(R0.f55808c.k(iP & 1048575, t9))) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (iO != 49) {
                                if (iO != 50) {
                                    continue;
                                } else {
                                    Object objK = R0.f55808c.k(iP & 1048575, t9);
                                    Z z10 = this.f55926q;
                                    if (!z10.d(objK).isEmpty()) {
                                        z10.b(n(i13));
                                        throw null;
                                    }
                                }
                            }
                            i11++;
                        }
                        List list = (List) R0.f55808c.k(iP & 1048575, t9);
                        if (list.isEmpty()) {
                            continue;
                        } else {
                            A0 a0O = o(i13);
                            for (int i18 = 0; i18 < list.size(); i18++) {
                                if (!a0O.c(list.get(i18))) {
                                    break loop0;
                                }
                            }
                        }
                        i11++;
                    }
                } else {
                    if (!(i10 == 1048575 ? r(i13, t9) : (i12 & i17) != 0)) {
                        break;
                    }
                    iO = O(iP);
                    if (iO != 9) {
                    }
                    if (i10 == 1048575) {
                        zR = r(i13, t9);
                    } else if ((i17 & i12) == 0) {
                        zR = false;
                    }
                    if (zR) {
                        if (!o(i13).c(R0.f55808c.k(iP & 1048575, t9))) {
                            break;
                            break;
                        }
                    } else {
                        continue;
                    }
                    i11++;
                }
            } else if (!this.f55916f || this.f55925p.c(t9).m()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.A0
    public final T d() {
        return (T) this.f55922m.a(this.f55915e);
    }

    /* JADX WARN: Code duplicated, block: B:187:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    @Override // com.google.protobuf.A0
    public final void e(T t9, U0 u9) throws IOException {
        Iterator itP;
        Map.Entry<?, ?> entry;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        Map.Entry<?, ?> entry2;
        Iterator it;
        C4898l c4898l = (C4898l) u9;
        c4898l.getClass();
        U0.a aVar = U0.a.ASCENDING;
        U0.a aVar2 = U0.a.DESCENDING;
        int[] iArr = this.f55911a;
        AbstractC4920y<?> abstractC4920y = this.f55925p;
        boolean z12 = this.f55916f;
        L0<?, ?> l10 = this.f55924o;
        int i12 = 1048575;
        boolean z13 = true;
        if (aVar == aVar2) {
            l10.s(l10.g(t9), u9);
            if (z12) {
                D<T> dC = abstractC4920y.c(t9);
                if (dC.f55637a.isEmpty()) {
                    entry2 = null;
                    it = null;
                } else {
                    boolean z14 = dC.f55639c;
                    E0<T, Object> e10 = dC.f55637a;
                    if (z14) {
                        if (e10.f55656g == null) {
                            e10.f55656g = new E0.b();
                        }
                        it = new N.b(e10.f55656g.iterator());
                    } else {
                        if (e10.f55656g == null) {
                            e10.f55656g = new E0.b();
                        }
                        it = e10.f55656g.iterator();
                    }
                    entry2 = (Map.Entry) it.next();
                }
            } else {
                entry2 = null;
                it = null;
            }
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iP = P(length);
                int i13 = iArr[length];
                while (entry2 != null && abstractC4920y.a(entry2) > i13) {
                    abstractC4920y.j(u9, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch (O(iP)) {
                    case 0:
                        if (r(length, t9)) {
                            c4898l.c(i13, R0.f55808c.g(iP & 1048575, t9));
                        }
                        break;
                    case 1:
                        if (r(length, t9)) {
                            c4898l.i(R0.f55808c.h(iP & 1048575, t9), i13);
                        }
                        break;
                    case 2:
                        if (r(length, t9)) {
                            c4898l.l(i13, R0.f55808c.j(iP & 1048575, t9));
                        }
                        break;
                    case 3:
                        if (r(length, t9)) {
                            c4898l.u(i13, R0.f55808c.j(iP & 1048575, t9));
                        }
                        break;
                    case 4:
                        if (r(length, t9)) {
                            c4898l.k(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 5:
                        if (r(length, t9)) {
                            c4898l.g(i13, R0.f55808c.j(iP & 1048575, t9));
                        }
                        break;
                    case 6:
                        if (r(length, t9)) {
                            c4898l.e(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 7:
                        if (r(length, t9)) {
                            c4898l.a(i13, R0.f55808c.d(iP & 1048575, t9));
                        }
                        break;
                    case 8:
                        if (r(length, t9)) {
                            S(i13, R0.f55808c.k(iP & 1048575, t9), u9);
                        }
                        break;
                    case 9:
                        if (r(length, t9)) {
                            c4898l.n(i13, R0.f55808c.k(iP & 1048575, t9), o(length));
                        }
                        break;
                    case 10:
                        if (r(length, t9)) {
                            c4898l.b(i13, (AbstractC4890h) R0.f55808c.k(iP & 1048575, t9));
                        }
                        break;
                    case 11:
                        if (r(length, t9)) {
                            c4898l.t(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 12:
                        if (r(length, t9)) {
                            c4898l.d(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 13:
                        if (r(length, t9)) {
                            c4898l.p(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 14:
                        if (r(length, t9)) {
                            c4898l.q(i13, R0.f55808c.j(iP & 1048575, t9));
                        }
                        break;
                    case 15:
                        if (r(length, t9)) {
                            c4898l.r(i13, R0.f55808c.i(iP & 1048575, t9));
                        }
                        break;
                    case 16:
                        if (r(length, t9)) {
                            c4898l.s(i13, R0.f55808c.j(iP & 1048575, t9));
                        }
                        break;
                    case 17:
                        if (r(length, t9)) {
                            c4898l.j(i13, R0.f55808c.k(iP & 1048575, t9), o(length));
                        }
                        break;
                    case 18:
                        B0.E(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 19:
                        B0.I(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 20:
                        B0.L(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 21:
                        B0.T(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 22:
                        B0.K(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 23:
                        B0.H(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 24:
                        B0.G(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 25:
                        B0.C(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 26:
                        B0.R(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9);
                        break;
                    case 27:
                        B0.M(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, o(length));
                        break;
                    case 28:
                        B0.D(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9);
                        break;
                    case 29:
                        B0.S(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 30:
                        B0.F(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 31:
                        B0.N(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 32:
                        B0.O(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 33:
                        B0.P(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 34:
                        B0.Q(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, false);
                        break;
                    case 35:
                        B0.E(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 36:
                        B0.I(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 37:
                        B0.L(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 38:
                        B0.T(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 39:
                        B0.K(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 40:
                        B0.H(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 41:
                        B0.G(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 42:
                        B0.C(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 43:
                        B0.S(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 44:
                        B0.F(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 45:
                        B0.N(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 46:
                        B0.O(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 47:
                        B0.P(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 48:
                        B0.Q(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, true);
                        break;
                    case 49:
                        B0.J(iArr[length], (List) R0.f55808c.k(iP & 1048575, t9), u9, o(length));
                        break;
                    case 50:
                        R(u9, i13, R0.f55808c.k(iP & 1048575, t9), length);
                        break;
                    case 51:
                        if (t(i13, length, t9)) {
                            c4898l.c(i13, ((Double) R0.f55808c.k(iP & 1048575, t9)).doubleValue());
                        }
                        break;
                    case 52:
                        if (t(i13, length, t9)) {
                            c4898l.i(((Float) R0.f55808c.k(iP & 1048575, t9)).floatValue(), i13);
                        }
                        break;
                    case 53:
                        if (t(i13, length, t9)) {
                            c4898l.l(i13, E(iP & 1048575, t9));
                        }
                        break;
                    case 54:
                        if (t(i13, length, t9)) {
                            c4898l.u(i13, E(iP & 1048575, t9));
                        }
                        break;
                    case 55:
                        if (t(i13, length, t9)) {
                            c4898l.k(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 56:
                        if (t(i13, length, t9)) {
                            c4898l.g(i13, E(iP & 1048575, t9));
                        }
                        break;
                    case 57:
                        if (t(i13, length, t9)) {
                            c4898l.e(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 58:
                        if (t(i13, length, t9)) {
                            c4898l.a(i13, ((Boolean) R0.f55808c.k(iP & 1048575, t9)).booleanValue());
                        }
                        break;
                    case 59:
                        if (t(i13, length, t9)) {
                            S(i13, R0.f55808c.k(iP & 1048575, t9), u9);
                        }
                        break;
                    case 60:
                        if (t(i13, length, t9)) {
                            c4898l.n(i13, R0.f55808c.k(iP & 1048575, t9), o(length));
                        }
                        break;
                    case 61:
                        if (t(i13, length, t9)) {
                            c4898l.b(i13, (AbstractC4890h) R0.f55808c.k(iP & 1048575, t9));
                        }
                        break;
                    case 62:
                        if (t(i13, length, t9)) {
                            c4898l.t(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 63:
                        if (t(i13, length, t9)) {
                            c4898l.d(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 64:
                        if (t(i13, length, t9)) {
                            c4898l.p(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 65:
                        if (t(i13, length, t9)) {
                            c4898l.q(i13, E(iP & 1048575, t9));
                        }
                        break;
                    case 66:
                        if (t(i13, length, t9)) {
                            c4898l.r(i13, D(iP & 1048575, t9));
                        }
                        break;
                    case 67:
                        if (t(i13, length, t9)) {
                            c4898l.s(i13, E(iP & 1048575, t9));
                        }
                        break;
                    case 68:
                        if (t(i13, length, t9)) {
                            c4898l.j(i13, R0.f55808c.k(iP & 1048575, t9), o(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                abstractC4920y.j(u9, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            return;
        }
        if (!this.f55918h) {
            Q(t9, u9);
            return;
        }
        if (z12) {
            D<T> dC2 = abstractC4920y.c(t9);
            if (dC2.f55637a.isEmpty()) {
                itP = null;
                entry = null;
            } else {
                itP = dC2.p();
                entry = (Map.Entry) itP.next();
            }
        } else {
            itP = null;
            entry = null;
        }
        int length2 = iArr.length;
        int i14 = 0;
        while (i14 < length2) {
            int iP2 = P(i14);
            int i15 = iArr[i14];
            while (true) {
                i10 = i12;
                if (entry != null && abstractC4920y.a(entry) <= i15) {
                    abstractC4920y.j(u9, entry);
                    entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
                    i12 = i10;
                }
            }
            switch (O(iP2)) {
                case 0:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.c(i15, R0.f55808c.g(iP2 & i10, t9));
                    }
                    break;
                case 1:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.i(R0.f55808c.h(iP2 & i10, t9), i15);
                    }
                    break;
                case 2:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.l(i15, R0.f55808c.j(iP2 & i10, t9));
                    }
                    break;
                case 3:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.u(i15, R0.f55808c.j(iP2 & i10, t9));
                    }
                    break;
                case 4:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.k(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 5:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.g(i15, R0.f55808c.j(iP2 & i10, t9));
                    }
                    break;
                case 6:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.e(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 7:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.a(i15, R0.f55808c.d(iP2 & i10, t9));
                    }
                    break;
                case 8:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        S(i15, R0.f55808c.k(iP2 & i10, t9), u9);
                    }
                    break;
                case 9:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.n(i15, R0.f55808c.k(iP2 & i10, t9), o(i11));
                    }
                    break;
                case 10:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.b(i15, (AbstractC4890h) R0.f55808c.k(iP2 & i10, t9));
                    }
                    break;
                case 11:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.t(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 12:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.d(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 13:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.p(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 14:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.q(i15, R0.f55808c.j(iP2 & i10, t9));
                    }
                    break;
                case 15:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.r(i15, R0.f55808c.i(iP2 & i10, t9));
                    }
                    break;
                case 16:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.s(i15, R0.f55808c.j(iP2 & i10, t9));
                    }
                    break;
                case 17:
                    z10 = z13;
                    i11 = i14;
                    if (r(i11, t9)) {
                        c4898l.j(i15, R0.f55808c.k(iP2 & i10, t9), o(i11));
                    }
                    break;
                case 18:
                    i11 = i14;
                    B0.E(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 19:
                    i11 = i14;
                    B0.I(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 20:
                    i11 = i14;
                    B0.L(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 21:
                    i11 = i14;
                    B0.T(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 22:
                    i11 = i14;
                    B0.K(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 23:
                    i11 = i14;
                    B0.H(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 24:
                    i11 = i14;
                    B0.G(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 25:
                    i11 = i14;
                    B0.C(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 26:
                    i11 = i14;
                    B0.R(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9);
                    z10 = true;
                    break;
                case 27:
                    i11 = i14;
                    B0.M(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, o(i11));
                    z10 = true;
                    break;
                case 28:
                    i11 = i14;
                    B0.D(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9);
                    z10 = true;
                    break;
                case 29:
                    i11 = i14;
                    B0.S(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 30:
                    i11 = i14;
                    B0.F(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 31:
                    i11 = i14;
                    B0.N(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 32:
                    i11 = i14;
                    B0.O(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 33:
                    i11 = i14;
                    B0.P(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = true;
                    break;
                case 34:
                    boolean z15 = z13;
                    i11 = i14;
                    B0.Q(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, false);
                    z10 = z15;
                    break;
                case 35:
                    z11 = z13;
                    i11 = i14;
                    B0.E(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 36:
                    z11 = z13;
                    i11 = i14;
                    B0.I(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 37:
                    z11 = z13;
                    i11 = i14;
                    B0.L(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 38:
                    z11 = z13;
                    i11 = i14;
                    B0.T(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 39:
                    z11 = z13;
                    i11 = i14;
                    B0.K(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 40:
                    z11 = z13;
                    i11 = i14;
                    B0.H(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 41:
                    z11 = z13;
                    i11 = i14;
                    B0.G(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 42:
                    z11 = z13;
                    i11 = i14;
                    B0.C(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 43:
                    z11 = z13;
                    i11 = i14;
                    B0.S(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 44:
                    z11 = z13;
                    i11 = i14;
                    B0.F(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 45:
                    z11 = z13;
                    i11 = i14;
                    B0.N(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 46:
                    z11 = z13;
                    i11 = i14;
                    B0.O(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 47:
                    z11 = z13;
                    i11 = i14;
                    B0.P(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, z11);
                    z10 = z11;
                    break;
                case 48:
                    i11 = i14;
                    z11 = true;
                    B0.Q(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, true);
                    z10 = z11;
                    break;
                case 49:
                    i11 = i14;
                    B0.J(iArr[i11], (List) R0.f55808c.k(iP2 & i10, t9), u9, o(i11));
                    z10 = true;
                    break;
                case 50:
                    i11 = i14;
                    R(u9, i15, R0.f55808c.k(iP2 & i10, t9), i11);
                    z10 = true;
                    break;
                case 51:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.c(i15, ((Double) R0.f55808c.k(iP2 & i10, t9)).doubleValue());
                    }
                    z10 = true;
                    break;
                case 52:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.i(((Float) R0.f55808c.k(iP2 & i10, t9)).floatValue(), i15);
                    }
                    z10 = true;
                    break;
                case 53:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.l(i15, E(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 54:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.u(i15, E(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 55:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.k(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 56:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.g(i15, E(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 57:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.e(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 58:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.a(i15, ((Boolean) R0.f55808c.k(iP2 & i10, t9)).booleanValue());
                    }
                    z10 = true;
                    break;
                case 59:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        S(i15, R0.f55808c.k(iP2 & i10, t9), u9);
                    }
                    z10 = true;
                    break;
                case 60:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.n(i15, R0.f55808c.k(iP2 & i10, t9), o(i11));
                    }
                    z10 = true;
                    break;
                case 61:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.b(i15, (AbstractC4890h) R0.f55808c.k(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 62:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.t(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 63:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.d(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 64:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.p(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 65:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.q(i15, E(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 66:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.r(i15, D(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 67:
                    i11 = i14;
                    if (t(i15, i11, t9)) {
                        c4898l.s(i15, E(iP2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 68:
                    if (t(i15, i14, t9)) {
                        i11 = i14;
                        c4898l.j(i15, R0.f55808c.k(iP2 & i10, t9), o(i11));
                    } else {
                        i11 = i14;
                    }
                    z10 = true;
                    break;
                default:
                    z10 = z13;
                    i11 = i14;
                    break;
            }
            i14 = i11 + 3;
            i12 = i10;
            z13 = z10;
        }
        while (entry != null) {
            abstractC4920y.j(u9, entry);
            entry = itP.hasNext() ? (Map.Entry) itP.next() : null;
        }
        l10.s(l10.g(t9), u9);
    }

    @Override // com.google.protobuf.A0
    public final int f(AbstractC4878b abstractC4878b) {
        return this.f55918h ? q(abstractC4878b) : p(abstractC4878b);
    }

    @Override // com.google.protobuf.A0
    public final void g(T t9, y0 y0Var, C4919x c4919x) throws IOException {
        c4919x.getClass();
        k(t9);
        v(this.f55924o, this.f55925p, t9, y0Var, c4919x);
    }

    @Override // com.google.protobuf.A0
    public final int h(H h3) {
        int i10;
        int iC;
        int[] iArr = this.f55911a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iP = P(i12);
            int i13 = iArr[i12];
            long j10 = 1048575 & iP;
            int iHashCode = 37;
            switch (O(iP)) {
                case 0:
                    i10 = i11 * 53;
                    iC = K.c(Double.doubleToLongBits(R0.f55808c.g(j10, h3)));
                    i11 = iC + i10;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iC = Float.floatToIntBits(R0.f55808c.h(j10, h3));
                    i11 = iC + i10;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iC = K.c(R0.f55808c.j(j10, h3));
                    i11 = iC + i10;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iC = K.c(R0.f55808c.j(j10, h3));
                    i11 = iC + i10;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iC = K.c(R0.f55808c.j(j10, h3));
                    i11 = iC + i10;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iC = K.b(R0.f55808c.d(j10, h3));
                    i11 = iC + i10;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iC = ((String) R0.f55808c.k(j10, h3)).hashCode();
                    i11 = iC + i10;
                    break;
                case 9:
                    Object objK = R0.f55808c.k(j10, h3);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iC = R0.f55808c.k(j10, h3).hashCode();
                    i11 = iC + i10;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iC = K.c(R0.f55808c.j(j10, h3));
                    i11 = iC + i10;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iC = R0.f55808c.i(j10, h3);
                    i11 = iC + i10;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iC = K.c(R0.f55808c.j(j10, h3));
                    i11 = iC + i10;
                    break;
                case 17:
                    Object objK2 = R0.f55808c.k(j10, h3);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iC = R0.f55808c.k(j10, h3).hashCode();
                    i11 = iC + i10;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iC = R0.f55808c.k(j10, h3).hashCode();
                    i11 = iC + i10;
                    break;
                case 51:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(Double.doubleToLongBits(((Double) R0.f55808c.k(j10, h3)).doubleValue()));
                        i11 = iC + i10;
                    }
                    break;
                case 52:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = Float.floatToIntBits(((Float) R0.f55808c.k(j10, h3)).floatValue());
                        i11 = iC + i10;
                    }
                    break;
                case 53:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(E(j10, h3));
                        i11 = iC + i10;
                    }
                    break;
                case 54:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(E(j10, h3));
                        i11 = iC + i10;
                    }
                    break;
                case 55:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 56:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(E(j10, h3));
                        i11 = iC + i10;
                    }
                    break;
                case 57:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 58:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.b(((Boolean) R0.f55808c.k(j10, h3)).booleanValue());
                        i11 = iC + i10;
                    }
                    break;
                case 59:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = ((String) R0.f55808c.k(j10, h3)).hashCode();
                        i11 = iC + i10;
                    }
                    break;
                case 60:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = R0.f55808c.k(j10, h3).hashCode();
                        i11 = iC + i10;
                    }
                    break;
                case 61:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = R0.f55808c.k(j10, h3).hashCode();
                        i11 = iC + i10;
                    }
                    break;
                case 62:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 63:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 64:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 65:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(E(j10, h3));
                        i11 = iC + i10;
                    }
                    break;
                case 66:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = D(j10, h3);
                        i11 = iC + i10;
                    }
                    break;
                case 67:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = K.c(E(j10, h3));
                        i11 = iC + i10;
                    }
                    break;
                case 68:
                    if (t(i13, i12, h3)) {
                        i10 = i11 * 53;
                        iC = R0.f55808c.k(j10, h3).hashCode();
                        i11 = iC + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f55924o.g(h3).hashCode() + (i11 * 53);
        if (!this.f55916f) {
            return iHashCode2;
        }
        return this.f55925p.c(h3).f55637a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.protobuf.A0
    public final boolean i(H h3, H h10) {
        int[] iArr = this.f55911a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zA = true;
            if (i10 < length) {
                int iP = P(i10);
                long j10 = iP & 1048575;
                switch (O(iP)) {
                    case 0:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar = R0.f55808c;
                            if (Double.doubleToLongBits(eVar.g(j10, h3)) != Double.doubleToLongBits(eVar.g(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar2 = R0.f55808c;
                            if (Float.floatToIntBits(eVar2.h(j10, h3)) != Float.floatToIntBits(eVar2.h(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar3 = R0.f55808c;
                            if (eVar3.j(j10, h3) != eVar3.j(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 3:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar4 = R0.f55808c;
                            if (eVar4.j(j10, h3) != eVar4.j(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 4:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar5 = R0.f55808c;
                            if (eVar5.i(j10, h3) != eVar5.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 5:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar6 = R0.f55808c;
                            if (eVar6.j(j10, h3) != eVar6.j(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 6:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar7 = R0.f55808c;
                            if (eVar7.i(j10, h3) != eVar7.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 7:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar8 = R0.f55808c;
                            if (eVar8.d(j10, h3) != eVar8.d(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar9 = R0.f55808c;
                            if (!B0.A(eVar9.k(j10, h3), eVar9.k(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 9:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar10 = R0.f55808c;
                            if (!B0.A(eVar10.k(j10, h3), eVar10.k(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 10:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar11 = R0.f55808c;
                            if (!B0.A(eVar11.k(j10, h3), eVar11.k(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 11:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar12 = R0.f55808c;
                            if (eVar12.i(j10, h3) != eVar12.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 12:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar13 = R0.f55808c;
                            if (eVar13.i(j10, h3) != eVar13.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 13:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar14 = R0.f55808c;
                            if (eVar14.i(j10, h3) != eVar14.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 14:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar15 = R0.f55808c;
                            if (eVar15.j(j10, h3) != eVar15.j(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 15:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar16 = R0.f55808c;
                            if (eVar16.i(j10, h3) != eVar16.i(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 16:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar17 = R0.f55808c;
                            if (eVar17.j(j10, h3) != eVar17.j(j10, h10)) {
                                zA = false;
                            }
                        }
                        break;
                    case 17:
                        if (!j(h3, h10, i10)) {
                            zA = false;
                        } else {
                            R0.e eVar18 = R0.f55808c;
                            if (!B0.A(eVar18.k(j10, h3), eVar18.k(j10, h10))) {
                                zA = false;
                            }
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        R0.e eVar19 = R0.f55808c;
                        zA = B0.A(eVar19.k(j10, h3), eVar19.k(j10, h10));
                        break;
                    case 50:
                        R0.e eVar20 = R0.f55808c;
                        zA = B0.A(eVar20.k(j10, h3), eVar20.k(j10, h10));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j11 = iArr[i10 + 2] & 1048575;
                        R0.e eVar21 = R0.f55808c;
                        if (eVar21.i(j11, h3) != eVar21.i(j11, h10) || !B0.A(eVar21.k(j10, h3), eVar21.k(j10, h10))) {
                            zA = false;
                        }
                        break;
                }
                if (zA) {
                    i10 += 3;
                }
            } else {
                L0<?, ?> l10 = this.f55924o;
                if (l10.g(h3).equals(l10.g(h10))) {
                    if (!this.f55916f) {
                        return true;
                    }
                    AbstractC4920y<?> abstractC4920y = this.f55925p;
                    return abstractC4920y.c(h3).equals(abstractC4920y.c(h10));
                }
            }
        }
        return false;
    }

    public final boolean j(H h3, H h10, int i10) {
        return r(i10, h3) == r(i10, h10);
    }

    public final void l(Object obj, int i10, Object obj2, L0 l10, Object obj3) {
        K.e eVarM;
        int i11 = this.f55911a[i10];
        Object objK = R0.f55808c.k(P(i10) & 1048575, obj);
        if (objK == null || (eVarM = m(i10)) == null) {
            return;
        }
        Z z10 = this.f55926q;
        Map<?, ?> mapC = z10.c(objK);
        z10.b(n(i10));
        for (Map.Entry<?, ?> entry : mapC.entrySet()) {
            if (!eVarM.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    l10.f(obj3);
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    public final K.e m(int i10) {
        return (K.e) this.f55912b[J3.J.b(i10, 3, 2, 1)];
    }

    public final Object n(int i10) {
        return this.f55912b[(i10 / 3) * 2];
    }

    public final A0 o(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f55912b;
        A0 a10 = (A0) objArr[i11];
        if (a10 != null) {
            return a10;
        }
        A0<T> a0A = v0.f56475c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a0A;
        return a0A;
    }

    public final int p(AbstractC4878b abstractC4878b) {
        int i10;
        int i11;
        int iE;
        int iQ;
        int iP;
        int iC;
        int iQ2;
        int iQ3;
        int iQ4;
        int iS;
        int iQ5;
        int iU;
        int iJ;
        Unsafe unsafe = f55910s;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int iB = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f55911a;
            if (i14 >= iArr.length) {
                L0<?, ?> l10 = this.f55924o;
                int iH = l10.h(l10.g(abstractC4878b)) + iB;
                return this.f55916f ? this.f55925p.c(abstractC4878b).k() + iH : iH;
            }
            int iP2 = P(i14);
            int i16 = iArr[i14];
            int iO = O(iP2);
            boolean z10 = this.f55919i;
            if (iO <= 17) {
                i10 = iArr[i14 + 2];
                int i17 = i10 & i12;
                i11 = 1 << (i10 >>> 20);
                if (i17 != i13) {
                    i15 = unsafe.getInt(abstractC4878b, i17);
                    i13 = i17;
                }
            } else {
                i10 = (!z10 || iO < E.DOUBLE_LIST_PACKED.e() || iO > E.SINT64_LIST_PACKED.e()) ? 0 : iArr[i14 + 2] & i12;
                i11 = 0;
            }
            long j10 = iP2 & i12;
            switch (iO) {
                case 0:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.e(i16);
                        iB += iE;
                    }
                    break;
                case 1:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.i(i16);
                        iB += iE;
                    }
                    break;
                case 2:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.m(i16, unsafe.getLong(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 3:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.t(i16, unsafe.getLong(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 4:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.k(i16, unsafe.getInt(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 5:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.h(i16);
                        iB += iE;
                    }
                    break;
                case 6:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.g(i16);
                        iB += iE;
                    }
                    break;
                case 7:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.b(i16);
                        iB += iE;
                    }
                    break;
                case 8:
                    if ((i15 & i11) != 0) {
                        Object object = unsafe.getObject(abstractC4878b, j10);
                        if (object instanceof AbstractC4890h) {
                            iC = AbstractC4896k.c(i16, (AbstractC4890h) object);
                        } else {
                            iQ = AbstractC4896k.q(i16);
                            iP = AbstractC4896k.p((String) object);
                            iC = iP + iQ;
                        }
                        iB = iC + iB;
                    }
                    break;
                case 9:
                    if ((i15 & i11) != 0) {
                        iE = B0.l(i16, unsafe.getObject(abstractC4878b, j10), o(i14));
                        iB += iE;
                    }
                    break;
                case 10:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.c(i16, (AbstractC4890h) unsafe.getObject(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 11:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.r(i16, unsafe.getInt(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 12:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.f(i16, unsafe.getInt(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 13:
                    if ((i15 & i11) != 0) {
                        iQ2 = AbstractC4896k.q(i16);
                        iE = iQ2 + 4;
                        iB += iE;
                    }
                    break;
                case 14:
                    if ((i15 & i11) != 0) {
                        iQ3 = AbstractC4896k.q(i16);
                        iE = iQ3 + 8;
                        iB += iE;
                    }
                    break;
                case 15:
                    if ((i15 & i11) != 0) {
                        int i18 = unsafe.getInt(abstractC4878b, j10);
                        iQ4 = AbstractC4896k.q(i16);
                        iS = AbstractC4896k.s((i18 >> 31) ^ (i18 << 1));
                        iE = iS + iQ4;
                        iB += iE;
                    }
                    break;
                case 16:
                    if ((i15 & i11) != 0) {
                        long j11 = unsafe.getLong(abstractC4878b, j10);
                        iQ5 = AbstractC4896k.q(i16);
                        iU = AbstractC4896k.u((j11 >> 63) ^ (j11 << 1));
                        iE = iU + iQ5;
                        iB += iE;
                    }
                    break;
                case 17:
                    if ((i15 & i11) != 0) {
                        iE = AbstractC4896k.j(i16, (InterfaceC4889g0) unsafe.getObject(abstractC4878b, j10), o(i14));
                        iB += iE;
                    }
                    break;
                case 18:
                    iE = B0.f(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 19:
                    iE = B0.d(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 20:
                    iE = B0.j(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 21:
                    iE = B0.u(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 22:
                    iE = B0.h(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 23:
                    iE = B0.f(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 24:
                    iE = B0.d(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 25:
                    List list = (List) unsafe.getObject(abstractC4878b, j10);
                    Class<?> cls = B0.f55615a;
                    int size = list.size();
                    iB += size == 0 ? 0 : AbstractC4896k.b(i16) * size;
                    break;
                case 26:
                    iE = B0.r(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 27:
                    iE = B0.m(i16, (List) unsafe.getObject(abstractC4878b, j10), o(i14));
                    iB += iE;
                    break;
                case 28:
                    iE = B0.a(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 29:
                    iE = B0.s(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 30:
                    iE = B0.b(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 31:
                    iE = B0.d(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 32:
                    iE = B0.f(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 33:
                    iE = B0.n(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 34:
                    iE = B0.p(i16, (List) unsafe.getObject(abstractC4878b, j10));
                    iB += iE;
                    break;
                case 35:
                    int iG = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iG);
                        }
                        iB = C1344j.a(iG, AbstractC4896k.q(i16), iG, iB);
                    }
                    break;
                case 36:
                    int iE2 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iE2);
                        }
                        iB = C1344j.a(iE2, AbstractC4896k.q(i16), iE2, iB);
                    }
                    break;
                case 37:
                    int iK = B0.k((List) unsafe.getObject(abstractC4878b, j10));
                    if (iK > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iK);
                        }
                        iB = C1344j.a(iK, AbstractC4896k.q(i16), iK, iB);
                    }
                    break;
                case 38:
                    int iV = B0.v((List) unsafe.getObject(abstractC4878b, j10));
                    if (iV > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iV);
                        }
                        iB = C1344j.a(iV, AbstractC4896k.q(i16), iV, iB);
                    }
                    break;
                case 39:
                    int i19 = B0.i((List) unsafe.getObject(abstractC4878b, j10));
                    if (i19 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, i19);
                        }
                        iB = C1344j.a(i19, AbstractC4896k.q(i16), i19, iB);
                    }
                    break;
                case 40:
                    int iG2 = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iG2);
                        }
                        iB = C1344j.a(iG2, AbstractC4896k.q(i16), iG2, iB);
                    }
                    break;
                case 41:
                    int iE3 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iE3);
                        }
                        iB = C1344j.a(iE3, AbstractC4896k.q(i16), iE3, iB);
                    }
                    break;
                case 42:
                    List list2 = (List) unsafe.getObject(abstractC4878b, j10);
                    Class<?> cls2 = B0.f55615a;
                    int size2 = list2.size();
                    if (size2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, size2);
                        }
                        iB = C1344j.a(size2, AbstractC4896k.q(i16), size2, iB);
                    }
                    break;
                case 43:
                    int iT = B0.t((List) unsafe.getObject(abstractC4878b, j10));
                    if (iT > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iT);
                        }
                        iB = C1344j.a(iT, AbstractC4896k.q(i16), iT, iB);
                    }
                    break;
                case 44:
                    int iC2 = B0.c((List) unsafe.getObject(abstractC4878b, j10));
                    if (iC2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iC2);
                        }
                        iB = C1344j.a(iC2, AbstractC4896k.q(i16), iC2, iB);
                    }
                    break;
                case 45:
                    int iE4 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE4 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iE4);
                        }
                        iB = C1344j.a(iE4, AbstractC4896k.q(i16), iE4, iB);
                    }
                    break;
                case 46:
                    int iG3 = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iG3);
                        }
                        iB = C1344j.a(iG3, AbstractC4896k.q(i16), iG3, iB);
                    }
                    break;
                case 47:
                    int iO2 = B0.o((List) unsafe.getObject(abstractC4878b, j10));
                    if (iO2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iO2);
                        }
                        iB = C1344j.a(iO2, AbstractC4896k.q(i16), iO2, iB);
                    }
                    break;
                case 48:
                    int iQ6 = B0.q((List) unsafe.getObject(abstractC4878b, j10));
                    if (iQ6 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i10, iQ6);
                        }
                        iB = C1344j.a(iQ6, AbstractC4896k.q(i16), iQ6, iB);
                    }
                    break;
                case 49:
                    List list3 = (List) unsafe.getObject(abstractC4878b, j10);
                    A0 a0O = o(i14);
                    Class<?> cls3 = B0.f55615a;
                    int size3 = list3.size();
                    if (size3 == 0) {
                        iJ = 0;
                    } else {
                        iJ = 0;
                        for (int i20 = 0; i20 < size3; i20++) {
                            iJ += AbstractC4896k.j(i16, (InterfaceC4889g0) list3.get(i20), a0O);
                        }
                    }
                    iB += iJ;
                    break;
                case 50:
                    this.f55926q.f(unsafe.getObject(abstractC4878b, j10), i16, n(i14));
                    break;
                case 51:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.e(i16);
                        iB += iE;
                    }
                    break;
                case 52:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.i(i16);
                        iB += iE;
                    }
                    break;
                case 53:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.m(i16, E(j10, abstractC4878b));
                        iB += iE;
                    }
                    break;
                case 54:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.t(i16, E(j10, abstractC4878b));
                        iB += iE;
                    }
                    break;
                case 55:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.k(i16, D(j10, abstractC4878b));
                        iB += iE;
                    }
                    break;
                case 56:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.h(i16);
                        iB += iE;
                    }
                    break;
                case 57:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.g(i16);
                        iB += iE;
                    }
                    break;
                case 58:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.b(i16);
                        iB += iE;
                    }
                    break;
                case 59:
                    if (t(i16, i14, abstractC4878b)) {
                        Object object2 = unsafe.getObject(abstractC4878b, j10);
                        if (object2 instanceof AbstractC4890h) {
                            iC = AbstractC4896k.c(i16, (AbstractC4890h) object2);
                        } else {
                            iQ = AbstractC4896k.q(i16);
                            iP = AbstractC4896k.p((String) object2);
                            iC = iP + iQ;
                        }
                        iB = iC + iB;
                    }
                    break;
                case 60:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = B0.l(i16, unsafe.getObject(abstractC4878b, j10), o(i14));
                        iB += iE;
                    }
                    break;
                case 61:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.c(i16, (AbstractC4890h) unsafe.getObject(abstractC4878b, j10));
                        iB += iE;
                    }
                    break;
                case 62:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.r(i16, D(j10, abstractC4878b));
                        iB += iE;
                    }
                    break;
                case 63:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.f(i16, D(j10, abstractC4878b));
                        iB += iE;
                    }
                    break;
                case 64:
                    if (t(i16, i14, abstractC4878b)) {
                        iQ2 = AbstractC4896k.q(i16);
                        iE = iQ2 + 4;
                        iB += iE;
                    }
                    break;
                case 65:
                    if (t(i16, i14, abstractC4878b)) {
                        iQ3 = AbstractC4896k.q(i16);
                        iE = iQ3 + 8;
                        iB += iE;
                    }
                    break;
                case 66:
                    if (t(i16, i14, abstractC4878b)) {
                        int iD = D(j10, abstractC4878b);
                        iQ4 = AbstractC4896k.q(i16);
                        iS = AbstractC4896k.s((iD >> 31) ^ (iD << 1));
                        iE = iS + iQ4;
                        iB += iE;
                    }
                    break;
                case 67:
                    if (t(i16, i14, abstractC4878b)) {
                        long jE = E(j10, abstractC4878b);
                        iQ5 = AbstractC4896k.q(i16);
                        iU = AbstractC4896k.u((jE >> 63) ^ (jE << 1));
                        iE = iU + iQ5;
                        iB += iE;
                    }
                    break;
                case 68:
                    if (t(i16, i14, abstractC4878b)) {
                        iE = AbstractC4896k.j(i16, (InterfaceC4889g0) unsafe.getObject(abstractC4878b, j10), o(i14));
                        iB += iE;
                    }
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
    }

    public final int q(AbstractC4878b abstractC4878b) {
        int iE;
        int iQ;
        int iP;
        int iC;
        int iQ2;
        int iQ3;
        int iQ4;
        int iS;
        int iQ5;
        int iU;
        int iB;
        int iJ;
        Unsafe unsafe = f55910s;
        int i10 = 0;
        int iA = 0;
        while (true) {
            int[] iArr = this.f55911a;
            if (i10 >= iArr.length) {
                L0<?, ?> l10 = this.f55924o;
                return l10.h(l10.g(abstractC4878b)) + iA;
            }
            int iP2 = P(i10);
            int iO = O(iP2);
            int i11 = iArr[i10];
            long j10 = iP2 & 1048575;
            int i12 = (iO < E.DOUBLE_LIST_PACKED.e() || iO > E.SINT64_LIST_PACKED.e()) ? 0 : iArr[i10 + 2] & 1048575;
            boolean z10 = this.f55919i;
            switch (iO) {
                case 0:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.e(i11);
                        iA += iE;
                    }
                    break;
                case 1:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.i(i11);
                        iA += iE;
                    }
                    break;
                case 2:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.m(i11, R0.f55808c.j(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 3:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.t(i11, R0.f55808c.j(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 4:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.k(i11, R0.f55808c.i(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 5:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.h(i11);
                        iA += iE;
                    }
                    break;
                case 6:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.g(i11);
                        iA += iE;
                    }
                    break;
                case 7:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.b(i11);
                        iA += iE;
                    }
                    break;
                case 8:
                    if (r(i10, abstractC4878b)) {
                        Object objK = R0.f55808c.k(j10, abstractC4878b);
                        if (objK instanceof AbstractC4890h) {
                            iC = AbstractC4896k.c(i11, (AbstractC4890h) objK);
                        } else {
                            iQ = AbstractC4896k.q(i11);
                            iP = AbstractC4896k.p((String) objK);
                            iC = iP + iQ;
                        }
                        iA = iC + iA;
                    }
                    break;
                case 9:
                    if (r(i10, abstractC4878b)) {
                        iE = B0.l(i11, R0.f55808c.k(j10, abstractC4878b), o(i10));
                        iA += iE;
                    }
                    break;
                case 10:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.c(i11, (AbstractC4890h) R0.f55808c.k(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 11:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.r(i11, R0.f55808c.i(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 12:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.f(i11, R0.f55808c.i(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 13:
                    if (r(i10, abstractC4878b)) {
                        iQ2 = AbstractC4896k.q(i11);
                        iE = iQ2 + 4;
                        iA += iE;
                    }
                    break;
                case 14:
                    if (r(i10, abstractC4878b)) {
                        iQ3 = AbstractC4896k.q(i11);
                        iE = iQ3 + 8;
                        iA += iE;
                    }
                    break;
                case 15:
                    if (r(i10, abstractC4878b)) {
                        int i13 = R0.f55808c.i(j10, abstractC4878b);
                        iQ4 = AbstractC4896k.q(i11);
                        iS = AbstractC4896k.s((i13 >> 31) ^ (i13 << 1));
                        iE = iS + iQ4;
                        iA += iE;
                    }
                    break;
                case 16:
                    if (r(i10, abstractC4878b)) {
                        long j11 = R0.f55808c.j(j10, abstractC4878b);
                        iQ5 = AbstractC4896k.q(i11);
                        iU = AbstractC4896k.u((j11 << 1) ^ (j11 >> 63));
                        iB = iU + iQ5;
                        iA += iB;
                    }
                    break;
                case 17:
                    if (r(i10, abstractC4878b)) {
                        iE = AbstractC4896k.j(i11, (InterfaceC4889g0) R0.f55808c.k(j10, abstractC4878b), o(i10));
                        iA += iE;
                    }
                    break;
                case 18:
                    iE = B0.f(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 19:
                    iE = B0.d(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 20:
                    iE = B0.j(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 21:
                    iE = B0.u(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 22:
                    iE = B0.h(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 23:
                    iE = B0.f(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 24:
                    iE = B0.d(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 25:
                    List listU = u(abstractC4878b, j10);
                    Class<?> cls = B0.f55615a;
                    int size = listU.size();
                    iB = size == 0 ? 0 : AbstractC4896k.b(i11) * size;
                    iA += iB;
                    break;
                case 26:
                    iE = B0.r(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 27:
                    iE = B0.m(i11, u(abstractC4878b, j10), o(i10));
                    iA += iE;
                    break;
                case 28:
                    iE = B0.a(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 29:
                    iE = B0.s(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 30:
                    iE = B0.b(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 31:
                    iE = B0.d(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 32:
                    iE = B0.f(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 33:
                    iE = B0.n(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 34:
                    iE = B0.p(i11, u(abstractC4878b, j10));
                    iA += iE;
                    break;
                case 35:
                    int iG = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iG);
                        }
                        iA = C1344j.a(iG, AbstractC4896k.q(i11), iG, iA);
                    }
                    break;
                case 36:
                    int iE2 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iE2);
                        }
                        iA = C1344j.a(iE2, AbstractC4896k.q(i11), iE2, iA);
                    }
                    break;
                case 37:
                    int iK = B0.k((List) unsafe.getObject(abstractC4878b, j10));
                    if (iK > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iK);
                        }
                        iA = C1344j.a(iK, AbstractC4896k.q(i11), iK, iA);
                    }
                    break;
                case 38:
                    int iV = B0.v((List) unsafe.getObject(abstractC4878b, j10));
                    if (iV > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iV);
                        }
                        iA = C1344j.a(iV, AbstractC4896k.q(i11), iV, iA);
                    }
                    break;
                case 39:
                    int i14 = B0.i((List) unsafe.getObject(abstractC4878b, j10));
                    if (i14 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, i14);
                        }
                        iA = C1344j.a(i14, AbstractC4896k.q(i11), i14, iA);
                    }
                    break;
                case 40:
                    int iG2 = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iG2);
                        }
                        iA = C1344j.a(iG2, AbstractC4896k.q(i11), iG2, iA);
                    }
                    break;
                case 41:
                    int iE3 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iE3);
                        }
                        iA = C1344j.a(iE3, AbstractC4896k.q(i11), iE3, iA);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(abstractC4878b, j10);
                    Class<?> cls2 = B0.f55615a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, size2);
                        }
                        iA = C1344j.a(size2, AbstractC4896k.q(i11), size2, iA);
                    }
                    break;
                case 43:
                    int iT = B0.t((List) unsafe.getObject(abstractC4878b, j10));
                    if (iT > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iT);
                        }
                        iA = C1344j.a(iT, AbstractC4896k.q(i11), iT, iA);
                    }
                    break;
                case 44:
                    int iC2 = B0.c((List) unsafe.getObject(abstractC4878b, j10));
                    if (iC2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iC2);
                        }
                        iA = C1344j.a(iC2, AbstractC4896k.q(i11), iC2, iA);
                    }
                    break;
                case 45:
                    int iE4 = B0.e((List) unsafe.getObject(abstractC4878b, j10));
                    if (iE4 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iE4);
                        }
                        iA = C1344j.a(iE4, AbstractC4896k.q(i11), iE4, iA);
                    }
                    break;
                case 46:
                    int iG3 = B0.g((List) unsafe.getObject(abstractC4878b, j10));
                    if (iG3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iG3);
                        }
                        iA = C1344j.a(iG3, AbstractC4896k.q(i11), iG3, iA);
                    }
                    break;
                case 47:
                    int iO2 = B0.o((List) unsafe.getObject(abstractC4878b, j10));
                    if (iO2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iO2);
                        }
                        iA = C1344j.a(iO2, AbstractC4896k.q(i11), iO2, iA);
                    }
                    break;
                case 48:
                    int iQ6 = B0.q((List) unsafe.getObject(abstractC4878b, j10));
                    if (iQ6 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC4878b, i12, iQ6);
                        }
                        iA = C1344j.a(iQ6, AbstractC4896k.q(i11), iQ6, iA);
                    }
                    break;
                case 49:
                    List listU2 = u(abstractC4878b, j10);
                    A0 a0O = o(i10);
                    Class<?> cls3 = B0.f55615a;
                    int size3 = listU2.size();
                    if (size3 == 0) {
                        iJ = 0;
                    } else {
                        iJ = 0;
                        for (int i15 = 0; i15 < size3; i15++) {
                            iJ += AbstractC4896k.j(i11, (InterfaceC4889g0) listU2.get(i15), a0O);
                        }
                    }
                    iA += iJ;
                    break;
                case 50:
                    this.f55926q.f(R0.f55808c.k(j10, abstractC4878b), i11, n(i10));
                    break;
                case 51:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.e(i11);
                        iA += iE;
                    }
                    break;
                case 52:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.i(i11);
                        iA += iE;
                    }
                    break;
                case 53:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.m(i11, E(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 54:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.t(i11, E(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 55:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.k(i11, D(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 56:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.h(i11);
                        iA += iE;
                    }
                    break;
                case 57:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.g(i11);
                        iA += iE;
                    }
                    break;
                case 58:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.b(i11);
                        iA += iE;
                    }
                    break;
                case 59:
                    if (t(i11, i10, abstractC4878b)) {
                        Object objK2 = R0.f55808c.k(j10, abstractC4878b);
                        if (objK2 instanceof AbstractC4890h) {
                            iC = AbstractC4896k.c(i11, (AbstractC4890h) objK2);
                        } else {
                            iQ = AbstractC4896k.q(i11);
                            iP = AbstractC4896k.p((String) objK2);
                            iC = iP + iQ;
                        }
                        iA = iC + iA;
                    }
                    break;
                case 60:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = B0.l(i11, R0.f55808c.k(j10, abstractC4878b), o(i10));
                        iA += iE;
                    }
                    break;
                case 61:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.c(i11, (AbstractC4890h) R0.f55808c.k(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 62:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.r(i11, D(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 63:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.f(i11, D(j10, abstractC4878b));
                        iA += iE;
                    }
                    break;
                case 64:
                    if (t(i11, i10, abstractC4878b)) {
                        iQ2 = AbstractC4896k.q(i11);
                        iE = iQ2 + 4;
                        iA += iE;
                    }
                    break;
                case 65:
                    if (t(i11, i10, abstractC4878b)) {
                        iQ3 = AbstractC4896k.q(i11);
                        iE = iQ3 + 8;
                        iA += iE;
                    }
                    break;
                case 66:
                    if (t(i11, i10, abstractC4878b)) {
                        int iD = D(j10, abstractC4878b);
                        iQ4 = AbstractC4896k.q(i11);
                        iS = AbstractC4896k.s((iD >> 31) ^ (iD << 1));
                        iE = iS + iQ4;
                        iA += iE;
                    }
                    break;
                case 67:
                    if (t(i11, i10, abstractC4878b)) {
                        long jE = E(j10, abstractC4878b);
                        iQ5 = AbstractC4896k.q(i11);
                        iU = AbstractC4896k.u((jE << 1) ^ (jE >> 63));
                        iB = iU + iQ5;
                        iA += iB;
                    }
                    break;
                case 68:
                    if (t(i11, i10, abstractC4878b)) {
                        iE = AbstractC4896k.j(i11, (InterfaceC4889g0) R0.f55808c.k(j10, abstractC4878b), o(i10));
                        iA += iE;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    public final boolean r(int i10, Object obj) {
        int i11 = this.f55911a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iP = P(i10);
            long j11 = iP & 1048575;
            switch (O(iP)) {
                case 0:
                    if (Double.doubleToRawLongBits(R0.f55808c.g(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(R0.f55808c.h(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (R0.f55808c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (R0.f55808c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (R0.f55808c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return R0.f55808c.d(j11, obj);
                case 8:
                    Object objK = R0.f55808c.k(j11, obj);
                    if (objK instanceof String) {
                        return !((String) objK).isEmpty();
                    }
                    if (objK instanceof AbstractC4890h) {
                        return !AbstractC4890h.f55854b.equals(objK);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (R0.f55808c.k(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC4890h.f55854b.equals(R0.f55808c.k(j11, obj));
                case 11:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (R0.f55808c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (R0.f55808c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (R0.f55808c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (R0.f55808c.k(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & R0.f55808c.i(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean t(int i10, int i11, Object obj) {
        return R0.f55808c.i((long) (this.f55911a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final <UT, UB, ET extends com.google.protobuf.D.c<ET>> void v(com.google.protobuf.L0<UT, UB> r21, com.google.protobuf.AbstractC4920y<ET> r22, T r23, com.google.protobuf.y0 r24, com.google.protobuf.C4919x r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C4899l0.v(com.google.protobuf.L0, com.google.protobuf.y, java.lang.Object, com.google.protobuf.y0, com.google.protobuf.x):void");
    }

    public final <K, V> void w(Object obj, int i10, Object obj2, C4919x c4919x, y0 y0Var) throws IOException {
        long jP = P(i10) & 1048575;
        Object objK = R0.f55808c.k(jP, obj);
        Z z10 = this.f55926q;
        if (objK == null) {
            objK = z10.h(obj2);
            R0.p(jP, obj, objK);
        } else if (z10.g(objK)) {
            Object objH = z10.h(obj2);
            z10.a(objH, objK);
            R0.p(jP, obj, objH);
            objK = objH;
        }
        z10.c(objK);
        z10.b(obj2);
        y0Var.h();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(Object obj, int i10, Object obj2) {
        if (r(i10, obj2)) {
            long jP = P(i10) & 1048575;
            Unsafe unsafe = f55910s;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f55911a[i10] + " is present but null: " + obj2);
            }
            A0 a0O = o(i10);
            if (!r(i10, obj)) {
                if (s(object)) {
                    Object objD = a0O.d();
                    a0O.a(objD, object);
                    unsafe.putObject(obj, jP, objD);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                K(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!s(object2)) {
                Object objD2 = a0O.d();
                a0O.a(objD2, object2);
                unsafe.putObject(obj, jP, objD2);
                object2 = objD2;
            }
            a0O.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y(Object obj, int i10, Object obj2) {
        int[] iArr = this.f55911a;
        int i11 = iArr[i10];
        if (t(i11, i10, obj2)) {
            long jP = P(i10) & 1048575;
            Unsafe unsafe = f55910s;
            Object object = unsafe.getObject(obj2, jP);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            A0 a0O = o(i10);
            if (!t(i11, i10, obj)) {
                if (s(object)) {
                    Object objD = a0O.d();
                    a0O.a(objD, object);
                    unsafe.putObject(obj, jP, objD);
                } else {
                    unsafe.putObject(obj, jP, object);
                }
                L(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jP);
            if (!s(object2)) {
                Object objD2 = a0O.d();
                a0O.a(objD2, object2);
                unsafe.putObject(obj, jP, objD2);
                object2 = objD2;
            }
            a0O.a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object z(int i10, Object obj) {
        A0 a0O = o(i10);
        long jP = P(i10) & 1048575;
        if (!r(i10, obj)) {
            return a0O.d();
        }
        Object object = f55910s.getObject(obj, jP);
        if (s(object)) {
            return object;
        }
        Object objD = a0O.d();
        if (object != null) {
            a0O.a(objD, object);
        }
        return objD;
    }
}
