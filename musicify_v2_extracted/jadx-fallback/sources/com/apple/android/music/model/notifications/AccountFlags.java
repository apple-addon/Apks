package com.apple.android.music.model.notifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/model/notifications/AccountFlags;", "", "", "identityLastVerified", "verifiedExpirationDate", "<init>", "(JJ)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IJJLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/AccountFlags;Lek/b;Ldk/e;)V", "write$Self", "", "toString", "()Ljava/lang/String;", "J", "getIdentityLastVerified", "()J", "getVerifiedExpirationDate", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AccountFlags {
    public static final com.apple.android.music.model.notifications.AccountFlags.Companion Companion = null;
    private final long identityLastVerified;
    private final long verifiedExpirationDate;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/AccountFlags$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/AccountFlags;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.model.notifications.AccountFlags> serializer() {
                r0 = this;
                com.apple.android.music.model.notifications.AccountFlags$$serializer r0 = com.apple.android.music.model.notifications.AccountFlags$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.notifications.AccountFlags$Companion r0 = new com.apple.android.music.model.notifications.AccountFlags$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.notifications.AccountFlags.Companion = r0
            return
    }

    public AccountFlags() {
            r7 = this;
            r5 = 3
            r6 = 0
            r1 = 0
            r3 = 0
            r0 = r7
            r0.<init>(r1, r3, r5, r6)
            return
    }

    public /* synthetic */ AccountFlags(int r3, long r4, long r6, fk.k0 r8) {
            r2 = this;
            r2.<init>()
            r8 = r3 & 1
            r0 = 0
            if (r8 != 0) goto Lc
            r2.identityLastVerified = r0
            goto Le
        Lc:
            r2.identityLastVerified = r4
        Le:
            r3 = r3 & 2
            if (r3 != 0) goto L15
            r2.verifiedExpirationDate = r0
            return
        L15:
            r2.verifiedExpirationDate = r6
            return
    }

    public AccountFlags(long r1, long r3) {
            r0 = this;
            r0.<init>()
            r0.identityLastVerified = r1
            r0.verifiedExpirationDate = r3
            return
    }

    public /* synthetic */ AccountFlags(long r3, long r5, int r7, kotlin.jvm.internal.C5263g r8) {
            r2 = this;
            r8 = r7 & 1
            r0 = 0
            if (r8 == 0) goto L7
            r3 = r0
        L7:
            r7 = r7 & 2
            if (r7 == 0) goto Lc
            r5 = r0
        Lc:
            r2.<init>(r3, r5)
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.notifications.AccountFlags r5, ek.b r6, p088dk.e r7) {
            boolean r0 = r6.u0(r7)
            r1 = 0
            if (r0 == 0) goto L9
            goto Lf
        L9:
            long r3 = r5.identityLastVerified
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L15
        Lf:
            long r3 = r5.identityLastVerified
            r0 = 0
            r6.S(r7, r0, r3)
        L15:
            boolean r0 = r6.u0(r7)
            if (r0 == 0) goto L1c
            goto L22
        L1c:
            long r3 = r5.verifiedExpirationDate
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L28
        L22:
            long r0 = r5.verifiedExpirationDate
            r5 = 1
            r6.S(r7, r5, r0)
        L28:
            return
    }

    public final long getIdentityLastVerified() {
            r2 = this;
            long r0 = r2.identityLastVerified
            return r0
    }

    public final long getVerifiedExpirationDate() {
            r2 = this;
            long r0 = r2.verifiedExpirationDate
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            long r0 = r5.identityLastVerified
            long r2 = r5.verifiedExpirationDate
            java.lang.String r5 = "AccountFlags(identityLastVerified="
            java.lang.String r4 = ", verifiedExpirationDate="
            java.lang.StringBuilder r5 = H.C1151a.g(r0, r5, r4)
            java.lang.String r0 = ")"
            java.lang.String r5 = F9.k.b(r2, r0, r5)
            return r5
    }
}
