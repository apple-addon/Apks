package com.apple.android.music.storeapi.model;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p174I3.C2212d;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "", EmojiClass.COLUMN_EMOJI_STATUS, "", "code", "", "message", "error", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "getError", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UpdateProfileStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer code;
    private final String error;
    private final String message;
    private final String status;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "toUpdateProfileStatus", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UpdateProfileStatus toUpdateProfileStatus(C23313f<? extends Response> c23313f) {
            return (UpdateProfileStatus) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), UpdateProfileStatus.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public UpdateProfileStatus(String str, Integer num, String str2, String str3) {
        this.status = str;
        this.code = num;
        this.message = str2;
        this.error = str3;
    }

    public static /* synthetic */ UpdateProfileStatus copy$default(UpdateProfileStatus updateProfileStatus, String str, Integer num, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = updateProfileStatus.status;
        }
        if ((i10 & 2) != 0) {
            num = updateProfileStatus.code;
        }
        if ((i10 & 4) != 0) {
            str2 = updateProfileStatus.message;
        }
        if ((i10 & 8) != 0) {
            str3 = updateProfileStatus.error;
        }
        return updateProfileStatus.copy(str, num, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public final UpdateProfileStatus copy(String status, Integer code, String message, String error) {
        return new UpdateProfileStatus(status, code, message, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateProfileStatus)) {
            return false;
        }
        UpdateProfileStatus updateProfileStatus = (UpdateProfileStatus) other;
        return C19981l.m26521c(this.status, updateProfileStatus.status) && C19981l.m26521c(this.code, updateProfileStatus.code) && C19981l.m26521c(this.message, updateProfileStatus.message) && C19981l.m26521c(this.error, updateProfileStatus.error);
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getError() {
        return this.error;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.error;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        String str = this.status;
        Integer num = this.code;
        String str2 = this.message;
        String str3 = this.error;
        StringBuilder sb2 = new StringBuilder("UpdateProfileStatus(status=");
        sb2.append(str);
        sb2.append(", code=");
        sb2.append(num);
        sb2.append(", message=");
        return C2212d.m3578e(sb2, str2, ", error=", str3, ")");
    }
}
