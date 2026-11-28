package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\u00020\u00118\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u0012\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;", "Lbk/c;", "", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "<init>", "()V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Map;", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Map;)V", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "getDescriptor$annotations", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RelationshipMapSerializer implements p044bk.c<java.util.Map<java.lang.String, ? extends com.apple.android.music.mediaapi.models.internals.Relationship>> {
    public static final com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;

    static {
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer r0 = new com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.INSTANCE = r0
            fk.o0 r0 = fk.o0.f58340a
            fk.g0 r0 = fk.o0.f58341b
            com.apple.android.music.mediaapi.models.internals.Relationship$Companion r1 = com.apple.android.music.mediaapi.models.internals.Relationship.Companion
            bk.c r1 = r1.serializer()
            dk.e r1 = r1.getDescriptor()
            java.lang.String r2 = "keyDescriptor"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "valueDescriptor"
            kotlin.jvm.internal.l.g(r1, r2)
            fk.D r2 = new fk.D
            r2.<init>(r0, r1)
            com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.descriptor = r2
            return
    }

    private RelationshipMapSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getDescriptor$annotations() {
            return
    }

    private static final kotlin.Unit serialize$lambda$14$lambda$13$lambda$12$lambda$10(com.apple.android.music.mediaapi.models.internals.Relationship r6, gk.AbstractC5005c r7, gk.e r8) {
            java.lang.String r0 = "$this$putJsonArray"
            kotlin.jvm.internal.l.g(r8, r0)
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getEntities()
            if (r6 == 0) goto L2b
            int r0 = r6.length
            r1 = 0
        Ld:
            if (r1 >= r0) goto L2b
            r2 = r6[r1]
            bk.f r3 = new bk.f
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.MediaEntity> r5 = com.apple.android.music.mediaapi.models.MediaEntity.class
            vi.d r4 = r4.b(r5)
            r3.<init>(r4)
            r7.getClass()
            gk.l r2 = hk.Z.a(r7, r2, r3)
            r8.a(r2)
            int r1 = r1 + 1
            goto Ld
        L2b:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    private static final kotlin.Unit serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(java.lang.String r1, gk.z r2) {
            java.lang.String r0 = "$this$putJsonObject"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "title"
            E1.M.q(r2, r0, r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.Map r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> deserialize(ek.c r23) {
            r22 = this;
            r0 = r23
            java.lang.String r1 = "decoder"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            boolean r2 = r0 instanceof gk.k
            if (r2 == 0) goto L13
            gk.k r0 = (gk.k) r0
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L18b
            gk.c r2 = r0.g()
            gk.l r0 = r0.A()
            boolean r4 = r0 instanceof gk.y
            if (r4 == 0) goto L18a
            java.util.Map r0 = (java.util.Map) r0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L2c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L18a
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r5 = r0.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r0 = r0.getValue()
            gk.l r0 = (gk.l) r0
            boolean r6 = r0 instanceof gk.y
            if (r6 == 0) goto L187
            kotlin.jvm.internal.F r6 = new kotlin.jvm.internal.F
            r6.<init>()
            r7 = 0
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
            r6.f62969a = r8
            gk.y r8 = gk.m.k(r0)
            java.lang.String r9 = "href"
            java.lang.Object r8 = r8.get(r9)
            gk.l r8 = (gk.l) r8
            if (r8 == 0) goto L70
            gk.B r8 = gk.m.l(r8)
            boolean r9 = r8 instanceof gk.w
            if (r9 == 0) goto L6a
            r8 = 0
            goto L6e
        L6a:
            java.lang.String r8 = r8.d()
        L6e:
            r10 = r8
            goto L71
        L70:
            r10 = 0
        L71:
            gk.y r8 = gk.m.k(r0)
            java.lang.String r9 = "next"
            java.lang.Object r8 = r8.get(r9)
            gk.l r8 = (gk.l) r8
            if (r8 == 0) goto L8f
            gk.B r8 = gk.m.l(r8)
            boolean r9 = r8 instanceof gk.w
            if (r9 == 0) goto L89
            r8 = 0
            goto L8d
        L89:
            java.lang.String r8 = r8.d()
        L8d:
            r11 = r8
            goto L90
        L8f:
            r11 = 0
        L90:
            gk.y r8 = gk.m.k(r0)
            java.lang.String r9 = "attributes"
            java.lang.Object r8 = r8.get(r9)
            gk.l r8 = (gk.l) r8
            if (r8 == 0) goto Lf1
            gk.y r8 = gk.m.k(r8)
            java.lang.String r9 = "title"
            java.lang.Object r9 = r8.get(r9)
            gk.l r9 = (gk.l) r9
            if (r9 == 0) goto Lba
            gk.B r9 = gk.m.l(r9)
            boolean r12 = r9 instanceof gk.w
            if (r12 == 0) goto Lb5
            goto Lba
        Lb5:
            java.lang.String r9 = r9.d()
            goto Lbb
        Lba:
            r9 = 0
        Lbb:
            java.lang.String r12 = "shortTitle"
            java.lang.Object r12 = r8.get(r12)
            gk.l r12 = (gk.l) r12
            if (r12 == 0) goto Ld3
            gk.B r12 = gk.m.l(r12)
            boolean r13 = r12 instanceof gk.w
            if (r13 == 0) goto Lce
            goto Ld3
        Lce:
            java.lang.String r12 = r12.d()
            goto Ld4
        Ld3:
            r12 = 0
        Ld4:
            java.lang.String r13 = "subtitle"
            java.lang.Object r8 = r8.get(r13)
            gk.l r8 = (gk.l) r8
            if (r8 == 0) goto Lec
            gk.B r8 = gk.m.l(r8)
            boolean r13 = r8 instanceof gk.w
            if (r13 == 0) goto Le7
            goto Lec
        Le7:
            java.lang.String r8 = r8.d()
            goto Led
        Lec:
            r8 = 0
        Led:
            r14 = r8
            r13 = r12
            r12 = r9
            goto Lf4
        Lf1:
            r12 = 0
            r13 = 0
            r14 = 0
        Lf4:
            gk.y r8 = gk.m.k(r0)
            java.lang.String r9 = "data"
            java.lang.Object r8 = r8.get(r9)
            gk.l r8 = (gk.l) r8
            if (r8 == 0) goto L13c
            gk.d r8 = gk.m.j(r8)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List<gk.l> r8 = r8.f58903a
            java.util.Iterator r8 = r8.iterator()
        L111:
            boolean r15 = r8.hasNext()
            if (r15 == 0) goto L134
            java.lang.Object r15 = r8.next()
            gk.l r15 = (gk.l) r15
            r2.getClass()     // Catch: java.lang.Exception -> L12d
            com.apple.android.music.mediaapi.models.MediaEntity$Companion r16 = com.apple.android.music.mediaapi.models.MediaEntity.Companion     // Catch: java.lang.Exception -> L12d
            bk.c r3 = r16.serializer()     // Catch: java.lang.Exception -> L12d
            java.lang.Object r3 = r2.a(r3, r15)     // Catch: java.lang.Exception -> L12d
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3     // Catch: java.lang.Exception -> L12d
            goto L12e
        L12d:
            r3 = 0
        L12e:
            if (r3 == 0) goto L111
            r9.add(r3)
            goto L111
        L134:
            com.apple.android.music.mediaapi.models.MediaEntity[] r3 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
            java.lang.Object[] r3 = r9.toArray(r3)
            r6.f62969a = r3
        L13c:
            gk.y r0 = gk.m.k(r0)
            java.lang.String r3 = "meta"
            java.lang.Object r0 = r0.get(r3)
            gk.l r0 = (gk.l) r0
            if (r0 == 0) goto L166
            r2.getClass()     // Catch: java.lang.Exception -> L160
            com.apple.android.music.mediaapi.models.internals.Meta$Companion r3 = com.apple.android.music.mediaapi.models.internals.Meta.Companion     // Catch: java.lang.Exception -> L160
            bk.c r3 = r3.serializer()     // Catch: java.lang.Exception -> L160
            bk.c r3 = p066ck.a.b(r3)     // Catch: java.lang.Exception -> L160
            java.lang.Object r3 = r2.a(r3, r0)     // Catch: java.lang.Exception -> L160
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L15e
            goto L167
        L15e:
            r0 = move-exception
            goto L162
        L160:
            r0 = move-exception
            r3 = 0
        L162:
            r0.getMessage()
            goto L167
        L166:
            r3 = 0
        L167:
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = new com.apple.android.music.mediaapi.models.internals.Relationship
            T r0 = r6.f62969a
            r15 = r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r15
            r6 = 0
            java.util.LinkedHashMap r16 = C9.G.h(r15, r6)
            r18 = r3
            com.apple.android.music.mediaapi.models.internals.Meta r18 = (com.apple.android.music.mediaapi.models.internals.Meta) r18
            r17 = 0
            r19 = 0
            r20 = 640(0x280, float:8.97E-43)
            r21 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r1.put(r5, r9)
            goto L2c
        L187:
            r6 = 0
            goto L2c
        L18a:
            return r1
        L18b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Expected JSON decoder"
            r0.<init>(r1)
            throw r0
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.Map r2 = (java.util.Map) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r7, java.util.Map<java.lang.String, com.apple.android.music.mediaapi.models.internals.Relationship> r8) {
            r6 = this;
            java.lang.String r6 = "encoder"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = "value"
            kotlin.jvm.internal.l.g(r8, r6)
            boolean r6 = r7 instanceof gk.p
            if (r6 == 0) goto L11
            gk.p r7 = (gk.p) r7
            goto L12
        L11:
            r7 = 0
        L12:
            if (r7 == 0) goto Laa
            gk.c r6 = r7.g()
            gk.z r0 = new gk.z
            r0.<init>()
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L25:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto La2
            java.lang.Object r1 = r8.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            gk.z r3 = new gk.z
            r3.<init>()
            java.lang.String r4 = r1.getHref()
            if (r4 == 0) goto L4d
            java.lang.String r5 = "href"
            E1.M.q(r3, r5, r4)
        L4d:
            java.lang.String r4 = r1.getNext()
            if (r4 == 0) goto L58
            java.lang.String r5 = "next"
            E1.M.q(r3, r5, r4)
        L58:
            java.lang.String r4 = r1.getTitle()
            if (r4 == 0) goto L6f
            gk.z r5 = new gk.z
            r5.<init>()
            serialize$lambda$14$lambda$13$lambda$12$lambda$8$lambda$7(r4, r5)
            gk.y r4 = r5.a()
            java.lang.String r5 = "attributes"
            r3.b(r4, r5)
        L6f:
            gk.e r4 = new gk.e
            r4.<init>()
            serialize$lambda$14$lambda$13$lambda$12$lambda$10(r1, r6, r4)
            gk.d r4 = r4.b()
            java.lang.String r5 = "data"
            r3.b(r4, r5)
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L98
            r6.getClass()
            com.apple.android.music.mediaapi.models.internals.Meta$Companion r4 = com.apple.android.music.mediaapi.models.internals.Meta.Companion
            bk.c r4 = r4.serializer()
            gk.l r1 = r6.c(r4, r1)
            java.lang.String r4 = "meta"
            r3.b(r1, r4)
        L98:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            gk.y r1 = r3.a()
            r0.b(r1, r2)
            goto L25
        La2:
            gk.y r6 = r0.a()
            r7.E(r6)
            return
        Laa:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Expected JSON encoder"
            r6.<init>(r7)
            throw r6
    }
}
