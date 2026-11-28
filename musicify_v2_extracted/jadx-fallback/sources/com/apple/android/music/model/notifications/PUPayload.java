package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B«\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011\u0012\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u0014\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0002\u0010\u001dJ'\u0010&\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0001¢\u0006\u0004\b$\u0010%J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010'R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010(R$\u0010\u001a\u001a\u0004\u0018\u00010\t8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/apple/android/music/model/notifications/PUPayload;", "Lcom/apple/android/music/model/notifications/Payload;", "<init>", "()V", "", "seen0", "version", "Lcom/apple/android/music/model/notifications/Payload$NotificationType;", "category", "", "title", "text", "artworkUrl", "Lgk/l;", "notificationMetrics", "", "isExplicit", "", "Lcom/apple/android/music/model/notifications/Button;", "buttons", "Ljava/util/HashMap;", "additionalProperties", "notAfter", "Lcom/apple/android/music/model/notifications/Payload$PayloadType;", "payloadType", "shouldInvokePriceChangeFlow", "priceChangeSkuId", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload$NotificationType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/l;ZLjava/util/List;Ljava/util/HashMap;Ljava/lang/String;Lcom/apple/android/music/model/notifications/Payload$PayloadType;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/PUPayload;Lek/b;Ldk/e;)V", "write$Self", "()Z", "Ljava/lang/String;", "getPriceChangeSkuId", "()Ljava/lang/String;", "setPriceChangeSkuId", "(Ljava/lang/String;)V", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PUPayload extends com.apple.android.music.model.notifications.Payload {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.notifications.PUPayload.Companion Companion = null;
    private java.lang.String priceChangeSkuId;
    private java.lang.String shouldInvokePriceChangeFlow;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/PUPayload$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/PUPayload;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.notifications.PUPayload> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.PUPayload$$serializer r0 = com.apple.android.music.model.notifications.PUPayload$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.PUPayload$Companion r0 = new com.apple.android.music.model.notifications.PUPayload$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.PUPayload.Companion = r0
            com.apple.android.music.model.notifications.Payload$NotificationType$Companion r0 = com.apple.android.music.model.notifications.Payload.NotificationType.Companion
            bk.c r0 = r0.serializer()
            fk.e r2 = new fk.e
            com.apple.android.music.model.notifications.Button$$serializer r3 = com.apple.android.music.model.notifications.Button$$serializer.INSTANCE
            r2.<init>(r3)
            fk.E r3 = new fk.E
            fk.o0 r4 = fk.o0.f58340a
            r3.<init>(r4, r4)
            com.apple.android.music.model.notifications.Payload$PayloadType$Companion r4 = com.apple.android.music.model.notifications.Payload.PayloadType.Companion
            bk.c r4 = r4.serializer()
            r5 = 13
            bk.c[] r5 = new p044bk.c[r5]
            r6 = 0
            r5[r6] = r1
            r6 = 1
            r5[r6] = r0
            r0 = 2
            r5[r0] = r1
            r0 = 3
            r5[r0] = r1
            r0 = 4
            r5[r0] = r1
            r0 = 5
            r5[r0] = r1
            r0 = 6
            r5[r0] = r1
            r0 = 7
            r5[r0] = r2
            r0 = 8
            r5[r0] = r3
            r0 = 9
            r5[r0] = r1
            r0 = 10
            r5[r0] = r4
            r0 = 11
            r5[r0] = r1
            r0 = 12
            r5[r0] = r1
            com.apple.android.music.model.notifications.PUPayload.$childSerializers = r5
            return
    }

    public PUPayload() {
            r14 = this;
            r12 = 2047(0x7ff, float:2.868E-42)
            r13 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public /* synthetic */ PUPayload(int r15, int r16, com.apple.android.music.model.notifications.Payload.NotificationType r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, gk.l r21, boolean r22, java.util.List r23, java.util.HashMap r24, java.lang.String r25, com.apple.android.music.model.notifications.Payload.PayloadType r26, java.lang.String r27, java.lang.String r28, fk.k0 r29) {
            r14 = this;
            r0 = r14
            r1 = r15
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r11 = r25
            r12 = r26
            r13 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r2 = r15 & 2048(0x800, float:2.87E-42)
            r3 = 0
            if (r2 != 0) goto L25
            r14.shouldInvokePriceChangeFlow = r3
            goto L29
        L25:
            r2 = r27
            r14.shouldInvokePriceChangeFlow = r2
        L29:
            r15 = r15 & 4096(0x1000, float:5.74E-42)
            if (r15 != 0) goto L30
            r14.priceChangeSkuId = r3
            return
        L30:
            r15 = r28
            r14.priceChangeSkuId = r15
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.notifications.PUPayload.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.PUPayload r3, ek.b r4, p088dk.e r5) {
            com.apple.android.music.model.notifications.Payload.write$Self(r3, r4, r5)
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.String r0 = r3.shouldInvokePriceChangeFlow
            if (r0 == 0) goto L17
        Le:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.shouldInvokePriceChangeFlow
            r2 = 11
            r4.Z(r5, r2, r0, r1)
        L17:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1e
            goto L24
        L1e:
            java.lang.String r0 = r3.getPriceChangeSkuId()
            if (r0 == 0) goto L2f
        L24:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.getPriceChangeSkuId()
            r1 = 12
            r4.Z(r5, r1, r0, r3)
        L2f:
            return
    }

    public final java.lang.String getPriceChangeSkuId() {
            r0 = this;
            java.lang.String r0 = r0.priceChangeSkuId
            return r0
    }

    public final void setPriceChangeSkuId(java.lang.String r1) {
            r0 = this;
            r0.priceChangeSkuId = r1
            return
    }

    public final boolean shouldInvokePriceChangeFlow() {
            r0 = this;
            java.lang.String r0 = r0.shouldInvokePriceChangeFlow
            if (r0 == 0) goto L9
            boolean r0 = java.lang.Boolean.parseBoolean(r0)
            return r0
        L9:
            r0 = 0
            return r0
    }
}
