package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4889g0 extends InterfaceC4891h0 {

    /* JADX INFO: renamed from: com.google.protobuf.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC4891h0, Cloneable {
        InterfaceC4889g0 build();

        InterfaceC4889g0 buildPartial();

        a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException;

        a mergeFrom(byte[] bArr) throws L;
    }

    InterfaceC4912s0<? extends InterfaceC4889g0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC4890h toByteString();

    void writeTo(AbstractC4896k abstractC4896k) throws IOException;
}
