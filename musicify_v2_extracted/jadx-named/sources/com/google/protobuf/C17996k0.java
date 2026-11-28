package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p133G3.C1491f;

/* JADX INFO: renamed from: com.google.protobuf.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17996k0 {

    /* JADX INFO: renamed from: com.google.protobuf.k0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57383a;

        static {
            int[] iArr = new int[C18007q.g.c.values().length];
            f57383a = iArr;
            try {
                iArr[C18007q.g.c.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57383a[C18007q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57383a[C18007q.g.c.ENUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements e {

        /* JADX INFO: renamed from: a */
        public final AbstractC17975a.a f57384a;

        /* JADX INFO: renamed from: b */
        public boolean f57385b = true;

        public b(AbstractC17975a.a aVar) {
            this.f57384a = aVar;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: a */
        public final void mo23621a(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            InterfaceC17982d0.a aVarNewBuilderForField;
            boolean zMo23196i = gVar.mo23196i();
            AbstractC17975a.a aVar = this.f57384a;
            if (zMo23196i) {
                InterfaceC17982d0.a aVarNewBuilderForField2 = aVar.newBuilderForField(gVar);
                abstractC17991i.mo23483w(aVarNewBuilderForField2, c18021x);
                addRepeatedField(gVar, aVarNewBuilderForField2.buildPartial());
                return;
            }
            if (aVar.hasField(gVar)) {
                InterfaceC17988g0.a aVarM23627g = m23627g(gVar);
                if (aVarM23627g != null) {
                    abstractC17991i.mo23483w(aVarM23627g, c18021x);
                    return;
                } else {
                    aVarNewBuilderForField = aVar.newBuilderForField(gVar);
                    aVarNewBuilderForField.mergeFrom((InterfaceC17982d0) aVar.getField(gVar));
                }
            } else {
                aVarNewBuilderForField = aVar.newBuilderForField(gVar);
            }
            abstractC17991i.mo23483w(aVarNewBuilderForField, c18021x);
            setField(gVar, aVarNewBuilderForField.buildPartial());
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e addRepeatedField(C18007q.g gVar, Object obj) {
            if (obj instanceof InterfaceC17988g0.a) {
                obj = ((InterfaceC17988g0.a) obj).buildPartial();
            }
            this.f57384a.addRepeatedField(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: b */
        public final C18017v.b mo23622b(C18017v c18017v, C18007q.b bVar, int i10) {
            return c18017v.m23990b(bVar, i10);
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo23623c() {
            return this.f57384a.hasField(null);
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: d */
        public final C17967T0.d mo23624d(C18007q.g gVar) {
            if (gVar.m23967w()) {
                return C17967T0.d.STRICT;
            }
            gVar.mo23196i();
            return C17967T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: e */
        public final void mo23625e(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            InterfaceC17982d0.a aVarNewBuilderForField;
            boolean zMo23196i = gVar.mo23196i();
            C18005p.g gVar2 = gVar.f57915b;
            AbstractC17975a.a aVar = this.f57384a;
            if (zMo23196i) {
                InterfaceC17982d0.a aVarNewBuilderForField2 = aVar.newBuilderForField(gVar);
                abstractC17991i.mo23479s(gVar2.f57604c, aVarNewBuilderForField2, c18021x);
                addRepeatedField(gVar, aVarNewBuilderForField2.buildPartial());
                return;
            }
            if (aVar.hasField(gVar)) {
                InterfaceC17988g0.a aVarM23627g = m23627g(gVar);
                if (aVarM23627g != null) {
                    abstractC17991i.mo23479s(gVar2.f57604c, aVarM23627g, c18021x);
                    return;
                } else {
                    aVarNewBuilderForField = aVar.newBuilderForField(gVar);
                    aVarNewBuilderForField.mergeFrom((InterfaceC17982d0) aVar.getField(gVar));
                }
            } else {
                aVarNewBuilderForField = aVar.newBuilderForField(gVar);
            }
            abstractC17991i.mo23479s(gVar2.f57604c, aVarNewBuilderForField, c18021x);
            setField(gVar, aVarNewBuilderForField.buildPartial());
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: f */
        public final InterfaceC17982d0 mo23626f(AbstractC17989h abstractC17989h, C18021x c18021x) throws IOException {
            this.f57384a.newBuilderForField(null);
            throw null;
        }

        /* JADX INFO: renamed from: g */
        public final InterfaceC17982d0.a m23627g(C18007q.g gVar) {
            if (!this.f57385b) {
                return null;
            }
            try {
                return this.f57384a.getFieldBuilder(gVar);
            } catch (UnsupportedOperationException unused) {
                this.f57385b = false;
                return null;
            }
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e.a getContainerType() {
            return e.a.MESSAGE;
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e setField(C18007q.g gVar, Object obj) {
            boolean zMo23196i = gVar.mo23196i();
            AbstractC17975a.a aVar = this.f57384a;
            if (zMo23196i || !(obj instanceof InterfaceC17988g0.a)) {
                aVar.setField(gVar, obj);
                return this;
            }
            if (obj != m23627g(gVar)) {
                aVar.setField(gVar, ((InterfaceC17988g0.a) obj).buildPartial());
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements e {

        /* JADX INFO: renamed from: a */
        public final C17935D<C18007q.g> f57386a;

        public c(C17935D<C18007q.g> c17935d) {
            this.f57386a = c17935d;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: a */
        public final void mo23621a(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            if (gVar.mo23196i()) {
                throw null;
            }
            C17935D<C18007q.g> c17935d = this.f57386a;
            if (!c17935d.m23172l(gVar)) {
                throw null;
            }
            InterfaceC17988g0.a builder = ((InterfaceC17988g0) c17935d.m23169h(gVar)).toBuilder();
            abstractC17991i.mo23483w(builder, c18021x);
            c17935d.m23177s(gVar, builder.buildPartial());
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // com.google.protobuf.C17996k0.e
        public final e addRepeatedField(C18007q.g gVar, Object obj) {
            List arrayList;
            C17935D<C18007q.g> c17935d = this.f57386a;
            c17935d.getClass();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
            }
            C17935D.m23162t(gVar, obj);
            Object objM23169h = c17935d.m23169h(gVar);
            if (objM23169h == null) {
                arrayList = new ArrayList();
                c17935d.f57114a.put(gVar, arrayList);
            } else {
                arrayList = (List) objM23169h;
            }
            arrayList.add(obj);
            return this;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: b */
        public final C18017v.b mo23622b(C18017v c18017v, C18007q.b bVar, int i10) {
            return c18017v.m23990b(bVar, i10);
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo23623c() {
            this.f57386a.m23172l(null);
            throw null;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: d */
        public final C17967T0.d mo23624d(C18007q.g gVar) {
            return gVar.m23967w() ? C17967T0.d.STRICT : C17967T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: e */
        public final void mo23625e(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            boolean zMo23196i = gVar.mo23196i();
            C18005p.g gVar2 = gVar.f57915b;
            if (zMo23196i) {
                throw null;
            }
            C17935D<C18007q.g> c17935d = this.f57386a;
            if (!c17935d.m23172l(gVar)) {
                throw null;
            }
            InterfaceC17988g0.a builder = ((InterfaceC17988g0) c17935d.m23169h(gVar)).toBuilder();
            abstractC17991i.mo23479s(gVar2.f57604c, builder, c18021x);
            c17935d.m23177s(gVar, builder.buildPartial());
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: f */
        public final InterfaceC17982d0 mo23626f(AbstractC17989h abstractC17989h, C18021x c18021x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e.a getContainerType() {
            return e.a.EXTENSION_SET;
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e setField(C18007q.g gVar, Object obj) {
            this.f57386a.m23177s(gVar, obj);
            return this;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.k0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements e {

        /* JADX INFO: renamed from: a */
        public final C17935D.b<C18007q.g> f57387a;

        public d(C17935D.b<C18007q.g> bVar) {
            this.f57387a = bVar;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: a */
        public final void mo23621a(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            InterfaceC17988g0.a builder;
            if (gVar.mo23196i()) {
                throw null;
            }
            C17935D.b<C18007q.g> bVar = this.f57387a;
            if (!bVar.m23189h(gVar)) {
                throw null;
            }
            Object objM23187f = bVar.m23187f(gVar);
            if (objM23187f instanceof InterfaceC17988g0.a) {
                builder = (InterfaceC17988g0.a) objM23187f;
            } else {
                builder = ((InterfaceC17988g0) objM23187f).toBuilder();
                bVar.m23193o(gVar, builder);
            }
            abstractC17991i.mo23483w(builder, c18021x);
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e addRepeatedField(C18007q.g gVar, Object obj) {
            this.f57387a.m23182a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: b */
        public final C18017v.b mo23622b(C18017v c18017v, C18007q.b bVar, int i10) {
            return c18017v.m23990b(bVar, i10);
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo23623c() {
            this.f57387a.m23189h(null);
            throw null;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: d */
        public final C17967T0.d mo23624d(C18007q.g gVar) {
            return gVar.m23967w() ? C17967T0.d.STRICT : C17967T0.d.LOOSE;
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: e */
        public final void mo23625e(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException {
            InterfaceC17988g0.a builder;
            boolean zMo23196i = gVar.mo23196i();
            C18005p.g gVar2 = gVar.f57915b;
            if (zMo23196i) {
                throw null;
            }
            C17935D.b<C18007q.g> bVar = this.f57387a;
            if (!bVar.m23189h(gVar)) {
                throw null;
            }
            Object objM23187f = bVar.m23187f(gVar);
            if (objM23187f instanceof InterfaceC17988g0.a) {
                builder = (InterfaceC17988g0.a) objM23187f;
            } else {
                builder = ((InterfaceC17988g0) objM23187f).toBuilder();
                bVar.m23193o(gVar, builder);
            }
            abstractC17991i.mo23479s(gVar2.f57604c, builder, c18021x);
        }

        @Override // com.google.protobuf.C17996k0.e
        /* JADX INFO: renamed from: f */
        public final InterfaceC17982d0 mo23626f(AbstractC17989h abstractC17989h, C18021x c18021x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e.a getContainerType() {
            return e.a.EXTENSION_SET;
        }

        @Override // com.google.protobuf.C17996k0.e
        public final e setField(C18007q.g gVar, Object obj) {
            this.f57387a.m23193o(gVar, obj);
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

        /* JADX INFO: renamed from: a */
        void mo23621a(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException;

        e addRepeatedField(C18007q.g gVar, Object obj);

        /* JADX INFO: renamed from: b */
        C18017v.b mo23622b(C18017v c18017v, C18007q.b bVar, int i10);

        /* JADX INFO: renamed from: c */
        boolean mo23623c();

        /* JADX INFO: renamed from: d */
        C17967T0.d mo23624d(C18007q.g gVar);

        /* JADX INFO: renamed from: e */
        void mo23625e(AbstractC17991i abstractC17991i, C18021x c18021x, C18007q.g gVar) throws IOException;

        /* JADX INFO: renamed from: f */
        InterfaceC17982d0 mo23626f(AbstractC17989h abstractC17989h, C18021x c18021x) throws IOException;

        a getContainerType();

        e setField(C18007q.g gVar, Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static String m23615a(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : list) {
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static void m23616b(InterfaceC17994j0 interfaceC17994j0, String str, ArrayList arrayList) {
        for (C18007q.g gVar : interfaceC17994j0.getDescriptorForType().m23948s()) {
            if (gVar.m23966v() && !interfaceC17994j0.hasField(gVar)) {
                StringBuilder sbM2562c = C1491f.m2562c(str);
                sbM2562c.append(gVar.f57915b.getName());
                arrayList.add(sbM2562c.toString());
            }
        }
        for (Map.Entry<C18007q.g, Object> entry : interfaceC17994j0.getAllFields().entrySet()) {
            C18007q.g key = entry.getKey();
            Object value = entry.getValue();
            if (key.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                if (key.mo23196i()) {
                    Iterator it = ((List) value).iterator();
                    int i10 = 0;
                    while (it.hasNext()) {
                        m23616b((InterfaceC17994j0) it.next(), m23619e(str, key, i10), arrayList);
                        i10++;
                    }
                } else if (interfaceC17994j0.hasField(key)) {
                    m23616b((InterfaceC17994j0) value, m23619e(str, key, -1), arrayList);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m23617c(AbstractC17975a abstractC17975a, Map map) {
        boolean z10 = abstractC17975a.getDescriptorForType().f57881a.m23697a().f57736c;
        int iM23572o = 0;
        for (Map.Entry entry : map.entrySet()) {
            C18007q.g gVar = (C18007q.g) entry.getKey();
            Object value = entry.getValue();
            iM23572o = ((z10 && gVar.f57915b.m23768g() && gVar.f57920g == C18007q.g.c.MESSAGE && !gVar.mo23196i()) ? AbstractC17995k.m23572o(3, (InterfaceC17982d0) value) + AbstractC17995k.m23575r(2, gVar.f57915b.f57604c) + (AbstractC17995k.m23574q(1) * 2) : C17935D.m23158f(gVar, value)) + iM23572o;
        }
        C17954M0 unknownFields = abstractC17975a.getUnknownFields();
        return (z10 ? unknownFields.m23312a() : unknownFields.getSerializedSize()) + iM23572o;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX INFO: renamed from: d */
    public static boolean m23618d(AbstractC17991i abstractC17991i, C17954M0.a aVar, C18021x c18021x, C18007q.b bVar, e eVar, int i10) throws IOException {
        boolean z10;
        Object objM23957p;
        C18007q.g gVarM23946q = null;
        int i11 = 0;
        if (!bVar.f57881a.m23697a().f57736c || i10 != 11) {
            int i12 = i10 & 7;
            int i13 = i10 >>> 3;
            int iBinarySearch = Arrays.binarySearch(bVar.f57890k, i13);
            if (iBinarySearch < 0) {
                iBinarySearch = (~iBinarySearch) - 1;
            }
            if (iBinarySearch < 0 || i13 >= bVar.f57891l[iBinarySearch]) {
                if (eVar.getContainerType() == e.a.MESSAGE) {
                    gVarM23946q = bVar.m23946q(i13);
                }
            } else if ((c18021x instanceof C18017v) && eVar.mo23622b((C18017v) c18021x, bVar, i13) != null) {
                throw null;
            }
            if (gVarM23946q == null) {
                z10 = false;
                i11 = 1;
            } else {
                C17967T0.b bVarMo23197j = gVarM23946q.mo23197j();
                C17935D c17935d = C17935D.f57113d;
                if (i12 == bVarMo23197j.m23404e()) {
                    z10 = false;
                } else if (gVarM23946q.m23965u()) {
                    gVarM23946q.mo23197j();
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
                return aVar != null ? aVar.m23318e(i10, abstractC17991i) : abstractC17991i.mo23464I(i10);
            }
            if (z10) {
                int iMo23471k = abstractC17991i.mo23471k(abstractC17991i.mo23484x());
                if (gVarM23946q.mo23197j() == C17967T0.b.ENUM) {
                    while (abstractC17991i.mo23467e() > 0) {
                        int iMo23475o = abstractC17991i.mo23475o();
                        if (gVarM23946q.f57917d.m23976r() == C18007q.h.a.PROTO3) {
                            eVar.addRepeatedField(gVarM23946q, gVarM23946q.m23961q().m23957p(iMo23475o));
                        } else {
                            C18007q.f fVarM23956o = gVarM23946q.m23961q().m23956o(iMo23475o);
                            if (fVarM23956o != null) {
                                eVar.addRepeatedField(gVarM23946q, fVarM23956o);
                            } else if (aVar != null) {
                                aVar.m23321h(i13, iMo23475o);
                            }
                        }
                    }
                } else {
                    while (abstractC17991i.mo23467e() > 0) {
                        eVar.addRepeatedField(gVarM23946q, C17967T0.m23402a(abstractC17991i, gVarM23946q.mo23197j(), eVar.mo23624d(gVarM23946q)));
                    }
                }
                abstractC17991i.mo23470j(iMo23471k);
                return true;
            }
            int i14 = a.f57383a[gVarM23946q.f57920g.ordinal()];
            if (i14 == 1) {
                eVar.mo23625e(abstractC17991i, c18021x, gVarM23946q);
                return true;
            }
            if (i14 == 2) {
                eVar.mo23621a(abstractC17991i, c18021x, gVarM23946q);
                return true;
            }
            if (i14 != 3) {
                objM23957p = C17967T0.m23402a(abstractC17991i, gVarM23946q.mo23197j(), eVar.mo23624d(gVarM23946q));
            } else {
                int iMo23475o2 = abstractC17991i.mo23475o();
                if (gVarM23946q.f57917d.m23976r() == C18007q.h.a.PROTO3) {
                    objM23957p = gVarM23946q.m23961q().m23957p(iMo23475o2);
                } else {
                    C18007q.f fVarM23956o2 = gVarM23946q.m23961q().m23956o(iMo23475o2);
                    if (fVarM23956o2 != null) {
                        objM23957p = fVarM23956o2;
                    } else if (aVar != null) {
                        aVar.m23321h(i13, iMo23475o2);
                    }
                }
            }
            if (gVarM23946q.mo23196i()) {
                eVar.addRepeatedField(gVarM23946q, objM23957p);
                return true;
            }
            eVar.setField(gVarM23946q, objM23957p);
            return true;
        }
        AbstractC17989h.h hVarMo23473m = null;
        C18017v.b bVarMo23622b = null;
        while (true) {
            int iMo23461F = abstractC17991i.mo23461F();
            if (iMo23461F == 0) {
                break;
            }
            if (iMo23461F == 16) {
                int iMo23462G = abstractC17991i.mo23462G();
                if (iMo23462G != 0 && (c18021x instanceof C18017v)) {
                    bVarMo23622b = eVar.mo23622b((C18017v) c18021x, bVar, iMo23462G);
                }
                i11 = iMo23462G;
            } else if (iMo23461F == 26) {
                if (i11 != 0 && bVarMo23622b != null) {
                    C18021x c18021x2 = C18021x.f57976b;
                }
                hVarMo23473m = abstractC17991i.mo23473m();
            } else if (!abstractC17991i.mo23464I(iMo23461F)) {
                break;
            }
        }
        abstractC17991i.mo23465a(12);
        if (hVarMo23473m != null && i11 != 0) {
            if (bVarMo23622b != null) {
                if (eVar.mo23623c()) {
                    eVar.setField(null, eVar.mo23626f(hVarMo23473m, c18021x));
                    return true;
                }
                C18021x c18021x3 = C18021x.f57976b;
                eVar.setField(null, new C17955N(hVarMo23473m, c18021x));
                return true;
            }
            if (aVar != null) {
                int i15 = C17954M0.b.f57260f;
                C17954M0.b.a aVar2 = new C17954M0.b.a();
                aVar2.m23324a(hVarMo23473m);
                aVar.m23317c(i11, aVar2.m23326c());
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static String m23619e(String str, C18007q.g gVar, int i10) {
        StringBuilder sb2 = new StringBuilder(str);
        if (gVar.f57915b.m23768g()) {
            sb2.append('(');
            sb2.append(gVar.f57916c);
            sb2.append(')');
        } else {
            sb2.append(gVar.f57915b.getName());
        }
        if (i10 != -1) {
            sb2.append('[');
            sb2.append(i10);
            sb2.append(']');
        }
        sb2.append('.');
        return sb2.toString();
    }

    /* JADX INFO: renamed from: f */
    public static void m23620f(AbstractC17975a abstractC17975a, Map map, AbstractC17995k abstractC17995k) throws IOException {
        boolean z10 = abstractC17975a.getDescriptorForType().f57881a.m23697a().f57736c;
        for (Map.Entry entry : map.entrySet()) {
            C18007q.g gVar = (C18007q.g) entry.getKey();
            Object value = entry.getValue();
            if (z10 && gVar.f57915b.m23768g() && gVar.f57920g == C18007q.g.c.MESSAGE && !gVar.mo23196i()) {
                abstractC17995k.mo23591M(gVar.f57915b.f57604c, (InterfaceC17982d0) value);
            } else {
                C17935D.m23165w(gVar, value, abstractC17995k);
            }
        }
        C17954M0 unknownFields = abstractC17975a.getUnknownFields();
        if (z10) {
            unknownFields.m23313b(abstractC17995k);
        } else {
            unknownFields.writeTo(abstractC17995k);
        }
    }
}
