package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "", "<init>", "()V", "", "seen0", "", "quickActions", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/Edits;", "edits", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getQuickActions", "()Ljava/lang/String;", "setQuickActions", "(Ljava/lang/String;)V", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getEdits", "()Ljava/util/ArrayList;", "setEdits", "(Ljava/util/ArrayList;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class SuggestedEdits {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.anthem.SuggestedEdits.Companion Companion = null;
    private java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> edits;
    private java.lang.String quickActions;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/SuggestedEdits;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.SuggestedEdits> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.SuggestedEdits$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.SuggestedEdits$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.SuggestedEdits$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.SuggestedEdits$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.SuggestedEdits.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.anthem.Edits$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.Edits$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.anthem.SuggestedEdits.$childSerializers = r2
            return
    }

    public SuggestedEdits() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ SuggestedEdits(int r2, java.lang.String r3, java.util.ArrayList r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.quickActions = r0
            goto Ld
        Lb:
            r1.quickActions = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.edits = r0
            return
        L14:
            r1.edits = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.SuggestedEdits.$childSerializers
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.SuggestedEdits r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.SuggestedEdits.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.quickActions
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.quickActions
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r1 = r4.edits
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r4 = r4.edits
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> getEdits() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r0 = r0.edits
            return r0
    }

    public final java.lang.String getQuickActions() {
            r0 = this;
            java.lang.String r0 = r0.quickActions
            return r0
    }

    public final void setEdits(java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.Edits> r1) {
            r0 = this;
            r0.edits = r1
            return
    }

    public final void setQuickActions(java.lang.String r1) {
            r0 = this;
            r0.quickActions = r1
            return
    }
}
