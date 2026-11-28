package com.apple.android.music.storeapi.model.responses.subscription;

import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p118F9.C1364j;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p195J3.C2501h;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J'\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\b¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;", "", "isU18OrCountrysEquivalent", "", "isRestrictedAccount", "isUnderThirteen", "<init>", "(ZZZ)V", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountDataResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isRestrictedAccount;
    private final boolean isU18OrCountrysEquivalent;
    private final boolean isUnderThirteen;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;", "toAccountDataResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AccountDataResponse toAccountDataResponse(C23313f<? extends Response> c23313f) {
            return (AccountDataResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), AccountDataResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public AccountDataResponse() {
        this(false, false, false, 7, null);
    }

    public static /* synthetic */ AccountDataResponse copy$default(AccountDataResponse accountDataResponse, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = accountDataResponse.isU18OrCountrysEquivalent;
        }
        if ((i10 & 2) != 0) {
            z11 = accountDataResponse.isRestrictedAccount;
        }
        if ((i10 & 4) != 0) {
            z12 = accountDataResponse.isUnderThirteen;
        }
        return accountDataResponse.copy(z10, z11, z12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsU18OrCountrysEquivalent() {
        return this.isU18OrCountrysEquivalent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsUnderThirteen() {
        return this.isUnderThirteen;
    }

    public final AccountDataResponse copy(boolean isU18OrCountrysEquivalent, boolean isRestrictedAccount, boolean isUnderThirteen) {
        return new AccountDataResponse(isU18OrCountrysEquivalent, isRestrictedAccount, isUnderThirteen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountDataResponse)) {
            return false;
        }
        AccountDataResponse accountDataResponse = (AccountDataResponse) other;
        return this.isU18OrCountrysEquivalent == accountDataResponse.isU18OrCountrysEquivalent && this.isRestrictedAccount == accountDataResponse.isRestrictedAccount && this.isUnderThirteen == accountDataResponse.isUnderThirteen;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isUnderThirteen) + C1364j.m2296b(Boolean.hashCode(this.isU18OrCountrysEquivalent) * 31, 31, this.isRestrictedAccount);
    }

    public final boolean isRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    public final boolean isU18OrCountrysEquivalent() {
        return this.isU18OrCountrysEquivalent;
    }

    public final boolean isUnderThirteen() {
        return this.isUnderThirteen;
    }

    public String toString() {
        boolean z10 = this.isU18OrCountrysEquivalent;
        boolean z11 = this.isRestrictedAccount;
        boolean z12 = this.isUnderThirteen;
        StringBuilder sb2 = new StringBuilder("AccountDataResponse(isU18OrCountrysEquivalent=");
        sb2.append(z10);
        sb2.append(", isRestrictedAccount=");
        sb2.append(z11);
        sb2.append(", isUnderThirteen=");
        return C2501h.m3991b(sb2, z12, ")");
    }

    public AccountDataResponse(boolean z10, boolean z11, boolean z12) {
        this.isU18OrCountrysEquivalent = z10;
        this.isRestrictedAccount = z11;
        this.isUnderThirteen = z12;
    }

    public /* synthetic */ AccountDataResponse(boolean z10, boolean z11, boolean z12, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12);
    }
}
