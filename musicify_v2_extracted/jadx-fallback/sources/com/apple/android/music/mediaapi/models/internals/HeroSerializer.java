package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/HeroSerializer;", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Lcom/apple/android/music/mediaapi/models/internals/Artwork;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "delegate", "Lbk/c;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HeroSerializer implements p044bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> {
    public static final com.apple.android.music.mediaapi.models.internals.HeroSerializer INSTANCE = null;
    private static final p044bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> delegate = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.HeroSerializer r0 = new com.apple.android.music.mediaapi.models.internals.HeroSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.HeroSerializer.INSTANCE = r0
            com.apple.android.music.mediaapi.models.internals.Artwork$Companion r0 = com.apple.android.music.mediaapi.models.internals.Artwork.Companion
            bk.c r0 = r0.serializer()
            com.apple.android.music.mediaapi.models.internals.HeroSerializer.delegate = r0
            dk.e r0 = r0.getDescriptor()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            boolean r1 = r0.b()
            if (r1 == 0) goto L1f
            goto L25
        L1f:
            fk.j0 r1 = new fk.j0
            r1.<init>(r0)
            r0 = r1
        L25:
            com.apple.android.music.mediaapi.models.internals.HeroSerializer.descriptor = r0
            return
    }

    private HeroSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public com.apple.android.music.mediaapi.models.internals.Artwork deserialize(ek.c r5) {
            r4 = this;
            java.lang.String r4 = "decoder"
            kotlin.jvm.internal.l.g(r5, r4)
            boolean r4 = r5 instanceof gk.k
            r0 = 0
            if (r4 == 0) goto Ld
            gk.k r5 = (gk.k) r5
            goto Le
        Ld:
            r5 = r0
        Le:
            if (r5 != 0) goto L12
            goto L96
        L12:
            gk.l r4 = r5.A()
            boolean r1 = r4 instanceof gk.y
            if (r1 == 0) goto L32
            r1 = r4
            java.util.Map r1 = (java.util.Map) r1
            java.lang.String r2 = "url"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L96
            gk.c r5 = r5.g()
            bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> r0 = com.apple.android.music.mediaapi.models.internals.HeroSerializer.delegate
            java.lang.Object r4 = r5.a(r0, r4)
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = (com.apple.android.music.mediaapi.models.internals.Artwork) r4
            return r4
        L32:
            boolean r1 = r4 instanceof gk.C5006d
            if (r1 != 0) goto L37
            goto L96
        L37:
            gk.d r4 = (gk.C5006d) r4
            java.util.List<gk.l> r4 = r4.f58903a
            java.util.Iterator r4 = r4.iterator()
        L3f:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L96
            java.lang.Object r1 = r4.next()
            gk.l r1 = (gk.l) r1
            boolean r2 = r1 instanceof gk.y
            if (r2 == 0) goto L3f
            gk.y r1 = (gk.y) r1
            java.lang.String r2 = "content"
            java.lang.Object r1 = r1.get(r2)
            gk.l r1 = (gk.l) r1
            if (r1 != 0) goto L5c
            goto L3f
        L5c:
            boolean r2 = r1 instanceof gk.C5006d
            if (r2 == 0) goto L3f
            gk.d r1 = (gk.C5006d) r1
            java.util.List<gk.l> r1 = r1.f58903a
            java.util.Iterator r1 = r1.iterator()
        L68:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3f
            java.lang.Object r2 = r1.next()
            gk.l r2 = (gk.l) r2
            boolean r3 = r2 instanceof gk.y
            if (r3 == 0) goto L68
            gk.y r2 = (gk.y) r2
            java.lang.String r3 = "artwork"
            java.lang.Object r2 = r2.get(r3)
            gk.l r2 = (gk.l) r2
            if (r2 != 0) goto L85
            goto L68
        L85:
            boolean r3 = r2 instanceof gk.y
            if (r3 == 0) goto L68
            gk.c r4 = r5.g()
            bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> r5 = com.apple.android.music.mediaapi.models.internals.HeroSerializer.delegate
            java.lang.Object r4 = r4.a(r5, r2)
            com.apple.android.music.mediaapi.models.internals.Artwork r4 = (com.apple.android.music.mediaapi.models.internals.Artwork) r4
            return r4
        L96:
            return r0
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.HeroSerializer.descriptor
            return r0
    }

    public void serialize(ek.d r1, com.apple.android.music.mediaapi.models.internals.Artwork r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 != 0) goto Lb
            r1.b0()
            return
        Lb:
            bk.c<com.apple.android.music.mediaapi.models.internals.Artwork> r0 = com.apple.android.music.mediaapi.models.internals.HeroSerializer.delegate
            r0.serialize(r1, r2)
            return
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Artwork r2 = (com.apple.android.music.mediaapi.models.internals.Artwork) r2
            r0.serialize(r1, r2)
            return
    }
}
