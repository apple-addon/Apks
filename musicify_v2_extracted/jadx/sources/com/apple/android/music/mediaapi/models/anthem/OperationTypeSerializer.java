package com.apple.android.music.mediaapi.models.anthem;

import gk.j;
import gk.l;
import gk.m;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import p044bk.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;", "Lgk/j;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "<init>", "()V", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperationTypeSerializer extends j<Operation> {
    public static final OperationTypeSerializer INSTANCE = new OperationTypeSerializer();

    private OperationTypeSerializer() {
        super(G.f62970a.b(Operation.class));
    }

    @Override // gk.j
    public b<Operation> selectDeserializer(l element) {
        kotlin.jvm.internal.l.g(element, "element");
        l lVar = (l) m.k(element).get("action");
        Integer numI = lVar != null ? m.i(m.l(lVar)) : null;
        int actionType = OperationType.ADD.getActionType();
        if (numI != null && numI.intValue() == actionType) {
            return AddOperation.INSTANCE.serializer();
        }
        int actionType2 = OperationType.MOVE.getActionType();
        if (numI != null && numI.intValue() == actionType2) {
            return MoveOperation.INSTANCE.serializer();
        }
        int actionType3 = OperationType.REMOVE.getActionType();
        if (numI != null && numI.intValue() == actionType3) {
            return RemoveOperation.INSTANCE.serializer();
        }
        int actionType4 = OperationType.REMOVE_ALL.getActionType();
        if (numI != null && numI.intValue() == actionType4) {
            return RemoveAllOperation.INSTANCE.serializer();
        }
        int actionType5 = OperationType.RENAME_UPDATE.getActionType();
        if (numI != null && numI.intValue() == actionType5) {
            return UpdateOperation.INSTANCE.serializer();
        }
        throw new IllegalStateException(("unknown action type " + numI).toString());
    }
}
