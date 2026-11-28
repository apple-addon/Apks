package com.apple.android.music.model.notifications;

import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p118F9.C1365k;
import p150H.C1787a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/AccountFlags;", "", "", "identityLastVerified", "verifiedExpirationDate", "<init>", "(JJ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IJJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/AccountFlags;Lek/b;Ldk/e;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "J", "getIdentityLastVerified", "()J", "getVerifiedExpirationDate", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AccountFlags {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long identityLastVerified;
    private final long verifiedExpirationDate;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/AccountFlags$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/AccountFlags;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AccountFlags> serializer() {
            return AccountFlags$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public AccountFlags() {
        this(0L, 0L, 3, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(AccountFlags self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.identityLastVerified != 0) {
            output.mo3431S(serialDesc, 0, self.identityLastVerified);
        }
        if (!output.mo24452u0(serialDesc) && self.verifiedExpirationDate == 0) {
            return;
        }
        output.mo3431S(serialDesc, 1, self.verifiedExpirationDate);
    }

    public final long getIdentityLastVerified() {
        return this.identityLastVerified;
    }

    public final long getVerifiedExpirationDate() {
        return this.verifiedExpirationDate;
    }

    public String toString() {
        return C1365k.m2298b(this.verifiedExpirationDate, ")", C1787a.m3021g(this.identityLastVerified, "AccountFlags(identityLastVerified=", ", verifiedExpirationDate="));
    }

    public /* synthetic */ AccountFlags(int i10, long j10, long j11, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.identityLastVerified = 0L;
        } else {
            this.identityLastVerified = j10;
        }
        if ((i10 & 2) == 0) {
            this.verifiedExpirationDate = 0L;
        } else {
            this.verifiedExpirationDate = j11;
        }
    }

    public AccountFlags(long j10, long j11) {
        this.identityLastVerified = j10;
        this.verifiedExpirationDate = j11;
    }

    public /* synthetic */ AccountFlags(long j10, long j11, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11);
    }
}
