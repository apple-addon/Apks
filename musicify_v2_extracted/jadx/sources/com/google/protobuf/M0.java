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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class M0 implements InterfaceC4889g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final M0 f55778b = new M0(new TreeMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f55779c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap<Integer, b> f55780a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f55782f = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public List<Long> f55783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<Integer> f55784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<Long> f55785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public List<AbstractC4890h> f55786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public List<M0> f55787e;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public b f55788a = new b();

            public final void a(AbstractC4890h abstractC4890h) {
                b bVar = this.f55788a;
                if (bVar.f55786d == null) {
                    bVar.f55786d = new ArrayList();
                }
                this.f55788a.f55786d.add(abstractC4890h);
            }

            public final void b(long j10) {
                b bVar = this.f55788a;
                if (bVar.f55783a == null) {
                    bVar.f55783a = new ArrayList();
                }
                this.f55788a.f55783a.add(Long.valueOf(j10));
            }

            public final b c() {
                b bVar = new b();
                if (this.f55788a.f55783a == null) {
                    bVar.f55783a = Collections.EMPTY_LIST;
                } else {
                    bVar.f55783a = Collections.unmodifiableList(new ArrayList(this.f55788a.f55783a));
                }
                if (this.f55788a.f55784b == null) {
                    bVar.f55784b = Collections.EMPTY_LIST;
                } else {
                    bVar.f55784b = Collections.unmodifiableList(new ArrayList(this.f55788a.f55784b));
                }
                if (this.f55788a.f55785c == null) {
                    bVar.f55785c = Collections.EMPTY_LIST;
                } else {
                    bVar.f55785c = Collections.unmodifiableList(new ArrayList(this.f55788a.f55785c));
                }
                if (this.f55788a.f55786d == null) {
                    bVar.f55786d = Collections.EMPTY_LIST;
                } else {
                    bVar.f55786d = Collections.unmodifiableList(new ArrayList(this.f55788a.f55786d));
                }
                if (this.f55788a.f55787e == null) {
                    bVar.f55787e = Collections.EMPTY_LIST;
                    return bVar;
                }
                bVar.f55787e = Collections.unmodifiableList(new ArrayList(this.f55788a.f55787e));
                return bVar;
            }

            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public final a clone() {
                b bVar = new b();
                if (this.f55788a.f55783a == null) {
                    bVar.f55783a = null;
                } else {
                    bVar.f55783a = new ArrayList(this.f55788a.f55783a);
                }
                if (this.f55788a.f55784b == null) {
                    bVar.f55784b = null;
                } else {
                    bVar.f55784b = new ArrayList(this.f55788a.f55784b);
                }
                if (this.f55788a.f55785c == null) {
                    bVar.f55785c = null;
                } else {
                    bVar.f55785c = new ArrayList(this.f55788a.f55785c);
                }
                if (this.f55788a.f55786d == null) {
                    bVar.f55786d = null;
                } else {
                    bVar.f55786d = new ArrayList(this.f55788a.f55786d);
                }
                if (this.f55788a.f55787e == null) {
                    bVar.f55787e = null;
                } else {
                    bVar.f55787e = new ArrayList(this.f55788a.f55787e);
                }
                a aVar = new a();
                aVar.f55788a = bVar;
                return aVar;
            }

            public final void e(b bVar) {
                if (!bVar.f55783a.isEmpty()) {
                    b bVar2 = this.f55788a;
                    if (bVar2.f55783a == null) {
                        bVar2.f55783a = new ArrayList();
                    }
                    this.f55788a.f55783a.addAll(bVar.f55783a);
                }
                if (!bVar.f55784b.isEmpty()) {
                    b bVar3 = this.f55788a;
                    if (bVar3.f55784b == null) {
                        bVar3.f55784b = new ArrayList();
                    }
                    this.f55788a.f55784b.addAll(bVar.f55784b);
                }
                if (!bVar.f55785c.isEmpty()) {
                    b bVar4 = this.f55788a;
                    if (bVar4.f55785c == null) {
                        bVar4.f55785c = new ArrayList();
                    }
                    this.f55788a.f55785c.addAll(bVar.f55785c);
                }
                if (!bVar.f55786d.isEmpty()) {
                    b bVar5 = this.f55788a;
                    if (bVar5.f55786d == null) {
                        bVar5.f55786d = new ArrayList();
                    }
                    this.f55788a.f55786d.addAll(bVar.f55786d);
                }
                if (bVar.f55787e.isEmpty()) {
                    return;
                }
                b bVar6 = this.f55788a;
                if (bVar6.f55787e == null) {
                    bVar6.f55787e = new ArrayList();
                }
                this.f55788a.f55787e.addAll(bVar.f55787e);
            }
        }

        static {
            new a().c();
        }

        public static void a(b bVar, int i10, U0 u9) throws IOException {
            bVar.getClass();
            C4898l c4898l = (C4898l) u9;
            c4898l.getClass();
            if (U0.a.ASCENDING != U0.a.DESCENDING) {
                Iterator<AbstractC4890h> it = bVar.f55786d.iterator();
                while (it.hasNext()) {
                    c4898l.o(i10, it.next());
                }
            } else {
                List<AbstractC4890h> list = bVar.f55786d;
                ListIterator<AbstractC4890h> listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    c4898l.o(i10, listIterator.previous());
                }
            }
        }

        public final void b(int i10, U0 u9) throws IOException {
            AbstractC4896k abstractC4896k;
            C4898l c4898l = (C4898l) u9;
            c4898l.m(i10, this.f55783a, false);
            c4898l.f(i10, this.f55784b, false);
            c4898l.h(i10, this.f55785c, false);
            List<AbstractC4890h> list = this.f55786d;
            int i11 = 0;
            while (true) {
                int size = list.size();
                abstractC4896k = c4898l.f55908a;
                if (i11 >= size) {
                    break;
                }
                abstractC4896k.z(i10, list.get(i11));
                i11++;
            }
            for (int i12 = 0; i12 < this.f55787e.size(); i12++) {
                abstractC4896k.Q(i10, 3);
                this.f55787e.get(i12).c(c4898l);
                abstractC4896k.Q(i10, 4);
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
            return Arrays.equals(new Object[]{this.f55783a, this.f55784b, this.f55785c, this.f55786d, this.f55787e}, new Object[]{bVar.f55783a, bVar.f55784b, bVar.f55785c, bVar.f55786d, bVar.f55787e});
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f55783a, this.f55784b, this.f55785c, this.f55786d, this.f55787e});
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4880c<M0> {
        @Override // com.google.protobuf.InterfaceC4912s0
        public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            a aVar = new a();
            try {
                aVar.f(abstractC4892i);
                return aVar.build();
            } catch (L e10) {
                e10.f55777a = aVar.build();
                throw e10;
            } catch (IOException e11) {
                L l = new L(e11);
                l.f55777a = aVar.build();
                throw l;
            }
        }
    }

    public M0(TreeMap<Integer, b> treeMap) {
        this.f55780a = treeMap;
    }

    public final int a() {
        int i10 = 0;
        for (Map.Entry<Integer, b> entry : this.f55780a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<AbstractC4890h> it = value.f55786d.iterator();
            int iC = 0;
            while (it.hasNext()) {
                iC += AbstractC4896k.c(3, it.next()) + AbstractC4896k.r(2, iIntValue) + (AbstractC4896k.q(1) * 2);
            }
            i10 += iC;
        }
        return i10;
    }

    public final void b(AbstractC4896k abstractC4896k) throws IOException {
        for (Map.Entry<Integer, b> entry : this.f55780a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<AbstractC4890h> it = value.f55786d.iterator();
            while (it.hasNext()) {
                abstractC4896k.N(iIntValue, it.next());
            }
        }
    }

    public final void c(U0 u9) throws IOException {
        ((C4898l) u9).getClass();
        U0.a aVar = U0.a.ASCENDING;
        U0.a aVar2 = U0.a.DESCENDING;
        TreeMap<Integer, b> treeMap = this.f55780a;
        if (aVar == aVar2) {
            for (Map.Entry<Integer, b> entry : treeMap.descendingMap().entrySet()) {
                entry.getValue().b(entry.getKey().intValue(), u9);
            }
            return;
        }
        for (Map.Entry<Integer, b> entry2 : treeMap.entrySet()) {
            entry2.getValue().b(entry2.getKey().intValue(), u9);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof M0) {
            return this.f55780a.equals(((M0) obj).f55780a);
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC4889g0 getDefaultInstanceForType() {
        return f55778b;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final InterfaceC4912s0 getParserForType() {
        return f55779c;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
        TreeMap<Integer, b> treeMap = this.f55780a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        int i10 = 0;
        for (Map.Entry<Integer, b> entry : treeMap.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<Long> it = value.f55783a.iterator();
            int serializedSize = 0;
            while (it.hasNext()) {
                serializedSize += AbstractC4896k.t(iIntValue, it.next().longValue());
            }
            Iterator<Integer> it2 = value.f55784b.iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
                serializedSize += AbstractC4896k.g(iIntValue);
            }
            Iterator<Long> it3 = value.f55785c.iterator();
            while (it3.hasNext()) {
                it3.next().getClass();
                serializedSize += AbstractC4896k.h(iIntValue);
            }
            Iterator<AbstractC4890h> it4 = value.f55786d.iterator();
            while (it4.hasNext()) {
                serializedSize += AbstractC4896k.c(iIntValue, it4.next());
            }
            Iterator<M0> it5 = value.f55787e.iterator();
            while (it5.hasNext()) {
                serializedSize += it5.next().getSerializedSize() + (AbstractC4896k.q(iIntValue) * 2);
            }
            i10 += serializedSize;
        }
        return i10;
    }

    public final int hashCode() {
        TreeMap<Integer, b> treeMap = this.f55780a;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return treeMap.hashCode();
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a newBuilderForType() {
        return new a();
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a toBuilder() {
        a aVar = new a();
        aVar.g(this);
        return aVar;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final byte[] toByteArray() {
        try {
            int serializedSize = getSerializedSize();
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4896k.f55893b;
            AbstractC4896k.b bVar = new AbstractC4896k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.V() == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final AbstractC4890h toByteString() {
        try {
            int serializedSize = getSerializedSize();
            AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
            byte[] bArr = new byte[serializedSize];
            Logger logger = AbstractC4896k.f55893b;
            AbstractC4896k.b bVar = new AbstractC4896k.b(bArr, serializedSize);
            writeTo(bVar);
            if (bVar.V() == 0) {
                return new AbstractC4890h.C0647h(bArr);
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e10) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e10);
        }
    }

    public final String toString() {
        Logger logger = G0.f55686a;
        G0.c.f55689b.getClass();
        try {
            StringBuilder sb2 = new StringBuilder();
            G0.c.e(this, new G0.d(sb2));
            return sb2.toString();
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (Map.Entry<Integer, b> entry : this.f55780a.entrySet()) {
            b value = entry.getValue();
            int iIntValue = entry.getKey().intValue();
            Iterator<Long> it = value.f55783a.iterator();
            while (it.hasNext()) {
                abstractC4896k.T(iIntValue, it.next().longValue());
            }
            Iterator<Integer> it2 = value.f55784b.iterator();
            while (it2.hasNext()) {
                abstractC4896k.C(iIntValue, it2.next().intValue());
            }
            Iterator<Long> it3 = value.f55785c.iterator();
            while (it3.hasNext()) {
                abstractC4896k.E(iIntValue, it3.next().longValue());
            }
            Iterator<AbstractC4890h> it4 = value.f55786d.iterator();
            while (it4.hasNext()) {
                abstractC4896k.z(iIntValue, it4.next());
            }
            for (M0 m10 : value.f55787e) {
                abstractC4896k.Q(iIntValue, 3);
                m10.writeTo(abstractC4896k);
                abstractC4896k.Q(iIntValue, 4);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4889g0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TreeMap<Integer, b.a> f55781a = new TreeMap<>();

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final M0 build() {
            TreeMap<Integer, b.a> treeMap = this.f55781a;
            if (treeMap.isEmpty()) {
                return M0.f55778b;
            }
            TreeMap treeMap2 = new TreeMap();
            for (Map.Entry<Integer, b.a> entry : treeMap.entrySet()) {
                treeMap2.put(entry.getKey(), entry.getValue().c());
            }
            return new M0(treeMap2);
        }

        public final b.a b(int i10) {
            if (i10 == 0) {
                return null;
            }
            TreeMap<Integer, b.a> treeMap = this.f55781a;
            b.a aVar = treeMap.get(Integer.valueOf(i10));
            if (aVar != null) {
                return aVar;
            }
            int i11 = b.f55782f;
            b.a aVar2 = new b.a();
            treeMap.put(Integer.valueOf(i10), aVar2);
            return aVar2;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4889g0 buildPartial() {
            return build();
        }

        public final void c(int i10, b bVar) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(i10 + " is not a valid field number.");
            }
            TreeMap<Integer, b.a> treeMap = this.f55781a;
            if (treeMap.containsKey(Integer.valueOf(i10))) {
                b(i10).e(bVar);
                return;
            }
            if (i10 <= 0) {
                throw new IllegalArgumentException(i10 + " is not a valid field number.");
            }
            Integer numValueOf = Integer.valueOf(i10);
            int i11 = b.f55782f;
            b.a aVar = new b.a();
            aVar.e(bVar);
            treeMap.put(numValueOf, aVar);
        }

        public final Object clone() throws CloneNotSupportedException {
            M0 m10 = M0.f55778b;
            a aVar = new a();
            for (Map.Entry<Integer, b.a> entry : this.f55781a.entrySet()) {
                aVar.f55781a.put(entry.getKey(), entry.getValue().clone());
            }
            return aVar;
        }

        public final boolean e(int i10, AbstractC4892i abstractC4892i) throws IOException {
            int i11 = i10 >>> 3;
            int i12 = i10 & 7;
            if (i12 == 0) {
                b(i11).b(abstractC4892i.u());
                return true;
            }
            if (i12 == 1) {
                b.a aVarB = b(i11);
                long jQ = abstractC4892i.q();
                b bVar = aVarB.f55788a;
                if (bVar.f55785c == null) {
                    bVar.f55785c = new ArrayList();
                }
                aVarB.f55788a.f55785c.add(Long.valueOf(jQ));
                return true;
            }
            if (i12 == 2) {
                b(i11).a(abstractC4892i.m());
                return true;
            }
            if (i12 == 3) {
                M0 m10 = M0.f55778b;
                a aVar = new a();
                abstractC4892i.s(i11, aVar, C4917v.f56468h);
                b.a aVarB2 = b(i11);
                M0 m0Build = aVar.build();
                b bVar2 = aVarB2.f55788a;
                if (bVar2.f55787e == null) {
                    bVar2.f55787e = new ArrayList();
                }
                aVarB2.f55788a.f55787e.add(m0Build);
                return true;
            }
            if (i12 == 4) {
                return false;
            }
            if (i12 != 5) {
                throw L.d();
            }
            b.a aVarB3 = b(i11);
            int iP = abstractC4892i.p();
            b bVar3 = aVarB3.f55788a;
            if (bVar3.f55784b == null) {
                bVar3.f55784b = new ArrayList();
            }
            aVarB3.f55788a.f55784b.add(Integer.valueOf(iP));
            return true;
        }

        public final void f(AbstractC4892i abstractC4892i) throws IOException {
            int iF;
            do {
                iF = abstractC4892i.F();
                if (iF == 0) {
                    return;
                }
            } while (e(iF, abstractC4892i));
        }

        public final void g(M0 m10) {
            if (m10 != M0.f55778b) {
                for (Map.Entry<Integer, b> entry : m10.f55780a.entrySet()) {
                    c(entry.getKey().intValue(), entry.getValue());
                }
            }
        }

        public final void h(int i10, int i11) {
            if (i10 > 0) {
                b(i10).b(i11);
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid field number.");
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public final InterfaceC4889g0.a mergeFrom(byte[] bArr) throws L {
            try {
                AbstractC4892i.a aVarH = AbstractC4892i.h(bArr, 0, bArr.length, false);
                f(aVarH);
                aVarH.a(0);
                return this;
            } catch (L e10) {
                throw e10;
            } catch (IOException e11) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e11);
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a
        public final InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            f(abstractC4892i);
            return this;
        }
    }
}
