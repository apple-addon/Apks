package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4897k0 {

    /* JADX INFO: renamed from: com.google.protobuf.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55903a;

        static {
            int[] iArr = new int[C4908q.g.c.values().length];
            f55903a = iArr;
            try {
                iArr[C4908q.g.c.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55903a[C4908q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55903a[C4908q.g.c.ENUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC4876a.AbstractC0645a f55904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f55905b = true;

        public b(AbstractC4876a.AbstractC0645a abstractC0645a) {
            this.f55904a = abstractC0645a;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            InterfaceC4883d0.a aVarNewBuilderForField;
            boolean zI = gVar.i();
            AbstractC4876a.AbstractC0645a abstractC0645a = this.f55904a;
            if (zI) {
                InterfaceC4883d0.a aVarNewBuilderForField2 = abstractC0645a.newBuilderForField(gVar);
                abstractC4892i.w(aVarNewBuilderForField2, c4919x);
                addRepeatedField(gVar, aVarNewBuilderForField2.buildPartial());
                return;
            }
            if (abstractC0645a.hasField(gVar)) {
                InterfaceC4889g0.a aVarG = g(gVar);
                if (aVarG != null) {
                    abstractC4892i.w(aVarG, c4919x);
                    return;
                } else {
                    aVarNewBuilderForField = abstractC0645a.newBuilderForField(gVar);
                    aVarNewBuilderForField.mergeFrom((InterfaceC4883d0) abstractC0645a.getField(gVar));
                }
            } else {
                aVarNewBuilderForField = abstractC0645a.newBuilderForField(gVar);
            }
            abstractC4892i.w(aVarNewBuilderForField, c4919x);
            setField(gVar, aVarNewBuilderForField.buildPartial());
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e addRepeatedField(C4908q.g gVar, Object obj) {
            if (obj instanceof InterfaceC4889g0.a) {
                obj = ((InterfaceC4889g0.a) obj).buildPartial();
            }
            this.f55904a.addRepeatedField(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final C4917v.b b(C4917v c4917v, C4908q.b bVar, int i10) {
            return c4917v.b(bVar, i10);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
            return this.f55904a.hasField(null);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final T0.d d(C4908q.g gVar) {
            if (gVar.w()) {
                return T0.d.STRICT;
            }
            gVar.i();
            return T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            InterfaceC4883d0.a aVarNewBuilderForField;
            boolean zI = gVar.i();
            C4906p.g gVar2 = gVar.f56419b;
            AbstractC4876a.AbstractC0645a abstractC0645a = this.f55904a;
            if (zI) {
                InterfaceC4883d0.a aVarNewBuilderForField2 = abstractC0645a.newBuilderForField(gVar);
                abstractC4892i.s(gVar2.f56119c, aVarNewBuilderForField2, c4919x);
                addRepeatedField(gVar, aVarNewBuilderForField2.buildPartial());
                return;
            }
            if (abstractC0645a.hasField(gVar)) {
                InterfaceC4889g0.a aVarG = g(gVar);
                if (aVarG != null) {
                    abstractC4892i.s(gVar2.f56119c, aVarG, c4919x);
                    return;
                } else {
                    aVarNewBuilderForField = abstractC0645a.newBuilderForField(gVar);
                    aVarNewBuilderForField.mergeFrom((InterfaceC4883d0) abstractC0645a.getField(gVar));
                }
            } else {
                aVarNewBuilderForField = abstractC0645a.newBuilderForField(gVar);
            }
            abstractC4892i.s(gVar2.f56119c, aVarNewBuilderForField, c4919x);
            setField(gVar, aVarNewBuilderForField.buildPartial());
        }

        @Override // com.google.protobuf.C4897k0.e
        public final InterfaceC4883d0 f(AbstractC4890h abstractC4890h, C4919x c4919x) throws IOException {
            this.f55904a.newBuilderForField(null);
            throw null;
        }

        public final InterfaceC4883d0.a g(C4908q.g gVar) {
            if (!this.f55905b) {
                return null;
            }
            try {
                return this.f55904a.getFieldBuilder(gVar);
            } catch (UnsupportedOperationException unused) {
                this.f55905b = false;
                return null;
            }
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e.a getContainerType() {
            return e.a.MESSAGE;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e setField(C4908q.g gVar, Object obj) {
            boolean zI = gVar.i();
            AbstractC4876a.AbstractC0645a abstractC0645a = this.f55904a;
            if (zI || !(obj instanceof InterfaceC4889g0.a)) {
                abstractC0645a.setField(gVar, obj);
                return this;
            }
            if (obj != g(gVar)) {
                abstractC0645a.setField(gVar, ((InterfaceC4889g0.a) obj).buildPartial());
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D<C4908q.g> f55906a;

        public c(D<C4908q.g> d10) {
            this.f55906a = d10;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            if (gVar.i()) {
                throw null;
            }
            D<C4908q.g> d10 = this.f55906a;
            if (!d10.l(gVar)) {
                throw null;
            }
            InterfaceC4889g0.a builder = ((InterfaceC4889g0) d10.h(gVar)).toBuilder();
            abstractC4892i.w(builder, c4919x);
            d10.s(gVar, builder.buildPartial());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.google.protobuf.C4897k0.e
        public final e addRepeatedField(C4908q.g gVar, Object obj) {
            List arrayList;
            D<C4908q.g> d10 = this.f55906a;
            d10.getClass();
            if (!gVar.i()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            D.t(gVar, obj);
            Object objH = d10.h(gVar);
            if (objH == null) {
                arrayList = new ArrayList();
                d10.f55637a.put(gVar, arrayList);
            } else {
                arrayList = (List) objH;
            }
            arrayList.add(obj);
            return this;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final C4917v.b b(C4917v c4917v, C4908q.b bVar, int i10) {
            return c4917v.b(bVar, i10);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
            this.f55906a.l(null);
            throw null;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final T0.d d(C4908q.g gVar) {
            return gVar.w() ? T0.d.STRICT : T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            boolean zI = gVar.i();
            C4906p.g gVar2 = gVar.f56419b;
            if (zI) {
                throw null;
            }
            D<C4908q.g> d10 = this.f55906a;
            if (!d10.l(gVar)) {
                throw null;
            }
            InterfaceC4889g0.a builder = ((InterfaceC4889g0) d10.h(gVar)).toBuilder();
            abstractC4892i.s(gVar2.f56119c, builder, c4919x);
            d10.s(gVar, builder.buildPartial());
        }

        @Override // com.google.protobuf.C4897k0.e
        public final InterfaceC4883d0 f(AbstractC4890h abstractC4890h, C4919x c4919x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e.a getContainerType() {
            return e.a.EXTENSION_SET;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e setField(C4908q.g gVar, Object obj) {
            this.f55906a.s(gVar, obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D.b<C4908q.g> f55907a;

        public d(D.b<C4908q.g> bVar) {
            this.f55907a = bVar;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void a(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            InterfaceC4889g0.a builder;
            if (gVar.i()) {
                throw null;
            }
            D.b<C4908q.g> bVar = this.f55907a;
            if (!bVar.h(gVar)) {
                throw null;
            }
            Object objF = bVar.f(gVar);
            if (objF instanceof InterfaceC4889g0.a) {
                builder = (InterfaceC4889g0.a) objF;
            } else {
                builder = ((InterfaceC4889g0) objF).toBuilder();
                bVar.o(gVar, builder);
            }
            abstractC4892i.w(builder, c4919x);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e addRepeatedField(C4908q.g gVar, Object obj) {
            this.f55907a.a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final C4917v.b b(C4917v c4917v, C4908q.b bVar, int i10) {
            return c4917v.b(bVar, i10);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final boolean c() {
            this.f55907a.h(null);
            throw null;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final T0.d d(C4908q.g gVar) {
            return gVar.w() ? T0.d.STRICT : T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final void e(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException {
            InterfaceC4889g0.a builder;
            boolean zI = gVar.i();
            C4906p.g gVar2 = gVar.f56419b;
            if (zI) {
                throw null;
            }
            D.b<C4908q.g> bVar = this.f55907a;
            if (!bVar.h(gVar)) {
                throw null;
            }
            Object objF = bVar.f(gVar);
            if (objF instanceof InterfaceC4889g0.a) {
                builder = (InterfaceC4889g0.a) objF;
            } else {
                builder = ((InterfaceC4889g0) objF).toBuilder();
                bVar.o(gVar, builder);
            }
            abstractC4892i.s(gVar2.f56119c, builder, c4919x);
        }

        @Override // com.google.protobuf.C4897k0.e
        public final InterfaceC4883d0 f(AbstractC4890h abstractC4890h, C4919x c4919x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e.a getContainerType() {
            return e.a.EXTENSION_SET;
        }

        @Override // com.google.protobuf.C4897k0.e
        public final e setField(C4908q.g gVar, Object obj) {
            this.f55907a.o(gVar, obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: renamed from: com.google.protobuf.k0$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
            private static final /* synthetic */ a[] $VALUES;
            public static final a EXTENSION_SET;
            public static final a MESSAGE;

            static {
                a aVar = new a("MESSAGE", 0);
                MESSAGE = aVar;
                a aVar2 = new a("EXTENSION_SET", 1);
                EXTENSION_SET = aVar2;
                $VALUES = new a[]{aVar, aVar2};
            }

            public a() {
                throw null;
            }

            public static a valueOf(String str) {
                return (a) Enum.valueOf(a.class, str);
            }

            public static a[] values() {
                return (a[]) $VALUES.clone();
            }
        }

        void a(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException;

        e addRepeatedField(C4908q.g gVar, Object obj);

        C4917v.b b(C4917v c4917v, C4908q.b bVar, int i10);

        boolean c();

        T0.d d(C4908q.g gVar);

        void e(AbstractC4892i abstractC4892i, C4919x c4919x, C4908q.g gVar) throws IOException;

        InterfaceC4883d0 f(AbstractC4890h abstractC4890h, C4919x c4919x) throws IOException;

        a getContainerType();

        e setField(C4908q.g gVar, Object obj);
    }

    public static String a(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static void b(InterfaceC4895j0 interfaceC4895j0, String str, ArrayList arrayList) {
        for (C4908q.g gVar : interfaceC4895j0.getDescriptorForType().s()) {
            if (gVar.v() && !interfaceC4895j0.hasField(gVar)) {
                StringBuilder sbC = G3.f.c(str);
                sbC.append(gVar.f56419b.getName());
                arrayList.add(sbC.toString());
            }
        }
        for (Map.Entry<C4908q.g, Object> entry : interfaceC4895j0.getAllFields().entrySet()) {
            C4908q.g key = entry.getKey();
            Object value = entry.getValue();
            if (key.f56424g.e() == C4908q.g.b.MESSAGE) {
                if (key.i()) {
                    Iterator it = ((List) value).iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        b((InterfaceC4895j0) it.next(), e(str, key, i10), arrayList);
                        i10++;
                    }
                } else if (interfaceC4895j0.hasField(key)) {
                    b((InterfaceC4895j0) value, e(str, key, -1), arrayList);
                }
            }
        }
    }

    public static int c(AbstractC4876a abstractC4876a, Map map) {
        boolean z10 = abstractC4876a.getDescriptorForType().f56386a.a().f56243c;
        int iO = 0;
        for (Map.Entry entry : map.entrySet()) {
            C4908q.g gVar = (C4908q.g) entry.getKey();
            Object value = entry.getValue();
            iO = ((z10 && gVar.f56419b.g() && gVar.f56424g == C4908q.g.c.MESSAGE && !gVar.i()) ? AbstractC4896k.o(3, (InterfaceC4883d0) value) + AbstractC4896k.r(2, gVar.f56419b.f56119c) + (AbstractC4896k.q(1) * 2) : D.f(gVar, value)) + iO;
        }
        M0 unknownFields = abstractC4876a.getUnknownFields();
        return (z10 ? unknownFields.a() : unknownFields.getSerializedSize()) + iO;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    public static boolean d(AbstractC4892i abstractC4892i, M0.a aVar, C4919x c4919x, C4908q.b bVar, e eVar, int i10) throws IOException {
        boolean z10;
        Object objP;
        C4908q.g gVarQ = null;
        int i11 = 0;
        if (!bVar.f56386a.a().f56243c || i10 != 11) {
            int i12 = i10 & 7;
            int i13 = i10 >>> 3;
            int iBinarySearch = Arrays.binarySearch(bVar.f56395k, i13);
            if (iBinarySearch < 0) {
                iBinarySearch = (~iBinarySearch) - 1;
            }
            if (iBinarySearch < 0 || i13 >= bVar.l[iBinarySearch]) {
                if (eVar.getContainerType() == e.a.MESSAGE) {
                    gVarQ = bVar.q(i13);
                }
            } else if ((c4919x instanceof C4917v) && eVar.b((C4917v) c4919x, bVar, i13) != null) {
                throw null;
            }
            if (gVarQ == null) {
                z10 = false;
                i11 = 1;
            } else {
                T0.b bVarJ = gVarQ.j();
                D d10 = D.f55636d;
                if (i12 == bVarJ.e()) {
                    z10 = false;
                } else if (gVarQ.u()) {
                    gVarQ.j();
                    if (i12 == 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                        i11 = 1;
                    }
                } else {
                    z10 = false;
                    i11 = 1;
                }
            }
            if (i11 != 0) {
                return aVar != null ? aVar.e(i10, abstractC4892i) : abstractC4892i.I(i10);
            }
            if (z10) {
                int iK = abstractC4892i.k(abstractC4892i.x());
                if (gVarQ.j() == T0.b.ENUM) {
                    while (abstractC4892i.e() > 0) {
                        int iO = abstractC4892i.o();
                        if (gVarQ.f56421d.r() == C4908q.h.a.PROTO3) {
                            eVar.addRepeatedField(gVarQ, gVarQ.q().p(iO));
                        } else {
                            C4908q.f fVarO = gVarQ.q().o(iO);
                            if (fVarO != null) {
                                eVar.addRepeatedField(gVarQ, fVarO);
                            } else if (aVar != null) {
                                aVar.h(i13, iO);
                            }
                        }
                    }
                } else {
                    while (abstractC4892i.e() > 0) {
                        eVar.addRepeatedField(gVarQ, T0.a(abstractC4892i, gVarQ.j(), eVar.d(gVarQ)));
                    }
                }
                abstractC4892i.j(iK);
                return true;
            }
            int i14 = a.f55903a[gVarQ.f56424g.ordinal()];
            if (i14 == 1) {
                eVar.e(abstractC4892i, c4919x, gVarQ);
                return true;
            }
            if (i14 == 2) {
                eVar.a(abstractC4892i, c4919x, gVarQ);
                return true;
            }
            if (i14 != 3) {
                objP = T0.a(abstractC4892i, gVarQ.j(), eVar.d(gVarQ));
            } else {
                int iO2 = abstractC4892i.o();
                if (gVarQ.f56421d.r() == C4908q.h.a.PROTO3) {
                    objP = gVarQ.q().p(iO2);
                } else {
                    C4908q.f fVarO2 = gVarQ.q().o(iO2);
                    if (fVarO2 != null) {
                        objP = fVarO2;
                    } else if (aVar != null) {
                        aVar.h(i13, iO2);
                    }
                }
            }
            if (gVarQ.i()) {
                eVar.addRepeatedField(gVarQ, objP);
                return true;
            }
            eVar.setField(gVarQ, objP);
            return true;
        }
        AbstractC4890h.C0647h c0647hM = null;
        C4917v.b bVarB = null;
        while (true) {
            int iF = abstractC4892i.F();
            if (iF == 0) {
                break;
            }
            if (iF == 16) {
                int iG = abstractC4892i.G();
                if (iG != 0 && (c4919x instanceof C4917v)) {
                    bVarB = eVar.b((C4917v) c4919x, bVar, iG);
                }
                i11 = iG;
            } else if (iF == 26) {
                if (i11 != 0 && bVarB != null) {
                    C4919x c4919x2 = C4919x.f56479b;
                }
                c0647hM = abstractC4892i.m();
            } else if (!abstractC4892i.I(iF)) {
                break;
            }
        }
        abstractC4892i.a(12);
        if (c0647hM != null && i11 != 0) {
            if (bVarB != null) {
                if (eVar.c()) {
                    eVar.setField(null, eVar.f(c0647hM, c4919x));
                    return true;
                }
                C4919x c4919x3 = C4919x.f56479b;
                eVar.setField(null, new N(c0647hM, c4919x));
                return true;
            }
            if (aVar != null) {
                int i15 = M0.b.f55782f;
                M0.b.a aVar2 = new M0.b.a();
                aVar2.a(c0647hM);
                aVar.c(i11, aVar2.c());
                return true;
            }
        }
        return true;
    }

    public static String e(String str, C4908q.g gVar, int i10) {
        StringBuilder sb2 = new StringBuilder(str);
        if (gVar.f56419b.g()) {
            sb2.append('(');
            sb2.append(gVar.f56420c);
            sb2.append(')');
        } else {
            sb2.append(gVar.f56419b.getName());
        }
        if (i10 != -1) {
            sb2.append('[');
            sb2.append(i10);
            sb2.append(']');
        }
        sb2.append('.');
        return sb2.toString();
    }

    public static void f(AbstractC4876a abstractC4876a, Map map, AbstractC4896k abstractC4896k) throws IOException {
        boolean z10 = abstractC4876a.getDescriptorForType().f56386a.a().f56243c;
        for (Map.Entry entry : map.entrySet()) {
            C4908q.g gVar = (C4908q.g) entry.getKey();
            Object value = entry.getValue();
            if (z10 && gVar.f56419b.g() && gVar.f56424g == C4908q.g.c.MESSAGE && !gVar.i()) {
                abstractC4896k.M(gVar.f56419b.f56119c, (InterfaceC4883d0) value);
            } else {
                D.w(gVar, value, abstractC4896k);
            }
        }
        M0 unknownFields = abstractC4876a.getUnknownFields();
        if (z10) {
            unknownFields.b(abstractC4896k);
        } else {
            unknownFields.writeTo(abstractC4896k);
        }
    }
}
