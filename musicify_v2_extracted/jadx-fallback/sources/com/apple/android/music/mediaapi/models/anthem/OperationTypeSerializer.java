package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationTypeSerializer;", "Lgk/j;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "<init>", "()V", "Lgk/l;", "element", "Lbk/b;", "selectDeserializer", "(Lgk/l;)Lbk/b;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OperationTypeSerializer extends gk.j<com.apple.android.music.mediaapi.models.anthem.Operation> {
    public static final com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer INSTANCE = null;

    static {
            com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer r0 = new com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.anthem.OperationTypeSerializer.INSTANCE = r0
            return
    }

    private OperationTypeSerializer() {
            r2 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.anthem.Operation> r1 = com.apple.android.music.mediaapi.models.anthem.Operation.class
            vi.d r0 = r0.b(r1)
            r2.<init>(r0)
            return
    }

    @Override // gk.j
    public p044bk.b<com.apple.android.music.mediaapi.models.anthem.Operation> selectDeserializer(gk.l r3) {
            r2 = this;
            java.lang.String r2 = "element"
            kotlin.jvm.internal.l.g(r3, r2)
            gk.y r2 = gk.m.k(r3)
            java.lang.String r3 = "action"
            java.lang.Object r2 = r2.get(r3)
            gk.l r2 = (gk.l) r2
            if (r2 == 0) goto L1c
            gk.B r2 = gk.m.l(r2)
            java.lang.Integer r2 = gk.m.i(r2)
            goto L1d
        L1c:
            r2 = 0
        L1d:
            com.apple.android.music.mediaapi.models.anthem.OperationType r3 = com.apple.android.music.mediaapi.models.anthem.OperationType.ADD
            int r3 = r3.getActionType()
            if (r2 != 0) goto L26
            goto L33
        L26:
            int r0 = r2.intValue()
            if (r0 != r3) goto L33
            com.apple.android.music.mediaapi.models.anthem.AddOperation$Companion r2 = com.apple.android.music.mediaapi.models.anthem.AddOperation.Companion
            bk.c r2 = r2.serializer()
            return r2
        L33:
            com.apple.android.music.mediaapi.models.anthem.OperationType r3 = com.apple.android.music.mediaapi.models.anthem.OperationType.MOVE
            int r3 = r3.getActionType()
            if (r2 != 0) goto L3c
            goto L49
        L3c:
            int r0 = r2.intValue()
            if (r0 != r3) goto L49
            com.apple.android.music.mediaapi.models.anthem.MoveOperation$Companion r2 = com.apple.android.music.mediaapi.models.anthem.MoveOperation.Companion
            bk.c r2 = r2.serializer()
            return r2
        L49:
            com.apple.android.music.mediaapi.models.anthem.OperationType r3 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE
            int r3 = r3.getActionType()
            if (r2 != 0) goto L52
            goto L5f
        L52:
            int r0 = r2.intValue()
            if (r0 != r3) goto L5f
            com.apple.android.music.mediaapi.models.anthem.RemoveOperation$Companion r2 = com.apple.android.music.mediaapi.models.anthem.RemoveOperation.Companion
            bk.c r2 = r2.serializer()
            return r2
        L5f:
            com.apple.android.music.mediaapi.models.anthem.OperationType r3 = com.apple.android.music.mediaapi.models.anthem.OperationType.REMOVE_ALL
            int r3 = r3.getActionType()
            if (r2 != 0) goto L68
            goto L75
        L68:
            int r0 = r2.intValue()
            if (r0 != r3) goto L75
            com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation$Companion r2 = com.apple.android.music.mediaapi.models.anthem.RemoveAllOperation.Companion
            bk.c r2 = r2.serializer()
            return r2
        L75:
            com.apple.android.music.mediaapi.models.anthem.OperationType r3 = com.apple.android.music.mediaapi.models.anthem.OperationType.RENAME_UPDATE
            int r3 = r3.getActionType()
            if (r2 == 0) goto L8a
            int r0 = r2.intValue()
            if (r0 != r3) goto L8a
            com.apple.android.music.mediaapi.models.anthem.UpdateOperation$Companion r2 = com.apple.android.music.mediaapi.models.anthem.UpdateOperation.Companion
            bk.c r2 = r2.serializer()
            return r2
        L8a:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "unknown action type "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }
}
