package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4876a extends com.google.protobuf.AbstractC4878b implements com.google.protobuf.InterfaceC4883d0 {
    protected int memoizedSize;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0645a<BuilderType extends com.google.protobuf.AbstractC4876a.AbstractC0645a<BuilderType>> extends com.google.protobuf.AbstractC4878b.a implements com.google.protobuf.InterfaceC4883d0.a {
        public AbstractC0645a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static com.google.protobuf.K0 newUninitializedMessageException(com.google.protobuf.InterfaceC4883d0 r5) {
                com.google.protobuf.K0 r0 = new com.google.protobuf.K0
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                java.lang.String r2 = ""
                com.google.protobuf.C4897k0.b(r5, r2, r1)
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r2 = "Message missing required fields: "
                r5.<init>(r2)
                java.util.Iterator r1 = r1.iterator()
                r2 = 1
            L18:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L31
                java.lang.Object r3 = r1.next()
                java.lang.String r3 = (java.lang.String) r3
                if (r2 == 0) goto L28
                r2 = 0
                goto L2d
            L28:
                java.lang.String r4 = ", "
                r5.append(r4)
            L2d:
                r5.append(r3)
                goto L18
            L31:
                java.lang.String r5 = r5.toString()
                r0.<init>(r5)
                return r0
        }

        public BuilderType clear() {
                r2 = this;
                java.util.Map r0 = r2.getAllFields()
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            Lc:
                boolean r1 = r0.hasNext()
                if (r1 == 0) goto L22
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r1 = r1.getKey()
                com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
                r2.clearField(r1)
                goto Lc
            L22:
                return r2
        }

        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clear()
                return r0
        }

        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clear()
                return r0
        }

        public BuilderType clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "clearOneof() is not implemented."
                r0.<init>(r1)
                throw r0
        }

        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType clone() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "clone() should be implemented in subclasses."
                r1.<init>(r0)
                throw r1
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.clone()
                return r0
        }

        public void dispose() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Should be overridden by subclasses."
                r1.<init>(r0)
                throw r1
        }

        public java.util.List<java.lang.String> findInitializationErrors() {
                r2 = this;
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.lang.String r1 = ""
                com.google.protobuf.C4897k0.b(r2, r1, r0)
                return r0
        }

        public com.google.protobuf.InterfaceC4883d0.a getFieldBuilder(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "getFieldBuilder() called on an unsupported message type."
                r0.<init>(r1)
                throw r0
        }

        public java.lang.String getInitializationErrorString() {
                r0 = this;
                java.util.List r0 = r0.findInitializationErrors()
                java.lang.String r0 = com.google.protobuf.C4897k0.a(r0)
                return r0
        }

        public com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "getOneofFieldDescriptor() is not implemented."
                r0.<init>(r1)
                throw r0
        }

        public com.google.protobuf.InterfaceC4883d0.a getRepeatedFieldBuilder(com.google.protobuf.C4908q.g r1, int r2) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "getRepeatedFieldBuilder() called on an unsupported message type."
                r0.<init>(r1)
                throw r0
        }

        public com.google.protobuf.M0.a getUnknownFieldSetBuilder() {
                r1 = this;
                com.google.protobuf.M0 r1 = r1.getUnknownFields()
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r0 = new com.google.protobuf.M0$a
                r0.<init>()
                r0.g(r1)
                return r0
        }

        public boolean hasOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
                java.lang.String r1 = "hasOneof() is not implemented."
                r0.<init>(r1)
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType internalMergeFrom(com.google.protobuf.AbstractC4878b r1) {
                r0 = this;
                com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a internalMergeFrom(com.google.protobuf.AbstractC4878b r1) {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.internalMergeFrom(r1)
                return r0
        }

        public void markClean() {
                r1 = this;
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "Should be overridden by subclasses."
                r1.<init>(r0)
                throw r1
        }

        public BuilderType mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                java.util.Map r0 = r2.getAllFields()
                com.google.protobuf.a$a r1 = r1.mergeFrom(r2, r0)
                return r1
        }

        public BuilderType mergeFrom(com.google.protobuf.InterfaceC4883d0 r5, java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> r6) {
                r4 = this;
                com.google.protobuf.q$b r0 = r5.getDescriptorForType()
                com.google.protobuf.q$b r1 = r4.getDescriptorForType()
                if (r0 != r1) goto L8a
                java.util.Set r6 = r6.entrySet()
                java.util.Iterator r6 = r6.iterator()
            L12:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L82
                java.lang.Object r0 = r6.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
                boolean r2 = r1.i()
                if (r2 == 0) goto L42
                java.lang.Object r0 = r0.getValue()
                java.util.List r0 = (java.util.List) r0
                java.util.Iterator r0 = r0.iterator()
            L34:
                boolean r2 = r0.hasNext()
                if (r2 == 0) goto L12
                java.lang.Object r2 = r0.next()
                r4.addRepeatedField(r1, r2)
                goto L34
            L42:
                com.google.protobuf.q$g$c r2 = r1.f56424g
                com.google.protobuf.q$g$b r2 = r2.e()
                com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.MESSAGE
                if (r2 != r3) goto L7a
                java.lang.Object r2 = r4.getField(r1)
                com.google.protobuf.d0 r2 = (com.google.protobuf.InterfaceC4883d0) r2
                com.google.protobuf.d0 r3 = r2.getDefaultInstanceForType()
                if (r2 != r3) goto L60
                java.lang.Object r0 = r0.getValue()
                r4.setField(r1, r0)
                goto L12
            L60:
                com.google.protobuf.d0$a r3 = r2.newBuilderForType()
                com.google.protobuf.d0$a r2 = r3.mergeFrom(r2)
                java.lang.Object r0 = r0.getValue()
                com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0
                com.google.protobuf.d0$a r0 = r2.mergeFrom(r0)
                com.google.protobuf.d0 r0 = r0.build()
                r4.setField(r1, r0)
                goto L12
            L7a:
                java.lang.Object r0 = r0.getValue()
                r4.setField(r1, r0)
                goto L12
            L82:
                com.google.protobuf.M0 r5 = r5.getUnknownFields()
                r4.mergeUnknownFields(r5)
                return r4
            L8a:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r5 = "mergeFrom(Message) can only merge messages of the same type."
                r4.<init>(r5)
                throw r4
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4883d0.a
        public BuilderType mergeFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1, r2)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(com.google.protobuf.AbstractC4892i r2) throws java.io.IOException {
                r1 = this;
                com.google.protobuf.v r0 = com.google.protobuf.C4917v.f56468h
                com.google.protobuf.a$a r1 = r1.mergeFrom(r2, r0)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(com.google.protobuf.AbstractC4892i r7, com.google.protobuf.C4919x r8) throws java.io.IOException {
                r6 = this;
                r7.getClass()
                com.google.protobuf.M0$a r1 = r6.getUnknownFieldSetBuilder()
                com.google.protobuf.k0$b r4 = new com.google.protobuf.k0$b
                r4.<init>(r6)
                com.google.protobuf.q$b r3 = r6.getDescriptorForType()
            L10:
                int r5 = r7.F()
                if (r5 != 0) goto L17
                goto L1f
            L17:
                r0 = r7
                r2 = r8
                boolean r7 = com.google.protobuf.C4897k0.d(r0, r1, r2, r3, r4, r5)
                if (r7 != 0) goto L25
            L1f:
                if (r1 == 0) goto L24
                r6.setUnknownFieldSetBuilder(r1)
            L24:
                return r6
            L25:
                r7 = r0
                r8 = r2
                goto L10
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1, r2)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public BuilderType mergeFrom(byte[] r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1, r2, r3)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1, r2, r3, r4)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public BuilderType mergeFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.b$a r0 = super.mergeFrom(r1, r2)
                com.google.protobuf.a$a r0 = (com.google.protobuf.AbstractC4876a.AbstractC0645a) r0
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(byte[] r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3, r4)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo544mergeFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo545mergeFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo546mergeFrom(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo547mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(byte[] r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo541mergeFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo542mergeFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3, r4)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo548mergeFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo544mergeFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo545mergeFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo546mergeFrom(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo547mergeFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(byte[] r1) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo541mergeFrom(byte[] r1, int r2, int r3) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo542mergeFrom(byte[] r1, int r2, int r3, com.google.protobuf.C4919x r4) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2, r3, r4)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo548mergeFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public BuilderType mergeUnknownFields(com.google.protobuf.M0 r3) {
                r2 = this;
                com.google.protobuf.M0 r0 = r2.getUnknownFields()
                com.google.protobuf.M0 r1 = com.google.protobuf.M0.f55778b
                com.google.protobuf.M0$a r1 = new com.google.protobuf.M0$a
                r1.<init>()
                r1.g(r0)
                r1.g(r3)
                com.google.protobuf.M0 r3 = r1.a()
                r2.setUnknownFields(r3)
                return r2
        }

        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.a$a r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public void setUnknownFieldSetBuilder(com.google.protobuf.M0.a r1) {
                r0 = this;
                com.google.protobuf.M0 r1 = r1.a()
                r0.setUnknownFields(r1)
                return
        }

        public java.lang.String toString() {
                r1 = this;
                java.util.logging.Logger r0 = com.google.protobuf.G0.f55686a
                com.google.protobuf.G0$c r0 = com.google.protobuf.G0.c.f55689b
                java.lang.String r1 = r0.c(r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    public AbstractC4876a() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.memoizedSize = r0
            return
    }

    private static boolean compareBytes(java.lang.Object r1, java.lang.Object r2) {
            boolean r0 = r1 instanceof byte[]
            if (r0 == 0) goto L11
            boolean r0 = r2 instanceof byte[]
            if (r0 == 0) goto L11
            byte[] r1 = (byte[]) r1
            byte[] r2 = (byte[]) r2
            boolean r1 = java.util.Arrays.equals(r1, r2)
            return r1
        L11:
            com.google.protobuf.h r1 = toByteString(r1)
            com.google.protobuf.h r2 = toByteString(r2)
            boolean r1 = r1.equals(r2)
            return r1
    }

    public static boolean compareFields(java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> r7, java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> r8) {
            int r0 = r7.size()
            int r1 = r8.size()
            r2 = 0
            if (r0 == r1) goto Lc
            return r2
        Lc:
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L7e
            java.lang.Object r1 = r0.next()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            boolean r3 = r8.containsKey(r1)
            if (r3 != 0) goto L27
            return r2
        L27:
            java.lang.Object r3 = r7.get(r1)
            java.lang.Object r4 = r8.get(r1)
            com.google.protobuf.q$g$c r5 = r1.f56424g
            com.google.protobuf.q$g$c r6 = com.google.protobuf.C4908q.g.c.BYTES
            if (r5 != r6) goto L6a
            boolean r1 = r1.i()
            if (r1 == 0) goto L63
            java.util.List r3 = (java.util.List) r3
            java.util.List r4 = (java.util.List) r4
            int r1 = r3.size()
            int r5 = r4.size()
            if (r1 == r5) goto L4a
            return r2
        L4a:
            r1 = r2
        L4b:
            int r5 = r3.size()
            if (r1 >= r5) goto L14
            java.lang.Object r5 = r3.get(r1)
            java.lang.Object r6 = r4.get(r1)
            boolean r5 = compareBytes(r5, r6)
            if (r5 != 0) goto L60
            return r2
        L60:
            int r1 = r1 + 1
            goto L4b
        L63:
            boolean r1 = compareBytes(r3, r4)
            if (r1 != 0) goto L14
            return r2
        L6a:
            boolean r1 = r1.s()
            if (r1 == 0) goto L77
            boolean r1 = compareMapField(r3, r4)
            if (r1 != 0) goto L14
            return r2
        L77:
            boolean r1 = r3.equals(r4)
            if (r1 != 0) goto L14
            return r2
        L7e:
            r7 = 1
            return r7
    }

    private static boolean compareMapField(java.lang.Object r0, java.lang.Object r1) {
            java.util.List r0 = (java.util.List) r0
            java.util.Map r0 = convertMapEntryListToMap(r0)
            java.util.List r1 = (java.util.List) r1
            java.util.Map r1 = convertMapEntryListToMap(r1)
            boolean r0 = com.google.protobuf.Y.h(r0, r1)
            return r0
    }

    private static java.util.Map convertMapEntryListToMap(java.util.List r6) {
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L9
            java.util.Map r6 = java.util.Collections.EMPTY_MAP
            return r6
        L9:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
            java.lang.Object r1 = r6.next()
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            com.google.protobuf.q$b r2 = r1.getDescriptorForType()
            java.lang.String r3 = "key"
            com.google.protobuf.q$g r3 = r2.p(r3)
            java.lang.String r4 = "value"
            com.google.protobuf.q$g r2 = r2.p(r4)
            java.lang.Object r4 = r1.getField(r2)
            boolean r5 = r4 instanceof com.google.protobuf.C4908q.f
            if (r5 == 0) goto L3a
            com.google.protobuf.q$f r4 = (com.google.protobuf.C4908q.f) r4
            com.google.protobuf.p$d r4 = r4.f56414b
            int r4 = r4.f56090c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L3a:
            java.lang.Object r1 = r1.getField(r3)
            r0.put(r1, r4)
        L41:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L67
            java.lang.Object r1 = r6.next()
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            java.lang.Object r4 = r1.getField(r2)
            boolean r5 = r4 instanceof com.google.protobuf.C4908q.f
            if (r5 == 0) goto L5f
            com.google.protobuf.q$f r4 = (com.google.protobuf.C4908q.f) r4
            com.google.protobuf.p$d r4 = r4.f56414b
            int r4 = r4.f56090c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L5f:
            java.lang.Object r1 = r1.getField(r3)
            r0.put(r1, r4)
            goto L41
        L67:
            return r0
    }

    @java.lang.Deprecated
    public static int hashBoolean(boolean r0) {
            if (r0 == 0) goto L5
            r0 = 1231(0x4cf, float:1.725E-42)
            return r0
        L5:
            r0 = 1237(0x4d5, float:1.733E-42)
            return r0
    }

    @java.lang.Deprecated
    public static int hashEnum(com.google.protobuf.K.c r0) {
            int r0 = r0.getNumber()
            return r0
    }

    @java.lang.Deprecated
    public static int hashEnumList(java.util.List<? extends com.google.protobuf.K.c> r2) {
            java.util.Iterator r2 = r2.iterator()
            r0 = 1
        L5:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r2.next()
            com.google.protobuf.K$c r1 = (com.google.protobuf.K.c) r1
            int r0 = r0 * 31
            int r1 = hashEnum(r1)
            int r0 = r0 + r1
            goto L5
        L19:
            return r0
    }

    public static int hashFields(int r4, java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> r5) {
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L8:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            java.lang.Object r0 = r0.getValue()
            int r4 = r4 * 37
            com.google.protobuf.p$g r2 = r1.f56419b
            int r2 = r2.f56119c
            int r4 = r4 + r2
            boolean r2 = r1.s()
            if (r2 == 0) goto L33
            int r4 = r4 * 53
            int r0 = hashMapField(r0)
            int r4 = r4 + r0
            goto L8
        L33:
            com.google.protobuf.q$g$c r2 = r1.f56424g
            com.google.protobuf.q$g$c r3 = com.google.protobuf.C4908q.g.c.ENUM
            if (r2 == r3) goto L42
            int r4 = r4 * 53
            int r0 = r0.hashCode()
        L3f:
            int r0 = r0 + r4
            r4 = r0
            goto L8
        L42:
            boolean r1 = r1.i()
            if (r1 == 0) goto L67
            java.util.List r0 = (java.util.List) r0
            int r4 = r4 * 53
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L51:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r0.next()
            com.google.protobuf.K$c r2 = (com.google.protobuf.K.c) r2
            int r1 = r1 * 31
            int r2 = r2.getNumber()
            int r1 = r1 + r2
            goto L51
        L65:
            int r4 = r4 + r1
            goto L8
        L67:
            int r4 = r4 * 53
            com.google.protobuf.K$c r0 = (com.google.protobuf.K.c) r0
            int r0 = r0.getNumber()
            goto L3f
        L70:
            return r4
    }

    @java.lang.Deprecated
    public static int hashLong(long r2) {
            r0 = 32
            long r0 = r2 >>> r0
            long r2 = r2 ^ r0
            int r2 = (int) r2
            return r2
    }

    private static int hashMapField(java.lang.Object r0) {
            java.util.List r0 = (java.util.List) r0
            java.util.Map r0 = convertMapEntryListToMap(r0)
            int r0 = com.google.protobuf.Y.a(r0)
            return r0
    }

    private static com.google.protobuf.AbstractC4890h toByteString(java.lang.Object r2) {
            boolean r0 = r2 instanceof byte[]
            if (r0 == 0) goto Lf
            byte[] r2 = (byte[]) r2
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
            int r0 = r2.length
            r1 = 0
            com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f(r2, r1, r0)
            return r2
        Lf:
            com.google.protobuf.h r2 = (com.google.protobuf.AbstractC4890h) r2
            return r2
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.google.protobuf.InterfaceC4883d0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.protobuf.d0 r5 = (com.google.protobuf.InterfaceC4883d0) r5
            com.google.protobuf.q$b r1 = r4.getDescriptorForType()
            com.google.protobuf.q$b r3 = r5.getDescriptorForType()
            if (r1 == r3) goto L17
            return r2
        L17:
            java.util.Map r1 = r4.getAllFields()
            java.util.Map r3 = r5.getAllFields()
            boolean r1 = compareFields(r1, r3)
            if (r1 == 0) goto L34
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L34
            return r0
        L34:
            return r2
    }

    public java.util.List<java.lang.String> findInitializationErrors() {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r1 = ""
            com.google.protobuf.C4897k0.b(r2, r1, r0)
            return r0
    }

    public java.lang.String getInitializationErrorString() {
            r0 = this;
            java.util.List r0 = r0.findInitializationErrors()
            java.lang.String r0 = com.google.protobuf.C4897k0.a(r0)
            return r0
    }

    @Override // com.google.protobuf.AbstractC4878b
    public int getMemoizedSerializedSize() {
            r0 = this;
            int r0 = r0.memoizedSize
            return r0
    }

    public com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "getOneofFieldDescriptor() is not implemented."
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r2 = this;
            int r0 = r2.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            java.util.Map r0 = r2.getAllFields()
            int r0 = com.google.protobuf.C4897k0.c(r2, r0)
            r2.memoizedSize = r0
            return r0
    }

    public boolean hasOneof(com.google.protobuf.C4908q.k r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "hasOneof() is not implemented."
            r0.<init>(r1)
            throw r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.memoizedHashCode
            if (r0 != 0) goto L24
            com.google.protobuf.q$b r0 = r2.getDescriptorForType()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            java.util.Map r1 = r2.getAllFields()
            int r0 = hashFields(r0, r1)
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r2.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r2.memoizedHashCode = r1
            return r1
        L24:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public boolean isInitialized() {
            r4 = this;
            com.google.protobuf.q$b r0 = r4.getDescriptorForType()
            java.util.List r0 = r0.s()
            java.util.Iterator r0 = r0.iterator()
        Lc:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r0.next()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            boolean r2 = r1.v()
            if (r2 == 0) goto Lc
            boolean r1 = r4.hasField(r1)
            if (r1 != 0) goto Lc
            goto L7c
        L25:
            java.util.Map r4 = r4.getAllFields()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.google.protobuf.q$g r1 = (com.google.protobuf.C4908q.g) r1
            com.google.protobuf.q$g$c r2 = r1.f56424g
            com.google.protobuf.q$g$b r2 = r2.e()
            com.google.protobuf.q$g$b r3 = com.google.protobuf.C4908q.g.b.MESSAGE
            if (r2 != r3) goto L31
            boolean r1 = r1.i()
            if (r1 == 0) goto L70
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
        L5d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r0.next()
            com.google.protobuf.d0 r1 = (com.google.protobuf.InterfaceC4883d0) r1
            boolean r1 = r1.isInitialized()
            if (r1 != 0) goto L5d
            goto L7c
        L70:
            java.lang.Object r0 = r0.getValue()
            com.google.protobuf.d0 r0 = (com.google.protobuf.InterfaceC4883d0) r0
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L31
        L7c:
            r4 = 0
            return r4
        L7e:
            r4 = 1
            return r4
    }

    public com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.AbstractC4876a.b r1) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Nested builder is not supported for this type."
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.protobuf.AbstractC4878b
    public com.google.protobuf.K0 newUninitializedMessageException() {
            r0 = this;
            com.google.protobuf.K0 r0 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r0)
            return r0
    }

    @Override // com.google.protobuf.AbstractC4878b
    public void setMemoizedSerializedSize(int r1) {
            r0 = this;
            r0.memoizedSize = r1
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            java.util.logging.Logger r0 = com.google.protobuf.G0.f55686a
            com.google.protobuf.G0$c r0 = com.google.protobuf.G0.c.f55689b
            java.lang.String r1 = r0.c(r1)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r2) throws java.io.IOException {
            r1 = this;
            java.util.Map r0 = r1.getAllFields()
            com.google.protobuf.C4897k0.f(r1, r0, r2)
            return
    }
}
