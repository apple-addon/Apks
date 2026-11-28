package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001#B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000e\u001a\u00020\u00052\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0019\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001d\u0010\u0003R\u0014\u0010\u001e\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00040 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils;", "", "<init>", "()V", "", "", "colors", "serializeArtworkJoeColors", "([Ljava/lang/String;)Ljava/lang/String;", "jsonString", "deserializeArtworkJoeColors", "(Ljava/lang/String;)[Ljava/lang/String;", "", "map", "serializeStringObjectMap", "(Ljava/util/Map;)Ljava/lang/String;", "deserializeStringObjectMap", "(Ljava/lang/String;)Ljava/util/Map;", "value", "Lgk/l;", "valueToJsonElement", "(Ljava/lang/Object;)Lgk/l;", "element", "jsonElementToValue", "(Lgk/l;)Ljava/lang/Object;", "convertToJsonElement", "Lgk/c;", "json", "Lgk/c;", "getJson$annotations", "TAG", "Ljava/lang/String;", "Lbk/c;", "nullableStringArraySerializer", "Lbk/c;", "AnySerializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SerializationUtils {
    public static final com.apple.android.music.playback.util.SerializationUtils INSTANCE = null;
    private static final java.lang.String TAG = null;
    private static final gk.AbstractC5005c json = null;
    private static final p044bk.c<java.lang.String[]> nullableStringArraySerializer = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0010\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/playback/util/SerializationUtils$AnySerializer;", "Lbk/c;", "", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/lang/Object;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/lang/Object;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AnySerializer implements p044bk.c<java.lang.Object> {
        public static final com.apple.android.music.playback.util.SerializationUtils.AnySerializer INSTANCE = null;
        private static final p088dk.e descriptor = null;

        static {
                com.apple.android.music.playback.util.SerializationUtils$AnySerializer r0 = new com.apple.android.music.playback.util.SerializationUtils$AnySerializer
                r0.<init>()
                com.apple.android.music.playback.util.SerializationUtils.AnySerializer.INSTANCE = r0
                dk.i$a r0 = dk.i.a.f56974a
                r1 = 0
                dk.e[] r1 = new p088dk.e[r1]
                Vb.N r2 = new Vb.N
                r3 = 4
                r2.<init>(r3)
                java.lang.String r3 = "Any"
                dk.f r0 = p088dk.h.c(r3, r0, r1, r2)
                com.apple.android.music.playback.util.SerializationUtils.AnySerializer.descriptor = r0
                return
        }

        private AnySerializer() {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getDescriptor$annotations() {
                return
        }

        @Override // p044bk.b
        public java.lang.Object deserialize(ek.c r1) {
                r0 = this;
                java.lang.String r0 = "decoder"
                kotlin.jvm.internal.l.g(r1, r0)
                boolean r0 = r1 instanceof gk.k
                if (r0 == 0) goto Lc
                gk.k r1 = (gk.k) r1
                goto Ld
            Lc:
                r1 = 0
            Ld:
                if (r1 == 0) goto L1a
                com.apple.android.music.playback.util.SerializationUtils r0 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
                gk.l r1 = r1.A()
                java.lang.Object r0 = com.apple.android.music.playback.util.SerializationUtils.access$jsonElementToValue(r0, r1)
                return r0
            L1a:
                bk.i r0 = new bk.i
                java.lang.String r1 = "Expected JsonDecoder"
                r0.<init>(r1)
                throw r0
        }

        @Override // p044bk.j, p044bk.b
        public p088dk.e getDescriptor() {
                r0 = this;
                dk.e r0 = com.apple.android.music.playback.util.SerializationUtils.AnySerializer.descriptor
                return r0
        }

        @Override // p044bk.j
        public void serialize(ek.d r4, java.lang.Object r5) {
                r3 = this;
                java.lang.String r3 = "encoder"
                kotlin.jvm.internal.l.g(r4, r3)
                if (r5 != 0) goto Lb
                r4.b0()
                return
            Lb:
                boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
                java.lang.String r0 = "data"
                java.lang.String r1 = "__type"
                if (r3 == 0) goto L38
                gk.c r3 = com.apple.android.music.playback.util.SerializationUtils.access$getJson$p()
                com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r2 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
                gk.l r3 = r3.c(r2, r5)
                gk.z r5 = new gk.z
                r5.<init>()
                java.lang.String r2 = "Artwork"
                E1.M.q(r5, r1, r2)
                r5.b(r3, r0)
                gk.y r3 = r5.a()
                gk.y$a r5 = gk.y.Companion
                bk.c r5 = r5.serializer()
                r4.P(r5, r3)
                return
            L38:
                boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Gradient
                if (r3 == 0) goto L65
                gk.c r3 = com.apple.android.music.playback.util.SerializationUtils.access$getJson$p()
                com.apple.android.music.mediaapi.models.internals.Gradient$Companion r2 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
                bk.c r2 = r2.serializer()
                gk.l r3 = r3.c(r2, r5)
                gk.z r5 = new gk.z
                r5.<init>()
                java.lang.String r2 = "Gradient"
                E1.M.q(r5, r1, r2)
                r5.b(r3, r0)
                gk.y r3 = r5.a()
                gk.y$a r5 = gk.y.Companion
                bk.c r5 = r5.serializer()
                r4.P(r5, r3)
                return
            L65:
                boolean r3 = r5 instanceof com.apple.android.music.mediaapi.models.internals.EditorialVideo
                if (r3 == 0) goto L92
                gk.c r3 = com.apple.android.music.playback.util.SerializationUtils.access$getJson$p()
                com.apple.android.music.mediaapi.models.internals.EditorialVideo$Companion r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Companion
                bk.c r2 = r2.serializer()
                gk.l r3 = r3.c(r2, r5)
                gk.z r5 = new gk.z
                r5.<init>()
                java.lang.String r2 = "EditorialVideo"
                E1.M.q(r5, r1, r2)
                r5.b(r3, r0)
                gk.y r3 = r5.a()
                gk.y$a r5 = gk.y.Companion
                bk.c r5 = r5.serializer()
                r4.P(r5, r3)
                return
            L92:
                boolean r3 = r5 instanceof java.util.Map
                if (r3 == 0) goto Ld7
                gk.z r3 = new gk.z
                r3.<init>()
                java.util.Map r5 = (java.util.Map) r5
                java.util.Set r5 = r5.entrySet()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            La7:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto Lc9
                java.lang.Object r0 = r5.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.Object r0 = r0.getValue()
                java.lang.String r1 = java.lang.String.valueOf(r1)
                com.apple.android.music.playback.util.SerializationUtils r2 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
                gk.l r0 = com.apple.android.music.playback.util.SerializationUtils.access$convertToJsonElement(r2, r0)
                r3.b(r0, r1)
                goto La7
            Lc9:
                gk.y r3 = r3.a()
                gk.y$a r5 = gk.y.Companion
                bk.c r5 = r5.serializer()
                r4.P(r5, r3)
                return
            Ld7:
                boolean r3 = r5 instanceof java.util.List
                if (r3 == 0) goto L108
                gk.e r3 = new gk.e
                r3.<init>()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
            Le6:
                boolean r0 = r5.hasNext()
                if (r0 == 0) goto Lfa
                java.lang.Object r0 = r5.next()
                com.apple.android.music.playback.util.SerializationUtils r1 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
                gk.l r0 = com.apple.android.music.playback.util.SerializationUtils.access$convertToJsonElement(r1, r0)
                r3.a(r0)
                goto Le6
            Lfa:
                gk.d r3 = r3.b()
                gk.d$a r5 = gk.C5006d.Companion
                bk.c r5 = r5.serializer()
                r4.P(r5, r3)
                return
            L108:
                boolean r3 = r5 instanceof java.lang.String
                if (r3 == 0) goto L112
                java.lang.String r5 = (java.lang.String) r5
                r4.D0(r5)
                return
            L112:
                boolean r3 = r5 instanceof java.lang.Number
                if (r3 == 0) goto L120
                java.lang.Number r5 = (java.lang.Number) r5
                double r0 = r5.doubleValue()
                r4.r(r0)
                return
            L120:
                boolean r3 = r5 instanceof java.lang.Boolean
                if (r3 == 0) goto L12e
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r3 = r5.booleanValue()
                r4.h0(r3)
                return
            L12e:
                java.lang.String r3 = r5.toString()
                r4.D0(r3)
                return
        }
    }

    static {
            com.apple.android.music.playback.util.SerializationUtils r0 = new com.apple.android.music.playback.util.SerializationUtils
            r0.<init>()
            com.apple.android.music.playback.util.SerializationUtils.INSTANCE = r0
            Bc.b r0 = new Bc.b
            r1 = 3
            r0.<init>(r1)
            gk.r r0 = gk.s.a(r0)
            com.apple.android.music.playback.util.SerializationUtils.json = r0
            java.lang.String r0 = "SerializationUtils"
            com.apple.android.music.playback.util.SerializationUtils.TAG = r0
            fk.o0 r0 = fk.o0.f58340a
            bk.c r0 = p066ck.a.b(r0)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            vi.d r1 = r1.b(r2)
            fk.i0 r2 = new fk.i0
            r2.<init>(r1, r0)
            bk.c r0 = p066ck.a.b(r2)
            com.apple.android.music.playback.util.SerializationUtils.nullableStringArraySerializer = r0
            return
    }

    private SerializationUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ kotlin.Unit a(gk.g r0) {
            kotlin.Unit r0 = json$lambda$1(r0)
            return r0
    }

    public static final /* synthetic */ gk.l access$convertToJsonElement(com.apple.android.music.playback.util.SerializationUtils r0, java.lang.Object r1) {
            gk.l r0 = r0.convertToJsonElement(r1)
            return r0
    }

    public static final /* synthetic */ gk.AbstractC5005c access$getJson$p() {
            gk.c r0 = com.apple.android.music.playback.util.SerializationUtils.json
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$jsonElementToValue(com.apple.android.music.playback.util.SerializationUtils r0, gk.l r1) {
            java.lang.Object r0 = r0.jsonElementToValue(r1)
            return r0
    }

    private final gk.l convertToJsonElement(java.lang.Object r5) {
            r4 = this;
            if (r5 != 0) goto L5
            gk.w r4 = gk.w.INSTANCE
            return r4
        L5:
            boolean r4 = r5 instanceof java.lang.String
            if (r4 == 0) goto L10
            java.lang.String r5 = (java.lang.String) r5
            gk.B r4 = gk.m.c(r5)
            return r4
        L10:
            boolean r4 = r5 instanceof java.lang.Number
            if (r4 == 0) goto L1b
            java.lang.Number r5 = (java.lang.Number) r5
            gk.B r4 = gk.m.b(r5)
            return r4
        L1b:
            boolean r4 = r5 instanceof java.lang.Boolean
            if (r4 == 0) goto L26
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            gk.B r4 = gk.m.a(r5)
            return r4
        L26:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
            java.lang.String r0 = "data"
            java.lang.String r1 = "__type"
            if (r4 == 0) goto L48
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r2 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            gk.l r4 = r4.c(r2, r5)
            gk.z r5 = new gk.z
            r5.<init>()
            java.lang.String r2 = "Artwork"
            E1.M.q(r5, r1, r2)
            r5.b(r4, r0)
            gk.y r4 = r5.a()
            return r4
        L48:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Gradient
            if (r4 == 0) goto L6a
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.Gradient$Companion r2 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
            bk.c r2 = r2.serializer()
            gk.l r4 = r4.c(r2, r5)
            gk.z r5 = new gk.z
            r5.<init>()
            java.lang.String r2 = "Gradient"
            E1.M.q(r5, r1, r2)
            r5.b(r4, r0)
            gk.y r4 = r5.a()
            return r4
        L6a:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.EditorialVideo
            if (r4 == 0) goto L8c
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Companion r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Companion
            bk.c r2 = r2.serializer()
            gk.l r4 = r4.c(r2, r5)
            gk.z r5 = new gk.z
            r5.<init>()
            java.lang.String r2 = "EditorialVideo"
            E1.M.q(r5, r1, r2)
            r5.b(r4, r0)
            gk.y r4 = r5.a()
            return r4
        L8c:
            boolean r4 = r5 instanceof java.util.Map
            if (r4 == 0) goto Lc8
            gk.z r4 = new gk.z
            r4.<init>()
            java.util.Map r5 = (java.util.Map) r5
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        La1:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            com.apple.android.music.playback.util.SerializationUtils r2 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            gk.l r0 = r2.convertToJsonElement(r0)
            r4.b(r0, r1)
            goto La1
        Lc3:
            gk.y r4 = r4.a()
            return r4
        Lc8:
            boolean r4 = r5 instanceof java.util.List
            if (r4 == 0) goto Lf0
            gk.e r4 = new gk.e
            r4.<init>()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Ld7:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Leb
            java.lang.Object r0 = r5.next()
            com.apple.android.music.playback.util.SerializationUtils r1 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            gk.l r0 = r1.convertToJsonElement(r0)
            r4.a(r0)
            goto Ld7
        Leb:
            gk.d r4 = r4.b()
            return r4
        Lf0:
            boolean r4 = r5 instanceof byte[]
            if (r4 == 0) goto L116
            gk.e r4 = new gk.e
            r4.<init>()
            byte[] r5 = (byte[]) r5
            int r0 = r5.length
            r1 = 0
        Lfd:
            if (r1 >= r0) goto L111
            r2 = r5[r1]
            com.apple.android.music.playback.util.SerializationUtils r3 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
            gk.l r2 = r3.convertToJsonElement(r2)
            r4.a(r2)
            int r1 = r1 + 1
            goto Lfd
        L111:
            gk.d r4 = r4.b()
            return r4
        L116:
            r5.toString()
            java.lang.String r4 = r5.toString()
            gk.B r4 = gk.m.c(r4)
            return r4
    }

    public static final java.lang.String[] deserializeArtworkJoeColors(java.lang.String r2) {
            if (r2 == 0) goto L14
            int r0 = r2.length()
            if (r0 != 0) goto L9
            goto L14
        L9:
            gk.c r0 = com.apple.android.music.playback.util.SerializationUtils.json
            bk.c<java.lang.String[]> r1 = com.apple.android.music.playback.util.SerializationUtils.nullableStringArraySerializer
            java.lang.Object r2 = r0.b(r1, r2)
            java.lang.String[] r2 = (java.lang.String[]) r2
            return r2
        L14:
            r2 = 0
            return r2
    }

    public static final java.util.Map<java.lang.String, java.lang.Object> deserializeStringObjectMap(java.lang.String r4) {
            if (r4 == 0) goto L61
            int r0 = r4.length()
            if (r0 != 0) goto L9
            goto L61
        L9:
            fk.o0 r0 = fk.o0.f58340a     // Catch: java.lang.Exception -> L1a
            com.apple.android.music.playback.util.SerializationUtils$AnySerializer r0 = com.apple.android.music.playback.util.SerializationUtils.AnySerializer.INSTANCE     // Catch: java.lang.Exception -> L1a
            fk.L r0 = p066ck.a.a(r0)     // Catch: java.lang.Exception -> L1a
            gk.c r1 = com.apple.android.music.playback.util.SerializationUtils.json     // Catch: java.lang.Exception -> L1a
            java.lang.Object r0 = r1.b(r0, r4)     // Catch: java.lang.Exception -> L1a
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Exception -> L1a
            return r0
        L1a:
            gk.c$a r0 = gk.AbstractC5005c.f58899d
            gk.l r4 = r0.e(r4)
            boolean r0 = r4 instanceof gk.y
            if (r0 != 0) goto L27
            bi.y r4 = p042bi.y.f36259a
            return r4
        L27:
            java.util.Map r4 = (java.util.Map) r4
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r4.size()
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L40:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L60
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Object r1 = r1.getValue()
            gk.l r1 = (gk.l) r1
            com.apple.android.music.playback.util.SerializationUtils r3 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            java.lang.Object r1 = r3.jsonElementToValue(r1)
            r0.put(r2, r1)
            goto L40
        L60:
            return r0
        L61:
            r4 = 0
            return r4
    }

    private static /* synthetic */ void getJson$annotations() {
            return
    }

    private static final kotlin.Unit json$lambda$1(gk.g r4) {
            java.lang.String r0 = "$this$Json"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 1
            r4.f58912c = r0
            r4.f58913d = r0
            ik.e r0 = new ik.e
            r0.<init>()
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.Artwork> r2 = com.apple.android.music.mediaapi.models.internals.Artwork.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r3 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            r0.b(r2, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.Gradient> r2 = com.apple.android.music.mediaapi.models.internals.Gradient.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.mediaapi.models.internals.Gradient$Companion r3 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
            bk.c r3 = r3.serializer()
            r0.b(r2, r3)
            java.lang.Class<com.apple.android.music.mediaapi.models.internals.EditorialVideo> r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.class
            vi.d r2 = r1.b(r2)
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Companion r3 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Companion
            bk.c r3 = r3.serializer()
            r0.b(r2, r3)
            java.lang.Class<byte[]> r2 = byte[].class
            vi.d r1 = r1.b(r2)
            fk.j r2 = fk.C4967j.f58324c
            r0.b(r1, r2)
            ik.c r0 = r0.a()
            r4.f58920k = r0
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    private final java.lang.Object jsonElementToValue(gk.l r4) {
            r3 = this;
            boolean r3 = r4 instanceof gk.w
            r0 = 0
            if (r3 == 0) goto L6
            return r0
        L6:
            boolean r3 = r4 instanceof gk.B
            if (r3 == 0) goto L60
            gk.B r4 = (gk.B) r4
            boolean r3 = r4.f()
            if (r3 == 0) goto L17
            java.lang.String r3 = r4.d()
            return r3
        L17:
            java.lang.Boolean r3 = gk.m.f(r4)
            if (r3 == 0) goto L26
            boolean r3 = gk.m.e(r4)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            return r3
        L26:
            java.lang.Long r3 = gk.m.n(r4)
            if (r3 == 0) goto L35
            long r3 = gk.m.m(r4)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            return r3
        L35:
            java.lang.String r3 = r4.d()
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = Gj.v.n(r3)     // Catch: java.lang.NumberFormatException -> L4c
            if (r1 == 0) goto L4c
            double r1 = java.lang.Double.parseDouble(r3)     // Catch: java.lang.NumberFormatException -> L4c
            java.lang.Double r0 = java.lang.Double.valueOf(r1)     // Catch: java.lang.NumberFormatException -> L4c
        L4c:
            if (r0 == 0) goto L5b
            java.lang.String r3 = r4.d()
            double r3 = java.lang.Double.parseDouble(r3)
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            return r3
        L5b:
            java.lang.String r3 = r4.d()
            return r3
        L60:
            boolean r3 = r4 instanceof gk.C5006d
            if (r3 == 0) goto L8c
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r4, r0)
            r3.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L75:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r4.next()
            gk.l r0 = (gk.l) r0
            com.apple.android.music.playback.util.SerializationUtils r1 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            java.lang.Object r0 = r1.jsonElementToValue(r0)
            r3.add(r0)
            goto L75
        L8b:
            return r3
        L8c:
            boolean r3 = r4 instanceof gk.y
            if (r3 == 0) goto L17f
            r3 = r4
            gk.y r3 = (gk.y) r3
            java.lang.String r1 = "__type"
            java.lang.Object r1 = r3.get(r1)
            gk.l r1 = (gk.l) r1
            if (r1 == 0) goto La6
            gk.B r1 = gk.m.l(r1)
            java.lang.String r1 = r1.d()
            goto La7
        La6:
            r1 = r0
        La7:
            if (r1 == 0) goto L145
            java.lang.String r2 = "data"
            java.lang.Object r3 = r3.get(r2)
            gk.l r3 = (gk.l) r3
            if (r3 != 0) goto Lb4
            return r0
        Lb4:
            int r0 = r1.hashCode()
            switch(r0) {
                case -74930671: goto Lfa;
                case 26579732: goto Le4;
                case 154295120: goto Lce;
                case 932704212: goto Lbc;
                default: goto Lbb;
            }
        Lbb:
            goto L102
        Lbc:
            java.lang.String r0 = "Artwork"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lc5
            goto L102
        Lc5:
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r0 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE
            java.lang.Object r3 = r4.a(r0, r3)
            return r3
        Lce:
            java.lang.String r0 = "Gradient"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Ld7
            goto L102
        Ld7:
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.Gradient$Companion r0 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r4.a(r0, r3)
            return r3
        Le4:
            java.lang.String r0 = "EditorialVideo"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Led
            goto L102
        Led:
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Companion r0 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Companion
            bk.c r0 = r0.serializer()
            java.lang.Object r3 = r4.a(r0, r3)
            return r3
        Lfa:
            java.lang.String r0 = "ByteArray"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L13c
        L102:
            java.util.Map r4 = (java.util.Map) r4
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r0 = r4.size()
            int r0 = p042bi.G.n(r0)
            r3.<init>(r0)
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L11b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L13b
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            gk.l r0 = (gk.l) r0
            com.apple.android.music.playback.util.SerializationUtils r2 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            java.lang.Object r0 = r2.jsonElementToValue(r0)
            r3.put(r1, r0)
            goto L11b
        L13b:
            return r3
        L13c:
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            fk.j r0 = fk.C4967j.f58324c
            java.lang.Object r3 = r4.a(r0, r3)
            return r3
        L145:
            java.util.Map r4 = (java.util.Map) r4
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            int r0 = r4.size()
            int r0 = p042bi.G.n(r0)
            r3.<init>(r0)
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L15e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L17e
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            gk.l r0 = (gk.l) r0
            com.apple.android.music.playback.util.SerializationUtils r2 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            java.lang.Object r0 = r2.jsonElementToValue(r0)
            r3.put(r1, r0)
            goto L15e
        L17e:
            return r3
        L17f:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
    }

    public static final java.lang.String serializeArtworkJoeColors(java.lang.String[] r2) {
            gk.c r0 = com.apple.android.music.playback.util.SerializationUtils.json
            bk.c<java.lang.String[]> r1 = com.apple.android.music.playback.util.SerializationUtils.nullableStringArraySerializer
            java.lang.String r2 = r0.d(r1, r2)
            return r2
    }

    public static final java.lang.String serializeStringObjectMap(java.util.Map<java.lang.String, ? extends java.lang.Object> r4) {
            if (r4 != 0) goto L5
            java.lang.String r4 = ""
            return r4
        L5:
            fk.o0 r0 = fk.o0.f58340a     // Catch: java.lang.Exception -> L14
            com.apple.android.music.playback.util.SerializationUtils$AnySerializer r0 = com.apple.android.music.playback.util.SerializationUtils.AnySerializer.INSTANCE     // Catch: java.lang.Exception -> L14
            fk.L r0 = p066ck.a.a(r0)     // Catch: java.lang.Exception -> L14
            gk.c r1 = com.apple.android.music.playback.util.SerializationUtils.json     // Catch: java.lang.Exception -> L14
            java.lang.String r4 = r1.d(r0, r4)     // Catch: java.lang.Exception -> L14
            return r4
        L14:
            r0 = move-exception
            r0.toString()
            gk.z r0 = new gk.z
            r0.<init>()
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L25:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L45
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.util.SerializationUtils r3 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            gk.l r1 = r3.convertToJsonElement(r1)
            r0.b(r1, r2)
            goto L25
        L45:
            gk.y r4 = r0.a()
            java.lang.String r4 = r4.toString()
            return r4
    }

    private final gk.l valueToJsonElement(java.lang.Object r5) {
            r4 = this;
            if (r5 != 0) goto L5
            gk.w r4 = gk.w.INSTANCE
            return r4
        L5:
            boolean r4 = r5 instanceof java.lang.String
            if (r4 == 0) goto L10
            java.lang.String r5 = (java.lang.String) r5
            gk.B r4 = gk.m.c(r5)
            return r4
        L10:
            boolean r4 = r5 instanceof java.lang.Number
            if (r4 == 0) goto L1b
            java.lang.Number r5 = (java.lang.Number) r5
            gk.B r4 = gk.m.b(r5)
            return r4
        L1b:
            boolean r4 = r5 instanceof java.lang.Boolean
            if (r4 == 0) goto L26
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            gk.B r4 = gk.m.a(r5)
            return r4
        L26:
            boolean r4 = r5 instanceof java.util.Map
            if (r4 == 0) goto L70
            if (r4 == 0) goto L2f
            java.util.Map r5 = (java.util.Map) r5
            goto L30
        L2f:
            r5 = 0
        L30:
            if (r5 != 0) goto L35
            gk.w r4 = gk.w.INSTANCE
            return r4
        L35:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            int r0 = r5.size()
            int r0 = p042bi.G.n(r0)
            r4.<init>(r0)
            java.util.Set r5 = r5.entrySet()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L4c:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.playback.util.SerializationUtils r2 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            gk.l r0 = r2.valueToJsonElement(r0)
            r4.put(r1, r0)
            goto L4c
        L6a:
            gk.y r5 = new gk.y
            r5.<init>(r4)
            return r5
        L70:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Gradient
            java.lang.String r0 = "data"
            java.lang.String r1 = "__type"
            if (r4 == 0) goto L96
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json
            com.apple.android.music.mediaapi.models.internals.Gradient$Companion r2 = com.apple.android.music.mediaapi.models.internals.Gradient.Companion
            bk.c r2 = r2.serializer()
            gk.l r4 = r4.c(r2, r5)
            gk.z r5 = new gk.z
            r5.<init>()
            java.lang.String r2 = "Gradient"
            E1.M.q(r5, r1, r2)
            r5.b(r4, r0)
            gk.y r4 = r5.a()
            return r4
        L96:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.Artwork
            if (r4 == 0) goto Lc6
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json     // Catch: java.lang.Exception -> Lb4
            com.apple.android.music.mediaapi.models.internals.ArtworkSerializer r2 = com.apple.android.music.mediaapi.models.internals.ArtworkSerializer.INSTANCE     // Catch: java.lang.Exception -> Lb4
            gk.l r4 = r4.c(r2, r5)     // Catch: java.lang.Exception -> Lb4
            gk.z r2 = new gk.z     // Catch: java.lang.Exception -> Lb4
            r2.<init>()     // Catch: java.lang.Exception -> Lb4
            java.lang.String r3 = "Artwork"
            E1.M.q(r2, r1, r3)     // Catch: java.lang.Exception -> Lb4
            r2.b(r4, r0)     // Catch: java.lang.Exception -> Lb4
            gk.y r4 = r2.a()     // Catch: java.lang.Exception -> Lb4
            goto Lf9
        Lb4:
            r4 = move-exception
            r4.toString()
            r5.toString()
            com.apple.android.music.mediaapi.models.internals.Artwork r5 = (com.apple.android.music.mediaapi.models.internals.Artwork) r5
            java.lang.String r4 = r5.toString()
            gk.B r4 = gk.m.c(r4)
            goto Lf9
        Lc6:
            boolean r4 = r5 instanceof com.apple.android.music.mediaapi.models.internals.EditorialVideo
            if (r4 == 0) goto Lfa
            gk.c r4 = com.apple.android.music.playback.util.SerializationUtils.json     // Catch: java.lang.Exception -> Le8
            com.apple.android.music.mediaapi.models.internals.EditorialVideo$Companion r2 = com.apple.android.music.mediaapi.models.internals.EditorialVideo.Companion     // Catch: java.lang.Exception -> Le8
            bk.c r2 = r2.serializer()     // Catch: java.lang.Exception -> Le8
            gk.l r4 = r4.c(r2, r5)     // Catch: java.lang.Exception -> Le8
            gk.z r2 = new gk.z     // Catch: java.lang.Exception -> Le8
            r2.<init>()     // Catch: java.lang.Exception -> Le8
            java.lang.String r3 = "EditorialVideo"
            E1.M.q(r2, r1, r3)     // Catch: java.lang.Exception -> Le8
            r2.b(r4, r0)     // Catch: java.lang.Exception -> Le8
            gk.y r4 = r2.a()     // Catch: java.lang.Exception -> Le8
            goto Lf9
        Le8:
            r4 = move-exception
            r4.toString()
            r5.toString()
            com.apple.android.music.mediaapi.models.internals.EditorialVideo r5 = (com.apple.android.music.mediaapi.models.internals.EditorialVideo) r5
            java.lang.String r4 = r5.toString()
            gk.B r4 = gk.m.c(r4)
        Lf9:
            return r4
        Lfa:
            boolean r4 = r5 instanceof java.util.List
            if (r4 == 0) goto L129
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r5, r0)
            r4.<init>(r0)
            java.util.Iterator r5 = r5.iterator()
        L10f:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L123
            java.lang.Object r0 = r5.next()
            com.apple.android.music.playback.util.SerializationUtils r1 = com.apple.android.music.playback.util.SerializationUtils.INSTANCE
            gk.l r0 = r1.valueToJsonElement(r0)
            r4.add(r0)
            goto L10f
        L123:
            gk.d r5 = new gk.d
            r5.<init>(r4)
            return r5
        L129:
            r5.toString()
            java.lang.String r4 = r5.toString()
            gk.B r4 = gk.m.c(r4)
            return r4
    }
}
