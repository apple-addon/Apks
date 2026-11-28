package com.apple.android.music.mediaapi.models.anthem;

import ek.b;
import fk.C4962e;
import fk.k0;
import fk.o0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p088dk.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B3\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\u00020\u00078\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "Lcom/apple/android/music/mediaapi/models/anthem/Operation;", "", "", "idsList", "<init>", "(Ljava/util/List;)V", "", "seen0", "action", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/List;", "getIdsList", "()Ljava/util/List;", "I", "getAction", "()I", "getAction$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class RemoveAllOperation extends Operation {
    private final int action;
    private final List<String> idsList;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final c<Object>[] $childSerializers = {new C4962e(o0.f58340a), null};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/RemoveAllOperation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<RemoveAllOperation> serializer() {
            return RemoveAllOperation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RemoveAllOperation() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(RemoveAllOperation self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || !l.c(self.idsList, new ArrayList())) {
            output.v(serialDesc, 0, cVarArr[0], self.idsList);
        }
        output.Y(1, self.getAction(), serialDesc);
    }

    @Override // com.apple.android.music.mediaapi.models.anthem.Operation
    public int getAction() {
        return this.action;
    }

    public final List<String> getIdsList() {
        return this.idsList;
    }

    public /* synthetic */ RemoveAllOperation(int i10, List list, int i11, k0 k0Var) {
        super(null);
        this.idsList = (i10 & 1) == 0 ? new ArrayList() : list;
        if ((i10 & 2) == 0) {
            this.action = OperationType.REMOVE_ALL.getActionType();
        } else {
            this.action = i11;
        }
    }

    public /* synthetic */ RemoveAllOperation(List list, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveAllOperation(List<String> idsList) {
        super(null);
        l.g(idsList, "idsList");
        this.idsList = idsList;
        this.action = OperationType.REMOVE_ALL.getActionType();
    }

    public static /* synthetic */ void getAction$annotations() {
    }
}
