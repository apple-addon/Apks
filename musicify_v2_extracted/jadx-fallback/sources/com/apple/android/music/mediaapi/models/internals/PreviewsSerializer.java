package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0015\u0010\u0005\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PreviewsSerializer;", "Lbk/c;", "", "Lcom/apple/android/music/mediaapi/models/internals/Preview;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/List;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/List;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PreviewsSerializer implements p044bk.c<java.util.List<? extends com.apple.android.music.mediaapi.models.internals.Preview>> {
    public static final com.apple.android.music.mediaapi.models.internals.PreviewsSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.PreviewsSerializer r0 = new com.apple.android.music.mediaapi.models.internals.PreviewsSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.PreviewsSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r2 = "Preview"
            boolean r1 = Gj.A.Q(r2)
            if (r1 != 0) goto L33
            dk.a r6 = new dk.a
            r6.<init>(r2)
            descriptor$lambda$0(r6)
            dk.f r1 = new dk.f
            dk.j$a r3 = dk.j.a.f56976a
            java.util.ArrayList r4 = r6.f56942c
            int r4 = r4.size()
            java.util.List r5 = p042bi.n.m0(r0)
            r1.<init>(r2, r3, r4, r5, r6)
            fk.d r0 = new fk.d
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.PreviewsSerializer.descriptor = r0
            return
        L33:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Blank serial names are prohibited"
            r0.<init>(r1)
            throw r0
    }

    private PreviewsSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final kotlin.Unit descriptor$lambda$0(p088dk.a r4) {
            java.lang.String r0 = "$this$buildClassSerialDescriptor"
            kotlin.jvm.internal.l.g(r4, r0)
            dk.d$i r0 = dk.d.i.f56960a
            java.lang.String r1 = "url"
            fk.g0 r2 = p088dk.h.a(r1, r0)
            r3 = 4
            p088dk.a.b(r4, r1, r2, r3)
            java.lang.String r1 = "hlsUrl"
            fk.g0 r0 = p088dk.h.a(r1, r0)
            p088dk.a.b(r4, r1, r0, r3)
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "Artwork"
            dk.f r0 = p088dk.h.b(r1, r0)
            java.lang.String r1 = "artwork"
            p088dk.a.b(r4, r1, r0, r3)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static /* synthetic */ void getDescriptor$annotations() {
            return
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.List r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.List<com.apple.android.music.mediaapi.models.internals.Preview> deserialize(ek.c r11) {
            r10 = this;
            java.lang.String r10 = "decoder"
            kotlin.jvm.internal.l.g(r11, r10)
            boolean r10 = r11 instanceof gk.k
            r0 = 0
            if (r10 == 0) goto Ld
            gk.k r11 = (gk.k) r11
            goto Le
        Ld:
            r11 = r0
        Le:
            if (r11 == 0) goto Lc5
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            gk.l r1 = r11.A()
            boolean r2 = r1 instanceof gk.C5006d
            if (r2 != 0) goto L1f
            goto Lc4
        L1f:
            gk.d r1 = (gk.C5006d) r1
            java.util.List<gk.l> r1 = r1.f58903a
            java.util.Iterator r1 = r1.iterator()
        L27:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lc4
            java.lang.Object r2 = r1.next()
            gk.l r2 = (gk.l) r2
            boolean r3 = r2 instanceof gk.y
            if (r3 == 0) goto L27
            java.util.Map r2 = (java.util.Map) r2
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
            r4 = r3
            r5 = r4
        L44:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto Lb8
            java.lang.Object r6 = r2.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r6.getValue()
            gk.l r6 = (gk.l) r6
            int r8 = r7.hashCode()
            r9 = -1214284032(0xffffffffb79f7f00, float:-1.9013416E-5)
            if (r8 == r9) goto La0
            r9 = -731949068(0xffffffffd45f57f4, float:-3.8370133E12)
            if (r8 == r9) goto L88
            r9 = 116079(0x1c56f, float:1.62661E-40)
            if (r8 == r9) goto L70
            goto L44
        L70:
            java.lang.String r8 = "url"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L79
            goto L44
        L79:
            gk.B r3 = gk.m.l(r6)
            boolean r6 = r3 instanceof gk.w
            if (r6 == 0) goto L83
            r3 = r0
            goto L44
        L83:
            java.lang.String r3 = r3.d()
            goto L44
        L88:
            java.lang.String r8 = "artwork"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L91
            goto L44
        L91:
            gk.c r7 = r11.g()     // Catch: java.lang.Exception -> L44
            com.apple.android.music.mediaapi.models.internals.Artwork$Companion r8 = com.apple.android.music.mediaapi.models.internals.Artwork.Companion     // Catch: java.lang.Exception -> L44
            bk.c r8 = r8.serializer()     // Catch: java.lang.Exception -> L44
            java.lang.Object r5 = r7.a(r8, r6)     // Catch: java.lang.Exception -> L44
            goto L44
        La0:
            java.lang.String r8 = "hlsUrl"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto La9
            goto L44
        La9:
            gk.B r4 = gk.m.l(r6)
            boolean r6 = r4 instanceof gk.w
            if (r6 == 0) goto Lb3
            r4 = r0
            goto L44
        Lb3:
            java.lang.String r4 = r4.d()
            goto L44
        Lb8:
            com.apple.android.music.mediaapi.models.internals.Preview r2 = new com.apple.android.music.mediaapi.models.internals.Preview
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = (com.apple.android.music.mediaapi.models.internals.Artwork) r5
            r2.<init>(r3, r4, r5)
            r10.add(r2)
            goto L27
        Lc4:
            return r10
        Lc5:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Error with deserialization of Previews"
            r10.<init>(r11)
            throw r10
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.PreviewsSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.List r2 = (java.util.List) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r6, java.util.List<com.apple.android.music.mediaapi.models.internals.Preview> r7) {
            r5 = this;
            java.lang.String r5 = "encoder"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "value"
            kotlin.jvm.internal.l.g(r7, r5)
            boolean r5 = r6 instanceof gk.p
            if (r5 == 0) goto L11
            gk.p r6 = (gk.p) r6
            goto L12
        L11:
            r6 = 0
        L12:
            if (r6 == 0) goto L77
            gk.e r5 = new gk.e
            r5.<init>()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
        L1f:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r7.next()
            com.apple.android.music.mediaapi.models.internals.Preview r0 = (com.apple.android.music.mediaapi.models.internals.Preview) r0
            gk.z r1 = new gk.z
            r1.<init>()
            java.lang.String r2 = r0.getUrl()
            if (r2 == 0) goto L3f
            java.lang.String r3 = "url"
            gk.B r2 = gk.m.c(r2)
            r1.b(r2, r3)
        L3f:
            java.lang.String r2 = r0.getHlsUrl()
            if (r2 == 0) goto L4e
            java.lang.String r3 = "hlsUrl"
            gk.B r2 = gk.m.c(r2)
            r1.b(r2, r3)
        L4e:
            com.apple.android.music.mediaapi.models.internals.Artwork r0 = r0.getArtwork()
            if (r0 == 0) goto L67
            java.lang.String r2 = "artwork"
            gk.c r3 = r6.g()     // Catch: java.lang.Exception -> L67
            com.apple.android.music.mediaapi.models.internals.Artwork$Companion r4 = com.apple.android.music.mediaapi.models.internals.Artwork.Companion     // Catch: java.lang.Exception -> L67
            bk.c r4 = r4.serializer()     // Catch: java.lang.Exception -> L67
            gk.l r0 = r3.c(r4, r0)     // Catch: java.lang.Exception -> L67
            r1.b(r0, r2)     // Catch: java.lang.Exception -> L67
        L67:
            gk.y r0 = r1.a()
            r5.a(r0)
            goto L1f
        L6f:
            gk.d r5 = r5.b()
            r6.E(r5)
            return
        L77:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Error with serialization of Previews"
            r5.<init>(r6)
            throw r5
    }
}
