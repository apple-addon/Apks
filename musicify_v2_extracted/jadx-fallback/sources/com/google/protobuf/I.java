package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I extends com.google.protobuf.AbstractC4876a implements java.io.Serializable {
    protected static boolean alwaysUseFieldBuilders = false;
    private static final long serialVersionUID = 1;
    protected com.google.protobuf.M0 unknownFields;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements com.google.protobuf.I.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.protobuf.AbstractC4876a.b f55704a;

        public a(com.google.protobuf.AbstractC4876a.b r1) {
                r0 = this;
                r0.<init>()
                r0.f55704a = r1
                return
        }

        @Override // com.google.protobuf.AbstractC4876a.b
        public final void a() {
                r0 = this;
                com.google.protobuf.a$b r0 = r0.f55704a
                r0.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<BuilderType extends com.google.protobuf.I.b<BuilderType>> extends com.google.protobuf.AbstractC4876a.AbstractC0645a<BuilderType> {
        private com.google.protobuf.I.c builderParent;
        private boolean isClean;
        private com.google.protobuf.I.b<BuilderType>.a meAsParent;
        private java.lang.Object unknownFieldsOrBuilder;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements com.google.protobuf.I.c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.google.protobuf.I.b f55705a;

            public a(com.google.protobuf.I.b r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f55705a = r1
                    return
            }

            @Override // com.google.protobuf.AbstractC4876a.b
            public final void a() {
                    r0 = this;
                    com.google.protobuf.I$b r0 = r0.f55705a
                    r0.onChanged()
                    return
            }
        }

        public b() {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                return
        }

        public b(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>()
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r1.unknownFieldsOrBuilder = r0
                r1.builderParent = r2
                return
        }

        public static /* synthetic */ java.util.Map access$900(com.google.protobuf.I.b r0) {
                java.util.Map r0 = r0.getAllFieldsMutable()
                return r0
        }

        private java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFieldsMutable() {
                r6 = this;
                java.util.TreeMap r0 = new java.util.TreeMap
                r0.<init>()
                com.google.protobuf.I$f r1 = r6.internalGetFieldAccessorTable()
                com.google.protobuf.q$b r1 = r1.f55708a
                java.util.List r1 = r1.s()
                r2 = 0
            L10:
                int r3 = r1.size()
                if (r2 >= r3) goto L58
                java.lang.Object r3 = r1.get(r2)
                com.google.protobuf.q$g r3 = (com.google.protobuf.C4908q.g) r3
                com.google.protobuf.q$k r4 = r3.f56427k
                if (r4 == 0) goto L31
                int r3 = r4.f56444f
                int r3 = r3 + (-1)
                int r2 = r2 + r3
                boolean r3 = r6.hasOneof(r4)
                if (r3 != 0) goto L2c
                goto L55
            L2c:
                com.google.protobuf.q$g r3 = r6.getOneofFieldDescriptor(r4)
                goto L4e
            L31:
                boolean r4 = r3.i()
                if (r4 == 0) goto L47
                java.lang.Object r4 = r6.getField(r3)
                java.util.List r4 = (java.util.List) r4
                boolean r5 = r4.isEmpty()
                if (r5 != 0) goto L55
                r0.put(r3, r4)
                goto L55
            L47:
                boolean r4 = r6.hasField(r3)
                if (r4 != 0) goto L4e
                goto L55
            L4e:
                java.lang.Object r4 = r6.getField(r3)
                r0.put(r3, r4)
            L55:
                int r2 = r2 + 1
                goto L10
            L58:
                return r0
        }

        private BuilderType setUnknownFieldsInternal(com.google.protobuf.M0 r1) {
                r0 = this;
                r0.unknownFieldsOrBuilder = r1
                r0.onChanged()
                return r0
        }

        public BuilderType addRepeatedField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                r2.i(r1, r3)
                return r1
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public BuilderType clear() {
                r1 = this;
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                r1.unknownFieldsOrBuilder = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clear()
                return r0
        }

        public BuilderType clearField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                r2.d(r1)
                return r1
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public BuilderType clearOneof(com.google.protobuf.C4908q.k r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$c r2 = com.google.protobuf.I.f.a(r0, r2)
                r0 = 0
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.reflect.Method r2 = r2.f55718d
                com.google.protobuf.I.access$1100(r2, r1, r0)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public BuilderType clone() {
                r1 = this;
                com.google.protobuf.d0 r0 = r1.getDefaultInstanceForType()
                com.google.protobuf.d0$a r0 = r0.newBuilderForType()
                com.google.protobuf.I$b r0 = (com.google.protobuf.I.b) r0
                com.google.protobuf.d0 r1 = r1.buildPartial()
                r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void dispose() {
                r1 = this;
                r0 = 0
                r1.builderParent = r0
                return
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
                r0 = this;
                java.util.Map r0 = r0.getAllFieldsMutable()
                java.util.Map r0 = java.util.Collections.unmodifiableMap(r0)
                return r0
        }

        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.I$f r0 = r0.internalGetFieldAccessorTable()
                com.google.protobuf.q$b r0 = r0.f55708a
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public java.lang.Object getField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r0 = com.google.protobuf.I.f.b(r0, r2)
                java.lang.Object r1 = r0.o(r1)
                boolean r2 = r2.i()
                if (r2 == 0) goto L18
                java.util.List r1 = (java.util.List) r1
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            L18:
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.google.protobuf.InterfaceC4883d0.a getFieldBuilder(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                com.google.protobuf.d0$a r1 = r2.h(r1)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r3) {
                r2 = this;
                com.google.protobuf.I$f r0 = r2.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$c r3 = com.google.protobuf.I.f.a(r0, r3)
                com.google.protobuf.q$g r0 = r3.f55719e
                if (r0 == 0) goto L13
                boolean r2 = r2.hasField(r0)
                if (r2 == 0) goto L2b
                return r0
            L13:
                r0 = 0
                java.lang.Object[] r0 = new java.lang.Object[r0]
                java.lang.reflect.Method r1 = r3.f55717c
                java.lang.Object r2 = com.google.protobuf.I.access$1100(r1, r2, r0)
                com.google.protobuf.K$c r2 = (com.google.protobuf.K.c) r2
                int r2 = r2.getNumber()
                if (r2 <= 0) goto L2b
                com.google.protobuf.q$b r3 = r3.f55715a
                com.google.protobuf.q$g r2 = r3.q(r2)
                return r2
            L2b:
                r2 = 0
                return r2
        }

        public com.google.protobuf.I.c getParentForChildren() {
                r1 = this;
                com.google.protobuf.I$b<BuilderType>$a r0 = r1.meAsParent
                if (r0 != 0) goto Lb
                com.google.protobuf.I$b$a r0 = new com.google.protobuf.I$b$a
                r0.<init>(r1)
                r1.meAsParent = r0
            Lb:
                com.google.protobuf.I$b<BuilderType>$a r1 = r1.meAsParent
                return r1
        }

        public java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r2, int r3) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                java.lang.Object r1 = r2.n(r1, r3)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.google.protobuf.InterfaceC4883d0.a getRepeatedFieldBuilder(com.google.protobuf.C4908q.g r2, int r3) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                com.google.protobuf.d0$a r1 = r2.a(r1, r3)
                return r1
        }

        public int getRepeatedFieldCount(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                int r1 = r2.c(r1)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.google.protobuf.M0.a getUnknownFieldSetBuilder() {
                r2 = this;
                java.lang.Object r0 = r2.unknownFieldsOrBuilder
                boolean r1 = r0 instanceof com.google.protobuf.M0
                if (r1 == 0) goto L15
                com.google.protobuf.M0 r0 = (com.google.protobuf.M0) r0
                r0.getClass()
                com.google.protobuf.M0$a r1 = new com.google.protobuf.M0$a
                r1.<init>()
                r1.g(r0)
                r2.unknownFieldsOrBuilder = r1
            L15:
                r2.onChanged()
                java.lang.Object r2 = r2.unknownFieldsOrBuilder
                com.google.protobuf.M0$a r2 = (com.google.protobuf.M0.a) r2
                return r2
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r1 = this;
                java.lang.Object r1 = r1.unknownFieldsOrBuilder
                boolean r0 = r1 instanceof com.google.protobuf.M0
                if (r0 == 0) goto L9
                com.google.protobuf.M0 r1 = (com.google.protobuf.M0) r1
                return r1
            L9:
                com.google.protobuf.M0$a r1 = (com.google.protobuf.M0.a) r1
                com.google.protobuf.M0 r1 = r1.a()
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public boolean hasField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                boolean r1 = r2.p(r1)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public boolean hasOneof(com.google.protobuf.C4908q.k r3) {
                r2 = this;
                com.google.protobuf.I$f r0 = r2.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$c r3 = com.google.protobuf.I.f.a(r0, r3)
                com.google.protobuf.q$g r0 = r3.f55719e
                if (r0 == 0) goto L11
                boolean r2 = r2.hasField(r0)
                return r2
            L11:
                r0 = 0
                java.lang.Object[] r1 = new java.lang.Object[r0]
                java.lang.reflect.Method r3 = r3.f55717c
                java.lang.Object r2 = com.google.protobuf.I.access$1100(r3, r2, r1)
                com.google.protobuf.K$c r2 = (com.google.protobuf.K.c) r2
                int r2 = r2.getNumber()
                if (r2 != 0) goto L23
                return r0
            L23:
                r2 = 1
                return r2
        }

        public abstract com.google.protobuf.I.f internalGetFieldAccessorTable();

        public com.google.protobuf.X internalGetMapField(int r2) {
                r1 = this;
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.Class r1 = r1.getClass()
                java.lang.String r1 = r1.getName()
                java.lang.String r0 = "No map fields found in "
                java.lang.String r1 = r0.concat(r1)
                r2.<init>(r1)
                throw r2
        }

        public com.google.protobuf.X internalGetMutableMapField(int r2) {
                r1 = this;
                java.lang.RuntimeException r2 = new java.lang.RuntimeException
                java.lang.Class r1 = r1.getClass()
                java.lang.String r1 = r1.getName()
                java.lang.String r0 = "No map fields found in "
                java.lang.String r1 = r0.concat(r1)
                r2.<init>(r1)
                throw r2
        }

        public boolean isClean() {
                r0 = this;
                boolean r0 = r0.isClean
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
                r5 = this;
                com.google.protobuf.q$b r0 = r5.getDescriptorForType()
                java.util.List r0 = r0.s()
                java.util.Iterator r0 = r0.iterator()
            Lc:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L66
                java.lang.Object r1 = r0.next()
                com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
                boolean r2 = r1.v()
                r3 = 0
                if (r2 == 0) goto L26
                boolean r2 = r5.hasField(r1)
                if (r2 != 0) goto L26
                return r3
            L26:
                com.google.protobuf.q$g$c r2 = r1.f56424g
                com.google.protobuf.q$g$b r2 = r2.e()
                com.google.protobuf.q$g$b r4 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r2 != r4) goto Lc
                boolean r2 = r1.i()
                if (r2 == 0) goto L53
                java.lang.Object r1 = r5.getField(r1)
                java.util.List r1 = (java.util.List) r1
                java.util.Iterator r1 = r1.iterator()
            L40:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto Lc
                java.lang.Object r2 = r1.next()
                com.google.protobuf.d0 r2 = (com.google.protobuf.InterfaceC4883d0) r2
                boolean r2 = r2.isInitialized()
                if (r2 != 0) goto L40
                return r3
            L53:
                boolean r2 = r5.hasField(r1)
                if (r2 == 0) goto Lc
                java.lang.Object r1 = r5.getField(r1)
                com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto Lc
                return r3
            L66:
                r5 = 1
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void markClean() {
                r1 = this;
                r0 = 1
                r1.isClean = r0
                return
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public BuilderType mergeUnknownFields(com.google.protobuf.M0 r3) {
                r2 = this;
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                boolean r1 = r0.equals(r3)
                if (r1 == 0) goto L9
                return r2
            L9:
                java.lang.Object r1 = r2.unknownFieldsOrBuilder
                boolean r0 = r0.equals(r1)
                if (r0 == 0) goto L17
                r2.unknownFieldsOrBuilder = r3
                r2.onChanged()
                return r2
            L17:
                com.google.protobuf.M0$a r0 = r2.getUnknownFieldSetBuilder()
                r0.g(r3)
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public final void mergeUnknownLengthDelimitedField(int r1, com.google.protobuf.AbstractC4890h r2) {
                r0 = this;
                com.google.protobuf.M0$a r0 = r0.getUnknownFieldSetBuilder()
                if (r1 <= 0) goto Le
                com.google.protobuf.M0$b$a r0 = r0.b(r1)
                r0.a(r2)
                return
            Le:
                r0.getClass()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r1)
                java.lang.String r1 = " is not a valid field number."
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
        }

        public final void mergeUnknownVarintField(int r1, int r2) {
                r0 = this;
                com.google.protobuf.M0$a r0 = r0.getUnknownFieldSetBuilder()
                r0.h(r1, r2)
                return
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public com.google.protobuf.InterfaceC4883d0.a newBuilderForField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$f r0 = r0.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r0 = com.google.protobuf.I.f.b(r0, r1)
                com.google.protobuf.d0$a r0 = r0.j()
                return r0
        }

        public void onBuilt() {
                r1 = this;
                com.google.protobuf.I$c r0 = r1.builderParent
                if (r0 == 0) goto L7
                r1.markClean()
            L7:
                return
        }

        public final void onChanged() {
                r1 = this;
                boolean r0 = r1.isClean
                if (r0 == 0) goto Le
                com.google.protobuf.I$c r0 = r1.builderParent
                if (r0 == 0) goto Le
                r0.a()
                r0 = 0
                r1.isClean = r0
            Le:
                return
        }

        public boolean parseUnknownField(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2, int r3) throws java.io.IOException {
                r0 = this;
                r1.getClass()
                com.google.protobuf.M0$a r0 = r0.getUnknownFieldSetBuilder()
                boolean r0 = r0.e(r3, r1)
                return r0
        }

        public BuilderType setField(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                r2.g(r1, r3)
                return r1
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.setField(r1, r2)
                return r0
        }

        public BuilderType setRepeatedField(com.google.protobuf.C4908q.g r2, int r3, java.lang.Object r4) {
                r1 = this;
                com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
                com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
                r2.m(r1, r3, r4)
                return r1
        }

        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a
        public void setUnknownFieldSetBuilder(com.google.protobuf.M0.a r1) {
                r0 = this;
                r0.unknownFieldsOrBuilder = r1
                r0.onChanged()
                return
        }

        public BuilderType setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.setUnknownFieldsInternal(r1)
                return r0
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.setUnknownFields(r1)
                return r0
        }

        public BuilderType setUnknownFieldsProto3(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = r0.setUnknownFieldsInternal(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c extends com.google.protobuf.AbstractC4876a.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d<MessageType extends com.google.protobuf.I.e, BuilderType extends com.google.protobuf.I.d<MessageType, BuilderType>> extends com.google.protobuf.I.b<BuilderType> implements com.google.protobuf.InterfaceC4895j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.google.protobuf.D.b<com.google.protobuf.C4908q.g> f55706a;

        public d() {
                r0 = this;
                r0.<init>()
                return
        }

        public BuilderType a(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L17
                r1.j(r2)
                r1.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55706a
                r0.a(r2, r3)
                r1.onChanged()
                return r1
            L17:
                com.google.protobuf.I$b r1 = super.addRepeatedField(r2, r3)
                com.google.protobuf.I$d r1 = (com.google.protobuf.I.d) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.a(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.a(r1, r2)
                return r0
        }

        public BuilderType b() {
                r1 = this;
                r0 = 0
                r1.f55706a = r0
                com.google.protobuf.I$b r1 = super.clear()
                com.google.protobuf.I$d r1 = (com.google.protobuf.I.d) r1
                return r1
        }

        public BuilderType c(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L17
                r1.j(r2)
                r1.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55706a
                r0.c(r2)
                r1.onChanged()
                return r1
            L17:
                com.google.protobuf.I$b r1 = super.clearField(r2)
                com.google.protobuf.I$d r1 = (com.google.protobuf.I.d) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.c(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.c(r1)
                return r0
        }

        public final void e() {
                r3 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r3.f55706a
                if (r0 != 0) goto L1b
                com.google.protobuf.D r0 = com.google.protobuf.D.f55636d
                com.google.protobuf.D$b r0 = new com.google.protobuf.D$b
                int r1 = com.google.protobuf.E0.f55649h
                com.google.protobuf.D0 r1 = new com.google.protobuf.D0
                r2 = 16
                r1.<init>(r2)
                r0.<init>()
                r0.f55642a = r1
                r1 = 1
                r0.f55644c = r1
                r3.f55706a = r0
            L1b:
                return
        }

        public final boolean f() {
                r0 = this;
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r0.f55706a
                if (r0 != 0) goto L6
                r0 = 1
                return r0
            L6:
                boolean r0 = r0.i()
                return r0
        }

        public final void g(com.google.protobuf.I.e r2) {
                r1 = this;
                com.google.protobuf.D<com.google.protobuf.q$g> r0 = r2.f55707a
                if (r0 == 0) goto L11
                r1.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55706a
                com.google.protobuf.D<com.google.protobuf.q$g> r2 = r2.f55707a
                r0.j(r2)
                r1.onChanged()
            L11:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
                r1 = this;
                java.util.Map r0 = com.google.protobuf.I.b.access$900(r1)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f55706a
                if (r1 == 0) goto Lf
                java.util.Map r1 = r1.e()
                r0.putAll(r1)
            Lf:
                java.util.Map r1 = java.util.Collections.unmodifiableMap(r0)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final java.lang.Object getField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L34
                r1.j(r2)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f55706a
                if (r1 != 0) goto L11
                r1 = 0
                goto L1a
            L11:
                java.lang.Object r1 = r1.f(r2)
                r0 = 1
                java.lang.Object r1 = com.google.protobuf.D.b.m(r2, r1, r0)
            L1a:
                if (r1 != 0) goto L33
                com.google.protobuf.q$g$c r1 = r2.f56424g
                com.google.protobuf.q$g$b r1 = r1.e()
                com.google.protobuf.q$g$b r0 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r1 != r0) goto L2f
                com.google.protobuf.q$b r1 = r2.r()
                com.google.protobuf.s r1 = com.google.protobuf.C4911s.a(r1)
                return r1
            L2f:
                java.lang.Object r1 = r2.p()
            L33:
                return r1
            L34:
                java.lang.Object r1 = super.getField(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a getFieldBuilder(com.google.protobuf.C4908q.g r3) {
                r2 = this;
                com.google.protobuf.p$g r0 = r3.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L5c
                r2.j(r3)
                com.google.protobuf.q$g$c r0 = r3.f56424g
                com.google.protobuf.q$g$b r0 = r0.e()
                com.google.protobuf.q$g$b r1 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r0 != r1) goto L54
                r2.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r2.f55706a
                java.lang.Object r0 = r0.f(r3)
                if (r0 != 0) goto L32
                com.google.protobuf.q$b r0 = r3.r()
                com.google.protobuf.s$c r1 = new com.google.protobuf.s$c
                r1.<init>(r0)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r2.f55706a
                r0.o(r3, r1)
                r2.onChanged()
                return r1
            L32:
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4883d0.a
                if (r1 == 0) goto L39
                com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                return r0
            L39:
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4883d0
                if (r1 == 0) goto L4c
                com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0
                com.google.protobuf.d0$a r0 = r0.toBuilder()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r2.f55706a
                r1.o(r3, r0)
                r2.onChanged()
                return r0
            L4c:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "getRepeatedFieldBuilder() called on a non-Message type."
                r2.<init>(r3)
                throw r2
            L54:
                java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
                java.lang.String r3 = "getFieldBuilder() called on a non-Message type."
                r2.<init>(r3)
                throw r2
            L5c:
                com.google.protobuf.d0$a r2 = super.getFieldBuilder(r3)
                return r2
        }

        @Override // com.google.protobuf.I.b
        public final java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r2, int r3) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L26
                r1.j(r2)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f55706a
                if (r1 == 0) goto L20
                boolean r0 = r1.f55645d
                if (r0 == 0) goto L16
                r1.d()
            L16:
                java.lang.Object r1 = r1.g(r2, r3)
                r2 = 1
                java.lang.Object r1 = com.google.protobuf.D.b.l(r1, r2)
                return r1
            L20:
                java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
                r1.<init>()
                throw r1
            L26:
                java.lang.Object r1 = super.getRepeatedField(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.google.protobuf.InterfaceC4883d0.a getRepeatedFieldBuilder(com.google.protobuf.C4908q.g r4, int r5) {
                r3 = this;
                com.google.protobuf.p$g r0 = r4.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L46
                r3.j(r4)
                r3.e()
                com.google.protobuf.q$g$c r0 = r4.f56424g
                com.google.protobuf.q$g$b r0 = r0.e()
                com.google.protobuf.q$g$b r1 = com.google.protobuf.C4908q.g.b.MESSAGE
                java.lang.String r2 = "getRepeatedFieldBuilder() called on a non-Message type."
                if (r0 != r1) goto L40
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r3.f55706a
                java.lang.Object r0 = r0.g(r4, r5)
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4883d0.a
                if (r1 == 0) goto L27
                com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                return r0
            L27:
                boolean r1 = r0 instanceof com.google.protobuf.InterfaceC4883d0
                if (r1 == 0) goto L3a
                com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0
                com.google.protobuf.d0$a r0 = r0.toBuilder()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r3.f55706a
                r1.p(r4, r5, r0)
                r3.onChanged()
                return r0
            L3a:
                java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
                r3.<init>(r2)
                throw r3
            L40:
                java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
                r3.<init>(r2)
                throw r3
            L46:
                com.google.protobuf.d0$a r3 = super.getRepeatedFieldBuilder(r4, r5)
                return r3
        }

        @Override // com.google.protobuf.I.b
        public final int getRepeatedFieldCount(com.google.protobuf.C4908q.g r3) {
                r2 = this;
                com.google.protobuf.p$g r0 = r3.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L30
                r2.j(r3)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r2.f55706a
                r0 = 0
                if (r2 != 0) goto L11
                return r0
            L11:
                r2.getClass()
                boolean r1 = r3.i()
                if (r1 == 0) goto L28
                java.lang.Object r2 = r2.f(r3)
                if (r2 != 0) goto L21
                return r0
            L21:
                java.util.List r2 = (java.util.List) r2
                int r2 = r2.size()
                return r2
            L28:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "getRepeatedFieldCount() can only be called on repeated fields."
                r2.<init>(r3)
                throw r2
            L30:
                int r2 = super.getRepeatedFieldCount(r3)
                return r2
        }

        public BuilderType h(com.google.protobuf.C4908q.g r2, java.lang.Object r3) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L17
                r1.j(r2)
                r1.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55706a
                r0.o(r2, r3)
                r1.onChanged()
                return r1
            L17:
                com.google.protobuf.I$b r1 = super.setField(r2, r3)
                com.google.protobuf.I$d r1 = (com.google.protobuf.I.d) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L16
                r1.j(r2)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r1 = r1.f55706a
                if (r1 != 0) goto L11
                r1 = 0
                return r1
            L11:
                boolean r1 = r1.h(r2)
                return r1
            L16:
                boolean r1 = super.hasField(r2)
                return r1
        }

        public BuilderType i(com.google.protobuf.C4908q.g r2, int r3, java.lang.Object r4) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L17
                r1.j(r2)
                r1.e()
                com.google.protobuf.D$b<com.google.protobuf.q$g> r0 = r1.f55706a
                r0.p(r2, r3, r4)
                r1.onChanged()
                return r1
            L17:
                com.google.protobuf.I$b r1 = super.setRepeatedField(r2, r3, r4)
                com.google.protobuf.I$d r1 = (com.google.protobuf.I.d) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
                r1 = this;
                boolean r0 = super.isInitialized()
                if (r0 == 0) goto Le
                boolean r1 = r1.f()
                if (r1 == 0) goto Le
                r1 = 1
                return r1
            Le:
                r1 = 0
                return r1
        }

        public final void j(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r1 = r1.f56425h
                com.google.protobuf.q$b r0 = r0.getDescriptorForType()
                if (r1 != r0) goto L9
                return
            L9:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "FieldDescriptor does not match message type."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a newBuilderForField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L12
                com.google.protobuf.q$b r1 = r2.r()
                com.google.protobuf.s$c r2 = new com.google.protobuf.s$c
                r2.<init>(r1)
                return r2
            L12:
                com.google.protobuf.d0$a r1 = super.newBuilderForField(r2)
                return r1
        }

        @Override // com.google.protobuf.I.b
        public final boolean parseUnknownField(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8, int r9) throws java.io.IOException {
                r6 = this;
                r6.e()
                r7.getClass()
                com.google.protobuf.M0$a r1 = r6.getUnknownFieldSetBuilder()
                com.google.protobuf.q$b r3 = r6.getDescriptorForType()
                com.google.protobuf.k0$d r4 = new com.google.protobuf.k0$d
                com.google.protobuf.D$b<com.google.protobuf.q$g> r6 = r6.f55706a
                r4.<init>(r6)
                r0 = r7
                r2 = r8
                r5 = r9
                boolean r6 = com.google.protobuf.C4897k0.d(r0, r1, r2, r3, r4, r5)
                return r6
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.h(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.h(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.i(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$d r0 = r0.i(r1, r2, r3)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<MessageType extends com.google.protobuf.I.e> extends com.google.protobuf.I implements com.google.protobuf.InterfaceC4895j0 {
        private static final long serialVersionUID = 1;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.D<com.google.protobuf.C4908q.g> f55707a;

        public e() {
                r1 = this;
                r1.<init>()
                com.google.protobuf.D r0 = new com.google.protobuf.D
                r0.<init>()
                r1.f55707a = r0
                return
        }

        public e(com.google.protobuf.I.d<MessageType, ?> r2) {
                r1 = this;
                r1.<init>(r2)
                com.google.protobuf.D$b<com.google.protobuf.q$g> r2 = r2.f55706a
                if (r2 != 0) goto La
                com.google.protobuf.D r2 = com.google.protobuf.D.f55636d
                goto Lf
            La:
                r0 = 1
                com.google.protobuf.D r2 = r2.b(r0)
            Lf:
                r1.f55707a = r2
                return
        }

        public final void a(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r1 = r1.f56425h
                com.google.protobuf.q$b r0 = r0.getDescriptorForType()
                if (r1 != r0) goto L9
                return
            L9:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "FieldDescriptor does not match message type."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
                r1 = this;
                r0 = 0
                java.util.Map r0 = com.google.protobuf.I.access$800(r1, r0)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                java.util.Map r1 = r1.g()
                r0.putAll(r1)
                java.util.Map r1 = java.util.Collections.unmodifiableMap(r0)
                return r1
        }

        @Override // com.google.protobuf.I
        public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFieldsRaw() {
                r1 = this;
                r0 = 0
                java.util.Map r0 = com.google.protobuf.I.access$800(r1, r0)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                java.util.Map r1 = r1.g()
                r0.putAll(r1)
                java.util.Map r1 = java.util.Collections.unmodifiableMap(r0)
                return r1
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final java.lang.Object getField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L34
                r1.a(r2)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                java.lang.Object r1 = r1.h(r2)
                if (r1 != 0) goto L33
                boolean r1 = r2.i()
                if (r1 == 0) goto L1c
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                return r1
            L1c:
                com.google.protobuf.q$g$c r1 = r2.f56424g
                com.google.protobuf.q$g$b r1 = r1.e()
                com.google.protobuf.q$g$b r0 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r1 != r0) goto L2f
                com.google.protobuf.q$b r1 = r2.r()
                com.google.protobuf.s r1 = com.google.protobuf.C4911s.a(r1)
                return r1
            L2f:
                java.lang.Object r1 = r2.p()
            L33:
                return r1
            L34:
                java.lang.Object r1 = super.getField(r2)
                return r1
        }

        @Override // com.google.protobuf.I
        public final java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r2, int r3) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L31
                r1.a(r2)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                r1.getClass()
                boolean r0 = r2.i()
                if (r0 == 0) goto L29
                java.lang.Object r1 = r1.h(r2)
                if (r1 == 0) goto L23
                java.util.List r1 = (java.util.List) r1
                java.lang.Object r1 = r1.get(r3)
                return r1
            L23:
                java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
                r1.<init>()
                throw r1
            L29:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "getRepeatedField() can only be called on repeated fields."
                r1.<init>(r2)
                throw r1
            L31:
                java.lang.Object r1 = super.getRepeatedField(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I
        public final int getRepeatedFieldCount(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L2d
                r1.a(r2)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                r1.getClass()
                boolean r0 = r2.i()
                if (r0 == 0) goto L25
                java.lang.Object r1 = r1.h(r2)
                if (r1 != 0) goto L1e
                r1 = 0
                return r1
            L1e:
                java.util.List r1 = (java.util.List) r1
                int r1 = r1.size()
                return r1
            L25:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "getRepeatedField() can only be called on repeated fields."
                r1.<init>(r2)
                throw r1
            L2d:
                int r1 = super.getRepeatedFieldCount(r2)
                return r1
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(com.google.protobuf.C4908q.g r2) {
                r1 = this;
                com.google.protobuf.p$g r0 = r2.f56419b
                boolean r0 = r0.g()
                if (r0 == 0) goto L12
                r1.a(r2)
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                boolean r1 = r1.l(r2)
                return r1
            L12:
                boolean r1 = super.hasField(r2)
                return r1
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public boolean isInitialized() {
                r1 = this;
                boolean r0 = super.isInitialized()
                if (r0 == 0) goto L10
                com.google.protobuf.D<com.google.protobuf.q$g> r1 = r1.f55707a
                boolean r1 = r1.m()
                if (r1 == 0) goto L10
                r1 = 1
                return r1
            L10:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I
        public final void makeExtensionsImmutable() {
                r0 = this;
                com.google.protobuf.D<com.google.protobuf.q$g> r0 = r0.f55707a
                r0.q()
                return
        }

        @Override // com.google.protobuf.I
        public final boolean parseUnknownField(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.M0.a r8, com.google.protobuf.C4919x r9, int r10) throws java.io.IOException {
                r6 = this;
                r7.getClass()
                com.google.protobuf.q$b r3 = r6.getDescriptorForType()
                com.google.protobuf.k0$c r4 = new com.google.protobuf.k0$c
                com.google.protobuf.D<com.google.protobuf.q$g> r6 = r6.f55707a
                r4.<init>(r6)
                r0 = r7
                r1 = r8
                r2 = r9
                r5 = r10
                boolean r6 = com.google.protobuf.C4897k0.d(r0, r1, r2, r3, r4, r5)
                return r6
        }

        @Override // com.google.protobuf.I
        public final boolean parseUnknownFieldProto3(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.M0.a r2, com.google.protobuf.C4919x r3, int r4) throws java.io.IOException {
                r0 = this;
                boolean r0 = r0.parseUnknownField(r1, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.google.protobuf.C4908q.b f55708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.google.protobuf.I.f.a[] f55709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String[] f55710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final com.google.protobuf.I.f.c[] f55711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f55712e;

        /* JADX INFO: compiled from: MusicApp */
        public interface a {
            com.google.protobuf.InterfaceC4883d0.a a(com.google.protobuf.I.b r1, int r2);

            java.lang.Object b(com.google.protobuf.I r1);

            int c(com.google.protobuf.I.b r1);

            void d(com.google.protobuf.I.b r1);

            java.lang.Object e(int r1, com.google.protobuf.I r2);

            int f(com.google.protobuf.I r1);

            void g(com.google.protobuf.I.b r1, java.lang.Object r2);

            com.google.protobuf.InterfaceC4883d0.a h(com.google.protobuf.I.b r1);

            void i(com.google.protobuf.I.b r1, java.lang.Object r2);

            com.google.protobuf.InterfaceC4883d0.a j();

            java.lang.Object k(com.google.protobuf.I r1);

            boolean l(com.google.protobuf.I r1);

            void m(com.google.protobuf.I.b r1, int r2, java.lang.Object r3);

            java.lang.Object n(com.google.protobuf.I.b r1, int r2);

            java.lang.Object o(com.google.protobuf.I.b r1);

            boolean p(com.google.protobuf.I.b r1);
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class b implements com.google.protobuf.I.f.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.protobuf.C4908q.g f55713a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.google.protobuf.V f55714b;

            public b(com.google.protobuf.C4908q.g r4, java.lang.Class r5) {
                    r3 = this;
                    r3.<init>()
                    r3.f55713a = r4
                    r0 = 0
                    java.lang.Class[] r1 = new java.lang.Class[r0]
                    java.lang.String r2 = "getDefaultInstance"
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r5, r2, r1)
                    r1 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r5, r1, r0)
                    com.google.protobuf.I r5 = (com.google.protobuf.I) r5
                    com.google.protobuf.p$g r4 = r4.f56419b
                    int r4 = r4.f56119c
                    com.google.protobuf.X r4 = r5.internalGetMapField(r4)
                    com.google.protobuf.X$a r4 = r4.f55833e
                    com.google.protobuf.V<K, V> r4 = r4.f55834a
                    r3.f55714b = r4
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a a(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "Map fields cannot be repeated"
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object b(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.Object r0 = r0.k(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(com.google.protobuf.I.b r1) {
                    r0 = this;
                    com.google.protobuf.q$g r0 = r0.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r0 = r1.internalGetMapField(r0)
                    java.util.List r0 = r0.d()
                    int r0 = r0.size()
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(com.google.protobuf.I.b r1) {
                    r0 = this;
                    com.google.protobuf.q$g r0 = r0.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r0 = r1.internalGetMutableMapField(r0)
                    java.util.List r0 = r0.f()
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    r0.clear()
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object e(int r1, com.google.protobuf.I r2) {
                    r0 = this;
                    com.google.protobuf.q$g r0 = r0.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r0 = r2.internalGetMapField(r0)
                    java.util.List r0 = r0.d()
                    java.lang.Object r0 = r0.get(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(com.google.protobuf.I r1) {
                    r0 = this;
                    com.google.protobuf.q$g r0 = r0.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r0 = r1.internalGetMapField(r0)
                    java.util.List r0 = r0.d()
                    int r0 = r0.size()
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void g(com.google.protobuf.I.b r2, java.lang.Object r3) {
                    r1 = this;
                    r1.d(r2)
                    java.util.List r3 = (java.util.List) r3
                    java.util.Iterator r3 = r3.iterator()
                L9:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L17
                    java.lang.Object r0 = r3.next()
                    r1.i(r2, r0)
                    goto L9
                L17:
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a h(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "Nested builder not supported for map fields."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void i(com.google.protobuf.I.b r2, java.lang.Object r3) {
                    r1 = this;
                    com.google.protobuf.q$g r0 = r1.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r2 = r2.internalGetMutableMapField(r0)
                    java.util.List r2 = r2.f()
                    com.google.protobuf.d0 r3 = (com.google.protobuf.InterfaceC4883d0) r3
                    if (r3 != 0) goto L14
                    r3 = 0
                    goto L2f
                L14:
                    com.google.protobuf.V r1 = r1.f55714b
                    java.lang.Class r1 = r1.getClass()
                    boolean r1 = r1.isInstance(r3)
                    if (r1 == 0) goto L21
                    goto L2f
                L21:
                    com.google.protobuf.V$a r1 = new com.google.protobuf.V$a
                    r0 = 1
                    r1.<init>(r0, r0)
                    com.google.protobuf.d0$a r1 = r1.mergeFrom(r3)
                    com.google.protobuf.d0 r3 = r1.build()
                L2f:
                    java.util.ArrayList r2 = (java.util.ArrayList) r2
                    r2.add(r3)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a j() {
                    r0 = this;
                    com.google.protobuf.V r0 = r0.f55714b
                    r0.getClass()
                    r0 = 0
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object k(com.google.protobuf.I r4) {
                    r3 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1 = 0
                L6:
                    int r2 = r3.f(r4)
                    if (r1 >= r2) goto L16
                    java.lang.Object r2 = r3.e(r1, r4)
                    r0.add(r2)
                    int r1 = r1 + 1
                    goto L6
                L16:
                    java.util.List r3 = java.util.Collections.unmodifiableList(r0)
                    return r3
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "hasField() is not supported for repeated fields."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void m(com.google.protobuf.I.b r2, int r3, java.lang.Object r4) {
                    r1 = this;
                    com.google.protobuf.q$g r0 = r1.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r2 = r2.internalGetMutableMapField(r0)
                    java.util.List r2 = r2.f()
                    com.google.protobuf.d0 r4 = (com.google.protobuf.InterfaceC4883d0) r4
                    if (r4 != 0) goto L14
                    r4 = 0
                    goto L2f
                L14:
                    com.google.protobuf.V r1 = r1.f55714b
                    java.lang.Class r1 = r1.getClass()
                    boolean r1 = r1.isInstance(r4)
                    if (r1 == 0) goto L21
                    goto L2f
                L21:
                    com.google.protobuf.V$a r1 = new com.google.protobuf.V$a
                    r0 = 1
                    r1.<init>(r0, r0)
                    com.google.protobuf.d0$a r1 = r1.mergeFrom(r4)
                    com.google.protobuf.d0 r4 = r1.build()
                L2f:
                    java.util.ArrayList r2 = (java.util.ArrayList) r2
                    r2.set(r3, r4)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object n(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    com.google.protobuf.q$g r0 = r0.f55713a
                    com.google.protobuf.p$g r0 = r0.f56419b
                    int r0 = r0.f56119c
                    com.google.protobuf.X r0 = r1.internalGetMapField(r0)
                    java.util.List r0 = r0.d()
                    java.lang.Object r0 = r0.get(r2)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object o(com.google.protobuf.I.b r4) {
                    r3 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    r1 = 0
                L6:
                    int r2 = r3.c(r4)
                    if (r1 >= r2) goto L16
                    java.lang.Object r2 = r3.n(r4, r1)
                    r0.add(r2)
                    int r1 = r1 + 1
                    goto L6
                L16:
                    java.util.List r3 = java.util.Collections.unmodifiableList(r0)
                    return r3
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "hasField() is not supported for repeated fields."
                    r0.<init>(r1)
                    throw r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final com.google.protobuf.C4908q.b f55715a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final java.lang.reflect.Method f55716b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.reflect.Method f55717c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.reflect.Method f55718d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final com.google.protobuf.C4908q.g f55719e;

            public c(com.google.protobuf.C4908q.b r5, int r6, java.lang.String r7, java.lang.Class<? extends com.google.protobuf.I> r8, java.lang.Class<? extends com.google.protobuf.I.b> r9) {
                    r4 = this;
                    r4.<init>()
                    r4.f55715a = r5
                    java.util.List r5 = r5.u()
                    java.lang.Object r5 = r5.get(r6)
                    com.google.protobuf.q$k r5 = (com.google.protobuf.C4908q.k) r5
                    boolean r6 = r5.o()
                    r0 = 0
                    r1 = 0
                    if (r6 == 0) goto L2e
                    r4.f55716b = r0
                    r4.f55717c = r0
                    com.google.protobuf.q$g[] r5 = r5.f56445g
                    java.util.List r5 = java.util.Arrays.asList(r5)
                    java.util.List r5 = java.util.Collections.unmodifiableList(r5)
                    java.lang.Object r5 = r5.get(r1)
                    com.google.protobuf.q$g r5 = (com.google.protobuf.C4908q.g) r5
                    r4.f55719e = r5
                    goto L4c
                L2e:
                    java.lang.String r5 = "get"
                    java.lang.String r6 = "Case"
                    java.lang.String r2 = F9.j.c(r5, r7, r6)
                    java.lang.Class[] r3 = new java.lang.Class[r1]
                    java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r8, r2, r3)
                    r4.f55716b = r8
                    java.lang.String r5 = F9.j.c(r5, r7, r6)
                    java.lang.Class[] r6 = new java.lang.Class[r1]
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r9, r5, r6)
                    r4.f55717c = r5
                    r4.f55719e = r0
                L4c:
                    java.lang.String r5 = "clear"
                    java.lang.String r5 = A.b.e(r5, r7)
                    java.lang.Class[] r6 = new java.lang.Class[r1]
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r9, r5, r6)
                    r4.f55718d = r5
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends com.google.protobuf.I.f.e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final com.google.protobuf.C4908q.e f55720c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.reflect.Method f55721d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final java.lang.reflect.Method f55722e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final boolean f55723f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.reflect.Method f55724g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final java.lang.reflect.Method f55725h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final java.lang.reflect.Method f55726i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final java.lang.reflect.Method f55727j;

            public d(com.google.protobuf.C4908q.g r5, java.lang.String r6, java.lang.Class<? extends com.google.protobuf.I> r7, java.lang.Class<? extends com.google.protobuf.I.b> r8) {
                    r4 = this;
                    r4.<init>(r6, r7, r8)
                    com.google.protobuf.q$e r0 = r5.q()
                    r4.f55720c = r0
                    java.lang.Class r0 = r4.f55728a
                    java.lang.Class<com.google.protobuf.q$f> r1 = com.google.protobuf.C4908q.f.class
                    java.lang.Class[] r1 = new java.lang.Class[]{r1}
                    java.lang.String r2 = "valueOf"
                    java.lang.reflect.Method r0 = com.google.protobuf.I.access$1000(r0, r2, r1)
                    r4.f55721d = r0
                    java.lang.Class r0 = r4.f55728a
                    r1 = 0
                    java.lang.Class[] r2 = new java.lang.Class[r1]
                    java.lang.String r3 = "getValueDescriptor"
                    java.lang.reflect.Method r0 = com.google.protobuf.I.access$1000(r0, r3, r2)
                    r4.f55722e = r0
                    com.google.protobuf.q$h r5 = r5.f56421d
                    com.google.protobuf.q$h$a r5 = r5.r()
                    com.google.protobuf.q$h$a r0 = com.google.protobuf.C4908q.h.a.PROTO3
                    if (r5 != r0) goto L31
                    r1 = 1
                L31:
                    r4.f55723f = r1
                    if (r1 == 0) goto L77
                    java.lang.String r5 = "get"
                    java.lang.String r0 = "Value"
                    java.lang.String r1 = F9.j.c(r5, r6, r0)
                    java.lang.Class r2 = java.lang.Integer.TYPE
                    java.lang.Class[] r3 = new java.lang.Class[]{r2}
                    java.lang.reflect.Method r7 = com.google.protobuf.I.access$1000(r7, r1, r3)
                    r4.f55724g = r7
                    java.lang.String r5 = F9.j.c(r5, r6, r0)
                    java.lang.Class[] r7 = new java.lang.Class[]{r2}
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r8, r5, r7)
                    r4.f55725h = r5
                    java.lang.String r5 = "set"
                    java.lang.String r5 = F9.j.c(r5, r6, r0)
                    java.lang.Class[] r7 = new java.lang.Class[]{r2, r2}
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r8, r5, r7)
                    r4.f55726i = r5
                    java.lang.String r5 = "add"
                    java.lang.String r5 = F9.j.c(r5, r6, r0)
                    java.lang.Class[] r6 = new java.lang.Class[]{r2}
                    java.lang.reflect.Method r5 = com.google.protobuf.I.access$1000(r8, r5, r6)
                    r4.f55727j = r5
                L77:
                    return
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final java.lang.Object e(int r2, com.google.protobuf.I r3) {
                    r1 = this;
                    boolean r0 = r1.f55723f
                    if (r0 == 0) goto L1f
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2}
                    java.lang.reflect.Method r0 = r1.f55724g
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r0, r3, r2)
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    int r2 = r2.intValue()
                    com.google.protobuf.q$e r1 = r1.f55720c
                    com.google.protobuf.q$f r1 = r1.p(r2)
                    return r1
                L1f:
                    java.lang.Object r2 = super.e(r2, r3)
                    r3 = 0
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    java.lang.reflect.Method r1 = r1.f55722e
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r3)
                    return r1
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void i(com.google.protobuf.I.b r3, java.lang.Object r4) {
                    r2 = this;
                    boolean r0 = r2.f55723f
                    if (r0 == 0) goto L18
                    com.google.protobuf.q$f r4 = (com.google.protobuf.C4908q.f) r4
                    com.google.protobuf.p$d r4 = r4.f56414b
                    int r4 = r4.f56090c
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    java.lang.Object[] r4 = new java.lang.Object[]{r4}
                    java.lang.reflect.Method r2 = r2.f55727j
                    com.google.protobuf.I.access$1100(r2, r3, r4)
                    return
                L18:
                    java.lang.Object[] r4 = new java.lang.Object[]{r4}
                    java.lang.reflect.Method r0 = r2.f55721d
                    r1 = 0
                    java.lang.Object r4 = com.google.protobuf.I.access$1100(r0, r1, r4)
                    super.i(r3, r4)
                    return
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final java.lang.Object k(com.google.protobuf.I r5) {
                    r4 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    int r1 = r4.f(r5)
                    r2 = 0
                La:
                    if (r2 >= r1) goto L16
                    java.lang.Object r3 = r4.e(r2, r5)
                    r0.add(r3)
                    int r2 = r2 + 1
                    goto La
                L16:
                    java.util.List r4 = java.util.Collections.unmodifiableList(r0)
                    return r4
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void m(com.google.protobuf.I.b r3, int r4, java.lang.Object r5) {
                    r2 = this;
                    boolean r0 = r2.f55723f
                    if (r0 == 0) goto L1c
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    com.google.protobuf.q$f r5 = (com.google.protobuf.C4908q.f) r5
                    com.google.protobuf.p$d r5 = r5.f56414b
                    int r5 = r5.f56090c
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                    java.lang.Object[] r4 = new java.lang.Object[]{r4, r5}
                    java.lang.reflect.Method r2 = r2.f55726i
                    com.google.protobuf.I.access$1100(r2, r3, r4)
                    return
                L1c:
                    java.lang.Object[] r5 = new java.lang.Object[]{r5}
                    java.lang.reflect.Method r0 = r2.f55721d
                    r1 = 0
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r0, r1, r5)
                    super.m(r3, r4, r5)
                    return
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final java.lang.Object n(com.google.protobuf.I.b r2, int r3) {
                    r1 = this;
                    boolean r0 = r1.f55723f
                    if (r0 == 0) goto L1f
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                    java.lang.Object[] r3 = new java.lang.Object[]{r3}
                    java.lang.reflect.Method r0 = r1.f55725h
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r0, r2, r3)
                    java.lang.Integer r2 = (java.lang.Integer) r2
                    int r2 = r2.intValue()
                    com.google.protobuf.q$e r1 = r1.f55720c
                    com.google.protobuf.q$f r1 = r1.p(r2)
                    return r1
                L1f:
                    java.lang.Object r2 = super.n(r2, r3)
                    r3 = 0
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    java.lang.reflect.Method r1 = r1.f55722e
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r3)
                    return r1
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final java.lang.Object o(com.google.protobuf.I.b r5) {
                    r4 = this;
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                    int r1 = r4.c(r5)
                    r2 = 0
                La:
                    if (r2 >= r1) goto L16
                    java.lang.Object r3 = r4.n(r5, r2)
                    r0.add(r3)
                    int r2 = r2 + 1
                    goto La
                L16:
                    java.util.List r4 = java.util.Collections.unmodifiableList(r0)
                    return r4
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class e implements com.google.protobuf.I.f.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Class f55728a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.google.protobuf.I.f.e.a f55729b;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final java.lang.reflect.Method f55730a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final java.lang.reflect.Method f55731b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final java.lang.reflect.Method f55732c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final java.lang.reflect.Method f55733d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final java.lang.reflect.Method f55734e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final java.lang.reflect.Method f55735f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final java.lang.reflect.Method f55736g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final java.lang.reflect.Method f55737h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final java.lang.reflect.Method f55738i;

                public a(java.lang.String r7, java.lang.Class r8, java.lang.Class r9) {
                        r6 = this;
                        r6.<init>()
                        java.lang.String r0 = "get"
                        java.lang.String r1 = "List"
                        java.lang.String r2 = F9.j.c(r0, r7, r1)
                        r3 = 0
                        java.lang.Class[] r4 = new java.lang.Class[r3]
                        java.lang.reflect.Method r2 = com.google.protobuf.I.access$1000(r8, r2, r4)
                        r6.f55730a = r2
                        java.lang.String r1 = F9.j.c(r0, r7, r1)
                        java.lang.Class[] r2 = new java.lang.Class[r3]
                        java.lang.reflect.Method r1 = com.google.protobuf.I.access$1000(r9, r1, r2)
                        r6.f55731b = r1
                        java.lang.String r1 = A.b.e(r0, r7)
                        java.lang.Class r2 = java.lang.Integer.TYPE
                        java.lang.Class[] r4 = new java.lang.Class[]{r2}
                        java.lang.reflect.Method r1 = com.google.protobuf.I.access$1000(r8, r1, r4)
                        r6.f55732c = r1
                        java.lang.String r4 = A.b.e(r0, r7)
                        java.lang.Class[] r5 = new java.lang.Class[]{r2}
                        java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r9, r4, r5)
                        r6.f55733d = r4
                        java.lang.Class r1 = r1.getReturnType()
                        java.lang.String r4 = "set"
                        java.lang.String r4 = A.b.e(r4, r7)
                        java.lang.Class[] r2 = new java.lang.Class[]{r2, r1}
                        java.lang.reflect.Method r2 = com.google.protobuf.I.access$1000(r9, r4, r2)
                        r6.f55734e = r2
                        java.lang.String r2 = "add"
                        java.lang.String r2 = A.b.e(r2, r7)
                        java.lang.Class[] r1 = new java.lang.Class[]{r1}
                        java.lang.reflect.Method r1 = com.google.protobuf.I.access$1000(r9, r2, r1)
                        r6.f55735f = r1
                        java.lang.String r1 = "Count"
                        java.lang.String r2 = F9.j.c(r0, r7, r1)
                        java.lang.Class[] r4 = new java.lang.Class[r3]
                        java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r8, r2, r4)
                        r6.f55736g = r8
                        java.lang.String r8 = F9.j.c(r0, r7, r1)
                        java.lang.Class[] r0 = new java.lang.Class[r3]
                        java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r9, r8, r0)
                        r6.f55737h = r8
                        java.lang.String r8 = "clear"
                        java.lang.String r7 = A.b.e(r8, r7)
                        java.lang.Class[] r8 = new java.lang.Class[r3]
                        java.lang.reflect.Method r7 = com.google.protobuf.I.access$1000(r9, r7, r8)
                        r6.f55738i = r7
                        return
                }
            }

            public e(java.lang.String r2, java.lang.Class r3, java.lang.Class r4) {
                    r1 = this;
                    r1.<init>()
                    com.google.protobuf.I$f$e$a r0 = new com.google.protobuf.I$f$e$a
                    r0.<init>(r2, r3, r4)
                    java.lang.reflect.Method r2 = r0.f55732c
                    java.lang.Class r2 = r2.getReturnType()
                    r1.f55728a = r2
                    r1.f55729b = r0
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public com.google.protobuf.InterfaceC4883d0.a a(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedFieldBuilder() called on a non-Message type."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object b(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.Object r0 = r0.k(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$e$a r1 = r1.f55729b
                    java.lang.reflect.Method r1 = r1.f55737h
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    int r1 = r1.intValue()
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$e$a r1 = r1.f55729b
                    java.lang.reflect.Method r1 = r1.f55738i
                    com.google.protobuf.I.access$1100(r1, r2, r0)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object e(int r1, com.google.protobuf.I r2) {
                    r0 = this;
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    java.lang.Object[] r1 = new java.lang.Object[]{r1}
                    com.google.protobuf.I$f$e$a r0 = r0.f55729b
                    java.lang.reflect.Method r0 = r0.f55732c
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r0, r2, r1)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(com.google.protobuf.I r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$e$a r1 = r1.f55729b
                    java.lang.reflect.Method r1 = r1.f55736g
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    int r1 = r1.intValue()
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final void g(com.google.protobuf.I.b r2, java.lang.Object r3) {
                    r1 = this;
                    r1.d(r2)
                    java.util.List r3 = (java.util.List) r3
                    java.util.Iterator r3 = r3.iterator()
                L9:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L17
                    java.lang.Object r0 = r3.next()
                    r1.i(r2, r0)
                    goto L9
                L17:
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a h(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getFieldBuilder() called on a non-Message type."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public void i(com.google.protobuf.I.b r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$f$e$a r0 = r0.f55729b
                    java.lang.reflect.Method r0 = r0.f55735f
                    java.lang.Object[] r2 = new java.lang.Object[]{r2}
                    com.google.protobuf.I.access$1100(r0, r1, r2)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public com.google.protobuf.InterfaceC4883d0.a j() {
                    r1 = this;
                    java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                    java.lang.String r0 = "newBuilderForField() called on a non-Message type."
                    r1.<init>(r0)
                    throw r1
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object k(com.google.protobuf.I r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$e$a r1 = r1.f55729b
                    java.lang.reflect.Method r1 = r1.f55730a
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "hasField() called on a repeated field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public void m(com.google.protobuf.I.b r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2, r3}
                    com.google.protobuf.I$f$e$a r0 = r0.f55729b
                    java.lang.reflect.Method r0 = r0.f55734e
                    com.google.protobuf.I.access$1100(r0, r1, r2)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object n(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2}
                    com.google.protobuf.I$f$e$a r0 = r0.f55729b
                    java.lang.reflect.Method r0 = r0.f55733d
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r0, r1, r2)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object o(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$e$a r1 = r1.f55729b
                    java.lang.reflect.Method r1 = r1.f55731b
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "hasField() called on a repeated field."
                    r0.<init>(r1)
                    throw r0
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.I$f$f, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0642f extends com.google.protobuf.I.f.e {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final java.lang.reflect.Method f55739c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.lang.reflect.Method f55740d;

            public C0642f(java.lang.String r3, java.lang.Class r4, java.lang.Class r5) {
                    r2 = this;
                    r2.<init>(r3, r4, r5)
                    java.lang.Class r4 = r2.f55728a
                    r0 = 0
                    java.lang.Class[] r0 = new java.lang.Class[r0]
                    java.lang.String r1 = "newBuilder"
                    java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r4, r1, r0)
                    r2.f55739c = r4
                    java.lang.String r4 = "get"
                    java.lang.String r0 = "Builder"
                    java.lang.String r3 = F9.j.c(r4, r3, r0)
                    java.lang.Class r4 = java.lang.Integer.TYPE
                    java.lang.Class[] r4 = new java.lang.Class[]{r4}
                    java.lang.reflect.Method r3 = com.google.protobuf.I.access$1000(r5, r3, r4)
                    r2.f55740d = r3
                    return
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a a(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                    java.lang.Object[] r2 = new java.lang.Object[]{r2}
                    java.lang.reflect.Method r0 = r0.f55740d
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r0, r1, r2)
                    com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                    return r0
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void i(com.google.protobuf.I.b r4, java.lang.Object r5) {
                    r3 = this;
                    java.lang.Class r0 = r3.f55728a
                    boolean r0 = r0.isInstance(r5)
                    if (r0 == 0) goto L9
                    goto L1f
                L9:
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r1 = r3.f55739c
                    r2 = 0
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                    com.google.protobuf.d0 r5 = (com.google.protobuf.InterfaceC4883d0) r5
                    com.google.protobuf.d0$a r5 = r0.mergeFrom(r5)
                    com.google.protobuf.d0 r5 = r5.build()
                L1f:
                    super.i(r4, r5)
                    return
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a j() {
                    r2 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r2 = r2.f55739c
                    r1 = 0
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r2, r1, r0)
                    com.google.protobuf.d0$a r2 = (com.google.protobuf.InterfaceC4883d0.a) r2
                    return r2
            }

            @Override // com.google.protobuf.I.f.e, com.google.protobuf.I.f.a
            public final void m(com.google.protobuf.I.b r4, int r5, java.lang.Object r6) {
                    r3 = this;
                    java.lang.Class r0 = r3.f55728a
                    boolean r0 = r0.isInstance(r6)
                    if (r0 == 0) goto L9
                    goto L1f
                L9:
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r1 = r3.f55739c
                    r2 = 0
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                    com.google.protobuf.d0 r6 = (com.google.protobuf.InterfaceC4883d0) r6
                    com.google.protobuf.d0$a r6 = r0.mergeFrom(r6)
                    com.google.protobuf.d0 r6 = r6.build()
                L1f:
                    super.m(r4, r5, r6)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends com.google.protobuf.I.f.h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final com.google.protobuf.C4908q.e f55741f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.reflect.Method f55742g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final java.lang.reflect.Method f55743h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final boolean f55744i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final java.lang.reflect.Method f55745j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public final java.lang.reflect.Method f55746k;
            public final java.lang.reflect.Method l;

            public g(com.google.protobuf.C4908q.g r4, java.lang.String r5, java.lang.Class<? extends com.google.protobuf.I> r6, java.lang.Class<? extends com.google.protobuf.I.b> r7, java.lang.String r8) {
                    r3 = this;
                    r3.<init>(r4, r5, r6, r7, r8)
                    com.google.protobuf.q$e r8 = r4.q()
                    r3.f55741f = r8
                    java.lang.Class<?> r8 = r3.f55747a
                    java.lang.Class<com.google.protobuf.q$f> r0 = com.google.protobuf.C4908q.f.class
                    java.lang.Class[] r0 = new java.lang.Class[]{r0}
                    java.lang.String r1 = "valueOf"
                    java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r8, r1, r0)
                    r3.f55742g = r8
                    java.lang.Class<?> r8 = r3.f55747a
                    r0 = 0
                    java.lang.Class[] r1 = new java.lang.Class[r0]
                    java.lang.String r2 = "getValueDescriptor"
                    java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r8, r2, r1)
                    r3.f55743h = r8
                    com.google.protobuf.q$h r4 = r4.f56421d
                    com.google.protobuf.q$h$a r4 = r4.r()
                    com.google.protobuf.q$h$a r8 = com.google.protobuf.C4908q.h.a.PROTO3
                    if (r4 != r8) goto L32
                    r4 = 1
                    goto L33
                L32:
                    r4 = r0
                L33:
                    r3.f55744i = r4
                    if (r4 == 0) goto L65
                    java.lang.String r4 = "get"
                    java.lang.String r8 = "Value"
                    java.lang.String r1 = F9.j.c(r4, r5, r8)
                    java.lang.Class[] r2 = new java.lang.Class[r0]
                    java.lang.reflect.Method r6 = com.google.protobuf.I.access$1000(r6, r1, r2)
                    r3.f55745j = r6
                    java.lang.String r4 = F9.j.c(r4, r5, r8)
                    java.lang.Class[] r6 = new java.lang.Class[r0]
                    java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r7, r4, r6)
                    r3.f55746k = r4
                    java.lang.String r4 = "set"
                    java.lang.String r4 = F9.j.c(r4, r5, r8)
                    java.lang.Class r5 = java.lang.Integer.TYPE
                    java.lang.Class[] r5 = new java.lang.Class[]{r5}
                    java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r7, r4, r5)
                    r3.l = r4
                L65:
                    return
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(com.google.protobuf.I.b r3, java.lang.Object r4) {
                    r2 = this;
                    boolean r0 = r2.f55744i
                    if (r0 == 0) goto L18
                    com.google.protobuf.q$f r4 = (com.google.protobuf.C4908q.f) r4
                    com.google.protobuf.p$d r4 = r4.f56414b
                    int r4 = r4.f56090c
                    java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                    java.lang.Object[] r4 = new java.lang.Object[]{r4}
                    java.lang.reflect.Method r2 = r2.l
                    com.google.protobuf.I.access$1100(r2, r3, r4)
                    return
                L18:
                    java.lang.Object[] r4 = new java.lang.Object[]{r4}
                    java.lang.reflect.Method r0 = r2.f55742g
                    r1 = 0
                    java.lang.Object r4 = com.google.protobuf.I.access$1100(r0, r1, r4)
                    super.g(r3, r4)
                    return
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final java.lang.Object k(com.google.protobuf.I r3) {
                    r2 = this;
                    boolean r0 = r2.f55744i
                    r1 = 0
                    if (r0 == 0) goto L1a
                    java.lang.reflect.Method r0 = r2.f55745j
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    java.lang.Object r3 = com.google.protobuf.I.access$1100(r0, r3, r1)
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    int r3 = r3.intValue()
                    com.google.protobuf.q$e r2 = r2.f55741f
                    com.google.protobuf.q$f r2 = r2.p(r3)
                    return r2
                L1a:
                    java.lang.Object r3 = super.k(r3)
                    java.lang.Object[] r0 = new java.lang.Object[r1]
                    java.lang.reflect.Method r2 = r2.f55743h
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r2, r3, r0)
                    return r2
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final java.lang.Object o(com.google.protobuf.I.b r3) {
                    r2 = this;
                    boolean r0 = r2.f55744i
                    r1 = 0
                    if (r0 == 0) goto L1a
                    java.lang.reflect.Method r0 = r2.f55746k
                    java.lang.Object[] r1 = new java.lang.Object[r1]
                    java.lang.Object r3 = com.google.protobuf.I.access$1100(r0, r3, r1)
                    java.lang.Integer r3 = (java.lang.Integer) r3
                    int r3 = r3.intValue()
                    com.google.protobuf.q$e r2 = r2.f55741f
                    com.google.protobuf.q$f r2 = r2.p(r3)
                    return r2
                L1a:
                    java.lang.Object r3 = super.o(r3)
                    java.lang.Object[] r0 = new java.lang.Object[r1]
                    java.lang.reflect.Method r2 = r2.f55743h
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r2, r3, r0)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static class h implements com.google.protobuf.I.f.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final java.lang.Class<?> f55747a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final com.google.protobuf.C4908q.g f55748b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final boolean f55749c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final boolean f55750d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final com.google.protobuf.I.f.h.a f55751e;

            /* JADX INFO: compiled from: MusicApp */
            public static final class a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final java.lang.reflect.Method f55752a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final java.lang.reflect.Method f55753b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final java.lang.reflect.Method f55754c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final java.lang.reflect.Method f55755d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final java.lang.reflect.Method f55756e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final java.lang.reflect.Method f55757f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final java.lang.reflect.Method f55758g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final java.lang.reflect.Method f55759h;

                public a(java.lang.String r7, java.lang.Class r8, java.lang.Class r9, java.lang.String r10, boolean r11, boolean r12) {
                        r6 = this;
                        r6.<init>()
                        java.lang.String r0 = "get"
                        java.lang.String r1 = A.b.e(r0, r7)
                        r2 = 0
                        java.lang.Class[] r3 = new java.lang.Class[r2]
                        java.lang.reflect.Method r1 = com.google.protobuf.I.access$1000(r8, r1, r3)
                        r6.f55752a = r1
                        java.lang.String r3 = A.b.e(r0, r7)
                        java.lang.Class[] r4 = new java.lang.Class[r2]
                        java.lang.reflect.Method r3 = com.google.protobuf.I.access$1000(r9, r3, r4)
                        r6.f55753b = r3
                        java.lang.Class r1 = r1.getReturnType()
                        java.lang.String r3 = "set"
                        java.lang.String r3 = A.b.e(r3, r7)
                        java.lang.Class[] r1 = new java.lang.Class[]{r1}
                        java.lang.reflect.Method r1 = com.google.protobuf.I.access$1000(r9, r3, r1)
                        r6.f55754c = r1
                        java.lang.String r1 = "has"
                        r3 = 0
                        if (r12 == 0) goto L42
                        java.lang.String r4 = A.b.e(r1, r7)
                        java.lang.Class[] r5 = new java.lang.Class[r2]
                        java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r8, r4, r5)
                        goto L43
                    L42:
                        r4 = r3
                    L43:
                        r6.f55755d = r4
                        if (r12 == 0) goto L52
                        java.lang.String r12 = A.b.e(r1, r7)
                        java.lang.Class[] r1 = new java.lang.Class[r2]
                        java.lang.reflect.Method r12 = com.google.protobuf.I.access$1000(r9, r12, r1)
                        goto L53
                    L52:
                        r12 = r3
                    L53:
                        r6.f55756e = r12
                        java.lang.String r12 = "clear"
                        java.lang.String r7 = A.b.e(r12, r7)
                        java.lang.Class[] r12 = new java.lang.Class[r2]
                        java.lang.reflect.Method r7 = com.google.protobuf.I.access$1000(r9, r7, r12)
                        r6.f55757f = r7
                        java.lang.String r7 = "Case"
                        if (r11 == 0) goto L72
                        java.lang.String r12 = F9.j.c(r0, r10, r7)
                        java.lang.Class[] r1 = new java.lang.Class[r2]
                        java.lang.reflect.Method r8 = com.google.protobuf.I.access$1000(r8, r12, r1)
                        goto L73
                    L72:
                        r8 = r3
                    L73:
                        r6.f55758g = r8
                        if (r11 == 0) goto L81
                        java.lang.String r7 = F9.j.c(r0, r10, r7)
                        java.lang.Class[] r8 = new java.lang.Class[r2]
                        java.lang.reflect.Method r3 = com.google.protobuf.I.access$1000(r9, r7, r8)
                    L81:
                        r6.f55759h = r3
                        return
                }
            }

            public h(com.google.protobuf.C4908q.g r11, java.lang.String r12, java.lang.Class<? extends com.google.protobuf.I> r13, java.lang.Class<? extends com.google.protobuf.I.b> r14, java.lang.String r15) {
                    r10 = this;
                    r10.<init>()
                    com.google.protobuf.q$k r0 = r11.f56427k
                    r1 = 0
                    r2 = 1
                    if (r0 == 0) goto L11
                    boolean r0 = r0.o()
                    if (r0 != 0) goto L11
                    r8 = r2
                    goto L12
                L11:
                    r8 = r1
                L12:
                    r10.f55749c = r8
                    com.google.protobuf.q$h r0 = r11.f56421d
                    com.google.protobuf.q$h$a r3 = r0.r()
                    com.google.protobuf.q$h$a r4 = com.google.protobuf.C4908q.h.a.PROTO2
                    if (r3 == r4) goto L42
                    boolean r3 = r11.f56423f
                    if (r3 != 0) goto L42
                    com.google.protobuf.q$h$a r0 = r0.r()
                    if (r0 != r4) goto L33
                    boolean r0 = r11.t()
                    if (r0 == 0) goto L33
                    com.google.protobuf.q$k r0 = r11.f56427k
                    if (r0 != 0) goto L33
                    goto L42
                L33:
                    if (r8 != 0) goto L40
                    com.google.protobuf.q$g$c r0 = r11.f56424g
                    com.google.protobuf.q$g$b r0 = r0.e()
                    com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.MESSAGE
                    if (r0 != r3) goto L40
                    goto L42
                L40:
                    r9 = r1
                    goto L43
                L42:
                    r9 = r2
                L43:
                    r10.f55750d = r9
                    com.google.protobuf.I$f$h$a r3 = new com.google.protobuf.I$f$h$a
                    r4 = r12
                    r5 = r13
                    r6 = r14
                    r7 = r15
                    r3.<init>(r4, r5, r6, r7, r8, r9)
                    r10.f55748b = r11
                    java.lang.reflect.Method r11 = r3.f55752a
                    java.lang.Class r11 = r11.getReturnType()
                    r10.f55747a = r11
                    r10.f55751e = r3
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a a(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedFieldBuilder() called on a non-Message type."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object b(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.Object r0 = r0.k(r1)
                    return r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int c(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedFieldSize() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void d(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$h$a r1 = r1.f55751e
                    java.lang.reflect.Method r1 = r1.f55757f
                    com.google.protobuf.I.access$1100(r1, r2, r0)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object e(int r1, com.google.protobuf.I r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedField() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final int f(com.google.protobuf.I r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedFieldSize() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public void g(com.google.protobuf.I.b r1, java.lang.Object r2) {
                    r0 = this;
                    com.google.protobuf.I$f$h$a r0 = r0.f55751e
                    java.lang.reflect.Method r0 = r0.f55754c
                    java.lang.Object[] r2 = new java.lang.Object[]{r2}
                    com.google.protobuf.I.access$1100(r0, r1, r2)
                    return
            }

            @Override // com.google.protobuf.I.f.a
            public com.google.protobuf.InterfaceC4883d0.a h(com.google.protobuf.I.b r1) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getFieldBuilder() called on a non-Message type."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final void i(com.google.protobuf.I.b r1, java.lang.Object r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "addRepeatedField() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public com.google.protobuf.InterfaceC4883d0.a j() {
                    r1 = this;
                    java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                    java.lang.String r0 = "newBuilderForField() called on a non-Message type."
                    r1.<init>(r0)
                    throw r1
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object k(com.google.protobuf.I r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$h$a r1 = r1.f55751e
                    java.lang.reflect.Method r1 = r1.f55752a
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean l(com.google.protobuf.I r6) {
                    r5 = this;
                    boolean r0 = r5.f55750d
                    com.google.protobuf.I$f$h$a r1 = r5.f55751e
                    r2 = 0
                    if (r0 != 0) goto L32
                    boolean r0 = r5.f55749c
                    r3 = 1
                    com.google.protobuf.q$g r4 = r5.f55748b
                    if (r0 == 0) goto L24
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    java.lang.reflect.Method r0 = r1.f55758g
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r0, r6, r5)
                    com.google.protobuf.K$c r5 = (com.google.protobuf.K.c) r5
                    int r5 = r5.getNumber()
                    com.google.protobuf.p$g r6 = r4.f56419b
                    int r6 = r6.f56119c
                    if (r5 != r6) goto L23
                    return r3
                L23:
                    return r2
                L24:
                    java.lang.Object r5 = r5.k(r6)
                    java.lang.Object r6 = r4.p()
                    boolean r5 = r5.equals(r6)
                    r5 = r5 ^ r3
                    return r5
                L32:
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    java.lang.reflect.Method r0 = r1.f55755d
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r0, r6, r5)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    return r5
            }

            @Override // com.google.protobuf.I.f.a
            public final void m(com.google.protobuf.I.b r1, int r2, java.lang.Object r3) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "setRepeatedField() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public final java.lang.Object n(com.google.protobuf.I.b r1, int r2) {
                    r0 = this;
                    java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                    java.lang.String r1 = "getRepeatedField() called on a singular field."
                    r0.<init>(r1)
                    throw r0
            }

            @Override // com.google.protobuf.I.f.a
            public java.lang.Object o(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    com.google.protobuf.I$f$h$a r1 = r1.f55751e
                    java.lang.reflect.Method r1 = r1.f55753b
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    return r1
            }

            @Override // com.google.protobuf.I.f.a
            public final boolean p(com.google.protobuf.I.b r6) {
                    r5 = this;
                    boolean r0 = r5.f55750d
                    com.google.protobuf.I$f$h$a r1 = r5.f55751e
                    r2 = 0
                    if (r0 != 0) goto L32
                    boolean r0 = r5.f55749c
                    r3 = 1
                    com.google.protobuf.q$g r4 = r5.f55748b
                    if (r0 == 0) goto L24
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    java.lang.reflect.Method r0 = r1.f55759h
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r0, r6, r5)
                    com.google.protobuf.K$c r5 = (com.google.protobuf.K.c) r5
                    int r5 = r5.getNumber()
                    com.google.protobuf.p$g r6 = r4.f56419b
                    int r6 = r6.f56119c
                    if (r5 != r6) goto L23
                    return r3
                L23:
                    return r2
                L24:
                    java.lang.Object r5 = r5.o(r6)
                    java.lang.Object r6 = r4.p()
                    boolean r5 = r5.equals(r6)
                    r5 = r5 ^ r3
                    return r5
                L32:
                    java.lang.Object[] r5 = new java.lang.Object[r2]
                    java.lang.reflect.Method r0 = r1.f55756e
                    java.lang.Object r5 = com.google.protobuf.I.access$1100(r0, r6, r5)
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    return r5
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class i extends com.google.protobuf.I.f.h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.reflect.Method f55760f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.reflect.Method f55761g;

            public i(com.google.protobuf.C4908q.g r2, java.lang.String r3, java.lang.Class<? extends com.google.protobuf.I> r4, java.lang.Class<? extends com.google.protobuf.I.b> r5, java.lang.String r6) {
                    r1 = this;
                    r1.<init>(r2, r3, r4, r5, r6)
                    java.lang.Class<?> r2 = r1.f55747a
                    r4 = 0
                    java.lang.Class[] r6 = new java.lang.Class[r4]
                    java.lang.String r0 = "newBuilder"
                    java.lang.reflect.Method r2 = com.google.protobuf.I.access$1000(r2, r0, r6)
                    r1.f55760f = r2
                    java.lang.String r2 = "get"
                    java.lang.String r6 = "Builder"
                    java.lang.String r2 = F9.j.c(r2, r3, r6)
                    java.lang.Class[] r3 = new java.lang.Class[r4]
                    java.lang.reflect.Method r2 = com.google.protobuf.I.access$1000(r5, r2, r3)
                    r1.f55761g = r2
                    return
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(com.google.protobuf.I.b r4, java.lang.Object r5) {
                    r3 = this;
                    java.lang.Class<?> r0 = r3.f55747a
                    boolean r0 = r0.isInstance(r5)
                    if (r0 == 0) goto L9
                    goto L1f
                L9:
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r1 = r3.f55760f
                    r2 = 0
                    java.lang.Object r0 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    com.google.protobuf.d0$a r0 = (com.google.protobuf.InterfaceC4883d0.a) r0
                    com.google.protobuf.d0 r5 = (com.google.protobuf.InterfaceC4883d0) r5
                    com.google.protobuf.d0$a r5 = r0.mergeFrom(r5)
                    com.google.protobuf.d0 r5 = r5.buildPartial()
                L1f:
                    super.g(r4, r5)
                    return
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a h(com.google.protobuf.I.b r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r1 = r1.f55761g
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    com.google.protobuf.d0$a r1 = (com.google.protobuf.InterfaceC4883d0.a) r1
                    return r1
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final com.google.protobuf.InterfaceC4883d0.a j() {
                    r2 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r2 = r2.f55760f
                    r1 = 0
                    java.lang.Object r2 = com.google.protobuf.I.access$1100(r2, r1, r0)
                    com.google.protobuf.d0$a r2 = (com.google.protobuf.InterfaceC4883d0.a) r2
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class j extends com.google.protobuf.I.f.h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final java.lang.reflect.Method f55762f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final java.lang.reflect.Method f55763g;

            public j(com.google.protobuf.C4908q.g r4, java.lang.String r5, java.lang.Class<? extends com.google.protobuf.I> r6, java.lang.Class<? extends com.google.protobuf.I.b> r7, java.lang.String r8) {
                    r3 = this;
                    r3.<init>(r4, r5, r6, r7, r8)
                    java.lang.String r4 = "get"
                    java.lang.String r8 = "Bytes"
                    java.lang.String r0 = F9.j.c(r4, r5, r8)
                    r1 = 0
                    java.lang.Class[] r2 = new java.lang.Class[r1]
                    java.lang.reflect.Method r6 = com.google.protobuf.I.access$1000(r6, r0, r2)
                    r3.f55762f = r6
                    java.lang.String r4 = F9.j.c(r4, r5, r8)
                    java.lang.Class[] r6 = new java.lang.Class[r1]
                    com.google.protobuf.I.access$1000(r7, r4, r6)
                    java.lang.String r4 = "set"
                    java.lang.String r4 = F9.j.c(r4, r5, r8)
                    java.lang.Class<com.google.protobuf.h> r5 = com.google.protobuf.AbstractC4890h.class
                    java.lang.Class[] r5 = new java.lang.Class[]{r5}
                    java.lang.reflect.Method r4 = com.google.protobuf.I.access$1000(r7, r4, r5)
                    r3.f55763g = r4
                    return
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final java.lang.Object b(com.google.protobuf.I r2) {
                    r1 = this;
                    r0 = 0
                    java.lang.Object[] r0 = new java.lang.Object[r0]
                    java.lang.reflect.Method r1 = r1.f55762f
                    java.lang.Object r1 = com.google.protobuf.I.access$1100(r1, r2, r0)
                    return r1
            }

            @Override // com.google.protobuf.I.f.h, com.google.protobuf.I.f.a
            public final void g(com.google.protobuf.I.b r2, java.lang.Object r3) {
                    r1 = this;
                    boolean r0 = r3 instanceof com.google.protobuf.AbstractC4890h
                    if (r0 == 0) goto Le
                    java.lang.reflect.Method r1 = r1.f55763g
                    java.lang.Object[] r3 = new java.lang.Object[]{r3}
                    com.google.protobuf.I.access$1100(r1, r2, r3)
                    return
                Le:
                    super.g(r2, r3)
                    return
            }
        }

        public f(com.google.protobuf.C4908q.b r1, java.lang.String[] r2) {
                r0 = this;
                r0.<init>()
                r0.f55708a = r1
                r0.f55710c = r2
                java.util.List r2 = r1.s()
                int r2 = r2.size()
                com.google.protobuf.I$f$a[] r2 = new com.google.protobuf.I.f.a[r2]
                r0.f55709b = r2
                java.util.List r1 = r1.u()
                int r1 = r1.size()
                com.google.protobuf.I$f$c[] r1 = new com.google.protobuf.I.f.c[r1]
                r0.f55711d = r1
                r1 = 0
                r0.f55712e = r1
                return
        }

        public static com.google.protobuf.I.f.c a(com.google.protobuf.I.f r2, com.google.protobuf.C4908q.k r3) {
                r2.getClass()
                com.google.protobuf.q$b r0 = r3.f56443e
                com.google.protobuf.q$b r1 = r2.f55708a
                if (r0 != r1) goto L10
                com.google.protobuf.I$f$c[] r2 = r2.f55711d
                int r3 = r3.f56439a
                r2 = r2[r3]
                return r2
            L10:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "OneofDescriptor does not match message type."
                r2.<init>(r3)
                throw r2
        }

        public static com.google.protobuf.I.f.a b(com.google.protobuf.I.f r2, com.google.protobuf.C4908q.g r3) {
                r2.getClass()
                com.google.protobuf.q$b r0 = r3.f56425h
                com.google.protobuf.q$b r1 = r2.f55708a
                if (r0 != r1) goto L20
                com.google.protobuf.p$g r0 = r3.f56419b
                boolean r0 = r0.g()
                if (r0 != 0) goto L18
                com.google.protobuf.I$f$a[] r2 = r2.f55709b
                int r3 = r3.f56418a
                r2 = r2[r3]
                return r2
            L18:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "This type does not have extensions."
                r2.<init>(r3)
                throw r2
            L20:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "FieldDescriptor does not match message type."
                r2.<init>(r3)
                throw r2
        }

        public final void c(java.lang.Class r11, java.lang.Class r12) {
                r10 = this;
                boolean r0 = r10.f55712e
                if (r0 == 0) goto L5
                return
            L5:
                monitor-enter(r10)
                boolean r0 = r10.f55712e     // Catch: java.lang.Throwable -> Lc
                if (r0 == 0) goto Lf
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
                return
            Lc:
                r0 = move-exception
                goto L10f
            Lf:
                com.google.protobuf.I$f$a[] r0 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                int r0 = r0.length     // Catch: java.lang.Throwable -> Lc
                r7 = 0
                r8 = r7
            L14:
                r9 = 0
                if (r8 >= r0) goto Lec
                com.google.protobuf.q$b r1 = r10.f55708a     // Catch: java.lang.Throwable -> Lc
                java.util.List r1 = r1.s()     // Catch: java.lang.Throwable -> Lc
                java.lang.Object r1 = r1.get(r8)     // Catch: java.lang.Throwable -> Lc
                r2 = r1
                com.google.protobuf.q$g r2 = (com.google.protobuf.C4908q.g) r2     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$k r1 = r2.f56427k     // Catch: java.lang.Throwable -> Lc
                if (r1 == 0) goto L2f
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                int r1 = r1.f56439a     // Catch: java.lang.Throwable -> Lc
                int r1 = r1 + r0
                r9 = r3[r1]     // Catch: java.lang.Throwable -> Lc
            L2f:
                r6 = r9
                boolean r1 = r2.i()     // Catch: java.lang.Throwable -> Lc
                if (r1 == 0) goto L8b
                com.google.protobuf.q$g$c r1 = r2.f56424g     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r1 = r1.e()     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.MESSAGE     // Catch: java.lang.Throwable -> Lc
                if (r1 != r3) goto L64
                boolean r1 = r2.s()     // Catch: java.lang.Throwable -> Lc
                if (r1 == 0) goto L55
                com.google.protobuf.I$f$a[] r1 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$b r3 = new com.google.protobuf.I$f$b     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r6 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r6 = r6[r8]     // Catch: java.lang.Throwable -> Lc
                r3.<init>(r2, r11)     // Catch: java.lang.Throwable -> Lc
                r1[r8] = r3     // Catch: java.lang.Throwable -> Lc
                goto Le8
            L55:
                com.google.protobuf.I$f$a[] r1 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$f r2 = new com.google.protobuf.I$f$f     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r2.<init>(r3, r11, r12)     // Catch: java.lang.Throwable -> Lc
                r1[r8] = r2     // Catch: java.lang.Throwable -> Lc
                goto Le8
            L64:
                com.google.protobuf.q$g$c r1 = r2.f56424g     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r1 = r1.e()     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.ENUM     // Catch: java.lang.Throwable -> Lc
                if (r1 != r3) goto L7d
                com.google.protobuf.I$f$a[] r1 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$d r3 = new com.google.protobuf.I$f$d     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r6 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r6 = r6[r8]     // Catch: java.lang.Throwable -> Lc
                r3.<init>(r2, r6, r11, r12)     // Catch: java.lang.Throwable -> Lc
                r1[r8] = r3     // Catch: java.lang.Throwable -> Lc
                goto Le8
            L7d:
                com.google.protobuf.I$f$a[] r1 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$e r2 = new com.google.protobuf.I$f$e     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r2.<init>(r3, r11, r12)     // Catch: java.lang.Throwable -> Lc
                r1[r8] = r2     // Catch: java.lang.Throwable -> Lc
                goto Le8
            L8b:
                com.google.protobuf.q$g$c r1 = r2.f56424g     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r1 = r1.e()     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.MESSAGE     // Catch: java.lang.Throwable -> Lc
                if (r1 != r3) goto La5
                com.google.protobuf.I$f$a[] r9 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$i r1 = new com.google.protobuf.I$f$i     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r4 = r11
                r5 = r12
                r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lc
                r9[r8] = r1     // Catch: java.lang.Throwable -> Lc
                goto Le8
            La5:
                com.google.protobuf.q$g$c r1 = r2.f56424g     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r1 = r1.e()     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.ENUM     // Catch: java.lang.Throwable -> Lc
                if (r1 != r3) goto Lbf
                com.google.protobuf.I$f$a[] r9 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$g r1 = new com.google.protobuf.I$f$g     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r4 = r11
                r5 = r12
                r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lc
                r9[r8] = r1     // Catch: java.lang.Throwable -> Lc
                goto Le8
            Lbf:
                com.google.protobuf.q$g$c r1 = r2.f56424g     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r1 = r1.e()     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.STRING     // Catch: java.lang.Throwable -> Lc
                if (r1 != r3) goto Ld9
                com.google.protobuf.I$f$a[] r9 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$j r1 = new com.google.protobuf.I$f$j     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r4 = r11
                r5 = r12
                r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lc
                r9[r8] = r1     // Catch: java.lang.Throwable -> Lc
                goto Le8
            Ld9:
                com.google.protobuf.I$f$a[] r9 = r10.f55709b     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$h r1 = new com.google.protobuf.I$f$h     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r3 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                r3 = r3[r8]     // Catch: java.lang.Throwable -> Lc
                r4 = r11
                r5 = r12
                r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lc
                r9[r8] = r1     // Catch: java.lang.Throwable -> Lc
            Le8:
                int r8 = r8 + 1
                goto L14
            Lec:
                com.google.protobuf.I$f$c[] r1 = r10.f55711d     // Catch: java.lang.Throwable -> Lc
                int r8 = r1.length     // Catch: java.lang.Throwable -> Lc
                r3 = r7
            Lf0:
                if (r3 >= r8) goto L108
                com.google.protobuf.I$f$c[] r7 = r10.f55711d     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.I$f$c r1 = new com.google.protobuf.I$f$c     // Catch: java.lang.Throwable -> Lc
                com.google.protobuf.q$b r2 = r10.f55708a     // Catch: java.lang.Throwable -> Lc
                java.lang.String[] r4 = r10.f55710c     // Catch: java.lang.Throwable -> Lc
                int r5 = r3 + r0
                r4 = r4[r5]     // Catch: java.lang.Throwable -> Lc
                r5 = r11
                r6 = r12
                r1.<init>(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lc
                r7[r3] = r1     // Catch: java.lang.Throwable -> Lc
                int r3 = r3 + 1
                goto Lf0
            L108:
                r0 = 1
                r10.f55712e = r0     // Catch: java.lang.Throwable -> Lc
                r10.f55710c = r9     // Catch: java.lang.Throwable -> Lc
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
                return
            L10f:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lc
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.google.protobuf.I.g f55764a = null;

        static {
                com.google.protobuf.I$g r0 = new com.google.protobuf.I$g
                r0.<init>()
                com.google.protobuf.I.g.f55764a = r0
                return
        }
    }

    public I() {
            r1 = this;
            r1.<init>()
            com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
            r1.unknownFields = r0
            return
    }

    public I(com.google.protobuf.I.b<?> r1) {
            r0 = this;
            r0.<init>()
            com.google.protobuf.M0 r1 = r1.getUnknownFields()
            r0.unknownFields = r1
            return
    }

    public static /* synthetic */ java.lang.reflect.Method access$1000(java.lang.Class r0, java.lang.String r1, java.lang.Class[] r2) {
            java.lang.reflect.Method r0 = getMethodOrDie(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ java.lang.Object access$1100(java.lang.reflect.Method r0, java.lang.Object r1, java.lang.Object[] r2) {
            java.lang.Object r0 = invokeOrDie(r0, r1, r2)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.AbstractC4913t access$500(com.google.protobuf.AbstractC4915u r0) {
            com.google.protobuf.t r0 = checkNotLite(r0)
            return r0
    }

    public static /* synthetic */ java.util.Map access$800(com.google.protobuf.I r0, boolean r1) {
            java.util.Map r0 = r0.getAllFieldsMutable(r1)
            return r0
    }

    public static boolean canUseUnsafe() {
            boolean r0 = com.google.protobuf.R0.f55810e
            if (r0 == 0) goto La
            boolean r0 = com.google.protobuf.R0.f55809d
            if (r0 == 0) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    private static <MessageType extends com.google.protobuf.I.e<MessageType>, T> com.google.protobuf.AbstractC4913t<MessageType, T> checkNotLite(com.google.protobuf.AbstractC4915u<MessageType, T> r1) {
            r1.getClass()
            boolean r0 = r1 instanceof com.google.protobuf.AbstractC4913t
            if (r0 == 0) goto La
            com.google.protobuf.t r1 = (com.google.protobuf.AbstractC4913t) r1
            return r1
        La:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Expected non-lite extension."
            r1.<init>(r0)
            throw r1
    }

    public static int computeStringSize(int r1, java.lang.Object r2) {
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto L10
            java.lang.String r2 = (java.lang.String) r2
            int r1 = com.google.protobuf.AbstractC4896k.q(r1)
            int r2 = com.google.protobuf.AbstractC4896k.p(r2)
            int r2 = r2 + r1
            return r2
        L10:
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            int r1 = com.google.protobuf.AbstractC4896k.c(r1, r2)
            return r1
    }

    public static int computeStringSizeNoTag(java.lang.Object r1) {
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Lb
            java.lang.String r1 = (java.lang.String) r1
            int r1 = com.google.protobuf.AbstractC4896k.p(r1)
            return r1
        Lb:
            com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
            int r1 = com.google.protobuf.AbstractC4896k.d(r1)
            return r1
    }

    public static com.google.protobuf.K.a emptyBooleanList() {
            com.google.protobuf.f r0 = com.google.protobuf.C4886f.f55851d
            return r0
    }

    public static com.google.protobuf.K.b emptyDoubleList() {
            com.google.protobuf.r r0 = com.google.protobuf.r.f56452d
            return r0
    }

    public static com.google.protobuf.K.f emptyFloatList() {
            com.google.protobuf.F r0 = com.google.protobuf.F.f55671d
            return r0
    }

    public static com.google.protobuf.K.g emptyIntList() {
            com.google.protobuf.J r0 = com.google.protobuf.J.f55766d
            return r0
    }

    public static com.google.protobuf.K.i emptyLongList() {
            com.google.protobuf.T r0 = com.google.protobuf.T.f55819d
            return r0
    }

    public static void enableAlwaysUseFieldBuildersForTesting() {
            r0 = 1
            setAlwaysUseFieldBuildersForTesting(r0)
            return
    }

    private java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFieldsMutable(boolean r7) {
            r6 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            com.google.protobuf.I$f r1 = r6.internalGetFieldAccessorTable()
            com.google.protobuf.q$b r1 = r1.f55708a
            java.util.List r1 = r1.s()
            r2 = 0
        L10:
            int r3 = r1.size()
            if (r2 >= r3) goto L6c
            java.lang.Object r3 = r1.get(r2)
            com.google.protobuf.q$g r3 = (com.google.protobuf.C4908q.g) r3
            com.google.protobuf.q$k r4 = r3.f56427k
            if (r4 == 0) goto L31
            int r3 = r4.f56444f
            int r3 = r3 + (-1)
            int r2 = r2 + r3
            boolean r3 = r6.hasOneof(r4)
            if (r3 != 0) goto L2c
            goto L69
        L2c:
            com.google.protobuf.q$g r3 = r6.getOneofFieldDescriptor(r4)
            goto L4e
        L31:
            boolean r4 = r3.i()
            if (r4 == 0) goto L47
            java.lang.Object r4 = r6.getField(r3)
            java.util.List r4 = (java.util.List) r4
            boolean r5 = r4.isEmpty()
            if (r5 != 0) goto L69
            r0.put(r3, r4)
            goto L69
        L47:
            boolean r4 = r6.hasField(r3)
            if (r4 != 0) goto L4e
            goto L69
        L4e:
            if (r7 == 0) goto L62
            com.google.protobuf.q$g$c r4 = r3.f56424g
            com.google.protobuf.q$g$b r4 = r4.e()
            com.google.protobuf.q$g$b r5 = com.google.protobuf.C4908q.g.b.STRING
            if (r4 != r5) goto L62
            java.lang.Object r4 = r6.getFieldRaw(r3)
            r0.put(r3, r4)
            goto L69
        L62:
            java.lang.Object r4 = r6.getField(r3)
            r0.put(r3, r4)
        L69:
            int r2 = r2 + 1
            goto L10
        L6c:
            return r0
    }

    private static java.lang.reflect.Method getMethodOrDie(java.lang.Class r3, java.lang.String r4, java.lang.Class... r5) {
            java.lang.reflect.Method r3 = r3.getMethod(r4, r5)     // Catch: java.lang.NoSuchMethodException -> L5
            return r3
        L5:
            r5 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Generated message class \""
            r1.<init>(r2)
            java.lang.String r3 = r3.getName()
            r1.append(r3)
            java.lang.String r3 = "\" missing method \""
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = "\"."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3, r5)
            throw r0
    }

    private static java.lang.Object invokeOrDie(java.lang.reflect.Method r0, java.lang.Object r1, java.lang.Object... r2) {
            java.lang.Object r0 = r0.invoke(r1, r2)     // Catch: java.lang.reflect.InvocationTargetException -> L5 java.lang.IllegalAccessException -> L20
            return r0
        L5:
            r0 = move-exception
            java.lang.Throwable r0 = r0.getCause()
            boolean r1 = r0 instanceof java.lang.RuntimeException
            if (r1 != 0) goto L1d
            boolean r1 = r0 instanceof java.lang.Error
            if (r1 == 0) goto L15
            java.lang.Error r0 = (java.lang.Error) r0
            throw r0
        L15:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Unexpected exception thrown by generated accessor method."
            r1.<init>(r2, r0)
            throw r1
        L1d:
            java.lang.RuntimeException r0 = (java.lang.RuntimeException) r0
            throw r0
        L20:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Couldn't use Java reflection to implement protocol message reflection."
            r1.<init>(r2, r0)
            throw r1
    }

    public static boolean isStringEmpty(java.lang.Object r1) {
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Lb
            java.lang.String r1 = (java.lang.String) r1
            boolean r1 = r1.isEmpty()
            return r1
        Lb:
            com.google.protobuf.h r1 = (com.google.protobuf.AbstractC4890h) r1
            boolean r1 = r1.isEmpty()
            return r1
    }

    private static <V> void maybeSerializeBooleanEntryTo(com.google.protobuf.AbstractC4896k r0, java.util.Map<java.lang.Boolean, V> r1, com.google.protobuf.V<java.lang.Boolean, V> r2, int r3, boolean r4) throws java.io.IOException {
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto Lb
            return
        Lb:
            r2.getClass()
            r0 = 0
            throw r0
    }

    public static com.google.protobuf.K.a mutableCopy(com.google.protobuf.K.a r3) {
            int r0 = r3.size()
            if (r0 != 0) goto L9
            r0 = 10
            goto Lb
        L9:
            int r0 = r0 * 2
        Lb:
            com.google.protobuf.f r3 = (com.google.protobuf.C4886f) r3
            int r1 = r3.f55853c
            if (r0 < r1) goto L1f
            com.google.protobuf.f r1 = new com.google.protobuf.f
            boolean[] r2 = r3.f55852b
            boolean[] r0 = java.util.Arrays.copyOf(r2, r0)
            int r3 = r3.f55853c
            r1.<init>(r0, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public static com.google.protobuf.K.b mutableCopy(com.google.protobuf.K.b r3) {
            int r0 = r3.size()
            if (r0 != 0) goto L9
            r0 = 10
            goto Lb
        L9:
            int r0 = r0 * 2
        Lb:
            com.google.protobuf.r r3 = (com.google.protobuf.r) r3
            int r1 = r3.f56454c
            if (r0 < r1) goto L1f
            com.google.protobuf.r r1 = new com.google.protobuf.r
            double[] r2 = r3.f56453b
            double[] r0 = java.util.Arrays.copyOf(r2, r0)
            int r3 = r3.f56454c
            r1.<init>(r0, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public static com.google.protobuf.K.f mutableCopy(com.google.protobuf.K.f r3) {
            int r0 = r3.size()
            if (r0 != 0) goto L9
            r0 = 10
            goto Lb
        L9:
            int r0 = r0 * 2
        Lb:
            com.google.protobuf.F r3 = (com.google.protobuf.F) r3
            int r1 = r3.f55673c
            if (r0 < r1) goto L1f
            com.google.protobuf.F r1 = new com.google.protobuf.F
            float[] r2 = r3.f55672b
            float[] r0 = java.util.Arrays.copyOf(r2, r0)
            int r3 = r3.f55673c
            r1.<init>(r0, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public static com.google.protobuf.K.g mutableCopy(com.google.protobuf.K.g r3) {
            int r0 = r3.size()
            if (r0 != 0) goto L9
            r0 = 10
            goto Lb
        L9:
            int r0 = r0 * 2
        Lb:
            com.google.protobuf.J r3 = (com.google.protobuf.J) r3
            int r1 = r3.f55768c
            if (r0 < r1) goto L1f
            com.google.protobuf.J r1 = new com.google.protobuf.J
            int[] r2 = r3.f55767b
            int[] r0 = java.util.Arrays.copyOf(r2, r0)
            int r3 = r3.f55768c
            r1.<init>(r0, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public static com.google.protobuf.K.i mutableCopy(com.google.protobuf.K.i r3) {
            int r0 = r3.size()
            if (r0 != 0) goto L9
            r0 = 10
            goto Lb
        L9:
            int r0 = r0 * 2
        Lb:
            com.google.protobuf.T r3 = (com.google.protobuf.T) r3
            int r1 = r3.f55821c
            if (r0 < r1) goto L1f
            com.google.protobuf.T r1 = new com.google.protobuf.T
            long[] r2 = r3.f55820b
            long[] r0 = java.util.Arrays.copyOf(r2, r0)
            int r3 = r3.f55821c
            r1.<init>(r0, r3)
            return r1
        L1f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public static com.google.protobuf.K.a newBooleanList() {
            com.google.protobuf.f r0 = new com.google.protobuf.f
            r0.<init>()
            return r0
    }

    public static com.google.protobuf.K.b newDoubleList() {
            com.google.protobuf.r r0 = new com.google.protobuf.r
            r0.<init>()
            return r0
    }

    public static com.google.protobuf.K.f newFloatList() {
            com.google.protobuf.F r0 = new com.google.protobuf.F
            r0.<init>()
            return r0
    }

    public static com.google.protobuf.K.g newIntList() {
            com.google.protobuf.J r0 = new com.google.protobuf.J
            r0.<init>()
            return r0
    }

    public static com.google.protobuf.K.i newLongList() {
            com.google.protobuf.T r0 = new com.google.protobuf.T
            r0.<init>()
            return r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseDelimitedWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, java.io.InputStream r1) throws java.io.IOException {
            java.lang.Object r0 = r0.parseDelimitedFrom(r1)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseDelimitedWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            java.lang.Object r0 = r0.parseDelimitedFrom(r1, r2)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            java.lang.Object r0 = r0.parseFrom(r1)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            java.lang.Object r0 = r0.parseFrom(r1, r2)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, java.io.InputStream r1) throws java.io.IOException {
            java.lang.Object r0 = r0.parseFrom(r1)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <M extends com.google.protobuf.InterfaceC4883d0> M parseWithIOException(com.google.protobuf.InterfaceC4912s0<M> r0, java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            java.lang.Object r0 = r0.parseFrom(r1, r2)     // Catch: com.google.protobuf.L -> L7
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0     // Catch: com.google.protobuf.L -> L7
            return r0
        L7:
            r0 = move-exception
            java.io.IOException r0 = r0.i()
            throw r0
    }

    public static <V> void serializeBooleanMapTo(com.google.protobuf.AbstractC4896k r0, com.google.protobuf.X<java.lang.Boolean, V> r1, com.google.protobuf.V<java.lang.Boolean, V> r2, int r3) throws java.io.IOException {
            java.util.Map r1 = r1.e()
            r0.getClass()
            serializeMapTo(r0, r1, r2, r3)
            return
    }

    public static <V> void serializeIntegerMapTo(com.google.protobuf.AbstractC4896k r0, com.google.protobuf.X<java.lang.Integer, V> r1, com.google.protobuf.V<java.lang.Integer, V> r2, int r3) throws java.io.IOException {
            java.util.Map r1 = r1.e()
            r0.getClass()
            serializeMapTo(r0, r1, r2, r3)
            return
    }

    public static <V> void serializeLongMapTo(com.google.protobuf.AbstractC4896k r0, com.google.protobuf.X<java.lang.Long, V> r1, com.google.protobuf.V<java.lang.Long, V> r2, int r3) throws java.io.IOException {
            java.util.Map r1 = r1.e()
            r0.getClass()
            serializeMapTo(r0, r1, r2, r3)
            return
    }

    private static <K, V> void serializeMapTo(com.google.protobuf.AbstractC4896k r0, java.util.Map<K, V> r1, com.google.protobuf.V<K, V> r2, int r3) throws java.io.IOException {
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto Lf
            return
        Lf:
            java.lang.Object r0 = r0.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            r2.getClass()
            r0 = 0
            throw r0
    }

    public static <V> void serializeStringMapTo(com.google.protobuf.AbstractC4896k r0, com.google.protobuf.X<java.lang.String, V> r1, com.google.protobuf.V<java.lang.String, V> r2, int r3) throws java.io.IOException {
            java.util.Map r1 = r1.e()
            r0.getClass()
            serializeMapTo(r0, r1, r2, r3)
            return
    }

    public static void setAlwaysUseFieldBuildersForTesting(boolean r0) {
            com.google.protobuf.I.alwaysUseFieldBuilders = r0
            return
    }

    public static void writeString(com.google.protobuf.AbstractC4896k r1, int r2, java.lang.Object r3) throws java.io.IOException {
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto La
            java.lang.String r3 = (java.lang.String) r3
            r1.O(r2, r3)
            return
        La:
            com.google.protobuf.h r3 = (com.google.protobuf.AbstractC4890h) r3
            r1.z(r2, r3)
            return
    }

    public static void writeStringNoTag(com.google.protobuf.AbstractC4896k r1, java.lang.Object r2) throws java.io.IOException {
            boolean r0 = r2 instanceof java.lang.String
            if (r0 == 0) goto La
            java.lang.String r2 = (java.lang.String) r2
            r1.P(r2)
            return
        La:
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            r1.A(r2)
            return
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
            r1 = this;
            r0 = 0
            java.util.Map r1 = r1.getAllFieldsMutable(r0)
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            return r1
    }

    public java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFieldsRaw() {
            r1 = this;
            r0 = 1
            java.util.Map r1 = r1.getAllFieldsMutable(r0)
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.google.protobuf.C4908q.b getDescriptorForType() {
            r0 = this;
            com.google.protobuf.I$f r0 = r0.internalGetFieldAccessorTable()
            com.google.protobuf.q$b r0 = r0.f55708a
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public java.lang.Object getField(com.google.protobuf.C4908q.g r2) {
            r1 = this;
            com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
            java.lang.Object r1 = r2.k(r1)
            return r1
    }

    public java.lang.Object getFieldRaw(com.google.protobuf.C4908q.g r2) {
            r1 = this;
            com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
            java.lang.Object r1 = r2.b(r1)
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r3) {
            r2 = this;
            com.google.protobuf.I$f r0 = r2.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$c r3 = com.google.protobuf.I.f.a(r0, r3)
            com.google.protobuf.q$g r0 = r3.f55719e
            if (r0 == 0) goto L13
            boolean r2 = r2.hasField(r0)
            if (r2 == 0) goto L2b
            return r0
        L13:
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.reflect.Method r1 = r3.f55716b
            java.lang.Object r2 = access$1100(r1, r2, r0)
            com.google.protobuf.K$c r2 = (com.google.protobuf.K.c) r2
            int r2 = r2.getNumber()
            if (r2 <= 0) goto L2b
            com.google.protobuf.q$b r3 = r3.f55715a
            com.google.protobuf.q$g r2 = r3.q(r2)
            return r2
        L2b:
            r2 = 0
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<? extends com.google.protobuf.I> getParserForType() {
            r1 = this;
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "This is supposed to be overridden by subclasses."
            r1.<init>(r0)
            throw r1
    }

    public java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r2, int r3) {
            r1 = this;
            com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
            java.lang.Object r1 = r2.e(r3, r1)
            return r1
    }

    public int getRepeatedFieldCount(com.google.protobuf.C4908q.g r2) {
            r1 = this;
            com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
            int r1 = r2.f(r1)
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r2 = this;
            int r0 = r2.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            java.util.Map r0 = r2.getAllFieldsRaw()
            int r0 = com.google.protobuf.C4897k0.c(r2, r0)
            r2.memoizedSize = r0
            return r0
    }

    public com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public boolean hasField(com.google.protobuf.C4908q.g r2) {
            r1 = this;
            com.google.protobuf.I$f r0 = r1.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$a r2 = com.google.protobuf.I.f.b(r0, r2)
            boolean r1 = r2.l(r1)
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean hasOneof(com.google.protobuf.C4908q.k r3) {
            r2 = this;
            com.google.protobuf.I$f r0 = r2.internalGetFieldAccessorTable()
            com.google.protobuf.I$f$c r3 = com.google.protobuf.I.f.a(r0, r3)
            com.google.protobuf.q$g r0 = r3.f55719e
            if (r0 == 0) goto L11
            boolean r2 = r2.hasField(r0)
            return r2
        L11:
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.reflect.Method r3 = r3.f55716b
            java.lang.Object r2 = access$1100(r3, r2, r1)
            com.google.protobuf.K$c r2 = (com.google.protobuf.K.c) r2
            int r2 = r2.getNumber()
            if (r2 != 0) goto L23
            return r0
        L23:
            r2 = 1
            return r2
    }

    public abstract com.google.protobuf.I.f internalGetFieldAccessorTable();

    public com.google.protobuf.X internalGetMapField(int r2) {
            r1 = this;
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            java.lang.String r0 = "No map fields found in "
            java.lang.String r1 = r0.concat(r1)
            r2.<init>(r1)
            throw r2
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
            r5 = this;
            com.google.protobuf.q$b r0 = r5.getDescriptorForType()
            java.util.List r0 = r0.s()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L66
            java.lang.Object r1 = r0.next()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            boolean r2 = r1.v()
            r3 = 0
            if (r2 == 0) goto L26
            boolean r2 = r5.hasField(r1)
            if (r2 != 0) goto L26
            return r3
        L26:
            com.google.protobuf.q$g$c r2 = r1.f56424g
            com.google.protobuf.q$g$b r2 = r2.e()
            com.google.protobuf.q$g$b r4 = com.google.protobuf.C4908q.g.b.MESSAGE
            if (r2 != r4) goto Lc
            boolean r2 = r1.i()
            if (r2 == 0) goto L53
            java.lang.Object r1 = r5.getField(r1)
            java.util.List r1 = (java.util.List) r1
            java.util.Iterator r1 = r1.iterator()
        L40:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc
            java.lang.Object r2 = r1.next()
            com.google.protobuf.d0 r2 = (com.google.protobuf.InterfaceC4883d0) r2
            boolean r2 = r2.isInitialized()
            if (r2 != 0) goto L40
            return r3
        L53:
            boolean r2 = r5.hasField(r1)
            if (r2 == 0) goto Lc
            java.lang.Object r1 = r5.getField(r1)
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            boolean r1 = r1.isInitialized()
            if (r1 != 0) goto Lc
            return r3
        L66:
            r5 = 1
            return r5
    }

    public void makeExtensionsImmutable() {
            r0 = this;
            return
    }

    @java.lang.Deprecated
    public void mergeFromAndMakeImmutableInternal(com.google.protobuf.AbstractC4892i r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
            r2 = this;
            com.google.protobuf.v0 r0 = com.google.protobuf.v0.f56475c
            r0.getClass()
            java.lang.Class r1 = r2.getClass()
            com.google.protobuf.A0 r0 = r0.a(r1)
            com.google.protobuf.j r1 = r3.f55866d     // Catch: java.io.IOException -> L1e com.google.protobuf.L -> L20
            if (r1 == 0) goto L12
            goto L17
        L12:
            com.google.protobuf.j r1 = new com.google.protobuf.j     // Catch: java.io.IOException -> L1e com.google.protobuf.L -> L20
            r1.<init>(r3)     // Catch: java.io.IOException -> L1e com.google.protobuf.L -> L20
        L17:
            r0.g(r2, r1, r4)     // Catch: java.io.IOException -> L1e com.google.protobuf.L -> L20
            r0.b(r2)
            return
        L1e:
            r3 = move-exception
            goto L22
        L20:
            r3 = move-exception
            goto L2a
        L22:
            com.google.protobuf.L r4 = new com.google.protobuf.L
            r4.<init>(r3)
            r4.f55777a = r2
            throw r4
        L2a:
            r3.f55777a = r2
            throw r3
    }

    public abstract com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1);

    @Override // com.google.protobuf.AbstractC4876a
    public com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.AbstractC4876a.b r2) {
            r1 = this;
            com.google.protobuf.I$a r0 = new com.google.protobuf.I$a
            r0.<init>(r2)
            com.google.protobuf.d0$a r1 = r1.newBuilderForType(r0)
            return r1
    }

    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "This method must be overridden by the subclass."
            r0.<init>(r1)
            throw r0
    }

    public boolean parseUnknownField(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.M0.a r2, com.google.protobuf.C4919x r3, int r4) throws java.io.IOException {
            r0 = this;
            r1.getClass()
            boolean r0 = r2.e(r4, r1)
            return r0
    }

    public boolean parseUnknownFieldProto3(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.M0.a r2, com.google.protobuf.C4919x r3, int r4) throws java.io.IOException {
            r0 = this;
            boolean r0 = r0.parseUnknownField(r1, r2, r3, r4)
            return r0
    }

    public java.lang.Object writeReplace() throws java.io.ObjectStreamException {
            r1 = this;
            com.google.protobuf.H$e r0 = new com.google.protobuf.H$e
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r2) throws java.io.IOException {
            r1 = this;
            java.util.Map r0 = r1.getAllFieldsRaw()
            com.google.protobuf.C4897k0.f(r1, r0, r2)
            return
    }
}
