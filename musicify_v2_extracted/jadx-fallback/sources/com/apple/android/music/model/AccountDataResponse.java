package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B3\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0003\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\b\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\t\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\n\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/model/AccountDataResponse;", "Lcom/apple/android/music/model/BaseResponse;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "isU18OrCountrysEquivalent", "isRestrictedAccount", "isUnderThirteen", "Lfk/k0;", "serializationConstructorMarker", "(IZZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/AccountDataResponse;Lek/b;Ldk/e;)V", "write$Self", "Z", "()Z", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AccountDataResponse extends com.apple.android.music.model.BaseResponse implements java.io.Serializable {
    public static final com.apple.android.music.model.AccountDataResponse.Companion Companion = null;
    private final boolean isRestrictedAccount;
    private final boolean isU18OrCountrysEquivalent;
    private final boolean isUnderThirteen;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/AccountDataResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/AccountDataResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.AccountDataResponse> serializer() {
                r0 = this;
                com.apple.android.music.model.AccountDataResponse$$serializer r0 = com.apple.android.music.model.AccountDataResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.AccountDataResponse$Companion r0 = new com.apple.android.music.model.AccountDataResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.AccountDataResponse.Companion = r0
            return
    }

    public AccountDataResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AccountDataResponse(int r2, boolean r3, boolean r4, boolean r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.isU18OrCountrysEquivalent = r0
            goto Ld
        Lb:
            r1.isU18OrCountrysEquivalent = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.isRestrictedAccount = r0
            goto L16
        L14:
            r1.isRestrictedAccount = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.isUnderThirteen = r0
            return
        L1d:
            r1.isUnderThirteen = r5
            return
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.AccountDataResponse r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            boolean r0 = r2.isU18OrCountrysEquivalent
            if (r0 == 0) goto L11
        Lb:
            boolean r0 = r2.isU18OrCountrysEquivalent
            r1 = 0
            r3.y(r4, r1, r0)
        L11:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L18
            goto L1c
        L18:
            boolean r0 = r2.isRestrictedAccount
            if (r0 == 0) goto L22
        L1c:
            boolean r0 = r2.isRestrictedAccount
            r1 = 1
            r3.y(r4, r1, r0)
        L22:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L29
            goto L2d
        L29:
            boolean r0 = r2.isUnderThirteen
            if (r0 == 0) goto L33
        L2d:
            boolean r2 = r2.isUnderThirteen
            r0 = 2
            r3.y(r4, r0, r2)
        L33:
            return
    }

    public final boolean isRestrictedAccount() {
            r0 = this;
            boolean r0 = r0.isRestrictedAccount
            return r0
    }

    public final boolean isU18OrCountrysEquivalent() {
            r0 = this;
            boolean r0 = r0.isU18OrCountrysEquivalent
            return r0
    }

    public final boolean isUnderThirteen() {
            r0 = this;
            boolean r0 = r0.isUnderThirteen
            return r0
    }
}
