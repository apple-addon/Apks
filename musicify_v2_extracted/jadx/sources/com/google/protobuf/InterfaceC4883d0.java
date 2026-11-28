package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4883d0 extends InterfaceC4889g0, InterfaceC4895j0 {

    /* JADX INFO: renamed from: com.google.protobuf.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC4889g0.a, InterfaceC4895j0 {
        a addRepeatedField(C4908q.g gVar, Object obj);

        InterfaceC4883d0 build();

        InterfaceC4883d0 buildPartial();

        a clearField(C4908q.g gVar);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        C4908q.b getDescriptorForType();

        a getFieldBuilder(C4908q.g gVar);

        a mergeFrom(InterfaceC4883d0 interfaceC4883d0);

        a mergeFrom(AbstractC4890h abstractC4890h) throws L;

        a newBuilderForField(C4908q.g gVar);

        a setField(C4908q.g gVar, Object obj);

        a setUnknownFields(M0 m10);
    }

    a newBuilderForType();

    a toBuilder();
}
