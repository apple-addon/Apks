package com.google.protobuf;

import H.C1151a;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.protobuf.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4904o implements InterfaceC4887f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f55933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f55934b;

    /* JADX INFO: renamed from: com.google.protobuf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f55936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f55937c;

        static {
            int[] iArr = new int[C4908q.g.c.values().length];
            f55937c = iArr;
            try {
                iArr[C4908q.g.c.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55937c[C4908q.g.c.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55937c[C4908q.g.c.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55937c[C4908q.g.c.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55937c[C4908q.g.c.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55937c[C4908q.g.c.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55937c[C4908q.g.c.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55937c[C4908q.g.c.GROUP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55937c[C4908q.g.c.INT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55937c[C4908q.g.c.INT64.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55937c[C4908q.g.c.MESSAGE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55937c[C4908q.g.c.SFIXED32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55937c[C4908q.g.c.SFIXED64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55937c[C4908q.g.c.SINT32.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55937c[C4908q.g.c.SINT64.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55937c[C4908q.g.c.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55937c[C4908q.g.c.UINT32.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55937c[C4908q.g.c.UINT64.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[M.values().length];
            f55936b = iArr2;
            try {
                iArr2[M.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f55936b[M.BYTE_STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f55936b[M.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f55936b[M.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f55936b[M.ENUM.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f55936b[M.INT.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f55936b[M.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f55936b[M.STRING.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f55936b[M.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr3 = new int[C4908q.h.a.values().length];
            f55935a = iArr3;
            try {
                iArr3[C4908q.h.a.PROTO2.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f55935a[C4908q.h.a.PROTO3.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ConcurrentHashMap f55938a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55939b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Stack<a> f55940c = new Stack<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HashMap f55941d = new HashMap();

        /* JADX INFO: renamed from: com.google.protobuf.o$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C4908q.b f55942a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final int f55943b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f55944c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public C0648b f55945d = null;

            public a(C4908q.b bVar, int i10) {
                this.f55942a = bVar;
                this.f55943b = i10;
                this.f55944c = i10;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.o$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0648b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final ArrayList f55946a = new ArrayList();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f55947b = false;
        }

        public final a a(C4908q.b bVar) {
            a aVarPop;
            ArrayList arrayList;
            boolean z10;
            C0648b c0648b;
            int i10 = this.f55939b;
            this.f55939b = i10 + 1;
            a aVar = new a(bVar, i10);
            Stack<a> stack = this.f55940c;
            stack.push(aVar);
            HashMap map = this.f55941d;
            map.put(bVar, aVar);
            for (C4908q.g gVar : bVar.s()) {
                if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                    a aVar2 = (a) map.get(gVar.r());
                    if (aVar2 == null) {
                        aVar.f55944c = Math.min(aVar.f55944c, a(gVar.r()).f55944c);
                    } else if (aVar2.f55945d == null) {
                        aVar.f55944c = Math.min(aVar.f55944c, aVar2.f55944c);
                    }
                }
            }
            if (aVar.f55943b == aVar.f55944c) {
                C0648b c0648b2 = new C0648b();
                do {
                    aVarPop = stack.pop();
                    aVarPop.f55945d = c0648b2;
                    arrayList = c0648b2.f55946a;
                    arrayList.add(aVarPop.f55942a);
                } while (aVarPop != aVar);
                Iterator it = arrayList.iterator();
                loop2: while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    C4908q.b bVar2 = (C4908q.b) it.next();
                    z10 = true;
                    if (!bVar2.f56386a.f56003g.isEmpty()) {
                        break;
                    }
                    for (C4908q.g gVar2 : bVar2.s()) {
                        if (gVar2.v() || (gVar2.f56424g.e() == C4908q.g.b.MESSAGE && (c0648b = ((a) map.get(gVar2.r())).f55945d) != c0648b2 && c0648b.f55947b)) {
                            break loop2;
                        }
                    }
                }
                c0648b2.f55947b = z10;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    this.f55938a.put((C4908q.b) it2.next(), Boolean.valueOf(c0648b2.f55947b));
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.o$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C4910r0[] f55948a = new C4910r0[2];
    }

    static {
        new C4904o();
        f55933a = new HashSet(Arrays.asList("Class", "DefaultInstanceForType", "ParserForType", "SerializedSize", "AllFields", "DescriptorForType", "InitializationErrorString", "UnknownFields", "CachedSize"));
        f55934b = new b();
    }

    public static C c(Class cls, C4908q.g gVar, c cVar, boolean z10, C4900m c4900m) {
        C4910r0 c4910r0;
        Class<?> returnType;
        C4908q.k kVar = gVar.f56427k;
        int i10 = kVar.f56439a;
        C4910r0[] c4910r0Arr = cVar.f55948a;
        if (i10 >= c4910r0Arr.length) {
            cVar.f55948a = (C4910r0[]) Arrays.copyOf(c4910r0Arr, i10 * 2);
        }
        C4910r0 c4910r1 = cVar.f55948a[i10];
        if (c4910r1 == null) {
            String strK = k(kVar.f56440b.getName(), false);
            C4910r0 c4910r2 = new C4910r0(f(cls, A.c.d(strK, "Case_")), f(cls, A.c.d(strK, "_")));
            cVar.f55948a[i10] = c4910r2;
            c4910r0 = c4910r2;
        } else {
            c4910r0 = c4910r1;
        }
        E eH = h(gVar);
        int i11 = a.f55936b[eH.a().ordinal()];
        C4906p.g gVar2 = gVar.f56419b;
        switch (i11) {
            case 1:
                returnType = Boolean.class;
                break;
            case 2:
                returnType = AbstractC4890h.class;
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
                    returnType = cls.getDeclaredMethod(j(gVar.f56424g == C4908q.g.c.GROUP ? gVar.r().f56386a.getName() : gVar2.getName()), new Class[0]).getReturnType();
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
                break;
            default:
                throw new IllegalArgumentException("Invalid type for oneof: " + eH);
        }
        int i12 = gVar2.f56119c;
        C.a(i12);
        K.a(returnType, "oneofStoredType");
        if (eH.o()) {
            return new C(null, i12, eH, null, null, 0, false, z10, c4910r0, returnType, null, c4900m, null);
        }
        throw new IllegalArgumentException("Oneof is only supported for scalar fields. Field " + i12 + " is of type " + eH);
    }

    public static Field d(C4908q.g gVar, Class cls) {
        return f(cls, k(gVar.f56419b.getName(), false) + "MemoizedSerializedSize");
    }

    public static Field e(C4908q.g gVar, Class cls) {
        String name = gVar.f56424g == C4908q.g.c.GROUP ? gVar.r().f56386a.getName() : gVar.f56419b.getName();
        return f(cls, k(name, false) + (f55933a.contains(k(name, true)) ? "__" : "_"));
    }

    public static Field f(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Exception unused) {
            StringBuilder sbH = C1151a.h("Unable to find field ", str, " in message class ");
            sbH.append(cls.getName());
            throw new IllegalArgumentException(sbH.toString());
        }
    }

    public static InterfaceC4883d0 g(Class<?> cls) {
        try {
            return (InterfaceC4883d0) cls.getDeclaredMethod("getDefaultInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e10) {
            throw new IllegalArgumentException("Unable to get default instance for message class ".concat(cls.getName()), e10);
        }
    }

    public static E h(C4908q.g gVar) {
        switch (a.f55937c[gVar.f56424g.ordinal()]) {
            case 1:
                if (gVar.i()) {
                    return gVar.k() ? E.BOOL_LIST_PACKED : E.BOOL_LIST;
                }
                return E.BOOL;
            case 2:
                return gVar.i() ? E.BYTES_LIST : E.BYTES;
            case 3:
                if (gVar.i()) {
                    return gVar.k() ? E.DOUBLE_LIST_PACKED : E.DOUBLE_LIST;
                }
                return E.DOUBLE;
            case 4:
                if (gVar.i()) {
                    return gVar.k() ? E.ENUM_LIST_PACKED : E.ENUM_LIST;
                }
                return E.ENUM;
            case 5:
                if (gVar.i()) {
                    return gVar.k() ? E.FIXED32_LIST_PACKED : E.FIXED32_LIST;
                }
                return E.FIXED32;
            case 6:
                if (gVar.i()) {
                    return gVar.k() ? E.FIXED64_LIST_PACKED : E.FIXED64_LIST;
                }
                return E.FIXED64;
            case 7:
                if (gVar.i()) {
                    return gVar.k() ? E.FLOAT_LIST_PACKED : E.FLOAT_LIST;
                }
                return E.FLOAT;
            case 8:
                return gVar.i() ? E.GROUP_LIST : E.GROUP;
            case 9:
                if (gVar.i()) {
                    return gVar.k() ? E.INT32_LIST_PACKED : E.INT32_LIST;
                }
                return E.INT32;
            case 10:
                if (gVar.i()) {
                    return gVar.k() ? E.INT64_LIST_PACKED : E.INT64_LIST;
                }
                return E.INT64;
            case 11:
                if (gVar.s()) {
                    return E.MAP;
                }
                return gVar.i() ? E.MESSAGE_LIST : E.MESSAGE;
            case 12:
                if (gVar.i()) {
                    return gVar.k() ? E.SFIXED32_LIST_PACKED : E.SFIXED32_LIST;
                }
                return E.SFIXED32;
            case 13:
                if (gVar.i()) {
                    return gVar.k() ? E.SFIXED64_LIST_PACKED : E.SFIXED64_LIST;
                }
                return E.SFIXED64;
            case 14:
                if (gVar.i()) {
                    return gVar.k() ? E.SINT32_LIST_PACKED : E.SINT32_LIST;
                }
                return E.SINT32;
            case 15:
                if (gVar.i()) {
                    return gVar.k() ? E.SINT64_LIST_PACKED : E.SINT64_LIST;
                }
                return E.SINT64;
            case 16:
                return gVar.i() ? E.STRING_LIST : E.STRING;
            case 17:
                if (gVar.i()) {
                    return gVar.k() ? E.UINT32_LIST_PACKED : E.UINT32_LIST;
                }
                return E.UINT32;
            case 18:
                if (gVar.i()) {
                    return gVar.k() ? E.UINT64_LIST_PACKED : E.UINT64_LIST;
                }
                return E.UINT64;
            default:
                throw new IllegalArgumentException("Unsupported field type: " + gVar.f56424g);
        }
    }

    public static Class i(C4908q.g gVar, Class cls) {
        try {
            return cls.getDeclaredMethod(j(gVar.f56424g == C4908q.g.c.GROUP ? gVar.r().f56386a.getName() : gVar.f56419b.getName()), Integer.TYPE).getReturnType();
        } catch (Exception e10) {
            throw new RuntimeException(e10);
        }
    }

    public static String j(String str) {
        String strK = k(str, false);
        return "get" + Character.toUpperCase(strK.charAt(0)) + strK.substring(1, strK.length());
    }

    public static String k(String str, boolean z10) {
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

    @Override // com.google.protobuf.InterfaceC4887f0
    public final InterfaceC4885e0 a(Class<?> cls) {
        boolean zBooleanValue;
        int i10;
        Field field;
        if (!I.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        C4908q.b descriptorForType = g(cls).getDescriptorForType();
        int i11 = a.f55935a[descriptorForType.f56388c.r().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalArgumentException("Unsupported syntax: " + descriptorForType.f56388c.r());
            }
            List<C4908q.g> listS = descriptorForType.s();
            F0.a aVar = new F0.a(listS.size());
            aVar.f55684f = g(cls);
            EnumC4916u0 enumC4916u0 = EnumC4916u0.PROTO3;
            K.a(enumC4916u0, "syntax");
            aVar.f55680b = enumC4916u0;
            c cVar = new c();
            for (int i12 = 0; i12 < listS.size(); i12++) {
                C4908q.g gVar = listS.get(i12);
                C4908q.k kVar = gVar.f56427k;
                if (kVar == null || kVar.o()) {
                    boolean zS = gVar.s();
                    C4906p.g gVar2 = gVar.f56419b;
                    if (zS) {
                        aVar.b(C.g(e(gVar, cls), gVar2.f56119c, B0.x(cls, gVar2.getName()), null));
                    } else if (gVar.i() && gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                        aVar.b(C.o(e(gVar, cls), gVar2.f56119c, h(gVar), i(gVar, cls)));
                    } else if (gVar.k()) {
                        aVar.b(C.n(e(gVar, cls), gVar2.f56119c, h(gVar), d(gVar, cls)));
                    } else {
                        aVar.b(C.e(e(gVar, cls), gVar2.f56119c, h(gVar), true));
                    }
                } else {
                    aVar.b(c(cls, gVar, cVar, true, null));
                }
            }
            return aVar.a();
        }
        List<C4908q.g> listS2 = descriptorForType.s();
        F0.a aVar2 = new F0.a(listS2.size());
        aVar2.f55684f = g(cls);
        EnumC4916u0 enumC4916u1 = EnumC4916u0.PROTO2;
        K.a(enumC4916u1, "syntax");
        aVar2.f55680b = enumC4916u1;
        aVar2.f55682d = descriptorForType.f56386a.a().f56243c;
        c cVar2 = new c();
        int i13 = 1;
        Field fieldF = null;
        int i14 = 0;
        for (int i15 = 0; i15 < listS2.size(); i15++) {
            C4908q.g gVar3 = listS2.get(i15);
            boolean z10 = gVar3.f56421d.f56429a.a().f56212g;
            C4908q.g.b bVarE = gVar3.f56424g.e();
            C4908q.g.b bVar = C4908q.g.b.ENUM;
            C4900m c4900m = bVarE == bVar ? new C4900m(gVar3) : null;
            if (gVar3.f56427k != null) {
                aVar2.b(c(cls, gVar3, cVar2, z10, c4900m));
                i10 = i13;
            } else {
                Field fieldE = e(gVar3, cls);
                int i16 = gVar3.f56419b.f56119c;
                E eH = h(gVar3);
                if (gVar3.s()) {
                    C4908q.g gVarQ = gVar3.r().q(2);
                    K.e c4902n = c4900m;
                    if (gVarQ.f56424g.e() == bVar) {
                        c4902n = new C4902n(gVarQ);
                    }
                    aVar2.b(C.g(fieldE, i16, B0.x(cls, gVar3.f56419b.getName()), c4902n));
                } else if (!gVar3.i()) {
                    C4900m c4900m2 = c4900m;
                    if (fieldF == null) {
                        fieldF = f(cls, "bitField" + i14 + "_");
                    }
                    if (gVar3.v()) {
                        C.a(i16);
                        K.a(fieldE, "field");
                        K.a(eH, "fieldType");
                        K.a(fieldF, "presenceField");
                        if (i13 == 0 || (i13 & (i13 - 1)) != 0) {
                            throw new IllegalArgumentException(F9.c.a(i13, "presenceMask must have exactly one bit set: "));
                        }
                        C c10 = new C(fieldE, i16, eH, null, fieldF, i13, true, z10, null, null, null, c4900m2, null);
                        i10 = i13;
                        aVar2.b(c10);
                        field = fieldF;
                    } else {
                        i10 = i13;
                        C.a(i16);
                        K.a(fieldE, "field");
                        K.a(eH, "fieldType");
                        K.a(fieldF, "presenceField");
                        if (i10 == 0 || (i10 & (i10 - 1)) != 0) {
                            throw new IllegalArgumentException(F9.c.a(i10, "presenceMask must have exactly one bit set: "));
                        }
                        field = fieldF;
                        aVar2.b(new C(fieldE, i16, eH, null, field, i10, false, z10, null, null, null, c4900m2, null));
                    }
                    fieldF = field;
                } else if (c4900m != null) {
                    if (gVar3.k()) {
                        Field fieldD = d(gVar3, cls);
                        C.a(i16);
                        K.a(fieldE, "field");
                        aVar2.b(new C(fieldE, i16, eH, null, null, 0, false, false, null, null, null, c4900m, fieldD));
                    } else {
                        C.a(i16);
                        K.a(fieldE, "field");
                        aVar2.b(new C(fieldE, i16, eH, null, null, 0, false, false, null, null, null, c4900m, null));
                    }
                } else if (gVar3.f56424g.e() == C4908q.g.b.MESSAGE) {
                    aVar2.b(C.o(fieldE, i16, eH, i(gVar3, cls)));
                } else if (gVar3.k()) {
                    aVar2.b(C.n(fieldE, i16, eH, d(gVar3, cls)));
                } else {
                    aVar2.b(C.e(fieldE, i16, eH, z10));
                }
            }
            i13 = i10 << 1;
            if (i13 == 0) {
                i14++;
                fieldF = null;
                i13 = 1;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < listS2.size(); i17++) {
            C4908q.g gVar4 = listS2.get(i17);
            if (gVar4.v()) {
                arrayList.add(Integer.valueOf(gVar4.f56419b.f56119c));
            } else if (gVar4.f56424g.e() == C4908q.g.b.MESSAGE) {
                C4908q.b bVarR = gVar4.r();
                b bVar2 = f55934b;
                Boolean bool = (Boolean) bVar2.f55938a.get(bVarR);
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    synchronized (bVar2) {
                        try {
                            Boolean bool2 = (Boolean) bVar2.f55938a.get(bVarR);
                            zBooleanValue = bool2 != null ? bool2.booleanValue() : bVar2.a(bVarR).f55945d.f55947b;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                if (zBooleanValue) {
                    arrayList.add(Integer.valueOf(gVar4.f56419b.f56119c));
                }
            } else {
                continue;
            }
        }
        int[] iArr = new int[arrayList.size()];
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            iArr[i18] = ((Integer) arrayList.get(i18)).intValue();
        }
        aVar2.f55683e = iArr;
        return aVar2.a();
    }

    @Override // com.google.protobuf.InterfaceC4887f0
    public final boolean b(Class<?> cls) {
        return I.class.isAssignableFrom(cls);
    }
}
