package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17954M0 implements InterfaceC17988g0 {

    /* JADX INFO: renamed from: b */
    public static final C17954M0 f57256b = new C17954M0(new TreeMap());

    /* JADX INFO: renamed from: c */
    public static final c f57257c = new c();

    /* JADX INFO: renamed from: a */
    public final TreeMap<Integer, b> f57258a;

    /* JADX INFO: renamed from: com.google.protobuf.M0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f57260f = 0;

        /* JADX INFO: renamed from: a */
        public List<Long> f57261a;

        /* JADX INFO: renamed from: b */
        public List<Integer> f57262b;

        /* JADX INFO: renamed from: c */
        public List<Long> f57263c;

        /* JADX INFO: renamed from: d */
        public List<AbstractC17989h> f57264d;

        /* JADX INFO: renamed from: e */
        public List<C17954M0> f57265e;

        /* JADX INFO: renamed from: com.google.protobuf.M0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public b f57266a = new b();

            /* JADX INFO: renamed from: a */
            public final void m23324a(AbstractC17989h abstractC17989h) {
                b bVar = this.f57266a;
                if (bVar.f57264d == null) {
                    bVar.f57264d = new ArrayList();
                }
                this.f57266a.f57264d.add(abstractC17989h);
            }

            /* JADX INFO: renamed from: b */
            public final void m23325b(long j10) {
                b bVar = this.f57266a;
                if (bVar.f57261a == null) {
                    bVar.f57261a = new ArrayList();
                }
                this.f57266a.f57261a.add(Long.valueOf(j10));
            }

            /* JADX INFO: renamed from: c */
            public final b m23326c() {
                b bVar = new b();
                if (this.f57266a.f57261a == null) {
                    bVar.f57261a = Collections.EMPTY_LIST;
                } else {
                    bVar.f57261a = Collections.unmodifiableList(new ArrayList(this.f57266a.f57261a));
                }
                if (this.f57266a.f57262b == null) {
                    bVar.f57262b = Collections.EMPTY_LIST;
                } else {
                    bVar.f57262b = Collections.unmodifiableList(new ArrayList(this.f57266a.f57262b));
                }
                if (this.f57266a.f57263c == null) {
                    bVar.f57263c = Collections.EMPTY_LIST;
                } else {
                    bVar.f57263c = Collections.unmodifiableList(new ArrayList(this.f57266a.f57263c));
                }
                if (this.f57266a.f57264d == null) {
                    bVar.f57264d = Collections.EMPTY_LIST;
                } else {
                    bVar.f57264d = Collections.unmodifiableList(new ArrayList(this.f57266a.f57264d));
                }
                if (this.f57266a.f57265e == null) {
                    bVar.f57265e = Collections.EMPTY_LIST;
                    return bVar;
                }
                bVar.f57265e = Collections.unmodifiableList(new ArrayList(this.f57266a.f57265e));
                return bVar;
            }

            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final a clone() {
                b bVar = new b();
                if (this.f57266a.f57261a == null) {
                    bVar.f57261a = null;
                } else {
                    bVar.f57261a = new ArrayList(this.f57266a.f57261a);
                }
                if (this.f57266a.f57262b == null) {
                    bVar.f57262b = null;
                } else {
                    bVar.f57262b = new ArrayList(this.f57266a.f57262b);
                }
                if (this.f57266a.f57263c == null) {
                    bVar.f57263c = null;
                } else {
                    bVar.f57263c = new ArrayList(this.f57266a.f57263c);
                }
                if (this.f57266a.f57264d == null) {
                    bVar.f57264d = null;
                } else {
                    bVar.f57264d = new ArrayList(this.f57266a.f57264d);
                }
                if (this.f57266a.f57265e == null) {
                    bVar.f57265e = null;
                } else {
                    bVar.f57265e = new ArrayList(this.f57266a.f57265e);
                }
                a aVar = new a();
                aVar.f57266a = bVar;
                return aVar;
            }

            /* JADX INFO: renamed from: e */
            public final void m23328e(b bVar) {
                if (!bVar.f57261a.isEmpty()) {
                    b bVar2 = this.f57266a;
                    if (bVar2.f57261a == null) {
                        bVar2.f57261a = new ArrayList();
                    }
                    this.f57266a.f57261a.addAll(bVar.f57261a);
                }
                if (!bVar.f57262b.isEmpty()) {
                    b bVar3 = this.f57266a;
                    if (bVar3.f57262b == null) {
                        bVar3.f57262b = new ArrayList();
                    }
                    this.f57266a.f57262b.addAll(bVar.f57262b);
                }
                if (!bVar.f57263c.isEmpty()) {
                    b bVar4 = this.f57266a;
                    if (bVar4.f57263c == null) {
                        bVar4.f57263c = new ArrayList();
                    }
                    this.f57266a.f57263c.addAll(bVar.f57263c);
                }
                if (!bVar.f57264d.isEmpty()) {
                    b bVar5 = this.f57266a;
                    if (bVar5.f57264d == null) {
                        bVar5.f57264d = new ArrayList();
                    }
                    this.f57266a.f57264d.addAll(bVar.f57264d);
                }
                if (bVar.f57265e.isEmpty()) {
                    return;
                }
                b bVar6 = this.f57266a;
                if (bVar6.f57265e == null) {
                    bVar6.f57265e = new ArrayList();
                }
                this.f57266a.f57265e.addAll(bVar.f57265e);
            }
        }

        static {
            new a().m23326c();
        }

        /* JADX INFO: renamed from: a */
        public static void m23322a(b bVar, int i10, InterfaceC17969U0 interfaceC17969U0) throws IOException {
            bVar.getClass();
            C17997l c17997l = (C17997l) interfaceC17969U0;
            c17997l.getClass();
            if (InterfaceC17969U0.a.ASCENDING != InterfaceC17969U0.a.DESCENDING) {
                Iterator<AbstractC17989h> it = bVar.f57264d.iterator();
                while (it.hasNext()) {
                    c17997l.m23642o(i10, it.next());
                }
            } else {
                List<AbstractC17989h> list = bVar.f57264d;
                ListIterator<AbstractC17989h> listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    c17997l.m23642o(i10, listIterator.previous());
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m23323b(int i10, InterfaceC17969U0 interfaceC17969U0) throws IOException {
            AbstractC17995k abstractC17995k;
            C17997l c17997l = (C17997l) interfaceC17969U0;
            c17997l.m23640m(i10, this.f57261a, false);
            c17997l.m23633f(i10, this.f57262b, false);
            c17997l.m23635h(i10, this.f57263c, false);
            List<AbstractC17989h> list = this.f57264d;
            int i11 = 0;
            while (true) {
                int size = list.size();
                abstractC17995k = c17997l.f57388a;
                if (i11 >= size) {
                    break;
                }
                abstractC17995k.mo23604z(i10, list.get(i11));
                i11++;
            }
            for (int i12 = 0; i12 < this.f57265e.size(); i12++) {
                abstractC17995k.mo23595Q(i10, 3);
                this.f57265e.get(i12).m23314c(c17997l);
                abstractC17995k.mo23595Q(i10, 4);
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Arrays.equals(new Object[]{this.f57261a, this.f57262b, this.f57263c, this.f57264d, this.f57265e}, new Object[]{bVar.f57261a, bVar.f57262b, bVar.f57263c, bVar.f57264d, bVar.f57265e});
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f57261a, this.f57262b, this.f57263c, this.f57264d, this.f57265e});
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.M0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17979c<C17954M0> {
        @Override // com.google.protobuf.InterfaceC18012s0
        public final Object parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            a aVar = new a();
            try {
                aVar.m23319f(abstractC17991i);
                return aVar.build();
            } catch (C17951L e10) {
                e10.f57255a = aVar.build();
                throw e10;
            } catch (IOException e11) {
                C17951L c17951l = new C17951L(e11);
                c17951l.f57255a = aVar.build();
                throw c17951l;
            }
        }
    }

    public C17954M0(TreeMap<Integer, b> treeMap) {
        this.f57258a = treeMap;
    }

    /* JADX INFO: renamed from: a */
    public final int m23312a() {
        int i10 = 0;
        for (Map.Entry<Integer, b> entry : this.f57258a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<AbstractC17989h> it = value.f57264d.iterator();
            int iM23560c = 0;
            while (it.hasNext()) {
                iM23560c += AbstractC17995k.m23560c(3, it.next()) + AbstractC17995k.m23575r(2, iIntValue) + (AbstractC17995k.m23574q(1) * 2);
            }
            i10 += iM23560c;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m23313b(AbstractC17995k abstractC17995k) throws IOException {
        for (Map.Entry<Integer, b> entry : this.f57258a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<AbstractC17989h> it = value.f57264d.iterator();
            while (it.hasNext()) {
                abstractC17995k.mo23592N(iIntValue, it.next());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m23314c(InterfaceC17969U0 interfaceC17969U0) throws IOException {
        ((C17997l) interfaceC17969U0).getClass();
        InterfaceC17969U0.a aVar = InterfaceC17969U0.a.ASCENDING;
        InterfaceC17969U0.a aVar2 = InterfaceC17969U0.a.DESCENDING;
        TreeMap<Integer, b> treeMap = this.f57258a;
        if (aVar == aVar2) {
            for (Map.Entry<Integer, b> entry : treeMap.descendingMap().entrySet()) {
                entry.getValue().m23323b(entry.getKey().intValue(), interfaceC17969U0);
            }
            return;
        }
        for (Map.Entry<Integer, b> entry2 : treeMap.entrySet()) {
            entry2.getValue().m23323b(entry2.getKey().intValue(), interfaceC17969U0);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17954M0) {
            return this.f57258a.equals(((C17954M0) obj).f57258a);
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC17988g0 getDefaultInstanceForType() {
        return f57256b;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final InterfaceC18012s0 getParserForType() {
        return f57257c;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final int getSerializedSize() {
        TreeMap<Integer, b> treeMap = this.f57258a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        for (Map.Entry<Integer, b> entry : treeMap.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<Long> it = value.f57261a.iterator();
            int serializedSize = 0;
            while (it.hasNext()) {
                serializedSize += AbstractC17995k.m23577t(iIntValue, it.next().longValue());
            }
            Iterator<Integer> it2 = value.f57262b.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
                serializedSize += AbstractC17995k.m23564g(iIntValue);
            }
            Iterator<Long> it3 = value.f57263c.iterator();
            while (it3.hasNext()) {
                it3.next().getClass();
                serializedSize += AbstractC17995k.m23565h(iIntValue);
            }
            Iterator<AbstractC17989h> it4 = value.f57264d.iterator();
            while (it4.hasNext()) {
                serializedSize += AbstractC17995k.m23560c(iIntValue, it4.next());
            }
            Iterator<C17954M0> it5 = value.f57265e.iterator();
            while (it5.hasNext()) {
                serializedSize += it5.next().getSerializedSize() + (AbstractC17995k.m23574q(iIntValue) * 2);
            }
            i10 += serializedSize;
        }
        return i10;
    }

    public final int hashCode() {
        TreeMap<Integer, b> treeMap = this.f57258a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return treeMap.hashCode();
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a newBuilderForType() {
        return new a();
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a toBuilder() {
        a aVar = new a();
        aVar.m23320g(this);
        return aVar;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17995k.f57373b;
            AbstractC17995k.b bVar = new AbstractC17995k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.m23610V() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final AbstractC17989h toByteString() {
        try {
            int serializedSize = getSerializedSize();
            AbstractC17989h.h hVar = AbstractC17989h.f57332b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC17995k.f57373b;
            AbstractC17995k.b bVar = new AbstractC17995k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.m23610V() == 0) {
                return new AbstractC17989h.h(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public final String toString() {
        Logger logger = C17942G0.f57163a;
        C17942G0.c.f57166b.getClass();
        try {
            StringBuilder sb2 = new StringBuilder();
            C17942G0.c.m23231e(this, new C17942G0.d(sb2));
            return sb2.toString();
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (Map.Entry<Integer, b> entry : this.f57258a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<Long> it = value.f57261a.iterator();
            while (it.hasNext()) {
                abstractC17995k.mo23598T(iIntValue, it.next().longValue());
            }
            Iterator<Integer> it2 = value.f57262b.iterator();
            while (it2.hasNext()) {
                abstractC17995k.mo23581C(iIntValue, it2.next().intValue());
            }
            Iterator<Long> it3 = value.f57263c.iterator();
            while (it3.hasNext()) {
                abstractC17995k.mo23583E(iIntValue, it3.next().longValue());
            }
            Iterator<AbstractC17989h> it4 = value.f57264d.iterator();
            while (it4.hasNext()) {
                abstractC17995k.mo23604z(iIntValue, it4.next());
            }
            for (C17954M0 c17954m0 : value.f57265e) {
                abstractC17995k.mo23595Q(iIntValue, 3);
                c17954m0.writeTo(abstractC17995k);
                abstractC17995k.mo23595Q(iIntValue, 4);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.M0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC17988g0.a {

        /* JADX INFO: renamed from: a */
        public final TreeMap<Integer, b.a> f57259a = new TreeMap<>();

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C17954M0 build() {
            TreeMap<Integer, b.a> treeMap = this.f57259a;
            if (treeMap.isEmpty()) {
                return C17954M0.f57256b;
            }
            TreeMap treeMap2 = new TreeMap();
            for (Map.Entry<Integer, b.a> entry : treeMap.entrySet()) {
                treeMap2.put(entry.getKey(), entry.getValue().m23326c());
            }
            return new C17954M0(treeMap2);
        }

        /* JADX INFO: renamed from: b */
        public final b.a m23316b(int i10) {
            if (i10 == 0) {
                return null;
            }
            TreeMap<Integer, b.a> treeMap = this.f57259a;
            b.a aVar = treeMap.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            int i11 = b.f57260f;
            b.a aVar2 = new b.a();
            treeMap.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17988g0 buildPartial() {
            return build();
        }

        /* JADX INFO: renamed from: c */
        public final void m23317c(int i10, b bVar) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(i10 + " is not a valid field number.");
            }
            TreeMap<Integer, b.a> treeMap = this.f57259a;
            if (treeMap.containsKey(Integer.valueOf(i10))) {
                m23316b(i10).m23328e(bVar);
                return;
            }
            if (i10 <= 0) {
                throw new IllegalArgumentException(i10 + " is not a valid field number.");
            }
            Integer numValueOf = Integer.valueOf(i10);
            int i11 = b.f57260f;
            b.a aVar = new b.a();
            aVar.m23328e(bVar);
            treeMap.put(numValueOf, aVar);
        }

        public final Object clone() throws CloneNotSupportedException {
            C17954M0 c17954m0 = C17954M0.f57256b;
            a aVar = new a();
            for (Map.Entry<Integer, b.a> entry : this.f57259a.entrySet()) {
                aVar.f57259a.put(entry.getKey(), entry.getValue().clone());
            }
            return aVar;
        }

        /* JADX INFO: renamed from: e */
        public final boolean m23318e(int i10, AbstractC17991i abstractC17991i) throws IOException {
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                m23316b(i11).m23325b(abstractC17991i.mo23481u());
                return true;
            }
            if (i12 == 1) {
                b.a aVarM23316b = m23316b(i11);
                long jMo23477q = abstractC17991i.mo23477q();
                b bVar = aVarM23316b.f57266a;
                if (bVar.f57263c == null) {
                    bVar.f57263c = new ArrayList();
                }
                aVarM23316b.f57266a.f57263c.add(Long.valueOf(jMo23477q));
                return true;
            }
            if (i12 == 2) {
                m23316b(i11).m23324a(abstractC17991i.mo23473m());
                return true;
            }
            if (i12 == 3) {
                C17954M0 c17954m0 = C17954M0.f57256b;
                a aVar = new a();
                abstractC17991i.mo23479s(i11, aVar, C18017v.f57965h);
                b.a aVarM23316b2 = m23316b(i11);
                C17954M0 c17954m0Build = aVar.build();
                b bVar2 = aVarM23316b2.f57266a;
                if (bVar2.f57265e == null) {
                    bVar2.f57265e = new ArrayList();
                }
                aVarM23316b2.f57266a.f57265e.add(c17954m0Build);
                return true;
            }
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw C17951L.m23286d();
            }
            b.a aVarM23316b3 = m23316b(i11);
            int iMo23476p = abstractC17991i.mo23476p();
            b bVar3 = aVarM23316b3.f57266a;
            if (bVar3.f57262b == null) {
                bVar3.f57262b = new ArrayList();
            }
            aVarM23316b3.f57266a.f57262b.add(Integer.valueOf(iMo23476p));
            return true;
        }

        /* JADX INFO: renamed from: f */
        public final void m23319f(AbstractC17991i abstractC17991i) throws IOException {
            int iMo23461F;
            do {
                iMo23461F = abstractC17991i.mo23461F();
                if (iMo23461F == 0) {
                    return;
                }
            } while (m23318e(iMo23461F, abstractC17991i));
        }

        /* JADX INFO: renamed from: g */
        public final void m23320g(C17954M0 c17954m0) {
            if (c17954m0 != C17954M0.f57256b) {
                for (Map.Entry<Integer, b> entry : c17954m0.f57258a.entrySet()) {
                    m23317c(entry.getKey().intValue(), entry.getValue());
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public final void m23321h(int i10, int i11) {
            if (i10 > 0) {
                m23316b(i10).m23325b(i11);
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid field number.");
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a
        public final InterfaceC17988g0.a mergeFrom(byte[] bArr) throws C17951L {
            try {
                AbstractC17991i.a aVarM23453h = AbstractC17991i.m23453h(bArr, 0, bArr.length, false);
                m23319f(aVarM23453h);
                aVarM23453h.mo23465a(0);
                return this;
            } catch (C17951L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e11);
            }
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a
        public final InterfaceC17988g0.a mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            m23319f(abstractC17991i);
            return this;
        }
    }
}
