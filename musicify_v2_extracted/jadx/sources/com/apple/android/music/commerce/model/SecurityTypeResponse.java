package com.apple.android.music.commerce.model;

import Hd.a;
import Hd.b;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "isRestrictedAccount", "", "()Ljava/lang/Boolean;", "setRestrictedAccount", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SecurityTypeResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Boolean isRestrictedAccount;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/SecurityTypeResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "toSecurityTypeResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/SecurityTypeResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final SecurityTypeResponse toSecurityTypeResponse(f<? extends Response> fVar) {
            return (SecurityTypeResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), SecurityTypeResponse.class, "fromJson(...)");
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
