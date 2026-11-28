package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.protobuf.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC17988g0 extends InterfaceC17990h0 {

    /* JADX INFO: renamed from: com.google.protobuf.g0$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a extends InterfaceC17990h0, Cloneable {
        InterfaceC17988g0 build();

        InterfaceC17988g0 buildPartial();

        a mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException;

        a mergeFrom(byte[] bArr) throws C17951L;
    }

    InterfaceC18012s0<? extends InterfaceC17988g0> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    AbstractC17989h toByteString();

    void writeTo(AbstractC17995k abstractC17995k) throws IOException;
}
