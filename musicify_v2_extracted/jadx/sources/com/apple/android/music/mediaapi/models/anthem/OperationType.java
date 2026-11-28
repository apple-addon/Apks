package com.apple.android.music.mediaapi.models.anthem;

import Q9.d;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p020ai.k;
import p020ai.l;
import p020ai.m;
import p044bk.c;
import p044bk.h;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationType;", "", "actionType", "", "<init>", "(Ljava/lang/String;II)V", "getActionType", "()I", "RENAME_UPDATE", "ADD", "REMOVE", "MOVE", "REMOVE_ALL", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public enum OperationType {
    RENAME_UPDATE(0),
    ADD(1),
    REMOVE(2),
    MOVE(3),
    REMOVE_ALL(4);

    private final int actionType;
    private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final k<c<Object>> $cachedSerializer$delegate = l.a(m.PUBLICATION, new d(4));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/OperationType;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ c get$cachedSerializer() {
            return (c) OperationType.$cachedSerializer$delegate.getValue();
        }

        public final c<OperationType> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    OperationType(int i10) {
        this.actionType = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ c _init_$_anonymous_() {
        return L0.a.k("com.apple.android.music.mediaapi.models.anthem.OperationType", values());
    }

    public static a<OperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getActionType() {
        return this.actionType;
    }
}
