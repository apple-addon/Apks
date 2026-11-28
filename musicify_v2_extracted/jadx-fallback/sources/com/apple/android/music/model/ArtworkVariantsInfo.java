package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002$%B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/ArtworkVariantsInfo;", "Ljava/io/Serializable;", "Lcom/apple/android/music/model/ArtworkVariants;", "artworkContentMap", "<init>", "(Lcom/apple/android/music/model/ArtworkVariants;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/model/ArtworkVariants;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/ArtworkVariantsInfo;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/model/ArtworkVariants;", "copy", "(Lcom/apple/android/music/model/ArtworkVariants;)Lcom/apple/android/music/model/ArtworkVariantsInfo;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/model/ArtworkVariants;", "getArtworkContentMap", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ArtworkVariantsInfo implements java.io.Serializable {
    public static final com.apple.android.music.model.ArtworkVariantsInfo.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final com.apple.android.music.model.ArtworkVariants artworkContentMap;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/model/ArtworkVariantsInfo$Companion;", "", "<init>", "()V", "", "json", "Lcom/apple/android/music/model/ArtworkVariantsInfo;", "fromJsonString", "(Ljava/lang/String;)Lcom/apple/android/music/model/ArtworkVariantsInfo;", "Lbk/c;", "serializer", "()Lbk/c;", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.model.ArtworkVariantsInfo fromJsonString(java.lang.String r2) {
                r1 = this;
                if (r2 == 0) goto L22
                int r1 = r2.length()
                if (r1 != 0) goto L9
                goto L22
            L9:
                gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L1b
                r1.getClass()     // Catch: java.lang.Exception -> L1b
                com.apple.android.music.model.ArtworkVariantsInfo$Companion r0 = com.apple.android.music.model.ArtworkVariantsInfo.Companion     // Catch: java.lang.Exception -> L1b
                bk.c r0 = r0.serializer()     // Catch: java.lang.Exception -> L1b
                java.lang.Object r1 = r1.b(r0, r2)     // Catch: java.lang.Exception -> L1b
                com.apple.android.music.model.ArtworkVariantsInfo r1 = (com.apple.android.music.model.ArtworkVariantsInfo) r1     // Catch: java.lang.Exception -> L1b
                return r1
            L1b:
                r1 = move-exception
                com.apple.android.music.model.ArtworkVariantsInfo.access$getTAG$cp()
                r1.toString()
            L22:
                r1 = 0
                return r1
        }

        public final p044bk.c<com.apple.android.music.model.ArtworkVariantsInfo> serializer() {
                r0 = this;
                com.apple.android.music.model.ArtworkVariantsInfo$$serializer r0 = com.apple.android.music.model.ArtworkVariantsInfo$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.ArtworkVariantsInfo$Companion r0 = new com.apple.android.music.model.ArtworkVariantsInfo$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.ArtworkVariantsInfo.Companion = r0
            java.lang.String r0 = "ArtworkVariantsInfo"
            com.apple.android.music.model.ArtworkVariantsInfo.TAG = r0
            return
    }

    public ArtworkVariantsInfo() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ ArtworkVariantsInfo(int r1, com.apple.android.music.model.ArtworkVariants r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.artworkContentMap = r1
            return
        Lb:
            r0.artworkContentMap = r2
            return
    }

    public ArtworkVariantsInfo(com.apple.android.music.model.ArtworkVariants r1) {
            r0 = this;
            r0.<init>()
            r0.artworkContentMap = r1
            return
    }

    public /* synthetic */ ArtworkVariantsInfo(com.apple.android.music.model.ArtworkVariants r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.model.ArtworkVariantsInfo.TAG
            return r0
    }

    public static /* synthetic */ com.apple.android.music.model.ArtworkVariantsInfo copy$default(com.apple.android.music.model.ArtworkVariantsInfo r0, com.apple.android.music.model.ArtworkVariants r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.model.ArtworkVariants r1 = r0.artworkContentMap
        L6:
            com.apple.android.music.model.ArtworkVariantsInfo r0 = r0.copy(r1)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.ArtworkVariantsInfo r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.model.ArtworkVariants r0 = r2.artworkContentMap
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.model.ArtworkVariants$$serializer r0 = com.apple.android.music.model.ArtworkVariants$$serializer.INSTANCE
            com.apple.android.music.model.ArtworkVariants r2 = r2.artworkContentMap
            r1 = 0
            r3.Z(r4, r1, r0, r2)
        L13:
            return
    }

    public final com.apple.android.music.model.ArtworkVariants component1() {
            r0 = this;
            com.apple.android.music.model.ArtworkVariants r0 = r0.artworkContentMap
            return r0
    }

    public final com.apple.android.music.model.ArtworkVariantsInfo copy(com.apple.android.music.model.ArtworkVariants r1) {
            r0 = this;
            com.apple.android.music.model.ArtworkVariantsInfo r0 = new com.apple.android.music.model.ArtworkVariantsInfo
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.model.ArtworkVariantsInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.ArtworkVariantsInfo r4 = (com.apple.android.music.model.ArtworkVariantsInfo) r4
            com.apple.android.music.model.ArtworkVariants r3 = r3.artworkContentMap
            com.apple.android.music.model.ArtworkVariants r4 = r4.artworkContentMap
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final com.apple.android.music.model.ArtworkVariants getArtworkContentMap() {
            r0 = this;
            com.apple.android.music.model.ArtworkVariants r0 = r0.artworkContentMap
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.android.music.model.ArtworkVariants r0 = r0.artworkContentMap
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            com.apple.android.music.model.ArtworkVariants r2 = r2.artworkContentMap
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtworkVariantsInfo(artworkContentMap="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
