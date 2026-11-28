package com.apple.android.music.storeapi.model.responses;

import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/UserToken;", "", "music_token", "", "<init>", "(Ljava/lang/String;)V", "getMusic_token", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UserToken {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String music_token;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/UserToken$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/UserToken;", "toUserToken", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/UserToken;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UserToken toUserToken(C23313f<? extends Response> c23313f) {
            return (UserToken) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), UserToken.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public UserToken(String music_token) {
        C19981l.m26525g(music_token, "music_token");
        this.music_token = music_token;
    }

    public static /* synthetic */ UserToken copy$default(UserToken userToken, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userToken.music_token;
        }
        return userToken.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMusic_token() {
        return this.music_token;
    }

    public final UserToken copy(String music_token) {
        C19981l.m26525g(music_token, "music_token");
        return new UserToken(music_token);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserToken) && C19981l.m26521c(this.music_token, ((UserToken) other).music_token);
    }

    public final String getMusic_token() {
        return this.music_token;
    }

    public int hashCode() {
        return this.music_token.hashCode();
    }

    public String toString() {
        return C1364j.m2297c("UserToken(music_token=", this.music_token, ")");
    }
}
