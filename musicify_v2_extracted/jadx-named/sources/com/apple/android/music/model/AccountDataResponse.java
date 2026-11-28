package com.apple.android.music.model;

import dk.InterfaceC18177e;
import fk.C18558k0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0003\u0010\u0004B3\b\u0010\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0003\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\b\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\t\u0010\u0018R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\n\u0010\u0018¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/model/AccountDataResponse;", "Lcom/apple/android/music/model/BaseResponse;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "isU18OrCountrysEquivalent", "isRestrictedAccount", "isUnderThirteen", "Lfk/k0;", "serializationConstructorMarker", "(IZZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/AccountDataResponse;Lek/b;Ldk/e;)V", "write$Self", "Z", "()Z", "Companion", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class AccountDataResponse extends BaseResponse implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isRestrictedAccount;
    private final boolean isU18OrCountrysEquivalent;
    private final boolean isUnderThirteen;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/AccountDataResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/AccountDataResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<AccountDataResponse> serializer() {
            return AccountDataResponse$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ AccountDataResponse(int i10, boolean z10, boolean z11, boolean z12, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.isU18OrCountrysEquivalent = false;
        } else {
            this.isU18OrCountrysEquivalent = z10;
        }
        if ((i10 & 2) == 0) {
            this.isRestrictedAccount = false;
        } else {
            this.isRestrictedAccount = z11;
        }
        if ((i10 & 4) == 0) {
            this.isUnderThirteen = false;
        } else {
            this.isUnderThirteen = z12;
        }
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(AccountDataResponse self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.isU18OrCountrysEquivalent) {
            output.mo3462y(serialDesc, 0, self.isU18OrCountrysEquivalent);
        }
        if (output.mo24452u0(serialDesc) || self.isRestrictedAccount) {
            output.mo3462y(serialDesc, 1, self.isRestrictedAccount);
        }
        if (output.mo24452u0(serialDesc) || self.isUnderThirteen) {
            output.mo3462y(serialDesc, 2, self.isUnderThirteen);
        }
    }

    /* JADX INFO: renamed from: isRestrictedAccount, reason: from getter */
    public final boolean getIsRestrictedAccount() {
        return this.isRestrictedAccount;
    }

    /* JADX INFO: renamed from: isU18OrCountrysEquivalent, reason: from getter */
    public final boolean getIsU18OrCountrysEquivalent() {
        return this.isU18OrCountrysEquivalent;
    }

    /* JADX INFO: renamed from: isUnderThirteen, reason: from getter */
    public final boolean getIsUnderThirteen() {
        return this.isUnderThirteen;
    }

    public AccountDataResponse() {
    }
}
