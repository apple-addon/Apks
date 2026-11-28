package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lcom/apple/android/music/model/notifications/SilentPayload;", "", "", "payloadVersion", "payloadType", "Lcom/apple/android/music/model/notifications/Payload;", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/SilentPayload;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getPayloadVersion", "()Ljava/lang/String;", "getPayloadType", "Lcom/apple/android/music/model/notifications/Payload;", "getPayload", "()Lcom/apple/android/music/model/notifications/Payload;", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SilentPayload {
    public static final com.apple.android.music.model.notifications.SilentPayload.Companion Companion = null;
    private final com.apple.android.music.model.notifications.Payload payload;
    private final java.lang.String payloadType;
    private final java.lang.String payloadVersion;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/SilentPayload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/SilentPayload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.model.notifications.SilentPayload> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.SilentPayload$$serializer r0 = com.apple.android.music.model.notifications.SilentPayload$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.SilentPayload$Companion r0 = new com.apple.android.music.model.notifications.SilentPayload$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.SilentPayload.Companion = r0
            return
    }

    public SilentPayload() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ SilentPayload(int r2, java.lang.String r3, java.lang.String r4, com.apple.android.music.model.notifications.Payload r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.payloadVersion = r0
            goto Ld
        Lb:
            r1.payloadVersion = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.payloadType = r0
            goto L16
        L14:
            r1.payloadType = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.payload = r0
            return
        L1d:
            r1.payload = r5
            return
    }

    public SilentPayload(java.lang.String r1, java.lang.String r2, com.apple.android.music.model.notifications.Payload r3) {
            r0 = this;
            r0.<init>()
            r0.payloadVersion = r1
            r0.payloadType = r2
            r0.payload = r3
            return
    }

    public /* synthetic */ SilentPayload(java.lang.String r2, java.lang.String r3, com.apple.android.music.model.notifications.Payload r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.SilentPayload r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.payloadVersion
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.payloadVersion
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.payloadType
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.payloadType
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            com.apple.android.music.model.notifications.Payload r0 = r3.payload
            if (r0 == 0) goto L39
        L31:
            com.apple.android.music.model.notifications.Payload$$serializer r0 = com.apple.android.music.model.notifications.Payload$$serializer.INSTANCE
            com.apple.android.music.model.notifications.Payload r3 = r3.payload
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L39:
            return
    }

    public final com.apple.android.music.model.notifications.Payload getPayload() {
            r0 = this;
            com.apple.android.music.model.notifications.Payload r0 = r0.payload
            return r0
    }

    public final java.lang.String getPayloadType() {
            r0 = this;
            java.lang.String r0 = r0.payloadType
            return r0
    }

    public final java.lang.String getPayloadVersion() {
            r0 = this;
            java.lang.String r0 = r0.payloadVersion
            return r0
    }
}
