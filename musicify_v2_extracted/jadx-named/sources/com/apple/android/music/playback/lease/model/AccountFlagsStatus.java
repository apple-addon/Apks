package com.apple.android.music.playback.lease.model;

import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "", AccountProperties.Flags, "Lcom/apple/android/music/storeapi/model/AccountFlags;", AccountProperties.DSID, "", "<init>", "(Lcom/apple/android/music/storeapi/model/AccountFlags;Ljava/lang/Long;)V", "getAccountFlags", "()Lcom/apple/android/music/storeapi/model/AccountFlags;", "getDsid", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Lcom/apple/android/music/storeapi/model/AccountFlags;Ljava/lang/Long;)Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountFlagsStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountFlags accountFlags;
    private final Long dsid;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "toAccountFlagsStatus", "(Ltb/f;)Lcom/apple/android/music/playback/lease/model/AccountFlagsStatus;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AccountFlagsStatus toAccountFlagsStatus(C23313f<? extends Response> c23313f) {
            return (AccountFlagsStatus) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), AccountFlagsStatus.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public AccountFlagsStatus(AccountFlags accountFlags, Long l) {
        this.accountFlags = accountFlags;
        this.dsid = l;
    }

    public static /* synthetic */ AccountFlagsStatus copy$default(AccountFlagsStatus accountFlagsStatus, AccountFlags accountFlags, Long l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            accountFlags = accountFlagsStatus.accountFlags;
        }
        if ((i10 & 2) != 0) {
            l = accountFlagsStatus.dsid;
        }
        return accountFlagsStatus.copy(accountFlags, l);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AccountFlags getAccountFlags() {
        return this.accountFlags;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getDsid() {
        return this.dsid;
    }

    public final AccountFlagsStatus copy(AccountFlags accountFlags, Long dsid) {
        return new AccountFlagsStatus(accountFlags, dsid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountFlagsStatus)) {
            return false;
        }
        AccountFlagsStatus accountFlagsStatus = (AccountFlagsStatus) other;
        return C19981l.m26521c(this.accountFlags, accountFlagsStatus.accountFlags) && C19981l.m26521c(this.dsid, accountFlagsStatus.dsid);
    }

    public final AccountFlags getAccountFlags() {
        return this.accountFlags;
    }

    public final Long getDsid() {
        return this.dsid;
    }

    public int hashCode() {
        AccountFlags accountFlags = this.accountFlags;
        int iHashCode = (accountFlags == null ? 0 : accountFlags.hashCode()) * 31;
        Long l = this.dsid;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "AccountFlagsStatus(accountFlags=" + this.accountFlags + ", dsid=" + this.dsid + ")";
    }
}
