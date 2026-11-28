package com.apple.android.music.mediaapi.models.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "", "<init>", "(Ljava/lang/String;I)V", "start", "close", "review", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final enum ProgressAction extends java.lang.Enum<com.apple.android.music.mediaapi.models.mli.ProgressAction> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.mediaapi.models.mli.ProgressAction[] $VALUES = null;
    private static final p020ai.k<p044bk.c<java.lang.Object>> $cachedSerializer$delegate = null;
    public static final com.apple.android.music.mediaapi.models.mli.ProgressAction.Companion Companion = null;
    public static final com.apple.android.music.mediaapi.models.mli.ProgressAction close = null;
    public static final com.apple.android.music.mediaapi.models.mli.ProgressAction review = null;
    public static final com.apple.android.music.mediaapi.models.mli.ProgressAction start = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/ProgressAction$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        private final /* synthetic */ p044bk.c get$cachedSerializer() {
                r0 = this;
                ai.k r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.access$get$cachedSerializer$delegate$cp()
                java.lang.Object r0 = r0.getValue()
                bk.c r0 = (p044bk.c) r0
                return r0
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.mli.ProgressAction> serializer() {
                r0 = this;
                bk.c r0 = r0.get$cachedSerializer()
                return r0
        }
    }

    private static final /* synthetic */ com.apple.android.music.mediaapi.models.mli.ProgressAction[] $values() {
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.start
            com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = com.apple.android.music.mediaapi.models.mli.ProgressAction.close
            com.apple.android.music.mediaapi.models.mli.ProgressAction r2 = com.apple.android.music.mediaapi.models.mli.ProgressAction.review
            com.apple.android.music.mediaapi.models.mli.ProgressAction[] r0 = new com.apple.android.music.mediaapi.models.mli.ProgressAction[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = new com.apple.android.music.mediaapi.models.mli.ProgressAction
            java.lang.String r1 = "start"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.start = r0
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = new com.apple.android.music.mediaapi.models.mli.ProgressAction
            java.lang.String r1 = "close"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.close = r0
            com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = new com.apple.android.music.mediaapi.models.mli.ProgressAction
            java.lang.String r1 = "review"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.review = r0
            com.apple.android.music.mediaapi.models.mli.ProgressAction[] r0 = $values()
            com.apple.android.music.mediaapi.models.mli.ProgressAction.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.$ENTRIES = r0
            com.apple.android.music.mediaapi.models.mli.ProgressAction$Companion r0 = new com.apple.android.music.mediaapi.models.mli.ProgressAction$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.Companion = r0
            ai.m r0 = p020ai.m.PUBLICATION
            Ba.k0 r1 = new Ba.k0
            r2 = 5
            r1.<init>(r2)
            ai.k r0 = p020ai.l.a(r0, r1)
            com.apple.android.music.mediaapi.models.mli.ProgressAction.$cachedSerializer$delegate = r0
            return
    }

    private ProgressAction(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private static final /* synthetic */ p044bk.c _init_$_anonymous_() {
            java.lang.String r0 = "com.apple.android.music.mediaapi.models.mli.ProgressAction"
            com.apple.android.music.mediaapi.models.mli.ProgressAction[] r1 = values()
            fk.y r0 = L0.a.k(r0, r1)
            return r0
    }

    public static /* synthetic */ p044bk.c a() {
            bk.c r0 = _init_$_anonymous_()
            return r0
    }

    public static final /* synthetic */ p020ai.k access$get$cachedSerializer$delegate$cp() {
            ai.k<bk.c<java.lang.Object>> r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.$cachedSerializer$delegate
            return r0
    }

    public static p169hi.a<com.apple.android.music.mediaapi.models.mli.ProgressAction> getEntries() {
            hi.a r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.$ENTRIES
            return r0
    }

    public static com.apple.android.music.mediaapi.models.mli.ProgressAction valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.mediaapi.models.mli.ProgressAction> r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = (com.apple.android.music.mediaapi.models.mli.ProgressAction) r1
            return r1
    }

    public static com.apple.android.music.mediaapi.models.mli.ProgressAction[] values() {
            com.apple.android.music.mediaapi.models.mli.ProgressAction[] r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.mediaapi.models.mli.ProgressAction[] r0 = (com.apple.android.music.mediaapi.models.mli.ProgressAction[]) r0
            return r0
    }
}
