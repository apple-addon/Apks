package com.google.protobuf;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import p000A.C0002c;
import p118F9.C1357c;
import p150H.C1787a;

/* JADX INFO: renamed from: com.google.protobuf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18003o implements InterfaceC17986f0 {

    /* JADX INFO: renamed from: a */
    public static final HashSet f57414a;

    /* JADX INFO: renamed from: b */
    public static final b f57415b;

    /* JADX INFO: renamed from: com.google.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57416a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f57417b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f57418c;

        static {
            int[] iArr = new int[C18007q.g.c.values().length];
            f57418c = iArr;
            try {
                iArr[C18007q.g.c.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57418c[C18007q.g.c.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57418c[C18007q.g.c.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57418c[C18007q.g.c.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57418c[C18007q.g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57418c[C18007q.g.c.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57418c[C18007q.g.c.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57418c[C18007q.g.c.GROUP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57418c[C18007q.g.c.INT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57418c[C18007q.g.c.INT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57418c[C18007q.g.c.MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57418c[C18007q.g.c.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57418c[C18007q.g.c.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57418c[C18007q.g.c.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57418c[C18007q.g.c.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57418c[C18007q.g.c.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57418c[C18007q.g.c.UINT32.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57418c[C18007q.g.c.UINT64.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[EnumC17953M.values().length];
            f57417b = iArr2;
            try {
                iArr2[EnumC17953M.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f57417b[EnumC17953M.BYTE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f57417b[EnumC17953M.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f57417b[EnumC17953M.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f57417b[EnumC17953M.ENUM.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f57417b[EnumC17953M.INT.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f57417b[EnumC17953M.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f57417b[EnumC17953M.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f57417b[EnumC17953M.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr3 = new int[C18007q.h.a.values().length];
            f57416a = iArr3;
            try {
                iArr3[C18007q.h.a.PROTO2.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f57416a[C18007q.h.a.PROTO3.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final ConcurrentHashMap f57419a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b */
        public int f57420b = 0;

        /* JADX INFO: renamed from: c */
        public final Stack<a> f57421c = new Stack<>();

        /* JADX INFO: renamed from: d */
        public final HashMap f57422d = new HashMap();

        /* JADX INFO: renamed from: com.google.protobuf.o$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final C18007q.b f57423a;

            /* JADX INFO: renamed from: b */
            public final int f57424b;

            /* JADX INFO: renamed from: c */
            public int f57425c;

            /* JADX INFO: renamed from: d */
            public C26204b f57426d = null;

            public a(C18007q.b bVar, int i10) {
                this.f57423a = bVar;
                this.f57424b = i10;
                this.f57425c = i10;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.o$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26204b {

            /* JADX INFO: renamed from: a */
            public final ArrayList f57427a = new ArrayList();

            /* JADX INFO: renamed from: b */
            public boolean f57428b = false;
        }

        /* JADX INFO: renamed from: a */
        public final a m23696a(C18007q.b bVar) {
            a aVarPop;
            ArrayList arrayList;
            boolean z10;
            C26204b c26204b;
            int i10 = this.f57420b;
            this.f57420b = i10 + 1;
            a aVar = new a(bVar, i10);
            Stack<a> stack = this.f57421c;
            stack.push(aVar);
            HashMap map = this.f57422d;
            map.put(bVar, aVar);
            for (C18007q.g gVar : bVar.m23948s()) {
                if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                    a aVar2 = (a) map.get(gVar.m23962r());
                    if (aVar2 == null) {
                        aVar.f57425c = Math.min(aVar.f57425c, m23696a(gVar.m23962r()).f57425c);
                    } else if (aVar2.f57426d == null) {
                        aVar.f57425c = Math.min(aVar.f57425c, aVar2.f57425c);
                    }
                }
            }
            if (aVar.f57424b == aVar.f57425c) {
                C26204b c26204b2 = new C26204b();
                do {
                    aVarPop = stack.pop();
                    aVarPop.f57426d = c26204b2;
                    arrayList = c26204b2.f57427a;
                    arrayList.add(aVarPop.f57423a);
                } while (aVarPop != aVar);
                Iterator it = arrayList.iterator();
                loop2: while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    C18007q.b bVar2 = (C18007q.b) it.next();
                    z10 = true;
                    if (!bVar2.f57881a.f57486g.isEmpty()) {
                        break;
                    }
                    for (C18007q.g gVar2 : bVar2.m23948s()) {
                        if (gVar2.m23966v() || (gVar2.f57920g.m23971e() == C18007q.g.b.MESSAGE && (c26204b = ((a) map.get(gVar2.m23962r())).f57426d) != c26204b2 && c26204b.f57428b)) {
                            break loop2;
                        }
                    }
                }
                c26204b2.f57428b = z10;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.f57419a.put((C18007q.b) it2.next(), Boolean.valueOf(c26204b2.f57428b));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public C18010r0[] f57429a = new C18010r0[2];
    }

    static {
        new C18003o();
        f57414a = new HashSet(Arrays.asList("Class", "DefaultInstanceForType", "ParserForType", "SerializedSize", "AllFields", "DescriptorForType", "InitializationErrorString", "UnknownFields", "CachedSize"));
        f57415b = new b();
    }

    /* JADX INFO: renamed from: c */
    public static C17933C m23687c(Class cls, C18007q.g gVar, c cVar, boolean z10, C17999m c17999m) {
        C18010r0 c18010r0;
        Class<?> returnType;
        C18007q.k kVar = gVar.f57923k;
        int i10 = kVar.f57936a;
        C18010r0[] c18010r0Arr = cVar.f57429a;
        if (i10 >= c18010r0Arr.length) {
            cVar.f57429a = (C18010r0[]) Arrays.copyOf(c18010r0Arr, i10 * 2);
        }
        C18010r0 c18010r1 = cVar.f57429a[i10];
        if (c18010r1 == null) {
            String strM23695k = m23695k(kVar.f57937b.getName(), false);
            C18010r0 c18010r2 = new C18010r0(m23690f(cls, C0002c.m10d(strM23695k, "Case_")), m23690f(cls, C0002c.m10d(strM23695k, "_")));
            cVar.f57429a[i10] = c18010r2;
            c18010r0 = c18010r2;
        } else {
            c18010r0 = c18010r1;
        }
        EnumC17937E enumC17937EM23692h = m23692h(gVar);
        int i11 = a.f57417b[enumC17937EM23692h.m23201a().ordinal()];
        C18005p.g gVar2 = gVar.f57915b;
        switch (i11) {
            case 1:
                returnType = Boolean.class;
                break;
            case 2:
                returnType = AbstractC17989h.class;
                break;
            case 3:
                returnType = Double.class;
                break;
            case 4:
                returnType = Float.class;
                break;
            case 5:
            case 6:
                returnType = Integer.class;
                break;
            case 7:
                returnType = Long.class;
                break;
            case 8:
                returnType = String.class;
                break;
            case 9:
                try {
                    returnType = cls.getDeclaredMethod(m23694j(gVar.f57920g == C18007q.g.c.GROUP ? gVar.m23962r().f57881a.getName() : gVar2.getName()), new Class[0]).getReturnType();
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid type for oneof: " + enumC17937EM23692h);
        }
        int i12 = gVar2.f57604c;
        C17933C.m23140a(i12);
        C17949K.m23276a(returnType, "oneofStoredType");
        if (enumC17937EM23692h.m23205o()) {
            return new C17933C(null, i12, enumC17937EM23692h, null, null, 0, false, z10, c18010r0, returnType, null, c17999m, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i12 + " is of type " + enumC17937EM23692h);
    }

    /* JADX INFO: renamed from: d */
    public static Field m23688d(C18007q.g gVar, Class cls) {
        return m23690f(cls, m23695k(gVar.f57915b.getName(), false) + "MemoizedSerializedSize");
    }

    /* JADX INFO: renamed from: e */
    public static Field m23689e(C18007q.g gVar, Class cls) {
        String name = gVar.f57920g == C18007q.g.c.GROUP ? gVar.m23962r().f57881a.getName() : gVar.f57915b.getName();
        return m23690f(cls, m23695k(name, false) + (f57414a.contains(m23695k(name, true)) ? "__" : "_"));
    }

    /* JADX INFO: renamed from: f */
    public static Field m23690f(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            StringBuilder sbM3022h = C1787a.m3022h("Unable to find field ", str, " in message class ");
            sbM3022h.append(cls.getName());
            throw new IllegalArgumentException(sbM3022h.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC17982d0 m23691g(Class<?> cls) {
        try {
            return (InterfaceC17982d0) cls.getDeclaredMethod("getDefaultInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e10) {
            throw new IllegalArgumentException("Unable to get default instance for message class ".concat(cls.getName()), e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static EnumC17937E m23692h(C18007q.g gVar) {
        switch (a.f57418c[gVar.f57920g.ordinal()]) {
            case 1:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.BOOL_LIST_PACKED : EnumC17937E.BOOL_LIST;
                }
                return EnumC17937E.BOOL;
            case 2:
                return gVar.mo23196i() ? EnumC17937E.BYTES_LIST : EnumC17937E.BYTES;
            case 3:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.DOUBLE_LIST_PACKED : EnumC17937E.DOUBLE_LIST;
                }
                return EnumC17937E.DOUBLE;
            case 4:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.ENUM_LIST_PACKED : EnumC17937E.ENUM_LIST;
                }
                return EnumC17937E.ENUM;
            case 5:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.FIXED32_LIST_PACKED : EnumC17937E.FIXED32_LIST;
                }
                return EnumC17937E.FIXED32;
            case 6:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.FIXED64_LIST_PACKED : EnumC17937E.FIXED64_LIST;
                }
                return EnumC17937E.FIXED64;
            case 7:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.FLOAT_LIST_PACKED : EnumC17937E.FLOAT_LIST;
                }
                return EnumC17937E.FLOAT;
            case 8:
                return gVar.mo23196i() ? EnumC17937E.GROUP_LIST : EnumC17937E.GROUP;
            case 9:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.INT32_LIST_PACKED : EnumC17937E.INT32_LIST;
                }
                return EnumC17937E.INT32;
            case 10:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.INT64_LIST_PACKED : EnumC17937E.INT64_LIST;
                }
                return EnumC17937E.INT64;
            case 11:
                if (gVar.m23963s()) {
                    return EnumC17937E.MAP;
                }
                return gVar.mo23196i() ? EnumC17937E.MESSAGE_LIST : EnumC17937E.MESSAGE;
            case 12:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.SFIXED32_LIST_PACKED : EnumC17937E.SFIXED32_LIST;
                }
                return EnumC17937E.SFIXED32;
            case 13:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.SFIXED64_LIST_PACKED : EnumC17937E.SFIXED64_LIST;
                }
                return EnumC17937E.SFIXED64;
            case 14:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.SINT32_LIST_PACKED : EnumC17937E.SINT32_LIST;
                }
                return EnumC17937E.SINT32;
            case 15:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.SINT64_LIST_PACKED : EnumC17937E.SINT64_LIST;
                }
                return EnumC17937E.SINT64;
            case 16:
                return gVar.mo23196i() ? EnumC17937E.STRING_LIST : EnumC17937E.STRING;
            case 17:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.UINT32_LIST_PACKED : EnumC17937E.UINT32_LIST;
                }
                return EnumC17937E.UINT32;
            case 18:
                if (gVar.mo23196i()) {
                    return gVar.mo23198k() ? EnumC17937E.UINT64_LIST_PACKED : EnumC17937E.UINT64_LIST;
                }
                return EnumC17937E.UINT64;
            default:
                throw new IllegalArgumentException("Unsupported field type: " + gVar.f57920g);
        }
    }

    /* JADX INFO: renamed from: i */
    public static Class m23693i(C18007q.g gVar, Class cls) {
        try {
            return cls.getDeclaredMethod(m23694j(gVar.f57920g == C18007q.g.c.GROUP ? gVar.m23962r().f57881a.getName() : gVar.f57915b.getName()), Integer.TYPE).getReturnType();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static String m23694j(String str) {
        String strM23695k = m23695k(str, false);
        return "get" + Character.toUpperCase(strM23695k.charAt(0)) + strM23695k.substring(1, strM23695k.length());
    }

    /* JADX INFO: renamed from: k */
    public static String m23695k(String str, boolean z10) {
        StringBuilder sb2 = new StringBuilder(str.length() + 1);
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '_') {
                z10 = true;
            } else if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
                z10 = true;
            } else if (z10) {
                sb2.append(Character.toUpperCase(cCharAt));
                z10 = false;
            } else if (i10 == 0) {
                sb2.append(Character.toLowerCase(cCharAt));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    @Override // com.google.protobuf.InterfaceC17986f0
    /* JADX INFO: renamed from: a */
    public final InterfaceC17984e0 mo23224a(Class<?> cls) {
        boolean zBooleanValue;
        int i10;
        Field field;
        if (!AbstractC17945I.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        C18007q.b descriptorForType = m23691g(cls).getDescriptorForType();
        int i11 = a.f57416a[descriptorForType.f57883c.m23976r().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalArgumentException("Unsupported syntax: " + descriptorForType.f57883c.m23976r());
            }
            List<C18007q.g> listM23948s = descriptorForType.m23948s();
            C17940F0.a aVar = new C17940F0.a(listM23948s.size());
            aVar.f57161f = m23691g(cls);
            EnumC18016u0 enumC18016u0 = EnumC18016u0.PROTO3;
            C17949K.m23276a(enumC18016u0, "syntax");
            aVar.f57157b = enumC18016u0;
            c cVar = new c();
            for (int i12 = 0; i12 < listM23948s.size(); i12++) {
                C18007q.g gVar = listM23948s.get(i12);
                C18007q.k kVar = gVar.f57923k;
                if (kVar == null || kVar.m23978o()) {
                    boolean zM23963s = gVar.m23963s();
                    C18005p.g gVar2 = gVar.f57915b;
                    if (zM23963s) {
                        aVar.m23223b(C17933C.m23142g(m23689e(gVar, cls), gVar2.f57604c, C17932B0.m23137x(cls, gVar2.getName()), null));
                    } else if (gVar.mo23196i() && gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                        aVar.m23223b(C17933C.m23144o(m23689e(gVar, cls), gVar2.f57604c, m23692h(gVar), m23693i(gVar, cls)));
                    } else if (gVar.mo23198k()) {
                        aVar.m23223b(C17933C.m23143n(m23689e(gVar, cls), gVar2.f57604c, m23692h(gVar), m23688d(gVar, cls)));
                    } else {
                        aVar.m23223b(C17933C.m23141e(m23689e(gVar, cls), gVar2.f57604c, m23692h(gVar), true));
                    }
                } else {
                    aVar.m23223b(m23687c(cls, gVar, cVar, true, null));
                }
            }
            return aVar.m23222a();
        }
        List<C18007q.g> listM23948s2 = descriptorForType.m23948s();
        C17940F0.a aVar2 = new C17940F0.a(listM23948s2.size());
        aVar2.f57161f = m23691g(cls);
        EnumC18016u0 enumC18016u1 = EnumC18016u0.PROTO2;
        C17949K.m23276a(enumC18016u1, "syntax");
        aVar2.f57157b = enumC18016u1;
        aVar2.f57159d = descriptorForType.f57881a.m23697a().f57736c;
        c cVar2 = new c();
        int i13 = 1;
        Field fieldM23690f = null;
        int i14 = 0;
        for (int i15 = 0; i15 < listM23948s2.size(); i15++) {
            C18007q.g gVar3 = listM23948s2.get(i15);
            boolean z10 = gVar3.f57917d.f57926a.m23795a().f57703g;
            C18007q.g.b bVarM23971e = gVar3.f57920g.m23971e();
            C18007q.g.b bVar = C18007q.g.b.ENUM;
            C17999m c17999m = bVarM23971e == bVar ? new C17999m(gVar3) : null;
            if (gVar3.f57923k != null) {
                aVar2.m23223b(m23687c(cls, gVar3, cVar2, z10, c17999m));
                i10 = i13;
            } else {
                Field fieldM23689e = m23689e(gVar3, cls);
                int i16 = gVar3.f57915b.f57604c;
                EnumC17937E enumC17937EM23692h = m23692h(gVar3);
                if (gVar3.m23963s()) {
                    C18007q.g gVarM23946q = gVar3.m23962r().m23946q(2);
                    C17949K.e c18001n = c17999m;
                    if (gVarM23946q.f57920g.m23971e() == bVar) {
                        c18001n = new C18001n(gVarM23946q);
                    }
                    aVar2.m23223b(C17933C.m23142g(fieldM23689e, i16, C17932B0.m23137x(cls, gVar3.f57915b.getName()), c18001n));
                } else if (!gVar3.mo23196i()) {
                    C17999m c17999m2 = c17999m;
                    if (fieldM23690f == null) {
                        fieldM23690f = m23690f(cls, "bitField" + i14 + "_");
                    }
                    if (gVar3.m23966v()) {
                        C17933C.m23140a(i16);
                        C17949K.m23276a(fieldM23689e, "field");
                        C17949K.m23276a(enumC17937EM23692h, "fieldType");
                        C17949K.m23276a(fieldM23690f, "presenceField");
                        if (i13 == 0 || (i13 & (i13 - 1)) != 0) {
                            throw new IllegalArgumentException(C1357c.m2282a(i13, "presenceMask must have exactly one bit set: "));
                        }
                        C17933C c17933c = new C17933C(fieldM23689e, i16, enumC17937EM23692h, null, fieldM23690f, i13, true, z10, null, null, null, c17999m2, null);
                        i10 = i13;
                        aVar2.m23223b(c17933c);
                        field = fieldM23690f;
                    } else {
                        i10 = i13;
                        C17933C.m23140a(i16);
                        C17949K.m23276a(fieldM23689e, "field");
                        C17949K.m23276a(enumC17937EM23692h, "fieldType");
                        C17949K.m23276a(fieldM23690f, "presenceField");
                        if (i10 == 0 || (i10 & (i10 - 1)) != 0) {
                            throw new IllegalArgumentException(C1357c.m2282a(i10, "presenceMask must have exactly one bit set: "));
                        }
                        field = fieldM23690f;
                        aVar2.m23223b(new C17933C(fieldM23689e, i16, enumC17937EM23692h, null, field, i10, false, z10, null, null, null, c17999m2, null));
                    }
                    fieldM23690f = field;
                } else if (c17999m != null) {
                    if (gVar3.mo23198k()) {
                        Field fieldM23688d = m23688d(gVar3, cls);
                        C17933C.m23140a(i16);
                        C17949K.m23276a(fieldM23689e, "field");
                        aVar2.m23223b(new C17933C(fieldM23689e, i16, enumC17937EM23692h, null, null, 0, false, false, null, null, null, c17999m, fieldM23688d));
                    } else {
                        C17933C.m23140a(i16);
                        C17949K.m23276a(fieldM23689e, "field");
                        aVar2.m23223b(new C17933C(fieldM23689e, i16, enumC17937EM23692h, null, null, 0, false, false, null, null, null, c17999m, null));
                    }
                } else if (gVar3.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                    aVar2.m23223b(C17933C.m23144o(fieldM23689e, i16, enumC17937EM23692h, m23693i(gVar3, cls)));
                } else if (gVar3.mo23198k()) {
                    aVar2.m23223b(C17933C.m23143n(fieldM23689e, i16, enumC17937EM23692h, m23688d(gVar3, cls)));
                } else {
                    aVar2.m23223b(C17933C.m23141e(fieldM23689e, i16, enumC17937EM23692h, z10));
                }
            }
            i13 = i10 << 1;
            if (i13 == 0) {
                i14++;
                fieldM23690f = null;
                i13 = 1;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < listM23948s2.size(); i17++) {
            C18007q.g gVar4 = listM23948s2.get(i17);
            if (gVar4.m23966v()) {
                arrayList.add(Integer.valueOf(gVar4.f57915b.f57604c));
            } else if (gVar4.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                C18007q.b bVarM23962r = gVar4.m23962r();
                b bVar2 = f57415b;
                Boolean bool = (Boolean) bVar2.f57419a.get(bVarM23962r);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    synchronized (bVar2) {
                        try {
                            Boolean bool2 = (Boolean) bVar2.f57419a.get(bVarM23962r);
                            zBooleanValue = bool2 != null ? bool2.booleanValue() : bVar2.m23696a(bVarM23962r).f57426d.f57428b;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (zBooleanValue) {
                    arrayList.add(Integer.valueOf(gVar4.f57915b.f57604c));
                }
            } else {
                continue;
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            iArr[i18] = ((Integer) arrayList.get(i18)).intValue();
        }
        aVar2.f57160e = iArr;
        return aVar2.m23222a();
    }

    @Override // com.google.protobuf.InterfaceC17986f0
    /* JADX INFO: renamed from: b */
    public final boolean mo23225b(Class<?> cls) {
        return AbstractC17945I.class.isAssignableFrom(cls);
    }
}
