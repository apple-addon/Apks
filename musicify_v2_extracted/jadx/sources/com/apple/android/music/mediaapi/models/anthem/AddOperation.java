package com.apple.android.music.mediaapi.models.anthem;

import G4.A;
import I.W;
import I3.C1283d;
import J3.B;
import Ji.e;
import com.apple.android.music.playback.BR;
import ek.b;
import fk.J;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002?>B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\f\u0010\rBq\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001fJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\u001fJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b%\u0010\u001fJ\u0012\u0010&\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b&\u0010\u001fJn\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b)\u0010\u001fJ\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010$J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010+HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010\u001fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b4\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b5\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b6\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b8\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b9\u0010\u001fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b:\u0010\u001fR \u0010\u000f\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u000f\u00107\u0012\u0004\b<\u0010=\u001a\u0004\b;\u0010$¨\u0006@"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "contentType", "", "catalogId", "cloudID", "itemUUID", "positionUUID", "positionType", "insertUUID", "type", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "seen0", "action", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "()I", "component7", "component8", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getContentType", "Ljava/lang/String;", "getCatalogId", "getCloudID", "getItemUUID", "getPositionUUID", "I", "getPositionType", "getInsertUUID", "getType", "getAction", "getAction$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class AddOperation extends Operation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int action;
    private final String catalogId;
    private final String cloudID;
    private final Integer contentType;
    private final String insertUUID;
    private final String itemUUID;
    private final int positionType;
    private final String positionUUID;
    private final String type;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/AddOperation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/AddOperation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<AddOperation> serializer() {
            return AddOperation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AddOperation(int i10, Integer num, String str, String str2, String str3, String str4, int i11, String str5, String str6, int i12, k0 k0Var) {
        C5263g c5263g = null;
        if (186 != (i10 & BR.imageAspectRatio)) {
            e.h(i10, BR.imageAspectRatio, AddOperation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        super(c5263g);
        if ((i10 & 1) == 0) {
            this.contentType = null;
        } else {
            this.contentType = num;
        }
        this.catalogId = str;
        if ((i10 & 4) == 0) {
            this.cloudID = null;
        } else {
            this.cloudID = str2;
        }
        this.itemUUID = str3;
        this.positionUUID = str4;
        this.positionType = i11;
        if ((i10 & 64) == 0) {
            this.insertUUID = null;
        } else {
            this.insertUUID = str5;
        }
        this.type = str6;
        if ((i10 & 256) == 0) {
            this.action = OperationType.ADD.getActionType();
        } else {
            this.action = i12;
        }
    }

    public static /* synthetic */ AddOperation copy$default(AddOperation addOperation, Integer num, String str, String str2, String str3, String str4, int i10, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = addOperation.contentType;
        }
        if ((i11 & 2) != 0) {
            str = addOperation.catalogId;
        }
        if ((i11 & 4) != 0) {
            str2 = addOperation.cloudID;
        }
        if ((i11 & 8) != 0) {
            str3 = addOperation.itemUUID;
        }
        if ((i11 & 16) != 0) {
            str4 = addOperation.positionUUID;
        }
        if ((i11 & 32) != 0) {
            i10 = addOperation.positionType;
        }
        if ((i11 & 64) != 0) {
            str5 = addOperation.insertUUID;
        }
        if ((i11 & 128) != 0) {
            str6 = addOperation.type;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        int i12 = i10;
        return addOperation.copy(num, str, str2, str3, str9, i12, str7, str8);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(AddOperation self, b output, p088dk.e serialDesc) {
        if (output.u0(serialDesc) || self.contentType != null) {
            output.Z(serialDesc, 0, J.f58272a, self.contentType);
        }
        o0 o0Var = o0.f58340a;
        output.Z(serialDesc, 1, o0Var, self.catalogId);
        if (output.u0(serialDesc) || self.cloudID != null) {
            output.Z(serialDesc, 2, o0Var, self.cloudID);
        }
        output.Z(serialDesc, 3, o0Var, self.itemUUID);
        output.Z(serialDesc, 4, o0Var, self.positionUUID);
        output.Y(5, self.positionType, serialDesc);
        if (output.u0(serialDesc) || self.insertUUID != null) {
            output.Z(serialDesc, 6, o0Var, self.insertUUID);
        }
        output.Z(serialDesc, 7, o0Var, self.type);
        output.Y(8, self.getAction(), serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getContentType() {
        return this.contentType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCatalogId() {
        return this.catalogId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCloudID() {
        return this.cloudID;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getItemUUID() {
        return this.itemUUID;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPositionUUID() {
        return this.positionUUID;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPositionType() {
        return this.positionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getInsertUUID() {
        return this.insertUUID;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final AddOperation copy(Integer contentType, String catalogId, String cloudID, String itemUUID, String positionUUID, int positionType, String insertUUID, String type) {
        return new AddOperation(contentType, catalogId, cloudID, itemUUID, positionUUID, positionType, insertUUID, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AddOperation)) {
            return false;
        }
        AddOperation addOperation = (AddOperation) other;
        return l.c(this.contentType, addOperation.contentType) && l.c(this.catalogId, addOperation.catalogId) && l.c(this.cloudID, addOperation.cloudID) && l.c(this.itemUUID, addOperation.itemUUID) && l.c(this.positionUUID, addOperation.positionUUID) && this.positionType == addOperation.positionType && l.c(this.insertUUID, addOperation.insertUUID) && l.c(this.type, addOperation.type);
    }

    @Override // com.apple.android.music.mediaapi.models.anthem.Operation
    public int getAction() {
        return this.action;
    }

    public final String getCatalogId() {
        return this.catalogId;
    }

    public final String getCloudID() {
        return this.cloudID;
    }

    public final Integer getContentType() {
        return this.contentType;
    }

    public final String getInsertUUID() {
        return this.insertUUID;
    }

    public final String getItemUUID() {
        return this.itemUUID;
    }

    public final int getPositionType() {
        return this.positionType;
    }

    public final String getPositionUUID() {
        return this.positionUUID;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.contentType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.catalogId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cloudID;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemUUID;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.positionUUID;
        int iA = W.a(this.positionType, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.insertUUID;
        int iHashCode5 = (iA + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.type;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.contentType;
        String str = this.catalogId;
        String str2 = this.cloudID;
        String str3 = this.itemUUID;
        String str4 = this.positionUUID;
        int i10 = this.positionType;
        String str5 = this.insertUUID;
        String str6 = this.type;
        StringBuilder sb2 = new StringBuilder("AddOperation(contentType=");
        sb2.append(num);
        sb2.append(", catalogId=");
        sb2.append(str);
        sb2.append(", cloudID=");
        A.c(sb2, str2, ", itemUUID=", str3, ", positionUUID=");
        B.e(sb2, str4, ", positionType=", i10, ", insertUUID=");
        return C1283d.e(sb2, str5, ", type=", str6, ")");
    }

    public /* synthetic */ AddOperation(Integer num, String str, String str2, String str3, String str4, int i10, String str5, String str6, int i11, C5263g c5263g) {
        this((i11 & 1) != 0 ? null : num, str, (i11 & 4) != 0 ? null : str2, str3, str4, i10, (i11 & 64) != 0 ? null : str5, str6);
    }

    public AddOperation(Integer num, String str, String str2, String str3, String str4, int i10, String str5, String str6) {
        super(null);
        this.contentType = num;
        this.catalogId = str;
        this.cloudID = str2;
        this.itemUUID = str3;
        this.positionUUID = str4;
        this.positionType = i10;
        this.insertUUID = str5;
        this.type = str6;
        this.action = OperationType.ADD.getActionType();
    }

    public static /* synthetic */ void getAction$annotations() {
    }
}
