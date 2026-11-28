package com.google.protobuf;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V<K, V> extends AbstractC4876a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f55826a = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends AbstractC4876a.AbstractC0645a<a<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f55827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f55828b;

        public a(boolean z10, boolean z11) {
            this.f55827a = z10;
            this.f55828b = z11;
        }

        public final V<K, V> a() {
            return new V<>();
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a addRepeatedField(C4908q.g gVar, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final a<K, V> mo29clone() {
            return new a<>(this.f55827a, this.f55828b);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0 build() {
            a();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0 buildPartial() {
            return new V();
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a clearField(C4908q.g gVar) {
            C4908q.b bVar = gVar.f56425h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final Map<C4908q.g, Object> getAllFields() {
            new TreeMap();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4883d0 getDefaultInstanceForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C4908q.b getDescriptorForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final Object getField(C4908q.g gVar) {
            C4908q.b bVar = gVar.f56425h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return M0.f55778b;
        }

        @Override // com.google.protobuf.InterfaceC4895j0
        public final boolean hasField(C4908q.g gVar) {
            C4908q.b bVar = gVar.f56425h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a newBuilderForField(C4908q.g gVar) {
            C4908q.b bVar = gVar.f56425h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a setField(C4908q.g gVar, Object obj) {
            C4908q.b bVar = gVar.f56425h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4889g0 build() {
            a();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4889g0 buildPartial() {
            return new V();
        }

        @Override // com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4883d0.a setUnknownFields(M0 m10) {
            return this;
        }
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final Map<C4908q.g, Object> getAllFields() {
        new TreeMap();
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC4883d0 getDefaultInstanceForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C4908q.b getDescriptorForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final Object getField(C4908q.g gVar) {
        C4908q.b bVar = gVar.f56425h;
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final InterfaceC4912s0<V<K, V>> getParserForType() {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
        if (this.f55826a != -1) {
            return this.f55826a;
        }
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return M0.f55778b;
    }

    @Override // com.google.protobuf.InterfaceC4895j0
    public final boolean hasField(C4908q.g gVar) {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4883d0.a newBuilderForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4883d0.a toBuilder() {
        return new a(true, true);
    }

    @Override // com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC4889g0 getDefaultInstanceForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a newBuilderForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public final InterfaceC4889g0.a toBuilder() {
        return new a(true, true);
    }
}
