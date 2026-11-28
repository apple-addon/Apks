package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.google.protobuf.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC4912s0<MessageType> {
    MessageType parseDelimitedFrom(InputStream inputStream) throws L;

    MessageType parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws L;

    MessageType parseFrom(AbstractC4890h abstractC4890h) throws L;

    MessageType parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L;

    MessageType parseFrom(AbstractC4892i abstractC4892i) throws L;

    MessageType parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L;

    MessageType parseFrom(InputStream inputStream) throws L;

    MessageType parseFrom(InputStream inputStream, C4919x c4919x) throws L;

    MessageType parseFrom(ByteBuffer byteBuffer) throws L;

    MessageType parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L;

    MessageType parseFrom(byte[] bArr) throws L;

    MessageType parseFrom(byte[] bArr, C4919x c4919x) throws L;

    MessageType parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L;
}
