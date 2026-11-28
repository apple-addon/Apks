package com.google.protobuf;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18011s extends AbstractC17975a {

    /* JADX INFO: renamed from: a */
    public final C18007q.b f57954a;

    /* JADX INFO: renamed from: b */
    public final C17935D<C18007q.g> f57955b;

    /* JADX INFO: renamed from: c */
    public final C18007q.g[] f57956c;

    /* JADX INFO: renamed from: d */
    public final C17954M0 f57957d;

    /* JADX INFO: renamed from: e */
    public int f57958e = -1;

    /* JADX INFO: renamed from: com.google.protobuf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC17979c<C18011s> {
        public a() {
        }

        @Override // com.google.protobuf.InterfaceC18012s0
        public final Object parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            c cVar = new c(C18011s.this.f57954a);
            try {
                cVar.mergeFrom(abstractC17991i, c18021x);
                return cVar.buildPartial();
            } catch (C17951L e10) {
                e10.f57255a = cVar.buildPartial();
                throw e10;
            } catch (IOException e11) {
                C17951L c17951l = new C17951L(e11);
                c17951l.f57255a = cVar.buildPartial();
                throw c17951l;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57960a;

        static {
            int[] iArr = new int[C18007q.g.c.values().length];
            f57960a = iArr;
            try {
                iArr[C18007q.g.c.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57960a[C18007q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17975a.a<c> {

        /* JADX INFO: renamed from: a */
        public final C18007q.b f57961a;

        /* JADX INFO: renamed from: b */
        public C17935D.b<C18007q.g> f57962b;

        /* JADX INFO: renamed from: c */
        public final C18007q.g[] f57963c;

        /* JADX INFO: renamed from: d */
        public C17954M0 f57964d;

        public c(C18007q.b bVar) {
            this.f57961a = bVar;
            C17935D c17935d = C17935D.f57113d;
            int i10 = C17938E0.f57126h;
            C17936D0 c17936d0 = new C17936D0(16);
            C17935D.b<C18007q.g> bVar2 = new C17935D.b<>();
            bVar2.f57119a = c17936d0;
            bVar2.f57121c = true;
            this.f57962b = bVar2;
            this.f57964d = C17954M0.f57256b;
            this.f57963c = new C18007q.g[bVar.f57881a.f57487h.size()];
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC17982d0.a m23982g(Object obj) {
            if (obj instanceof InterfaceC17982d0.a) {
                return (InterfaceC17982d0.a) obj;
            }
            if (obj instanceof C17955N) {
                C17955N c17955n = (C17955N) obj;
                c17955n.getClass();
                obj = c17955n.m23333a(null);
            }
            if (obj instanceof InterfaceC17982d0) {
                return ((InterfaceC17982d0) obj).toBuilder();
            }
            throw new IllegalArgumentException("Cannot convert " + obj.getClass() + " to Message.Builder");
        }

        /* JADX INFO: renamed from: i */
        public static void m23983i(C18007q.g gVar, Object obj) {
            int i10 = b.f57960a[gVar.f57920g.ordinal()];
            if (i10 != 1) {
                if (i10 == 2 && (obj instanceof InterfaceC17982d0.a)) {
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(gVar.f57915b.f57604c), gVar.mo23197j().m23403a(), obj.getClass().getName()));
                }
            } else {
                Charset charset = C17949K.f57250a;
                obj.getClass();
                if (!(obj instanceof C18007q.f)) {
                    throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                }
            }
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C18011s build() {
            if (isInitialized()) {
                return buildPartial();
            }
            C17935D<T> c17935dM23183b = this.f57962b.m23183b(false);
            C18007q.g[] gVarArr = this.f57963c;
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) new C18011s(this.f57961a, c17935dM23183b, (C18007q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.f57964d));
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a addRepeatedField(C18007q.g gVar, Object obj) {
            m23989h(gVar);
            m23983i(gVar, obj);
            this.f57962b.m23182a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C18011s buildPartial() {
            C18007q.b bVar = this.f57961a;
            if (bVar.f57881a.m23697a().f57739f) {
                for (C18007q.g gVar : bVar.m23948s()) {
                    if (gVar.m23964t() && !this.f57962b.m23189h(gVar)) {
                        if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                            this.f57962b.m23193o(gVar, C18011s.m23981a(gVar.m23962r()));
                        } else {
                            this.f57962b.m23193o(gVar, gVar.m23960p());
                        }
                    }
                }
            }
            C17935D<T> c17935dM23183b = this.f57962b.m23183b(true);
            C18007q.g[] gVarArr = this.f57963c;
            return new C18011s(bVar, c17935dM23183b, (C18007q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.f57964d);
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final c mo32334clone() {
            c cVar = new c(this.f57961a);
            cVar.f57962b.m23191j(this.f57962b.m23183b(false));
            cVar.m23988f(this.f57964d);
            C18007q.g[] gVarArr = this.f57963c;
            System.arraycopy(gVarArr, 0, cVar.f57963c, 0, gVarArr.length);
            return cVar;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public final AbstractC17975a.a mo32332clear() {
            C17935D c17935d = C17935D.f57113d;
            int i10 = C17938E0.f57126h;
            C17936D0 c17936d0 = new C17936D0(16);
            C17935D.b<C18007q.g> bVar = new C17935D.b<>();
            bVar.f57119a = c17936d0;
            bVar.f57121c = true;
            this.f57962b = bVar;
            this.f57964d = C17954M0.f57256b;
            return this;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a clearField(C18007q.g gVar) {
            m23989h(gVar);
            C18007q.k kVar = gVar.f57923k;
            if (kVar != null) {
                C18007q.g[] gVarArr = this.f57963c;
                int i10 = kVar.f57936a;
                if (gVarArr[i10] == gVar) {
                    gVarArr[i10] = null;
                }
            }
            this.f57962b.m23184c(gVar);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public final AbstractC17975a.a mo32333clearOneof(C18007q.k kVar) {
            if (kVar.f57940e != this.f57961a) {
                throw new IllegalArgumentException("OneofDescriptor does not match message type.");
            }
            C18007q.g[] gVarArr = this.f57963c;
            C18007q.g gVar = gVarArr[kVar.f57936a];
            if (gVar != null) {
                m23989h(gVar);
                C18007q.k kVar2 = gVar.f57923k;
                if (kVar2 != null) {
                    int i10 = kVar2.f57936a;
                    if (gVarArr[i10] == gVar) {
                        gVarArr[i10] = null;
                    }
                }
                this.f57962b.m23184c(gVar);
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final c mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (!(interfaceC17982d0 instanceof C18011s)) {
                return (c) super.mergeFrom(interfaceC17982d0);
            }
            C18011s c18011s = (C18011s) interfaceC17982d0;
            if (c18011s.f57954a != this.f57961a) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            this.f57962b.m23191j(c18011s.f57955b);
            m23988f(c18011s.f57957d);
            int i10 = 0;
            while (true) {
                C18007q.g[] gVarArr = this.f57963c;
                if (i10 >= gVarArr.length) {
                    return this;
                }
                C18007q.g gVar = gVarArr[i10];
                C18007q.g[] gVarArr2 = c18011s.f57956c;
                if (gVar == null) {
                    gVarArr[i10] = gVarArr2[i10];
                } else {
                    C18007q.g gVar2 = gVarArr2[i10];
                    if (gVar2 != null && gVar != gVar2) {
                        this.f57962b.m23184c(gVar);
                        gVarArr[i10] = gVarArr2[i10];
                    }
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m23988f(C17954M0 c17954m0) {
            C17954M0 c17954m1 = this.f57964d;
            C17954M0 c17954m2 = C17954M0.f57256b;
            C17954M0.a aVar = new C17954M0.a();
            aVar.m23320g(c17954m1);
            aVar.m23320g(c17954m0);
            this.f57964d = aVar.build();
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final Map<C18007q.g, Object> getAllFields() {
            return this.f57962b.m23186e();
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC17982d0 getDefaultInstanceForType() {
            return C18011s.m23981a(this.f57961a);
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C18007q.b getDescriptorForType() {
            return this.f57961a;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final Object getField(C18007q.g gVar) {
            m23989h(gVar);
            Object objM23179m = C17935D.b.m23179m(gVar, this.f57962b.m23187f(gVar), true);
            if (objM23179m != null) {
                return objM23179m;
            }
            if (gVar.mo23196i()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE ? C18011s.m23981a(gVar.m23962r()) : gVar.m23960p();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a getFieldBuilder(C18007q.g gVar) {
            m23989h(gVar);
            if (gVar.m23963s()) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }
            if (gVar.f57920g.m23971e() != C18007q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            Object objM23187f = this.f57962b.m23187f(gVar);
            InterfaceC17982d0.a cVar = objM23187f == null ? new c(gVar.m23962r()) : m23982g(objM23187f);
            this.f57962b.m23193o(gVar, cVar);
            return cVar;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public final C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
            if (kVar.f57940e == this.f57961a) {
                return this.f57963c[kVar.f57936a];
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public final InterfaceC17982d0.a getRepeatedFieldBuilder(C18007q.g gVar, int i10) {
            m23989h(gVar);
            if (gVar.m23963s()) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }
            if (gVar.f57920g.m23971e() != C18007q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            InterfaceC17982d0.a aVarM23982g = m23982g(this.f57962b.m23188g(gVar, i10));
            this.f57962b.m23194p(gVar, i10, aVarM23982g);
            return aVarM23982g;
        }

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return this.f57964d;
        }

        /* JADX INFO: renamed from: h */
        public final void m23989h(C18007q.g gVar) {
            if (gVar.f57921h != this.f57961a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final boolean hasField(C18007q.g gVar) {
            m23989h(gVar);
            return this.f57962b.m23189h(gVar);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        public final boolean hasOneof(C18007q.k kVar) {
            if (kVar.f57940e == this.f57961a) {
                return this.f57963c[kVar.f57936a] != null;
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            for (C18007q.g gVar : this.f57961a.m23948s()) {
                if (gVar.m23966v() && !this.f57962b.m23189h(gVar)) {
                    return false;
                }
            }
            return this.f57962b.m23190i();
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final /* bridge */ /* synthetic */ AbstractC17975a.a mo32335mergeUnknownFields(C17954M0 c17954m0) {
            m23988f(c17954m0);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a newBuilderForField(C18007q.g gVar) {
            m23989h(gVar);
            if (gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE) {
                return new c(gVar.m23962r());
            }
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a setField(C18007q.g gVar, Object obj) {
            m23989h(gVar);
            if (gVar.mo23196i()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    m23983i(gVar, it.next());
                }
            } else {
                m23983i(gVar, obj);
            }
            C18007q.k kVar = gVar.f57923k;
            if (kVar != null) {
                C18007q.g[] gVarArr = this.f57963c;
                int i10 = kVar.f57936a;
                C18007q.g gVar2 = gVarArr[i10];
                if (gVar2 != null && gVar2 != gVar) {
                    this.f57962b.m23184c(gVar2);
                }
                gVarArr[i10] = gVar;
            } else if (gVar.f57917d.m23976r() == C18007q.h.a.PROTO3 && !gVar.mo23196i() && gVar.f57920g.m23971e() != C18007q.g.b.MESSAGE && obj.equals(gVar.m23960p())) {
                this.f57962b.m23184c(gVar);
                return this;
            }
            this.f57962b.m23193o(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a setUnknownFields(C17954M0 c17954m0) {
            this.f57964d = c17954m0;
            return this;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC17988g0 getDefaultInstanceForType() {
            return C18011s.m23981a(this.f57961a);
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final /* bridge */ /* synthetic */ InterfaceC17982d0.a mo32335mergeUnknownFields(C17954M0 c17954m0) {
            m23988f(c17954m0);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public final InterfaceC17982d0.a mo32333clearOneof(C18007q.k kVar) {
            if (kVar.f57940e == this.f57961a) {
                C18007q.g[] gVarArr = this.f57963c;
                C18007q.g gVar = gVarArr[kVar.f57936a];
                if (gVar != null) {
                    m23989h(gVar);
                    C18007q.k kVar2 = gVar.f57923k;
                    if (kVar2 != null) {
                        int i10 = kVar2.f57936a;
                        if (gVarArr[i10] == gVar) {
                            gVarArr[i10] = null;
                        }
                    }
                    this.f57962b.m23184c(gVar);
                }
                return this;
            }
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public final InterfaceC17982d0.a mo32332clear() {
            C17935D c17935d = C17935D.f57113d;
            int i10 = C17938E0.f57126h;
            C17936D0 c17936d0 = new C17936D0(16);
            C17935D.b<C18007q.g> bVar = new C17935D.b<>();
            bVar.f57119a = c17936d0;
            bVar.f57121c = true;
            this.f57962b = bVar;
            this.f57964d = C17954M0.f57256b;
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public final InterfaceC17988g0.a mo32332clear() {
            C17935D c17935d = C17935D.f57113d;
            int i10 = C17938E0.f57126h;
            C17936D0 c17936d0 = new C17936D0(16);
            C17935D.b<C18007q.g> bVar = new C17935D.b<>();
            bVar.f57119a = c17936d0;
            bVar.f57121c = true;
            this.f57962b = bVar;
            this.f57964d = C17954M0.f57256b;
            return this;
        }
    }

    public C18011s(C18007q.b bVar, C17935D<C18007q.g> c17935d, C18007q.g[] gVarArr, C17954M0 c17954m0) {
        this.f57954a = bVar;
        this.f57955b = c17935d;
        this.f57956c = gVarArr;
        this.f57957d = c17954m0;
    }

    /* JADX INFO: renamed from: a */
    public static C18011s m23981a(C18007q.b bVar) {
        return new C18011s(bVar, C17935D.f57113d, new C18007q.g[bVar.f57881a.f57487h.size()], C17954M0.f57256b);
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final Map<C18007q.g, Object> getAllFields() {
        return this.f57955b.m23168g();
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC17982d0 getDefaultInstanceForType() {
        return m23981a(this.f57954a);
    }

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C18007q.b getDescriptorForType() {
        return this.f57954a;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final Object getField(C18007q.g gVar) {
        if (gVar.f57921h != this.f57954a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        Object objM23169h = this.f57955b.m23169h(gVar);
        if (objM23169h != null) {
            return objM23169h;
        }
        if (gVar.mo23196i()) {
            return Collections.EMPTY_LIST;
        }
        return gVar.f57920g.m23971e() == C18007q.g.b.MESSAGE ? m23981a(gVar.m23962r()) : gVar.m23960p();
    }

    @Override // com.google.protobuf.AbstractC17975a
    public final C18007q.g getOneofFieldDescriptor(C18007q.k kVar) {
        if (kVar.f57940e == this.f57954a) {
            return this.f57956c[kVar.f57936a];
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final InterfaceC18012s0<C18011s> getParserForType() {
        return new a();
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public final int getSerializedSize() {
        int iM23171k;
        int serializedSize;
        int i10 = this.f57958e;
        if (i10 != -1) {
            return i10;
        }
        boolean z10 = this.f57954a.f57881a.m23697a().f57736c;
        C17954M0 c17954m0 = this.f57957d;
        C17935D<C18007q.g> c17935d = this.f57955b;
        if (z10) {
            iM23171k = c17935d.m23170i();
            serializedSize = c17954m0.m23312a();
        } else {
            iM23171k = c17935d.m23171k();
            serializedSize = c17954m0.getSerializedSize();
        }
        int i11 = serializedSize + iM23171k;
        this.f57958e = i11;
        return i11;
    }

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.f57957d;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final boolean hasField(C18007q.g gVar) {
        if (gVar.f57921h == this.f57954a) {
            return this.f57955b.m23172l(gVar);
        }
        throw new IllegalArgumentException("FieldDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.AbstractC17975a
    public final boolean hasOneof(C18007q.k kVar) {
        if (kVar.f57940e == this.f57954a) {
            return this.f57956c[kVar.f57936a] != null;
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        Iterator<C18007q.g> it = this.f57954a.m23948s().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C17935D<C18007q.g> c17935d = this.f57955b;
            if (!zHasNext) {
                return c17935d.m23173m();
            }
            C18007q.g next = it.next();
            if (next.m23966v() && !c17935d.m23172l(next)) {
                return false;
            }
        }
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17982d0.a newBuilderForType() {
        return new c(this.f57954a);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17982d0.a toBuilder() {
        return new c(this.f57954a).mergeFrom(this);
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
    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public final void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        C17938E0<T, Object> c17938e0;
        C17938E0<T, Object> c17938e1;
        boolean z10 = this.f57954a.f57881a.m23697a().f57736c;
        C17954M0 c17954m0 = this.f57957d;
        int i10 = 0;
        C17935D<C18007q.g> c17935d = this.f57955b;
        if (z10) {
            while (true) {
                c17938e1 = c17935d.f57114a;
                if (i10 >= c17938e1.f57128b.size()) {
                    break;
                }
                C17935D.m23166x(c17938e1.m23209c(i10), abstractC17995k);
                i10++;
            }
            Iterator it = c17938e1.m23210d().iterator();
            while (it.hasNext()) {
                C17935D.m23166x((Map.Entry) it.next(), abstractC17995k);
            }
            c17954m0.m23313b(abstractC17995k);
            return;
        }
        while (true) {
            c17938e0 = c17935d.f57114a;
            if (i10 >= c17938e0.f57128b.size()) {
                break;
            }
            Map.Entry entryM23209c = c17938e0.m23209c(i10);
            C17935D.m23165w((C17935D.c) entryM23209c.getKey(), entryM23209c.getValue(), abstractC17995k);
            i10++;
        }
        for (Map.Entry entry : c17938e0.m23210d()) {
            C17935D.m23165w((C17935D.c) entry.getKey(), entry.getValue(), abstractC17995k);
        }
        c17954m0.writeTo(abstractC17995k);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC17988g0 getDefaultInstanceForType() {
        return m23981a(this.f57954a);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a newBuilderForType() {
        return new c(this.f57954a);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a toBuilder() {
        return new c(this.f57954a).mergeFrom(this);
    }
}
