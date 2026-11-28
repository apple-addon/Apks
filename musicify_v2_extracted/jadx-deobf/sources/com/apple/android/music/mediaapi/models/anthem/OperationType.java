package com.apple.android.music.mediaapi.models.anthem;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p234L0.C3408a;
import p345Q9.C4760d;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationType;", "", "actionType", "", "<init>", "(Ljava/lang/String;II)V", "getActionType", "()I", "RENAME_UPDATE", "ADD", "REMOVE", "MOVE", "REMOVE_ALL", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public enum OperationType {
    RENAME_UPDATE(0),
    ADD(1),
    REMOVE(2),
    MOVE(3),
    REMOVE_ALL(4);

    private final int actionType;
    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C4760d(4));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/OperationType$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/OperationType;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
            return (InterfaceC10091c) OperationType.$cachedSerializer$delegate.getValue();
        }

        public final InterfaceC10091c<OperationType> serializer() {
            return get$cachedSerializer();
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    OperationType(int i10) {
        this.actionType = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC10091c _init_$_anonymous_() {
        return C3408a.m5306k("com.apple.android.music.mediaapi.models.anthem.OperationType", values());
    }

    public static InterfaceC18961a<OperationType> getEntries() {
        return $ENTRIES;
    }

    public final int getActionType() {
        return this.actionType;
    }
}
