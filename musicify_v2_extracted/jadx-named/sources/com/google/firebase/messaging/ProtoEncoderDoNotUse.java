package com.google.firebase.messaging;

import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import p249Lg.C3540h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ProtoEncoderDoNotUse {
    private static final C3540h ENCODER;

    static {
        C3540h.a aVar = new C3540h.a();
        AutoProtoEncoderDoNotUseEncoder.CONFIG.configure(aVar);
        ENCODER = new C3540h(new HashMap(aVar.f11889a), new HashMap(aVar.f11890b), aVar.f11891c);
    }

    private ProtoEncoderDoNotUse() {
    }

    public static byte[] encode(Object obj) {
        C3540h c3540h = ENCODER;
        c3540h.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            c3540h.m5471a(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public abstract MessagingClientEventExtension getMessagingClientEventExtension();

    public static void encode(Object obj, OutputStream outputStream) throws IOException {
        ENCODER.m5471a(obj, outputStream);
    }
}
