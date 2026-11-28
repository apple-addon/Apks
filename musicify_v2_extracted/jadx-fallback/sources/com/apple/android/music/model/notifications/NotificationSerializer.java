package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001a\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/apple/android/music/model/notifications/NotificationSerializer;", "", "<init>", "()V", "T", "", "jsonString", "method", "decode", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Lcom/apple/android/music/model/notifications/Message;", "parseMessage", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;", "Lcom/apple/android/music/model/notifications/SilentPayload;", "parseSilentPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;", "Lcom/apple/android/music/model/notifications/Payload;", "parsePayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;", "Lcom/apple/android/music/model/notifications/CloudPayload;", "parseCloudPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;", "Lcom/apple/android/music/model/notifications/ApsPayload;", "parseApsPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;", "Lcom/apple/android/music/model/notifications/AccountFlags;", "parseAccountFlags", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;", "Lgk/l;", "element", "(Lgk/l;)Lcom/apple/android/music/model/notifications/AccountFlags;", "payload", "toJson", "(Lcom/apple/android/music/model/notifications/Payload;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "Lgk/c;", "json", "Lgk/c;", "getJson", "()Lgk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationSerializer {
    public static final com.apple.android.music.model.notifications.NotificationSerializer INSTANCE = null;
    private static final java.lang.String TAG = null;
    private static final gk.AbstractC5005c json = null;

    static {
            com.apple.android.music.model.notifications.NotificationSerializer r0 = new com.apple.android.music.model.notifications.NotificationSerializer
            r0.<init>()
            com.apple.android.music.model.notifications.NotificationSerializer.INSTANCE = r0
            java.lang.String r0 = "NotificationSerializer"
            com.apple.android.music.model.notifications.NotificationSerializer.TAG = r0
            Sa.E r0 = new Sa.E
            r1 = 3
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.model.notifications.NotificationSerializer.json = r0
            return
    }

    private NotificationSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$0(r0)
            return r0
    }

    private final <T> T decode(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0 = 0
            if (r1 == 0) goto L12
            int r1 = r1.length()
            if (r1 != 0) goto La
            goto L12
        La:
            gk.c r1 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L12
            ik.c r1 = r1.f58901b     // Catch: java.lang.Exception -> L12
            kotlin.jvm.internal.l.l()     // Catch: java.lang.Exception -> L12
            throw r0     // Catch: java.lang.Exception -> L12
        L12:
            return r0
    }

    private static final kotlin.Unit json$lambda$0(gk.g r2) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 1
            r2.f58912c = r0
            r2.f58913d = r0
            r1 = 0
            r2.f58914e = r1
            r2.f58916g = r0
            r2.f58910a = r0
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final gk.AbstractC5005c getJson() {
            r0 = this;
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json
            return r0
    }

    public final com.apple.android.music.model.notifications.AccountFlags parseAccountFlags(gk.l r3) {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto L4
            return r2
        L4:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L16
            r0.getClass()     // Catch: java.lang.Exception -> L16
            com.apple.android.music.model.notifications.AccountFlags$Companion r1 = com.apple.android.music.model.notifications.AccountFlags.Companion     // Catch: java.lang.Exception -> L16
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L16
            java.lang.Object r0 = r0.a(r1, r3)     // Catch: java.lang.Exception -> L16
            com.apple.android.music.model.notifications.AccountFlags r0 = (com.apple.android.music.model.notifications.AccountFlags) r0     // Catch: java.lang.Exception -> L16
            return r0
        L16:
            r3.toString()
            return r2
    }

    public final com.apple.android.music.model.notifications.AccountFlags parseAccountFlags(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.AccountFlags$Companion r1 = com.apple.android.music.model.notifications.AccountFlags.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.AccountFlags r2 = (com.apple.android.music.model.notifications.AccountFlags) r2
            return r2
    }

    public final com.apple.android.music.model.notifications.ApsPayload parseApsPayload(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.ApsPayload$Companion r1 = com.apple.android.music.model.notifications.ApsPayload.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.ApsPayload r2 = (com.apple.android.music.model.notifications.ApsPayload) r2
            return r2
    }

    public final com.apple.android.music.model.notifications.CloudPayload parseCloudPayload(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.CloudPayload$Companion r1 = com.apple.android.music.model.notifications.CloudPayload.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.CloudPayload r2 = (com.apple.android.music.model.notifications.CloudPayload) r2
            return r2
    }

    public final com.apple.android.music.model.notifications.Message parseMessage(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.Message$Companion r1 = com.apple.android.music.model.notifications.Message.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.Message r2 = (com.apple.android.music.model.notifications.Message) r2
            return r2
    }

    public final com.apple.android.music.model.notifications.Payload parsePayload(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.Payload$Companion r1 = com.apple.android.music.model.notifications.Payload.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.Payload r2 = (com.apple.android.music.model.notifications.Payload) r2
            return r2
    }

    public final com.apple.android.music.model.notifications.SilentPayload parseSilentPayload(java.lang.String r3) {
            r2 = this;
            r2 = 0
            if (r3 == 0) goto L1d
            int r0 = r3.length()
            if (r0 != 0) goto La
            goto L1d
        La:
            gk.c r0 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L1d
            r0.getClass()     // Catch: java.lang.Exception -> L1d
            com.apple.android.music.model.notifications.SilentPayload$Companion r1 = com.apple.android.music.model.notifications.SilentPayload.Companion     // Catch: java.lang.Exception -> L1d
            bk.c r1 = r1.serializer()     // Catch: java.lang.Exception -> L1d
            bk.c r1 = p066ck.a.b(r1)     // Catch: java.lang.Exception -> L1d
            java.lang.Object r2 = r0.b(r1, r3)     // Catch: java.lang.Exception -> L1d
        L1d:
            com.apple.android.music.model.notifications.SilentPayload r2 = (com.apple.android.music.model.notifications.SilentPayload) r2
            return r2
    }

    public final java.lang.String toJson(com.apple.android.music.model.notifications.Payload r2) {
            r1 = this;
            if (r2 != 0) goto L3
            goto L10
        L3:
            gk.c r1 = com.apple.android.music.model.notifications.NotificationSerializer.json     // Catch: java.lang.Exception -> L10
            com.apple.android.music.model.notifications.Payload$Companion r0 = com.apple.android.music.model.notifications.Payload.Companion     // Catch: java.lang.Exception -> L10
            bk.c r0 = r0.serializer()     // Catch: java.lang.Exception -> L10
            java.lang.String r1 = r1.d(r0, r2)     // Catch: java.lang.Exception -> L10
            return r1
        L10:
            java.lang.String r1 = "null"
            return r1
    }
}
