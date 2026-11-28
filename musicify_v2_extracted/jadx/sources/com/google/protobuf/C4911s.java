package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4911s extends AbstractC4876a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4908q.b f56457a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D<C4908q.g> f56458b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4908q.g[] f56459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M0 f56460d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f56461e = -1;

    /* JADX INFO: renamed from: com.google.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC4880c<C4911s> {
        public a() {
        }

        @Override // com.google.protobuf.InterfaceC4912s0
        public final Object parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            c cVar = new c(C4911s.this.f56457a);
            try {
                cVar.mergeFrom(abstractC4892i, c4919x);
                return cVar.buildPartial();
            } catch (L e10) {
                e10.f55777a = cVar.buildPartial();
                throw e10;
            } catch (IOException e11) {
                L l = new L(e11);
                l.f55777a = cVar.buildPartial();
                throw l;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56463a;

        static {
            int[] iArr = new int[C4908q.g.c.values().length];
            f56463a = iArr;
            try {
                iArr[C4908q.g.c.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56463a[C4908q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4876a.AbstractC0645a<c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4908q.b f56464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public D.b<C4908q.g> f56465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C4908q.g[] f56466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public M0 f56467d;

        public c(C4908q.b bVar) {
            this.f56464a = bVar;
            D d10 = D.f55636d;
            int i10 = E0.f55649h;
            D0 d11 = new D0(16);
            D.b<C4908q.g> bVar2 = new D.b<>();
            bVar2.f55642a = d11;
            bVar2.f55644c = true;
            this.f56465b = bVar2;
            this.f56467d = M0.f55778b;
            this.f56466c = new C4908q.g[bVar.f56386a.f56004h.size()];
        }

        public static InterfaceC4883d0.a g(Object obj) {
            if (obj instanceof InterfaceC4883d0.a) {
                return (InterfaceC4883d0.a) obj;
            }
            if (obj instanceof N) {
                N n10 = (N) obj;
                n10.getClass();
                obj = n10.a(null);
            }
            if (obj instanceof InterfaceC4883d0) {
                return ((InterfaceC4883d0) obj).toBuilder();
            }
            throw new IllegalArgumentException("Cannot convert " + obj.getClass() + " to Message.Builder");
        }

        public static void i(C4908q.g gVar, Object obj) {
            int i10 = b.f56463a[gVar.f56424g.ordinal()];
            if (i10 != 1) {
                if (i10 == 2 && (obj instanceof InterfaceC4883d0.a)) {
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(gVar.f56419b.f56119c), gVar.j().a(), obj.getClass().getName()));
                }
            } else {
                Charset charset = K.f55772a;
                obj.getClass();
                if (!(obj instanceof C4908q.f)) {
                    throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                }
            }
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C4911s build() {
            if (isInitialized()) {
                return buildPartial();
            }
            D<T> dB = this.f56465b.b(false);
            C4908q.g[] gVarArr = this.f56466c;
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) new C4911s(this.f56464a, dB, (C4908q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.f56467d));
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
            h(gVar);
            i(gVar, obj);
            this.f56465b.a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C4911s buildPartial() {
            C4908q.b bVar = this.f56464a;
            if (bVar.f56386a.a().f56246f) {
                for (C4908q.g gVar : bVar.s()) {
                    if (gVar.t() && !this.f56465b.h(gVar)) {
                        if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                            this.f56465b.o(gVar, C4911s.a(gVar.r()));
                        } else {
                            this.f56465b.o(gVar, gVar.p());
                        }
                    }
                }
            }
            D<T> dB = this.f56465b.b(true);
            C4908q.g[] gVarArr = this.f56466c;
            return new C4911s(bVar, dB, (C4908q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.f56467d);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c mo29clone() {
            c cVar = new c(this.f56464a);
            cVar.f56465b.j(this.f56465b.b(false));
            cVar.f(this.f56467d);
            C4908q.g[] gVarArr = this.f56466c;
            System.arraycopy(gVarArr, 0, cVar.f56466c, 0, gVarArr.length);
            return cVar;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public final AbstractC4876a.AbstractC0645a mo27clear() {
            D d10 = D.f55636d;
            int i10 = E0.f55649h;
            D0 d11 = new D0(16);
            D.b<C4908q.g> bVar = new D.b<>();
            bVar.f55642a = d11;
            bVar.f55644c = true;
            this.f56465b = bVar;
            this.f56467d = M0.f55778b;
            return this;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
            h(gVar);
            C4908q.k kVar = gVar.f56427k;
            if (kVar != null) {
                C4908q.g[] gVarArr = this.f56466c;
                int i10 = kVar.f56439a;
                if (gVarArr[i10] == gVar) {
                    gVarArr[i10] = null;
                }
            }
            this.f56465b.c(gVar);
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public final AbstractC4876a.AbstractC0645a mo28clearOneof(C4908q.k kVar) {
            if (kVar.f56443e != this.f56464a) {
                throw new IllegalArgumentException("OneofDescriptor does not match message type.");
            }
            C4908q.g[] gVarArr = this.f56466c;
            C4908q.g gVar = gVarArr[kVar.f56439a];
            if (gVar != null) {
                h(gVar);
                C4908q.k kVar2 = gVar.f56427k;
                if (kVar2 != null) {
                    int i10 = kVar2.f56439a;
                    if (gVarArr[i10] == gVar) {
                        gVarArr[i10] = null;
                    }
                }
                this.f56465b.c(gVar);
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final c mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (!(interfaceC4883d0 instanceof C4911s)) {
                return (c) super.mergeFrom(interfaceC4883d0);
            }
            C4911s c4911s = (C4911s) interfaceC4883d0;
            if (c4911s.f56457a != this.f56464a) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            this.f56465b.j(c4911s.f56458b);
            f(c4911s.f56460d);
            int i10 = 0;
            while (true) {
                C4908q.g[] gVarArr = this.f56466c;
                if (i10 >= gVarArr.length) {
                    return this;
                }
                C4908q.g gVar = gVarArr[i10];
                C4908q.g[] gVarArr2 = c4911s.f56459c;
                if (gVar == null) {
                    gVarArr[i10] = gVarArr2[i10];
                } else {
                    C4908q.g gVar2 = gVarArr2[i10];
                    if (gVar2 != null && gVar != gVar2) {
                        this.f56465b.c(gVar);
                        gVarArr[i10] = gVarArr2[i10];
                    }
                }
                i10++;
            }
        }

        public final void f(M0 m10) {
            M0 m11 = this.f56467d;
            M0 m12 = M0.f55778b;
            M0.a aVar = new M0.a();
            aVar.g(m11);
            aVar.g(m10);
            this.f56467d = aVar.build();
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final Map<C4908q.g, Object> getAllFields() {
            return this.f56465b.e();
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            return C4911s.a(this.f56464a);
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C4908q.b getDescriptorForType() {
            return this.f56464a;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final Object getField(C4908q.g gVar) {
            h(gVar);
            Object objM = D.b.m(gVar, this.f56465b.f(gVar), true);
            if (objM != null) {
                return objM;
            }
            if (gVar.i()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.f56424g.e() == C4908q.g.b.MESSAGE ? C4911s.a(gVar.r()) : gVar.p();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a getFieldBuilder(C4908q.g gVar) {
            h(gVar);
            if (gVar.s()) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }
            if (gVar.f56424g.e() != C4908q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            Object objF = this.f56465b.f(gVar);
            InterfaceC4883d0.a cVar = objF == null ? new c(gVar.r()) : g(objF);
            this.f56465b.o(gVar, cVar);
            return cVar;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
            if (kVar.f56443e == this.f56464a) {
                return this.f56466c[kVar.f56439a];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final InterfaceC4883d0.a getRepeatedFieldBuilder(C4908q.g gVar, int i10) {
            h(gVar);
            if (gVar.s()) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }
            if (gVar.f56424g.e() != C4908q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC4883d0.a aVarG = g(this.f56465b.g(gVar, i10));
            this.f56465b.p(gVar, i10, aVarG);
            return aVarG;
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.f56467d;
        }

        public final void h(C4908q.g gVar) {
            if (gVar.f56425h != this.f56464a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(C4908q.g gVar) {
            h(gVar);
            return this.f56465b.h(gVar);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final boolean hasOneof(C4908q.k kVar) {
            if (kVar.f56443e == this.f56464a) {
                return this.f56466c[kVar.f56439a] != null;
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (C4908q.g gVar : this.f56464a.s()) {
                if (gVar.v() && !this.f56465b.h(gVar)) {
                    return false;
                }
            }
            return this.f56465b.i();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final /* bridge */ /* synthetic */ AbstractC4876a.AbstractC0645a mo30mergeUnknownFields(M0 m10) {
            f(m10);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a newBuilderForField(C4908q.g gVar) {
            h(gVar);
            if (gVar.f56424g.e() == C4908q.g.b.MESSAGE) {
                return new c(gVar.r());
            }
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
            h(gVar);
            if (gVar.i()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    i(gVar, it.next());
                }
            } else {
                i(gVar, obj);
            }
            C4908q.k kVar = gVar.f56427k;
            if (kVar != null) {
                C4908q.g[] gVarArr = this.f56466c;
                int i10 = kVar.f56439a;
                C4908q.g gVar2 = gVarArr[i10];
                if (gVar2 != null && gVar2 != gVar) {
                    this.f56465b.c(gVar2);
                }
                gVarArr[i10] = gVar;
            } else if (gVar.f56421d.r() == C4908q.h.a.PROTO3 && !gVar.i() && gVar.f56424g.e() != C4908q.g.b.MESSAGE && obj.equals(gVar.p())) {
                this.f56465b.c(gVar);
                return this;
            }
            this.f56465b.o(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
            this.f56467d = m10;
            return this;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return C4911s.a(this.f56464a);
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final /* bridge */ /* synthetic */ InterfaceC4883d0.a mo30mergeUnknownFields(M0 m10) {
            f(m10);
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public final InterfaceC4883d0.a mo28clearOneof(C4908q.k kVar) {
            if (kVar.f56443e == this.f56464a) {
                C4908q.g[] gVarArr = this.f56466c;
                C4908q.g gVar = gVarArr[kVar.f56439a];
                if (gVar != null) {
                    h(gVar);
                    C4908q.k kVar2 = gVar.f56427k;
                    if (kVar2 != null) {
                        int i10 = kVar2.f56439a;
                        if (gVarArr[i10] == gVar) {
                            gVarArr[i10] = null;
                        }
                    }
                    this.f56465b.c(gVar);
                }
                return this;
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public final InterfaceC4883d0.a mo27clear() {
            D d10 = D.f55636d;
            int i10 = E0.f55649h;
            D0 d11 = new D0(16);
            D.b<C4908q.g> bVar = new D.b<>();
            bVar.f55642a = d11;
            bVar.f55644c = true;
            this.f56465b = bVar;
            this.f56467d = M0.f55778b;
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public final InterfaceC4889g0.a mo27clear() {
            D d10 = D.f55636d;
            int i10 = E0.f55649h;
            D0 d11 = new D0(16);
            D.b<C4908q.g> bVar = new D.b<>();
            bVar.f55642a = d11;
            bVar.f55644c = true;
            this.f56465b = bVar;
            this.f56467d = M0.f55778b;
            return this;
        }
    }

    public C4911s(C4908q.b bVar, D<C4908q.g> d10, C4908q.g[] gVarArr, M0 m10) {
        this.f56457a = bVar;
        this.f56458b = d10;
        this.f56459c = gVarArr;
        this.f56460d = m10;
    }

    public static C4911s a(C4908q.b bVar) {
        return new C4911s(bVar, D.f55636d, new C4908q.g[bVar.f56386a.f56004h.size()], M0.f55778b);
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final Map<C4908q.g, Object> getAllFields() {
        return this.f56458b.g();
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC4883d0 getDefaultInstanceForType() {
        return a(this.f56457a);
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C4908q.b getDescriptorForType() {
        return this.f56457a;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final Object getField(C4908q.g gVar) {
        if (gVar.f56425h != this.f56457a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        Object objH = this.f56458b.h(gVar);
        if (objH != null) {
            return objH;
        }
        if (gVar.i()) {
            return Collections.EMPTY_LIST;
        }
        return gVar.f56424g.e() == C4908q.g.b.MESSAGE ? a(gVar.r()) : gVar.p();
    }

    @Override // com.google.protobuf.AbstractC4876a
    public final C4908q.g getOneofFieldDescriptor(C4908q.k kVar) {
        if (kVar.f56443e == this.f56457a) {
            return this.f56459c[kVar.f56439a];
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final InterfaceC4912s0<C4911s> getParserForType() {
        return new a();
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
        int iK;
        int serializedSize;
        int i10 = this.f56461e;
        if (i10 != -1) {
            return i10;
        }
        boolean z10 = this.f56457a.f56386a.a().f56243c;
        M0 m10 = this.f56460d;
        D<C4908q.g> d10 = this.f56458b;
        if (z10) {
            iK = d10.i();
            serializedSize = m10.a();
        } else {
            iK = d10.k();
            serializedSize = m10.getSerializedSize();
        }
        int i11 = serializedSize + iK;
        this.f56461e = i11;
        return i11;
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.f56460d;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final boolean hasField(C4908q.g gVar) {
        if (gVar.f56425h == this.f56457a) {
            return this.f56458b.l(gVar);
        }
        throw new IllegalArgumentException("FieldDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.AbstractC4876a
    public final boolean hasOneof(C4908q.k kVar) {
        if (kVar.f56443e == this.f56457a) {
            return this.f56459c[kVar.f56439a] != null;
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        Iterator<C4908q.g> it = this.f56457a.s().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            D<C4908q.g> d10 = this.f56458b;
            if (!zHasNext) {
                return d10.m();
            }
            C4908q.g next = it.next();
            if (next.v() && !d10.l(next)) {
                return false;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4883d0.a newBuilderForType() {
        return new c(this.f56457a);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4883d0.a toBuilder() {
        return new c(this.f56457a).mergeFrom(this);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        E0<T, Object> e10;
        E0<T, Object> e11;
        boolean z10 = this.f56457a.f56386a.a().f56243c;
        M0 m10 = this.f56460d;
        int i10 = 0;
        D<C4908q.g> d10 = this.f56458b;
        if (z10) {
            while (true) {
                e11 = d10.f55637a;
                if (i10 >= e11.f55651b.size()) {
                    break;
                }
                D.x(e11.c(i10), abstractC4896k);
                i10++;
            }
            Iterator it = e11.d().iterator();
            while (it.hasNext()) {
                D.x((Map.Entry) it.next(), abstractC4896k);
            }
            m10.b(abstractC4896k);
            return;
        }
        while (true) {
            e10 = d10.f55637a;
            if (i10 >= e10.f55651b.size()) {
                break;
            }
            Map.Entry entryC = e10.c(i10);
            D.w((D.c) entryC.getKey(), entryC.getValue(), abstractC4896k);
            i10++;
        }
        for (Map.Entry entry : e10.d()) {
            D.w((D.c) entry.getKey(), entry.getValue(), abstractC4896k);
        }
        m10.writeTo(abstractC4896k);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC4889g0 getDefaultInstanceForType() {
        return a(this.f56457a);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a newBuilderForType() {
        return new c(this.f56457a);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a toBuilder() {
        return new c(this.f56457a).mergeFrom(this);
    }
}
