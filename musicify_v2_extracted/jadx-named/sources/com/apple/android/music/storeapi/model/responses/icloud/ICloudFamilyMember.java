package com.apple.android.music.storeapi.model.responses.icloud;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18529S;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p134G4.C1505A;
import p170I.C2084W;
import p234L0.C3408a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0002]\\Bµ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018B«\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0017\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010 J\u0012\u0010'\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010 J\u0010\u0010)\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b+\u0010*J\u0010\u0010,\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b,\u0010*J\u0010\u0010-\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b-\u0010*J\u0010\u0010.\u001a\u00020\u0013HÆ\u0003¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b0\u00101J¾\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000e2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b2\u00103J\u0010\u00104\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b4\u0010 J\u0010\u00105\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b5\u0010/J\u001a\u00108\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109J'\u0010B\u001a\u00020?2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0001¢\u0006\u0004\b@\u0010AR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010C\u001a\u0004\bD\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010E\u001a\u0004\bF\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010E\u001a\u0004\bG\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010H\u001a\u0004\bI\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bJ\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010E\u001a\u0004\bK\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010E\u001a\u0004\bL\u0010 R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010E\u001a\u0004\bM\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010E\u001a\u0004\bN\u0010 R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010O\u001a\u0004\bP\u0010*\"\u0004\bQ\u0010RR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010O\u001a\u0004\bS\u0010*\"\u0004\bT\u0010RR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0011\u0010O\u001a\u0004\bU\u0010*R\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010O\u001a\u0004\bV\u0010*\"\u0004\bW\u0010RR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010X\u001a\u0004\bY\u0010/R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010Z\u001a\u0004\b[\u00101¨\u0006^"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "Ljava/io/Serializable;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "ageClassification", "", "appleId", "appleIdForPurchases", "", AccountProperties.DSID, "dsidForPurchases", "familyId", AccountProperties.FirstName, AccountProperties.LastName, "originalInvitationEmail", "", "hasParentalPrivileges", "hasAskToBuyEnabled", "hasShareMyLocationEnabled", "hasSharePurchasesEnabled", "", "age", "", "shareMyLocationEnabledFamilyMembers", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;Lfk/k0;)V", "component1", "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "component2", "()Ljava/lang/String;", "component3", "component4", "()J", "component5", "component6", "component7", "component8", "component9", "component10", "()Z", "component11", "component12", "component13", "component14", "()I", "component15", "()Ljava/util/List;", "copy", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;", "getAgeClassification", "Ljava/lang/String;", "getAppleId", "getAppleIdForPurchases", "J", "getDsid", "getDsidForPurchases", "getFamilyId", "getFirstName", "getLastName", "getOriginalInvitationEmail", "Z", "getHasParentalPrivileges", "setHasParentalPrivileges", "(Z)V", "getHasAskToBuyEnabled", "setHasAskToBuyEnabled", "getHasShareMyLocationEnabled", "getHasSharePurchasesEnabled", "setHasSharePurchasesEnabled", "I", "getAge", "Ljava/util/List;", "getShareMyLocationEnabledFamilyMembers", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class ICloudFamilyMember implements Serializable {
    private final int age;
    private final ICloudMemberType ageClassification;
    private final String appleId;
    private final String appleIdForPurchases;
    private final long dsid;
    private final String dsidForPurchases;
    private final String familyId;
    private final String firstName;
    private boolean hasAskToBuyEnabled;
    private boolean hasParentalPrivileges;
    private final boolean hasShareMyLocationEnabled;
    private boolean hasSharePurchasesEnabled;
    private final String lastName;
    private final String originalInvitationEmail;
    private final List<Long> shareMyLocationEnabledFamilyMembers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {C3408a.m5306k("com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType", ICloudMemberType.values()), null, null, null, null, null, null, null, null, null, null, null, null, null, new C18545e(C18529S.f59830a)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ICloudFamilyMember> serializer() {
            return ICloudFamilyMember$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public ICloudFamilyMember() {
        this((ICloudMemberType) null, (String) null, (String) null, 0L, (String) null, (String) null, (String) null, (String) null, (String) null, false, false, false, false, 0, (List) null, 32767, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(ICloudFamilyMember self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.ageClassification != null) {
            output.mo3434Z(serialDesc, 0, interfaceC10091cArr[0], self.ageClassification);
        }
        if (output.mo24452u0(serialDesc) || self.appleId != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.appleId);
        }
        if (output.mo24452u0(serialDesc) || self.appleIdForPurchases != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.appleIdForPurchases);
        }
        if (output.mo24452u0(serialDesc) || self.dsid != 0) {
            output.mo3431S(serialDesc, 3, self.dsid);
        }
        if (output.mo24452u0(serialDesc) || self.dsidForPurchases != null) {
            output.mo3434Z(serialDesc, 4, C18566o0.f59891a, self.dsidForPurchases);
        }
        if (output.mo24452u0(serialDesc) || self.familyId != null) {
            output.mo3434Z(serialDesc, 5, C18566o0.f59891a, self.familyId);
        }
        if (output.mo24452u0(serialDesc) || self.firstName != null) {
            output.mo3434Z(serialDesc, 6, C18566o0.f59891a, self.firstName);
        }
        if (output.mo24452u0(serialDesc) || self.lastName != null) {
            output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.lastName);
        }
        if (output.mo24452u0(serialDesc) || self.originalInvitationEmail != null) {
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.originalInvitationEmail);
        }
        if (output.mo24452u0(serialDesc) || self.hasParentalPrivileges) {
            output.mo3462y(serialDesc, 9, self.hasParentalPrivileges);
        }
        if (output.mo24452u0(serialDesc) || self.hasAskToBuyEnabled) {
            output.mo3462y(serialDesc, 10, self.hasAskToBuyEnabled);
        }
        if (output.mo24452u0(serialDesc) || self.hasShareMyLocationEnabled) {
            output.mo3462y(serialDesc, 11, self.hasShareMyLocationEnabled);
        }
        if (output.mo24452u0(serialDesc) || self.hasSharePurchasesEnabled) {
            output.mo3462y(serialDesc, 12, self.hasSharePurchasesEnabled);
        }
        if (output.mo24452u0(serialDesc) || self.age != 0) {
            output.mo3433Y(13, self.age, serialDesc);
        }
        if (!output.mo24452u0(serialDesc) && self.shareMyLocationEnabledFamilyMembers == null) {
            return;
        }
        output.mo3434Z(serialDesc, 14, interfaceC10091cArr[14], self.shareMyLocationEnabledFamilyMembers);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ICloudMemberType getAgeClassification() {
        return this.ageClassification;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getHasParentalPrivileges() {
        return this.hasParentalPrivileges;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHasAskToBuyEnabled() {
        return this.hasAskToBuyEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getHasShareMyLocationEnabled() {
        return this.hasShareMyLocationEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getHasSharePurchasesEnabled() {
        return this.hasSharePurchasesEnabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getAge() {
        return this.age;
    }

    public final List<Long> component15() {
        return this.shareMyLocationEnabledFamilyMembers;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAppleId() {
        return this.appleId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAppleIdForPurchases() {
        return this.appleIdForPurchases;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDsid() {
        return this.dsid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDsidForPurchases() {
        return this.dsidForPurchases;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFamilyId() {
        return this.familyId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOriginalInvitationEmail() {
        return this.originalInvitationEmail;
    }

    public final ICloudFamilyMember copy(ICloudMemberType ageClassification, String appleId, String appleIdForPurchases, long dsid, String dsidForPurchases, String familyId, String firstName, String lastName, String originalInvitationEmail, boolean hasParentalPrivileges, boolean hasAskToBuyEnabled, boolean hasShareMyLocationEnabled, boolean hasSharePurchasesEnabled, int age, List<Long> shareMyLocationEnabledFamilyMembers) {
        return new ICloudFamilyMember(ageClassification, appleId, appleIdForPurchases, dsid, dsidForPurchases, familyId, firstName, lastName, originalInvitationEmail, hasParentalPrivileges, hasAskToBuyEnabled, hasShareMyLocationEnabled, hasSharePurchasesEnabled, age, shareMyLocationEnabledFamilyMembers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ICloudFamilyMember)) {
            return false;
        }
        ICloudFamilyMember iCloudFamilyMember = (ICloudFamilyMember) other;
        return this.ageClassification == iCloudFamilyMember.ageClassification && C19981l.m26521c(this.appleId, iCloudFamilyMember.appleId) && C19981l.m26521c(this.appleIdForPurchases, iCloudFamilyMember.appleIdForPurchases) && this.dsid == iCloudFamilyMember.dsid && C19981l.m26521c(this.dsidForPurchases, iCloudFamilyMember.dsidForPurchases) && C19981l.m26521c(this.familyId, iCloudFamilyMember.familyId) && C19981l.m26521c(this.firstName, iCloudFamilyMember.firstName) && C19981l.m26521c(this.lastName, iCloudFamilyMember.lastName) && C19981l.m26521c(this.originalInvitationEmail, iCloudFamilyMember.originalInvitationEmail) && this.hasParentalPrivileges == iCloudFamilyMember.hasParentalPrivileges && this.hasAskToBuyEnabled == iCloudFamilyMember.hasAskToBuyEnabled && this.hasShareMyLocationEnabled == iCloudFamilyMember.hasShareMyLocationEnabled && this.hasSharePurchasesEnabled == iCloudFamilyMember.hasSharePurchasesEnabled && this.age == iCloudFamilyMember.age && C19981l.m26521c(this.shareMyLocationEnabledFamilyMembers, iCloudFamilyMember.shareMyLocationEnabledFamilyMembers);
    }

    public final int getAge() {
        return this.age;
    }

    public final ICloudMemberType getAgeClassification() {
        return this.ageClassification;
    }

    public final String getAppleId() {
        return this.appleId;
    }

    public final String getAppleIdForPurchases() {
        return this.appleIdForPurchases;
    }

    public final long getDsid() {
        return this.dsid;
    }

    public final String getDsidForPurchases() {
        return this.dsidForPurchases;
    }

    public final String getFamilyId() {
        return this.familyId;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final boolean getHasAskToBuyEnabled() {
        return this.hasAskToBuyEnabled;
    }

    public final boolean getHasParentalPrivileges() {
        return this.hasParentalPrivileges;
    }

    public final boolean getHasShareMyLocationEnabled() {
        return this.hasShareMyLocationEnabled;
    }

    public final boolean getHasSharePurchasesEnabled() {
        return this.hasSharePurchasesEnabled;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getOriginalInvitationEmail() {
        return this.originalInvitationEmail;
    }

    public final List<Long> getShareMyLocationEnabledFamilyMembers() {
        return this.shareMyLocationEnabledFamilyMembers;
    }

    public int hashCode() {
        ICloudMemberType iCloudMemberType = this.ageClassification;
        int iHashCode = (iCloudMemberType == null ? 0 : iCloudMemberType.hashCode()) * 31;
        String str = this.appleId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.appleIdForPurchases;
        int iM2292b = C1362h.m2292b((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.dsid);
        String str3 = this.dsidForPurchases;
        int iHashCode3 = (iM2292b + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.familyId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.firstName;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lastName;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.originalInvitationEmail;
        int iM3470a = C2084W.m3470a(this.age, C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.hasParentalPrivileges), 31, this.hasAskToBuyEnabled), 31, this.hasShareMyLocationEnabled), 31, this.hasSharePurchasesEnabled), 31);
        List<Long> list = this.shareMyLocationEnabledFamilyMembers;
        return iM3470a + (list != null ? list.hashCode() : 0);
    }

    public final void setHasAskToBuyEnabled(boolean z10) {
        this.hasAskToBuyEnabled = z10;
    }

    public final void setHasParentalPrivileges(boolean z10) {
        this.hasParentalPrivileges = z10;
    }

    public final void setHasSharePurchasesEnabled(boolean z10) {
        this.hasSharePurchasesEnabled = z10;
    }

    public String toString() {
        ICloudMemberType iCloudMemberType = this.ageClassification;
        String str = this.appleId;
        String str2 = this.appleIdForPurchases;
        long j10 = this.dsid;
        String str3 = this.dsidForPurchases;
        String str4 = this.familyId;
        String str5 = this.firstName;
        String str6 = this.lastName;
        String str7 = this.originalInvitationEmail;
        boolean z10 = this.hasParentalPrivileges;
        boolean z11 = this.hasAskToBuyEnabled;
        boolean z12 = this.hasShareMyLocationEnabled;
        boolean z13 = this.hasSharePurchasesEnabled;
        int i10 = this.age;
        List<Long> list = this.shareMyLocationEnabledFamilyMembers;
        StringBuilder sb2 = new StringBuilder("ICloudFamilyMember(ageClassification=");
        sb2.append(iCloudMemberType);
        sb2.append(", appleId=");
        sb2.append(str);
        sb2.append(", appleIdForPurchases=");
        sb2.append(str2);
        sb2.append(", dsid=");
        sb2.append(j10);
        C1505A.m2596c(sb2, ", dsidForPurchases=", str3, ", familyId=", str4);
        C1505A.m2596c(sb2, ", firstName=", str5, ", lastName=", str6);
        sb2.append(", originalInvitationEmail=");
        sb2.append(str7);
        sb2.append(", hasParentalPrivileges=");
        sb2.append(z10);
        sb2.append(", hasAskToBuyEnabled=");
        sb2.append(z11);
        sb2.append(", hasShareMyLocationEnabled=");
        sb2.append(z12);
        sb2.append(", hasSharePurchasesEnabled=");
        sb2.append(z13);
        sb2.append(", age=");
        sb2.append(i10);
        sb2.append(", shareMyLocationEnabledFamilyMembers=");
        sb2.append(list);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ ICloudFamilyMember(int i10, ICloudMemberType iCloudMemberType, String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, boolean z13, int i11, List list, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.ageClassification = null;
        } else {
            this.ageClassification = iCloudMemberType;
        }
        if ((i10 & 2) == 0) {
            this.appleId = null;
        } else {
            this.appleId = str;
        }
        if ((i10 & 4) == 0) {
            this.appleIdForPurchases = null;
        } else {
            this.appleIdForPurchases = str2;
        }
        if ((i10 & 8) == 0) {
            this.dsid = 0L;
        } else {
            this.dsid = j10;
        }
        if ((i10 & 16) == 0) {
            this.dsidForPurchases = null;
        } else {
            this.dsidForPurchases = str3;
        }
        if ((i10 & 32) == 0) {
            this.familyId = null;
        } else {
            this.familyId = str4;
        }
        if ((i10 & 64) == 0) {
            this.firstName = null;
        } else {
            this.firstName = str5;
        }
        if ((i10 & 128) == 0) {
            this.lastName = null;
        } else {
            this.lastName = str6;
        }
        if ((i10 & 256) == 0) {
            this.originalInvitationEmail = null;
        } else {
            this.originalInvitationEmail = str7;
        }
        if ((i10 & 512) == 0) {
            this.hasParentalPrivileges = false;
        } else {
            this.hasParentalPrivileges = z10;
        }
        if ((i10 & 1024) == 0) {
            this.hasAskToBuyEnabled = false;
        } else {
            this.hasAskToBuyEnabled = z11;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.hasShareMyLocationEnabled = false;
        } else {
            this.hasShareMyLocationEnabled = z12;
        }
        if ((i10 & 4096) == 0) {
            this.hasSharePurchasesEnabled = false;
        } else {
            this.hasSharePurchasesEnabled = z13;
        }
        if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0) {
            this.age = 0;
        } else {
            this.age = i11;
        }
        if ((i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
            this.shareMyLocationEnabledFamilyMembers = null;
        } else {
            this.shareMyLocationEnabledFamilyMembers = list;
        }
    }

    public ICloudFamilyMember(ICloudMemberType iCloudMemberType, String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, boolean z13, int i10, List<Long> list) {
        this.ageClassification = iCloudMemberType;
        this.appleId = str;
        this.appleIdForPurchases = str2;
        this.dsid = j10;
        this.dsidForPurchases = str3;
        this.familyId = str4;
        this.firstName = str5;
        this.lastName = str6;
        this.originalInvitationEmail = str7;
        this.hasParentalPrivileges = z10;
        this.hasAskToBuyEnabled = z11;
        this.hasShareMyLocationEnabled = z12;
        this.hasSharePurchasesEnabled = z13;
        this.age = i10;
        this.shareMyLocationEnabledFamilyMembers = list;
    }

    public /* synthetic */ ICloudFamilyMember(ICloudMemberType iCloudMemberType, String str, String str2, long j10, String str3, String str4, String str5, String str6, String str7, boolean z10, boolean z11, boolean z12, boolean z13, int i10, List list, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? null : iCloudMemberType, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? 0L : j10, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : str4, (i11 & 64) != 0 ? null : str5, (i11 & 128) != 0 ? null : str6, (i11 & 256) != 0 ? null : str7, (i11 & 512) != 0 ? false : z10, (i11 & 1024) != 0 ? false : z11, (i11 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z12, (i11 & 4096) != 0 ? false : z13, (i11 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? 0 : i10, (i11 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : list);
    }
}
