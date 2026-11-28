package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0006\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u0012\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!¨\u0006$"}, d2 = {"Lcom/apple/android/music/pushnotifications/PendingDialog;", "", "", "pushType", "Lcom/apple/android/music/model/notifications/Payload;", "payload", "<init>", "(ILcom/apple/android/music/model/notifications/Payload;)V", "seen0", "", "timestamp", "Lfk/k0;", "serializationConstructorMarker", "(IILcom/apple/android/music/model/notifications/Payload;JLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/pushnotifications/PendingDialog;Lek/b;Ldk/e;)V", "write$Self", "getPushType", "()I", "getTimestamp", "()J", "getPayload", "()Lcom/apple/android/music/model/notifications/Payload;", "I", "Lcom/apple/android/music/model/notifications/Payload;", "getPayload$annotations", "()V", "J", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class PendingDialog {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final int $stable = 0;
    public static final com.apple.android.music.pushnotifications.PendingDialog.Companion Companion = null;
    private final com.apple.android.music.model.notifications.Payload payload;
    private final int pushType;
    private final long timestamp;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/pushnotifications/PendingDialog$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/pushnotifications/PendingDialog;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.pushnotifications.PendingDialog> serializer() {
                r0 = this;
                com.apple.android.music.pushnotifications.PendingDialog$$serializer r0 = com.apple.android.music.pushnotifications.PendingDialog$$serializer.INSTANCE
                return r0
        }
    }

    static {
            r0 = 0
            com.apple.android.music.pushnotifications.PendingDialog$Companion r1 = new com.apple.android.music.pushnotifications.PendingDialog$Companion
            r2 = 0
            r1.<init>(r2)
            com.apple.android.music.pushnotifications.PendingDialog.Companion = r1
            r1 = 8
            com.apple.android.music.pushnotifications.PendingDialog.$stable = r1
            bk.f r1 = new bk.f
            kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.model.notifications.Payload> r4 = com.apple.android.music.model.notifications.Payload.class
            vi.d r3 = r3.b(r4)
            java.lang.annotation.Annotation[] r4 = new java.lang.annotation.Annotation[r0]
            r1.<init>(r3, r4)
            r3 = 3
            bk.c[] r3 = new p044bk.c[r3]
            r3[r0] = r2
            r0 = 1
            r3[r0] = r1
            r0 = 2
            r3[r0] = r2
            com.apple.android.music.pushnotifications.PendingDialog.$childSerializers = r3
            return
    }

    public /* synthetic */ PendingDialog(int r2, int r3, com.apple.android.music.model.notifications.Payload r4, long r5, fk.k0 r7) {
            r1 = this;
            r7 = r2 & 2
            r0 = 2
            if (r0 != r7) goto L24
            r1.<init>()
            r7 = r2 & 1
            if (r7 != 0) goto Ld
            r3 = -1
        Ld:
            r1.pushType = r3
            r1.payload = r4
            r2 = r2 & 4
            if (r2 != 0) goto L21
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            long r2 = r2.getTime()
            r1.timestamp = r2
            return
        L21:
            r1.timestamp = r5
            return
        L24:
            com.apple.android.music.pushnotifications.PendingDialog$$serializer r1 = com.apple.android.music.pushnotifications.PendingDialog$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public PendingDialog(int r1, com.apple.android.music.model.notifications.Payload r2) {
            r0 = this;
            r0.<init>()
            r0.pushType = r1
            r0.payload = r2
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            long r1 = r1.getTime()
            r0.timestamp = r1
            return
    }

    public /* synthetic */ PendingDialog(int r1, com.apple.android.music.model.notifications.Payload r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = -1
        L5:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.pushnotifications.PendingDialog.$childSerializers
            return r0
    }

    @p044bk.e
    private static /* synthetic */ void getPayload$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.pushnotifications.PendingDialog r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.pushnotifications.PendingDialog.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Le
        L9:
            int r1 = r4.pushType
            r2 = -1
            if (r1 == r2) goto L14
        Le:
            int r1 = r4.pushType
            r2 = 0
            r5.Y(r2, r1, r6)
        L14:
            r1 = 1
            r0 = r0[r1]
            com.apple.android.music.model.notifications.Payload r2 = r4.payload
            r5.Z(r6, r1, r0, r2)
            boolean r0 = r5.u0(r6)
            if (r0 == 0) goto L23
            goto L32
        L23:
            long r0 = r4.timestamp
            java.util.Date r2 = new java.util.Date
            r2.<init>()
            long r2 = r2.getTime()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L38
        L32:
            long r0 = r4.timestamp
            r4 = 2
            r5.S(r6, r4, r0)
        L38:
            return
    }

    public final com.apple.android.music.model.notifications.Payload getPayload() {
            r0 = this;
            com.apple.android.music.model.notifications.Payload r0 = r0.payload
            return r0
    }

    public final int getPushType() {
            r0 = this;
            int r0 = r0.pushType
            return r0
    }

    public final long getTimestamp() {
            r2 = this;
            long r0 = r2.timestamp
            return r0
    }
}
