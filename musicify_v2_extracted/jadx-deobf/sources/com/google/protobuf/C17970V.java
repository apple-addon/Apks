package com.google.protobuf;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.protobuf.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17970V<K, V> extends AbstractC17975a {

    /* JADX INFO: renamed from: a */
    public volatile int f57304a = -1;

    /* JADX INFO: renamed from: com.google.protobuf.V$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends AbstractC17975a.a<a<K, V>> {

        /* JADX INFO: renamed from: a */
        public final boolean f57305a;

        /* JADX INFO: renamed from: b */
        public final boolean f57306b;

        public a(boolean z10, boolean z11) {
            this.f57305a = z10;
            this.f57306b = z11;
        }

        /* JADX INFO: renamed from: a */
        public final C17970V<K, V> m23407a() {
            return new C17970V<>();
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a addRepeatedField(C18007q.g gVar, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final a<K, V> mo32334clone() {
            return new a<>(this.f57305a, this.f57306b);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0 build() {
            m23407a();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0 buildPartial() {
            return new C17970V();
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a clearField(C18007q.g gVar) {
            C18007q.b bVar = gVar.f57921h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final Map<C18007q.g, Object> getAllFields() {
            new TreeMap();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC17982d0 getDefaultInstanceForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C18007q.b getDescriptorForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final Object getField(C18007q.g gVar) {
            C18007q.b bVar = gVar.f57921h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
            return C17954M0.f57256b;
        }

        @Override // com.google.protobuf.InterfaceC17994j0
        public final boolean hasField(C18007q.g gVar) {
            C18007q.b bVar = gVar.f57921h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a newBuilderForField(C18007q.g gVar) {
            C18007q.b bVar = gVar.f57921h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a setField(C18007q.g gVar, Object obj) {
            C18007q.b bVar = gVar.f57921h;
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC17988g0 getDefaultInstanceForType() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17988g0 build() {
            m23407a();
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17988g0 buildPartial() {
            return new C17970V();
        }

        @Override // com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17982d0.a setUnknownFields(C17954M0 c17954m0) {
            return this;
        }
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final Map<C18007q.g, Object> getAllFields() {
        new TreeMap();
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC17982d0 getDefaultInstanceForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C18007q.b getDescriptorForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final Object getField(C18007q.g gVar) {
        C18007q.b bVar = gVar.f57921h;
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final InterfaceC18012s0<C17970V<K, V>> getParserForType() {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public final int getSerializedSize() {
        if (this.f57304a != -1) {
            return this.f57304a;
        }
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return C17954M0.f57256b;
    }

    @Override // com.google.protobuf.InterfaceC17994j0
    public final boolean hasField(C18007q.g gVar) {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17982d0.a newBuilderForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17982d0.a toBuilder() {
        return new a(true, true);
    }

    @Override // com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public final void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final InterfaceC17988g0 getDefaultInstanceForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a newBuilderForType() {
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public final InterfaceC17988g0.a toBuilder() {
        return new a(true, true);
    }
}
