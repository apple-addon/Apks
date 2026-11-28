package com.apple.android.music.storeapi.model;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p326Pb.C4603e;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "<init>", "(J)V", "getStatus", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PushNotificationRegistration {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/PushNotificationRegistration$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "toPushNotificationRegistration", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/PushNotificationRegistration;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final PushNotificationRegistration toPushNotificationRegistration(C23313f<? extends Response> c23313f) {
            C19981l.m26525g(c23313f, "<this>");
            Object objFromJson = new Gson().fromJson(new Gson().toJsonTree(C4603e.m6903d(c23313f.f77956b)), (Class<Object>) PushNotificationRegistration.class);
            C19981l.m26524f(objFromJson, "fromJson(...)");
            return (PushNotificationRegistration) objFromJson;
        }

        private Companion() {
        }
    }

    public PushNotificationRegistration(long j10) {
        this.status = j10;
    }

    public static /* synthetic */ PushNotificationRegistration copy$default(PushNotificationRegistration pushNotificationRegistration, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = pushNotificationRegistration.status;
        }
        return pushNotificationRegistration.copy(j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStatus() {
        return this.status;
    }

    public final PushNotificationRegistration copy(long status) {
        return new PushNotificationRegistration(status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PushNotificationRegistration) && this.status == ((PushNotificationRegistration) other).status;
    }

    public final long getStatus() {
        return this.status;
    }

    public int hashCode() {
        return Long.hashCode(this.status);
    }

    public String toString() {
        return "PushNotificationRegistration(status=" + this.status + ")";
    }
}
