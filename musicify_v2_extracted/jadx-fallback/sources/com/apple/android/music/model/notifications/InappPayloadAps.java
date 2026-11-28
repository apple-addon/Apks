package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class InappPayloadAps {
    private com.apple.android.music.model.notifications.InappPayload payload;
    private java.lang.String payloadType;
    private int payloadVersion;

    public InappPayloadAps() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.model.notifications.InappPayload getPayload() {
            r0 = this;
            com.apple.android.music.model.notifications.InappPayload r0 = r0.payload
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InappPayloadAps{payloadType='"
            r0.<init>(r1)
            java.lang.String r1 = r2.payloadType
            r0.append(r1)
            java.lang.String r1 = "', payloadVersion="
            r0.append(r1)
            int r1 = r2.payloadVersion
            r0.append(r1)
            java.lang.String r1 = ", payload="
            r0.append(r1)
            com.apple.android.music.model.notifications.InappPayload r2 = r2.payload
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
