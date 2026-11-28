package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AssetUrlsMapSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AssetUrlsMapSerializer implements p044bk.c<java.util.Map<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor, ? extends java.lang.String>> {
    public static final com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer r0 = new com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r2 = "AssetUrlsMap"
            boolean r1 = Gj.A.Q(r2)
            if (r1 != 0) goto L2e
            dk.a r6 = new dk.a
            r6.<init>(r2)
            descriptor$lambda$0(r6)
            dk.f r1 = new dk.f
            dk.j$a r3 = dk.j.a.f56976a
            java.util.ArrayList r4 = r6.f56942c
            int r4 = r4.size()
            java.util.List r5 = p042bi.n.m0(r0)
            r1.<init>(r2, r3, r4, r5, r6)
            com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer.descriptor = r1
            return
        L2e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Blank serial names are prohibited"
            r0.<init>(r1)
            throw r0
    }

    private AssetUrlsMapSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final kotlin.Unit descriptor$lambda$0(p088dk.a r3) {
            java.lang.String r0 = "$this$buildClassSerialDescriptor"
            kotlin.jvm.internal.l.g(r3, r0)
            fk.o0 r0 = fk.o0.f58340a
            fk.L r0 = p066ck.a.a(r0)
            r1 = 12
            java.lang.String r2 = "urls"
            fk.K r0 = r0.f58274c
            p088dk.a.b(r3, r2, r0, r1)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.Map r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.Map<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor, java.lang.String> deserialize(ek.c r3) {
            r2 = this;
            java.lang.String r2 = "decoder"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3 instanceof gk.k
            if (r2 == 0) goto Lc
            gk.k r3 = (gk.k) r3
            goto Ld
        Lc:
            r3 = 0
        Ld:
            if (r3 == 0) goto L56
            gk.l r2 = r3.A()
            gk.y r2 = gk.m.k(r2)
            ci.c r3 = new ci.c
            r3.<init>()
            java.util.Map<java.lang.String, gk.l> r2 = r2.f58943a
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            gk.l r0 = (gk.l) r0
            gk.m.l(r0)
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.stringToFlavor(r1)
            gk.B r0 = gk.m.l(r0)
            java.lang.String r0 = r0.d()
            r3.put(r1, r0)
            goto L26
        L51:
            ci.c r2 = r3.b()
            return r2
        L56:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Can only be used with JSON"
            r2.<init>(r3)
            throw r2
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.AssetUrlsMapSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r3, java.util.Map<com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor, java.lang.String> r4) {
            r2 = this;
            java.lang.String r2 = "encoder"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "value"
            kotlin.jvm.internal.l.g(r4, r2)
            boolean r2 = r3 instanceof gk.p
            if (r2 == 0) goto L11
            gk.p r3 = (gk.p) r3
            goto L12
        L11:
            r3 = 0
        L12:
            if (r3 == 0) goto L49
            gk.z r2 = new gk.z
            r2.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L21:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L41
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = (com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.flavorToString(r1)
            E1.M.q(r2, r1, r0)
            goto L21
        L41:
            gk.y r2 = r2.a()
            r3.E(r2)
            return
        L49:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Can only be used with JSON"
            r2.<init>(r3)
            throw r2
    }
}
