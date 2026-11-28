package com.apple.android.music.typeadapter;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0013\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\t2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001f\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/apple/android/music/typeadapter/StorePlatformDataSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/model/CollectionItemView;", "<init>", "()V", "Lgk/k;", "jsonDecoder", "Lgk/y;", "containerObject", "", "results", "", "parseContainerObject", "(Lgk/k;Lgk/y;Ljava/util/Map;)V", "resultsObject", "", "isProductResults", "parseResultsObject", "(Lgk/k;Lgk/y;Ljava/util/Map;Z)V", "Lek/d;", "encoder", "value", "serialize", "(Lek/d;Ljava/util/Map;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StorePlatformDataSerializer implements p044bk.c<java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView>> {
    public static final com.apple.android.music.typeadapter.StorePlatformDataSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.typeadapter.StorePlatformDataSerializer r0 = new com.apple.android.music.typeadapter.StorePlatformDataSerializer
            r0.<init>()
            com.apple.android.music.typeadapter.StorePlatformDataSerializer.INSTANCE = r0
            r0 = 0
            dk.e[] r0 = new p088dk.e[r0]
            java.lang.String r1 = "StorePlatformData"
            dk.f r0 = p088dk.h.b(r1, r0)
            com.apple.android.music.typeadapter.StorePlatformDataSerializer.descriptor = r0
            return
    }

    private StorePlatformDataSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    private final void parseContainerObject(gk.k r4, gk.y r5, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r6) {
            r3 = this;
            java.lang.String r0 = "results"
            java.lang.Object r0 = r5.get(r0)
            gk.l r0 = (gk.l) r0
            boolean r1 = r0 instanceof gk.y
            if (r1 == 0) goto L1c
            java.lang.String r5 = r5.toString()
            r1 = 0
            java.lang.String r2 = "product"
            boolean r5 = Gj.A.F(r5, r2, r1)
            gk.y r0 = (gk.y) r0
            r3.parseResultsObject(r4, r0, r6, r5)
        L1c:
            return
    }

    private final void parseResultsObject(gk.k r6, gk.y r7, java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> r8, boolean r9) {
            r5 = this;
            java.util.Map<java.lang.String, gk.l> r5 = r7.f58943a
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        La:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L53
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r0 = r7.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r7 = r7.getValue()
            gk.l r7 = (gk.l) r7
            gk.c r1 = r6.g()     // Catch: java.lang.Exception -> La
            ik.c r2 = r1.f58901b     // Catch: java.lang.Exception -> La
            java.lang.Class<com.apple.android.music.model.CollectionItemView> r3 = com.apple.android.music.model.CollectionItemView.class
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a     // Catch: java.lang.Exception -> La
            vi.d r3 = r4.b(r3)     // Catch: java.lang.Exception -> La
            java.lang.String r4 = "module"
            kotlin.jvm.internal.l.g(r2, r4)     // Catch: java.lang.Exception -> La
            bi.x r4 = p042bi.x.f36258a     // Catch: java.lang.Exception -> La
            bk.c r2 = r2.Q0(r3, r4)     // Catch: java.lang.Exception -> La
            if (r2 != 0) goto L42
            bk.f r2 = new bk.f     // Catch: java.lang.Exception -> La
            r2.<init>(r3)     // Catch: java.lang.Exception -> La
        L42:
            java.lang.Object r7 = r1.a(r2, r7)     // Catch: java.lang.Exception -> La
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7     // Catch: java.lang.Exception -> La
            r8.put(r0, r7)     // Catch: java.lang.Exception -> La
            if (r9 == 0) goto La
            java.lang.String r0 = "productItem"
            r8.put(r0, r7)     // Catch: java.lang.Exception -> La
            goto La
        L53:
            return
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.Map r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.Map<java.lang.String, com.apple.android.music.model.CollectionItemView> deserialize(ek.c r7) {
            r6 = this;
            java.lang.String r0 = "decoder"
            kotlin.jvm.internal.l.g(r7, r0)
            boolean r0 = r7 instanceof gk.k
            if (r0 == 0) goto Lc
            gk.k r7 = (gk.k) r7
            goto Ld
        Lc:
            r7 = 0
        Ld:
            if (r7 == 0) goto L93
            gk.l r0 = r7.A()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            boolean r2 = r0 instanceof gk.y
            if (r2 != 0) goto L1e
            goto L92
        L1e:
            gk.y r0 = (gk.y) r0
            java.lang.String r2 = "results"
            boolean r3 = r0.containsKey(r2)
            r4 = 0
            java.lang.String r5 = "works"
            if (r3 != 0) goto L76
            boolean r3 = r0.containsKey(r5)
            if (r3 == 0) goto L32
            goto L76
        L32:
            java.util.Map<java.lang.String, gk.l> r0 = r0.f58943a
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L3c:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L92
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            gk.l r2 = (gk.l) r2
            java.lang.String r5 = "lockup"
            boolean r5 = Gj.A.F(r3, r5, r4)
            if (r5 != 0) goto L6c
            java.lang.String r5 = "product"
            boolean r5 = Gj.A.F(r3, r5, r4)
            if (r5 != 0) goto L6c
            java.lang.String r5 = "artist"
            boolean r3 = Gj.A.F(r3, r5, r4)
            if (r3 == 0) goto L3c
        L6c:
            boolean r3 = r2 instanceof gk.y
            if (r3 == 0) goto L3c
            gk.y r2 = (gk.y) r2
            r6.parseContainerObject(r7, r2, r1)
            goto L3c
        L76:
            boolean r3 = r0.containsKey(r2)
            if (r3 == 0) goto L83
            java.lang.Object r0 = r0.get(r2)
            gk.l r0 = (gk.l) r0
            goto L89
        L83:
            java.lang.Object r0 = r0.get(r5)
            gk.l r0 = (gk.l) r0
        L89:
            boolean r2 = r0 instanceof gk.y
            if (r2 == 0) goto L92
            gk.y r0 = (gk.y) r0
            r6.parseResultsObject(r7, r0, r1, r4)
        L92:
            return r1
        L93:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "This serializer can only be used with JSON"
            r6.<init>(r7)
            throw r6
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.typeadapter.StorePlatformDataSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r1, java.util.Map<java.lang.String, ? extends com.apple.android.music.model.CollectionItemView> r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r1 instanceof gk.p
            if (r0 == 0) goto L11
            gk.p r1 = (gk.p) r1
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L1f
            gk.y r0 = new gk.y
            bi.y r2 = p042bi.y.f36259a
            r0.<init>(r2)
            r1.E(r0)
            return
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This serializer can only be used with JSON"
            r0.<init>(r1)
            throw r0
    }
}
