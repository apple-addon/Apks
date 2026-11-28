package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC17982d0 extends InterfaceC17988g0, InterfaceC17994j0 {

    /* JADX INFO: renamed from: com.google.protobuf.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC17988g0.a, InterfaceC17994j0 {
        a addRepeatedField(C18007q.g gVar, Object obj);

        InterfaceC17982d0 build();

        InterfaceC17982d0 buildPartial();

        a clearField(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        C18007q.b getDescriptorForType();

        a getFieldBuilder(C18007q.g gVar);

        a mergeFrom(InterfaceC17982d0 interfaceC17982d0);

        a mergeFrom(AbstractC17989h abstractC17989h) throws C17951L;

        a newBuilderForField(C18007q.g gVar);

        a setField(C18007q.g gVar, Object obj);

        a setUnknownFields(C17954M0 c17954m0);
    }

    a newBuilderForType();

    a toBuilder();
}
