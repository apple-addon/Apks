package com.apple.android.music.commerce.model;

import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "isRestrictedAccount", "", "()Ljava/lang/Boolean;", "setRestrictedAccount", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SecurityTypeResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean isRestrictedAccount;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "toSecurityTypeResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final SecurityTypeResponse toSecurityTypeResponse(C23313f<? extends Response> c23313f) {
            return (SecurityTypeResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), SecurityTypeResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: isRestrictedAccount, reason: from getter */
    public final Boolean getIsRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    public final void setRestrictedAccount(Boolean bool) {
        this.isRestrictedAccount = bool;
    }
}
