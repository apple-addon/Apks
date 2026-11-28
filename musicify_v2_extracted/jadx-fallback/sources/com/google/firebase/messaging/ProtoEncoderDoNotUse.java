package com.google.firebase.messaging;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ProtoEncoderDoNotUse {
    private static final Lg.h ENCODER = null;

    static {
            Lg.h$a r0 = new Lg.h$a
            r0.<init>()
            Jg.a r1 = com.google.firebase.messaging.AutoProtoEncoderDoNotUseEncoder.CONFIG
            r1.configure(r0)
            Lg.h r1 = new Lg.h
            java.util.HashMap r2 = new java.util.HashMap
            java.util.HashMap r3 = r0.f11753a
            r2.<init>(r3)
            java.util.HashMap r3 = new java.util.HashMap
            java.util.HashMap r4 = r0.f11754b
            r3.<init>(r4)
            Lg.g r0 = r0.f11755c
            r1.<init>(r2, r3, r0)
            com.google.firebase.messaging.ProtoEncoderDoNotUse.ENCODER = r1
            return
    }

    private ProtoEncoderDoNotUse() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void encode(java.lang.Object r1, java.io.OutputStream r2) throws java.io.IOException {
            Lg.h r0 = com.google.firebase.messaging.ProtoEncoderDoNotUse.ENCODER
            r0.a(r1, r2)
            return
    }

    public static byte[] encode(java.lang.Object r2) {
            Lg.h r0 = com.google.firebase.messaging.ProtoEncoderDoNotUse.ENCODER
            r0.getClass()
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            r0.a(r2, r1)     // Catch: java.io.IOException -> Ld
        Ld:
            byte[] r2 = r1.toByteArray()
            return r2
    }

    public abstract com.google.firebase.messaging.reporting.MessagingClientEventExtension getMessagingClientEventExtension();
}
