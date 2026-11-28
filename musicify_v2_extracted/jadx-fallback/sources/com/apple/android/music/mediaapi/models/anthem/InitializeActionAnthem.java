package com.apple.android.music.mediaapi.models.anthem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002#\"B=\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nB5\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR+\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\u001b¨\u0006$"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "", "", "name", "Ljava/util/ArrayList;", "Lcom/apple/android/music/mediaapi/models/anthem/AnthemTrack;", "Lkotlin/collections/ArrayList;", "tracks", "versionHash", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/ArrayList;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "Ljava/util/ArrayList;", "getTracks", "()Ljava/util/ArrayList;", "getVersionHash", "getVersionHash$annotations", "()V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class InitializeActionAnthem {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem.Companion Companion = null;
    private final java.lang.String name;
    private final java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> tracks;
    private final java.lang.String versionHash;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/anthem/InitializeActionAnthem;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$$serializer r0 = com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$Companion r0 = new com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer r2 = com.apple.android.music.mediaapi.models.anthem.AnthemTrack$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem.$childSerializers = r2
            return
    }

    public InitializeActionAnthem() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ InitializeActionAnthem(int r2, java.lang.String r3, java.util.ArrayList r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.name = r0
            goto Ld
        Lb:
            r1.name = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L19
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.tracks = r2
            goto L1b
        L19:
            r1.tracks = r4
        L1b:
            r1.versionHash = r0
            return
    }

    public InitializeActionAnthem(java.lang.String r1, java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.name = r1
            r0.tracks = r2
            r0.versionHash = r3
            return
    }

    public /* synthetic */ InitializeActionAnthem(java.lang.String r2, java.util.ArrayList r3, java.lang.String r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lf
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        Lf:
            r5 = r5 & 4
            if (r5 == 0) goto L14
            r4 = r0
        L14:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem.$childSerializers
            return r0
    }

    public static /* synthetic */ void getVersionHash$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.anthem.InitializeActionAnthem.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.name
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.name
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L29
        L1c:
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> r1 = r4.tracks
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L31
        L29:
            r1 = 1
            r0 = r0[r1]
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> r4 = r4.tracks
            r5.Z(r6, r1, r0, r4)
        L31:
            return
    }

    public final java.lang.String getName() {
            r0 = this;
            java.lang.String r0 = r0.name
            return r0
    }

    public final java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> getTracks() {
            r0 = this;
            java.util.ArrayList<com.apple.android.music.mediaapi.models.anthem.AnthemTrack> r0 = r0.tracks
            return r0
    }

    public final java.lang.String getVersionHash() {
            r0 = this;
            java.lang.String r0 = r0.versionHash
            return r0
    }
}
