package com.apple.android.music.mediaapi.models.anthem;

import A6.m;
import I.W;
import J3.C;
import Ji.e;
import ek.b;
import fk.k0;
import fk.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBI\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019J:\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b!\u0010\u001cJ\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0019R \u0010\u000b\u001a\u00020\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010*\u0012\u0004\b.\u0010/\u001a\u0004\b-\u0010\u001c¨\u00062"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "itemUUID", "positionUUID", "", "positionType", "insertUUID", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "seen0", "action", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemUUID", "getPositionUUID", "I", "getPositionType", "getInsertUUID", "getAction", "getAction$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final /* data */ class MoveOperation extends Operation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int action;
    private final String insertUUID;
    private final String itemUUID;
    private final int positionType;
    private final String positionUUID;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/MoveOperation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<MoveOperation> serializer() {
            return MoveOperation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MoveOperation(int i10, String str, String str2, int i11, String str3, int i12, k0 k0Var) {
        C5263g c5263g = null;
        if (7 != (i10 & 7)) {
            e.h(i10, 7, MoveOperation$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        super(c5263g);
        this.itemUUID = str;
        this.positionUUID = str2;
        this.positionType = i11;
        if ((i10 & 8) == 0) {
            this.insertUUID = null;
        } else {
            this.insertUUID = str3;
        }
        if ((i10 & 16) == 0) {
            this.action = OperationType.MOVE.getActionType();
        } else {
            this.action = i12;
        }
    }

    public static /* synthetic */ MoveOperation copy$default(MoveOperation moveOperation, String str, String str2, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = moveOperation.itemUUID;
        }
        if ((i11 & 2) != 0) {
            str2 = moveOperation.positionUUID;
        }
        if ((i11 & 4) != 0) {
            i10 = moveOperation.positionType;
        }
        if ((i11 & 8) != 0) {
            str3 = moveOperation.insertUUID;
        }
        return moveOperation.copy(str, str2, i10, str3);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MoveOperation self, b output, p088dk.e serialDesc) {
        output.w0(serialDesc, 0, self.itemUUID);
        output.w0(serialDesc, 1, self.positionUUID);
        output.Y(2, self.positionType, serialDesc);
        if (output.u0(serialDesc) || self.insertUUID != null) {
            output.Z(serialDesc, 3, o0.f58340a, self.insertUUID);
        }
        output.Y(4, self.getAction(), serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getItemUUID() {
        return this.itemUUID;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPositionUUID() {
        return this.positionUUID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPositionType() {
        return this.positionType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInsertUUID() {
        return this.insertUUID;
    }

    public final MoveOperation copy(String itemUUID, String positionUUID, int positionType, String insertUUID) {
        l.g(itemUUID, "itemUUID");
        l.g(positionUUID, "positionUUID");
        return new MoveOperation(itemUUID, positionUUID, positionType, insertUUID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoveOperation)) {
            return false;
        }
        MoveOperation moveOperation = (MoveOperation) other;
        return l.c(this.itemUUID, moveOperation.itemUUID) && l.c(this.positionUUID, moveOperation.positionUUID) && this.positionType == moveOperation.positionType && l.c(this.insertUUID, moveOperation.insertUUID);
    }

    @Override // com.apple.android.music.mediaapi.models.anthem.Operation
    public int getAction() {
        return this.action;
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

    public int hashCode() {
        int iA = W.a(this.positionType, C.a(this.itemUUID.hashCode() * 31, 31, this.positionUUID), 31);
        String str = this.insertUUID;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.itemUUID;
        String str2 = this.positionUUID;
        int i10 = this.positionType;
        String str3 = this.insertUUID;
        StringBuilder sbB = m.b("MoveOperation(itemUUID=", str, ", positionUUID=", str2, ", positionType=");
        sbB.append(i10);
        sbB.append(", insertUUID=");
        sbB.append(str3);
        sbB.append(")");
        return sbB.toString();
    }

    public /* synthetic */ MoveOperation(String str, String str2, int i10, String str3, int i11, C5263g c5263g) {
        this(str, str2, i10, (i11 & 8) != 0 ? null : str3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoveOperation(String itemUUID, String positionUUID, int i10, String str) {
        super(null);
        l.g(itemUUID, "itemUUID");
        l.g(positionUUID, "positionUUID");
        this.itemUUID = itemUUID;
        this.positionUUID = positionUUID;
        this.positionType = i10;
        this.insertUUID = str;
        this.action = OperationType.MOVE.getActionType();
    }

    public static /* synthetic */ void getAction$annotations() {
    }
}
