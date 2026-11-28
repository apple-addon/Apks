package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4889g0 extends com.google.protobuf.InterfaceC4891h0 {

    /* JADX INFO: renamed from: com.google.protobuf.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends com.google.protobuf.InterfaceC4891h0, java.lang.Cloneable {
        com.google.protobuf.InterfaceC4889g0 build();

        com.google.protobuf.InterfaceC4889g0 buildPartial();

        com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException;

        com.google.protobuf.InterfaceC4889g0.a mergeFrom(byte[] r1) throws com.google.protobuf.L;
    }

    com.google.protobuf.InterfaceC4912s0<? extends com.google.protobuf.InterfaceC4889g0> getParserForType();

    int getSerializedSize();

    com.google.protobuf.InterfaceC4889g0.a newBuilderForType();

    com.google.protobuf.InterfaceC4889g0.a toBuilder();

    byte[] toByteArray();

    com.google.protobuf.AbstractC4890h toByteString();

    void writeTo(com.google.protobuf.AbstractC4896k r1) throws java.io.IOException;
}
