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

/* JADX INFO: renamed from: com.google.protobuf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17975a extends AbstractC17977b implements InterfaceC17982d0 {
    protected int memoizedSize = -1;

    /* JADX INFO: renamed from: com.google.protobuf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<BuilderType extends a<BuilderType>> extends AbstractC17977b.a implements InterfaceC17982d0.a {
        public static C17950K0 newUninitializedMessageException(InterfaceC17982d0 interfaceC17982d0) {
            ArrayList<String> arrayList = new ArrayList();
            C17996k0.m23616b(interfaceC17982d0, "", arrayList);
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
            return new C17950K0(sb2.toString());
        }

        public void dispose() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        public List<String> findInitializationErrors() {
            ArrayList arrayList = new ArrayList();
            C17996k0.m23616b(this, "", arrayList);
            return arrayList;
        }

        public InterfaceC17982d0.a getFieldBuilder(C18007q.g gVar) {
            throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
        }

        public String getInitializationErrorString() {
            return C17996k0.m23615a(findInitializationErrors());
        }

        public C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
            throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
        }

        public InterfaceC17982d0.a getRepeatedFieldBuilder(C18007q.g gVar, int i10) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
        }

        public C17954M0.a getUnknownFieldSetBuilder() {
            C17954M0 unknownFields = getUnknownFields();
            C17954M0 c17954m0 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            aVar.m23320g(unknownFields);
            return aVar;
        }

        public boolean hasOneof(C18007q.k kVar) {
            throw new UnsupportedOperationException("hasOneof() is not implemented.");
        }

        public void markClean() {
            throw new IllegalStateException("Should be overridden by subclasses.");
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32848mergeFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (BuilderType) mergeFrom(abstractC17991i, (C18021x) C18017v.f57965h);
        }

        public void setUnknownFieldSetBuilder(C17954M0.a aVar) {
            setUnknownFields(aVar.build());
        }

        public String toString() {
            Logger logger = C17942G0.f57163a;
            return C17942G0.c.f57166b.m23234c(this);
        }

        @Override // 
        /* JADX INFO: renamed from: clearOneof */
        public BuilderType mo32333clearOneof(C18007q.k kVar) {
            throw new UnsupportedOperationException("clearOneof() is not implemented.");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.AbstractC17977b.a
        public BuilderType internalMergeFrom(AbstractC17977b abstractC17977b) {
            return (BuilderType) mergeFrom((InterfaceC17982d0) abstractC17977b);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeUnknownFields */
        public BuilderType mo32335mergeUnknownFields(C17954M0 c17954m0) {
            C17954M0 unknownFields = getUnknownFields();
            C17954M0 c17954m1 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            aVar.m23320g(unknownFields);
            aVar.m23320g(c17954m0);
            setUnknownFields(aVar.build());
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: clear */
        public BuilderType mo32332clear() {
            Iterator<Map.Entry<C18007q.g, Object>> it = getAllFields().entrySet().iterator();
            while (it.hasNext()) {
                clearField(it.next().getKey());
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public BuilderType mo32334clone() {
            throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
        }

        public BuilderType mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            return (BuilderType) mergeFrom(interfaceC17982d0, interfaceC17982d0.getAllFields());
        }

        public BuilderType mergeFrom(InterfaceC17982d0 interfaceC17982d0, Map<C18007q.g, Object> map) {
            if (interfaceC17982d0.getDescriptorForType() == getDescriptorForType()) {
                for (Map.Entry<C18007q.g, Object> entry : map.entrySet()) {
                    C18007q.g key = entry.getKey();
                    if (key.mo23196i()) {
                        Iterator it = ((List) entry.getValue()).iterator();
                        while (it.hasNext()) {
                            addRepeatedField(key, it.next());
                        }
                    } else if (key.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                        InterfaceC17982d0 interfaceC17982d1 = (InterfaceC17982d0) getField(key);
                        if (interfaceC17982d1 == interfaceC17982d1.getDefaultInstanceForType()) {
                            setField(key, entry.getValue());
                        } else {
                            setField(key, interfaceC17982d1.newBuilderForType().mergeFrom(interfaceC17982d1).mergeFrom((InterfaceC17982d0) entry.getValue()).build());
                        }
                    } else {
                        setField(key, entry.getValue());
                    }
                }
                mo32335mergeUnknownFields(interfaceC17982d0.getUnknownFields());
                return this;
            }
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
        }

        @Override // com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public BuilderType mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            abstractC17991i.getClass();
            C17954M0.a unknownFieldSetBuilder = getUnknownFieldSetBuilder();
            C17996k0.b bVar = new C17996k0.b(this);
            C18007q.b descriptorForType = getDescriptorForType();
            while (true) {
                int iMo23461F = abstractC17991i.mo23461F();
                if (iMo23461F == 0) {
                    break;
                }
                AbstractC17991i abstractC17991i2 = abstractC17991i;
                C18021x c18021x2 = c18021x;
                if (!C17996k0.m23618d(abstractC17991i2, unknownFieldSetBuilder, c18021x2, descriptorForType, bVar, iMo23461F)) {
                    break;
                }
                abstractC17991i = abstractC17991i2;
                c18021x = c18021x2;
            }
            if (unknownFieldSetBuilder != null) {
                setUnknownFieldSetBuilder(unknownFieldSetBuilder);
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17982d0.a
        public BuilderType mergeFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return (BuilderType) super.mergeFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32847mergeFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return (BuilderType) super.mo32847mergeFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public BuilderType mergeFrom(byte[] bArr) throws C17951L {
            return (BuilderType) super.mergeFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32844mergeFrom(byte[] bArr, int i10, int i11) throws C17951L {
            return (BuilderType) super.mo32844mergeFrom(bArr, i10, i11);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32851mergeFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return (BuilderType) super.mo32851mergeFrom(bArr, c18021x);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32845mergeFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
            return (BuilderType) super.mo32845mergeFrom(bArr, i10, i11, c18021x);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32849mergeFrom(InputStream inputStream) throws IOException {
            return (BuilderType) super.mo32849mergeFrom(inputStream);
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32850mergeFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (BuilderType) super.mo32850mergeFrom(inputStream, c18021x);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo23145a();
    }

    private static boolean compareBytes(Object obj, Object obj2) {
        return ((obj instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) obj, (byte[]) obj2) : toByteString(obj).equals(toByteString(obj2));
    }

    public static boolean compareFields(Map<C18007q.g, Object> map, Map<C18007q.g, Object> map2) {
        if (map.size() != map2.size()) {
            return false;
        }
        for (C18007q.g gVar : map.keySet()) {
            if (!map2.containsKey(gVar)) {
                return false;
            }
            Object obj = map.get(gVar);
            Object obj2 = map2.get(gVar);
            if (gVar.f57920g == C18007q.g.c.BYTES) {
                if (gVar.mo23196i()) {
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
            } else if (gVar.m23963s()) {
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
        return C17973Y.m23419h(convertMapEntryListToMap((List) obj), convertMapEntryListToMap((List) obj2));
    }

    private static Map convertMapEntryListToMap(List list) {
        if (list.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        InterfaceC17982d0 interfaceC17982d0 = (InterfaceC17982d0) it.next();
        C18007q.b descriptorForType = interfaceC17982d0.getDescriptorForType();
        C18007q.g gVarM23945p = descriptorForType.m23945p("key");
        C18007q.g gVarM23945p2 = descriptorForType.m23945p("value");
        Object field = interfaceC17982d0.getField(gVarM23945p2);
        if (field instanceof C18007q.f) {
            field = Integer.valueOf(((C18007q.f) field).f57910b.f57575c);
        }
        map.put(interfaceC17982d0.getField(gVarM23945p), field);
        while (it.hasNext()) {
            InterfaceC17982d0 interfaceC17982d1 = (InterfaceC17982d0) it.next();
            Object field2 = interfaceC17982d1.getField(gVarM23945p2);
            if (field2 instanceof C18007q.f) {
                field2 = Integer.valueOf(((C18007q.f) field2).f57910b.f57575c);
            }
            map.put(interfaceC17982d1.getField(gVarM23945p), field2);
        }
        return map;
    }

    @Deprecated
    public static int hashBoolean(boolean z10) {
        return z10 ? 1231 : 1237;
    }

    @Deprecated
    public static int hashEnum(C17949K.c cVar) {
        return cVar.getNumber();
    }

    @Deprecated
    public static int hashEnumList(List<? extends C17949K.c> list) {
        Iterator<? extends C17949K.c> it = list.iterator();
        int iHashEnum = 1;
        while (it.hasNext()) {
            iHashEnum = (iHashEnum * 31) + hashEnum(it.next());
        }
        return iHashEnum;
    }

    public static int hashFields(int i10, Map<C18007q.g, Object> map) {
        int i11;
        int iHashCode;
        for (Map.Entry<C18007q.g, Object> entry : map.entrySet()) {
            C18007q.g key = entry.getKey();
            Object value = entry.getValue();
            int i12 = (i10 * 37) + key.f57915b.f57604c;
            if (key.m23963s()) {
                i10 = (i12 * 53) + hashMapField(value);
            } else {
                if (key.f57920g != C18007q.g.c.ENUM) {
                    i11 = i12 * 53;
                    iHashCode = value.hashCode();
                } else if (key.mo23196i()) {
                    int i13 = i12 * 53;
                    Iterator it = ((List) value).iterator();
                    int number = 1;
                    while (it.hasNext()) {
                        number = (number * 31) + ((C17949K.c) it.next()).getNumber();
                    }
                    i10 = i13 + number;
                } else {
                    i11 = i12 * 53;
                    iHashCode = ((C17949K.c) value).getNumber();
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
        return C17973Y.m23416a(convertMapEntryListToMap((List) obj));
    }

    private static AbstractC17989h toByteString(Object obj) {
        if (!(obj instanceof byte[])) {
            return (AbstractC17989h) obj;
        }
        byte[] bArr = (byte[]) obj;
        AbstractC17989h.h hVar = AbstractC17989h.f57332b;
        return AbstractC17989h.m23435f(bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC17982d0)) {
            return false;
        }
        InterfaceC17982d0 interfaceC17982d0 = (InterfaceC17982d0) obj;
        return getDescriptorForType() == interfaceC17982d0.getDescriptorForType() && compareFields(getAllFields(), interfaceC17982d0.getAllFields()) && getUnknownFields().equals(interfaceC17982d0.getUnknownFields());
    }

    public List<String> findInitializationErrors() {
        ArrayList arrayList = new ArrayList();
        C17996k0.m23616b(this, "", arrayList);
        return arrayList;
    }

    public String getInitializationErrorString() {
        return C17996k0.m23615a(findInitializationErrors());
    }

    @Override // com.google.protobuf.AbstractC17977b
    public int getMemoizedSerializedSize() {
        return this.memoizedSize;
    }

    public C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
        throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23617c = C17996k0.m23617c(this, getAllFields());
        this.memoizedSize = iM23617c;
        return iM23617c;
    }

    public boolean hasOneof(C18007q.k kVar) {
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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
        for (C18007q.g gVar : getDescriptorForType().m23948s()) {
            if (gVar.m23966v() && !hasField(gVar)) {
                return false;
            }
        }
        for (Map.Entry<C18007q.g, Object> entry : getAllFields().entrySet()) {
            C18007q.g key = entry.getKey();
            if (key.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                if (key.mo23196i()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC17982d0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (!((InterfaceC17982d0) entry.getValue()).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    public InterfaceC17982d0.a newBuilderForType(b bVar) {
        throw new UnsupportedOperationException("Nested builder is not supported for this type.");
    }

    @Override // com.google.protobuf.AbstractC17977b
    public C17950K0 newUninitializedMessageException() {
        return a.newUninitializedMessageException((InterfaceC17982d0) this);
    }

    @Override // com.google.protobuf.AbstractC17977b
    public void setMemoizedSerializedSize(int i10) {
        this.memoizedSize = i10;
    }

    public final String toString() {
        Logger logger = C17942G0.f57163a;
        return C17942G0.c.f57166b.m23234c(this);
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        C17996k0.m23620f(this, getAllFields(), abstractC17995k);
    }
}
