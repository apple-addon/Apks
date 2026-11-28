package com.google.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V<K, V> extends com.google.protobuf.AbstractC4876a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f55826a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends com.google.protobuf.AbstractC4876a.AbstractC0645a<com.google.protobuf.V.a<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f55827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55828b;

        public a(boolean r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.f55827a = r1
                r0.f55828b = r2
                return
        }

        public final com.google.protobuf.V<K, V> a() {
                r0 = this;
                com.google.protobuf.V r0 = new com.google.protobuf.V
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.String r1 = "There is no repeated field in a map entry message."
                r0.<init>(r1)
                throw r0
        }

        public final com.google.protobuf.V.a<K, V> b() {
                r2 = this;
                com.google.protobuf.V$a r0 = new com.google.protobuf.V$a
                boolean r1 = r2.f55827a
                boolean r2 = r2.f55828b
                r0.<init>(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                r0.a()
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                r0.a()
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.google.protobuf.V r0 = new com.google.protobuf.V
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.google.protobuf.V r0 = new com.google.protobuf.V
                r0.<init>()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r0 = r1.f56425h
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.google.protobuf.V$a r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public final /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.google.protobuf.V$a r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.google.protobuf.V$a r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.google.protobuf.V$a r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.google.protobuf.V$a r0 = r0.b()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
                r0 = this;
                java.util.TreeMap r0 = new java.util.TreeMap
                r0.<init>()
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final java.lang.Object getField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r0 = r1.f56425h
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final com.google.protobuf.M0 getUnknownFields() {
                r0 = this;
                com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r0 = r1.f56425h
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a newBuilderForField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.q$b r0 = r1.f56425h
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.q$b r0 = r1.f56425h
                r0 = 0
                throw r0
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                return r0
        }
    }

    public V() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f55826a = r0
            return
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final java.util.Map<com.google.protobuf.C4908q.g, java.lang.Object> getAllFields() {
            r0 = this;
            java.util.TreeMap r0 = new java.util.TreeMap
            r0.<init>()
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.C4908q.b getDescriptorForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final java.lang.Object getField(com.google.protobuf.C4908q.g r1) {
            r0 = this;
            com.google.protobuf.q$b r0 = r1.f56425h
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final com.google.protobuf.InterfaceC4912s0<com.google.protobuf.V<K, V>> getParserForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
            r2 = this;
            int r0 = r2.f55826a
            r1 = -1
            if (r0 == r1) goto L8
            int r2 = r2.f55826a
            return r2
        L8:
            r2 = 0
            throw r2
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = com.google.protobuf.M0.f55778b
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final boolean hasField(com.google.protobuf.C4908q.g r1) {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r1 = this;
            com.google.protobuf.V$a r1 = new com.google.protobuf.V$a
            r0 = 1
            r1.<init>(r0, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r1 = this;
            com.google.protobuf.V$a r1 = new com.google.protobuf.V$a
            r0 = 1
            r1.<init>(r0, r0)
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final void writeTo(com.google.protobuf.AbstractC4896k r1) throws java.io.IOException {
            r0 = this;
            r0 = 0
            throw r0
    }
}
