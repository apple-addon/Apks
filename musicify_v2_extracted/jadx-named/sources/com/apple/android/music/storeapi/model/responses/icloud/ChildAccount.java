package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p006A6.C0087m;
import p134G4.C1505A;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b&\b\u0007\u0018\u0000 F2\u00020\u0001:\u0002GFB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BÁ\u0001\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0002\u0010\u001cJ'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\"2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0007\u0010,\u0012\u0004\b-\u0010\u0003R\u001e\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\b\u0010,\u0012\u0004\b.\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\t\u0010,\u0012\u0004\b/\u0010\u0003R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010,\u0012\u0004\b0\u0010\u0003R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010,\u0012\u0004\b1\u0010\u0003R\u001e\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\f\u0010,\u0012\u0004\b2\u0010\u0003R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\r\u0010,\u0012\u0004\b3\u0010\u0003R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000e\u0010,\u0012\u0004\b4\u0010\u0003R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u000f\u0010,\u0012\u0004\b5\u0010\u0003R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0010\u0010,\u0012\u0004\b6\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0011\u0010,\u0012\u0004\b7\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0012\u0010,\u0012\u0004\b8\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0014\u00109\u0012\u0004\b:\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0015\u00109\u0012\u0004\b;\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010,\u0012\u0004\b<\u0010\u0003R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010=\u0012\u0004\bB\u0010\u0003\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR(\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010=\u0012\u0004\bD\u0010\u0003\u001a\u0004\b\u0019\u0010?\"\u0004\bC\u0010AR\u0011\u0010E\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bE\u0010?¨\u0006H"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "appleId", "password", AccountProperties.FirstName, AccountProperties.LastName, "birthday", "securityQuestionSelector1", "securityAnswerField1", "securityQuestionSelector2", "securityAnswerField2", "securityQuestionSelector3", "securityAnswerField3", "tosVersion", "", "iTunesTosVersion", "parentalConsentTermsVersion", "securityToken", "", "shareMyLocationEnabledDefault", "isAskToBuy", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lek/b;Ldk/e;)V", "write$Self", "setiTunesTosVersion", "(Ljava/lang/Long;)V", "getiTunesTosVersion", "()Ljava/lang/Long;", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getAppleId$annotations", "getPassword$annotations", "getFirstName$annotations", "getLastName$annotations", "getBirthday$annotations", "getSecurityQuestionSelector1$annotations", "getSecurityAnswerField1$annotations", "getSecurityQuestionSelector2$annotations", "getSecurityAnswerField2$annotations", "getSecurityQuestionSelector3$annotations", "getSecurityAnswerField3$annotations", "getTosVersion$annotations", "Ljava/lang/Long;", "getITunesTosVersion$annotations", "getParentalConsentTermsVersion$annotations", "getSecurityToken$annotations", "Z", "getShareMyLocationEnabledDefault", "()Z", "setShareMyLocationEnabledDefault", "(Z)V", "getShareMyLocationEnabledDefault$annotations", "setAskToBuy", "isAskToBuy$annotations", "isUnder13", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class ChildAccount implements Serializable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public String appleId;
    public String birthday;
    public String firstName;
    private Long iTunesTosVersion;
    private boolean isAskToBuy;
    public String lastName;
    public Long parentalConsentTermsVersion;
    public String password;
    public String securityAnswerField1;
    public String securityAnswerField2;
    public String securityAnswerField3;
    public String securityQuestionSelector1;
    public String securityQuestionSelector2;
    public String securityQuestionSelector3;
    public String securityToken;
    private boolean shareMyLocationEnabledDefault;
    public String tosVersion;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ChildAccount> serializer() {
            return ChildAccount$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ChildAccount() {
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(ChildAccount self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.appleId != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.appleId);
        }
        if (output.mo24452u0(serialDesc) || self.password != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.password);
        }
        if (output.mo24452u0(serialDesc) || self.firstName != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.firstName);
        }
        if (output.mo24452u0(serialDesc) || self.lastName != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.lastName);
        }
        if (output.mo24452u0(serialDesc) || self.birthday != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.birthday);
        }
        if (output.mo24452u0(serialDesc) || self.securityQuestionSelector1 != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.securityQuestionSelector1);
        }
        if (output.mo24452u0(serialDesc) || self.securityAnswerField1 != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.securityAnswerField1);
        }
        if (output.mo24452u0(serialDesc) || self.securityQuestionSelector2 != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.securityQuestionSelector2);
        }
        if (output.mo24452u0(serialDesc) || self.securityAnswerField2 != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.securityAnswerField2);
        }
        if (output.mo24452u0(serialDesc) || self.securityQuestionSelector3 != null) {
            output.mo3434Z(serialDesc, 9, C18566o0.f59891a, self.securityQuestionSelector3);
        }
        if (output.mo24452u0(serialDesc) || self.securityAnswerField3 != null) {
            output.mo3434Z(serialDesc, 10, C18566o0.f59891a, self.securityAnswerField3);
        }
        if (output.mo24452u0(serialDesc) || self.tosVersion != null) {
            output.mo3434Z(serialDesc, 11, C18566o0.f59891a, self.tosVersion);
        }
        if (output.mo24452u0(serialDesc) || self.iTunesTosVersion != null) {
            output.mo3434Z(serialDesc, 12, C18529S.f59830a, self.iTunesTosVersion);
        }
        if (output.mo24452u0(serialDesc) || self.parentalConsentTermsVersion != null) {
            output.mo3434Z(serialDesc, 13, C18529S.f59830a, self.parentalConsentTermsVersion);
        }
        if (output.mo24452u0(serialDesc) || self.securityToken != null) {
            output.mo3434Z(serialDesc, 14, C18566o0.f59891a, self.securityToken);
        }
        if (output.mo24452u0(serialDesc) || self.shareMyLocationEnabledDefault) {
            output.mo3462y(serialDesc, 15, self.shareMyLocationEnabledDefault);
        }
        if (output.mo24452u0(serialDesc) || self.isAskToBuy) {
            output.mo3462y(serialDesc, 16, self.isAskToBuy);
        }
    }

    public final boolean getShareMyLocationEnabledDefault() {
        return this.shareMyLocationEnabledDefault;
    }

    /* JADX INFO: renamed from: getiTunesTosVersion, reason: from getter */
    public final Long getITunesTosVersion() {
        return this.iTunesTosVersion;
    }

    /* JADX INFO: renamed from: isAskToBuy, reason: from getter */
    public final boolean getIsAskToBuy() {
        return this.isAskToBuy;
    }

    public final boolean isUnder13() {
        return true;
    }

    public final void setAskToBuy(boolean z10) {
        this.isAskToBuy = z10;
    }

    public final void setShareMyLocationEnabledDefault(boolean z10) {
        this.shareMyLocationEnabledDefault = z10;
    }

    public final void setiTunesTosVersion(Long iTunesTosVersion) {
        this.iTunesTosVersion = iTunesTosVersion;
    }

    public String toString() {
        String str = this.appleId;
        String str2 = this.password;
        String str3 = this.firstName;
        String str4 = this.lastName;
        String str5 = this.birthday;
        String str6 = this.securityQuestionSelector1;
        String str7 = this.securityAnswerField1;
        String str8 = this.securityQuestionSelector2;
        String str9 = this.securityAnswerField2;
        String str10 = this.securityQuestionSelector3;
        String str11 = this.securityAnswerField3;
        String str12 = this.tosVersion;
        Long l = this.iTunesTosVersion;
        Long l10 = this.parentalConsentTermsVersion;
        String str13 = this.securityToken;
        boolean z10 = this.shareMyLocationEnabledDefault;
        boolean z11 = this.isAskToBuy;
        boolean zIsUnder13 = isUnder13();
        StringBuilder sbM226b = C0087m.m226b("ChildAccount(appleId=", str, ", password=", str2, ", firstName=");
        C1505A.m2596c(sbM226b, str3, ", lastName=", str4, ", birthday=");
        C1505A.m2596c(sbM226b, str5, ", securityQuestionSelector1=", str6, ", securityAnswerField1=");
        C1505A.m2596c(sbM226b, str7, ", securityQuestionSelector2=", str8, ", securityAnswerField2=");
        C1505A.m2596c(sbM226b, str9, ", securityQuestionSelector3=", str10, ", securityAnswerField3=");
        C1505A.m2596c(sbM226b, str11, ", tosVersion=", str12, ", iTunesTosVersion=");
        sbM226b.append(l);
        sbM226b.append(", parentalConsentTermsVersion=");
        sbM226b.append(l10);
        sbM226b.append(", securityToken=");
        sbM226b.append(str13);
        sbM226b.append(", shareMyLocationEnabledDefault=");
        sbM226b.append(z10);
        sbM226b.append(", isAskToBuy=");
        sbM226b.append(z11);
        sbM226b.append(", isUnder13=");
        sbM226b.append(zIsUnder13);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ ChildAccount(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Long l, Long l10, String str13, boolean z10, boolean z11, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.appleId = null;
        } else {
            this.appleId = str;
        }
        if ((i10 & 2) == 0) {
            this.password = null;
        } else {
            this.password = str2;
        }
        if ((i10 & 4) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str3;
        }
        if ((i10 & 8) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str4;
        }
        if ((i10 & 16) == 0) {
            this.birthday = null;
        } else {
            this.birthday = str5;
        }
        if ((i10 & 32) == 0) {
            this.securityQuestionSelector1 = null;
        } else {
            this.securityQuestionSelector1 = str6;
        }
        if ((i10 & 64) == 0) {
            this.securityAnswerField1 = null;
        } else {
            this.securityAnswerField1 = str7;
        }
        if ((i10 & 128) == 0) {
            this.securityQuestionSelector2 = null;
        } else {
            this.securityQuestionSelector2 = str8;
        }
        if ((i10 & 256) == 0) {
            this.securityAnswerField2 = null;
        } else {
            this.securityAnswerField2 = str9;
        }
        if ((i10 & 512) == 0) {
            this.securityQuestionSelector3 = null;
        } else {
            this.securityQuestionSelector3 = str10;
        }
        if ((i10 & 1024) == 0) {
            this.securityAnswerField3 = null;
        } else {
            this.securityAnswerField3 = str11;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.tosVersion = null;
        } else {
            this.tosVersion = str12;
        }
        if ((i10 & 4096) == 0) {
            this.iTunesTosVersion = null;
        } else {
            this.iTunesTosVersion = l;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.parentalConsentTermsVersion = null;
        } else {
            this.parentalConsentTermsVersion = l10;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.securityToken = null;
        } else {
            this.securityToken = str13;
        }
        if ((32768 & i10) == 0) {
            this.shareMyLocationEnabledDefault = false;
        } else {
            this.shareMyLocationEnabledDefault = z10;
        }
        if ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == 0) {
            this.isAskToBuy = false;
        } else {
            this.isAskToBuy = z11;
        }
    }

    public static /* synthetic */ void getAppleId$annotations() {
    }

    public static /* synthetic */ void getBirthday$annotations() {
    }

    public static /* synthetic */ void getFirstName$annotations() {
    }

    private static /* synthetic */ void getITunesTosVersion$annotations() {
    }

    public static /* synthetic */ void getLastName$annotations() {
    }

    public static /* synthetic */ void getParentalConsentTermsVersion$annotations() {
    }

    public static /* synthetic */ void getPassword$annotations() {
    }

    public static /* synthetic */ void getSecurityAnswerField1$annotations() {
    }

    public static /* synthetic */ void getSecurityAnswerField2$annotations() {
    }

    public static /* synthetic */ void getSecurityAnswerField3$annotations() {
    }

    public static /* synthetic */ void getSecurityQuestionSelector1$annotations() {
    }

    public static /* synthetic */ void getSecurityQuestionSelector2$annotations() {
    }

    public static /* synthetic */ void getSecurityQuestionSelector3$annotations() {
    }

    public static /* synthetic */ void getSecurityToken$annotations() {
    }

    public static /* synthetic */ void getShareMyLocationEnabledDefault$annotations() {
    }

    public static /* synthetic */ void getTosVersion$annotations() {
    }

    public static /* synthetic */ void isAskToBuy$annotations() {
    }
}
