package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p134G4.C1505A;
import p195J3.C2462J;
import p195J3.C2505j;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.l0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17998l0<T> implements InterfaceC17930A0<T> {

    /* JADX INFO: renamed from: r */
    public static final int[] f57389r = new int[0];

    /* JADX INFO: renamed from: s */
    public static final Unsafe f57390s = C17963R0.m23349j();

    /* JADX INFO: renamed from: a */
    public final int[] f57391a;

    /* JADX INFO: renamed from: b */
    public final Object[] f57392b;

    /* JADX INFO: renamed from: c */
    public final int f57393c;

    /* JADX INFO: renamed from: d */
    public final int f57394d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17988g0 f57395e;

    /* JADX INFO: renamed from: f */
    public final boolean f57396f;

    /* JADX INFO: renamed from: g */
    public final boolean f57397g;

    /* JADX INFO: renamed from: h */
    public final boolean f57398h;

    /* JADX INFO: renamed from: i */
    public final boolean f57399i;

    /* JADX INFO: renamed from: j */
    public final int[] f57400j;

    /* JADX INFO: renamed from: k */
    public final int f57401k;

    /* JADX INFO: renamed from: l */
    public final int f57402l;

    /* JADX INFO: renamed from: m */
    public final InterfaceC18002n0 f57403m;

    /* JADX INFO: renamed from: n */
    public final AbstractC17964S f57404n;

    /* JADX INFO: renamed from: o */
    public final AbstractC17952L0<?, ?> f57405o;

    /* JADX INFO: renamed from: p */
    public final AbstractC18023y<?> f57406p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC17974Z f57407q;

    public C17998l0(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC17988g0 interfaceC17988g0, boolean z10, int[] iArr2, int i12, int i13, InterfaceC18002n0 interfaceC18002n0, AbstractC17964S abstractC17964S, AbstractC17952L0 abstractC17952L0, AbstractC18023y abstractC18023y, InterfaceC17974Z interfaceC17974Z) {
        this.f57391a = iArr;
        this.f57392b = objArr;
        this.f57393c = i10;
        this.f57394d = i11;
        this.f57397g = interfaceC17988g0 instanceof AbstractC17943H;
        this.f57398h = z10;
        this.f57396f = abstractC18023y != null && abstractC18023y.mo23079e(interfaceC17988g0);
        this.f57399i = true;
        this.f57400j = iArr2;
        this.f57401k = i12;
        this.f57402l = i13;
        this.f57403m = interfaceC18002n0;
        this.f57404n = abstractC17964S;
        this.f57405o = abstractC17952L0;
        this.f57406p = abstractC18023y;
        this.f57395e = interfaceC17988g0;
        this.f57407q = interfaceC17974Z;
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
    /* JADX INFO: renamed from: B */
    public static C17998l0 m23649B(InterfaceC17984e0 interfaceC17984e0, InterfaceC18002n0 interfaceC18002n0, AbstractC17964S abstractC17964S, AbstractC17952L0 abstractC17952L0, AbstractC18023y abstractC18023y, InterfaceC17974Z interfaceC17974Z) {
        int i10;
        int i11;
        int[] iArr;
        int[] iArr2;
        Object[] objArr;
        int iM23375m;
        int iM23202e;
        long jM23375m;
        int iM23375m2;
        int iNumberOfTrailingZeros;
        int i12;
        int i13;
        int i14;
        Class<?> type;
        C17949K.e eVar;
        Object obj;
        int i15;
        if (interfaceC17984e0 instanceof C18022x0) {
            throw null;
        }
        C17940F0 c17940f0 = (C17940F0) interfaceC17984e0;
        boolean z10 = c17940f0.f57151a == EnumC18016u0.PROTO3;
        C17933C[] c17933cArr = c17940f0.f57154d;
        if (c17933cArr.length == 0) {
            i10 = 0;
            i11 = 0;
        } else {
            i10 = c17933cArr[0].f57098d;
            i11 = c17933cArr[c17933cArr.length - 1].f57098d;
        }
        int length = c17933cArr.length;
        int[] iArr3 = new int[length * 3];
        Object[] objArr2 = new Object[length * 2];
        int i16 = 0;
        int i17 = 0;
        for (C17933C c17933c : c17933cArr) {
            EnumC17937E enumC17937E = c17933c.f57096b;
            if (enumC17937E == EnumC17937E.MAP) {
                i16++;
            } else if (enumC17937E.m23202e() >= 18 && c17933c.f57096b.m23202e() <= 49) {
                i17++;
            }
        }
        int[] iArr4 = i16 > 0 ? new int[i16] : null;
        int[] iArr5 = i17 > 0 ? new int[i17] : null;
        int[] iArr6 = f57389r;
        int[] iArr7 = c17940f0.f57153c;
        if (iArr7 == null) {
            iArr7 = iArr6;
        }
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (i18 < c17933cArr.length) {
            C17933C c17933c2 = c17933cArr[i18];
            int i23 = c17933c2.f57098d;
            C17933C[] c17933cArr2 = c17933cArr;
            Field field = c17933c2.f57095a;
            int[] iArr8 = iArr4;
            EnumC17937E enumC17937E2 = c17933c2.f57096b;
            int[] iArr9 = iArr5;
            C18010r0 c18010r0 = c17933c2.f57103j;
            if (c18010r0 != null) {
                iM23202e = enumC17937E2.m23202e() + 51;
                iArr = iArr6;
                C17963R0.e eVar2 = C17963R0.f57286c;
                iArr2 = iArr3;
                objArr = objArr2;
                iM23375m = (int) eVar2.m23375m(c18010r0.f57953b);
                jM23375m = eVar2.m23375m(c18010r0.f57952a);
            } else {
                iArr = iArr6;
                iArr2 = iArr3;
                objArr = objArr2;
                C17963R0.e eVar3 = C17963R0.f57286c;
                iM23375m = (int) eVar3.m23375m(field);
                iM23202e = enumC17937E2.m23202e();
                if (enumC17937E2.m23203g() || enumC17937E2.m23204n()) {
                    Field field2 = c17933c2.f57104k;
                    if (field2 == null) {
                        iM23375m2 = 0;
                    } else {
                        jM23375m = eVar3.m23375m(field2);
                    }
                    iNumberOfTrailingZeros = 0;
                } else {
                    Field field3 = c17933c2.f57099e;
                    iM23375m2 = field3 == null ? 1048575 : (int) eVar3.m23375m(field3);
                    iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(c17933c2.f57100f);
                }
                iArr2[i19] = c17933c2.f57098d;
                int i24 = i19 + 1;
                int i25 = iM23375m2;
                if (c17933c2.f57102h) {
                    i12 = 536870912;
                } else {
                    i12 = 0;
                }
                if (c17933c2.f57101g) {
                    i13 = 268435456;
                } else {
                    i13 = 0;
                }
                iArr2[i24] = i12 | i13 | (iM23202e << 20) | iM23375m;
                iArr2[i19 + 2] = (iNumberOfTrailingZeros << 20) | i25;
                i14 = C17933C.a.f57108a[enumC17937E2.ordinal()];
                if (i14 == 1 && i14 != 2) {
                    type = (i14 == 3 || i14 == 4) ? c17933c2.f57097c : null;
                } else if (field != null) {
                    type = field.getType();
                } else {
                    type = c17933c2.f57105l;
                }
                eVar = c17933c2.f57107y;
                obj = c17933c2.f57106x;
                if (obj != null) {
                    i15 = (i19 / 3) * 2;
                    objArr[i15] = obj;
                    if (type != null) {
                        objArr[i15 + 1] = type;
                    } else if (eVar != null) {
                        objArr[i15 + 1] = eVar;
                    }
                } else if (type != null) {
                    objArr[C2462J.m3877b(i19, 3, 2, 1)] = type;
                } else if (eVar != null) {
                    objArr[C2462J.m3877b(i19, 3, 2, 1)] = eVar;
                }
                if (i20 < iArr7.length && iArr7[i20] == i23) {
                    iArr7[i20] = i19;
                    i20++;
                }
                if (enumC17937E2 == EnumC17937E.MAP) {
                    iArr8[i21] = i19;
                    i21++;
                } else if (enumC17937E2.m23202e() < 18 && enumC17937E2.m23202e() <= 49) {
                    iArr9[i22] = (int) C17963R0.f57286c.m23375m(field);
                    i22++;
                }
                i18++;
                i19 += 3;
                c17933cArr = c17933cArr2;
                iArr4 = iArr8;
                iArr5 = iArr9;
                iArr6 = iArr;
                iArr3 = iArr2;
                objArr2 = objArr;
            }
            iM23375m2 = (int) jM23375m;
            iNumberOfTrailingZeros = 0;
            iArr2[i19] = c17933c2.f57098d;
            int i26 = i19 + 1;
            int i27 = iM23375m2;
            if (c17933c2.f57102h) {
                i12 = 536870912;
            } else {
                i12 = 0;
            }
            if (c17933c2.f57101g) {
                i13 = 268435456;
            } else {
                i13 = 0;
            }
            iArr2[i26] = i12 | i13 | (iM23202e << 20) | iM23375m;
            iArr2[i19 + 2] = (iNumberOfTrailingZeros << 20) | i27;
            i14 = C17933C.a.f57108a[enumC17937E2.ordinal()];
            if (i14 == 1) {
                if (field != null) {
                    type = field.getType();
                } else {
                    type = c17933c2.f57105l;
                }
            } else if (field != null) {
                type = field.getType();
            } else {
                type = c17933c2.f57105l;
            }
            eVar = c17933c2.f57107y;
            obj = c17933c2.f57106x;
            if (obj != null) {
                i15 = (i19 / 3) * 2;
                objArr[i15] = obj;
                if (type != null) {
                    objArr[i15 + 1] = type;
                } else if (eVar != null) {
                    objArr[i15 + 1] = eVar;
                }
            } else if (type != null) {
                objArr[C2462J.m3877b(i19, 3, 2, 1)] = type;
            } else if (eVar != null) {
                objArr[C2462J.m3877b(i19, 3, 2, 1)] = eVar;
            }
            if (i20 < iArr7.length) {
                iArr7[i20] = i19;
                i20++;
            }
            if (enumC17937E2 == EnumC17937E.MAP) {
                iArr8[i21] = i19;
                i21++;
            } else if (enumC17937E2.m23202e() < 18) {
            }
            i18++;
            i19 += 3;
            c17933cArr = c17933cArr2;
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
        return new C17998l0(iArr13, objArr3, i10, i11, c17940f0.f57155e, z10, iArr16, iArr7.length, iArr7.length + iArr14.length, interfaceC18002n0, abstractC17964S, abstractC17952L0, abstractC18023y, interfaceC17974Z);
    }

    /* JADX INFO: renamed from: C */
    public static long m23650C(int i10) {
        return i10 & 1048575;
    }

    /* JADX INFO: renamed from: D */
    public static int m23651D(long j10, Object obj) {
        return ((Integer) C17963R0.f57286c.m23374k(j10, obj)).intValue();
    }

    /* JADX INFO: renamed from: E */
    public static long m23652E(long j10, Object obj) {
        return ((Long) C17963R0.f57286c.m23374k(j10, obj)).longValue();
    }

    /* JADX INFO: renamed from: O */
    public static int m23653O(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    /* JADX INFO: renamed from: S */
    public static void m23654S(int i10, Object obj, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        if (obj instanceof String) {
            ((C17997l) interfaceC17969U0).f57388a.mo23593O(i10, (String) obj);
        } else {
            ((C17997l) interfaceC17969U0).m23629b(i10, (AbstractC17989h) obj);
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m23655k(Object obj) {
        if (!m23656s(obj)) {
            throw new IllegalArgumentException(C1505A.m2595b(obj, "Mutating immutable message: "));
        }
    }

    /* JADX INFO: renamed from: s */
    public static boolean m23656s(Object obj) {
        if (obj == null) {
            return false;
        }
        return ((obj instanceof AbstractC17943H) && (((AbstractC17943H) obj).f57174a & Integer.MIN_VALUE) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: u */
    public static List m23657u(AbstractC17977b abstractC17977b, long j10) {
        return (List) C17963R0.f57286c.m23374k(j10, abstractC17977b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: A */
    public final Object m23658A(int i10, int i11, Object obj) {
        InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i11);
        if (!m23679t(i10, i11, obj)) {
            return interfaceC17930A0M23675o.mo23088d();
        }
        Object object = f57390s.getObject(obj, m23668P(i11) & 1048575);
        if (m23656s(object)) {
            return object;
        }
        Object objMo23088d = interfaceC17930A0M23675o.mo23088d();
        if (object != null) {
            interfaceC17930A0M23675o.mo23085a(objMo23088d, object);
        }
        return objMo23088d;
    }

    /* JADX INFO: renamed from: F */
    public final int m23659F(int i10) {
        if (i10 < this.f57393c || i10 > this.f57394d) {
            return -1;
        }
        int i11 = 0;
        int[] iArr = this.f57391a;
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
    /* JADX INFO: renamed from: G */
    public final <E> void m23660G(Object obj, long j10, InterfaceC18024y0 interfaceC18024y0, InterfaceC17930A0<E> interfaceC17930A0, C18021x c18021x) throws IOException {
        interfaceC18024y0.mo23523J(this.f57404n.mo23381c(j10, obj), interfaceC17930A0, c18021x);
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
    /* JADX INFO: renamed from: H */
    public final <E> void m23661H(Object obj, int i10, InterfaceC18024y0 interfaceC18024y0, InterfaceC17930A0<E> interfaceC17930A0, C18021x c18021x) throws IOException {
        interfaceC18024y0.mo23524K(this.f57404n.mo23381c(i10 & 1048575, obj), interfaceC17930A0, c18021x);
    }

    /* JADX INFO: renamed from: I */
    public final void m23662I(Object obj, int i10, InterfaceC18024y0 interfaceC18024y0) throws IOException {
        if ((536870912 & i10) != 0) {
            C17963R0.m23355p(i10 & 1048575, obj, interfaceC18024y0.mo23522I());
        } else if (this.f57397g) {
            C17963R0.m23355p(i10 & 1048575, obj, interfaceC18024y0.mo23558z());
        } else {
            C17963R0.m23355p(i10 & 1048575, obj, interfaceC18024y0.mo23547o());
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
    /* JADX INFO: renamed from: J */
    public final void m23663J(Object obj, int i10, InterfaceC18024y0 interfaceC18024y0) throws IOException {
        boolean z10 = (536870912 & i10) != 0;
        AbstractC17964S abstractC17964S = this.f57404n;
        if (z10) {
            interfaceC18024y0.mo23546n(abstractC17964S.mo23381c(i10 & 1048575, obj));
        } else {
            interfaceC18024y0.mo23515B(abstractC17964S.mo23381c(i10 & 1048575, obj));
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m23664K(int i10, Object obj) {
        int i11 = this.f57391a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        C17963R0.m23353n((1 << (i11 >>> 20)) | C17963R0.f57286c.m23372i(j10, obj), j10, obj);
    }

    /* JADX INFO: renamed from: L */
    public final void m23665L(int i10, int i11, Object obj) {
        C17963R0.m23353n(i10, this.f57391a[i11 + 2] & 1048575, obj);
    }

    /* JADX INFO: renamed from: M */
    public final void m23666M(T t9, int i10, Object obj) {
        f57390s.putObject(t9, m23668P(i10) & 1048575, obj);
        m23664K(i10, t9);
    }

    /* JADX INFO: renamed from: N */
    public final void m23667N(int i10, int i11, Object obj, Object obj2) {
        f57390s.putObject(obj, m23668P(i11) & 1048575, obj2);
        m23665L(i10, i11, obj);
    }

    /* JADX INFO: renamed from: P */
    public final int m23668P(int i10) {
        return this.f57391a[i10 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX INFO: renamed from: Q */
    public final void m23669Q(T t9, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        Iterator itM23174p;
        Map.Entry<?, ?> entry;
        boolean z10;
        int i10;
        boolean z11 = this.f57396f;
        AbstractC18023y<?> abstractC18023y = this.f57406p;
        if (z11) {
            C17935D<T> c17935dMo23077c = abstractC18023y.mo23077c(t9);
            if (c17935dMo23077c.f57114a.isEmpty()) {
                itM23174p = null;
                entry = null;
            } else {
                itM23174p = c17935dMo23077c.m23174p();
                entry = (Map.Entry) itM23174p.next();
            }
        } else {
            itM23174p = null;
            entry = null;
        }
        int[] iArr = this.f57391a;
        int length = iArr.length;
        Unsafe unsafe = f57390s;
        int i11 = 0;
        int i12 = 1048575;
        int i13 = 0;
        while (i11 < length) {
            int iM23668P = m23668P(i11);
            int i14 = iArr[i11];
            int iM23653O = m23653O(iM23668P);
            Iterator it = itM23174p;
            if (iM23653O <= 17) {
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
            while (entry != null && abstractC18023y.mo23075a(entry) <= i14) {
                abstractC18023y.mo23084j(interfaceC17969U0, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            int i17 = iM23668P & 1048575;
            Map.Entry<?, ?> entry2 = entry;
            int[] iArr2 = iArr;
            long j10 = i17;
            switch (iM23653O) {
                case 0:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23630c(i14, C17963R0.f57286c.mo23361g(j10, t9));
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 1:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23636i(C17963R0.f57286c.mo23362h(j10, t9), i14);
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 2:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23639l(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 3:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23648u(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 4:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23638k(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 5:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23634g(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 6:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23632e(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 7:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23628a(i14, C17963R0.f57286c.mo23358d(j10, t9));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 8:
                    if ((i10 & i13) != 0) {
                        m23654S(i14, unsafe.getObject(t9, j10), interfaceC17969U0);
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 9:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23641n(i14, unsafe.getObject(t9, j10), m23675o(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 10:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23629b(i14, (AbstractC17989h) unsafe.getObject(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 11:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23647t(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 12:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23631d(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 13:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23643p(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 14:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23644q(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 15:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23645r(i14, unsafe.getInt(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 16:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23646s(i14, unsafe.getLong(t9, j10));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 17:
                    if ((i10 & i13) != 0) {
                        ((C17997l) interfaceC17969U0).m23637j(i14, unsafe.getObject(t9, j10), m23675o(i11));
                    } else {
                        continue;
                    }
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 18:
                    C17932B0.m23098E(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 19:
                    C17932B0.m23102I(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 20:
                    C17932B0.m23105L(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 21:
                    C17932B0.m23113T(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 22:
                    C17932B0.m23104K(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 23:
                    C17932B0.m23101H(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 24:
                    C17932B0.m23100G(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 25:
                    C17932B0.m23096C(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 26:
                    C17932B0.m23111R(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0);
                    break;
                case 27:
                    C17932B0.m23106M(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, m23675o(i11));
                    break;
                case 28:
                    C17932B0.m23097D(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0);
                    break;
                case 29:
                    C17932B0.m23112S(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 30:
                    C17932B0.m23099F(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 31:
                    C17932B0.m23107N(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 32:
                    C17932B0.m23108O(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 33:
                    C17932B0.m23109P(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 34:
                    C17932B0.m23110Q(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, false);
                    continue;
                    i11 += 3;
                    iArr = iArr2;
                    itM23174p = it;
                    entry = entry2;
                    break;
                case 35:
                    C17932B0.m23098E(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 36:
                    C17932B0.m23102I(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 37:
                    C17932B0.m23105L(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 38:
                    C17932B0.m23113T(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 39:
                    C17932B0.m23104K(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 40:
                    C17932B0.m23101H(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 41:
                    C17932B0.m23100G(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 42:
                    C17932B0.m23096C(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 43:
                    C17932B0.m23112S(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 44:
                    C17932B0.m23099F(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 45:
                    C17932B0.m23107N(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 46:
                    C17932B0.m23108O(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 47:
                    C17932B0.m23109P(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 48:
                    C17932B0.m23110Q(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, z10);
                    break;
                case 49:
                    C17932B0.m23103J(iArr2[i11], (List) unsafe.getObject(t9, j10), interfaceC17969U0, m23675o(i11));
                    break;
                case 50:
                    m23670R(interfaceC17969U0, i14, unsafe.getObject(t9, j10), i11);
                    break;
                case 51:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23630c(i14, ((Double) C17963R0.f57286c.m23374k(j10, t9)).doubleValue());
                    }
                    break;
                case 52:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23636i(((Float) C17963R0.f57286c.m23374k(j10, t9)).floatValue(), i14);
                    }
                    break;
                case 53:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23639l(i14, m23652E(j10, t9));
                    }
                    break;
                case 54:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23648u(i14, m23652E(j10, t9));
                    }
                    break;
                case 55:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23638k(i14, m23651D(j10, t9));
                    }
                    break;
                case 56:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23634g(i14, m23652E(j10, t9));
                    }
                    break;
                case 57:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23632e(i14, m23651D(j10, t9));
                    }
                    break;
                case 58:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23628a(i14, ((Boolean) C17963R0.f57286c.m23374k(j10, t9)).booleanValue());
                    }
                    break;
                case 59:
                    if (m23679t(i14, i11, t9)) {
                        m23654S(i14, unsafe.getObject(t9, j10), interfaceC17969U0);
                    }
                    break;
                case 60:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23641n(i14, unsafe.getObject(t9, j10), m23675o(i11));
                    }
                    break;
                case 61:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23629b(i14, (AbstractC17989h) unsafe.getObject(t9, j10));
                    }
                    break;
                case 62:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23647t(i14, m23651D(j10, t9));
                    }
                    break;
                case 63:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23631d(i14, m23651D(j10, t9));
                    }
                    break;
                case 64:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23643p(i14, m23651D(j10, t9));
                    }
                    break;
                case 65:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23644q(i14, m23652E(j10, t9));
                    }
                    break;
                case 66:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23645r(i14, m23651D(j10, t9));
                    }
                    break;
                case 67:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23646s(i14, m23652E(j10, t9));
                    }
                    break;
                case 68:
                    if (m23679t(i14, i11, t9)) {
                        ((C17997l) interfaceC17969U0).m23637j(i14, unsafe.getObject(t9, j10), m23675o(i11));
                    }
                    break;
            }
            i11 += 3;
            iArr = iArr2;
            itM23174p = it;
            entry = entry2;
        }
        Iterator it2 = itM23174p;
        while (entry != null) {
            abstractC18023y.mo23084j(interfaceC17969U0, entry);
            entry = it2.hasNext() ? (Map.Entry) it2.next() : null;
        }
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
        abstractC17952L0.mo23310s(abstractC17952L0.mo23298g(t9), interfaceC17969U0);
    }

    /* JADX INFO: renamed from: R */
    public final <K, V> void m23670R(InterfaceC17969U0 interfaceC17969U0, int i10, Object obj, int i11) throws IOException {
        if (obj != null) {
            Object objM23674n = m23674n(i11);
            InterfaceC17974Z interfaceC17974Z = this.f57407q;
            interfaceC17974Z.mo23422b(objM23674n);
            Map<?, ?> mapMo23424d = interfaceC17974Z.mo23424d(obj);
            AbstractC17995k abstractC17995k = ((C17997l) interfaceC17969U0).f57388a;
            abstractC17995k.getClass();
            Iterator<Map.Entry<?, ?>> it = mapMo23424d.entrySet().iterator();
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                abstractC17995k.mo23595Q(i10, 2);
                next.getKey();
                next.getValue();
                throw null;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: a */
    public final void mo23085a(T t9, T t10) {
        T t11;
        m23655k(t9);
        t10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f57391a;
            if (i10 >= iArr.length) {
                T t12 = t9;
                Class<?> cls = C17932B0.f57091a;
                AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
                abstractC17952L0.mo23306o(t12, abstractC17952L0.mo23302k(abstractC17952L0.mo23298g(t12), abstractC17952L0.mo23298g(t10)));
                if (this.f57396f) {
                    C17932B0.m23139z(this.f57406p, t12, t10);
                    return;
                }
                return;
            }
            int iM23668P = m23668P(i10);
            long j10 = 1048575 & iM23668P;
            int i11 = iArr[i10];
            switch (m23653O(iM23668P)) {
                case 0:
                    if (!m23678r(i10, t10)) {
                        t11 = t9;
                    } else {
                        C17963R0.e eVar = C17963R0.f57286c;
                        t11 = t9;
                        eVar.mo23366p(t11, j10, eVar.mo23361g(j10, t10));
                        m23664K(i10, t11);
                    }
                    break;
                case 1:
                    if (m23678r(i10, t10)) {
                        C17963R0.e eVar2 = C17963R0.f57286c;
                        eVar2.mo23367q(t9, j10, eVar2.mo23362h(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 2:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23354o(t9, j10, C17963R0.f57286c.m23373j(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 3:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23354o(t9, j10, C17963R0.f57286c.m23373j(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 4:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 5:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23354o(t9, j10, C17963R0.f57286c.m23373j(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 6:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 7:
                    if (m23678r(i10, t10)) {
                        C17963R0.e eVar3 = C17963R0.f57286c;
                        eVar3.mo23364n(eVar3.mo23358d(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 8:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23355p(j10, t9, C17963R0.f57286c.m23374k(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 9:
                    m23682x(t9, i10, t10);
                    t11 = t9;
                    break;
                case 10:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23355p(j10, t9, C17963R0.f57286c.m23374k(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 11:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 12:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 13:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 14:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23354o(t9, j10, C17963R0.f57286c.m23373j(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 15:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23353n(C17963R0.f57286c.m23372i(j10, t10), j10, t9);
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 16:
                    if (m23678r(i10, t10)) {
                        C17963R0.m23354o(t9, j10, C17963R0.f57286c.m23373j(j10, t10));
                        m23664K(i10, t9);
                    }
                    t11 = t9;
                    break;
                case 17:
                    m23682x(t9, i10, t10);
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
                    this.f57404n.mo23380b(j10, t9, t10);
                    t11 = t9;
                    break;
                case 50:
                    Class<?> cls2 = C17932B0.f57091a;
                    C17963R0.e eVar4 = C17963R0.f57286c;
                    C17963R0.m23355p(j10, t9, this.f57407q.mo23421a(eVar4.m23374k(j10, t9), eVar4.m23374k(j10, t10)));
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
                    if (m23679t(i11, i10, t10)) {
                        C17963R0.m23355p(j10, t9, C17963R0.f57286c.m23374k(j10, t10));
                        m23665L(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 60:
                    m23683y(t9, i10, t10);
                    t11 = t9;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m23679t(i11, i10, t10)) {
                        C17963R0.m23355p(j10, t9, C17963R0.f57286c.m23374k(j10, t10));
                        m23665L(i11, i10, t9);
                    }
                    t11 = t9;
                    break;
                case 68:
                    m23683y(t9, i10, t10);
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
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: b */
    public final void mo23086b(T t9) {
        if (m23656s(t9)) {
            if (t9 instanceof AbstractC17943H) {
                AbstractC17943H abstractC17943H = (AbstractC17943H) t9;
                abstractC17943H.setMemoizedSerializedSize(Log.LOG_LEVEL_OFF);
                abstractC17943H.memoizedHashCode = 0;
                abstractC17943H.f57174a = Integer.MAX_VALUE & abstractC17943H.f57174a;
            }
            int length = this.f57391a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iM23668P = m23668P(i10);
                long j10 = 1048575 & iM23668P;
                int iM23653O = m23653O(iM23668P);
                if (iM23653O != 9) {
                    switch (iM23653O) {
                        case 17:
                            if (m23678r(i10, t9)) {
                                m23675o(i10).mo23086b(f57390s.getObject(t9, j10));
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
                            this.f57404n.mo23379a(j10, t9);
                            break;
                        case 50:
                            Unsafe unsafe = f57390s;
                            Object object = unsafe.getObject(t9, j10);
                            if (object != null) {
                                unsafe.putObject(t9, j10, this.f57407q.mo23425e(object));
                            }
                            break;
                    }
                } else if (m23678r(i10, t9)) {
                    m23675o(i10).mo23086b(f57390s.getObject(t9, j10));
                }
            }
            this.f57405o.mo23301j(t9);
            if (this.f57396f) {
                this.f57406p.mo23080f(t9);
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
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: c */
    public final boolean mo23087c(T t9) {
        int iM23653O;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            boolean zM23678r = true;
            if (i11 < this.f57401k) {
                int i13 = this.f57400j[i11];
                int[] iArr = this.f57391a;
                int i14 = iArr[i13];
                int iM23668P = m23668P(i13);
                int i15 = iArr[i13 + 2];
                int i16 = i15 & 1048575;
                int i17 = 1 << (i15 >>> 20);
                if (i16 != i10) {
                    if (i16 != 1048575) {
                        i12 = f57390s.getInt(t9, i16);
                    }
                    i10 = i16;
                }
                if ((268435456 & iM23668P) == 0) {
                    iM23653O = m23653O(iM23668P);
                    if (iM23653O != 9 || iM23653O == 17) {
                        if (i10 == 1048575) {
                            zM23678r = m23678r(i13, t9);
                        } else if ((i17 & i12) == 0) {
                            zM23678r = false;
                        }
                        if (zM23678r) {
                            if (!m23675o(i13).mo23087c(C17963R0.f57286c.m23374k(iM23668P & 1048575, t9))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i11++;
                    } else {
                        if (iM23653O != 27) {
                            if (iM23653O == 60 || iM23653O == 68) {
                                if (m23679t(i14, i13, t9)) {
                                    if (!m23675o(i13).mo23087c(C17963R0.f57286c.m23374k(iM23668P & 1048575, t9))) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            } else if (iM23653O != 49) {
                                if (iM23653O != 50) {
                                    continue;
                                } else {
                                    Object objM23374k = C17963R0.f57286c.m23374k(iM23668P & 1048575, t9);
                                    InterfaceC17974Z interfaceC17974Z = this.f57407q;
                                    if (!interfaceC17974Z.mo23424d(objM23374k).isEmpty()) {
                                        interfaceC17974Z.mo23422b(m23674n(i13));
                                        throw null;
                                    }
                                }
                            }
                            i11++;
                        }
                        List list = (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9);
                        if (list.isEmpty()) {
                            continue;
                        } else {
                            InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i13);
                            for (int i18 = 0; i18 < list.size(); i18++) {
                                if (!interfaceC17930A0M23675o.mo23087c(list.get(i18))) {
                                    break loop0;
                                }
                            }
                        }
                        i11++;
                    }
                } else {
                    if (!(i10 == 1048575 ? m23678r(i13, t9) : (i12 & i17) != 0)) {
                        break;
                    }
                    iM23653O = m23653O(iM23668P);
                    if (iM23653O != 9) {
                    }
                    if (i10 == 1048575) {
                        zM23678r = m23678r(i13, t9);
                    } else if ((i17 & i12) == 0) {
                        zM23678r = false;
                    }
                    if (zM23678r) {
                        if (!m23675o(i13).mo23087c(C17963R0.f57286c.m23374k(iM23668P & 1048575, t9))) {
                            break;
                            break;
                        }
                    } else {
                        continue;
                    }
                    i11++;
                }
            } else if (!this.f57396f || this.f57406p.mo23077c(t9).m23173m()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: d */
    public final T mo23088d() {
        return (T) this.f57403m.mo23686a(this.f57395e);
    }

    /* JADX WARN: Code duplicated, block: B:187:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: e */
    public final void mo23089e(T t9, InterfaceC17969U0 interfaceC17969U0) throws IOException {
        Iterator itM23174p;
        Map.Entry<?, ?> entry;
        int i10;
        boolean z10;
        int i11;
        boolean z11;
        Map.Entry<?, ?> entry2;
        Iterator it;
        C17997l c17997l = (C17997l) interfaceC17969U0;
        c17997l.getClass();
        InterfaceC17969U0.a aVar = InterfaceC17969U0.a.ASCENDING;
        InterfaceC17969U0.a aVar2 = InterfaceC17969U0.a.DESCENDING;
        int[] iArr = this.f57391a;
        AbstractC18023y<?> abstractC18023y = this.f57406p;
        boolean z12 = this.f57396f;
        AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
        int i12 = 1048575;
        boolean z13 = true;
        if (aVar == aVar2) {
            abstractC17952L0.mo23310s(abstractC17952L0.mo23298g(t9), interfaceC17969U0);
            if (z12) {
                C17935D<T> c17935dMo23077c = abstractC18023y.mo23077c(t9);
                if (c17935dMo23077c.f57114a.isEmpty()) {
                    entry2 = null;
                    it = null;
                } else {
                    boolean z14 = c17935dMo23077c.f57116c;
                    C17938E0<T, Object> c17938e0 = c17935dMo23077c.f57114a;
                    if (z14) {
                        if (c17938e0.f57133g == null) {
                            c17938e0.f57133g = new C17938E0.b();
                        }
                        it = new C17955N.b(c17938e0.f57133g.iterator());
                    } else {
                        if (c17938e0.f57133g == null) {
                            c17938e0.f57133g = new C17938E0.b();
                        }
                        it = c17938e0.f57133g.iterator();
                    }
                    entry2 = (Map.Entry) it.next();
                }
            } else {
                entry2 = null;
                it = null;
            }
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iM23668P = m23668P(length);
                int i13 = iArr[length];
                while (entry2 != null && abstractC18023y.mo23075a(entry2) > i13) {
                    abstractC18023y.mo23084j(interfaceC17969U0, entry2);
                    entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch (m23653O(iM23668P)) {
                    case 0:
                        if (m23678r(length, t9)) {
                            c17997l.m23630c(i13, C17963R0.f57286c.mo23361g(iM23668P & 1048575, t9));
                        }
                        break;
                    case 1:
                        if (m23678r(length, t9)) {
                            c17997l.m23636i(C17963R0.f57286c.mo23362h(iM23668P & 1048575, t9), i13);
                        }
                        break;
                    case 2:
                        if (m23678r(length, t9)) {
                            c17997l.m23639l(i13, C17963R0.f57286c.m23373j(iM23668P & 1048575, t9));
                        }
                        break;
                    case 3:
                        if (m23678r(length, t9)) {
                            c17997l.m23648u(i13, C17963R0.f57286c.m23373j(iM23668P & 1048575, t9));
                        }
                        break;
                    case 4:
                        if (m23678r(length, t9)) {
                            c17997l.m23638k(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 5:
                        if (m23678r(length, t9)) {
                            c17997l.m23634g(i13, C17963R0.f57286c.m23373j(iM23668P & 1048575, t9));
                        }
                        break;
                    case 6:
                        if (m23678r(length, t9)) {
                            c17997l.m23632e(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 7:
                        if (m23678r(length, t9)) {
                            c17997l.m23628a(i13, C17963R0.f57286c.mo23358d(iM23668P & 1048575, t9));
                        }
                        break;
                    case 8:
                        if (m23678r(length, t9)) {
                            m23654S(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0);
                        }
                        break;
                    case 9:
                        if (m23678r(length, t9)) {
                            c17997l.m23641n(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), m23675o(length));
                        }
                        break;
                    case 10:
                        if (m23678r(length, t9)) {
                            c17997l.m23629b(i13, (AbstractC17989h) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9));
                        }
                        break;
                    case 11:
                        if (m23678r(length, t9)) {
                            c17997l.m23647t(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 12:
                        if (m23678r(length, t9)) {
                            c17997l.m23631d(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 13:
                        if (m23678r(length, t9)) {
                            c17997l.m23643p(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 14:
                        if (m23678r(length, t9)) {
                            c17997l.m23644q(i13, C17963R0.f57286c.m23373j(iM23668P & 1048575, t9));
                        }
                        break;
                    case 15:
                        if (m23678r(length, t9)) {
                            c17997l.m23645r(i13, C17963R0.f57286c.m23372i(iM23668P & 1048575, t9));
                        }
                        break;
                    case 16:
                        if (m23678r(length, t9)) {
                            c17997l.m23646s(i13, C17963R0.f57286c.m23373j(iM23668P & 1048575, t9));
                        }
                        break;
                    case 17:
                        if (m23678r(length, t9)) {
                            c17997l.m23637j(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), m23675o(length));
                        }
                        break;
                    case 18:
                        C17932B0.m23098E(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 19:
                        C17932B0.m23102I(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 20:
                        C17932B0.m23105L(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 21:
                        C17932B0.m23113T(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 22:
                        C17932B0.m23104K(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 23:
                        C17932B0.m23101H(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 24:
                        C17932B0.m23100G(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 25:
                        C17932B0.m23096C(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 26:
                        C17932B0.m23111R(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0);
                        break;
                    case 27:
                        C17932B0.m23106M(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, m23675o(length));
                        break;
                    case 28:
                        C17932B0.m23097D(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0);
                        break;
                    case 29:
                        C17932B0.m23112S(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 30:
                        C17932B0.m23099F(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 31:
                        C17932B0.m23107N(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 32:
                        C17932B0.m23108O(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 33:
                        C17932B0.m23109P(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 34:
                        C17932B0.m23110Q(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, false);
                        break;
                    case 35:
                        C17932B0.m23098E(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 36:
                        C17932B0.m23102I(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 37:
                        C17932B0.m23105L(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 38:
                        C17932B0.m23113T(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 39:
                        C17932B0.m23104K(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 40:
                        C17932B0.m23101H(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 41:
                        C17932B0.m23100G(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 42:
                        C17932B0.m23096C(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 43:
                        C17932B0.m23112S(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 44:
                        C17932B0.m23099F(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 45:
                        C17932B0.m23107N(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 46:
                        C17932B0.m23108O(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 47:
                        C17932B0.m23109P(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 48:
                        C17932B0.m23110Q(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, true);
                        break;
                    case 49:
                        C17932B0.m23103J(iArr[length], (List) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0, m23675o(length));
                        break;
                    case 50:
                        m23670R(interfaceC17969U0, i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), length);
                        break;
                    case 51:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23630c(i13, ((Double) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9)).doubleValue());
                        }
                        break;
                    case 52:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23636i(((Float) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9)).floatValue(), i13);
                        }
                        break;
                    case 53:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23639l(i13, m23652E(iM23668P & 1048575, t9));
                        }
                        break;
                    case 54:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23648u(i13, m23652E(iM23668P & 1048575, t9));
                        }
                        break;
                    case 55:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23638k(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 56:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23634g(i13, m23652E(iM23668P & 1048575, t9));
                        }
                        break;
                    case 57:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23632e(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 58:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23628a(i13, ((Boolean) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9)).booleanValue());
                        }
                        break;
                    case 59:
                        if (m23679t(i13, length, t9)) {
                            m23654S(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), interfaceC17969U0);
                        }
                        break;
                    case 60:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23641n(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), m23675o(length));
                        }
                        break;
                    case 61:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23629b(i13, (AbstractC17989h) C17963R0.f57286c.m23374k(iM23668P & 1048575, t9));
                        }
                        break;
                    case 62:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23647t(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 63:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23631d(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 64:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23643p(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 65:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23644q(i13, m23652E(iM23668P & 1048575, t9));
                        }
                        break;
                    case 66:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23645r(i13, m23651D(iM23668P & 1048575, t9));
                        }
                        break;
                    case 67:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23646s(i13, m23652E(iM23668P & 1048575, t9));
                        }
                        break;
                    case 68:
                        if (m23679t(i13, length, t9)) {
                            c17997l.m23637j(i13, C17963R0.f57286c.m23374k(iM23668P & 1048575, t9), m23675o(length));
                        }
                        break;
                }
            }
            while (entry2 != null) {
                abstractC18023y.mo23084j(interfaceC17969U0, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            return;
        }
        if (!this.f57398h) {
            m23669Q(t9, interfaceC17969U0);
            return;
        }
        if (z12) {
            C17935D<T> c17935dMo23077c2 = abstractC18023y.mo23077c(t9);
            if (c17935dMo23077c2.f57114a.isEmpty()) {
                itM23174p = null;
                entry = null;
            } else {
                itM23174p = c17935dMo23077c2.m23174p();
                entry = (Map.Entry) itM23174p.next();
            }
        } else {
            itM23174p = null;
            entry = null;
        }
        int length2 = iArr.length;
        int i14 = 0;
        while (i14 < length2) {
            int iM23668P2 = m23668P(i14);
            int i15 = iArr[i14];
            while (true) {
                i10 = i12;
                if (entry != null && abstractC18023y.mo23075a(entry) <= i15) {
                    abstractC18023y.mo23084j(interfaceC17969U0, entry);
                    entry = itM23174p.hasNext() ? (Map.Entry) itM23174p.next() : null;
                    i12 = i10;
                }
            }
            switch (m23653O(iM23668P2)) {
                case 0:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23630c(i15, C17963R0.f57286c.mo23361g(iM23668P2 & i10, t9));
                    }
                    break;
                case 1:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23636i(C17963R0.f57286c.mo23362h(iM23668P2 & i10, t9), i15);
                    }
                    break;
                case 2:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23639l(i15, C17963R0.f57286c.m23373j(iM23668P2 & i10, t9));
                    }
                    break;
                case 3:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23648u(i15, C17963R0.f57286c.m23373j(iM23668P2 & i10, t9));
                    }
                    break;
                case 4:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23638k(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 5:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23634g(i15, C17963R0.f57286c.m23373j(iM23668P2 & i10, t9));
                    }
                    break;
                case 6:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23632e(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 7:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23628a(i15, C17963R0.f57286c.mo23358d(iM23668P2 & i10, t9));
                    }
                    break;
                case 8:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        m23654S(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0);
                    }
                    break;
                case 9:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23641n(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), m23675o(i11));
                    }
                    break;
                case 10:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23629b(i15, (AbstractC17989h) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9));
                    }
                    break;
                case 11:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23647t(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 12:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23631d(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 13:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23643p(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 14:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23644q(i15, C17963R0.f57286c.m23373j(iM23668P2 & i10, t9));
                    }
                    break;
                case 15:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23645r(i15, C17963R0.f57286c.m23372i(iM23668P2 & i10, t9));
                    }
                    break;
                case 16:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23646s(i15, C17963R0.f57286c.m23373j(iM23668P2 & i10, t9));
                    }
                    break;
                case 17:
                    z10 = z13;
                    i11 = i14;
                    if (m23678r(i11, t9)) {
                        c17997l.m23637j(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), m23675o(i11));
                    }
                    break;
                case 18:
                    i11 = i14;
                    C17932B0.m23098E(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 19:
                    i11 = i14;
                    C17932B0.m23102I(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 20:
                    i11 = i14;
                    C17932B0.m23105L(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 21:
                    i11 = i14;
                    C17932B0.m23113T(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 22:
                    i11 = i14;
                    C17932B0.m23104K(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 23:
                    i11 = i14;
                    C17932B0.m23101H(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 24:
                    i11 = i14;
                    C17932B0.m23100G(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 25:
                    i11 = i14;
                    C17932B0.m23096C(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 26:
                    i11 = i14;
                    C17932B0.m23111R(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0);
                    z10 = true;
                    break;
                case 27:
                    i11 = i14;
                    C17932B0.m23106M(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, m23675o(i11));
                    z10 = true;
                    break;
                case 28:
                    i11 = i14;
                    C17932B0.m23097D(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0);
                    z10 = true;
                    break;
                case 29:
                    i11 = i14;
                    C17932B0.m23112S(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 30:
                    i11 = i14;
                    C17932B0.m23099F(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 31:
                    i11 = i14;
                    C17932B0.m23107N(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 32:
                    i11 = i14;
                    C17932B0.m23108O(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 33:
                    i11 = i14;
                    C17932B0.m23109P(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = true;
                    break;
                case 34:
                    boolean z15 = z13;
                    i11 = i14;
                    C17932B0.m23110Q(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, false);
                    z10 = z15;
                    break;
                case 35:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23098E(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 36:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23102I(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 37:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23105L(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 38:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23113T(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 39:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23104K(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 40:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23101H(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 41:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23100G(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 42:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23096C(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 43:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23112S(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 44:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23099F(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 45:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23107N(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 46:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23108O(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 47:
                    z11 = z13;
                    i11 = i14;
                    C17932B0.m23109P(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, z11);
                    z10 = z11;
                    break;
                case 48:
                    i11 = i14;
                    z11 = true;
                    C17932B0.m23110Q(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, true);
                    z10 = z11;
                    break;
                case 49:
                    i11 = i14;
                    C17932B0.m23103J(iArr[i11], (List) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0, m23675o(i11));
                    z10 = true;
                    break;
                case 50:
                    i11 = i14;
                    m23670R(interfaceC17969U0, i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), i11);
                    z10 = true;
                    break;
                case 51:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23630c(i15, ((Double) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9)).doubleValue());
                    }
                    z10 = true;
                    break;
                case 52:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23636i(((Float) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9)).floatValue(), i15);
                    }
                    z10 = true;
                    break;
                case 53:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23639l(i15, m23652E(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 54:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23648u(i15, m23652E(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 55:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23638k(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 56:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23634g(i15, m23652E(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 57:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23632e(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 58:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23628a(i15, ((Boolean) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9)).booleanValue());
                    }
                    z10 = true;
                    break;
                case 59:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        m23654S(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), interfaceC17969U0);
                    }
                    z10 = true;
                    break;
                case 60:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23641n(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), m23675o(i11));
                    }
                    z10 = true;
                    break;
                case 61:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23629b(i15, (AbstractC17989h) C17963R0.f57286c.m23374k(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 62:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23647t(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 63:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23631d(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 64:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23643p(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 65:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23644q(i15, m23652E(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 66:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23645r(i15, m23651D(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 67:
                    i11 = i14;
                    if (m23679t(i15, i11, t9)) {
                        c17997l.m23646s(i15, m23652E(iM23668P2 & i10, t9));
                    }
                    z10 = true;
                    break;
                case 68:
                    if (m23679t(i15, i14, t9)) {
                        i11 = i14;
                        c17997l.m23637j(i15, C17963R0.f57286c.m23374k(iM23668P2 & i10, t9), m23675o(i11));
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
            abstractC18023y.mo23084j(interfaceC17969U0, entry);
            entry = itM23174p.hasNext() ? (Map.Entry) itM23174p.next() : null;
        }
        abstractC17952L0.mo23310s(abstractC17952L0.mo23298g(t9), interfaceC17969U0);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: f */
    public final int mo23090f(AbstractC17977b abstractC17977b) {
        return this.f57398h ? m23677q(abstractC17977b) : m23676p(abstractC17977b);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: g */
    public final void mo23091g(T t9, InterfaceC18024y0 interfaceC18024y0, C18021x c18021x) throws IOException {
        c18021x.getClass();
        m23655k(t9);
        m23680v(this.f57405o, this.f57406p, t9, interfaceC18024y0, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: h */
    public final int mo23092h(AbstractC17943H abstractC17943H) {
        int i10;
        int iM23278c;
        int[] iArr = this.f57391a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iM23668P = m23668P(i12);
            int i13 = iArr[i12];
            long j10 = 1048575 & iM23668P;
            int iHashCode = 37;
            switch (m23653O(iM23668P)) {
                case 0:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(Double.doubleToLongBits(C17963R0.f57286c.mo23361g(j10, abstractC17943H)));
                    i11 = iM23278c + i10;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iM23278c = Float.floatToIntBits(C17963R0.f57286c.mo23362h(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(C17963R0.f57286c.m23373j(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(C17963R0.f57286c.m23373j(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(C17963R0.f57286c.m23373j(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23277b(C17963R0.f57286c.mo23358d(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iM23278c = ((String) C17963R0.f57286c.m23374k(j10, abstractC17943H)).hashCode();
                    i11 = iM23278c + i10;
                    break;
                case 9:
                    Object objM23374k = C17963R0.f57286c.m23374k(j10, abstractC17943H);
                    if (objM23374k != null) {
                        iHashCode = objM23374k.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                    i11 = iM23278c + i10;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(C17963R0.f57286c.m23373j(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23372i(j10, abstractC17943H);
                    i11 = iM23278c + i10;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iM23278c = C17949K.m23278c(C17963R0.f57286c.m23373j(j10, abstractC17943H));
                    i11 = iM23278c + i10;
                    break;
                case 17:
                    Object objM23374k2 = C17963R0.f57286c.m23374k(j10, abstractC17943H);
                    if (objM23374k2 != null) {
                        iHashCode = objM23374k2.hashCode();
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
                    iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                    i11 = iM23278c + i10;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                    i11 = iM23278c + i10;
                    break;
                case 51:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(Double.doubleToLongBits(((Double) C17963R0.f57286c.m23374k(j10, abstractC17943H)).doubleValue()));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 52:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = Float.floatToIntBits(((Float) C17963R0.f57286c.m23374k(j10, abstractC17943H)).floatValue());
                        i11 = iM23278c + i10;
                    }
                    break;
                case 53:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(m23652E(j10, abstractC17943H));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 54:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(m23652E(j10, abstractC17943H));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 55:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 56:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(m23652E(j10, abstractC17943H));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 57:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 58:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23277b(((Boolean) C17963R0.f57286c.m23374k(j10, abstractC17943H)).booleanValue());
                        i11 = iM23278c + i10;
                    }
                    break;
                case 59:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = ((String) C17963R0.f57286c.m23374k(j10, abstractC17943H)).hashCode();
                        i11 = iM23278c + i10;
                    }
                    break;
                case 60:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                        i11 = iM23278c + i10;
                    }
                    break;
                case 61:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                        i11 = iM23278c + i10;
                    }
                    break;
                case 62:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 63:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 64:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 65:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(m23652E(j10, abstractC17943H));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 66:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = m23651D(j10, abstractC17943H);
                        i11 = iM23278c + i10;
                    }
                    break;
                case 67:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17949K.m23278c(m23652E(j10, abstractC17943H));
                        i11 = iM23278c + i10;
                    }
                    break;
                case 68:
                    if (m23679t(i13, i12, abstractC17943H)) {
                        i10 = i11 * 53;
                        iM23278c = C17963R0.f57286c.m23374k(j10, abstractC17943H).hashCode();
                        i11 = iM23278c + i10;
                    }
                    break;
            }
        }
        int iHashCode2 = this.f57405o.mo23298g(abstractC17943H).hashCode() + (i11 * 53);
        if (!this.f57396f) {
            return iHashCode2;
        }
        return this.f57406p.mo23077c(abstractC17943H).f57114a.hashCode() + (iHashCode2 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.protobuf.InterfaceC17930A0
    /* JADX INFO: renamed from: i */
    public final boolean mo23093i(AbstractC17943H abstractC17943H, AbstractC17943H abstractC17943H2) {
        int[] iArr = this.f57391a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            boolean zM23094A = true;
            if (i10 < length) {
                int iM23668P = m23668P(i10);
                long j10 = iM23668P & 1048575;
                switch (m23653O(iM23668P)) {
                    case 0:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar = C17963R0.f57286c;
                            if (Double.doubleToLongBits(eVar.mo23361g(j10, abstractC17943H)) != Double.doubleToLongBits(eVar.mo23361g(j10, abstractC17943H2))) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 1:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar2 = C17963R0.f57286c;
                            if (Float.floatToIntBits(eVar2.mo23362h(j10, abstractC17943H)) != Float.floatToIntBits(eVar2.mo23362h(j10, abstractC17943H2))) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 2:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar3 = C17963R0.f57286c;
                            if (eVar3.m23373j(j10, abstractC17943H) != eVar3.m23373j(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 3:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar4 = C17963R0.f57286c;
                            if (eVar4.m23373j(j10, abstractC17943H) != eVar4.m23373j(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 4:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar5 = C17963R0.f57286c;
                            if (eVar5.m23372i(j10, abstractC17943H) != eVar5.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 5:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar6 = C17963R0.f57286c;
                            if (eVar6.m23373j(j10, abstractC17943H) != eVar6.m23373j(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 6:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar7 = C17963R0.f57286c;
                            if (eVar7.m23372i(j10, abstractC17943H) != eVar7.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 7:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar8 = C17963R0.f57286c;
                            if (eVar8.mo23358d(j10, abstractC17943H) != eVar8.mo23358d(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 8:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar9 = C17963R0.f57286c;
                            if (!C17932B0.m23094A(eVar9.m23374k(j10, abstractC17943H), eVar9.m23374k(j10, abstractC17943H2))) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 9:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar10 = C17963R0.f57286c;
                            if (!C17932B0.m23094A(eVar10.m23374k(j10, abstractC17943H), eVar10.m23374k(j10, abstractC17943H2))) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 10:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar11 = C17963R0.f57286c;
                            if (!C17932B0.m23094A(eVar11.m23374k(j10, abstractC17943H), eVar11.m23374k(j10, abstractC17943H2))) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 11:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar12 = C17963R0.f57286c;
                            if (eVar12.m23372i(j10, abstractC17943H) != eVar12.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 12:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar13 = C17963R0.f57286c;
                            if (eVar13.m23372i(j10, abstractC17943H) != eVar13.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 13:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar14 = C17963R0.f57286c;
                            if (eVar14.m23372i(j10, abstractC17943H) != eVar14.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 14:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar15 = C17963R0.f57286c;
                            if (eVar15.m23373j(j10, abstractC17943H) != eVar15.m23373j(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 15:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar16 = C17963R0.f57286c;
                            if (eVar16.m23372i(j10, abstractC17943H) != eVar16.m23372i(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 16:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar17 = C17963R0.f57286c;
                            if (eVar17.m23373j(j10, abstractC17943H) != eVar17.m23373j(j10, abstractC17943H2)) {
                                zM23094A = false;
                            }
                        }
                        break;
                    case 17:
                        if (!m23671j(abstractC17943H, abstractC17943H2, i10)) {
                            zM23094A = false;
                        } else {
                            C17963R0.e eVar18 = C17963R0.f57286c;
                            if (!C17932B0.m23094A(eVar18.m23374k(j10, abstractC17943H), eVar18.m23374k(j10, abstractC17943H2))) {
                                zM23094A = false;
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
                        C17963R0.e eVar19 = C17963R0.f57286c;
                        zM23094A = C17932B0.m23094A(eVar19.m23374k(j10, abstractC17943H), eVar19.m23374k(j10, abstractC17943H2));
                        break;
                    case 50:
                        C17963R0.e eVar20 = C17963R0.f57286c;
                        zM23094A = C17932B0.m23094A(eVar20.m23374k(j10, abstractC17943H), eVar20.m23374k(j10, abstractC17943H2));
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
                        C17963R0.e eVar21 = C17963R0.f57286c;
                        if (eVar21.m23372i(j11, abstractC17943H) != eVar21.m23372i(j11, abstractC17943H2) || !C17932B0.m23094A(eVar21.m23374k(j10, abstractC17943H), eVar21.m23374k(j10, abstractC17943H2))) {
                            zM23094A = false;
                        }
                        break;
                }
                if (zM23094A) {
                    i10 += 3;
                }
            } else {
                AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
                if (abstractC17952L0.mo23298g(abstractC17943H).equals(abstractC17952L0.mo23298g(abstractC17943H2))) {
                    if (!this.f57396f) {
                        return true;
                    }
                    AbstractC18023y<?> abstractC18023y = this.f57406p;
                    return abstractC18023y.mo23077c(abstractC17943H).equals(abstractC18023y.mo23077c(abstractC17943H2));
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m23671j(AbstractC17943H abstractC17943H, AbstractC17943H abstractC17943H2, int i10) {
        return m23678r(i10, abstractC17943H) == m23678r(i10, abstractC17943H2);
    }

    /* JADX INFO: renamed from: l */
    public final void m23672l(Object obj, int i10, Object obj2, AbstractC17952L0 abstractC17952L0, Object obj3) {
        C17949K.e eVarM23673m;
        int i11 = this.f57391a[i10];
        Object objM23374k = C17963R0.f57286c.m23374k(m23668P(i10) & 1048575, obj);
        if (objM23374k == null || (eVarM23673m = m23673m(i10)) == null) {
            return;
        }
        InterfaceC17974Z interfaceC17974Z = this.f57407q;
        Map<?, ?> mapMo23423c = interfaceC17974Z.mo23423c(objM23374k);
        interfaceC17974Z.mo23422b(m23674n(i10));
        for (Map.Entry<?, ?> entry : mapMo23423c.entrySet()) {
            if (!eVarM23673m.mo23279a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    abstractC17952L0.mo23297f(obj3);
                }
                entry.getKey();
                entry.getValue();
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final C17949K.e m23673m(int i10) {
        return (C17949K.e) this.f57392b[C2462J.m3877b(i10, 3, 2, 1)];
    }

    /* JADX INFO: renamed from: n */
    public final Object m23674n(int i10) {
        return this.f57392b[(i10 / 3) * 2];
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC17930A0 m23675o(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f57392b;
        InterfaceC17930A0 interfaceC17930A0 = (InterfaceC17930A0) objArr[i11];
        if (interfaceC17930A0 != null) {
            return interfaceC17930A0;
        }
        InterfaceC17930A0<T> interfaceC17930A0M23991a = C18018v0.f57972c.m23991a((Class) objArr[i11 + 1]);
        objArr[i11] = interfaceC17930A0M23991a;
        return interfaceC17930A0M23991a;
    }

    /* JADX INFO: renamed from: p */
    public final int m23676p(AbstractC17977b abstractC17977b) {
        int i10;
        int i11;
        int iM23562e;
        int iM23574q;
        int iM23573p;
        int iM23560c;
        int iM23574q2;
        int iM23574q3;
        int iM23574q4;
        int iM23576s;
        int iM23574q5;
        int iM23578u;
        int iM23567j;
        Unsafe unsafe = f57390s;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int iM23559b = 0;
        int i15 = 0;
        while (true) {
            int[] iArr = this.f57391a;
            if (i14 >= iArr.length) {
                AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
                int iMo23299h = abstractC17952L0.mo23299h(abstractC17952L0.mo23298g(abstractC17977b)) + iM23559b;
                return this.f57396f ? this.f57406p.mo23077c(abstractC17977b).m23171k() + iMo23299h : iMo23299h;
            }
            int iM23668P = m23668P(i14);
            int i16 = iArr[i14];
            int iM23653O = m23653O(iM23668P);
            boolean z10 = this.f57399i;
            if (iM23653O <= 17) {
                i10 = iArr[i14 + 2];
                int i17 = i10 & i12;
                i11 = 1 << (i10 >>> 20);
                if (i17 != i13) {
                    i15 = unsafe.getInt(abstractC17977b, i17);
                    i13 = i17;
                }
            } else {
                i10 = (!z10 || iM23653O < EnumC17937E.DOUBLE_LIST_PACKED.m23202e() || iM23653O > EnumC17937E.SINT64_LIST_PACKED.m23202e()) ? 0 : iArr[i14 + 2] & i12;
                i11 = 0;
            }
            long j10 = iM23668P & i12;
            switch (iM23653O) {
                case 0:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23562e(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 1:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23566i(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 2:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23570m(i16, unsafe.getLong(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 3:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23577t(i16, unsafe.getLong(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 4:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23568k(i16, unsafe.getInt(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 5:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23565h(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 6:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23564g(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 7:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23559b(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 8:
                    if ((i15 & i11) != 0) {
                        Object object = unsafe.getObject(abstractC17977b, j10);
                        if (object instanceof AbstractC17989h) {
                            iM23560c = AbstractC17995k.m23560c(i16, (AbstractC17989h) object);
                        } else {
                            iM23574q = AbstractC17995k.m23574q(i16);
                            iM23573p = AbstractC17995k.m23573p((String) object);
                            iM23560c = iM23573p + iM23574q;
                        }
                        iM23559b = iM23560c + iM23559b;
                    }
                    break;
                case 9:
                    if ((i15 & i11) != 0) {
                        iM23562e = C17932B0.m23125l(i16, unsafe.getObject(abstractC17977b, j10), m23675o(i14));
                        iM23559b += iM23562e;
                    }
                    break;
                case 10:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23560c(i16, (AbstractC17989h) unsafe.getObject(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 11:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23575r(i16, unsafe.getInt(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 12:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23563f(i16, unsafe.getInt(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 13:
                    if ((i15 & i11) != 0) {
                        iM23574q2 = AbstractC17995k.m23574q(i16);
                        iM23562e = iM23574q2 + 4;
                        iM23559b += iM23562e;
                    }
                    break;
                case 14:
                    if ((i15 & i11) != 0) {
                        iM23574q3 = AbstractC17995k.m23574q(i16);
                        iM23562e = iM23574q3 + 8;
                        iM23559b += iM23562e;
                    }
                    break;
                case 15:
                    if ((i15 & i11) != 0) {
                        int i18 = unsafe.getInt(abstractC17977b, j10);
                        iM23574q4 = AbstractC17995k.m23574q(i16);
                        iM23576s = AbstractC17995k.m23576s((i18 >> 31) ^ (i18 << 1));
                        iM23562e = iM23576s + iM23574q4;
                        iM23559b += iM23562e;
                    }
                    break;
                case 16:
                    if ((i15 & i11) != 0) {
                        long j11 = unsafe.getLong(abstractC17977b, j10);
                        iM23574q5 = AbstractC17995k.m23574q(i16);
                        iM23578u = AbstractC17995k.m23578u((j11 >> 63) ^ (j11 << 1));
                        iM23562e = iM23578u + iM23574q5;
                        iM23559b += iM23562e;
                    }
                    break;
                case 17:
                    if ((i15 & i11) != 0) {
                        iM23562e = AbstractC17995k.m23567j(i16, (InterfaceC17988g0) unsafe.getObject(abstractC17977b, j10), m23675o(i14));
                        iM23559b += iM23562e;
                    }
                    break;
                case 18:
                    iM23562e = C17932B0.m23119f(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 19:
                    iM23562e = C17932B0.m23117d(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 20:
                    iM23562e = C17932B0.m23123j(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 21:
                    iM23562e = C17932B0.m23134u(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 22:
                    iM23562e = C17932B0.m23121h(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 23:
                    iM23562e = C17932B0.m23119f(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 24:
                    iM23562e = C17932B0.m23117d(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 25:
                    List list = (List) unsafe.getObject(abstractC17977b, j10);
                    Class<?> cls = C17932B0.f57091a;
                    int size = list.size();
                    iM23559b += size == 0 ? 0 : AbstractC17995k.m23559b(i16) * size;
                    break;
                case 26:
                    iM23562e = C17932B0.m23131r(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 27:
                    iM23562e = C17932B0.m23126m(i16, (List) unsafe.getObject(abstractC17977b, j10), m23675o(i14));
                    iM23559b += iM23562e;
                    break;
                case 28:
                    iM23562e = C17932B0.m23114a(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 29:
                    iM23562e = C17932B0.m23132s(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 30:
                    iM23562e = C17932B0.m23115b(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 31:
                    iM23562e = C17932B0.m23117d(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 32:
                    iM23562e = C17932B0.m23119f(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 33:
                    iM23562e = C17932B0.m23127n(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 34:
                    iM23562e = C17932B0.m23129p(i16, (List) unsafe.getObject(abstractC17977b, j10));
                    iM23559b += iM23562e;
                    break;
                case 35:
                    int iM23120g = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23120g);
                        }
                        iM23559b = C2505j.m3996a(iM23120g, AbstractC17995k.m23574q(i16), iM23120g, iM23559b);
                    }
                    break;
                case 36:
                    int iM23118e = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23118e);
                        }
                        iM23559b = C2505j.m3996a(iM23118e, AbstractC17995k.m23574q(i16), iM23118e, iM23559b);
                    }
                    break;
                case 37:
                    int iM23124k = C17932B0.m23124k((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23124k > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23124k);
                        }
                        iM23559b = C2505j.m3996a(iM23124k, AbstractC17995k.m23574q(i16), iM23124k, iM23559b);
                    }
                    break;
                case 38:
                    int iM23135v = C17932B0.m23135v((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23135v > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23135v);
                        }
                        iM23559b = C2505j.m3996a(iM23135v, AbstractC17995k.m23574q(i16), iM23135v, iM23559b);
                    }
                    break;
                case 39:
                    int iM23122i = C17932B0.m23122i((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23122i > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23122i);
                        }
                        iM23559b = C2505j.m3996a(iM23122i, AbstractC17995k.m23574q(i16), iM23122i, iM23559b);
                    }
                    break;
                case 40:
                    int iM23120g2 = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23120g2);
                        }
                        iM23559b = C2505j.m3996a(iM23120g2, AbstractC17995k.m23574q(i16), iM23120g2, iM23559b);
                    }
                    break;
                case 41:
                    int iM23118e2 = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23118e2);
                        }
                        iM23559b = C2505j.m3996a(iM23118e2, AbstractC17995k.m23574q(i16), iM23118e2, iM23559b);
                    }
                    break;
                case 42:
                    List list2 = (List) unsafe.getObject(abstractC17977b, j10);
                    Class<?> cls2 = C17932B0.f57091a;
                    int size2 = list2.size();
                    if (size2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, size2);
                        }
                        iM23559b = C2505j.m3996a(size2, AbstractC17995k.m23574q(i16), size2, iM23559b);
                    }
                    break;
                case 43:
                    int iM23133t = C17932B0.m23133t((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23133t > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23133t);
                        }
                        iM23559b = C2505j.m3996a(iM23133t, AbstractC17995k.m23574q(i16), iM23133t, iM23559b);
                    }
                    break;
                case 44:
                    int iM23116c = C17932B0.m23116c((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23116c > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23116c);
                        }
                        iM23559b = C2505j.m3996a(iM23116c, AbstractC17995k.m23574q(i16), iM23116c, iM23559b);
                    }
                    break;
                case 45:
                    int iM23118e3 = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23118e3);
                        }
                        iM23559b = C2505j.m3996a(iM23118e3, AbstractC17995k.m23574q(i16), iM23118e3, iM23559b);
                    }
                    break;
                case 46:
                    int iM23120g3 = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23120g3);
                        }
                        iM23559b = C2505j.m3996a(iM23120g3, AbstractC17995k.m23574q(i16), iM23120g3, iM23559b);
                    }
                    break;
                case 47:
                    int iM23128o = C17932B0.m23128o((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23128o > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23128o);
                        }
                        iM23559b = C2505j.m3996a(iM23128o, AbstractC17995k.m23574q(i16), iM23128o, iM23559b);
                    }
                    break;
                case 48:
                    int iM23130q = C17932B0.m23130q((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23130q > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i10, iM23130q);
                        }
                        iM23559b = C2505j.m3996a(iM23130q, AbstractC17995k.m23574q(i16), iM23130q, iM23559b);
                    }
                    break;
                case 49:
                    List list3 = (List) unsafe.getObject(abstractC17977b, j10);
                    InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i14);
                    Class<?> cls3 = C17932B0.f57091a;
                    int size3 = list3.size();
                    if (size3 == 0) {
                        iM23567j = 0;
                    } else {
                        iM23567j = 0;
                        for (int i19 = 0; i19 < size3; i19++) {
                            iM23567j += AbstractC17995k.m23567j(i16, (InterfaceC17988g0) list3.get(i19), interfaceC17930A0M23675o);
                        }
                    }
                    iM23559b += iM23567j;
                    break;
                case 50:
                    this.f57407q.mo23426f(unsafe.getObject(abstractC17977b, j10), i16, m23674n(i14));
                    break;
                case 51:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23562e(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 52:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23566i(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 53:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23570m(i16, m23652E(j10, abstractC17977b));
                        iM23559b += iM23562e;
                    }
                    break;
                case 54:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23577t(i16, m23652E(j10, abstractC17977b));
                        iM23559b += iM23562e;
                    }
                    break;
                case 55:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23568k(i16, m23651D(j10, abstractC17977b));
                        iM23559b += iM23562e;
                    }
                    break;
                case 56:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23565h(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 57:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23564g(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 58:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23559b(i16);
                        iM23559b += iM23562e;
                    }
                    break;
                case 59:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        Object object2 = unsafe.getObject(abstractC17977b, j10);
                        if (object2 instanceof AbstractC17989h) {
                            iM23560c = AbstractC17995k.m23560c(i16, (AbstractC17989h) object2);
                        } else {
                            iM23574q = AbstractC17995k.m23574q(i16);
                            iM23573p = AbstractC17995k.m23573p((String) object2);
                            iM23560c = iM23573p + iM23574q;
                        }
                        iM23559b = iM23560c + iM23559b;
                    }
                    break;
                case 60:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = C17932B0.m23125l(i16, unsafe.getObject(abstractC17977b, j10), m23675o(i14));
                        iM23559b += iM23562e;
                    }
                    break;
                case 61:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23560c(i16, (AbstractC17989h) unsafe.getObject(abstractC17977b, j10));
                        iM23559b += iM23562e;
                    }
                    break;
                case 62:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23575r(i16, m23651D(j10, abstractC17977b));
                        iM23559b += iM23562e;
                    }
                    break;
                case 63:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23563f(i16, m23651D(j10, abstractC17977b));
                        iM23559b += iM23562e;
                    }
                    break;
                case 64:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23574q2 = AbstractC17995k.m23574q(i16);
                        iM23562e = iM23574q2 + 4;
                        iM23559b += iM23562e;
                    }
                    break;
                case 65:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23574q3 = AbstractC17995k.m23574q(i16);
                        iM23562e = iM23574q3 + 8;
                        iM23559b += iM23562e;
                    }
                    break;
                case 66:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        int iM23651D = m23651D(j10, abstractC17977b);
                        iM23574q4 = AbstractC17995k.m23574q(i16);
                        iM23576s = AbstractC17995k.m23576s((iM23651D >> 31) ^ (iM23651D << 1));
                        iM23562e = iM23576s + iM23574q4;
                        iM23559b += iM23562e;
                    }
                    break;
                case 67:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        long jM23652E = m23652E(j10, abstractC17977b);
                        iM23574q5 = AbstractC17995k.m23574q(i16);
                        iM23578u = AbstractC17995k.m23578u((jM23652E >> 63) ^ (jM23652E << 1));
                        iM23562e = iM23578u + iM23574q5;
                        iM23559b += iM23562e;
                    }
                    break;
                case 68:
                    if (m23679t(i16, i14, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23567j(i16, (InterfaceC17988g0) unsafe.getObject(abstractC17977b, j10), m23675o(i14));
                        iM23559b += iM23562e;
                    }
                    break;
            }
            i14 += 3;
            i12 = 1048575;
        }
    }

    /* JADX INFO: renamed from: q */
    public final int m23677q(AbstractC17977b abstractC17977b) {
        int iM23562e;
        int iM23574q;
        int iM23573p;
        int iM23560c;
        int iM23574q2;
        int iM23574q3;
        int iM23574q4;
        int iM23576s;
        int iM23574q5;
        int iM23578u;
        int iM23559b;
        int iM23567j;
        Unsafe unsafe = f57390s;
        int i10 = 0;
        int iM3996a = 0;
        while (true) {
            int[] iArr = this.f57391a;
            if (i10 >= iArr.length) {
                AbstractC17952L0<?, ?> abstractC17952L0 = this.f57405o;
                return abstractC17952L0.mo23299h(abstractC17952L0.mo23298g(abstractC17977b)) + iM3996a;
            }
            int iM23668P = m23668P(i10);
            int iM23653O = m23653O(iM23668P);
            int i11 = iArr[i10];
            long j10 = iM23668P & 1048575;
            int i12 = (iM23653O < EnumC17937E.DOUBLE_LIST_PACKED.m23202e() || iM23653O > EnumC17937E.SINT64_LIST_PACKED.m23202e()) ? 0 : iArr[i10 + 2] & 1048575;
            boolean z10 = this.f57399i;
            switch (iM23653O) {
                case 0:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23562e(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 1:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23566i(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 2:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23570m(i11, C17963R0.f57286c.m23373j(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 3:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23577t(i11, C17963R0.f57286c.m23373j(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 4:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23568k(i11, C17963R0.f57286c.m23372i(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 5:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23565h(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 6:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23564g(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 7:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23559b(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 8:
                    if (m23678r(i10, abstractC17977b)) {
                        Object objM23374k = C17963R0.f57286c.m23374k(j10, abstractC17977b);
                        if (objM23374k instanceof AbstractC17989h) {
                            iM23560c = AbstractC17995k.m23560c(i11, (AbstractC17989h) objM23374k);
                        } else {
                            iM23574q = AbstractC17995k.m23574q(i11);
                            iM23573p = AbstractC17995k.m23573p((String) objM23374k);
                            iM23560c = iM23573p + iM23574q;
                        }
                        iM3996a = iM23560c + iM3996a;
                    }
                    break;
                case 9:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = C17932B0.m23125l(i11, C17963R0.f57286c.m23374k(j10, abstractC17977b), m23675o(i10));
                        iM3996a += iM23562e;
                    }
                    break;
                case 10:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23560c(i11, (AbstractC17989h) C17963R0.f57286c.m23374k(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 11:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23575r(i11, C17963R0.f57286c.m23372i(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 12:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23563f(i11, C17963R0.f57286c.m23372i(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 13:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23574q2 = AbstractC17995k.m23574q(i11);
                        iM23562e = iM23574q2 + 4;
                        iM3996a += iM23562e;
                    }
                    break;
                case 14:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23574q3 = AbstractC17995k.m23574q(i11);
                        iM23562e = iM23574q3 + 8;
                        iM3996a += iM23562e;
                    }
                    break;
                case 15:
                    if (m23678r(i10, abstractC17977b)) {
                        int iM23372i = C17963R0.f57286c.m23372i(j10, abstractC17977b);
                        iM23574q4 = AbstractC17995k.m23574q(i11);
                        iM23576s = AbstractC17995k.m23576s((iM23372i >> 31) ^ (iM23372i << 1));
                        iM23562e = iM23576s + iM23574q4;
                        iM3996a += iM23562e;
                    }
                    break;
                case 16:
                    if (m23678r(i10, abstractC17977b)) {
                        long jM23373j = C17963R0.f57286c.m23373j(j10, abstractC17977b);
                        iM23574q5 = AbstractC17995k.m23574q(i11);
                        iM23578u = AbstractC17995k.m23578u((jM23373j << 1) ^ (jM23373j >> 63));
                        iM23559b = iM23578u + iM23574q5;
                        iM3996a += iM23559b;
                    }
                    break;
                case 17:
                    if (m23678r(i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23567j(i11, (InterfaceC17988g0) C17963R0.f57286c.m23374k(j10, abstractC17977b), m23675o(i10));
                        iM3996a += iM23562e;
                    }
                    break;
                case 18:
                    iM23562e = C17932B0.m23119f(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 19:
                    iM23562e = C17932B0.m23117d(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 20:
                    iM23562e = C17932B0.m23123j(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 21:
                    iM23562e = C17932B0.m23134u(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 22:
                    iM23562e = C17932B0.m23121h(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 23:
                    iM23562e = C17932B0.m23119f(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 24:
                    iM23562e = C17932B0.m23117d(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 25:
                    List listM23657u = m23657u(abstractC17977b, j10);
                    Class<?> cls = C17932B0.f57091a;
                    int size = listM23657u.size();
                    iM23559b = size == 0 ? 0 : AbstractC17995k.m23559b(i11) * size;
                    iM3996a += iM23559b;
                    break;
                case 26:
                    iM23562e = C17932B0.m23131r(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 27:
                    iM23562e = C17932B0.m23126m(i11, m23657u(abstractC17977b, j10), m23675o(i10));
                    iM3996a += iM23562e;
                    break;
                case 28:
                    iM23562e = C17932B0.m23114a(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 29:
                    iM23562e = C17932B0.m23132s(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 30:
                    iM23562e = C17932B0.m23115b(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 31:
                    iM23562e = C17932B0.m23117d(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 32:
                    iM23562e = C17932B0.m23119f(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 33:
                    iM23562e = C17932B0.m23127n(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 34:
                    iM23562e = C17932B0.m23129p(i11, m23657u(abstractC17977b, j10));
                    iM3996a += iM23562e;
                    break;
                case 35:
                    int iM23120g = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23120g);
                        }
                        iM3996a = C2505j.m3996a(iM23120g, AbstractC17995k.m23574q(i11), iM23120g, iM3996a);
                    }
                    break;
                case 36:
                    int iM23118e = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23118e);
                        }
                        iM3996a = C2505j.m3996a(iM23118e, AbstractC17995k.m23574q(i11), iM23118e, iM3996a);
                    }
                    break;
                case 37:
                    int iM23124k = C17932B0.m23124k((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23124k > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23124k);
                        }
                        iM3996a = C2505j.m3996a(iM23124k, AbstractC17995k.m23574q(i11), iM23124k, iM3996a);
                    }
                    break;
                case 38:
                    int iM23135v = C17932B0.m23135v((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23135v > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23135v);
                        }
                        iM3996a = C2505j.m3996a(iM23135v, AbstractC17995k.m23574q(i11), iM23135v, iM3996a);
                    }
                    break;
                case 39:
                    int iM23122i = C17932B0.m23122i((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23122i > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23122i);
                        }
                        iM3996a = C2505j.m3996a(iM23122i, AbstractC17995k.m23574q(i11), iM23122i, iM3996a);
                    }
                    break;
                case 40:
                    int iM23120g2 = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23120g2);
                        }
                        iM3996a = C2505j.m3996a(iM23120g2, AbstractC17995k.m23574q(i11), iM23120g2, iM3996a);
                    }
                    break;
                case 41:
                    int iM23118e2 = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23118e2);
                        }
                        iM3996a = C2505j.m3996a(iM23118e2, AbstractC17995k.m23574q(i11), iM23118e2, iM3996a);
                    }
                    break;
                case 42:
                    List list = (List) unsafe.getObject(abstractC17977b, j10);
                    Class<?> cls2 = C17932B0.f57091a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, size2);
                        }
                        iM3996a = C2505j.m3996a(size2, AbstractC17995k.m23574q(i11), size2, iM3996a);
                    }
                    break;
                case 43:
                    int iM23133t = C17932B0.m23133t((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23133t > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23133t);
                        }
                        iM3996a = C2505j.m3996a(iM23133t, AbstractC17995k.m23574q(i11), iM23133t, iM3996a);
                    }
                    break;
                case 44:
                    int iM23116c = C17932B0.m23116c((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23116c > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23116c);
                        }
                        iM3996a = C2505j.m3996a(iM23116c, AbstractC17995k.m23574q(i11), iM23116c, iM3996a);
                    }
                    break;
                case 45:
                    int iM23118e3 = C17932B0.m23118e((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23118e3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23118e3);
                        }
                        iM3996a = C2505j.m3996a(iM23118e3, AbstractC17995k.m23574q(i11), iM23118e3, iM3996a);
                    }
                    break;
                case 46:
                    int iM23120g3 = C17932B0.m23120g((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23120g3 > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23120g3);
                        }
                        iM3996a = C2505j.m3996a(iM23120g3, AbstractC17995k.m23574q(i11), iM23120g3, iM3996a);
                    }
                    break;
                case 47:
                    int iM23128o = C17932B0.m23128o((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23128o > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23128o);
                        }
                        iM3996a = C2505j.m3996a(iM23128o, AbstractC17995k.m23574q(i11), iM23128o, iM3996a);
                    }
                    break;
                case 48:
                    int iM23130q = C17932B0.m23130q((List) unsafe.getObject(abstractC17977b, j10));
                    if (iM23130q > 0) {
                        if (z10) {
                            unsafe.putInt(abstractC17977b, i12, iM23130q);
                        }
                        iM3996a = C2505j.m3996a(iM23130q, AbstractC17995k.m23574q(i11), iM23130q, iM3996a);
                    }
                    break;
                case 49:
                    List listM23657u2 = m23657u(abstractC17977b, j10);
                    InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i10);
                    Class<?> cls3 = C17932B0.f57091a;
                    int size3 = listM23657u2.size();
                    if (size3 == 0) {
                        iM23567j = 0;
                    } else {
                        iM23567j = 0;
                        for (int i13 = 0; i13 < size3; i13++) {
                            iM23567j += AbstractC17995k.m23567j(i11, (InterfaceC17988g0) listM23657u2.get(i13), interfaceC17930A0M23675o);
                        }
                    }
                    iM3996a += iM23567j;
                    break;
                case 50:
                    this.f57407q.mo23426f(C17963R0.f57286c.m23374k(j10, abstractC17977b), i11, m23674n(i10));
                    break;
                case 51:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23562e(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 52:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23566i(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 53:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23570m(i11, m23652E(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 54:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23577t(i11, m23652E(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 55:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23568k(i11, m23651D(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 56:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23565h(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 57:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23564g(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 58:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23559b(i11);
                        iM3996a += iM23562e;
                    }
                    break;
                case 59:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        Object objM23374k2 = C17963R0.f57286c.m23374k(j10, abstractC17977b);
                        if (objM23374k2 instanceof AbstractC17989h) {
                            iM23560c = AbstractC17995k.m23560c(i11, (AbstractC17989h) objM23374k2);
                        } else {
                            iM23574q = AbstractC17995k.m23574q(i11);
                            iM23573p = AbstractC17995k.m23573p((String) objM23374k2);
                            iM23560c = iM23573p + iM23574q;
                        }
                        iM3996a = iM23560c + iM3996a;
                    }
                    break;
                case 60:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = C17932B0.m23125l(i11, C17963R0.f57286c.m23374k(j10, abstractC17977b), m23675o(i10));
                        iM3996a += iM23562e;
                    }
                    break;
                case 61:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23560c(i11, (AbstractC17989h) C17963R0.f57286c.m23374k(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 62:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23575r(i11, m23651D(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 63:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23563f(i11, m23651D(j10, abstractC17977b));
                        iM3996a += iM23562e;
                    }
                    break;
                case 64:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23574q2 = AbstractC17995k.m23574q(i11);
                        iM23562e = iM23574q2 + 4;
                        iM3996a += iM23562e;
                    }
                    break;
                case 65:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23574q3 = AbstractC17995k.m23574q(i11);
                        iM23562e = iM23574q3 + 8;
                        iM3996a += iM23562e;
                    }
                    break;
                case 66:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        int iM23651D = m23651D(j10, abstractC17977b);
                        iM23574q4 = AbstractC17995k.m23574q(i11);
                        iM23576s = AbstractC17995k.m23576s((iM23651D >> 31) ^ (iM23651D << 1));
                        iM23562e = iM23576s + iM23574q4;
                        iM3996a += iM23562e;
                    }
                    break;
                case 67:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        long jM23652E = m23652E(j10, abstractC17977b);
                        iM23574q5 = AbstractC17995k.m23574q(i11);
                        iM23578u = AbstractC17995k.m23578u((jM23652E << 1) ^ (jM23652E >> 63));
                        iM23559b = iM23578u + iM23574q5;
                        iM3996a += iM23559b;
                    }
                    break;
                case 68:
                    if (m23679t(i11, i10, abstractC17977b)) {
                        iM23562e = AbstractC17995k.m23567j(i11, (InterfaceC17988g0) C17963R0.f57286c.m23374k(j10, abstractC17977b), m23675o(i10));
                        iM3996a += iM23562e;
                    }
                    break;
            }
            i10 += 3;
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m23678r(int i10, Object obj) {
        int i11 = this.f57391a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int iM23668P = m23668P(i10);
            long j11 = iM23668P & 1048575;
            switch (m23653O(iM23668P)) {
                case 0:
                    if (Double.doubleToRawLongBits(C17963R0.f57286c.mo23361g(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(C17963R0.f57286c.mo23362h(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (C17963R0.f57286c.m23373j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (C17963R0.f57286c.m23373j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (C17963R0.f57286c.m23373j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return C17963R0.f57286c.mo23358d(j11, obj);
                case 8:
                    Object objM23374k = C17963R0.f57286c.m23374k(j11, obj);
                    if (objM23374k instanceof String) {
                        return !((String) objM23374k).isEmpty();
                    }
                    if (objM23374k instanceof AbstractC17989h) {
                        return !AbstractC17989h.f57332b.equals(objM23374k);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (C17963R0.f57286c.m23374k(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC17989h.f57332b.equals(C17963R0.f57286c.m23374k(j11, obj));
                case 11:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (C17963R0.f57286c.m23373j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (C17963R0.f57286c.m23372i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (C17963R0.f57286c.m23373j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (C17963R0.f57286c.m23374k(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & C17963R0.f57286c.m23372i(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m23679t(int i10, int i11, Object obj) {
        return C17963R0.f57286c.m23372i((long) (this.f57391a[i11 + 2] & 1048575), obj) == i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 23941. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    /* JADX INFO: renamed from: v */
    public final <UT, UB, ET extends com.google.protobuf.C17935D.c<ET>> void m23680v(com.google.protobuf.AbstractC17952L0<UT, UB> r21, com.google.protobuf.AbstractC18023y<ET> r22, T r23, com.google.protobuf.InterfaceC18024y0 r24, com.google.protobuf.C18021x r25) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 2394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C17998l0.m23680v(com.google.protobuf.L0, com.google.protobuf.y, java.lang.Object, com.google.protobuf.y0, com.google.protobuf.x):void");
    }

    /* JADX INFO: renamed from: w */
    public final <K, V> void m23681w(Object obj, int i10, Object obj2, C18021x c18021x, InterfaceC18024y0 interfaceC18024y0) throws IOException {
        long jM23668P = m23668P(i10) & 1048575;
        Object objM23374k = C17963R0.f57286c.m23374k(jM23668P, obj);
        InterfaceC17974Z interfaceC17974Z = this.f57407q;
        if (objM23374k == null) {
            objM23374k = interfaceC17974Z.mo23428h(obj2);
            C17963R0.m23355p(jM23668P, obj, objM23374k);
        } else if (interfaceC17974Z.mo23427g(objM23374k)) {
            Object objMo23428h = interfaceC17974Z.mo23428h(obj2);
            interfaceC17974Z.mo23421a(objMo23428h, objM23374k);
            C17963R0.m23355p(jM23668P, obj, objMo23428h);
            objM23374k = objMo23428h;
        }
        interfaceC17974Z.mo23423c(objM23374k);
        interfaceC17974Z.mo23422b(obj2);
        interfaceC18024y0.mo23540h();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x */
    public final void m23682x(Object obj, int i10, Object obj2) {
        if (m23678r(i10, obj2)) {
            long jM23668P = m23668P(i10) & 1048575;
            Unsafe unsafe = f57390s;
            Object object = unsafe.getObject(obj2, jM23668P);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f57391a[i10] + " is present but null: " + obj2);
            }
            InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i10);
            if (!m23678r(i10, obj)) {
                if (m23656s(object)) {
                    Object objMo23088d = interfaceC17930A0M23675o.mo23088d();
                    interfaceC17930A0M23675o.mo23085a(objMo23088d, object);
                    unsafe.putObject(obj, jM23668P, objMo23088d);
                } else {
                    unsafe.putObject(obj, jM23668P, object);
                }
                m23664K(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM23668P);
            if (!m23656s(object2)) {
                Object objMo23088d2 = interfaceC17930A0M23675o.mo23088d();
                interfaceC17930A0M23675o.mo23085a(objMo23088d2, object2);
                unsafe.putObject(obj, jM23668P, objMo23088d2);
                object2 = objMo23088d2;
            }
            interfaceC17930A0M23675o.mo23085a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: y */
    public final void m23683y(Object obj, int i10, Object obj2) {
        int[] iArr = this.f57391a;
        int i11 = iArr[i10];
        if (m23679t(i11, i10, obj2)) {
            long jM23668P = m23668P(i10) & 1048575;
            Unsafe unsafe = f57390s;
            Object object = unsafe.getObject(obj2, jM23668P);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i10);
            if (!m23679t(i11, i10, obj)) {
                if (m23656s(object)) {
                    Object objMo23088d = interfaceC17930A0M23675o.mo23088d();
                    interfaceC17930A0M23675o.mo23085a(objMo23088d, object);
                    unsafe.putObject(obj, jM23668P, objMo23088d);
                } else {
                    unsafe.putObject(obj, jM23668P, object);
                }
                m23665L(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jM23668P);
            if (!m23656s(object2)) {
                Object objMo23088d2 = interfaceC17930A0M23675o.mo23088d();
                interfaceC17930A0M23675o.mo23085a(objMo23088d2, object2);
                unsafe.putObject(obj, jM23668P, objMo23088d2);
                object2 = objMo23088d2;
            }
            interfaceC17930A0M23675o.mo23085a(object2, object);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z */
    public final Object m23684z(int i10, Object obj) {
        InterfaceC17930A0 interfaceC17930A0M23675o = m23675o(i10);
        long jM23668P = m23668P(i10) & 1048575;
        if (!m23678r(i10, obj)) {
            return interfaceC17930A0M23675o.mo23088d();
        }
        Object object = f57390s.getObject(obj, jM23668P);
        if (m23656s(object)) {
            return object;
        }
        Object objMo23088d = interfaceC17930A0M23675o.mo23088d();
        if (object != null) {
            interfaceC17930A0M23675o.mo23085a(objMo23088d, object);
        }
        return objMo23088d;
    }
}
