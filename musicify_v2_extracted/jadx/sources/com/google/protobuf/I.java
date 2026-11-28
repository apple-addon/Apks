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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I extends AbstractC4876a implements Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected M0 unknownFields;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC4876a.b f55704a;

        public a(AbstractC4876a.b bVar) {
            this.f55704a = bVar;
        }

        @Override // com.google.protobuf.AbstractC4876a.b
        public final void a() {
            this.f55704a.a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<BuilderType extends b<BuilderType>> extends AbstractC4876a.AbstractC0645a<BuilderType> {
        private c builderParent;
        private boolean isClean;
        private b<BuilderType>.a meAsParent;
        private Object unknownFieldsOrBuilder;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements c {
            public a() {
            }

            @Override // com.google.protobuf.AbstractC4876a.b
            public final void a() {
                b.this.onChanged();
            }
        }

        public b() {
            this(null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<C4908q.g, Object> getAllFieldsMutable() {
            TreeMap treeMap = new TreeMap();
            List<C4908q.g> listS = internalGetFieldAccessorTable().f55708a.s();
            int i10 = 0;
            while (i10 < listS.size()) {
                C4908q.g oneofFieldDescriptor = listS.get(i10);
                C4908q.k kVar = oneofFieldDescriptor.f56427k;
                if (kVar != null) {
                    i10 += kVar.f56444f - 1;
                    if (hasOneof(kVar)) {
                        oneofFieldDescriptor = getOneofFieldDescriptor(kVar);
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    }
                } else if (oneofFieldDescriptor.i()) {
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

        private BuilderType setUnknownFieldsInternal(M0 m10) {
            this.unknownFieldsOrBuilder = m10;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo27clear() {
            this.unknownFieldsOrBuilder = M0.f55778b;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void dispose() {
            this.builderParent = null;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public Map<C4908q.g, Object> getAllFields() {
            return Collections.unmodifiableMap(getAllFieldsMutable());
        }

        public C4908q.b getDescriptorForType() {
            return internalGetFieldAccessorTable().f55708a;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public Object getField(C4908q.g gVar) {
            Object objO = f.b(internalGetFieldAccessorTable(), gVar).o(this);
            return gVar.i() ? Collections.unmodifiableList((List) objO) : objO;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public InterfaceC4883d0.a getFieldBuilder(C4908q.g gVar) {
            return f.b(internalGetFieldAccessorTable(), gVar).h(this);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
            f.c cVarA = f.a(internalGetFieldAccessorTable(), kVar);
            C4908q.g gVar = cVarA.f55719e;
            if (gVar != null) {
                if (hasField(gVar)) {
                    return gVar;
                }
                return null;
            }
            int number = ((K.c) I.invokeOrDie(cVarA.f55717c, this, new Object[0])).getNumber();
            if (number > 0) {
                return cVarA.f55715a.q(number);
            }
            return null;
        }

        public c getParentForChildren() {
            if (this.meAsParent == null) {
                this.meAsParent = new a();
            }
            return this.meAsParent;
        }

        public Object getRepeatedField(C4908q.g gVar, int i10) {
            return f.b(internalGetFieldAccessorTable(), gVar).n(this, i10);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public InterfaceC4883d0.a getRepeatedFieldBuilder(C4908q.g gVar, int i10) {
            return f.b(internalGetFieldAccessorTable(), gVar).a(this, i10);
        }

        public int getRepeatedFieldCount(C4908q.g gVar) {
            return f.b(internalGetFieldAccessorTable(), gVar).c(this);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public M0.a getUnknownFieldSetBuilder() {
            Object obj = this.unknownFieldsOrBuilder;
            if (obj instanceof M0) {
                M0 m10 = (M0) obj;
                m10.getClass();
                M0.a aVar = new M0.a();
                aVar.g(m10);
                this.unknownFieldsOrBuilder = aVar;
            }
            onChanged();
            return (M0.a) this.unknownFieldsOrBuilder;
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            Object obj = this.unknownFieldsOrBuilder;
            return obj instanceof M0 ? (M0) obj : ((M0.a) obj).build();
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public boolean hasField(C4908q.g gVar) {
            return f.b(internalGetFieldAccessorTable(), gVar).p(this);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public boolean hasOneof(C4908q.k kVar) {
            f.c cVarA = f.a(internalGetFieldAccessorTable(), kVar);
            C4908q.g gVar = cVarA.f55719e;
            if (gVar != null) {
                return hasField(gVar);
            }
            return ((K.c) I.invokeOrDie(cVarA.f55717c, this, new Object[0])).getNumber() != 0;
        }

        public abstract f internalGetFieldAccessorTable();

        public X internalGetMapField(int i10) {
            throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
        }

        public X internalGetMutableMapField(int i10) {
            throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
        }

        public boolean isClean() {
            return this.isClean;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            for (C4908q.g gVar : getDescriptorForType().s()) {
                if (gVar.v() && !hasField(gVar)) {
                    return false;
                }
                if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                    if (gVar.i()) {
                        Iterator it = ((List) getField(gVar)).iterator();
                        while (it.hasNext()) {
                            if (!((InterfaceC4883d0) it.next()).isInitialized()) {
                                return false;
                            }
                        }
                    } else if (hasField(gVar) && !((InterfaceC4883d0) getField(gVar)).isInitialized()) {
                        return false;
                    }
                }
            }
            return true;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void markClean() {
            this.isClean = true;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] */
        public BuilderType mo30mergeUnknownFields(M0 m10) {
            M0 m11 = M0.f55778b;
            if (m11.equals(m10)) {
                return this;
            }
            if (m11.equals(this.unknownFieldsOrBuilder)) {
                this.unknownFieldsOrBuilder = m10;
                onChanged();
                return this;
            }
            getUnknownFieldSetBuilder().g(m10);
            onChanged();
            return this;
        }

        public final void mergeUnknownLengthDelimitedField(int i10, AbstractC4890h abstractC4890h) {
            M0.a unknownFieldSetBuilder = getUnknownFieldSetBuilder();
            if (i10 > 0) {
                unknownFieldSetBuilder.b(i10).a(abstractC4890h);
                return;
            }
            unknownFieldSetBuilder.getClass();
            throw new IllegalArgumentException(i10 + " is not a valid field number.");
        }

        public final void mergeUnknownVarintField(int i10, int i11) {
            getUnknownFieldSetBuilder().h(i10, i11);
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public InterfaceC4883d0.a newBuilderForField(C4908q.g gVar) {
            return f.b(internalGetFieldAccessorTable(), gVar).j();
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
            cVar.a();
            this.isClean = false;
        }

        public boolean parseUnknownField(AbstractC4892i abstractC4892i, C4919x c4919x, int i10) throws IOException {
            abstractC4892i.getClass();
            return getUnknownFieldSetBuilder().e(i10, abstractC4892i);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void setUnknownFieldSetBuilder(M0.a aVar) {
            this.unknownFieldsOrBuilder = aVar;
            onChanged();
        }

        public BuilderType setUnknownFieldsProto3(M0 m10) {
            return (BuilderType) setUnknownFieldsInternal(m10);
        }

        public b(c cVar) {
            this.unknownFieldsOrBuilder = M0.f55778b;
            this.builderParent = cVar;
        }

        public BuilderType addRepeatedField(C4908q.g gVar, Object obj) {
            f.b(internalGetFieldAccessorTable(), gVar).i(this, obj);
            return this;
        }

        public BuilderType clearField(C4908q.g gVar) {
            f.b(internalGetFieldAccessorTable(), gVar).d(this);
            return this;
        }

        public BuilderType setField(C4908q.g gVar, Object obj) {
            f.b(internalGetFieldAccessorTable(), gVar).g(this, obj);
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] */
        public BuilderType mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            f.b(internalGetFieldAccessorTable(), gVar).m(this, i10, obj);
            return this;
        }

        public BuilderType setUnknownFields(M0 m10) {
            return (BuilderType) setUnknownFieldsInternal(m10);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] */
        public BuilderType mo28clearOneof(C4908q.k kVar) {
            I.invokeOrDie(f.a(internalGetFieldAccessorTable(), kVar).f55718d, this, new Object[0]);
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo29clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.mergeFrom(buildPartial());
            return buildertype;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c extends AbstractC4876a.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends e, BuilderType extends d<MessageType, BuilderType>> extends b<BuilderType> implements InterfaceC4895j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D.b<C4908q.g> f55706a;

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuilderType addRepeatedField(C4908q.g gVar, Object obj) {
            if (!gVar.f56419b.g()) {
                return (BuilderType) super.addRepeatedField(gVar, obj);
            }
            j(gVar);
            e();
            this.f55706a.a(gVar, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo27clear() {
            this.f55706a = null;
            return (BuilderType) super.mo27clear();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType clearField(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return (BuilderType) super.clearField(gVar);
            }
            j(gVar);
            e();
            this.f55706a.c(gVar);
            onChanged();
            return this;
        }

        public final void e() {
            if (this.f55706a == null) {
                D d10 = D.f55636d;
                int i10 = E0.f55649h;
                D0 d11 = new D0(16);
                D.b<C4908q.g> bVar = new D.b<>();
                bVar.f55642a = d11;
                bVar.f55644c = true;
                this.f55706a = bVar;
            }
        }

        public final boolean f() {
            D.b<C4908q.g> bVar = this.f55706a;
            if (bVar == null) {
                return true;
            }
            return bVar.i();
        }

        public final void g(e eVar) {
            if (eVar.f55707a != null) {
                e();
                this.f55706a.j(eVar.f55707a);
                onChanged();
            }
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final Map<C4908q.g, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable();
            D.b<C4908q.g> bVar = this.f55706a;
            if (bVar != null) {
                allFieldsMutable.putAll(bVar.e());
            }
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final Object getField(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.getField(gVar);
            }
            j(gVar);
            D.b<C4908q.g> bVar = this.f55706a;
            Object objM = bVar == null ? null : D.b.m(gVar, bVar.f(gVar), true);
            if (objM == null) {
                return gVar.f56424g.e() == C4908q.g.b.MESSAGE ? C4911s.a(gVar.r()) : gVar.p();
            }
            return objM;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a getFieldBuilder(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.getFieldBuilder(gVar);
            }
            j(gVar);
            if (gVar.f56424g.e() != C4908q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            e();
            Object objF = this.f55706a.f(gVar);
            if (objF == null) {
                C4911s.c cVar = new C4911s.c(gVar.r());
                this.f55706a.o(gVar, cVar);
                onChanged();
                return cVar;
            }
            if (objF instanceof InterfaceC4883d0.a) {
                return (InterfaceC4883d0.a) objF;
            }
            if (!(objF instanceof InterfaceC4883d0)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC4883d0.a builder = ((InterfaceC4883d0) objF).toBuilder();
            this.f55706a.o(gVar, builder);
            onChanged();
            return builder;
        }

        @Override // com.google.protobuf.I.b
        public final Object getRepeatedField(C4908q.g gVar, int i10) {
            if (!gVar.f56419b.g()) {
                return super.getRepeatedField(gVar, i10);
            }
            j(gVar);
            D.b<C4908q.g> bVar = this.f55706a;
            if (bVar == null) {
                throw new IndexOutOfBoundsException();
            }
            if (bVar.f55645d) {
                bVar.d();
            }
            return D.b.l(bVar.g(gVar, i10), true);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final InterfaceC4883d0.a getRepeatedFieldBuilder(C4908q.g gVar, int i10) {
            if (!gVar.f56419b.g()) {
                return super.getRepeatedFieldBuilder(gVar, i10);
            }
            j(gVar);
            e();
            if (gVar.f56424g.e() != C4908q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            Object objG = this.f55706a.g(gVar, i10);
            if (objG instanceof InterfaceC4883d0.a) {
                return (InterfaceC4883d0.a) objG;
            }
            if (!(objG instanceof InterfaceC4883d0)) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC4883d0.a builder = ((InterfaceC4883d0) objG).toBuilder();
            this.f55706a.p(gVar, i10, builder);
            onChanged();
            return builder;
        }

        @Override // com.google.protobuf.I.b
        public final int getRepeatedFieldCount(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.getRepeatedFieldCount(gVar);
            }
            j(gVar);
            D.b<C4908q.g> bVar = this.f55706a;
            if (bVar == null) {
                return 0;
            }
            bVar.getClass();
            if (!gVar.i()) {
                throw new IllegalArgumentException("getRepeatedFieldCount() can only be called on repeated fields.");
            }
            Object objF = bVar.f(gVar);
            if (objF == null) {
                return 0;
            }
            return ((List) objF).size();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public BuilderType setField(C4908q.g gVar, Object obj) {
            if (!gVar.f56419b.g()) {
                return (BuilderType) super.setField(gVar, obj);
            }
            j(gVar);
            e();
            this.f55706a.o(gVar, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.hasField(gVar);
            }
            j(gVar);
            D.b<C4908q.g> bVar = this.f55706a;
            if (bVar == null) {
                return false;
            }
            return bVar.h(gVar);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BuilderType mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            if (!gVar.f56419b.g()) {
                return (BuilderType) super.mo31setRepeatedField(gVar, i10, obj);
            }
            j(gVar);
            e();
            this.f55706a.p(gVar, i10, obj);
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && f();
        }

        public final void j(C4908q.g gVar) {
            if (gVar.f56425h != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a newBuilderForField(C4908q.g gVar) {
            return gVar.f56419b.g() ? new C4911s.c(gVar.r()) : super.newBuilderForField(gVar);
        }

        @Override // com.google.protobuf.I.b
        public final boolean parseUnknownField(AbstractC4892i abstractC4892i, C4919x c4919x, int i10) throws IOException {
            e();
            abstractC4892i.getClass();
            return C4897k0.d(abstractC4892i, getUnknownFieldSetBuilder(), c4919x, getDescriptorForType(), new C4897k0.d(this.f55706a), i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4908q.b f55708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a[] f55709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String[] f55710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c[] f55711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f55712e = false;

        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            InterfaceC4883d0.a a(b bVar, int i10);

            Object b(I i10);

            int c(b bVar);

            void d(b bVar);

            Object e(int i10, I i11);

            int f(I i10);

            void g(b bVar, Object obj);

            InterfaceC4883d0.a h(b bVar);

            void i(b bVar, Object obj);

            InterfaceC4883d0.a j();

            Object k(I i10);

            boolean l(I i10);

            void m(b bVar, int i10, Object obj);

            Object n(b bVar, int i10);

            Object o(b bVar);

            boolean p(b bVar);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C4908q.g f55713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final V f55714b;

            public b(C4908q.g gVar, Class cls) {
                this.f55713a = gVar;
                this.f55714b = ((I) I.invokeOrDie(I.getMethodOrDie(cls, "getDefaultInstance", new Class[0]), null, new Object[0])).internalGetMapField(gVar.f56419b.f56119c).f55833e.f55834a;
            }

            @Override // com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a a(b bVar, int i10) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }

            @Override // com.google.protobuf.I.f.a
            public final Object b(I i10) {
                return k(i10);
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(b bVar) {
                return bVar.internalGetMapField(this.f55713a.f56419b.f56119c).d().size();
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(b bVar) {
                ((ArrayList) bVar.internalGetMutableMapField(this.f55713a.f56419b.f56119c).f()).clear();
            }

            @Override // com.google.protobuf.I.f.a
            public final Object e(int i10, I i11) {
                return i11.internalGetMapField(this.f55713a.f56419b.f56119c).d().get(i10);
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(I i10) {
                return i10.internalGetMapField(this.f55713a.f56419b.f56119c).d().size();
            }

            @Override // com.google.protobuf.I.f.a
            public final void g(b bVar, Object obj) {
                d(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    i(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a h(b bVar) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }

            @Override // com.google.protobuf.I.f.a
            public final void i(b bVar, Object obj) {
                List<InterfaceC4883d0> listF = bVar.internalGetMutableMapField(this.f55713a.f56419b.f56119c).f();
                InterfaceC4883d0 interfaceC4883d0Build = (InterfaceC4883d0) obj;
                if (interfaceC4883d0Build == null) {
                    interfaceC4883d0Build = null;
                } else if (!this.f55714b.getClass().isInstance(interfaceC4883d0Build)) {
                    interfaceC4883d0Build = new V.a(true, true).mergeFrom(interfaceC4883d0Build).build();
                }
                ((ArrayList) listF).add(interfaceC4883d0Build);
            }

            @Override // com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a j() {
                this.f55714b.getClass();
                throw null;
            }

            @Override // com.google.protobuf.I.f.a
            public final Object k(I i10) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < f(i10); i11++) {
                    arrayList.add(e(i11, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(I i10) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }

            @Override // com.google.protobuf.I.f.a
            public final void m(b bVar, int i10, Object obj) {
                List<InterfaceC4883d0> listF = bVar.internalGetMutableMapField(this.f55713a.f56419b.f56119c).f();
                InterfaceC4883d0 interfaceC4883d0Build = (InterfaceC4883d0) obj;
                if (interfaceC4883d0Build == null) {
                    interfaceC4883d0Build = null;
                } else if (!this.f55714b.getClass().isInstance(interfaceC4883d0Build)) {
                    interfaceC4883d0Build = new V.a(true, true).mergeFrom(interfaceC4883d0Build).build();
                }
                ((ArrayList) listF).set(i10, interfaceC4883d0Build);
            }

            @Override // com.google.protobuf.I.f.a
            public final Object n(b bVar, int i10) {
                return bVar.internalGetMapField(this.f55713a.f56419b.f56119c).d().get(i10);
            }

            @Override // com.google.protobuf.I.f.a
            public final Object o(b bVar) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < c(bVar); i10++) {
                    arrayList.add(n(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(b bVar) {
                throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final C4908q.b f55715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Method f55716b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Method f55717c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Method f55718d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final C4908q.g f55719e;

            public c(C4908q.b bVar, int i10, String str, Class<? extends I> cls, Class<? extends b> cls2) {
                this.f55715a = bVar;
                C4908q.k kVar = bVar.u().get(i10);
                if (kVar.o()) {
                    this.f55716b = null;
                    this.f55717c = null;
                    this.f55719e = (C4908q.g) Collections.unmodifiableList(Arrays.asList(kVar.f56445g)).get(0);
                } else {
                    this.f55716b = I.getMethodOrDie(cls, F9.j.c("get", str, "Case"), new Class[0]);
                    this.f55717c = I.getMethodOrDie(cls2, F9.j.c("get", str, "Case"), new Class[0]);
                    this.f55719e = null;
                }
                this.f55718d = I.getMethodOrDie(cls2, A.b.e("clear", str), new Class[0]);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final C4908q.e f55720c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Method f55721d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Method f55722e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f55723f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Method f55724g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final Method f55725h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final Method f55726i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final Method f55727j;

            public d(C4908q.g gVar, String str, Class<? extends I> cls, Class<? extends b> cls2) {
                super(str, cls, cls2);
                this.f55720c = gVar.q();
                this.f55721d = I.getMethodOrDie(this.f55728a, "valueOf", C4908q.f.class);
                this.f55722e = I.getMethodOrDie(this.f55728a, "getValueDescriptor", new Class[0]);
                boolean z10 = gVar.f56421d.r() == C4908q.h.a.PROTO3;
                this.f55723f = z10;
                if (z10) {
                    String strC = F9.j.c("get", str, "Value");
                    Class cls3 = Integer.TYPE;
                    this.f55724g = I.getMethodOrDie(cls, strC, cls3);
                    this.f55725h = I.getMethodOrDie(cls2, F9.j.c("get", str, "Value"), cls3);
                    this.f55726i = I.getMethodOrDie(cls2, F9.j.c("set", str, "Value"), cls3, cls3);
                    this.f55727j = I.getMethodOrDie(cls2, F9.j.c("add", str, "Value"), cls3);
                }
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final Object e(int i10, I i11) {
                if (!this.f55723f) {
                    return I.invokeOrDie(this.f55722e, super.e(i10, i11), new Object[0]);
                }
                return this.f55720c.p(((Integer) I.invokeOrDie(this.f55724g, i11, Integer.valueOf(i10))).intValue());
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void i(b bVar, Object obj) {
                if (this.f55723f) {
                    I.invokeOrDie(this.f55727j, bVar, Integer.valueOf(((C4908q.f) obj).f56414b.f56090c));
                } else {
                    super.i(bVar, I.invokeOrDie(this.f55721d, null, obj));
                }
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final Object k(I i10) {
                ArrayList arrayList = new ArrayList();
                int iF = f(i10);
                for (int i11 = 0; i11 < iF; i11++) {
                    arrayList.add(e(i11, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void m(b bVar, int i10, Object obj) {
                if (this.f55723f) {
                    I.invokeOrDie(this.f55726i, bVar, Integer.valueOf(i10), Integer.valueOf(((C4908q.f) obj).f56414b.f56090c));
                } else {
                    super.m(bVar, i10, I.invokeOrDie(this.f55721d, null, obj));
                }
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final Object n(b bVar, int i10) {
                if (!this.f55723f) {
                    return I.invokeOrDie(this.f55722e, super.n(bVar, i10), new Object[0]);
                }
                return this.f55720c.p(((Integer) I.invokeOrDie(this.f55725h, bVar, Integer.valueOf(i10))).intValue());
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final Object o(b bVar) {
                ArrayList arrayList = new ArrayList();
                int iC = c(bVar);
                for (int i10 = 0; i10 < iC; i10++) {
                    arrayList.add(n(bVar, i10));
                }
                return Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class e implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Class f55728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final a f55729b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Method f55730a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final Method f55731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Method f55732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final Method f55733d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final Method f55734e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final Method f55735f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final Method f55736g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final Method f55737h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final Method f55738i;

                public a(String str, Class cls, Class cls2) {
                    this.f55730a = I.getMethodOrDie(cls, F9.j.c("get", str, "List"), new Class[0]);
                    this.f55731b = I.getMethodOrDie(cls2, F9.j.c("get", str, "List"), new Class[0]);
                    String strE = A.b.e("get", str);
                    Class cls3 = Integer.TYPE;
                    Method methodOrDie = I.getMethodOrDie(cls, strE, cls3);
                    this.f55732c = methodOrDie;
                    this.f55733d = I.getMethodOrDie(cls2, A.b.e("get", str), cls3);
                    Class<?> returnType = methodOrDie.getReturnType();
                    this.f55734e = I.getMethodOrDie(cls2, A.b.e("set", str), cls3, returnType);
                    this.f55735f = I.getMethodOrDie(cls2, A.b.e("add", str), returnType);
                    this.f55736g = I.getMethodOrDie(cls, F9.j.c("get", str, "Count"), new Class[0]);
                    this.f55737h = I.getMethodOrDie(cls2, F9.j.c("get", str, "Count"), new Class[0]);
                    this.f55738i = I.getMethodOrDie(cls2, A.b.e("clear", str), new Class[0]);
                }
            }

            public e(String str, Class cls, Class cls2) {
                a aVar = new a(str, cls, cls2);
                this.f55728a = aVar.f55732c.getReturnType();
                this.f55729b = aVar;
            }

            @Override // com.google.protobuf.I.f.a
            public InterfaceC4883d0.a a(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public final Object b(I i10) {
                return k(i10);
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(b bVar) {
                return ((Integer) I.invokeOrDie(this.f55729b.f55737h, bVar, new Object[0])).intValue();
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(b bVar) {
                I.invokeOrDie(this.f55729b.f55738i, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public Object e(int i10, I i11) {
                return I.invokeOrDie(this.f55729b.f55732c, i11, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(I i10) {
                return ((Integer) I.invokeOrDie(this.f55729b.f55736g, i10, new Object[0])).intValue();
            }

            @Override // com.google.protobuf.I.f.a
            public final void g(b bVar, Object obj) {
                d(bVar);
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    i(bVar, it.next());
                }
            }

            @Override // com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a h(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public void i(b bVar, Object obj) {
                I.invokeOrDie(this.f55729b.f55735f, bVar, obj);
            }

            @Override // com.google.protobuf.I.f.a
            public InterfaceC4883d0.a j() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public Object k(I i10) {
                return I.invokeOrDie(this.f55729b.f55730a, i10, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(I i10) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }

            @Override // com.google.protobuf.I.f.a
            public void m(b bVar, int i10, Object obj) {
                I.invokeOrDie(this.f55729b.f55734e, bVar, Integer.valueOf(i10), obj);
            }

            @Override // com.google.protobuf.I.f.a
            public Object n(b bVar, int i10) {
                return I.invokeOrDie(this.f55729b.f55733d, bVar, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.I.f.a
            public Object o(b bVar) {
                return I.invokeOrDie(this.f55729b.f55731b, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(b bVar) {
                throw new UnsupportedOperationException("hasField() called on a repeated field.");
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0642f extends e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Method f55739c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final Method f55740d;

            public C0642f(String str, Class cls, Class cls2) {
                super(str, cls, cls2);
                this.f55739c = I.getMethodOrDie(this.f55728a, "newBuilder", new Class[0]);
                this.f55740d = I.getMethodOrDie(cls2, F9.j.c("get", str, "Builder"), Integer.TYPE);
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a a(b bVar, int i10) {
                return (InterfaceC4883d0.a) I.invokeOrDie(this.f55740d, bVar, Integer.valueOf(i10));
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void i(b bVar, Object obj) {
                if (!this.f55728a.isInstance(obj)) {
                    obj = ((InterfaceC4883d0.a) I.invokeOrDie(this.f55739c, null, new Object[0])).mergeFrom((InterfaceC4883d0) obj).build();
                }
                super.i(bVar, obj);
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a j() {
                return (InterfaceC4883d0.a) I.invokeOrDie(this.f55739c, null, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void m(b bVar, int i10, Object obj) {
                if (!this.f55728a.isInstance(obj)) {
                    obj = ((InterfaceC4883d0.a) I.invokeOrDie(this.f55739c, null, new Object[0])).mergeFrom((InterfaceC4883d0) obj).build();
                }
                super.m(bVar, i10, obj);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final C4908q.e f55741f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Method f55742g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final Method f55743h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final boolean f55744i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final Method f55745j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final Method f55746k;
            public final Method l;

            public g(C4908q.g gVar, String str, Class<? extends I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f55741f = gVar.q();
                this.f55742g = I.getMethodOrDie(this.f55747a, "valueOf", C4908q.f.class);
                this.f55743h = I.getMethodOrDie(this.f55747a, "getValueDescriptor", new Class[0]);
                boolean z10 = gVar.f56421d.r() == C4908q.h.a.PROTO3;
                this.f55744i = z10;
                if (z10) {
                    this.f55745j = I.getMethodOrDie(cls, F9.j.c("get", str, "Value"), new Class[0]);
                    this.f55746k = I.getMethodOrDie(cls2, F9.j.c("get", str, "Value"), new Class[0]);
                    this.l = I.getMethodOrDie(cls2, F9.j.c("set", str, "Value"), Integer.TYPE);
                }
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(b bVar, Object obj) {
                if (this.f55744i) {
                    I.invokeOrDie(this.l, bVar, Integer.valueOf(((C4908q.f) obj).f56414b.f56090c));
                } else {
                    super.g(bVar, I.invokeOrDie(this.f55742g, null, obj));
                }
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final Object k(I i10) {
                if (this.f55744i) {
                    return this.f55741f.p(((Integer) I.invokeOrDie(this.f55745j, i10, new Object[0])).intValue());
                }
                return I.invokeOrDie(this.f55743h, super.k(i10), new Object[0]);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final Object o(b bVar) {
                if (this.f55744i) {
                    return this.f55741f.p(((Integer) I.invokeOrDie(this.f55746k, bVar, new Object[0])).intValue());
                }
                return I.invokeOrDie(this.f55743h, super.o(bVar), new Object[0]);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class h implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Class<?> f55747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final C4908q.g f55748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f55749c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f55750d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final a f55751e;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final Method f55752a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final Method f55753b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final Method f55754c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final Method f55755d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final Method f55756e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final Method f55757f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final Method f55758g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final Method f55759h;

                public a(String str, Class cls, Class cls2, String str2, boolean z10, boolean z11) {
                    Method methodOrDie = I.getMethodOrDie(cls, A.b.e("get", str), new Class[0]);
                    this.f55752a = methodOrDie;
                    this.f55753b = I.getMethodOrDie(cls2, A.b.e("get", str), new Class[0]);
                    this.f55754c = I.getMethodOrDie(cls2, A.b.e("set", str), methodOrDie.getReturnType());
                    this.f55755d = z11 ? I.getMethodOrDie(cls, A.b.e("has", str), new Class[0]) : null;
                    this.f55756e = z11 ? I.getMethodOrDie(cls2, A.b.e("has", str), new Class[0]) : null;
                    this.f55757f = I.getMethodOrDie(cls2, A.b.e("clear", str), new Class[0]);
                    this.f55758g = z10 ? I.getMethodOrDie(cls, F9.j.c("get", str2, "Case"), new Class[0]) : null;
                    this.f55759h = z10 ? I.getMethodOrDie(cls2, F9.j.c("get", str2, "Case"), new Class[0]) : null;
                }
            }

            public h(C4908q.g gVar, String str, Class<? extends I> cls, Class<? extends b> cls2, String str2) {
                C4908q.k kVar = gVar.f56427k;
                boolean z10 = (kVar == null || kVar.o()) ? false : true;
                this.f55749c = z10;
                C4908q.h hVar = gVar.f56421d;
                C4908q.h.a aVarR = hVar.r();
                C4908q.h.a aVar = C4908q.h.a.PROTO2;
                boolean z11 = aVarR == aVar || gVar.f56423f || (hVar.r() == aVar && gVar.t() && gVar.f56427k == null) || (!z10 && gVar.f56424g.e() == C4908q.g.b.MESSAGE);
                this.f55750d = z11;
                a aVar2 = new a(str, cls, cls2, str2, z10, z11);
                this.f55748b = gVar;
                this.f55747a = aVar2.f55752a.getReturnType();
                this.f55751e = aVar2;
            }

            @Override // com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a a(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public Object b(I i10) {
                return k(i10);
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(b bVar) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(b bVar) {
                I.invokeOrDie(this.f55751e.f55757f, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public final Object e(int i10, I i11) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(I i10) {
                throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public void g(b bVar, Object obj) {
                I.invokeOrDie(this.f55751e.f55754c, bVar, obj);
            }

            @Override // com.google.protobuf.I.f.a
            public InterfaceC4883d0.a h(b bVar) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public final void i(b bVar, Object obj) {
                throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public InterfaceC4883d0.a j() {
                throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
            }

            @Override // com.google.protobuf.I.f.a
            public Object k(I i10) {
                return I.invokeOrDie(this.f55751e.f55752a, i10, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(I i10) {
                boolean z10 = this.f55750d;
                a aVar = this.f55751e;
                if (z10) {
                    return ((Boolean) I.invokeOrDie(aVar.f55755d, i10, new Object[0])).booleanValue();
                }
                boolean z11 = this.f55749c;
                C4908q.g gVar = this.f55748b;
                if (z11) {
                    return ((K.c) I.invokeOrDie(aVar.f55758g, i10, new Object[0])).getNumber() == gVar.f56419b.f56119c;
                }
                return !k(i10).equals(gVar.p());
            }

            @Override // com.google.protobuf.I.f.a
            public final void m(b bVar, int i10, Object obj) {
                throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public final Object n(b bVar, int i10) {
                throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
            }

            @Override // com.google.protobuf.I.f.a
            public Object o(b bVar) {
                return I.invokeOrDie(this.f55751e.f55753b, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(b bVar) {
                boolean z10 = this.f55750d;
                a aVar = this.f55751e;
                if (z10) {
                    return ((Boolean) I.invokeOrDie(aVar.f55756e, bVar, new Object[0])).booleanValue();
                }
                boolean z11 = this.f55749c;
                C4908q.g gVar = this.f55748b;
                if (z11) {
                    return ((K.c) I.invokeOrDie(aVar.f55759h, bVar, new Object[0])).getNumber() == gVar.f56419b.f56119c;
                }
                return !o(bVar).equals(gVar.p());
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Method f55760f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Method f55761g;

            public i(C4908q.g gVar, String str, Class<? extends I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f55760f = I.getMethodOrDie(this.f55747a, "newBuilder", new Class[0]);
                this.f55761g = I.getMethodOrDie(cls2, F9.j.c("get", str, "Builder"), new Class[0]);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(b bVar, Object obj) {
                if (!this.f55747a.isInstance(obj)) {
                    obj = ((InterfaceC4883d0.a) I.invokeOrDie(this.f55760f, null, new Object[0])).mergeFrom((InterfaceC4883d0) obj).buildPartial();
                }
                super.g(bVar, obj);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a h(b bVar) {
                return (InterfaceC4883d0.a) I.invokeOrDie(this.f55761g, bVar, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final InterfaceC4883d0.a j() {
                return (InterfaceC4883d0.a) I.invokeOrDie(this.f55760f, null, new Object[0]);
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final Method f55762f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final Method f55763g;

            public j(C4908q.g gVar, String str, Class<? extends I> cls, Class<? extends b> cls2, String str2) {
                super(gVar, str, cls, cls2, str2);
                this.f55762f = I.getMethodOrDie(cls, F9.j.c("get", str, "Bytes"), new Class[0]);
                I.getMethodOrDie(cls2, F9.j.c("get", str, "Bytes"), new Class[0]);
                this.f55763g = I.getMethodOrDie(cls2, F9.j.c("set", str, "Bytes"), AbstractC4890h.class);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final Object b(I i10) {
                return I.invokeOrDie(this.f55762f, i10, new Object[0]);
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(b bVar, Object obj) {
                if (obj instanceof AbstractC4890h) {
                    I.invokeOrDie(this.f55763g, bVar, obj);
                } else {
                    super.g(bVar, obj);
                }
            }
        }

        public f(C4908q.b bVar, String[] strArr) {
            this.f55708a = bVar;
            this.f55710c = strArr;
            this.f55709b = new a[bVar.s().size()];
            this.f55711d = new c[bVar.u().size()];
        }

        public static c a(f fVar, C4908q.k kVar) {
            fVar.getClass();
            if (kVar.f56443e == fVar.f55708a) {
                return fVar.f55711d[kVar.f56439a];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        public static a b(f fVar, C4908q.g gVar) {
            fVar.getClass();
            if (gVar.f56425h != fVar.f55708a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
            if (gVar.f56419b.g()) {
                throw new IllegalArgumentException("This type does not have extensions.");
            }
            return fVar.f55709b[gVar.f56418a];
        }

        public final void c(Class cls, Class cls2) {
            if (this.f55712e) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f55712e) {
                        return;
                    }
                    int length = this.f55709b.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        C4908q.g gVar = this.f55708a.s().get(i10);
                        C4908q.k kVar = gVar.f56427k;
                        String str = kVar != null ? this.f55710c[kVar.f56439a + length] : null;
                        if (gVar.i()) {
                            if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                                if (gVar.s()) {
                                    a[] aVarArr = this.f55709b;
                                    String str2 = this.f55710c[i10];
                                    aVarArr[i10] = new b(gVar, cls);
                                } else {
                                    this.f55709b[i10] = new C0642f(this.f55710c[i10], cls, cls2);
                                }
                            } else if (gVar.f56424g.e() == C4908q.g.b.ENUM) {
                                this.f55709b[i10] = new d(gVar, this.f55710c[i10], cls, cls2);
                            } else {
                                this.f55709b[i10] = new e(this.f55710c[i10], cls, cls2);
                            }
                        } else if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                            this.f55709b[i10] = new i(gVar, this.f55710c[i10], cls, cls2, str);
                        } else if (gVar.f56424g.e() == C4908q.g.b.ENUM) {
                            this.f55709b[i10] = new g(gVar, this.f55710c[i10], cls, cls2, str);
                        } else if (gVar.f56424g.e() == C4908q.g.b.STRING) {
                            this.f55709b[i10] = new j(gVar, this.f55710c[i10], cls, cls2, str);
                        } else {
                            this.f55709b[i10] = new h(gVar, this.f55710c[i10], cls, cls2, str);
                        }
                        i10++;
                    }
                    int length2 = this.f55711d.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        this.f55711d[i11] = new c(this.f55708a, i11, this.f55710c[i11 + length], cls, cls2);
                    }
                    this.f55712e = true;
                    this.f55710c = null;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f55764a = new g();
    }

    public I() {
        this.unknownFields = M0.f55778b;
    }

    public static boolean canUseUnsafe() {
        return R0.f55810e && R0.f55809d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends e<MessageType>, T> AbstractC4913t<MessageType, T> checkNotLite(AbstractC4915u<MessageType, T> abstractC4915u) {
        abstractC4915u.getClass();
        if (abstractC4915u instanceof AbstractC4913t) {
            return (AbstractC4913t) abstractC4915u;
        }
        throw new IllegalArgumentException("Expected non-lite extension.");
    }

    public static int computeStringSize(int i10, Object obj) {
        if (!(obj instanceof String)) {
            return AbstractC4896k.c(i10, (AbstractC4890h) obj);
        }
        return AbstractC4896k.p((String) obj) + AbstractC4896k.q(i10);
    }

    public static int computeStringSizeNoTag(Object obj) {
        return obj instanceof String ? AbstractC4896k.p((String) obj) : AbstractC4896k.d((AbstractC4890h) obj);
    }

    public static K.a emptyBooleanList() {
        return C4886f.f55851d;
    }

    public static K.b emptyDoubleList() {
        return r.f56452d;
    }

    public static K.f emptyFloatList() {
        return F.f55671d;
    }

    public static K.g emptyIntList() {
        return J.f55766d;
    }

    public static K.i emptyLongList() {
        return T.f55819d;
    }

    public static void enableAlwaysUseFieldBuildersForTesting() {
        setAlwaysUseFieldBuildersForTesting(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    public Map<C4908q.g, Object> getAllFieldsMutable(boolean z10) {
        TreeMap treeMap = new TreeMap();
        List<C4908q.g> listS = internalGetFieldAccessorTable().f55708a.s();
        int i10 = 0;
        while (i10 < listS.size()) {
            C4908q.g oneofFieldDescriptor = listS.get(i10);
            C4908q.k kVar = oneofFieldDescriptor.f56427k;
            if (kVar != null) {
                i10 += kVar.f56444f - 1;
                if (hasOneof(kVar)) {
                    oneofFieldDescriptor = getOneofFieldDescriptor(kVar);
                    if (z10 || oneofFieldDescriptor.f56424g.e() != C4908q.g.b.STRING) {
                        treeMap.put(oneofFieldDescriptor, getField(oneofFieldDescriptor));
                    } else {
                        treeMap.put(oneofFieldDescriptor, getFieldRaw(oneofFieldDescriptor));
                    }
                }
            } else if (oneofFieldDescriptor.i()) {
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
        return obj instanceof String ? ((String) obj).isEmpty() : ((AbstractC4890h) obj).isEmpty();
    }

    private static <V> void maybeSerializeBooleanEntryTo(AbstractC4896k abstractC4896k, Map<Boolean, V> map, V<Boolean, V> v9, int i10, boolean z10) throws IOException {
        if (map.containsKey(Boolean.valueOf(z10))) {
            v9.getClass();
            throw null;
        }
    }

    public static K.g mutableCopy(K.g gVar) {
        int size = gVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        J j10 = (J) gVar;
        if (i10 >= j10.f55768c) {
            return new J(Arrays.copyOf(j10.f55767b, i10), j10.f55768c);
        }
        throw new IllegalArgumentException();
    }

    public static K.a newBooleanList() {
        return new C4886f();
    }

    public static K.b newDoubleList() {
        return new r();
    }

    public static K.f newFloatList() {
        return new F();
    }

    public static K.g newIntList() {
        return new J();
    }

    public static K.i newLongList() {
        return new T();
    }

    public static <M extends InterfaceC4883d0> M parseDelimitedWithIOException(InterfaceC4912s0<M> interfaceC4912s0, InputStream inputStream) throws IOException {
        try {
            return interfaceC4912s0.parseDelimitedFrom(inputStream);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public static <M extends InterfaceC4883d0> M parseWithIOException(InterfaceC4912s0<M> interfaceC4912s0, InputStream inputStream) throws IOException {
        try {
            return interfaceC4912s0.parseFrom(inputStream);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public static <V> void serializeBooleanMapTo(AbstractC4896k abstractC4896k, X<Boolean, V> x10, V<Boolean, V> v9, int i10) throws IOException {
        Map<Boolean, V> mapE = x10.e();
        abstractC4896k.getClass();
        serializeMapTo(abstractC4896k, mapE, v9, i10);
    }

    public static <V> void serializeIntegerMapTo(AbstractC4896k abstractC4896k, X<Integer, V> x10, V<Integer, V> v9, int i10) throws IOException {
        Map<Integer, V> mapE = x10.e();
        abstractC4896k.getClass();
        serializeMapTo(abstractC4896k, mapE, v9, i10);
    }

    public static <V> void serializeLongMapTo(AbstractC4896k abstractC4896k, X<Long, V> x10, V<Long, V> v9, int i10) throws IOException {
        Map<Long, V> mapE = x10.e();
        abstractC4896k.getClass();
        serializeMapTo(abstractC4896k, mapE, v9, i10);
    }

    private static <K, V> void serializeMapTo(AbstractC4896k abstractC4896k, Map<K, V> map, V<K, V> v9, int i10) throws IOException {
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        if (it.hasNext()) {
            it.next();
            v9.getClass();
            throw null;
        }
    }

    public static <V> void serializeStringMapTo(AbstractC4896k abstractC4896k, X<String, V> x10, V<String, V> v9, int i10) throws IOException {
        Map<String, V> mapE = x10.e();
        abstractC4896k.getClass();
        serializeMapTo(abstractC4896k, mapE, v9, i10);
    }

    public static void setAlwaysUseFieldBuildersForTesting(boolean z10) {
        alwaysUseFieldBuilders = z10;
    }

    public static void writeString(AbstractC4896k abstractC4896k, int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            abstractC4896k.O(i10, (String) obj);
        } else {
            abstractC4896k.z(i10, (AbstractC4890h) obj);
        }
    }

    public static void writeStringNoTag(AbstractC4896k abstractC4896k, Object obj) throws IOException {
        if (obj instanceof String) {
            abstractC4896k.P((String) obj);
        } else {
            abstractC4896k.A((AbstractC4890h) obj);
        }
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public Map<C4908q.g, Object> getAllFields() {
        return Collections.unmodifiableMap(getAllFieldsMutable(false));
    }

    public Map<C4908q.g, Object> getAllFieldsRaw() {
        return Collections.unmodifiableMap(getAllFieldsMutable(true));
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public C4908q.b getDescriptorForType() {
        return internalGetFieldAccessorTable().f55708a;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public Object getField(C4908q.g gVar) {
        return f.b(internalGetFieldAccessorTable(), gVar).k(this);
    }

    public Object getFieldRaw(C4908q.g gVar) {
        return f.b(internalGetFieldAccessorTable(), gVar).b(this);
    }

    @Override // com.google.protobuf.AbstractC4876a
    public C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
        f.c cVarA = f.a(internalGetFieldAccessorTable(), kVar);
        C4908q.g gVar = cVarA.f55719e;
        if (gVar != null) {
            if (hasField(gVar)) {
                return gVar;
            }
            return null;
        }
        int number = ((K.c) invokeOrDie(cVarA.f55716b, this, new Object[0])).getNumber();
        if (number > 0) {
            return cVarA.f55715a.q(number);
        }
        return null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<? extends I> getParserForType() {
        throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
    }

    public Object getRepeatedField(C4908q.g gVar, int i10) {
        return f.b(internalGetFieldAccessorTable(), gVar).e(i10, this);
    }

    public int getRepeatedFieldCount(C4908q.g gVar) {
        return f.b(internalGetFieldAccessorTable(), gVar).f(this);
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iC = C4897k0.c(this, getAllFieldsRaw());
        this.memoizedSize = iC;
        return iC;
    }

    public M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public boolean hasField(C4908q.g gVar) {
        return f.b(internalGetFieldAccessorTable(), gVar).l(this);
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean hasOneof(C4908q.k kVar) {
        f.c cVarA = f.a(internalGetFieldAccessorTable(), kVar);
        C4908q.g gVar = cVarA.f55719e;
        if (gVar != null) {
            return hasField(gVar);
        }
        return ((K.c) invokeOrDie(cVarA.f55716b, this, new Object[0])).getNumber() != 0;
    }

    public abstract f internalGetFieldAccessorTable();

    public X internalGetMapField(int i10) {
        throw new RuntimeException("No map fields found in ".concat(getClass().getName()));
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
        for (C4908q.g gVar : getDescriptorForType().s()) {
            if (gVar.v() && !hasField(gVar)) {
                return false;
            }
            if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                if (gVar.i()) {
                    Iterator it = ((List) getField(gVar)).iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC4883d0) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (hasField(gVar) && !((InterfaceC4883d0) getField(gVar)).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Deprecated
    public void mergeFromAndMakeImmutableInternal(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
        v0 v0Var = v0.f56475c;
        v0Var.getClass();
        A0 a0A = v0Var.a(getClass());
        try {
            C4894j c4894j = abstractC4892i.f55866d;
            if (c4894j == null) {
                c4894j = new C4894j(abstractC4892i);
            }
            a0A.g(this, c4894j, c4919x);
            a0A.b(this);
        } catch (L e10) {
            e10.f55777a = this;
            throw e10;
        } catch (IOException e11) {
            L l = new L(e11);
            l.f55777a = this;
            throw l;
        }
    }

    public abstract InterfaceC4883d0.a newBuilderForType(c cVar);

    @Override // com.google.protobuf.AbstractC4876a
    public InterfaceC4883d0.a newBuilderForType(AbstractC4876a.b bVar) {
        return newBuilderForType((c) new a(bVar));
    }

    public Object newInstance(g gVar) {
        throw new UnsupportedOperationException("This method must be overridden by the subclass.");
    }

    public boolean parseUnknownField(AbstractC4892i abstractC4892i, M0.a aVar, C4919x c4919x, int i10) throws IOException {
        abstractC4892i.getClass();
        return aVar.e(i10, abstractC4892i);
    }

    public boolean parseUnknownFieldProto3(AbstractC4892i abstractC4892i, M0.a aVar, C4919x c4919x, int i10) throws IOException {
        return parseUnknownField(abstractC4892i, aVar, c4919x, i10);
    }

    public Object writeReplace() throws ObjectStreamException {
        return new H.e(this);
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        C4897k0.f(this, getAllFieldsRaw(), abstractC4896k);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<MessageType extends e> extends I implements InterfaceC4895j0 {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D<C4908q.g> f55707a;

        public e() {
            this.f55707a = new D<>();
        }

        public final void a(C4908q.g gVar) {
            if (gVar.f56425h != getDescriptorForType()) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final Map<C4908q.g, Object> getAllFields() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(this.f55707a.g());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.I
        public final Map<C4908q.g, Object> getAllFieldsRaw() {
            Map allFieldsMutable = getAllFieldsMutable(false);
            allFieldsMutable.putAll(this.f55707a.g());
            return Collections.unmodifiableMap(allFieldsMutable);
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final Object getField(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.getField(gVar);
            }
            a(gVar);
            Object objH = this.f55707a.h(gVar);
            if (objH != null) {
                return objH;
            }
            if (gVar.i()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.f56424g.e() == C4908q.g.b.MESSAGE ? C4911s.a(gVar.r()) : gVar.p();
        }

        @Override // com.google.protobuf.I
        public final Object getRepeatedField(C4908q.g gVar, int i10) {
            if (!gVar.f56419b.g()) {
                return super.getRepeatedField(gVar, i10);
            }
            a(gVar);
            D<C4908q.g> d10 = this.f55707a;
            d10.getClass();
            if (!gVar.i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objH = d10.h(gVar);
            if (objH != null) {
                return ((List) objH).get(i10);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.protobuf.I
        public final int getRepeatedFieldCount(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.getRepeatedFieldCount(gVar);
            }
            a(gVar);
            D<C4908q.g> d10 = this.f55707a;
            d10.getClass();
            if (!gVar.i()) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object objH = d10.h(gVar);
            if (objH == null) {
                return 0;
            }
            return ((List) objH).size();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(C4908q.g gVar) {
            if (!gVar.f56419b.g()) {
                return super.hasField(gVar);
            }
            a(gVar);
            return this.f55707a.l(gVar);
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
            return super.isInitialized() && this.f55707a.m();
        }

        @Override // com.google.protobuf.I
        public final void makeExtensionsImmutable() {
            this.f55707a.q();
        }

        @Override // com.google.protobuf.I
        public final boolean parseUnknownField(AbstractC4892i abstractC4892i, M0.a aVar, C4919x c4919x, int i10) throws IOException {
            abstractC4892i.getClass();
            return C4897k0.d(abstractC4892i, aVar, c4919x, getDescriptorForType(), new C4897k0.c(this.f55707a), i10);
        }

        @Override // com.google.protobuf.I
        public final boolean parseUnknownFieldProto3(AbstractC4892i abstractC4892i, M0.a aVar, C4919x c4919x, int i10) throws IOException {
            return parseUnknownField(abstractC4892i, aVar, c4919x, i10);
        }

        public e(d<MessageType, ?> dVar) {
            D dB;
            super(dVar);
            D.b<C4908q.g> bVar = dVar.f55706a;
            if (bVar == null) {
                dB = D.f55636d;
            } else {
                dB = bVar.b(true);
            }
            this.f55707a = dB;
        }
    }

    public static <M extends InterfaceC4883d0> M parseDelimitedWithIOException(InterfaceC4912s0<M> interfaceC4912s0, InputStream inputStream, C4919x c4919x) throws IOException {
        try {
            return interfaceC4912s0.parseDelimitedFrom(inputStream, c4919x);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public static <M extends InterfaceC4883d0> M parseWithIOException(InterfaceC4912s0<M> interfaceC4912s0, InputStream inputStream, C4919x c4919x) throws IOException {
        try {
            return interfaceC4912s0.parseFrom(inputStream, c4919x);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public I(b<?> bVar) {
        this.unknownFields = bVar.getUnknownFields();
    }

    public static <M extends InterfaceC4883d0> M parseWithIOException(InterfaceC4912s0<M> interfaceC4912s0, AbstractC4892i abstractC4892i) throws IOException {
        try {
            return interfaceC4912s0.parseFrom(abstractC4892i);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public static K.i mutableCopy(K.i iVar) {
        int size = iVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        T t9 = (T) iVar;
        if (i10 >= t9.f55821c) {
            return new T(Arrays.copyOf(t9.f55820b, i10), t9.f55821c);
        }
        throw new IllegalArgumentException();
    }

    public static <M extends InterfaceC4883d0> M parseWithIOException(InterfaceC4912s0<M> interfaceC4912s0, AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        try {
            return interfaceC4912s0.parseFrom(abstractC4892i, c4919x);
        } catch (L e10) {
            throw e10.i();
        }
    }

    public static K.f mutableCopy(K.f fVar) {
        int size = fVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        F f10 = (F) fVar;
        if (i10 >= f10.f55673c) {
            return new F(Arrays.copyOf(f10.f55672b, i10), f10.f55673c);
        }
        throw new IllegalArgumentException();
    }

    public static K.b mutableCopy(K.b bVar) {
        int size = bVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        r rVar = (r) bVar;
        if (i10 >= rVar.f56454c) {
            return new r(Arrays.copyOf(rVar.f56453b, i10), rVar.f56454c);
        }
        throw new IllegalArgumentException();
    }

    public static K.a mutableCopy(K.a aVar) {
        int size = aVar.size();
        int i10 = size == 0 ? 10 : size * 2;
        C4886f c4886f = (C4886f) aVar;
        if (i10 >= c4886f.f55853c) {
            return new C4886f(Arrays.copyOf(c4886f.f55852b, i10), c4886f.f55853c);
        }
        throw new IllegalArgumentException();
    }

    public void makeExtensionsImmutable() {
    }
}
