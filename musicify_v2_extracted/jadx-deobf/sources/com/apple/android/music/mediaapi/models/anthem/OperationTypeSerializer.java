package com.apple.android.music.mediaapi.models.anthem;

import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;
import p660gk.AbstractC18815j;
import p660gk.AbstractC18817l;
import p660gk.C18818m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;", "Lgk/j;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "<init>", "()V", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class OperationTypeSerializer extends AbstractC18815j<Operation> {
    public static final OperationTypeSerializer INSTANCE = new OperationTypeSerializer();

    private OperationTypeSerializer() {
        super(C19965G.f64588a.mo26494b(Operation.class));
    }

    @Override // p660gk.AbstractC18815j
    public InterfaceC10090b<Operation> selectDeserializer(AbstractC18817l element) {
        C19981l.m26525g(element, "element");
        AbstractC18817l abstractC18817l = (AbstractC18817l) C18818m.m25069k(element).get("action");
        Integer numM25067i = abstractC18817l != null ? C18818m.m25067i(C18818m.m25070l(abstractC18817l)) : null;
        int actionType = OperationType.ADD.getActionType();
        if (numM25067i != null && numM25067i.intValue() == actionType) {
            return AddOperation.INSTANCE.serializer();
        }
        int actionType2 = OperationType.MOVE.getActionType();
        if (numM25067i != null && numM25067i.intValue() == actionType2) {
            return MoveOperation.INSTANCE.serializer();
        }
        int actionType3 = OperationType.REMOVE.getActionType();
        if (numM25067i != null && numM25067i.intValue() == actionType3) {
            return RemoveOperation.INSTANCE.serializer();
        }
        int actionType4 = OperationType.REMOVE_ALL.getActionType();
        if (numM25067i != null && numM25067i.intValue() == actionType4) {
            return RemoveAllOperation.INSTANCE.serializer();
        }
        int actionType5 = OperationType.RENAME_UPDATE.getActionType();
        if (numM25067i != null && numM25067i.intValue() == actionType5) {
            return UpdateOperation.INSTANCE.serializer();
        }
        throw new IllegalStateException(("unknown action type " + numM25067i).toString());
    }
}
