package com.apple.android.music.storeapi.model.responses.icloud;

import android.os.Parcel;
import com.google.gson.annotations.SerializedName;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.-B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006B_\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0002\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u0004\u0018\u00010\t¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b$\u0010!J\u0015\u0010%\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b¢\u0006\u0004\b'\u0010&J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010(R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\n\u0010)R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010*R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010+R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u001e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010*R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010,¨\u0006/"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "seen0", "", "etag", "", "members", "", "organizer", "familyId", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;", "familyMembers", "", "isMemberOfFamily", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;JLjava/lang/String;Ljava/util/List;ZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Lek/b;Ldk/e;)V", "write$Self", "getFamilyId", "()Ljava/lang/String;", "getOrganizer", "()J", "getEtag", "getMembers", "()Ljava/util/List;", "getFamilyMembers", "()Z", "Ljava/lang/String;", "Ljava/util/List;", "J", "Z", "Companion", "$serializer", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class ICloudFamily extends ICloudBaseResponse {

    @SerializedName("etag")
    private String etag;

    @SerializedName("familyId")
    private String familyId;

    @SerializedName("familyMembers")
    private List<ICloudFamilyMember> familyMembers;

    @SerializedName("isMemberOfFamily")
    private boolean isMemberOfFamily;

    @SerializedName("members")
    private List<String> members;

    @SerializedName("organizer")
    private long organizer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18545e(C18566o0.f59891a), null, null, new C18545e(ICloudFamilyMember$$serializer.INSTANCE), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;", "serializer", "()Lbk/c;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ICloudFamily> serializer() {
            return ICloudFamily$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ ICloudFamily(int i10, String str, List list, long j10, String str2, List list2, boolean z10, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.etag = null;
        } else {
            this.etag = str;
        }
        if ((i10 & 2) == 0) {
            this.members = null;
        } else {
            this.members = list;
        }
        if ((i10 & 4) == 0) {
            this.organizer = 0L;
        } else {
            this.organizer = j10;
        }
        if ((i10 & 8) == 0) {
            this.familyId = null;
        } else {
            this.familyId = str2;
        }
        if ((i10 & 16) == 0) {
            this.familyMembers = null;
        } else {
            this.familyMembers = list2;
        }
        if ((i10 & 32) == 0) {
            this.isMemberOfFamily = false;
        } else {
            this.isMemberOfFamily = z10;
        }
    }

    public static final /* synthetic */ void write$Self$StoreApi_musicRelease(ICloudFamily self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.etag != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.etag);
        }
        if (output.mo24452u0(serialDesc) || self.members != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.members);
        }
        if (output.mo24452u0(serialDesc) || self.organizer != 0) {
            output.mo3431S(serialDesc, 2, self.organizer);
        }
        if (output.mo24452u0(serialDesc) || self.familyId != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.familyId);
        }
        if (output.mo24452u0(serialDesc) || self.familyMembers != null) {
            output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.familyMembers);
        }
        if (output.mo24452u0(serialDesc) || self.isMemberOfFamily) {
            output.mo3462y(serialDesc, 5, self.isMemberOfFamily);
        }
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getFamilyId() {
        return this.familyId;
    }

    public final List<ICloudFamilyMember> getFamilyMembers() {
        return this.familyMembers;
    }

    public final List<String> getMembers() {
        return this.members;
    }

    public final long getOrganizer() {
        return this.organizer;
    }

    /* JADX INFO: renamed from: isMemberOfFamily, reason: from getter */
    public final boolean getIsMemberOfFamily() {
        return this.isMemberOfFamily;
    }

    public ICloudFamily() {
    }

    public ICloudFamily(Parcel parcel) {
        C19981l.m26525g(parcel, "parcel");
        this.etag = parcel.readString();
        this.members = parcel.createStringArrayList();
        this.organizer = parcel.readLong();
        this.familyId = parcel.readString();
        this.isMemberOfFamily = parcel.readByte() != 0;
        setStatus(parcel.readInt());
        setStatusMessage(parcel.readString());
    }
}
