package com.apple.android.music.model.notifications;

import Sa.E;
import gk.AbstractC5005c;
import gk.g;
import gk.s;
import ik.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p066ck.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001a\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/apple/android/music/model/notifications/NotificationSerializer;", "", "<init>", "()V", "T", "", "jsonString", "method", "decode", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Lcom/apple/android/music/model/notifications/Message;", "parseMessage", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;", "Lcom/apple/android/music/model/notifications/SilentPayload;", "parseSilentPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;", "Lcom/apple/android/music/model/notifications/Payload;", "parsePayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;", "Lcom/apple/android/music/model/notifications/CloudPayload;", "parseCloudPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;", "Lcom/apple/android/music/model/notifications/ApsPayload;", "parseApsPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;", "Lcom/apple/android/music/model/notifications/AccountFlags;", "parseAccountFlags", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;", "Lgk/l;", "element", "(Lgk/l;)Lcom/apple/android/music/model/notifications/AccountFlags;", "payload", "toJson", "(Lcom/apple/android/music/model/notifications/Payload;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "Lgk/c;", "json", "Lgk/c;", "getJson", "()Lgk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationSerializer {
    public static final NotificationSerializer INSTANCE = new NotificationSerializer();
    private static final String TAG = "NotificationSerializer";
    private static final AbstractC5005c json = s.a(new E(3));

    private NotificationSerializer() {
    }

    private final <T> T decode(String jsonString, String method) {
        if (jsonString != null && jsonString.length() != 0) {
            try {
                c cVar = json.f58901b;
                l.l();
                throw null;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(g Json) {
        l.g(Json, "$this$Json");
        Json.f58912c = true;
        Json.f58913d = true;
        Json.f58914e = false;
        Json.f58916g = true;
        Json.f58910a = true;
        return Unit.f62964a;
    }

    public final AbstractC5005c getJson() {
        return json;
    }

    public final AccountFlags parseAccountFlags(gk.l element) {
        if (element == null) {
            return null;
        }
        try {
            AbstractC5005c abstractC5005c = json;
            abstractC5005c.getClass();
            return (AccountFlags) abstractC5005c.a(AccountFlags.INSTANCE.serializer(), element);
        } catch (Exception unused) {
            element.toString();
            return null;
        }
    }

    public final ApsPayload parseApsPayload(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(ApsPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (ApsPayload) objB;
    }

    public final CloudPayload parseCloudPayload(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(CloudPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (CloudPayload) objB;
    }

    public final Message parseMessage(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(Message.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (Message) objB;
    }

    public final Payload parsePayload(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(Payload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (Payload) objB;
    }

    public final SilentPayload parseSilentPayload(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(SilentPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (SilentPayload) objB;
    }

    public final String toJson(Payload payload) {
        if (payload == null) {
            return "null";
        }
        try {
            return json.d(Payload.INSTANCE.serializer(), payload);
        } catch (Exception unused) {
            return "null";
        }
    }

    public final AccountFlags parseAccountFlags(String jsonString) {
        Object objB = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC5005c abstractC5005c = json;
                abstractC5005c.getClass();
                objB = abstractC5005c.b(a.b(AccountFlags.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (AccountFlags) objB;
    }
}
