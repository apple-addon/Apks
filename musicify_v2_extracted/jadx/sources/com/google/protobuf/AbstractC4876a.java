package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4876a extends AbstractC4878b implements InterfaceC4883d0 {
    protected int memoizedSize = -1;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0645a<BuilderType extends AbstractC0645a<BuilderType>> extends AbstractC4878b.a implements InterfaceC4883d0.a {
        public static K0 newUninitializedMessageException(InterfaceC4883d0 interfaceC4883d0) {
            ArrayList<String> arrayList = new ArrayList();
            C4897k0.b(interfaceC4883d0, "", arrayList);
            StringBuilder sb2 = new StringBuilder("Message missing required fields: ");
            boolean z10 = true;
            for (String str : arrayList) {
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(", ");
                }
                sb2.append(str);
            }
            return new K0(sb2.toString());
        }

        public void dispose() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        public List<String> findInitializationErrors() {
            ArrayList arrayList = new ArrayList();
            C4897k0.b(this, "", arrayList);
            return arrayList;
        }

        public InterfaceC4883d0.a getFieldBuilder(C4908q.g gVar) {
            throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        public String getInitializationErrorString() {
            return C4897k0.a(findInitializationErrors());
        }

        public C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
            throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
        }

        public InterfaceC4883d0.a getRepeatedFieldBuilder(C4908q.g gVar, int i10) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        public M0.a getUnknownFieldSetBuilder() {
            M0 unknownFields = getUnknownFields();
            M0 m10 = M0.f55778b;
            M0.a aVar = new M0.a();
            aVar.g(unknownFields);
            return aVar;
        }

        public boolean hasOneof(C4908q.k kVar) {
            throw new UnsupportedOperationException("hasOneof() is not implemented.");
        }

        public void markClean() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo545mergeFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (BuilderType) mergeFrom(abstractC4892i, (C4919x) C4917v.f56468h);
        }

        public void setUnknownFieldSetBuilder(M0.a aVar) {
            setUnknownFields(aVar.build());
        }

        public String toString() {
            Logger logger = G0.f55686a;
            return G0.c.f55689b.c(this);
        }

        @Override // 
        /* JADX INFO: renamed from: clearOneof */
        public BuilderType mo28clearOneof(C4908q.k kVar) {
            throw new UnsupportedOperationException("clearOneof() is not implemented.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType internalMergeFrom(AbstractC4878b abstractC4878b) {
            return (BuilderType) mergeFrom((InterfaceC4883d0) abstractC4878b);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeUnknownFields */
        public BuilderType mo30mergeUnknownFields(M0 m10) {
            M0 unknownFields = getUnknownFields();
            M0 m11 = M0.f55778b;
            M0.a aVar = new M0.a();
            aVar.g(unknownFields);
            aVar.g(m10);
            setUnknownFields(aVar.build());
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: clear */
        public BuilderType mo27clear() {
            Iterator<Map.Entry<C4908q.g, Object>> it = getAllFields().entrySet().iterator();
            while (it.hasNext()) {
                clearField(it.next().getKey());
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public BuilderType mo29clone() {
            throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        public BuilderType mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            return (BuilderType) mergeFrom(interfaceC4883d0, interfaceC4883d0.getAllFields());
        }

        public BuilderType mergeFrom(InterfaceC4883d0 interfaceC4883d0, Map<C4908q.g, Object> map) {
            if (interfaceC4883d0.getDescriptorForType() == getDescriptorForType()) {
                for (Map.Entry<C4908q.g, Object> entry : map.entrySet()) {
                    C4908q.g key = entry.getKey();
                    if (key.i()) {
                        Iterator it = ((List) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            addRepeatedField(key, it.next());
                        }
                    } else if (key.f56424g.e() == C4908q.g.b.MESSAGE) {
                        InterfaceC4883d0 interfaceC4883d1 = (InterfaceC4883d0) getField(key);
                        if (interfaceC4883d1 == interfaceC4883d1.getDefaultInstanceForType()) {
                            setField(key, entry.getValue());
                        } else {
                            setField(key, interfaceC4883d1.newBuilderForType().mergeFrom(interfaceC4883d1).mergeFrom((InterfaceC4883d0) entry.getValue()).build());
                        }
                    } else {
                        setField(key, entry.getValue());
                    }
                }
                mo30mergeUnknownFields(interfaceC4883d0.getUnknownFields());
                return this;
            }
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            abstractC4892i.getClass();
            M0.a unknownFieldSetBuilder = getUnknownFieldSetBuilder();
            C4897k0.b bVar = new C4897k0.b(this);
            C4908q.b descriptorForType = getDescriptorForType();
            while (true) {
                int iF = abstractC4892i.F();
                if (iF == 0) {
                    break;
                }
                AbstractC4892i abstractC4892i2 = abstractC4892i;
                C4919x c4919x2 = c4919x;
                if (!C4897k0.d(abstractC4892i2, unknownFieldSetBuilder, c4919x2, descriptorForType, bVar, iF)) {
                    break;
                }
                abstractC4892i = abstractC4892i2;
                c4919x = c4919x2;
            }
            if (unknownFieldSetBuilder != null) {
                setUnknownFieldSetBuilder(unknownFieldSetBuilder);
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4883d0.a
        public BuilderType mergeFrom(AbstractC4890h abstractC4890h) throws L {
            return (BuilderType) super.mergeFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo544mergeFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return (BuilderType) super.mo544mergeFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(byte[] bArr) throws L {
            return (BuilderType) super.mergeFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo541mergeFrom(byte[] bArr, int i10, int i11) throws L {
            return (BuilderType) super.mo541mergeFrom(bArr, i10, i11);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo548mergeFrom(byte[] bArr, C4919x c4919x) throws L {
            return (BuilderType) super.mo548mergeFrom(bArr, c4919x);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo542mergeFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
            return (BuilderType) super.mo542mergeFrom(bArr, i10, i11, c4919x);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo546mergeFrom(InputStream inputStream) throws IOException {
            return (BuilderType) super.mo546mergeFrom(inputStream);
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo547mergeFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (BuilderType) super.mo547mergeFrom(inputStream, c4919x);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    private static boolean compareBytes(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : toByteString(obj).equals(toByteString(obj2));
    }

    public static boolean compareFields(Map<C4908q.g, Object> map, Map<C4908q.g, Object> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (C4908q.g gVar : map.keySet()) {
            if (!map2.containsKey(gVar)) {
                return false;
            }
            Object obj = map.get(gVar);
            Object obj2 = map2.get(gVar);
            if (gVar.f56424g == C4908q.g.c.BYTES) {
                if (gVar.i()) {
                    List list = (List) obj;
                    List list2 = (List) obj2;
                    if (list.size() != list2.size()) {
                        return false;
                    }
                    for (int i10 = 0; i10 < list.size(); i10++) {
                        if (!compareBytes(list.get(i10), list2.get(i10))) {
                            return false;
                        }
                    }
                } else if (!compareBytes(obj, obj2)) {
                    return false;
                }
            } else if (gVar.s()) {
                if (!compareMapField(obj, obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean compareMapField(Object obj, Object obj2) {
        return Y.h(convertMapEntryListToMap((List) obj), convertMapEntryListToMap((List) obj2));
    }

    private static Map convertMapEntryListToMap(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        InterfaceC4883d0 interfaceC4883d0 = (InterfaceC4883d0) it.next();
        C4908q.b descriptorForType = interfaceC4883d0.getDescriptorForType();
        C4908q.g gVarP = descriptorForType.p("key");
        C4908q.g gVarP2 = descriptorForType.p("value");
        Object field = interfaceC4883d0.getField(gVarP2);
        if (field instanceof C4908q.f) {
            field = Integer.valueOf(((C4908q.f) field).f56414b.f56090c);
        }
        map.put(interfaceC4883d0.getField(gVarP), field);
        while (it.hasNext()) {
            InterfaceC4883d0 interfaceC4883d1 = (InterfaceC4883d0) it.next();
            Object field2 = interfaceC4883d1.getField(gVarP2);
            if (field2 instanceof C4908q.f) {
                field2 = Integer.valueOf(((C4908q.f) field2).f56414b.f56090c);
            }
            map.put(interfaceC4883d1.getField(gVarP), field2);
        }
        return map;
    }

    @Deprecated
    public static int hashBoolean(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    @Deprecated
    public static int hashEnum(K.c cVar) {
        return cVar.getNumber();
    }

    @Deprecated
    public static int hashEnumList(List<? extends K.c> list) {
        Iterator<? extends K.c> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashFields(int i10, Map<C4908q.g, Object> map) {
        int i11;
        int iHashCode;
        for (Map.Entry<C4908q.g, Object> entry : map.entrySet()) {
            C4908q.g key = entry.getKey();
            Object value = entry.getValue();
            int i12 = (i10 * 37) + key.f56419b.f56119c;
            if (key.s()) {
                i10 = (i12 * 53) + hashMapField(value);
            } else {
                if (key.f56424g != C4908q.g.c.ENUM) {
                    i11 = i12 * 53;
                    iHashCode = value.hashCode();
                } else if (key.i()) {
                    int i13 = i12 * 53;
                    Iterator it = ((List) value).iterator();
                    int number = 1;
                    while (it.hasNext()) {
                        number = (number * 31) + ((K.c) it.next()).getNumber();
                    }
                    i10 = i13 + number;
                } else {
                    i11 = i12 * 53;
                    iHashCode = ((K.c) value).getNumber();
                }
                i10 = iHashCode + i11;
            }
        }
        return i10;
    }

    @Deprecated
    public static int hashLong(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    private static int hashMapField(Object obj) {
        return Y.a(convertMapEntryListToMap((List) obj));
    }

    private static AbstractC4890h toByteString(Object obj) {
        if (!(obj instanceof byte[])) {
            return (AbstractC4890h) obj;
        }
        byte[] bArr = (byte[]) obj;
        AbstractC4890h.C0647h c0647h = AbstractC4890h.f55854b;
        return AbstractC4890h.f(bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC4883d0)) {
            return false;
        }
        InterfaceC4883d0 interfaceC4883d0 = (InterfaceC4883d0) obj;
        return getDescriptorForType() == interfaceC4883d0.getDescriptorForType() && compareFields(getAllFields(), interfaceC4883d0.getAllFields()) && getUnknownFields().equals(interfaceC4883d0.getUnknownFields());
    }

    public List<String> findInitializationErrors() {
        ArrayList arrayList = new ArrayList();
        C4897k0.b(this, "", arrayList);
        return arrayList;
    }

    public String getInitializationErrorString() {
        return C4897k0.a(findInitializationErrors());
    }

    @Override // com.google.protobuf.AbstractC4878b
    public int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    public C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
        throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iC = C4897k0.c(this, getAllFields());
        this.memoizedSize = iC;
        return iC;
    }

    public boolean hasOneof(C4908q.k kVar) {
        throw new UnsupportedOperationException("hasOneof() is not implemented.");
    }

    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getUnknownFields().hashCode() + (hashFields(getDescriptorForType().hashCode() + 779, getAllFields()) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
        for (C4908q.g gVar : getDescriptorForType().s()) {
            if (gVar.v() && !hasField(gVar)) {
                return false;
            }
        }
        for (Map.Entry<C4908q.g, Object> entry : getAllFields().entrySet()) {
            C4908q.g key = entry.getKey();
            if (key.f56424g.e() == C4908q.g.b.MESSAGE) {
                if (key.i()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC4883d0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (!((InterfaceC4883d0) entry.getValue()).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public InterfaceC4883d0.a newBuilderForType(b bVar) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.protobuf.AbstractC4878b
    public K0 newUninitializedMessageException() {
        return AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) this);
    }

    @Override // com.google.protobuf.AbstractC4878b
    public void setMemoizedSerializedSize(int i10) {
        this.memoizedSize = i10;
    }

    public final String toString() {
        Logger logger = G0.f55686a;
        return G0.c.f55689b.c(this);
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        C4897k0.f(this, getAllFields(), abstractC4896k);
    }
}
