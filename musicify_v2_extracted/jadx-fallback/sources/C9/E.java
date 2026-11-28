package C9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class E {
    public static final com.apple.android.music.mediaapi.repository.MediaApiResponse a(java.util.Set r1, com.apple.android.music.mediaapi.repository.MediaApiResponse r2) {
            if (r2 == 0) goto L12
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L11
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Le
            goto L11
        Le:
            r2.setSources(r1)
        L11:
            return r2
        L12:
            r1 = 0
            return r1
    }

    public static final java.lang.Object b(java.util.List r7, p150gi.c r8) {
            boolean r0 = r8 instanceof C9.l
            if (r0 == 0) goto L13
            r0 = r8
            C9.l r0 = (C9.l) r0
            int r1 = r0.f2022d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2022d = r1
            goto L18
        L13:
            C9.l r0 = new C9.l
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f2021c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2022d
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.util.Iterator r7 = r0.f2020b
            kotlin.jvm.internal.F r2 = r0.f2019a
            p020ai.r.b(r8)
            goto L58
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.jvm.internal.F r8 = J3.C1367y.a(r8)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r2 = r8
        L3f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto Laa
            java.lang.Object r8 = r7.next()
            Nj.N r8 = (Nj.N) r8
            r0.f2019a = r2
            r0.f2020b = r7
            r0.f2022d = r4
            java.lang.Object r8 = r8.l(r0)
            if (r8 != r1) goto L58
            return r1
        L58:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto L68
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r8.getData()
            if (r5 == 0) goto L68
            int r5 = r5.length
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
        L68:
            if (r8 == 0) goto L3f
            T r5 = r2.f62969a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L75
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getData()
            goto L76
        L75:
            r5 = r3
        L76:
            if (r5 == 0) goto La7
            int r5 = r5.length
            if (r5 != 0) goto L7c
            goto La7
        L7c:
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r8.getData()
            if (r5 == 0) goto L3f
            int r5 = r5.length
            if (r5 != 0) goto L86
            goto L3f
        L86:
            T r5 = r2.f62969a
            com.apple.android.music.mediaapi.repository.MediaApiResponse r5 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r5
            if (r5 == 0) goto L3f
            if (r5 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r5.getData()
            if (r6 == 0) goto La2
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getData()
            kotlin.jvm.internal.l.d(r8)
            java.lang.Object[] r8 = p242la.C5335f0.F(r6, r8)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            goto La3
        La2:
            r8 = r3
        La3:
            r5.setData(r8)
            goto L3f
        La7:
            r2.f62969a = r8
            goto L3f
        Laa:
            T r7 = r2.f62969a
            r8 = r7
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r8
            if (r8 == 0) goto Lbc
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r8.getData()
            java.util.LinkedHashMap r0 = C9.G.h(r0, r3)
            r8.setIdsToIndex(r0)
        Lbc:
            return r7
    }

    public static final boolean c(java.util.Set<java.lang.Integer> r3) {
            r0 = 0
            if (r3 == 0) goto L28
            int r1 = r3.size()
            r2 = 2
            if (r1 < r2) goto L28
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Object r1 = p042bi.v.X(r0, r3)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != r2) goto L28
            r1 = 1
            java.lang.Object r3 = p042bi.v.X(r1, r3)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r3 != r1) goto L28
            return r1
        L28:
            return r0
    }

    public static final java.io.Serializable d(com.apple.android.music.mediaapi.models.MediaEntity r41, com.apple.android.music.mediaapi.models.MediaEntity r42, java.util.Set r43, java.util.Set r44, p150gi.c r45) {
            r0 = r41
            r1 = r42
            r2 = r43
            r3 = r44
            r4 = r45
            boolean r5 = r4 instanceof C9.m
            if (r5 == 0) goto L1d
            r5 = r4
            C9.m r5 = (C9.m) r5
            int r6 = r5.f2032k
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r8 = r6 & r7
            if (r8 == 0) goto L1d
            int r6 = r6 - r7
            r5.f2032k = r6
            goto L22
        L1d:
            C9.m r5 = new C9.m
            r5.<init>(r4)
        L22:
            java.lang.Object r4 = r5.f2031j
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            int r7 = r5.f2032k
            r8 = 0
            r9 = 1
            r10 = 5
            r11 = 3
            r12 = 4
            r13 = 2
            if (r7 == 0) goto Lc4
            if (r7 == r9) goto Laa
            if (r7 == r13) goto L8f
            if (r7 == r11) goto L74
            if (r7 == r12) goto L5b
            if (r7 != r10) goto L53
            kotlin.jvm.internal.F r0 = r5.f2030h
            kotlin.jvm.internal.F r1 = r5.f2029g
            kotlin.jvm.internal.F r2 = r5.f2028f
            kotlin.jvm.internal.F r3 = r5.f2027e
            java.lang.Object r6 = r5.f2026d
            kotlin.jvm.internal.F r6 = (kotlin.jvm.internal.F) r6
            java.lang.Object r7 = r5.f2025c
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r5.f2024b
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f2023a
            p020ai.r.b(r4)
            goto L2b4
        L53:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L5b:
            kotlin.jvm.internal.F r0 = r5.f2030h
            kotlin.jvm.internal.F r1 = r5.f2029g
            kotlin.jvm.internal.F r2 = r5.f2028f
            kotlin.jvm.internal.F r3 = r5.f2027e
            java.lang.Object r6 = r5.f2026d
            kotlin.jvm.internal.F r6 = (kotlin.jvm.internal.F) r6
            java.lang.Object r7 = r5.f2025c
            java.util.Map r7 = (java.util.Map) r7
            com.apple.android.music.mediaapi.models.MediaEntity r9 = r5.f2024b
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f2023a
            p020ai.r.b(r4)
            goto L282
        L74:
            java.lang.Object r0 = r5.f2026d
            java.util.Set r0 = (java.util.Set) r0
            java.lang.Object r1 = r5.f2025c
            java.util.Set r1 = (java.util.Set) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f2024b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f2023a
            p020ai.r.b(r4)
            r40 = r3
            r3 = r0
            r0 = r40
            r40 = r2
            r2 = r1
            r1 = r40
            goto L13d
        L8f:
            java.lang.Object r0 = r5.f2026d
            java.util.Set r0 = (java.util.Set) r0
            java.lang.Object r1 = r5.f2025c
            java.util.Set r1 = (java.util.Set) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f2024b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f2023a
            p020ai.r.b(r4)
            r40 = r3
            r3 = r0
            r0 = r40
            r40 = r2
            r2 = r1
            r1 = r40
            goto L11e
        Laa:
            java.lang.Object r0 = r5.f2026d
            java.util.Set r0 = (java.util.Set) r0
            java.lang.Object r1 = r5.f2025c
            java.util.Set r1 = (java.util.Set) r1
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f2024b
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r5.f2023a
            p020ai.r.b(r4)
            r40 = r3
            r3 = r0
            r0 = r40
            r40 = r2
            r2 = r1
            r1 = r40
            goto L100
        Lc4:
            p020ai.r.b(r4)
            if (r1 != 0) goto Lca
            return r0
        Lca:
            if (r0 != 0) goto Lcd
            return r1
        Lcd:
            if (r2 == 0) goto L121
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r13)
            boolean r4 = r2.contains(r4)
            if (r4 != r9) goto L121
            boolean r4 = c(r3)
            if (r4 == 0) goto L104
            java.util.Map r4 = r0.getRelationships()
            java.util.Map r7 = r1.getRelationships()
            C9.k r11 = new C9.k
            r13 = 0
            r11.<init>(r1, r13)
            r5.f2023a = r0
            r5.f2024b = r1
            r5.f2025c = r2
            r5.f2026d = r3
            r5.f2032k = r9
            java.lang.Object r4 = t(r4, r7, r3, r11, r5)
            if (r4 != r6) goto L100
            goto L2ab
        L100:
            java.util.Map r4 = (java.util.Map) r4
        L102:
            r7 = r4
            goto L140
        L104:
            java.util.Map r4 = r0.getRelationships()
            java.util.Map r7 = r1.getRelationships()
            r5.f2023a = r0
            r5.f2024b = r1
            r5.f2025c = r2
            r5.f2026d = r3
            r5.f2032k = r13
            java.lang.Object r4 = q(r4, r7, r5)
            if (r4 != r6) goto L11e
            goto L2ab
        L11e:
            java.util.Map r4 = (java.util.Map) r4
            goto L102
        L121:
            java.util.Map r4 = r0.getRelationships()
            java.util.Map r7 = r1.getRelationships()
            r5.f2023a = r0
            r5.f2024b = r1
            r5.f2025c = r2
            r5.f2026d = r3
            r5.f2032k = r11
            bi.z r11 = p042bi.z.f36260a
            java.lang.Object r4 = t(r4, r7, r11, r8, r5)
            if (r4 != r6) goto L13d
            goto L2ab
        L13d:
            java.util.Map r4 = (java.util.Map) r4
            goto L102
        L140:
            kotlin.jvm.internal.F r4 = new kotlin.jvm.internal.F
            r4.<init>()
            if (r2 == 0) goto L158
            java.lang.Integer r11 = new java.lang.Integer
            r11.<init>(r9)
            boolean r11 = r2.contains(r11)
            if (r11 != r9) goto L158
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r11 = r1.getLibraryAttributes()
            r4.f62969a = r11
        L158:
            kotlin.jvm.internal.F r11 = new kotlin.jvm.internal.F
            r11.<init>()
            if (r2 == 0) goto L1bf
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r12)
            boolean r13 = r2.contains(r13)
            if (r13 != r9) goto L1bf
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r0.getMeta()
            if (r13 == 0) goto L175
            java.util.Map r13 = r13.getAssociations()
            goto L176
        L175:
            r13 = r8
        L176:
            com.apple.android.music.mediaapi.models.internals.Meta r14 = r1.getMeta()
            if (r14 == 0) goto L181
            java.util.Map r14 = r14.getAssociations()
            goto L182
        L181:
            r14 = r8
        L182:
            if (r13 != 0) goto L18b
            if (r14 == 0) goto L189
            r14.size()
        L189:
            r13 = r14
            goto L1bd
        L18b:
            if (r14 != 0) goto L18e
            goto L1bd
        L18e:
            java.util.LinkedHashMap r13 = p042bi.H.B(r13)
            java.util.Set r14 = r14.entrySet()
            java.util.Iterator r14 = r14.iterator()
        L19a:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L1ba
            java.lang.Object r15 = r14.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r16 = r15.getKey()
            java.util.Objects.toString(r16)
            java.lang.Object r8 = r15.getKey()
            java.lang.Object r15 = r15.getValue()
            r13.put(r8, r15)
            r8 = 0
            goto L19a
        L1ba:
            r13.size()
        L1bd:
            r11.f62969a = r13
        L1bf:
            kotlin.jvm.internal.F r8 = new kotlin.jvm.internal.F
            r8.<init>()
            if (r2 == 0) goto L23a
            java.lang.Integer r13 = new java.lang.Integer
            r14 = 16
            r13.<init>(r14)
            boolean r13 = r2.contains(r13)
            if (r13 != r9) goto L23a
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r0.getMeta()
            if (r13 == 0) goto L1de
            com.apple.android.music.mediaapi.models.internals.Views r13 = r13.getViews()
            goto L1df
        L1de:
            r13 = 0
        L1df:
            com.apple.android.music.mediaapi.models.internals.Meta r14 = r1.getMeta()
            if (r14 == 0) goto L1ea
            com.apple.android.music.mediaapi.models.internals.Views r14 = r14.getViews()
            goto L1eb
        L1ea:
            r14 = 0
        L1eb:
            if (r13 != 0) goto L1ef
            r13 = r14
            goto L238
        L1ef:
            if (r14 != 0) goto L1f2
            goto L238
        L1f2:
            java.util.LinkedHashSet r15 = new java.util.LinkedHashSet
            r15.<init>()
            java.lang.String[] r14 = r14.getOrder()
            if (r14 == 0) goto L20f
            int r12 = r14.length
            r9 = 0
        L1ff:
            if (r9 >= r12) goto L20f
            r10 = r14[r9]
            boolean r19 = r15.contains(r10)
            if (r19 != 0) goto L20c
            r15.add(r10)
        L20c:
            int r9 = r9 + 1
            goto L1ff
        L20f:
            java.lang.String[] r9 = r13.getOrder()
            if (r9 == 0) goto L227
            int r10 = r9.length
            r12 = 0
        L217:
            if (r12 >= r10) goto L227
            r13 = r9[r12]
            boolean r14 = r15.contains(r13)
            if (r14 != 0) goto L224
            r15.add(r13)
        L224:
            int r12 = r12 + 1
            goto L217
        L227:
            com.apple.android.music.mediaapi.models.internals.Views r13 = new com.apple.android.music.mediaapi.models.internals.Views
            r13.<init>()
            r9 = 0
            java.lang.String[] r9 = new java.lang.String[r9]
            java.lang.Object[] r9 = r15.toArray(r9)
            java.lang.String[] r9 = (java.lang.String[]) r9
            r13.setOrder(r9)
        L238:
            r8.f62969a = r13
        L23a:
            kotlin.jvm.internal.F r9 = new kotlin.jvm.internal.F
            r9.<init>()
            if (r2 == 0) goto L2bb
            java.lang.Integer r10 = new java.lang.Integer
            r12 = 8
            r10.<init>(r12)
            boolean r2 = r2.contains(r10)
            r10 = 1
            if (r2 != r10) goto L2bb
            c(r3)
            boolean r2 = c(r3)
            if (r2 == 0) goto L28a
            java.util.Map r2 = r0.getViews()
            java.util.Map r10 = r1.getViews()
            r5.f2023a = r0
            r5.f2024b = r1
            r5.f2025c = r7
            r5.f2026d = r4
            r5.f2027e = r11
            r5.f2028f = r8
            r5.f2029g = r9
            r5.f2030h = r9
            r12 = 4
            r5.f2032k = r12
            java.lang.Object r2 = u(r2, r10, r3, r5)
            if (r2 != r6) goto L27a
            goto L2ab
        L27a:
            r5 = r0
            r6 = r4
            r0 = r9
            r3 = r11
            r9 = r1
            r4 = r2
            r2 = r8
            r1 = r0
        L282:
            java.util.Map r4 = (java.util.Map) r4
        L284:
            r8 = r9
            r9 = r1
            r1 = r8
            r8 = r2
            r11 = r3
            goto L2b7
        L28a:
            java.util.Map r2 = r0.getViews()
            java.util.Map r3 = r1.getViews()
            r5.f2023a = r0
            r5.f2024b = r1
            r5.f2025c = r7
            r5.f2026d = r4
            r5.f2027e = r11
            r5.f2028f = r8
            r5.f2029g = r9
            r5.f2030h = r9
            r10 = 5
            r5.f2032k = r10
            java.lang.Object r2 = q(r2, r3, r5)
            if (r2 != r6) goto L2ac
        L2ab:
            return r6
        L2ac:
            r5 = r0
            r6 = r4
            r0 = r9
            r3 = r11
            r9 = r1
            r4 = r2
            r2 = r8
            r1 = r0
        L2b4:
            java.util.Map r4 = (java.util.Map) r4
            goto L284
        L2b7:
            r0.f62969a = r4
            r0 = r5
            r4 = r6
        L2bb:
            T r2 = r4.f62969a
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r2 = (com.apple.android.music.mediaapi.models.internals.LibraryAttributes) r2
            r0.setLibraryAttributes(r2)
            r0.setRelationships(r7)
            com.apple.android.music.mediaapi.models.internals.Attributes r2 = r0.getAttributes()
            r0.setAttributes(r2)
            T r2 = r9.f62969a
            java.util.Map r2 = (java.util.Map) r2
            r0.setViews(r2)
            T r2 = r11.f62969a
            if (r2 == 0) goto L326
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 != 0) goto L319
            com.apple.android.music.mediaapi.models.internals.Meta r12 = new com.apple.android.music.mediaapi.models.internals.Meta
            r36 = 0
            r37 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r38 = 33554431(0x1ffffff, float:9.403954E-38)
            r39 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            r0.setMeta(r12)
        L319:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 == 0) goto L326
            T r3 = r11.f62969a
            java.util.Map r3 = (java.util.Map) r3
            r2.setAssociations(r3)
        L326:
            T r2 = r8.f62969a
            if (r2 == 0) goto L376
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 != 0) goto L369
            com.apple.android.music.mediaapi.models.internals.Meta r9 = new com.apple.android.music.mediaapi.models.internals.Meta
            r33 = 0
            r34 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r35 = 33554431(0x1ffffff, float:9.403954E-38)
            r36 = 0
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36)
            r0.setMeta(r9)
        L369:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 == 0) goto L376
            T r3 = r8.f62969a
            com.apple.android.music.mediaapi.models.internals.Views r3 = (com.apple.android.music.mediaapi.models.internals.Views) r3
            r2.setViews(r3)
        L376:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r1.getMeta()
            if (r2 == 0) goto L381
            java.lang.String r2 = r2.getRole()
            goto L382
        L381:
            r2 = 0
        L382:
            if (r2 == 0) goto L3d2
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 != 0) goto L3bd
            com.apple.android.music.mediaapi.models.internals.Meta r3 = new com.apple.android.music.mediaapi.models.internals.Meta
            r27 = 0
            r28 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 33554431(0x1ffffff, float:9.403954E-38)
            r30 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            r0.setMeta(r3)
        L3bd:
            com.apple.android.music.mediaapi.models.internals.Meta r2 = r0.getMeta()
            if (r2 == 0) goto L3d2
            com.apple.android.music.mediaapi.models.internals.Meta r1 = r1.getMeta()
            if (r1 == 0) goto L3ce
            java.lang.String r8 = r1.getRole()
            goto L3cf
        L3ce:
            r8 = 0
        L3cf:
            r2.setRole(r8)
        L3d2:
            return r0
    }

    public static final java.lang.Object e(com.apple.android.music.mediaapi.repository.MediaApiResponse r4, p150gi.c r5) {
            boolean r0 = r5 instanceof C9.n
            if (r0 == 0) goto L13
            r0 = r5
            C9.n r0 = (C9.n) r0
            int r1 = r0.f2035c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2035c = r1
            goto L18
        L13:
            C9.n r0 = new C9.n
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f2034b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2035c
            switch(r2) {
                case 0: goto L54;
                case 1: goto L50;
                case 2: goto L4c;
                case 3: goto L48;
                case 4: goto L44;
                case 5: goto L3f;
                case 6: goto L3a;
                case 7: goto L3a;
                case 8: goto L35;
                case 9: goto L2e;
                case 10: goto L29;
                default: goto L21;
            }
        L21:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L29:
            p020ai.r.b(r5)
            goto L11f
        L2e:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r0.f2033a
            p020ai.r.b(r5)
            goto L10d
        L35:
            p020ai.r.b(r5)
            goto Le8
        L3a:
            p020ai.r.b(r5)
            goto L132
        L3f:
            p020ai.r.b(r5)
            goto Lc0
        L44:
            p020ai.r.b(r5)
            goto Lae
        L48:
            p020ai.r.b(r5)
            goto L9c
        L4c:
            p020ai.r.b(r5)
            goto L8a
        L50:
            p020ai.r.b(r5)
            goto L78
        L54:
            p020ai.r.b(r5)
            if (r4 == 0) goto L135
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r4.getData()
            if (r5 == 0) goto L135
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 != 0) goto L69
            goto L135
        L69:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Room
            if (r2 == 0) goto L7b
            r4 = 1
            r0.f2035c = r4
            java.lang.Object r4 = k(r5, r0)
            if (r4 != r1) goto L78
            goto L131
        L78:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L7b:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Grouping
            if (r2 == 0) goto L8d
            r4 = 2
            r0.f2035c = r4
            java.lang.Object r4 = h(r5, r0)
            if (r4 != r1) goto L8a
            goto L131
        L8a:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L8d:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.AppleCurator
            if (r2 == 0) goto L9f
            r4 = 3
            r0.f2035c = r4
            java.lang.Object r4 = f(r5, r0)
            if (r4 != r1) goto L9c
            goto L131
        L9c:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L9f:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Curator
            if (r2 == 0) goto Lb1
            r4 = 4
            r0.f2035c = r4
            java.lang.Object r4 = g(r5, r0)
            if (r4 != r1) goto Lae
            goto L131
        Lae:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lb1:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r2 == 0) goto Lc3
            r5 = 5
            r0.f2035c = r5
            java.lang.Object r4 = j(r4, r0)
            if (r4 != r1) goto Lc0
            goto L131
        Lc0:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Lc3:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r2 != 0) goto L122
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.Song
            if (r2 == 0) goto Lcc
            goto L122
        Lcc:
            boolean r2 = r5 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r2 == 0) goto Lfb
            java.util.Map r2 = r5.getViews()
            if (r2 == 0) goto Leb
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto Ldd
            goto Leb
        Ldd:
            r4 = 8
            r0.f2035c = r4
            java.lang.Object r4 = m(r5, r0)
            if (r4 != r1) goto Le8
            goto L131
        Le8:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        Leb:
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto L132
            r5 = 7
            r0.f2035c = r5
            java.lang.Object r4 = l(r4, r0)
            if (r4 != r1) goto L132
            goto L131
        Lfb:
            java.util.Map r4 = r5.getViews()
            r0.f2033a = r5
            r2 = 9
            r0.f2035c = r2
            java.lang.Object r4 = n(r4, r0)
            if (r4 != r1) goto L10c
            goto L131
        L10c:
            r4 = r5
        L10d:
            java.util.Map r4 = r4.getRelationships()
            r5 = 0
            r0.f2033a = r5
            r5 = 10
            r0.f2035c = r5
            java.lang.Object r4 = n(r4, r0)
            if (r4 != r1) goto L11f
            goto L131
        L11f:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L122:
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getData()
            if (r4 == 0) goto L132
            r5 = 6
            r0.f2035c = r5
            java.lang.Object r4 = i(r4, r0)
            if (r4 != r1) goto L132
        L131:
            return r1
        L132:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L135:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object f(com.apple.android.music.mediaapi.models.MediaEntity r4, p150gi.c r5) {
            boolean r0 = r5 instanceof C9.o
            if (r0 == 0) goto L13
            r0 = r5
            C9.o r0 = (C9.o) r0
            int r1 = r0.f2037b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2037b = r1
            goto L18
        L13:
            C9.o r0 = new C9.o
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f2036a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2037b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L5e
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            java.lang.System.currentTimeMillis()
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L52
            java.lang.String r5 = "grouping"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L52
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L52
            java.lang.Object r4 = p042bi.n.S(r4)
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            goto L53
        L52:
            r4 = 0
        L53:
            if (r4 == 0) goto L5e
            r0.f2037b = r3
            java.lang.Object r4 = h(r4, r0)
            if (r4 != r1) goto L5e
            return r1
        L5e:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object g(com.apple.android.music.mediaapi.models.MediaEntity r4, p150gi.c r5) {
            boolean r0 = r5 instanceof C9.p
            if (r0 == 0) goto L13
            r0 = r5
            C9.p r0 = (C9.p) r0
            int r1 = r0.f2039b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2039b = r1
            goto L18
        L13:
            C9.p r0 = new C9.p
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f2038a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2039b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L56
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            java.lang.System.currentTimeMillis()
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L44
            java.lang.String r5 = "playlists"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            goto L45
        L44:
            r4 = 0
        L45:
            if (r4 == 0) goto L56
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L56
            r0.f2039b = r3
            java.lang.Object r4 = i(r4, r0)
            if (r4 != r1) goto L56
            return r1
        L56:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object h(com.apple.android.music.mediaapi.models.MediaEntity r9, p150gi.c r10) {
            boolean r0 = r10 instanceof C9.q
            if (r0 == 0) goto L13
            r0 = r10
            C9.q r0 = (C9.q) r0
            int r1 = r0.f2046g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2046g = r1
            goto L18
        L13:
            C9.q r0 = new C9.q
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2045f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2046g
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r9 = r0.f2044e
            int r2 = r0.f2043d
            int r4 = r0.f2042c
            long r5 = r0.f2040a
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r0.f2041b
            p020ai.r.b(r10)
            goto Laa
        L32:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3a:
            p020ai.r.b(r10)
            long r4 = java.lang.System.currentTimeMillis()
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lad
            java.lang.String r10 = "tabs"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lad
            java.lang.Object r9 = p042bi.n.S(r9)
            com.apple.android.music.mediaapi.models.MediaEntity r9 = (com.apple.android.music.mediaapi.models.MediaEntity) r9
            if (r9 == 0) goto Lad
            java.util.Map r9 = r9.getRelationships()
            if (r9 == 0) goto Lad
            java.lang.String r10 = "children"
            java.lang.Object r9 = r9.get(r10)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            if (r9 == 0) goto Lad
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getEntities()
            if (r9 == 0) goto Lad
            int r10 = r9.length
            r2 = 0
            r7 = r9
            r9 = r10
            r10 = r2
            r5 = r4
        L7b:
            if (r2 >= r9) goto Lad
            r4 = r7[r2]
            int r10 = r10 + r3
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto Lab
            java.lang.String r8 = "contents"
            java.lang.Object r4 = r4.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto Lab
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto Lab
            r0.f2041b = r7
            r0.f2040a = r5
            r0.f2042c = r10
            r0.f2043d = r2
            r0.f2044e = r9
            r0.f2046g = r3
            java.lang.Object r4 = i(r4, r0)
            if (r4 != r1) goto La9
            return r1
        La9:
            r4 = r10
        Laa:
            r10 = r4
        Lab:
            int r2 = r2 + r3
            goto L7b
        Lad:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static final java.lang.Object i(com.apple.android.music.mediaapi.models.MediaEntity[] r35, p150gi.c r36) {
            r0 = r35
            r1 = r36
            boolean r2 = r1 instanceof C9.r
            if (r2 == 0) goto L17
            r2 = r1
            C9.r r2 = (C9.r) r2
            int r3 = r2.f2053g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f2053g = r3
            goto L1c
        L17:
            C9.r r2 = new C9.r
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f2052f
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f2053g
            r5 = 1
            r6 = 0
            r7 = 0
            r8 = 3
            r9 = 2
            if (r4 == 0) goto L63
            if (r4 == r5) goto L5d
            if (r4 == r9) goto L4a
            if (r4 != r8) goto L42
            long r10 = r2.f2051e
            java.util.List r0 = r2.f2050d
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r4 = r2.f2049c
            java.util.Map r12 = r2.f2048b
            java.util.Map r12 = (java.util.Map) r12
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r2.f2047a
            p020ai.r.b(r1)
            goto L1cd
        L42:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4a:
            long r10 = r2.f2051e
            java.util.List r0 = r2.f2050d
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r4 = r2.f2049c
            java.util.Map r12 = r2.f2048b
            java.util.Map r12 = (java.util.Map) r12
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r2.f2047a
            p020ai.r.b(r1)
            goto L15d
        L5d:
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r2.f2047a
            p020ai.r.b(r1)
            goto L78
        L63:
            p020ai.r.b(r1)
            int r1 = r0.length
            if (r1 != 0) goto L6c
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L6c:
            r2.f2047a = r0
            r2.f2053g = r5
            java.lang.Object r1 = o(r0, r2)
            if (r1 != r3) goto L78
            goto L1cc
        L78:
            long r10 = java.lang.System.currentTimeMillis()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            int r4 = r0.length
            r12 = r7
        L83:
            if (r12 >= r4) goto L93
            r13 = r0[r12]
            com.apple.android.music.mediaapi.models.internals.Attributes r14 = r13.getAttributes()
            if (r14 == 0) goto L90
            r1.add(r13)
        L90:
            int r12 = r12 + 1
            goto L83
        L93:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Iterator r1 = r1.iterator()
        L9c:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto Lc6
            java.lang.Object r12 = r1.next()
            r13 = r12
            com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            int r13 = r13.getContentType()
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r13)
            java.lang.Object r13 = r4.get(r14)
            if (r13 != 0) goto Lc0
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            r4.put(r14, r13)
        Lc0:
            java.util.List r13 = (java.util.List) r13
            r13.add(r12)
            goto L9c
        Lc6:
            java.util.Set r1 = r4.keySet()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r13 = r0
        Ld1:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1ec
            java.lang.Object r0 = r1.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r0)
            int r14 = r12.intValue()
            r15 = 4
            if (r14 == r15) goto L11d
            int r14 = r12.intValue()
            r15 = 6
            if (r14 == r15) goto L11d
            int r14 = r12.intValue()
            if (r14 == r8) goto L11d
            int r14 = r12.intValue()
            if (r14 == r5) goto L11d
            int r14 = r12.intValue()
            r15 = 36
            if (r14 == r15) goto L11d
            int r14 = r12.intValue()
            if (r14 == r9) goto L11d
            int r14 = r12.intValue()
            r15 = 30
            if (r14 == r15) goto L11d
            int r12 = r12.intValue()
            r14 = 5
            if (r12 != r14) goto Ld1
        L11d:
            java.lang.Integer r12 = new java.lang.Integer
            r12.<init>(r0)
            java.lang.Object r0 = r4.get(r12)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L135
            java.util.Collection r0 = (java.util.Collection) r0
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = new com.apple.android.music.mediaapi.models.MediaEntity[r7]
            java.lang.Object[] r0 = r0.toArray(r12)
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r0
            goto L136
        L135:
            r0 = r6
        L136:
            java.util.ArrayList r0 = C9.G.v(r0)
            boolean r12 = r0.isEmpty()
            if (r12 != 0) goto L1e7
            r2.f2047a = r13
            r12 = r4
            java.util.Map r12 = (java.util.Map) r12
            r2.f2048b = r12
            r2.f2049c = r1
            r2.f2050d = r0
            r2.f2051e = r10
            r2.f2053g = r9
            java.lang.Object r12 = C9.C1012e.h(r0, r2)
            if (r12 != r3) goto L157
            goto L1cc
        L157:
            r34 = r4
            r4 = r1
            r1 = r12
            r12 = r34
        L15d:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
            if (r1 == 0) goto L16c
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r1.getData()
            java.util.LinkedHashMap r14 = C9.G.h(r14, r6)
            r1.setIdsToIndex(r14)
        L16c:
            if (r1 == 0) goto L1cd
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r1.getData()
            if (r14 == 0) goto L1cd
            int r14 = r14.length
            if (r14 <= 0) goto L1cd
            java.util.LinkedHashMap r20 = C9.G.h(r13, r6)
            com.apple.android.music.mediaapi.models.internals.Relationship r21 = new com.apple.android.music.mediaapi.models.internals.Relationship
            com.apple.android.music.mediaapi.models.MediaEntity[] r27 = r1.getData()
            java.util.Map r28 = r1.getIdsToIndex()
            r30 = 0
            r31 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r29 = 0
            r32 = 927(0x39f, float:1.299E-42)
            r33 = 0
            r21.<init>(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r19 = r13
            r1 = r21
            com.apple.android.music.mediaapi.models.internals.Relationship r13 = new com.apple.android.music.mediaapi.models.internals.Relationship
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r21 = 0
            r24 = 927(0x39f, float:1.299E-42)
            r13.<init>(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r14 = r13
            r13 = r19
            r2.f2047a = r13
            r15 = r12
            java.util.Map r15 = (java.util.Map) r15
            r2.f2048b = r15
            r2.f2049c = r4
            r15 = r0
            java.util.List r15 = (java.util.List) r15
            r2.f2050d = r15
            r2.f2051e = r10
            r2.f2053g = r8
            java.io.Serializable r1 = p(r14, r1, r2)
            if (r1 != r3) goto L1cd
        L1cc:
            return r3
        L1cd:
            r1 = r4
            r4 = r12
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L1d5:
            boolean r12 = r0.hasNext()
            if (r12 == 0) goto L1e7
            java.lang.Object r12 = r0.next()
            M6.d r12 = (M6.d) r12
            if (r12 == 0) goto L1d5
            r12.d()
            goto L1d5
        L1e7:
            java.lang.System.currentTimeMillis()
            goto Ld1
        L1ec:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final java.lang.Object j(com.apple.android.music.mediaapi.repository.MediaApiResponse r16, p150gi.c r17) {
            r0 = r17
            boolean r1 = r0 instanceof C9.s
            if (r1 == 0) goto L15
            r1 = r0
            C9.s r1 = (C9.s) r1
            int r2 = r1.f2062j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f2062j = r2
            goto L1a
        L15:
            C9.s r1 = new C9.s
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f2061h
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r1.f2062j
            java.lang.String r5 = "contents"
            r6 = 0
            r7 = 2
            r8 = 1
            if (r3 == 0) goto L54
            if (r3 == r8) goto L46
            if (r3 != r7) goto L3e
            int r3 = r1.f2060g
            int r9 = r1.f2059f
            int r10 = r1.f2058e
            int r11 = r1.f2057d
            long r12 = r1.f2054a
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r1.f2056c
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r1.f2055b
            p020ai.r.b(r0)
            goto Lcf
        L3e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L46:
            int r3 = r1.f2058e
            int r9 = r1.f2057d
            long r10 = r1.f2054a
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r1.f2056c
            com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r1.f2055b
            p020ai.r.b(r0)
            goto L92
        L54:
            p020ai.r.b(r0)
            long r9 = java.lang.System.currentTimeMillis()
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r16.getData()
            if (r0 == 0) goto Ld7
            int r3 = r0.length
            r13 = r0
            r10 = r9
            r9 = r6
        L65:
            if (r9 >= r3) goto Ld7
            r0 = r13[r9]
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r0.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto L77
        L76:
            r0 = 0
        L77:
            if (r0 == 0) goto Ld5
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r0.getEntities()
            if (r12 == 0) goto Ld5
            r1.f2055b = r13
            r1.f2056c = r12
            r1.f2054a = r10
            r1.f2057d = r9
            r1.f2058e = r3
            r1.f2062j = r8
            java.lang.Object r0 = i(r12, r1)
            if (r0 != r2) goto L92
            goto Lce
        L92:
            int r0 = r12.length
            r14 = r12
            r15 = r13
            r12 = r10
            r10 = r3
            r11 = r9
            r3 = r0
            r9 = r6
        L9a:
            if (r9 >= r3) goto Ld1
            r0 = r14[r9]
            boolean r4 = r0 instanceof com.apple.android.music.mediaapi.models.Recommendation
            if (r4 == 0) goto Lcf
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r0.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            goto Lb0
        Laf:
            r0 = 0
        Lb0:
            if (r0 == 0) goto Lcf
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto Lcf
            r1.f2055b = r15
            r1.f2056c = r14
            r1.f2054a = r12
            r1.f2057d = r11
            r1.f2058e = r10
            r1.f2059f = r9
            r1.f2060g = r3
            r1.f2062j = r7
            java.lang.Object r0 = i(r0, r1)
            if (r0 != r2) goto Lcf
        Lce:
            return r2
        Lcf:
            int r9 = r9 + r8
            goto L9a
        Ld1:
            r3 = r10
            r9 = r11
            r10 = r12
            r13 = r15
        Ld5:
            int r9 = r9 + r8
            goto L65
        Ld7:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final java.lang.Object k(com.apple.android.music.mediaapi.models.MediaEntity r4, p150gi.c r5) {
            boolean r0 = r5 instanceof C9.t
            if (r0 == 0) goto L13
            r0 = r5
            C9.t r0 = (C9.t) r0
            int r1 = r0.f2064b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2064b = r1
            goto L18
        L13:
            C9.t r0 = new C9.t
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f2063a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2064b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r5)
            goto L54
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r5)
            java.lang.System.currentTimeMillis()
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L54
            java.lang.String r5 = "contents"
            java.lang.Object r4 = r4.get(r5)
            com.apple.android.music.mediaapi.models.internals.Relationship r4 = (com.apple.android.music.mediaapi.models.internals.Relationship) r4
            if (r4 == 0) goto L54
            com.apple.android.music.mediaapi.models.MediaEntity[] r4 = r4.getEntities()
            if (r4 == 0) goto L54
            r0.f2064b = r3
            java.lang.Object r4 = i(r4, r0)
            if (r4 != r1) goto L54
            return r1
        L54:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final java.lang.Object l(com.apple.android.music.mediaapi.models.MediaEntity[] r8, p150gi.c r9) {
            boolean r0 = r9 instanceof C9.u
            if (r0 == 0) goto L13
            r0 = r9
            C9.u r0 = (C9.u) r0
            int r1 = r0.f2066b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2066b = r1
            goto L18
        L13:
            C9.u r0 = new C9.u
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f2065a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2066b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r9)
            goto L6d
        L27:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L2f:
            p020ai.r.b(r9)
            int r9 = r8.length
            java.lang.System.currentTimeMillis()
            java.util.ArrayList r9 = new java.util.ArrayList
            int r2 = r8.length
            r9.<init>(r2)
            int r2 = r8.length
            r4 = 0
            r5 = r4
        L3f:
            if (r5 >= r2) goto L5c
            r6 = r8[r5]
            boolean r7 = r6 instanceof com.apple.android.music.mediaapi.models.MusicSummaries
            if (r7 == 0) goto L4b
            r7 = r6
            com.apple.android.music.mediaapi.models.MusicSummaries r7 = (com.apple.android.music.mediaapi.models.MusicSummaries) r7
            goto L4c
        L4b:
            r7 = 0
        L4c:
            if (r7 == 0) goto L56
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.unwrapEntity()
            if (r7 != 0) goto L55
            goto L56
        L55:
            r6 = r7
        L56:
            r9.add(r6)
            int r5 = r5 + 1
            goto L3f
        L5c:
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = new com.apple.android.music.mediaapi.models.MediaEntity[r4]
            java.lang.Object[] r8 = r9.toArray(r8)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = (com.apple.android.music.mediaapi.models.MediaEntity[]) r8
            r0.f2066b = r3
            java.lang.Object r8 = i(r8, r0)
            if (r8 != r1) goto L6d
            return r1
        L6d:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }

    public static final java.lang.Object m(com.apple.android.music.mediaapi.models.MediaEntity r12, p150gi.c r13) {
            boolean r0 = r13 instanceof C9.v
            if (r0 == 0) goto L13
            r0 = r13
            C9.v r0 = (C9.v) r0
            int r1 = r0.f2073g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2073g = r1
            goto L18
        L13:
            C9.v r0 = new C9.v
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f2072f
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2073g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3b
            if (r2 != r4) goto L33
            int r12 = r0.f2071e
            int r2 = r0.f2070d
            long r5 = r0.f2069c
            java.lang.String[] r7 = r0.f2068b
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r0.f2067a
            p020ai.r.b(r13)
            goto La6
        L33:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L3b:
            p020ai.r.b(r13)
            com.apple.android.music.mediaapi.models.internals.Meta r13 = r12.getMeta()
            if (r13 == 0) goto L4f
            com.apple.android.music.mediaapi.models.internals.Views r13 = r13.getViews()
            if (r13 == 0) goto L4f
            java.lang.String[] r13 = r13.getOrder()
            goto L50
        L4f:
            r13 = r3
        L50:
            if (r13 == 0) goto L58
            int r2 = r13.length
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r2)
        L58:
            long r5 = java.lang.System.currentTimeMillis()
            if (r13 == 0) goto La9
            int r2 = r13.length
            r7 = 0
            r11 = r13
            r13 = r12
            r12 = r2
            r2 = r7
            r7 = r11
        L65:
            if (r2 >= r12) goto La9
            r8 = r7[r2]
            java.util.Map r9 = r13.getViews()
            if (r9 == 0) goto L76
            java.lang.Object r8 = r9.get(r8)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            goto L77
        L76:
            r8 = r3
        L77:
            if (r8 == 0) goto L7c
            r8.getTitle()
        L7c:
            if (r8 == 0) goto L8a
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r8.getEntities()
            if (r9 == 0) goto L8a
            int r9 = r9.length
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
        L8a:
            if (r8 == 0) goto La7
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
            if (r8 == 0) goto La7
            r0.f2067a = r13
            r0.f2068b = r7
            r0.f2069c = r5
            r0.f2070d = r2
            r0.f2071e = r12
            r0.f2073g = r4
            java.lang.Object r8 = l(r8, r0)
            if (r8 != r1) goto La5
            return r1
        La5:
            r8 = r13
        La6:
            r13 = r8
        La7:
            int r2 = r2 + r4
            goto L65
        La9:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
    }

    public static final java.lang.Object n(java.util.Map r9, p150gi.c r10) {
            boolean r0 = r10 instanceof C9.w
            if (r0 == 0) goto L13
            r0 = r10
            C9.w r0 = (C9.w) r0
            int r1 = r0.f2078e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2078e = r1
            goto L18
        L13:
            C9.w r0 = new C9.w
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f2077d
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2078e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            long r4 = r0.f2076c
            java.util.Iterator r9 = r0.f2075b
            java.util.Map r2 = r0.f2074a
            java.util.Map r2 = (java.util.Map) r2
            p020ai.r.b(r10)
            goto L9d
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L38:
            p020ai.r.b(r10)
            if (r9 == 0) goto L42
            java.util.Set r10 = r9.keySet()
            goto L43
        L42:
            r10 = 0
        L43:
            if (r10 == 0) goto L4e
            int r2 = r10.size()
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r2)
        L4e:
            long r4 = java.lang.System.currentTimeMillis()
            if (r10 == 0) goto L9f
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.Iterator r10 = r10.iterator()
            r8 = r10
            r10 = r9
            r9 = r8
        L5d:
            boolean r2 = r9.hasNext()
            if (r2 == 0) goto L9f
            java.lang.Object r2 = r9.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r2 = r10.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L74
            r2.getTitle()
        L74:
            if (r2 == 0) goto L82
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r2.getEntities()
            if (r6 == 0) goto L82
            int r6 = r6.length
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
        L82:
            if (r2 == 0) goto L5d
            com.apple.android.music.mediaapi.models.MediaEntity[] r2 = r2.getEntities()
            if (r2 == 0) goto L5d
            r6 = r10
            java.util.Map r6 = (java.util.Map) r6
            r0.f2074a = r6
            r0.f2075b = r9
            r0.f2076c = r4
            r0.f2078e = r3
            java.lang.Object r2 = i(r2, r0)
            if (r2 != r1) goto L9c
            return r1
        L9c:
            r2 = r10
        L9d:
            r10 = r2
            goto L5d
        L9f:
            java.lang.System.currentTimeMillis()
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }

    public static final java.lang.Object o(com.apple.android.music.mediaapi.models.MediaEntity[] r6, p150gi.c r7) {
            boolean r0 = r7 instanceof C9.x
            if (r0 == 0) goto L13
            r0 = r7
            C9.x r0 = (C9.x) r0
            int r1 = r0.f2084f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2084f = r1
            goto L18
        L13:
            C9.x r0 = new C9.x
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f2083e
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2084f
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            int r6 = r0.f2082d
            int r2 = r0.f2081c
            java.util.Iterator r4 = r0.f2080b
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r0.f2079a
            p020ai.r.b(r7)
            goto L60
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            p020ai.r.b(r7)
            int r7 = r6.length
            r2 = 0
        L3c:
            if (r2 >= r7) goto L87
            r4 = r6[r2]
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesHeader
            if (r5 != 0) goto L4c
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesGroup
            if (r5 != 0) goto L4c
            boolean r5 = r4 instanceof com.apple.android.music.mediaapi.models.CanvasShelvesCollection
            if (r5 == 0) goto L85
        L4c:
            java.util.Map r4 = r4.getRelationships()
            if (r4 == 0) goto L85
            java.util.Collection r4 = r4.values()
            if (r4 == 0) goto L85
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = r6
            r6 = r7
        L60:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L83
            java.lang.Object r7 = r4.next()
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 == 0) goto L60
            r0.f2079a = r5
            r0.f2080b = r4
            r0.f2081c = r2
            r0.f2082d = r6
            r0.f2084f = r3
            java.lang.Object r7 = i(r7, r0)
            if (r7 != r1) goto L60
            return r1
        L83:
            r7 = r6
            r6 = r5
        L85:
            int r2 = r2 + r3
            goto L3c
        L87:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public static final java.io.Serializable p(com.apple.android.music.mediaapi.models.internals.Relationship r13, com.apple.android.music.mediaapi.models.internals.Relationship r14, p150gi.c r15) {
            boolean r0 = r15 instanceof C9.y
            if (r0 == 0) goto L13
            r0 = r15
            C9.y r0 = (C9.y) r0
            int r1 = r0.f2092h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2092h = r1
            goto L18
        L13:
            C9.y r0 = new C9.y
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f2091g
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f2092h
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r13 = r0.f2090f
            java.util.Iterator r14 = r0.f2089e
            java.util.Map$Entry r2 = r0.f2088d
            java.util.Iterator r5 = r0.f2087c
            com.apple.android.music.mediaapi.models.internals.Relationship r6 = r0.f2086b
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = r0.f2085a
            p020ai.r.b(r15)
            goto L12b
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L3d:
            p020ai.r.b(r15)
            if (r13 == 0) goto L47
            java.util.Map r15 = r13.getIdsToIndex()
            goto L48
        L47:
            r15 = r4
        L48:
            if (r15 != 0) goto L4b
            return r14
        L4b:
            if (r14 == 0) goto L52
            java.util.Map r15 = r14.getIdsToIndex()
            goto L53
        L52:
            r15 = r4
        L53:
            if (r15 != 0) goto L56
            return r13
        L56:
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r13.getEntities()
            if (r15 == 0) goto L62
            int r15 = r15.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r15)
        L62:
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r14.getEntities()
            if (r15 == 0) goto L6e
            int r15 = r15.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r15)
        L6e:
            java.util.Map r15 = r13.getIdsToIndex()
            if (r15 == 0) goto L17a
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
        L7c:
            boolean r2 = r15.hasNext()
            if (r2 == 0) goto L17a
            java.lang.Object r2 = r15.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r5 = r2.getValue()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r12 = r15
            r15 = r14
            r14 = r5
            r5 = r2
            r2 = r0
            r0 = r12
        L98:
            boolean r6 = r14.hasNext()
            if (r6 == 0) goto L175
            java.lang.Object r6 = r14.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.util.Map r7 = r15.getIdsToIndex()
            if (r7 == 0) goto Lb9
            java.lang.Object r8 = r5.getKey()
            java.lang.Object r7 = r7.get(r8)
            java.util.Set r7 = (java.util.Set) r7
            goto Lba
        Lb9:
            r7 = r4
        Lba:
            r8 = -1
            if (r7 == 0) goto Lca
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r6)
            boolean r9 = r7.contains(r9)
            if (r9 != r3) goto Lca
            r7 = r6
            goto Lda
        Lca:
            if (r7 == 0) goto Ld9
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = p042bi.v.a0(r7)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            goto Lda
        Ld9:
            r7 = r8
        Lda:
            if (r7 == r8) goto L98
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r13.getEntities()
            if (r8 == 0) goto Le9
            java.lang.Object r8 = p042bi.n.W(r6, r8)
            com.apple.android.music.mediaapi.models.MediaEntity r8 = (com.apple.android.music.mediaapi.models.MediaEntity) r8
            goto Lea
        Le9:
            r8 = r4
        Lea:
            com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r15.getEntities()
            if (r9 == 0) goto Lf7
            java.lang.Object r7 = p042bi.n.W(r7, r9)
            com.apple.android.music.mediaapi.models.MediaEntity r7 = (com.apple.android.music.mediaapi.models.MediaEntity) r7
            goto Lf8
        Lf7:
            r7 = r4
        Lf8:
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r3)
            java.lang.Integer r10 = new java.lang.Integer
            r11 = 2
            r10.<init>(r11)
            java.lang.Integer[] r9 = new java.lang.Integer[]{r9, r10}
            java.util.Set r9 = p042bi.n.q0(r9)
            r2.f2085a = r13
            r2.f2086b = r15
            r2.f2087c = r0
            r2.f2088d = r5
            r2.f2089e = r14
            r2.f2090f = r6
            r2.f2092h = r3
            bi.z r10 = p042bi.z.f36260a
            java.io.Serializable r7 = d(r8, r7, r9, r10, r2)
            if (r7 != r1) goto L122
            return r1
        L122:
            r12 = r7
            r7 = r13
            r13 = r6
            r6 = r15
            r15 = r12
            r12 = r5
            r5 = r0
            r0 = r2
            r2 = r12
        L12b:
            com.apple.android.music.mediaapi.models.MediaEntity r15 = (com.apple.android.music.mediaapi.models.MediaEntity) r15
            if (r15 == 0) goto L146
            java.lang.Object r8 = r2.getKey()
            java.lang.Object r9 = r2.getValue()
            java.util.Objects.toString(r8)
            java.util.Objects.toString(r9)
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r7.getEntities()
            if (r8 == 0) goto L16d
            r8[r13] = r15
            goto L16d
        L146:
            java.lang.Object r13 = r2.getKey()
            java.lang.Object r15 = r2.getValue()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "mergedRelationship() ERROR merging id: "
            r8.<init>(r9)
            r8.append(r13)
            java.lang.String r13 = " index: "
            r8.append(r13)
            r8.append(r15)
            java.lang.String r13 = r8.toString()
            java.lang.String r15 = "MediaApiMergeUtils"
            int r13 = android.util.Log.e(r15, r13)
            Nj.K.c(r13)
        L16d:
            r13 = r2
            r2 = r0
            r0 = r5
            r5 = r13
            r15 = r6
            r13 = r7
            goto L98
        L175:
            r14 = r15
            r15 = r0
            r0 = r2
            goto L7c
        L17a:
            com.apple.android.music.mediaapi.repository.MediaApiPage r14 = r14.getPage()
            r13.setPage(r14)
            com.apple.android.music.mediaapi.models.MediaEntity[] r14 = r13.getEntities()
            if (r14 == 0) goto L18d
            int r14 = r14.length
            java.lang.Integer r15 = new java.lang.Integer
            r15.<init>(r14)
        L18d:
            return r13
    }

    public static final java.lang.Object q(java.util.Map r16, java.util.Map r17, p150gi.c r18) {
            r0 = r16
            r1 = r18
            boolean r2 = r1 instanceof C9.z
            if (r2 == 0) goto L17
            r2 = r1
            C9.z r2 = (C9.z) r2
            int r3 = r2.f2102k
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f2102k = r3
            goto L1c
        L17:
            C9.z r2 = new C9.z
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f2101j
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f2102k
            java.lang.String r5 = "libraryRelationships "
            java.lang.String r6 = "catalogRelationships "
            r7 = 3
            r8 = 2
            r9 = 1
            if (r4 == 0) goto L7f
            if (r4 == r9) goto L77
            if (r4 == r8) goto L56
            if (r4 != r7) goto L4e
            java.lang.Object r0 = r2.f2098f
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r2.f2097e
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.util.Set r8 = r2.f2096d
            java.util.Set r8 = (java.util.Set) r8
            java.util.Map r9 = r2.f2095c
            java.util.Map r9 = (java.util.Map) r9
            java.util.Map r10 = r2.f2094b
            java.util.Map r10 = (java.util.Map) r10
            java.util.Map r11 = r2.f2093a
            java.util.Map r11 = (java.util.Map) r11
            p020ai.r.b(r1)
            goto L1cd
        L4e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L56:
            java.lang.String r0 = r2.f2100h
            java.util.Iterator r4 = r2.f2099g
            java.lang.Object r9 = r2.f2098f
            java.util.Set r9 = (java.util.Set) r9
            java.lang.Object r10 = r2.f2097e
            java.util.Set r10 = (java.util.Set) r10
            java.util.Set r11 = r2.f2096d
            java.util.Set r11 = (java.util.Set) r11
            java.util.Map r12 = r2.f2095c
            java.util.Map r12 = (java.util.Map) r12
            java.util.Map r13 = r2.f2094b
            java.util.Map r13 = (java.util.Map) r13
            java.util.Map r14 = r2.f2093a
            java.util.Map r14 = (java.util.Map) r14
            p020ai.r.b(r1)
            goto Lfd
        L77:
            java.util.Map r0 = r2.f2093a
            java.util.Map r0 = (java.util.Map) r0
            p020ai.r.b(r1)
            return r0
        L7f:
            p020ai.r.b(r1)
            if (r0 != 0) goto L85
            return r17
        L85:
            if (r17 != 0) goto L97
            r1 = r0
            java.util.Map r1 = (java.util.Map) r1
            r2.f2093a = r1
            r2.f2102k = r9
            java.lang.Object r1 = n(r0, r2)
            if (r1 != r3) goto L96
            goto L1cb
        L96:
            return r0
        L97:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r4 = r0.keySet()
            java.util.Set r9 = r17.keySet()
            r10 = r4
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            r11 = r9
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Set r10 = p042bi.v.f0(r10, r11)
            java.util.Iterator r11 = r10.iterator()
            r12 = r11
            r11 = r4
            r4 = r12
            r12 = r10
            r10 = r9
            r9 = r12
            r12 = r1
            r1 = r17
        Lbb:
            boolean r13 = r4.hasNext()
            if (r13 == 0) goto L108
            java.lang.Object r13 = r4.next()
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r14 = (com.apple.android.music.mediaapi.models.internals.Relationship) r14
            java.lang.Object r15 = r1.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            r7 = r0
            java.util.Map r7 = (java.util.Map) r7
            r2.f2093a = r7
            r7 = r1
            java.util.Map r7 = (java.util.Map) r7
            r2.f2094b = r7
            r7 = r12
            java.util.Map r7 = (java.util.Map) r7
            r2.f2095c = r7
            r7 = r11
            java.util.Set r7 = (java.util.Set) r7
            r2.f2096d = r7
            r2.f2097e = r10
            r2.f2098f = r9
            r2.f2099g = r4
            r2.f2100h = r13
            r2.f2102k = r8
            java.io.Serializable r7 = p(r14, r15, r2)
            if (r7 != r3) goto Lf9
            goto L1cb
        Lf9:
            r14 = r0
            r0 = r13
            r13 = r1
            r1 = r7
        Lfd:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L104
            r12.put(r0, r1)
        L104:
            r1 = r13
            r0 = r14
            r7 = 3
            goto Lbb
        L108:
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r4 = r11.iterator()
        L10e:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L142
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r9.contains(r7)
            if (r8 != 0) goto L10e
            java.lang.Object r8 = r0.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L12c
            r12.put(r7, r8)
            goto L10e
        L12c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L142:
            r4 = r10
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L149:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L17d
            java.lang.Object r7 = r4.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r9.contains(r7)
            if (r8 != 0) goto L149
            java.lang.Object r8 = r1.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            if (r8 == 0) goto L167
            r12.put(r7, r8)
            goto L149
        L167:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r5)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L17d:
            boolean r4 = r9.isEmpty()
            if (r4 == 0) goto L224
            java.util.Iterator r4 = r11.iterator()
            r11 = r0
            r8 = r10
            r9 = r12
            r10 = r1
        L18b:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L1ef
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r11.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1cc
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
            if (r1 == 0) goto L1cc
            r7 = r11
            java.util.Map r7 = (java.util.Map) r7
            r2.f2093a = r7
            r7 = r10
            java.util.Map r7 = (java.util.Map) r7
            r2.f2094b = r7
            r7 = r9
            java.util.Map r7 = (java.util.Map) r7
            r2.f2095c = r7
            r7 = r8
            java.util.Set r7 = (java.util.Set) r7
            r2.f2096d = r7
            r2.f2097e = r4
            r2.f2098f = r0
            r7 = 0
            r2.f2099g = r7
            r2.f2100h = r7
            r7 = 3
            r2.f2102k = r7
            java.lang.Object r1 = i(r1, r2)
            if (r1 != r3) goto L1cd
        L1cb:
            return r3
        L1cc:
            r7 = 3
        L1cd:
            java.lang.Object r1 = r11.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            if (r1 == 0) goto L1d9
            r9.put(r0, r1)
            goto L18b
        L1d9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r6)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L1ef:
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r0 = r8.iterator()
        L1f5:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L223
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r10.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r2 = (com.apple.android.music.mediaapi.models.internals.Relationship) r2
            if (r2 == 0) goto L20d
            r9.put(r1, r2)
            goto L1f5
        L20d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r5)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L223:
            return r9
        L224:
            return r12
    }

    public static final java.lang.Object r(com.apple.android.music.mediaapi.repository.MediaApiResponse r11, com.apple.android.music.mediaapi.repository.MediaApiResponse r12, java.util.Set r13, java.util.Set r14, p150gi.c r15) {
            boolean r0 = r15 instanceof C9.A
            if (r0 == 0) goto L13
            r0 = r15
            C9.A r0 = (C9.A) r0
            int r1 = r0.f1958k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1958k = r1
            goto L18
        L13:
            C9.A r0 = new C9.A
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f1957j
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1958k
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L55
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            com.apple.android.music.mediaapi.models.MediaEntity r11 = r0.f1956h
            com.apple.android.music.mediaapi.models.MediaEntity r12 = r0.f1955g
            java.util.Iterator r13 = r0.f1954f
            java.util.Iterator r14 = r0.f1953e
            java.util.Set r2 = r0.f1952d
            java.util.Set r2 = (java.util.Set) r2
            java.util.Set r6 = r0.f1951c
            java.util.Set r6 = (java.util.Set) r6
            java.lang.Object r7 = r0.f1950b
            com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
            com.apple.android.music.mediaapi.repository.MediaApiResponse r8 = r0.f1949a
            p020ai.r.b(r15)
            goto L16b
        L42:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L4a:
            java.lang.Object r11 = r0.f1950b
            r14 = r11
            java.util.Set r14 = (java.util.Set) r14
            com.apple.android.music.mediaapi.repository.MediaApiResponse r12 = r0.f1949a
            p020ai.r.b(r15)
            goto L89
        L55:
            p020ai.r.b(r15)
            if (r11 != 0) goto L8e
            if (r13 == 0) goto L6a
            java.lang.Integer r11 = new java.lang.Integer
            r15 = 8
            r11.<init>(r15)
            boolean r11 = r13.contains(r11)
            if (r11 != r4) goto L6a
            goto L79
        L6a:
            if (r13 == 0) goto L89
            java.lang.Integer r11 = new java.lang.Integer
            r15 = 32
            r11.<init>(r15)
            boolean r11 = r13.contains(r11)
            if (r11 != r4) goto L89
        L79:
            if (r12 == 0) goto L89
            r0.f1949a = r12
            r0.f1950b = r14
            r0.f1958k = r4
            java.lang.Object r11 = e(r12, r0)
            if (r11 != r1) goto L89
            goto L161
        L89:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = a(r14, r12)
            return r11
        L8e:
            if (r12 != 0) goto L95
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = a(r14, r11)
            return r11
        L95:
            java.util.Map r15 = r11.getIdsToIndex()
            if (r15 != 0) goto Lad
            C9.G.n(r11)
            java.util.Map r15 = r11.getIdsToIndex()
            if (r15 == 0) goto Lad
            int r15 = r15.size()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r15)
        Lad:
            java.util.Map r15 = r12.getIdsToIndex()
            if (r15 != 0) goto Lc5
            C9.G.n(r12)
            java.util.Map r15 = r12.getIdsToIndex()
            if (r15 == 0) goto Lc5
            int r15 = r15.size()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r15)
        Lc5:
            java.util.Map r15 = r11.getIdsToIndex()
            if (r15 == 0) goto L221
            java.util.Set r15 = r15.entrySet()
            java.util.Iterator r15 = r15.iterator()
        Ld3:
            boolean r2 = r15.hasNext()
            if (r2 == 0) goto L221
            java.lang.Object r2 = r15.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r10 = r14
            r14 = r13
            r13 = r2
            r2 = r0
            r0 = r15
            r15 = r10
        Lef:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L21b
            java.lang.Object r6 = r13.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r11.getData()
            if (r7 == 0) goto L108
            r7 = r7[r6]
            goto L109
        L108:
            r7 = r5
        L109:
            if (r7 == 0) goto Lef
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r8 = r7.getLibraryAttributes()
            boolean r9 = r8 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r9 == 0) goto L11a
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r8 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r8
            java.lang.String r8 = r8.getStoreId()
            goto L11e
        L11a:
            java.lang.String r8 = r7.getId()
        L11e:
            java.util.Map r9 = r12.getIdsToIndex()
            if (r9 == 0) goto L12b
            java.lang.Object r8 = r9.get(r8)
            java.util.Set r8 = (java.util.Set) r8
            goto L12c
        L12b:
            r8 = r5
        L12c:
            if (r8 == 0) goto Lef
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r6)
            boolean r8 = r8.contains(r9)
            if (r8 != r4) goto Lef
            com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r12.getData()
            if (r8 == 0) goto L142
            r6 = r8[r6]
            goto L143
        L142:
            r6 = r5
        L143:
            r2.f1949a = r11
            r2.f1950b = r12
            r8 = r14
            java.util.Set r8 = (java.util.Set) r8
            r2.f1951c = r8
            r8 = r15
            java.util.Set r8 = (java.util.Set) r8
            r2.f1952d = r8
            r2.f1953e = r0
            r2.f1954f = r13
            r2.f1955g = r7
            r2.f1956h = r6
            r2.f1958k = r3
            java.io.Serializable r8 = d(r6, r7, r14, r15, r2)
            if (r8 != r1) goto L162
        L161:
            return r1
        L162:
            r8 = r7
            r7 = r12
            r12 = r8
            r8 = r11
            r11 = r6
            r6 = r14
            r14 = r0
            r0 = r2
            r2 = r15
        L16b:
            boolean r15 = c(r2)
            if (r15 == 0) goto L213
            int r15 = r12.getContentType()
            r9 = 3
            if (r15 == r9) goto L1e5
            int r15 = r12.getContentType()
            r9 = 5
            if (r15 != r9) goto L181
            goto L1e5
        L181:
            int r15 = r12.getContentType()
            r9 = 4
            if (r15 != r9) goto L213
            if (r11 == 0) goto L19f
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r11.getAttributes()
            if (r15 == 0) goto L19f
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r12.getAttributes()
            if (r9 == 0) goto L19b
            java.lang.Long r9 = r9.getDurationInMillis()
            goto L19c
        L19b:
            r9 = r5
        L19c:
            r15.setDurationInMillis(r9)
        L19f:
            if (r11 == 0) goto L1b6
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r11.getAttributes()
            if (r15 == 0) goto L1b6
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r12.getAttributes()
            if (r9 == 0) goto L1b2
            java.lang.Integer r9 = r9.getTrackCount()
            goto L1b3
        L1b2:
            r9 = r5
        L1b3:
            r15.setTrackCount(r9)
        L1b6:
            if (r11 == 0) goto L1cd
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r11.getAttributes()
            if (r15 == 0) goto L1cd
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r12.getAttributes()
            if (r9 == 0) goto L1c9
            java.lang.String r9 = r9.getName()
            goto L1ca
        L1c9:
            r9 = r5
        L1ca:
            r15.setName(r9)
        L1cd:
            if (r11 == 0) goto L213
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L213
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r12.getAttributes()
            if (r12 == 0) goto L1e0
            com.apple.android.music.mediaapi.models.internals.Description r12 = r12.getDescription()
            goto L1e1
        L1e0:
            r12 = r5
        L1e1:
            r11.setDescription(r12)
            goto L213
        L1e5:
            if (r11 == 0) goto L1fc
            com.apple.android.music.mediaapi.models.internals.Attributes r15 = r11.getAttributes()
            if (r15 == 0) goto L1fc
            com.apple.android.music.mediaapi.models.internals.Attributes r9 = r12.getAttributes()
            if (r9 == 0) goto L1f8
            java.lang.String r9 = r9.getName()
            goto L1f9
        L1f8:
            r9 = r5
        L1f9:
            r15.setName(r9)
        L1fc:
            if (r11 == 0) goto L213
            com.apple.android.music.mediaapi.models.internals.Attributes r11 = r11.getAttributes()
            if (r11 == 0) goto L213
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r12.getAttributes()
            if (r12 == 0) goto L20f
            java.lang.Integer r12 = r12.getAudioTraits()
            goto L210
        L20f:
            r12 = r5
        L210:
            r11.setAudioTraits(r12)
        L213:
            r15 = r2
            r12 = r7
            r11 = r8
            r2 = r0
            r0 = r14
            r14 = r6
            goto Lef
        L21b:
            r13 = r14
            r14 = r15
            r15 = r0
            r0 = r2
            goto Ld3
        L221:
            com.apple.android.medialibrary.results.l r11 = r11.getSvQueryResults()
            r12.setSvQueryResults(r11)
            com.apple.android.music.mediaapi.repository.MediaApiResponse r11 = a(r14, r12)
            return r11
    }

    public static final java.io.Serializable s(com.apple.android.music.mediaapi.models.internals.Relationship r17, com.apple.android.music.mediaapi.models.internals.Relationship r18, java.util.Set r19, p150gi.c r20) {
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof C9.B
            if (r2 == 0) goto L17
            r2 = r1
            C9.B r2 = (C9.B) r2
            int r3 = r2.f1967j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f1967j = r3
            goto L1c
        L17:
            C9.B r2 = new C9.B
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f1966h
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f1967j
            r5 = 1
            r6 = 0
            if (r4 == 0) goto L45
            if (r4 != r5) goto L3d
            int r0 = r2.f1965g
            java.util.Iterator r4 = r2.f1964f
            java.lang.String r7 = r2.f1963e
            java.util.Iterator r8 = r2.f1962d
            java.util.Set r9 = r2.f1961c
            java.util.Set r9 = (java.util.Set) r9
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = r2.f1960b
            com.apple.android.music.mediaapi.models.internals.Relationship r11 = r2.f1959a
            p020ai.r.b(r1)
            goto L143
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            p020ai.r.b(r1)
            if (r17 == 0) goto L4f
            java.util.Map r1 = r17.getIdsToIndex()
            goto L50
        L4f:
            r1 = r6
        L50:
            if (r1 != 0) goto L53
            return r0
        L53:
            if (r0 == 0) goto L5a
            java.util.Map r1 = r0.getIdsToIndex()
            goto L5b
        L5a:
            r1 = r6
        L5b:
            if (r1 != 0) goto L5e
            return r6
        L5e:
            java.lang.String r1 = r17.getNext()
            r0.setNext(r1)
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r17.getEntities()
            if (r1 == 0) goto L71
            int r1 = r1.length
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r1)
        L71:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getEntities()
            if (r1 == 0) goto L7d
            int r1 = r1.length
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r1)
        L7d:
            java.util.Map r1 = r0.getIdsToIndex()
            if (r1 == 0) goto L17e
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r4 = r1
            r7 = r2
            r2 = r19
            r1 = r0
            r0 = r17
        L92:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L17d
            java.lang.Object r8 = r4.next()
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            java.lang.Object r9 = r8.getKey()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r8.getValue()
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.Iterator r8 = r8.iterator()
            r16 = r7
            r7 = r4
            r4 = r8
            r8 = r16
        Lb4:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L179
            java.lang.Object r10 = r4.next()
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity[] r11 = r1.getEntities()
            if (r11 == 0) goto Ld1
            java.lang.Object r11 = p042bi.n.W(r10, r11)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            goto Ld2
        Ld1:
            r11 = r6
        Ld2:
            java.util.Map r12 = r0.getIdsToIndex()
            if (r12 == 0) goto L104
            boolean r12 = r12.containsKey(r9)
            if (r12 != r5) goto L104
            java.util.Map r12 = r0.getIdsToIndex()
            if (r12 == 0) goto L104
            java.lang.Object r12 = r12.get(r9)
            java.util.Set r12 = (java.util.Set) r12
            if (r12 == 0) goto L104
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r10)
            boolean r12 = r12.contains(r13)
            if (r12 != r5) goto L104
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r0.getEntities()
            if (r12 == 0) goto L104
            java.lang.Object r12 = p042bi.n.W(r10, r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            goto L105
        L104:
            r12 = r6
        L105:
            if (r12 == 0) goto L176
            java.lang.Integer r13 = new java.lang.Integer
            r13.<init>(r5)
            java.lang.Integer r14 = new java.lang.Integer
            r15 = 2
            r14.<init>(r15)
            java.lang.Integer r15 = new java.lang.Integer
            r6 = 4
            r15.<init>(r6)
            java.lang.Integer[] r6 = new java.lang.Integer[]{r13, r14, r15}
            java.util.Set r6 = p042bi.n.q0(r6)
            r8.f1959a = r0
            r8.f1960b = r1
            r13 = r2
            java.util.Set r13 = (java.util.Set) r13
            r8.f1961c = r13
            r8.f1962d = r7
            r8.f1963e = r9
            r8.f1964f = r4
            r8.f1965g = r10
            r8.f1967j = r5
            java.io.Serializable r6 = d(r12, r11, r6, r2, r8)
            if (r6 != r3) goto L13a
            return r3
        L13a:
            r11 = r9
            r9 = r2
            r2 = r8
            r8 = r7
            r7 = r11
            r11 = r0
            r0 = r10
            r10 = r1
            r1 = r6
        L143:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r1 == 0) goto L150
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r10.getEntities()
            if (r6 == 0) goto L16f
            r6[r0] = r1
            goto L16f
        L150:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "mergeToLibraryRelationship() ERROR merging id: "
            r1.<init>(r6)
            r1.append(r7)
            java.lang.String r6 = " index: "
            r1.append(r6)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "MediaApiMergeUtils"
            int r0 = android.util.Log.e(r1, r0)
            Nj.K.c(r0)
        L16f:
            r0 = r8
            r8 = r2
            r2 = r9
            r9 = r7
            r7 = r0
            r1 = r10
            r0 = r11
        L176:
            r6 = 0
            goto Lb4
        L179:
            r4 = r7
            r7 = r8
            goto L92
        L17d:
            r0 = r1
        L17e:
            com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r0.getEntities()
            if (r1 == 0) goto L18a
            int r1 = r1.length
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
        L18a:
            return r0
    }

    public static final java.lang.Object t(java.util.Map r19, java.util.Map r20, java.util.Set r21, C9.k r22, p150gi.c r23) {
            r0 = r22
            r1 = r23
            boolean r2 = r1 instanceof C9.C
            if (r2 == 0) goto L17
            r2 = r1
            C9.C r2 = (C9.C) r2
            int r3 = r2.l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.l = r3
            goto L1c
        L17:
            C9.C r2 = new C9.C
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f1977k
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.l
            r5 = 1
            if (r4 == 0) goto L53
            if (r4 != r5) goto L4b
            java.lang.String r0 = r2.f1976j
            java.util.Iterator r4 = r2.f1975h
            java.util.Set r6 = r2.f1974g
            java.util.Set r6 = (java.util.Set) r6
            java.util.Set r7 = r2.f1973f
            java.util.Set r7 = (java.util.Set) r7
            java.util.Map r8 = r2.f1972e
            java.util.Map r8 = (java.util.Map) r8
            oi.l r9 = r2.f1971d
            java.util.Set r10 = r2.f1970c
            java.util.Set r10 = (java.util.Set) r10
            java.util.Map r11 = r2.f1969b
            java.util.Map r11 = (java.util.Map) r11
            java.util.Map r12 = r2.f1968a
            java.util.Map r12 = (java.util.Map) r12
            p020ai.r.b(r1)
            r13 = r5
            goto L1e6
        L4b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L53:
            p020ai.r.b(r1)
            if (r19 != 0) goto L59
            return r20
        L59:
            if (r20 != 0) goto L8c
            java.util.LinkedHashMap r1 = p042bi.H.B(r19)
            if (r0 == 0) goto L87
            java.util.Set r2 = r19.keySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L6b:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L87
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r0.invoke(r3)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L6b
            r1.remove(r3)
            goto L6b
        L87:
            java.util.Map r0 = p042bi.H.z(r1)
            return r0
        L8c:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Set r4 = r20.keySet()
            java.util.Set r6 = r19.keySet()
            r7 = r4
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r7 = r7.iterator()
            r10 = r1
            r9 = r4
            r8 = r6
            r1 = r20
            r4 = r0
            r6 = r2
            r0 = r19
            r2 = r21
        Lab:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L204
            java.lang.Object r11 = r7.next()
            java.lang.String r11 = (java.lang.String) r11
            if (r4 == 0) goto Lc4
            java.lang.Object r12 = r4.invoke(r11)
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            goto Lc5
        Lc4:
            r12 = r5
        Lc5:
            if (r12 != 0) goto L19c
            java.lang.Object r12 = r1.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            java.lang.Object r13 = r0.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
            if (r12 == 0) goto L191
            java.util.Map r14 = r12.getIdsToIndex()
            if (r14 == 0) goto L191
            java.util.Set r14 = r14.entrySet()
            java.util.Iterator r14 = r14.iterator()
        Le3:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L191
            java.lang.Object r15 = r14.next()
            java.util.Map$Entry r15 = (java.util.Map.Entry) r15
            java.lang.Object r16 = r15.getKey()
            r5 = r16
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r15 = r15.getValue()
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L101:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L18e
            java.lang.Object r16 = r15.next()
            java.lang.Number r16 = (java.lang.Number) r16
            r19 = r8
            int r8 = r16.intValue()
            r20 = r12
            com.apple.android.music.mediaapi.models.MediaEntity[] r12 = r20.getEntities()
            r16 = 0
            if (r12 == 0) goto L124
            java.lang.Object r12 = p042bi.n.W(r8, r12)
            com.apple.android.music.mediaapi.models.MediaEntity r12 = (com.apple.android.music.mediaapi.models.MediaEntity) r12
            goto L126
        L124:
            r12 = r16
        L126:
            r21 = r12
            if (r13 == 0) goto L166
            java.util.Map r12 = r13.getIdsToIndex()
            if (r12 == 0) goto L166
            boolean r12 = r12.containsKey(r5)
            r22 = r13
            r13 = 1
            if (r12 != r13) goto L163
            java.util.Map r12 = r22.getIdsToIndex()
            if (r12 == 0) goto L163
            java.lang.Object r12 = r12.get(r5)
            java.util.Set r12 = (java.util.Set) r12
            if (r12 == 0) goto L163
            r17 = r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            boolean r5 = r12.contains(r5)
            if (r5 != r13) goto L160
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r22.getEntities()
            if (r5 == 0) goto L160
            java.lang.Object r5 = p042bi.n.W(r8, r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            goto L16b
        L160:
            r5 = r16
            goto L16b
        L163:
            r17 = r5
            goto L160
        L166:
            r17 = r5
            r22 = r13
            goto L160
        L16b:
            if (r21 == 0) goto L184
            com.apple.android.music.mediaapi.models.internals.Attributes r8 = r21.getAttributes()
            if (r8 == 0) goto L184
            if (r5 == 0) goto L17f
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
            if (r5 == 0) goto L17f
            java.util.List r16 = r5.getPreviews()
        L17f:
            r5 = r16
            r8.setPreviews(r5)
        L184:
            r8 = r19
            r12 = r20
            r13 = r22
            r5 = r17
            goto L101
        L18e:
            r5 = 1
            goto Le3
        L191:
            r19 = r8
            r20 = r12
            r8 = r19
            r12 = r20
            r13 = 1
            goto L1fc
        L19c:
            r19 = r8
            java.lang.Object r5 = r0.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
            java.lang.Object r8 = r1.get(r11)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            r12 = r0
            java.util.Map r12 = (java.util.Map) r12
            r6.f1968a = r12
            r12 = r1
            java.util.Map r12 = (java.util.Map) r12
            r6.f1969b = r12
            r12 = r2
            java.util.Set r12 = (java.util.Set) r12
            r6.f1970c = r12
            r6.f1971d = r4
            r12 = r10
            java.util.Map r12 = (java.util.Map) r12
            r6.f1972e = r12
            r12 = r9
            java.util.Set r12 = (java.util.Set) r12
            r6.f1973f = r12
            r12 = r19
            java.util.Set r12 = (java.util.Set) r12
            r6.f1974g = r12
            r6.f1975h = r7
            r6.f1976j = r11
            r13 = 1
            r6.l = r13
            java.io.Serializable r5 = s(r5, r8, r2, r6)
            if (r5 != r3) goto L1d9
            return r3
        L1d9:
            r8 = r9
            r9 = r4
            r4 = r7
            r7 = r8
            r12 = r0
            r8 = r10
            r0 = r11
            r11 = r1
            r10 = r2
            r1 = r5
            r2 = r6
            r6 = r19
        L1e6:
            com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
            r18 = r11
            r11 = r0
            r0 = r12
            r12 = r1
            r1 = r18
            r18 = r6
            r6 = r2
            r2 = r10
            r10 = r8
            r8 = r18
            r18 = r7
            r7 = r4
            r4 = r9
            r9 = r18
        L1fc:
            if (r12 == 0) goto L201
            r10.put(r11, r12)
        L201:
            r5 = r13
            goto Lab
        L204:
            r19 = r8
            r8 = r19
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r2 = r8.iterator()
        L213:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L22a
            java.lang.Object r3 = r2.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r9.contains(r4)
            if (r4 != 0) goto L213
            r1.add(r3)
            goto L213
        L22a:
            java.util.Iterator r1 = r1.iterator()
        L22e:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L246
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r0.get(r2)
            com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
            if (r3 == 0) goto L22e
            r10.put(r2, r3)
            goto L22e
        L246:
            return r10
    }

    public static final java.lang.Object u(java.util.Map r12, java.util.Map r13, java.util.Set r14, p150gi.c r15) {
            boolean r0 = r15 instanceof C9.D
            if (r0 == 0) goto L13
            r0 = r15
            C9.D r0 = (C9.D) r0
            int r1 = r0.f1987k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1987k = r1
            goto L18
        L13:
            C9.D r0 = new C9.D
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f1986j
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f1987k
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L77
            if (r2 == r5) goto L6f
            if (r2 == r4) goto L4a
            if (r2 != r3) goto L42
            java.lang.Object r12 = r0.f1982e
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            java.lang.Object r13 = r0.f1981d
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r14 = r0.f1980c
            java.util.Iterator r14 = (java.util.Iterator) r14
            java.util.Map r2 = r0.f1979b
            java.util.Map r2 = (java.util.Map) r2
            java.util.Map r4 = r0.f1978a
            java.util.Map r4 = (java.util.Map) r4
            p020ai.r.b(r15)
            goto L158
        L42:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L4a:
            java.lang.String r12 = r0.f1985h
            java.util.Iterator r13 = r0.f1984g
            java.util.Set r14 = r0.f1983f
            java.util.Set r14 = (java.util.Set) r14
            java.lang.Object r2 = r0.f1982e
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Object r5 = r0.f1981d
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.f1980c
            java.util.Set r6 = (java.util.Set) r6
            java.util.Map r7 = r0.f1979b
            java.util.Map r7 = (java.util.Map) r7
            java.util.Map r8 = r0.f1978a
            java.util.Map r8 = (java.util.Map) r8
            p020ai.r.b(r15)
            r11 = r5
            r5 = r14
            r14 = r7
            r7 = r11
            goto Le9
        L6f:
            java.util.Map r12 = r0.f1978a
            java.util.Map r12 = (java.util.Map) r12
            p020ai.r.b(r15)
            return r12
        L77:
            p020ai.r.b(r15)
            if (r12 != 0) goto L7d
            return r13
        L7d:
            if (r13 != 0) goto L8f
            r13 = r12
            java.util.Map r13 = (java.util.Map) r13
            r0.f1978a = r13
            r0.f1987k = r5
            java.lang.Object r13 = n(r12, r0)
            if (r13 != r1) goto L8e
            goto L157
        L8e:
            return r12
        L8f:
            java.util.LinkedHashMap r15 = new java.util.LinkedHashMap
            r15.<init>()
            java.util.Set r2 = r13.keySet()
            java.util.Set r5 = r12.keySet()
            r6 = r2
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r11 = r14
            r14 = r13
            r13 = r6
            r6 = r15
            r15 = r11
        La8:
            boolean r7 = r13.hasNext()
            if (r7 == 0) goto Lf4
            java.lang.Object r7 = r13.next()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r8 = r12.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
            java.lang.Object r9 = r14.get(r7)
            com.apple.android.music.mediaapi.models.internals.Relationship r9 = (com.apple.android.music.mediaapi.models.internals.Relationship) r9
            r10 = r12
            java.util.Map r10 = (java.util.Map) r10
            r0.f1978a = r10
            r10 = r14
            java.util.Map r10 = (java.util.Map) r10
            r0.f1979b = r10
            r0.f1980c = r15
            r0.f1981d = r6
            r0.f1982e = r2
            r10 = r5
            java.util.Set r10 = (java.util.Set) r10
            r0.f1983f = r10
            r0.f1984g = r13
            r0.f1985h = r7
            r0.f1987k = r4
            java.io.Serializable r8 = s(r8, r9, r15, r0)
            if (r8 != r1) goto Le3
            goto L157
        Le3:
            r11 = r8
            r8 = r12
            r12 = r7
            r7 = r6
            r6 = r15
            r15 = r11
        Le9:
            com.apple.android.music.mediaapi.models.internals.Relationship r15 = (com.apple.android.music.mediaapi.models.internals.Relationship) r15
            if (r15 == 0) goto Lf0
            r7.put(r12, r15)
        Lf0:
            r15 = r6
            r6 = r7
            r12 = r8
            goto La8
        Lf4:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r14 = r5.iterator()
        Lff:
            boolean r15 = r14.hasNext()
            if (r15 == 0) goto L116
            java.lang.Object r15 = r14.next()
            r4 = r15
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = r2.contains(r4)
            if (r4 != 0) goto Lff
            r13.add(r15)
            goto Lff
        L116:
            java.util.Iterator r13 = r13.iterator()
            r4 = r12
            r14 = r13
            r2 = r6
        L11d:
            boolean r12 = r14.hasNext()
            if (r12 == 0) goto L15c
            java.lang.Object r12 = r14.next()
            r13 = r12
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r12 = r4.get(r13)
            com.apple.android.music.mediaapi.models.internals.Relationship r12 = (com.apple.android.music.mediaapi.models.internals.Relationship) r12
            if (r12 == 0) goto L11d
            com.apple.android.music.mediaapi.models.MediaEntity[] r15 = r12.getEntities()
            if (r15 == 0) goto L158
            r5 = r4
            java.util.Map r5 = (java.util.Map) r5
            r0.f1978a = r5
            r5 = r2
            java.util.Map r5 = (java.util.Map) r5
            r0.f1979b = r5
            r0.f1980c = r14
            r0.f1981d = r13
            r0.f1982e = r12
            r5 = 0
            r0.f1983f = r5
            r0.f1984g = r5
            r0.f1985h = r5
            r0.f1987k = r3
            java.lang.Object r15 = i(r15, r0)
            if (r15 != r1) goto L158
        L157:
            return r1
        L158:
            r2.put(r13, r12)
            goto L11d
        L15c:
            return r2
    }
}
