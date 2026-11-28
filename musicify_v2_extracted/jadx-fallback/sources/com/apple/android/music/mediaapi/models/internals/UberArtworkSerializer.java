package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;", "Lgk/D;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lgk/l;", "element", "transformDeserialize", "(Lgk/l;)Lgk/l;", "transformSerialize", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UberArtworkSerializer extends gk.D<com.apple.android.music.mediaapi.models.internals.Artwork> {
    public static final com.apple.android.music.mediaapi.models.internals.UberArtworkSerializer INSTANCE = null;

    static {
            com.apple.android.music.mediaapi.models.internals.UberArtworkSerializer r0 = new com.apple.android.music.mediaapi.models.internals.UberArtworkSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.UberArtworkSerializer.INSTANCE = r0
            return
    }

    private UberArtworkSerializer() {
            r1 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork$Companion r0 = com.apple.android.music.mediaapi.models.internals.Artwork.Companion
            bk.c r0 = r0.serializer()
            r1.<init>(r0)
            return
    }

    @Override // gk.D
    public gk.l transformDeserialize(gk.l r3) {
            r2 = this;
            java.lang.String r2 = "element"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3 instanceof gk.y
            if (r2 != 0) goto L10
            boolean r0 = r3 instanceof gk.C5006d
            if (r0 != 0) goto L10
            gk.w r2 = gk.w.INSTANCE
            return r2
        L10:
            java.lang.String r0 = "masterArt"
            if (r2 == 0) goto L21
            gk.y r3 = (gk.y) r3
            java.lang.Object r2 = r3.get(r0)
            gk.l r2 = (gk.l) r2
            if (r2 != 0) goto L20
            gk.w r2 = gk.w.INSTANCE
        L20:
            return r2
        L21:
            boolean r2 = r3 instanceof gk.C5006d
            if (r2 == 0) goto L50
            gk.d r3 = (gk.C5006d) r3
            java.util.List<gk.l> r2 = r3.f58903a
            java.util.Iterator r2 = r2.iterator()
        L2d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L50
            java.lang.Object r3 = r2.next()
            gk.l r3 = (gk.l) r3
            boolean r1 = r3 instanceof gk.y
            if (r1 == 0) goto L2d
            gk.y r3 = (gk.y) r3
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L2d
            java.lang.Object r2 = r3.get(r0)
            gk.l r2 = (gk.l) r2
            if (r2 != 0) goto L4f
            gk.w r2 = gk.w.INSTANCE
        L4f:
            return r2
        L50:
            gk.w r2 = gk.w.INSTANCE
            return r2
    }

    @Override // gk.D
    public gk.l transformSerialize(gk.l r2) {
            r1 = this;
            java.lang.String r1 = "element"
            kotlin.jvm.internal.l.g(r2, r1)
            gk.z r1 = new gk.z
            r1.<init>()
            java.lang.String r0 = "masterArt"
            r1.b(r2, r0)
            gk.y r1 = r1.a()
            return r1
    }
}
