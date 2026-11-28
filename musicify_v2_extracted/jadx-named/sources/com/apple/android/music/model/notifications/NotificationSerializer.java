package com.apple.android.music.model.notifications;

import ck.C10375a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p388Sa.C5768E;
import p660gk.AbstractC18808c;
import p660gk.AbstractC18817l;
import p660gk.C18812g;
import p660gk.C18824s;
import p700ik.C19249c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\b\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0004\u0018\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0082\b¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001a\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/NotificationSerializer;", "", "<init>", "()V", "T", "", "jsonString", "method", "decode", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Lcom/apple/android/music/model/notifications/Message;", "parseMessage", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;", "Lcom/apple/android/music/model/notifications/SilentPayload;", "parseSilentPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;", "Lcom/apple/android/music/model/notifications/Payload;", "parsePayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;", "Lcom/apple/android/music/model/notifications/CloudPayload;", "parseCloudPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;", "Lcom/apple/android/music/model/notifications/ApsPayload;", "parseApsPayload", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;", "Lcom/apple/android/music/model/notifications/AccountFlags;", "parseAccountFlags", "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;", "Lgk/l;", "element", "(Lgk/l;)Lcom/apple/android/music/model/notifications/AccountFlags;", "payload", "toJson", "(Lcom/apple/android/music/model/notifications/Payload;)Ljava/lang/String;", "TAG", "Ljava/lang/String;", "Lgk/c;", "json", "Lgk/c;", "getJson", "()Lgk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationSerializer {
    public static final NotificationSerializer INSTANCE = new NotificationSerializer();
    private static final String TAG = "NotificationSerializer";
    private static final AbstractC18808c json = C18824s.m25077a(new C5768E(3));

    private NotificationSerializer() {
    }

    private final <T> T decode(String jsonString, String method) {
        if (jsonString != null && jsonString.length() != 0) {
            try {
                C19249c c19249c = json.f60461b;
                C19981l.m26530l();
                throw null;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit json$lambda$0(C18812g Json) {
        C19981l.m26525g(Json, "$this$Json");
        Json.f60472c = true;
        Json.f60473d = true;
        Json.f60474e = false;
        Json.f60476g = true;
        Json.f60470a = true;
        return Unit.f64582a;
    }

    public final AbstractC18808c getJson() {
        return json;
    }

    public final AccountFlags parseAccountFlags(AbstractC18817l element) {
        if (element == null) {
            return null;
        }
        try {
            AbstractC18808c abstractC18808c = json;
            abstractC18808c.getClass();
            return (AccountFlags) abstractC18808c.m25050a(AccountFlags.INSTANCE.serializer(), element);
        } catch (Exception unused) {
            element.toString();
            return null;
        }
    }

    public final ApsPayload parseApsPayload(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(ApsPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (ApsPayload) objM25051b;
    }

    public final CloudPayload parseCloudPayload(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(CloudPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (CloudPayload) objM25051b;
    }

    public final Message parseMessage(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(Message.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (Message) objM25051b;
    }

    public final Payload parsePayload(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(Payload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (Payload) objM25051b;
    }

    public final SilentPayload parseSilentPayload(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(SilentPayload.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (SilentPayload) objM25051b;
    }

    public final String toJson(Payload payload) {
        if (payload == null) {
            return "null";
        }
        try {
            return json.m25053d(Payload.INSTANCE.serializer(), payload);
        } catch (Exception unused) {
            return "null";
        }
    }

    public final AccountFlags parseAccountFlags(String jsonString) {
        Object objM25051b = null;
        if (jsonString != null && jsonString.length() != 0) {
            try {
                AbstractC18808c abstractC18808c = json;
                abstractC18808c.getClass();
                objM25051b = abstractC18808c.m25051b(C10375a.m14870b(AccountFlags.INSTANCE.serializer()), jsonString);
            } catch (Exception unused) {
            }
        }
        return (AccountFlags) objM25051b;
    }
}
