package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC18012s0<MessageType> {
    MessageType parseDelimitedFrom(InputStream inputStream) throws C17951L;

    MessageType parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws C17951L;

    MessageType parseFrom(AbstractC17989h abstractC17989h) throws C17951L;

    MessageType parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L;

    MessageType parseFrom(AbstractC17991i abstractC17991i) throws C17951L;

    MessageType parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L;

    MessageType parseFrom(InputStream inputStream) throws C17951L;

    MessageType parseFrom(InputStream inputStream, C18021x c18021x) throws C17951L;

    MessageType parseFrom(ByteBuffer byteBuffer) throws C17951L;

    MessageType parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L;

    MessageType parseFrom(byte[] bArr) throws C17951L;

    MessageType parseFrom(byte[] bArr, C18021x c18021x) throws C17951L;

    MessageType parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L;
}
