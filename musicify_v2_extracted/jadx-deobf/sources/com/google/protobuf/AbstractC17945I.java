package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p000A.C0001b;
import p118F9.C1364j;

/* JADX INFO: renamed from: com.google.protobuf.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17945I extends AbstractC17975a implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected C17954M0 unknownFields;

    /* JADX INFO: renamed from: com.google.protobuf.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC17975a.b f57181a;

        public a(AbstractC17975a.b bVar) {
            this.f57181a = bVar;
        }

        @Override // com.google.protobuf.AbstractC17975a.b
        /* JADX INFO: renamed from: a */
        public final void mo23145a() {
            this.f57181a.mo23145a();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<BuilderType extends b<BuilderType>> extends AbstractC17975a.a<BuilderType> {
        private c builderParent;
        private boolean isClean;
        private b<BuilderType>.a meAsParent;
        private Object unknownFieldsOrBuilder;

        /* JADX INFO: renamed from: com.google.protobuf.I$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements c {
            public a() {
            }

            @Override // com.google.protobuf.AbstractC17975a.b
            /* JADX INFO: renamed from: a */
            public final void mo23145a() {
                b.this.onChanged();
            }
        }

        public b() {
            this(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<C18007q.g, Object> getAllFieldsMutable() {
            TreeMap treeMap = new TreeMap();
            List<C18007q.g> listM23948s = internalGetFieldAccessorTable().f57185a.m23948s();
            int i10 = 0;
            while (i10 < listM23948s.size()) {
                C18007q.g oneofFieldDescriptor = listM23948s.get(i10);
                C18007q.k kVar = oneofFieldDescriptor.f57923k;
                if (kVar != null) {
                    i10 += kVar.f57941f - 1;
                    if (hasOneof(kVar)) {
                        oneofFieldDescriptor = getOneofFieldDescriptor(kVar);
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    }
                } else if (oneofFieldDescriptor.mo23196i()) {
                    List list = (List) getField(oneofFieldDescriptor);
                    if (!list.isEmpty()) {
                        treeMap.put(oneofFieldDescriptor, list);
                    }
                } else if (hasField(oneofFieldDescriptor)) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
                i10++;
            }
            return treeMap;
        }

        private BuilderType setUnknownFieldsInternal(C17954M0 c17954m0) {
            this.unknownFieldsOrBuilder = c17954m0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo32332clear() {
            this.unknownFieldsOrBuilder = C17954M0.f57256b;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public void dispose() {
            this.builderParent = null;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public Map<C18007q.g, Object> getAllFields() {
            return Collections.unmodifiableMap(getAllFieldsMutable());
        }

        public C18007q.b getDescriptorForType() {
            return internalGetFieldAccessorTable().f57185a;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public Object getField(C18007q.g gVar) {
            Object objMo23271o = f.m23255b(internalGetFieldAccessorTable(), gVar).mo23271o(this);
            return gVar.mo23196i() ? Collections.unmodifiableList((List) objMo23271o) : objMo23271o;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public InterfaceC17982d0.a getFieldBuilder(C18007q.g gVar) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23264h(this);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
            f.c cVarM23254a = f.m23254a(internalGetFieldAccessorTable(), kVar);
            C18007q.g gVar = cVarM23254a.f57196e;
            if (gVar != null) {
                if (hasField(gVar)) {
                    return gVar;
                }
                return null;
            }
            int number = ((C17949K.c) AbstractC17945I.invokeOrDie(cVarM23254a.f57194c, this, new Object[0])).getNumber();
            if (number > 0) {
                return cVarM23254a.f57192a.m23946q(number);
            }
            return null;
        }

        public c getParentForChildren() {
            if (this.meAsParent == null) {
                this.meAsParent = new a();
            }
            return this.meAsParent;
        }

        public Object getRepeatedField(C18007q.g gVar, int i10) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23270n(this, i10);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public InterfaceC17982d0.a getRepeatedFieldBuilder(C18007q.g gVar, int i10) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23257a(this, i10);
        }

        public int getRepeatedFieldCount(C18007q.g gVar) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23259c(this);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public C17954M0.a getUnknownFieldSetBuilder() {
            Object obj = this.unknownFieldsOrBuilder;
            if (obj instanceof C17954M0) {
                C17954M0 c17954m0 = (C17954M0) obj;
                c17954m0.getClass();
                C17954M0.a aVar = new C17954M0.a();
                aVar.m23320g(c17954m0);
                this.unknownFieldsOrBuilder = aVar;
            }
            onChanged();
            return (C17954M0.a) this.unknownFieldsOrBuilder;
        }

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            Object obj = this.unknownFieldsOrBuilder;
            return obj instanceof C17954M0 ? (C17954M0) obj : ((C17954M0.a) obj).build();
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public boolean hasField(C18007q.g gVar) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23272p(this);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public boolean hasOneof(C18007q.k kVar) {
            f.c cVarM23254a = f.m23254a(internalGetFieldAccessorTable(), kVar);
            C18007q.g gVar = cVarM23254a.f57196e;
            if (gVar != null) {
                return hasField(gVar);
            }
            return ((C17949K.c) AbstractC17945I.invokeOrDie(cVarM23254a.f57194c, this, new Object[0])).getNumber() != 0;
        }

        public abstract f internalGetFieldAccessorTable();

        public C17972X internalGetMapField(int i10) {
            throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
        }

        public C17972X internalGetMutableMapField(int i10) {
            throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
        }

        public boolean isClean() {
            return this.isClean;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            for (C18007q.g gVar : getDescriptorForType().m23948s()) {
                if (gVar.m23966v() && !hasField(gVar)) {
                    return false;
                }
                if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                    if (gVar.mo23196i()) {
                        Iterator it = ((List) getField(gVar)).iterator();
                        while (it.hasNext()) {
                            if (!((InterfaceC17982d0) it.next()).isInitialized()) {
                                return false;
                            }
                        }
                    } else if (hasField(gVar) && !((InterfaceC17982d0) getField(gVar)).isInitialized()) {
                        return false;
                    }
                }
            }
            return true;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public void markClean() {
            this.isClean = true;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32335mergeUnknownFields(C17954M0 c17954m0) {
            C17954M0 c17954m1 = C17954M0.f57256b;
            if (c17954m1.equals(c17954m0)) {
                return this;
            }
            if (c17954m1.equals(this.unknownFieldsOrBuilder)) {
                this.unknownFieldsOrBuilder = c17954m0;
                onChanged();
                return this;
            }
            getUnknownFieldSetBuilder().m23320g(c17954m0);
            onChanged();
            return this;
        }

        public final void mergeUnknownLengthDelimitedField(int i10, AbstractC17989h abstractC17989h) {
            C17954M0.a unknownFieldSetBuilder = getUnknownFieldSetBuilder();
            if (i10 > 0) {
                unknownFieldSetBuilder.m23316b(i10).m23324a(abstractC17989h);
                return;
            }
            unknownFieldSetBuilder.getClass();
            throw new IllegalArgumentException(i10 + " is not a valid field number.");
        }

        public final void mergeUnknownVarintField(int i10, int i11) {
            getUnknownFieldSetBuilder().m23321h(i10, i11);
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public InterfaceC17982d0.a newBuilderForField(C18007q.g gVar) {
            return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23266j();
        }

        public void onBuilt() {
            if (this.builderParent != null) {
                markClean();
            }
        }

        public final void onChanged() {
            c cVar;
            if (!this.isClean || (cVar = this.builderParent) == null) {
                return;
            }
            cVar.mo23145a();
            this.isClean = false;
        }

        public boolean parseUnknownField(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) throws IOException {
            abstractC17991i.getClass();
            return getUnknownFieldSetBuilder().m23318e(i10, abstractC17991i);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public void setUnknownFieldSetBuilder(C17954M0.a aVar) {
            this.unknownFieldsOrBuilder = aVar;
            onChanged();
        }

        public BuilderType setUnknownFieldsProto3(C17954M0 c17954m0) {
            return (BuilderType) setUnknownFieldsInternal(c17954m0);
        }

        public b(c cVar) {
            this.unknownFieldsOrBuilder = C17954M0.f57256b;
            this.builderParent = cVar;
        }

        public BuilderType addRepeatedField(C18007q.g gVar, Object obj) {
            f.m23255b(internalGetFieldAccessorTable(), gVar).mo23265i(this, obj);
            return this;
        }

        public BuilderType clearField(C18007q.g gVar) {
            f.m23255b(internalGetFieldAccessorTable(), gVar).mo23260d(this);
            return this;
        }

        public BuilderType setField(C18007q.g gVar, Object obj) {
            f.m23255b(internalGetFieldAccessorTable(), gVar).mo23263g(this, obj);
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            f.m23255b(internalGetFieldAccessorTable(), gVar).mo23269m(this, i10, obj);
            return this;
        }

        public BuilderType setUnknownFields(C17954M0 c17954m0) {
            return (BuilderType) setUnknownFieldsInternal(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32333clearOneof(C18007q.k kVar) {
            AbstractC17945I.invokeOrDie(f.m23254a(internalGetFieldAccessorTable(), kVar).f57195d, this, new Object[0]);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo32334clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.mergeFrom(buildPartial());
            return buildertype;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c extends AbstractC17975a.b {
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends e, BuilderType extends d<MessageType, BuilderType>> extends b<BuilderType> implements InterfaceC17994j0 {

        /* JADX INFO: renamed from: a */
        public C17935D.b<C18007q.g> f57183a;

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuilderType addRepeatedField(C18007q.g gVar, Object obj) {
            if (!gVar.f57915b.m23768g()) {
                return (BuilderType) super.addRepeatedField(gVar, obj);
            }
            m23252j(gVar);
            m23247e();
            this.f57183a.m23182a(gVar, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo32332clear() {
            this.f57183a = null;
            return (BuilderType) super.mo32332clear();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType clearField(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return (BuilderType) super.clearField(gVar);
            }
            m23252j(gVar);
            m23247e();
            this.f57183a.m23184c(gVar);
            onChanged();
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final void m23247e() {
            if (this.f57183a == null) {
                C17935D c17935d = C17935D.f57113d;
                int i10 = C17938E0.f57126h;
                C17936D0 c17936d0 = new C17936D0(16);
                C17935D.b<C18007q.g> bVar = new C17935D.b<>();
                bVar.f57119a = c17936d0;
                bVar.f57121c = true;
                this.f57183a = bVar;
            }
        }

        /* JADX INFO: renamed from: f */
        public final boolean m23248f() {
            C17935D.b<C18007q.g> bVar = this.f57183a;
            if (bVar == null) {
                return true;
            }
            return bVar.m23190i();
        }

        /* JADX INFO: renamed from: g */
        public final void m23249g(e eVar) {
            if (eVar.f57184a != null) {
                m23247e();
                this.f57183a.m23191j(eVar.f57184a);
                onChanged();
            }
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17994j0
        public final Map<C18007q.g, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable();
            C17935D.b<C18007q.g> bVar = this.f57183a;
            if (bVar != null) {
                allFieldsMutable.putAll(bVar.m23186e());
            }
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17994j0
        public final Object getField(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.getField(gVar);
            }
            m23252j(gVar);
            C17935D.b<C18007q.g> bVar = this.f57183a;
            Object objM23179m = bVar == null ? null : C17935D.b.m23179m(gVar, bVar.m23187f(gVar), true);
            if (objM23179m == null) {
                return gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE ? C18011s.m23981a(gVar.m23962r()) : gVar.m23960p();
            }
            return objM23179m;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a getFieldBuilder(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.getFieldBuilder(gVar);
            }
            m23252j(gVar);
            if (gVar.f57920g.m23971e() != C18007q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            m23247e();
            Object objM23187f = this.f57183a.m23187f(gVar);
            if (objM23187f == null) {
                C18011s.c cVar = new C18011s.c(gVar.m23962r());
                this.f57183a.m23193o(gVar, cVar);
                onChanged();
                return cVar;
            }
            if (objM23187f instanceof InterfaceC17982d0.a) {
                return (InterfaceC17982d0.a) objM23187f;
            }
            if (!(objM23187f instanceof InterfaceC17982d0)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC17982d0.a builder = ((InterfaceC17982d0) objM23187f).toBuilder();
            this.f57183a.m23193o(gVar, builder);
            onChanged();
            return builder;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public final Object getRepeatedField(C18007q.g gVar, int i10) {
            if (!gVar.f57915b.m23768g()) {
                return super.getRepeatedField(gVar, i10);
            }
            m23252j(gVar);
            C17935D.b<C18007q.g> bVar = this.f57183a;
            if (bVar == null) {
                throw new IndexOutOfBoundsException();
            }
            if (bVar.f57122d) {
                bVar.m23185d();
            }
            return C17935D.b.m23178l(bVar.m23188g(gVar, i10), true);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        public final InterfaceC17982d0.a getRepeatedFieldBuilder(C18007q.g gVar, int i10) {
            if (!gVar.f57915b.m23768g()) {
                return super.getRepeatedFieldBuilder(gVar, i10);
            }
            m23252j(gVar);
            m23247e();
            if (gVar.f57920g.m23971e() != C18007q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Object objM23188g = this.f57183a.m23188g(gVar, i10);
            if (objM23188g instanceof InterfaceC17982d0.a) {
                return (InterfaceC17982d0.a) objM23188g;
            }
            if (!(objM23188g instanceof InterfaceC17982d0)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC17982d0.a builder = ((InterfaceC17982d0) objM23188g).toBuilder();
            this.f57183a.m23194p(gVar, i10, builder);
            onChanged();
            return builder;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public final int getRepeatedFieldCount(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.getRepeatedFieldCount(gVar);
            }
            m23252j(gVar);
            C17935D.b<C18007q.g> bVar = this.f57183a;
            if (bVar == null) {
                return 0;
            }
            bVar.getClass();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objM23187f = bVar.m23187f(gVar);
            if (objM23187f == null) {
                return 0;
            }
            return ((List) objM23187f).size();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public BuilderType setField(C18007q.g gVar, Object obj) {
            if (!gVar.f57915b.m23768g()) {
                return (BuilderType) super.setField(gVar, obj);
            }
            m23252j(gVar);
            m23247e();
            this.f57183a.m23193o(gVar, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17994j0
        public final boolean hasField(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.hasField(gVar);
            }
            m23252j(gVar);
            C17935D.b<C18007q.g> bVar = this.f57183a;
            if (bVar == null) {
                return false;
            }
            return bVar.m23189h(gVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BuilderType mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            if (!gVar.f57915b.m23768g()) {
                return (BuilderType) super.mo32336setRepeatedField(gVar, i10, obj);
            }
            m23252j(gVar);
            m23247e();
            this.f57183a.m23194p(gVar, i10, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && m23248f();
        }

        /* JADX INFO: renamed from: j */
        public final void m23252j(C18007q.g gVar) {
            if (gVar.f57921h != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a newBuilderForField(C18007q.g gVar) {
            return gVar.f57915b.m23768g() ? new C18011s.c(gVar.m23962r()) : super.newBuilderForField(gVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public final boolean parseUnknownField(AbstractC17991i abstractC17991i, C18021x c18021x, int i10) throws IOException {
            m23247e();
            abstractC17991i.getClass();
            return C17996k0.m23618d(abstractC17991i, getUnknownFieldSetBuilder(), c18021x, getDescriptorForType(), new C17996k0.d(this.f57183a), i10);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final C18007q.b f57185a;

        /* JADX INFO: renamed from: b */
        public final a[] f57186b;

        /* JADX INFO: renamed from: c */
        public String[] f57187c;

        /* JADX INFO: renamed from: d */
        public final c[] f57188d;

        /* JADX INFO: renamed from: e */
        public volatile boolean f57189e = false;

        /* JADX INFO: renamed from: com.google.protobuf.I$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            /* JADX INFO: renamed from: a */
            InterfaceC17982d0.a mo23257a(b bVar, int i10);

            /* JADX INFO: renamed from: b */
            Object mo23258b(AbstractC17945I abstractC17945I);

            /* JADX INFO: renamed from: c */
            int mo23259c(b bVar);

            /* JADX INFO: renamed from: d */
            void mo23260d(b bVar);

            /* JADX INFO: renamed from: e */
            Object mo23261e(int i10, AbstractC17945I abstractC17945I);

            /* JADX INFO: renamed from: f */
            int mo23262f(AbstractC17945I abstractC17945I);

            /* JADX INFO: renamed from: g */
            void mo23263g(b bVar, Object obj);

            /* JADX INFO: renamed from: h */
            InterfaceC17982d0.a mo23264h(b bVar);

            /* JADX INFO: renamed from: i */
            void mo23265i(b bVar, Object obj);

            /* JADX INFO: renamed from: j */
            InterfaceC17982d0.a mo23266j();

            /* JADX INFO: renamed from: k */
            Object mo23267k(AbstractC17945I abstractC17945I);

            /* JADX INFO: renamed from: l */
            boolean mo23268l(AbstractC17945I abstractC17945I);

            /* JADX INFO: renamed from: m */
            void mo23269m(b bVar, int i10, Object obj);

            /* JADX INFO: renamed from: n */
            Object mo23270n(b bVar, int i10);

            /* JADX INFO: renamed from: o */
            Object mo23271o(b bVar);

            /* JADX INFO: renamed from: p */
            boolean mo23272p(b bVar);
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$b */
        /* JADX INFO: compiled from: MusicApp */
        public static class b implements a {

            /* JADX INFO: renamed from: a */
            public final C18007q.g f57190a;

            /* JADX INFO: renamed from: b */
            public final C17970V f57191b;

            public b(C18007q.g gVar, Class cls) {
                this.f57190a = gVar;
                this.f57191b = ((AbstractC17945I) AbstractC17945I.invokeOrDie(AbstractC17945I.getMethodOrDie(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).internalGetMapField(gVar.f57915b.f57604c).f57311e.f57312a;
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC17982d0.a mo23257a(b bVar, int i10) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: b */
            public final Object mo23258b(AbstractC17945I abstractC17945I) {
                return mo23267k(abstractC17945I);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: c */
            public final int mo23259c(b bVar) {
                return bVar.internalGetMapField(this.f57190a.f57915b.f57604c).m23412d().size();
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: d */
            public final void mo23260d(b bVar) {
                ((ArrayList) bVar.internalGetMutableMapField(this.f57190a.f57915b.f57604c).m23414f()).clear();
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: e */
            public final Object mo23261e(int i10, AbstractC17945I abstractC17945I) {
                return abstractC17945I.internalGetMapField(this.f57190a.f57915b.f57604c).m23412d().get(i10);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: f */
            public final int mo23262f(AbstractC17945I abstractC17945I) {
                return abstractC17945I.internalGetMapField(this.f57190a.f57915b.f57604c).m23412d().size();
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public final void mo23263g(b bVar, Object obj) {
                mo23260d(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    mo23265i(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: h */
            public final InterfaceC17982d0.a mo23264h(b bVar) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: i */
            public final void mo23265i(b bVar, Object obj) {
                List<InterfaceC17982d0> listM23414f = bVar.internalGetMutableMapField(this.f57190a.f57915b.f57604c).m23414f();
                InterfaceC17982d0 interfaceC17982d0Build = (InterfaceC17982d0) obj;
                if (interfaceC17982d0Build == null) {
                    interfaceC17982d0Build = null;
                } else if (!this.f57191b.getClass().isInstance(interfaceC17982d0Build)) {
                    interfaceC17982d0Build = new C17970V.a(true, true).mergeFrom(interfaceC17982d0Build).build();
                }
                ((ArrayList) listM23414f).add(interfaceC17982d0Build);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: j */
            public final InterfaceC17982d0.a mo23266j() {
                this.f57191b.getClass();
                throw null;
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: k */
            public final Object mo23267k(AbstractC17945I abstractC17945I) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < mo23262f(abstractC17945I); i10++) {
                    arrayList.add(mo23261e(i10, abstractC17945I));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: l */
            public final boolean mo23268l(AbstractC17945I abstractC17945I) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: m */
            public final void mo23269m(b bVar, int i10, Object obj) {
                List<InterfaceC17982d0> listM23414f = bVar.internalGetMutableMapField(this.f57190a.f57915b.f57604c).m23414f();
                InterfaceC17982d0 interfaceC17982d0Build = (InterfaceC17982d0) obj;
                if (interfaceC17982d0Build == null) {
                    interfaceC17982d0Build = null;
                } else if (!this.f57191b.getClass().isInstance(interfaceC17982d0Build)) {
                    interfaceC17982d0Build = new C17970V.a(true, true).mergeFrom(interfaceC17982d0Build).build();
                }
                ((ArrayList) listM23414f).set(i10, interfaceC17982d0Build);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: n */
            public final Object mo23270n(b bVar, int i10) {
                return bVar.internalGetMapField(this.f57190a.f57915b.f57604c).m23412d().get(i10);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: o */
            public final Object mo23271o(b bVar) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < mo23259c(bVar); i10++) {
                    arrayList.add(mo23270n(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: p */
            public final boolean mo23272p(b bVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$c */
        /* JADX INFO: compiled from: MusicApp */
        public static class c {

            /* JADX INFO: renamed from: a */
            public final C18007q.b f57192a;

            /* JADX INFO: renamed from: b */
            public final Method f57193b;

            /* JADX INFO: renamed from: c */
            public final Method f57194c;

            /* JADX INFO: renamed from: d */
            public final Method f57195d;

            /* JADX INFO: renamed from: e */
            public final C18007q.g f57196e;

            public c(C18007q.b bVar, int i10, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2) {
                this.f57192a = bVar;
                C18007q.k kVar = bVar.m23950u().get(i10);
                if (kVar.m23978o()) {
                    this.f57193b = null;
                    this.f57194c = null;
                    this.f57196e = (C18007q.g) Collections.unmodifiableList(Arrays.asList(kVar.f57942g)).get(0);
                } else {
                    this.f57193b = AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str, "Case"), new Class[0]);
                    this.f57194c = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Case"), new Class[0]);
                    this.f57196e = null;
                }
                this.f57195d = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("clear", str), new Class[0]);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$d */
        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends e {

            /* JADX INFO: renamed from: c */
            public final C18007q.e f57197c;

            /* JADX INFO: renamed from: d */
            public final Method f57198d;

            /* JADX INFO: renamed from: e */
            public final Method f57199e;

            /* JADX INFO: renamed from: f */
            public final boolean f57200f;

            /* JADX INFO: renamed from: g */
            public final Method f57201g;

            /* JADX INFO: renamed from: h */
            public final Method f57202h;

            /* JADX INFO: renamed from: i */
            public final Method f57203i;

            /* JADX INFO: renamed from: j */
            public final Method f57204j;

            public d(C18007q.g gVar, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2) {
                super(str, cls, cls2);
                this.f57197c = gVar.m23961q();
                this.f57198d = AbstractC17945I.getMethodOrDie(this.f57205a, "valueOf", C18007q.f.class);
                this.f57199e = AbstractC17945I.getMethodOrDie(this.f57205a, "getValueDescriptor", new Class[0]);
                boolean z10 = gVar.f57917d.m23976r() == C18007q.h.a.PROTO3;
                this.f57200f = z10;
                if (z10) {
                    String strM2297c = C1364j.m2297c("get", str, "Value");
                    Class cls3 = Integer.TYPE;
                    this.f57201g = AbstractC17945I.getMethodOrDie(cls, strM2297c, cls3);
                    this.f57202h = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Value"), cls3);
                    this.f57203i = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("set", str, "Value"), cls3, cls3);
                    this.f57204j = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("add", str, "Value"), cls3);
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: e */
            public final Object mo23261e(int i10, AbstractC17945I abstractC17945I) {
                if (!this.f57200f) {
                    return AbstractC17945I.invokeOrDie(this.f57199e, super.mo23261e(i10, abstractC17945I), new Object[0]);
                }
                return this.f57197c.m23957p(((Integer) AbstractC17945I.invokeOrDie(this.f57201g, abstractC17945I, Integer.valueOf(i10))).intValue());
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: i */
            public final void mo23265i(b bVar, Object obj) {
                if (this.f57200f) {
                    AbstractC17945I.invokeOrDie(this.f57204j, bVar, Integer.valueOf(((C18007q.f) obj).f57910b.f57575c));
                } else {
                    super.mo23265i(bVar, AbstractC17945I.invokeOrDie(this.f57198d, null, obj));
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: k */
            public final Object mo23267k(AbstractC17945I abstractC17945I) {
                ArrayList arrayList = new ArrayList();
                int iMo23262f = mo23262f(abstractC17945I);
                for (int i10 = 0; i10 < iMo23262f; i10++) {
                    arrayList.add(mo23261e(i10, abstractC17945I));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: m */
            public final void mo23269m(b bVar, int i10, Object obj) {
                if (this.f57200f) {
                    AbstractC17945I.invokeOrDie(this.f57203i, bVar, Integer.valueOf(i10), Integer.valueOf(((C18007q.f) obj).f57910b.f57575c));
                } else {
                    super.mo23269m(bVar, i10, AbstractC17945I.invokeOrDie(this.f57198d, null, obj));
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: n */
            public final Object mo23270n(b bVar, int i10) {
                if (!this.f57200f) {
                    return AbstractC17945I.invokeOrDie(this.f57199e, super.mo23270n(bVar, i10), new Object[0]);
                }
                return this.f57197c.m23957p(((Integer) AbstractC17945I.invokeOrDie(this.f57202h, bVar, Integer.valueOf(i10))).intValue());
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: o */
            public final Object mo23271o(b bVar) {
                ArrayList arrayList = new ArrayList();
                int iMo23259c = mo23259c(bVar);
                for (int i10 = 0; i10 < iMo23259c; i10++) {
                    arrayList.add(mo23270n(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$e */
        /* JADX INFO: compiled from: MusicApp */
        public static class e implements a {

            /* JADX INFO: renamed from: a */
            public final Class f57205a;

            /* JADX INFO: renamed from: b */
            public final a f57206b;

            /* JADX INFO: renamed from: com.google.protobuf.I$f$e$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a */
                public final Method f57207a;

                /* JADX INFO: renamed from: b */
                public final Method f57208b;

                /* JADX INFO: renamed from: c */
                public final Method f57209c;

                /* JADX INFO: renamed from: d */
                public final Method f57210d;

                /* JADX INFO: renamed from: e */
                public final Method f57211e;

                /* JADX INFO: renamed from: f */
                public final Method f57212f;

                /* JADX INFO: renamed from: g */
                public final Method f57213g;

                /* JADX INFO: renamed from: h */
                public final Method f57214h;

                /* JADX INFO: renamed from: i */
                public final Method f57215i;

                public a(String str, Class cls, Class cls2) {
                    this.f57207a = AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str, "List"), new Class[0]);
                    this.f57208b = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "List"), new Class[0]);
                    String strM5e = C0001b.m5e("get", str);
                    Class cls3 = Integer.TYPE;
                    Method methodOrDie = AbstractC17945I.getMethodOrDie(cls, strM5e, cls3);
                    this.f57209c = methodOrDie;
                    this.f57210d = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("get", str), cls3);
                    Class<?> returnType = methodOrDie.getReturnType();
                    this.f57211e = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("set", str), cls3, returnType);
                    this.f57212f = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("add", str), returnType);
                    this.f57213g = AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str, "Count"), new Class[0]);
                    this.f57214h = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Count"), new Class[0]);
                    this.f57215i = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("clear", str), new Class[0]);
                }
            }

            public e(String str, Class cls, Class cls2) {
                a aVar = new a(str, cls, cls2);
                this.f57205a = aVar.f57209c.getReturnType();
                this.f57206b = aVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: a */
            public InterfaceC17982d0.a mo23257a(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: b */
            public final Object mo23258b(AbstractC17945I abstractC17945I) {
                return mo23267k(abstractC17945I);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: c */
            public final int mo23259c(b bVar) {
                return ((Integer) AbstractC17945I.invokeOrDie(this.f57206b.f57214h, bVar, new Object[0])).intValue();
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: d */
            public final void mo23260d(b bVar) {
                AbstractC17945I.invokeOrDie(this.f57206b.f57215i, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: e */
            public Object mo23261e(int i10, AbstractC17945I abstractC17945I) {
                return AbstractC17945I.invokeOrDie(this.f57206b.f57209c, abstractC17945I, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: f */
            public final int mo23262f(AbstractC17945I abstractC17945I) {
                return ((Integer) AbstractC17945I.invokeOrDie(this.f57206b.f57213g, abstractC17945I, new Object[0])).intValue();
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public final void mo23263g(b bVar, Object obj) {
                mo23260d(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    mo23265i(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: h */
            public final InterfaceC17982d0.a mo23264h(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: i */
            public void mo23265i(b bVar, Object obj) {
                AbstractC17945I.invokeOrDie(this.f57206b.f57212f, bVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: j */
            public InterfaceC17982d0.a mo23266j() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: k */
            public Object mo23267k(AbstractC17945I abstractC17945I) {
                return AbstractC17945I.invokeOrDie(this.f57206b.f57207a, abstractC17945I, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: l */
            public final boolean mo23268l(AbstractC17945I abstractC17945I) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: m */
            public void mo23269m(b bVar, int i10, Object obj) {
                AbstractC17945I.invokeOrDie(this.f57206b.f57211e, bVar, Integer.valueOf(i10), obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: n */
            public Object mo23270n(b bVar, int i10) {
                return AbstractC17945I.invokeOrDie(this.f57206b.f57210d, bVar, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: o */
            public Object mo23271o(b bVar) {
                return AbstractC17945I.invokeOrDie(this.f57206b.f57208b, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: p */
            public final boolean mo23272p(b bVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26200f extends e {

            /* JADX INFO: renamed from: c */
            public final Method f57216c;

            /* JADX INFO: renamed from: d */
            public final Method f57217d;

            public C26200f(String str, Class cls, Class cls2) {
                super(str, cls, cls2);
                this.f57216c = AbstractC17945I.getMethodOrDie(this.f57205a, "newBuilder", new Class[0]);
                this.f57217d = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Builder"), Integer.TYPE);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC17982d0.a mo23257a(b bVar, int i10) {
                return (InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57217d, bVar, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: i */
            public final void mo23265i(b bVar, Object obj) {
                if (!this.f57205a.isInstance(obj)) {
                    obj = ((InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57216c, null, new Object[0])).mergeFrom((InterfaceC17982d0) obj).build();
                }
                super.mo23265i(bVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: j */
            public final InterfaceC17982d0.a mo23266j() {
                return (InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57216c, null, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.e, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: m */
            public final void mo23269m(b bVar, int i10, Object obj) {
                if (!this.f57205a.isInstance(obj)) {
                    obj = ((InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57216c, null, new Object[0])).mergeFrom((InterfaceC17982d0) obj).build();
                }
                super.mo23269m(bVar, i10, obj);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$g */
        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends h {

            /* JADX INFO: renamed from: f */
            public final C18007q.e f57218f;

            /* JADX INFO: renamed from: g */
            public final Method f57219g;

            /* JADX INFO: renamed from: h */
            public final Method f57220h;

            /* JADX INFO: renamed from: i */
            public final boolean f57221i;

            /* JADX INFO: renamed from: j */
            public final Method f57222j;

            /* JADX INFO: renamed from: k */
            public final Method f57223k;

            /* JADX INFO: renamed from: l */
            public final Method f57224l;

            public g(C18007q.g gVar, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f57218f = gVar.m23961q();
                this.f57219g = AbstractC17945I.getMethodOrDie(this.f57225a, "valueOf", C18007q.f.class);
                this.f57220h = AbstractC17945I.getMethodOrDie(this.f57225a, "getValueDescriptor", new Class[0]);
                boolean z10 = gVar.f57917d.m23976r() == C18007q.h.a.PROTO3;
                this.f57221i = z10;
                if (z10) {
                    this.f57222j = AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str, "Value"), new Class[0]);
                    this.f57223k = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Value"), new Class[0]);
                    this.f57224l = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("set", str, "Value"), Integer.TYPE);
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public final void mo23263g(b bVar, Object obj) {
                if (this.f57221i) {
                    AbstractC17945I.invokeOrDie(this.f57224l, bVar, Integer.valueOf(((C18007q.f) obj).f57910b.f57575c));
                } else {
                    super.mo23263g(bVar, AbstractC17945I.invokeOrDie(this.f57219g, null, obj));
                }
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: k */
            public final Object mo23267k(AbstractC17945I abstractC17945I) {
                if (this.f57221i) {
                    return this.f57218f.m23957p(((Integer) AbstractC17945I.invokeOrDie(this.f57222j, abstractC17945I, new Object[0])).intValue());
                }
                return AbstractC17945I.invokeOrDie(this.f57220h, super.mo23267k(abstractC17945I), new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: o */
            public final Object mo23271o(b bVar) {
                if (this.f57221i) {
                    return this.f57218f.m23957p(((Integer) AbstractC17945I.invokeOrDie(this.f57223k, bVar, new Object[0])).intValue());
                }
                return AbstractC17945I.invokeOrDie(this.f57220h, super.mo23271o(bVar), new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$h */
        /* JADX INFO: compiled from: MusicApp */
        public static class h implements a {

            /* JADX INFO: renamed from: a */
            public final Class<?> f57225a;

            /* JADX INFO: renamed from: b */
            public final C18007q.g f57226b;

            /* JADX INFO: renamed from: c */
            public final boolean f57227c;

            /* JADX INFO: renamed from: d */
            public final boolean f57228d;

            /* JADX INFO: renamed from: e */
            public final a f57229e;

            /* JADX INFO: renamed from: com.google.protobuf.I$f$h$a */
            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a */
                public final Method f57230a;

                /* JADX INFO: renamed from: b */
                public final Method f57231b;

                /* JADX INFO: renamed from: c */
                public final Method f57232c;

                /* JADX INFO: renamed from: d */
                public final Method f57233d;

                /* JADX INFO: renamed from: e */
                public final Method f57234e;

                /* JADX INFO: renamed from: f */
                public final Method f57235f;

                /* JADX INFO: renamed from: g */
                public final Method f57236g;

                /* JADX INFO: renamed from: h */
                public final Method f57237h;

                public a(String str, Class cls, Class cls2, String str2, boolean z10, boolean z11) {
                    Method methodOrDie = AbstractC17945I.getMethodOrDie(cls, C0001b.m5e("get", str), new Class[0]);
                    this.f57230a = methodOrDie;
                    this.f57231b = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("get", str), new Class[0]);
                    this.f57232c = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("set", str), methodOrDie.getReturnType());
                    this.f57233d = z11 ? AbstractC17945I.getMethodOrDie(cls, C0001b.m5e("has", str), new Class[0]) : null;
                    this.f57234e = z11 ? AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("has", str), new Class[0]) : null;
                    this.f57235f = AbstractC17945I.getMethodOrDie(cls2, C0001b.m5e("clear", str), new Class[0]);
                    this.f57236g = z10 ? AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str2, "Case"), new Class[0]) : null;
                    this.f57237h = z10 ? AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str2, "Case"), new Class[0]) : null;
                }
            }

            public h(C18007q.g gVar, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2, String str2) {
                C18007q.k kVar = gVar.f57923k;
                boolean z10 = (kVar == null || kVar.m23978o()) ? false : true;
                this.f57227c = z10;
                C18007q.h hVar = gVar.f57917d;
                C18007q.h.a aVarM23976r = hVar.m23976r();
                C18007q.h.a aVar = C18007q.h.a.PROTO2;
                boolean z11 = aVarM23976r == aVar || gVar.f57919f || (hVar.m23976r() == aVar && gVar.m23964t() && gVar.f57923k == null) || (!z10 && gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE);
                this.f57228d = z11;
                a aVar2 = new a(str, cls, cls2, str2, z10, z11);
                this.f57226b = gVar;
                this.f57225a = aVar2.f57230a.getReturnType();
                this.f57229e = aVar2;
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC17982d0.a mo23257a(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: b */
            public Object mo23258b(AbstractC17945I abstractC17945I) {
                return mo23267k(abstractC17945I);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: c */
            public final int mo23259c(b bVar) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: d */
            public final void mo23260d(b bVar) {
                AbstractC17945I.invokeOrDie(this.f57229e.f57235f, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: e */
            public final Object mo23261e(int i10, AbstractC17945I abstractC17945I) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: f */
            public final int mo23262f(AbstractC17945I abstractC17945I) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public void mo23263g(b bVar, Object obj) {
                AbstractC17945I.invokeOrDie(this.f57229e.f57232c, bVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: h */
            public InterfaceC17982d0.a mo23264h(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: i */
            public final void mo23265i(b bVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: j */
            public InterfaceC17982d0.a mo23266j() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: k */
            public Object mo23267k(AbstractC17945I abstractC17945I) {
                return AbstractC17945I.invokeOrDie(this.f57229e.f57230a, abstractC17945I, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: l */
            public final boolean mo23268l(AbstractC17945I abstractC17945I) {
                boolean z10 = this.f57228d;
                a aVar = this.f57229e;
                if (z10) {
                    return ((Boolean) AbstractC17945I.invokeOrDie(aVar.f57233d, abstractC17945I, new Object[0])).booleanValue();
                }
                boolean z11 = this.f57227c;
                C18007q.g gVar = this.f57226b;
                if (z11) {
                    return ((C17949K.c) AbstractC17945I.invokeOrDie(aVar.f57236g, abstractC17945I, new Object[0])).getNumber() == gVar.f57915b.f57604c;
                }
                return !mo23267k(abstractC17945I).equals(gVar.m23960p());
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: m */
            public final void mo23269m(b bVar, int i10, Object obj) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: n */
            public final Object mo23270n(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: o */
            public Object mo23271o(b bVar) {
                return AbstractC17945I.invokeOrDie(this.f57229e.f57231b, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: p */
            public final boolean mo23272p(b bVar) {
                boolean z10 = this.f57228d;
                a aVar = this.f57229e;
                if (z10) {
                    return ((Boolean) AbstractC17945I.invokeOrDie(aVar.f57234e, bVar, new Object[0])).booleanValue();
                }
                boolean z11 = this.f57227c;
                C18007q.g gVar = this.f57226b;
                if (z11) {
                    return ((C17949K.c) AbstractC17945I.invokeOrDie(aVar.f57237h, bVar, new Object[0])).getNumber() == gVar.f57915b.f57604c;
                }
                return !mo23271o(bVar).equals(gVar.m23960p());
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$i */
        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends h {

            /* JADX INFO: renamed from: f */
            public final Method f57238f;

            /* JADX INFO: renamed from: g */
            public final Method f57239g;

            public i(C18007q.g gVar, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f57238f = AbstractC17945I.getMethodOrDie(this.f57225a, "newBuilder", new Class[0]);
                this.f57239g = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Builder"), new Class[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public final void mo23263g(b bVar, Object obj) {
                if (!this.f57225a.isInstance(obj)) {
                    obj = ((InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57238f, null, new Object[0])).mergeFrom((InterfaceC17982d0) obj).buildPartial();
                }
                super.mo23263g(bVar, obj);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: h */
            public final InterfaceC17982d0.a mo23264h(b bVar) {
                return (InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57239g, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: j */
            public final InterfaceC17982d0.a mo23266j() {
                return (InterfaceC17982d0.a) AbstractC17945I.invokeOrDie(this.f57238f, null, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$j */
        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends h {

            /* JADX INFO: renamed from: f */
            public final Method f57240f;

            /* JADX INFO: renamed from: g */
            public final Method f57241g;

            public j(C18007q.g gVar, String str, Class<? extends AbstractC17945I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f57240f = AbstractC17945I.getMethodOrDie(cls, C1364j.m2297c("get", str, "Bytes"), new Class[0]);
                AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("get", str, "Bytes"), new Class[0]);
                this.f57241g = AbstractC17945I.getMethodOrDie(cls2, C1364j.m2297c("set", str, "Bytes"), AbstractC17989h.class);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: b */
            public final Object mo23258b(AbstractC17945I abstractC17945I) {
                return AbstractC17945I.invokeOrDie(this.f57240f, abstractC17945I, new Object[0]);
            }

            @Override // com.google.protobuf.AbstractC17945I.f.h, com.google.protobuf.AbstractC17945I.f.a
            /* JADX INFO: renamed from: g */
            public final void mo23263g(b bVar, Object obj) {
                if (obj instanceof AbstractC17989h) {
                    AbstractC17945I.invokeOrDie(this.f57241g, bVar, obj);
                } else {
                    super.mo23263g(bVar, obj);
                }
            }
        }

        public f(C18007q.b bVar, String[] strArr) {
            this.f57185a = bVar;
            this.f57187c = strArr;
            this.f57186b = new a[bVar.m23948s().size()];
            this.f57188d = new c[bVar.m23950u().size()];
        }

        /* JADX INFO: renamed from: a */
        public static c m23254a(f fVar, C18007q.k kVar) {
            fVar.getClass();
            if (kVar.f57940e == fVar.f57185a) {
                return fVar.f57188d[kVar.f57936a];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        /* JADX INFO: renamed from: b */
        public static a m23255b(f fVar, C18007q.g gVar) {
            fVar.getClass();
            if (gVar.f57921h != fVar.f57185a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (gVar.f57915b.m23768g()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return fVar.f57186b[gVar.f57914a];
        }

        /* JADX INFO: renamed from: c */
        public final void m23256c(Class cls, Class cls2) {
            if (this.f57189e) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f57189e) {
                        return;
                    }
                    int length = this.f57186b.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        C18007q.g gVar = this.f57185a.m23948s().get(i10);
                        C18007q.k kVar = gVar.f57923k;
                        String str = kVar != null ? this.f57187c[kVar.f57936a + length] : null;
                        if (gVar.mo23196i()) {
                            if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                                if (gVar.m23963s()) {
                                    a[] aVarArr = this.f57186b;
                                    String str2 = this.f57187c[i10];
                                    aVarArr[i10] = new b(gVar, cls);
                                } else {
                                    this.f57186b[i10] = new C26200f(this.f57187c[i10], cls, cls2);
                                }
                            } else if (gVar.f57920g.m23971e() == C18007q.g.b.ENUM) {
                                this.f57186b[i10] = new d(gVar, this.f57187c[i10], cls, cls2);
                            } else {
                                this.f57186b[i10] = new e(this.f57187c[i10], cls, cls2);
                            }
                        } else if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                            this.f57186b[i10] = new i(gVar, this.f57187c[i10], cls, cls2, str);
                        } else if (gVar.f57920g.m23971e() == C18007q.g.b.ENUM) {
                            this.f57186b[i10] = new g(gVar, this.f57187c[i10], cls, cls2, str);
                        } else if (gVar.f57920g.m23971e() == C18007q.g.b.STRING) {
                            this.f57186b[i10] = new j(gVar, this.f57187c[i10], cls, cls2, str);
                        } else {
                            this.f57186b[i10] = new h(gVar, this.f57187c[i10], cls, cls2, str);
                        }
                        i10++;
                    }
                    int length2 = this.f57188d.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        this.f57188d[i11] = new c(this.f57185a, i11, this.f57187c[i11 + length], cls, cls2);
                    }
                    this.f57189e = true;
                    this.f57187c = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final g f57242a = new g();
    }

    public AbstractC17945I() {
        this.unknownFields = C17954M0.f57256b;
    }

    public static boolean canUseUnsafe() {
        return C17963R0.f57288e && C17963R0.f57287d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends e<MessageType>, T> AbstractC18013t<MessageType, T> checkNotLite(AbstractC18015u<MessageType, T> abstractC18015u) {
        abstractC18015u.getClass();
        if (abstractC18015u instanceof AbstractC18013t) {
            return (AbstractC18013t) abstractC18015u;
        }
        throw new IllegalArgumentException("Expected non-lite extension.");
    }

    public static int computeStringSize(int i10, Object obj) {
        if (!(obj instanceof String)) {
            return AbstractC17995k.m23560c(i10, (AbstractC17989h) obj);
        }
        return AbstractC17995k.m23573p((String) obj) + AbstractC17995k.m23574q(i10);
    }

    public static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? AbstractC17995k.m23573p((String) obj) : AbstractC17995k.m23561d((AbstractC17989h) obj);
    }

    public static C17949K.a emptyBooleanList() {
        return C17985f.f57329d;
    }

    public static C17949K.b emptyDoubleList() {
        return C18009r.f57949d;
    }

    public static C17949K.f emptyFloatList() {
        return C17939F.f57148d;
    }

    public static C17949K.g emptyIntList() {
        return C17947J.f57244d;
    }

    public static C17949K.i emptyLongList() {
        return C17966T.f57297d;
    }

    public static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    public Map<C18007q.g, Object> getAllFieldsMutable(boolean z10) {
        TreeMap treeMap = new TreeMap();
        List<C18007q.g> listM23948s = internalGetFieldAccessorTable().f57185a.m23948s();
        int i10 = 0;
        while (i10 < listM23948s.size()) {
            C18007q.g oneofFieldDescriptor = listM23948s.get(i10);
            C18007q.k kVar = oneofFieldDescriptor.f57923k;
            if (kVar != null) {
                i10 += kVar.f57941f - 1;
                if (hasOneof(kVar)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(kVar);
                    if (z10 || oneofFieldDescriptor.f57920g.m23971e() != C18007q.g.b.STRING) {
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    } else {
                        treeMap.put(oneofFieldDescriptor, getFieldRaw(oneofFieldDescriptor));
                    }
                }
            } else if (oneofFieldDescriptor.mo23196i()) {
                List list = (List) getField(oneofFieldDescriptor);
                if (!list.isEmpty()) {
                    treeMap.put(oneofFieldDescriptor, list);
                }
            } else if (hasField(oneofFieldDescriptor)) {
                if (z10) {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                } else {
                    treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                }
            }
            i10++;
        }
        return treeMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method getMethodOrDie(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Generated message class \"" + cls.getName() + "\" missing method \"" + str + "\".", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object invokeOrDie(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static boolean isStringEmpty(Object obj) {
        return obj instanceof String ? ((String) obj).isEmpty() : ((AbstractC17989h) obj).isEmpty();
    }

    private static <V> void maybeSerializeBooleanEntryTo(AbstractC17995k abstractC17995k, Map<Boolean, V> map, C17970V<Boolean, V> c17970v, int i10, boolean z10) throws IOException {
        if (map.containsKey(Boolean.valueOf(z10))) {
            c17970v.getClass();
            throw null;
        }
    }

    public static C17949K.g mutableCopy(C17949K.g gVar) {
        int size = gVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C17947J c17947j = (C17947J) gVar;
        if (i10 >= c17947j.f57246c) {
            return new C17947J(Arrays.copyOf(c17947j.f57245b, i10), c17947j.f57246c);
        }
        throw new IllegalArgumentException();
    }

    public static C17949K.a newBooleanList() {
        return new C17985f();
    }

    public static C17949K.b newDoubleList() {
        return new C18009r();
    }

    public static C17949K.f newFloatList() {
        return new C17939F();
    }

    public static C17949K.g newIntList() {
        return new C17947J();
    }

    public static C17949K.i newLongList() {
        return new C17966T();
    }

    public static <M extends InterfaceC17982d0> M parseDelimitedWithIOException(InterfaceC18012s0<M> interfaceC18012s0, InputStream inputStream) throws IOException {
        try {
            return interfaceC18012s0.parseDelimitedFrom(inputStream);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public static <M extends InterfaceC17982d0> M parseWithIOException(InterfaceC18012s0<M> interfaceC18012s0, InputStream inputStream) throws IOException {
        try {
            return interfaceC18012s0.parseFrom(inputStream);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public static <V> void serializeBooleanMapTo(AbstractC17995k abstractC17995k, C17972X<Boolean, V> c17972x, C17970V<Boolean, V> c17970v, int i10) throws IOException {
        Map<Boolean, V> mapM23413e = c17972x.m23413e();
        abstractC17995k.getClass();
        serializeMapTo(abstractC17995k, mapM23413e, c17970v, i10);
    }

    public static <V> void serializeIntegerMapTo(AbstractC17995k abstractC17995k, C17972X<Integer, V> c17972x, C17970V<Integer, V> c17970v, int i10) throws IOException {
        Map<Integer, V> mapM23413e = c17972x.m23413e();
        abstractC17995k.getClass();
        serializeMapTo(abstractC17995k, mapM23413e, c17970v, i10);
    }

    public static <V> void serializeLongMapTo(AbstractC17995k abstractC17995k, C17972X<Long, V> c17972x, C17970V<Long, V> c17970v, int i10) throws IOException {
        Map<Long, V> mapM23413e = c17972x.m23413e();
        abstractC17995k.getClass();
        serializeMapTo(abstractC17995k, mapM23413e, c17970v, i10);
    }

    private static <K, V> void serializeMapTo(AbstractC17995k abstractC17995k, Map<K, V> map, C17970V<K, V> c17970v, int i10) throws IOException {
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        if (it.hasNext()) {
            it.next();
            c17970v.getClass();
            throw null;
        }
    }

    public static <V> void serializeStringMapTo(AbstractC17995k abstractC17995k, C17972X<String, V> c17972x, C17970V<String, V> c17970v, int i10) throws IOException {
        Map<String, V> mapM23413e = c17972x.m23413e();
        abstractC17995k.getClass();
        serializeMapTo(abstractC17995k, mapM23413e, c17970v, i10);
    }

    public static void setAlwaysUseFieldBuildersForTesting(boolean z10) {
        alwaysUseFieldBuilders = z10;
    }

    public static void writeString(AbstractC17995k abstractC17995k, int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            abstractC17995k.mo23593O(i10, (String) obj);
        } else {
            abstractC17995k.mo23604z(i10, (AbstractC17989h) obj);
        }
    }

    public static void writeStringNoTag(AbstractC17995k abstractC17995k, Object obj) throws IOException {
        if (obj instanceof String) {
            abstractC17995k.mo23594P((String) obj);
        } else {
            abstractC17995k.mo23579A((AbstractC17989h) obj);
        }
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public Map<C18007q.g, Object> getAllFields() {
        return Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    public Map<C18007q.g, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public C18007q.b getDescriptorForType() {
        return internalGetFieldAccessorTable().f57185a;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public Object getField(C18007q.g gVar) {
        return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23267k(this);
    }

    public Object getFieldRaw(C18007q.g gVar) {
        return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23258b(this);
    }

    @Override // com.google.protobuf.AbstractC17975a
    public C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
        f.c cVarM23254a = f.m23254a(internalGetFieldAccessorTable(), kVar);
        C18007q.g gVar = cVarM23254a.f57196e;
        if (gVar != null) {
            if (hasField(gVar)) {
                return gVar;
            }
            return null;
        }
        int number = ((C17949K.c) invokeOrDie(cVarM23254a.f57193b, this, new Object[0])).getNumber();
        if (number > 0) {
            return cVarM23254a.f57192a.m23946q(number);
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<? extends AbstractC17945I> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public Object getRepeatedField(C18007q.g gVar, int i10) {
        return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23261e(i10, this);
    }

    public int getRepeatedFieldCount(C18007q.g gVar) {
        return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23262f(this);
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23617c = C17996k0.m23617c(this, getAllFieldsRaw());
        this.memoizedSize = iM23617c;
        return iM23617c;
    }

    public C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public boolean hasField(C18007q.g gVar) {
        return f.m23255b(internalGetFieldAccessorTable(), gVar).mo23268l(this);
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean hasOneof(C18007q.k kVar) {
        f.c cVarM23254a = f.m23254a(internalGetFieldAccessorTable(), kVar);
        C18007q.g gVar = cVarM23254a.f57196e;
        if (gVar != null) {
            return hasField(gVar);
        }
        return ((C17949K.c) invokeOrDie(cVarM23254a.f57193b, this, new Object[0])).getNumber() != 0;
    }

    public abstract f internalGetFieldAccessorTable();

    public C17972X internalGetMapField(int i10) {
        throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
        for (C18007q.g gVar : getDescriptorForType().m23948s()) {
            if (gVar.m23966v() && !hasField(gVar)) {
                return false;
            }
            if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                if (gVar.mo23196i()) {
                    Iterator it = ((List) getField(gVar)).iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC17982d0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(gVar) && !((InterfaceC17982d0) getField(gVar)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Deprecated
    public void mergeFromAndMakeImmutableInternal(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
        C18018v0 c18018v0 = C18018v0.f57972c;
        c18018v0.getClass();
        InterfaceC17930A0 interfaceC17930A0M23991a = c18018v0.m23991a(getClass());
        try {
            C17993j c17993j = abstractC17991i.f57344d;
            if (c17993j == null) {
                c17993j = new C17993j(abstractC17991i);
            }
            interfaceC17930A0M23991a.mo23091g(this, c17993j, c18021x);
            interfaceC17930A0M23991a.mo23086b(this);
        } catch (C17951L e10) {
            e10.f57255a = this;
            throw e10;
        } catch (IOException e11) {
            C17951L c17951l = new C17951L(e11);
            c17951l.f57255a = this;
            throw c17951l;
        }
    }

    public abstract InterfaceC17982d0.a newBuilderForType(c cVar);

    @Override // com.google.protobuf.AbstractC17975a
    public InterfaceC17982d0.a newBuilderForType(AbstractC17975a.b bVar) {
        return newBuilderForType((c) new a(bVar));
    }

    public Object newInstance(g gVar) {
        throw new UnsupportedOperationException("This method must be overridden by the subclass.");
    }

    public boolean parseUnknownField(AbstractC17991i abstractC17991i, C17954M0.a aVar, C18021x c18021x, int i10) throws IOException {
        abstractC17991i.getClass();
        return aVar.m23318e(i10, abstractC17991i);
    }

    public boolean parseUnknownFieldProto3(AbstractC17991i abstractC17991i, C17954M0.a aVar, C18021x c18021x, int i10) throws IOException {
        return parseUnknownField(abstractC17991i, aVar, c18021x, i10);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new AbstractC17943H.e(this);
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        C17996k0.m23620f(this, getAllFieldsRaw(), abstractC17995k);
    }

    /* JADX INFO: renamed from: com.google.protobuf.I$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<MessageType extends e> extends AbstractC17945I implements InterfaceC17994j0 {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a */
        public final C17935D<C18007q.g> f57184a;

        public e() {
            this.f57184a = new C17935D<>();
        }

        /* JADX INFO: renamed from: a */
        public final void m23253a(C18007q.g gVar) {
            if (gVar.f57921h != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0
        public final Map<C18007q.g, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(this.f57184a.m23168g());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final Map<C18007q.g, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(this.f57184a.m23168g());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0
        public final Object getField(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.getField(gVar);
            }
            m23253a(gVar);
            Object objM23169h = this.f57184a.m23169h(gVar);
            if (objM23169h != null) {
                return objM23169h;
            }
            if (gVar.mo23196i()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE ? C18011s.m23981a(gVar.m23962r()) : gVar.m23960p();
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final Object getRepeatedField(C18007q.g gVar, int i10) {
            if (!gVar.f57915b.m23768g()) {
                return super.getRepeatedField(gVar, i10);
            }
            m23253a(gVar);
            C17935D<C18007q.g> c17935d = this.f57184a;
            c17935d.getClass();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objM23169h = c17935d.m23169h(gVar);
            if (objM23169h != null) {
                return ((List) objM23169h).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final int getRepeatedFieldCount(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.getRepeatedFieldCount(gVar);
            }
            m23253a(gVar);
            C17935D<C18007q.g> c17935d = this.f57184a;
            c17935d.getClass();
            if (!gVar.mo23196i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objM23169h = c17935d.m23169h(gVar);
            if (objM23169h == null) {
                return 0;
            }
            return ((List) objM23169h).size();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0
        public final boolean hasField(C18007q.g gVar) {
            if (!gVar.f57915b.m23768g()) {
                return super.hasField(gVar);
            }
            m23253a(gVar);
            return this.f57184a.m23172l(gVar);
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && this.f57184a.m23173m();
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final void makeExtensionsImmutable() {
            this.f57184a.m23175q();
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final boolean parseUnknownField(AbstractC17991i abstractC17991i, C17954M0.a aVar, C18021x c18021x, int i10) throws IOException {
            abstractC17991i.getClass();
            return C17996k0.m23618d(abstractC17991i, aVar, c18021x, getDescriptorForType(), new C17996k0.c(this.f57184a), i10);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public final boolean parseUnknownFieldProto3(AbstractC17991i abstractC17991i, C17954M0.a aVar, C18021x c18021x, int i10) throws IOException {
            return parseUnknownField(abstractC17991i, aVar, c18021x, i10);
        }

        public e(d<MessageType, ?> dVar) {
            C17935D c17935dM23183b;
            super(dVar);
            C17935D.b<C18007q.g> bVar = dVar.f57183a;
            if (bVar == null) {
                c17935dM23183b = C17935D.f57113d;
            } else {
                c17935dM23183b = bVar.m23183b(true);
            }
            this.f57184a = c17935dM23183b;
        }
    }

    public static <M extends InterfaceC17982d0> M parseDelimitedWithIOException(InterfaceC18012s0<M> interfaceC18012s0, InputStream inputStream, C18021x c18021x) throws IOException {
        try {
            return interfaceC18012s0.parseDelimitedFrom(inputStream, c18021x);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public static <M extends InterfaceC17982d0> M parseWithIOException(InterfaceC18012s0<M> interfaceC18012s0, InputStream inputStream, C18021x c18021x) throws IOException {
        try {
            return interfaceC18012s0.parseFrom(inputStream, c18021x);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public AbstractC17945I(b<?> bVar) {
        this.unknownFields = bVar.getUnknownFields();
    }

    public static <M extends InterfaceC17982d0> M parseWithIOException(InterfaceC18012s0<M> interfaceC18012s0, AbstractC17991i abstractC17991i) throws IOException {
        try {
            return interfaceC18012s0.parseFrom(abstractC17991i);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public static C17949K.i mutableCopy(C17949K.i iVar) {
        int size = iVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C17966T c17966t = (C17966T) iVar;
        if (i10 >= c17966t.f57299c) {
            return new C17966T(Arrays.copyOf(c17966t.f57298b, i10), c17966t.f57299c);
        }
        throw new IllegalArgumentException();
    }

    public static <M extends InterfaceC17982d0> M parseWithIOException(InterfaceC18012s0<M> interfaceC18012s0, AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        try {
            return interfaceC18012s0.parseFrom(abstractC17991i, c18021x);
        } catch (C17951L e10) {
            throw e10.m23291i();
        }
    }

    public static C17949K.f mutableCopy(C17949K.f fVar) {
        int size = fVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C17939F c17939f = (C17939F) fVar;
        if (i10 >= c17939f.f57150c) {
            return new C17939F(Arrays.copyOf(c17939f.f57149b, i10), c17939f.f57150c);
        }
        throw new IllegalArgumentException();
    }

    public static C17949K.b mutableCopy(C17949K.b bVar) {
        int size = bVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C18009r c18009r = (C18009r) bVar;
        if (i10 >= c18009r.f57951c) {
            return new C18009r(Arrays.copyOf(c18009r.f57950b, i10), c18009r.f57951c);
        }
        throw new IllegalArgumentException();
    }

    public static C17949K.a mutableCopy(C17949K.a aVar) {
        int size = aVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C17985f c17985f = (C17985f) aVar;
        if (i10 >= c17985f.f57331c) {
            return new C17985f(Arrays.copyOf(c17985f.f57330b, i10), c17985f.f57331c);
        }
        throw new IllegalArgumentException();
    }

    public void makeExtensionsImmutable() {
    }
}
