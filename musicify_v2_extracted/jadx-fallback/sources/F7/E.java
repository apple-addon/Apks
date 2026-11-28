package F7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.viewmodel.CollectionLibraryStateMachine$start$2", f = "CollectionLibraryStateMachine.kt", l = {}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<kotlin.Pair<? extends p398t8.b, ? extends p398t8.d>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f3971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.x f3972b;

    public E(F7.x r1, kotlin.coroutines.Continuation<? super F7.E> r2) {
            r0 = this;
            r0.f3972b = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            F7.E r0 = new F7.E
            F7.x r1 = r1.f3972b
            r0.<init>(r1, r3)
            r0.f3971a = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(kotlin.Pair<? extends p398t8.b, ? extends p398t8.d> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            kotlin.Pair r1 = (kotlin.Pair) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            F7.E r0 = (F7.E) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r21)
            java.lang.Object r1 = r0.f3971a
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r2 = r1.component1()
            t8.b r2 = (p398t8.b) r2
            java.lang.Object r1 = r1.component2()
            t8.d r1 = (p398t8.d) r1
            F7.x r0 = r0.f3972b
            r0.getClass()
            r3 = 0
            r4 = 0
            if (r2 != 0) goto L6b
            java.util.Objects.toString(r1)
            int[] r2 = F7.x.a.f4040a
            int r1 = r1.ordinal()
            r1 = r2[r1]
            switch(r1) {
                case 1: goto L57;
                case 2: goto L46;
                case 3: goto L46;
                case 4: goto L30;
                case 5: goto L30;
                case 6: goto L30;
                case 7: goto L30;
                default: goto L2e;
            }
        L2e:
            goto L2cb
        L30:
            boolean r1 = com.apple.android.music.download.controller.a.m()
            boolean r2 = r0.f4032g
            if (r1 == r2) goto L2cb
            r0.f4032g = r1
            F7.K r0 = r0.f4030e
            F7.t r2 = new F7.t
            r2.<init>(r1)
            r0.a(r3, r2)
            goto L2cb
        L46:
            r0.l = r4
            r0.j()
            D7.d$b r1 = D7.d.b.f2682a
            r0.g(r1)
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r0.f4027b
            r0.reloadData()
            goto L2cb
        L57:
            boolean r1 = r0.l
            if (r1 == 0) goto L61
            t8.d r1 = p398t8.d.COMPLETE
            r0.b(r1)
            goto L64
        L61:
            r0.j()
        L64:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r0 = r0.f4027b
            r0.onContainerDownloadsSettled()
            goto L2cb
        L6b:
            boolean r5 = r2.f76161a
            java.lang.String r6 = "getId(...)"
            if (r5 == 0) goto L8c
            java.lang.String r5 = r2.getId()
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Long r5 = Gj.v.r(r5)
            if (r5 == 0) goto L8c
            long r7 = r5.longValue()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r5 = r0.f4027b
            boolean r5 = r5.isCurrentCollection(r7)
            r7 = 1
            if (r5 != r7) goto L8c
            goto L98
        L8c:
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r5 = r0.f4027b
            java.lang.String r7 = r2.getId()
            boolean r5 = r5.isCurrentCollection(r7)
            if (r5 == 0) goto La3
        L98:
            r2.getId()
            java.util.Objects.toString(r1)
            r0.b(r1)
            goto L2cb
        La3:
            r2.getId()
            java.util.Objects.toString(r1)
            java.lang.String r5 = r2.getId()
            com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel r7 = r0.f4027b
            java.util.Set r5 = r7.getItemIndexesById(r5)
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto L2c5
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto Lc0
            goto L2c5
        Lc0:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        Lc6:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L11d
            java.lang.Object r8 = r5.next()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r8 = r7.getItemAtPos(r8)
            if (r8 != 0) goto Ldd
            goto Lc6
        Ldd:
            r2.getId()
            r8.getTitle()
            java.util.Objects.toString(r1)
            E7.s r9 = E7.s.f3251a
            r9.getClass()
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r9 = r8.getLibraryAttributes()
            if (r9 != 0) goto L10b
            boolean r9 = r8.isAvailable()
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r10 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r11 = r8.getPersistentId()
            if (r11 == 0) goto L102
            long r11 = r11.longValue()
            goto L104
        L102:
            r11 = 0
        L104:
            r10.<init>(r11)
            r10.setAvailable(r9)
            r9 = r10
        L10b:
            r8.setLibraryAttributes(r9)
            java.lang.String r9 = "newState"
            kotlin.jvm.internal.l.g(r1, r9)
            r8.getTitle()
            r1.toString()
            E7.s.c(r8, r1, r4)
            goto Lc6
        L11d:
            int[] r4 = F7.x.a.f4040a
            int r1 = r1.ordinal()
            r1 = r4[r1]
            E7.g r4 = r0.f4028c
            F7.K r5 = r0.f4030e
            switch(r1) {
                case 8: goto L272;
                case 9: goto L1d2;
                case 10: goto L12e;
                case 11: goto L12e;
                default: goto L12c;
            }
        L12c:
            goto L2c1
        L12e:
            java.lang.String r1 = r2.getId()
            kotlin.jvm.internal.l.f(r1, r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r8 = r0.f4038n
            java.lang.Object r8 = r8.remove(r1)
            Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
            if (r8 == 0) goto L142
            r8.a(r3)
        L142:
            F7.K r8 = r0.f4030e
            r8.getClass()
        L147:
            Qj.y0 r3 = r8.f3987a
            java.lang.Object r9 = r3.getValue()
            r10 = r9
            Jj.a r10 = (Jj.a) r10
            java.lang.Object r11 = r10.get(r1)
            r12 = r11
            D7.u$a r12 = (D7.u.a) r12
            if (r12 != 0) goto L15a
            goto L174
        L15a:
            r17 = 0
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 61
            D7.u$a r11 = D7.u.a.a(r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 == 0) goto L170
            goto L174
        L170:
            Jj.a r10 = r10.S(r1, r11)
        L174:
            boolean r3 = r3.compareAndSet(r9, r10)
            if (r3 == 0) goto L147
            java.lang.String r3 = r2.getId()
            kotlin.jvm.internal.l.f(r3, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.getItemById(r3)
            if (r1 == 0) goto L193
            r4.getClass()
            D7.o r1 = E7.g.b(r1)
            if (r1 != 0) goto L191
            goto L193
        L191:
            r7 = r1
            goto L19b
        L193:
            D7.o$b r1 = D7.o.f2721a
            r1.getClass()
            D7.o$a r1 = D7.o.b.f2724b
            goto L191
        L19b:
            r5.getClass()
        L19e:
            Qj.y0 r1 = r5.f3987a
            java.lang.Object r2 = r1.getValue()
            r4 = r2
            Jj.a r4 = (Jj.a) r4
            java.lang.Object r6 = r4.get(r3)
            D7.u$a r6 = (D7.u.a) r6
            if (r6 != 0) goto L1b1
            r9 = r7
            goto L1c8
        L1b1:
            r10 = 0
            r13 = 62
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            D7.u$a r8 = D7.u.a.a(r6, r7, r8, r9, r10, r11, r12, r13)
            r9 = r7
            boolean r6 = kotlin.jvm.internal.l.c(r8, r6)
            if (r6 == 0) goto L1c4
            goto L1c8
        L1c4:
            Jj.a r4 = r4.S(r3, r8)
        L1c8:
            boolean r1 = r1.compareAndSet(r2, r4)
            if (r1 == 0) goto L1d0
            goto L2c1
        L1d0:
            r7 = r9
            goto L19e
        L1d2:
            java.lang.String r1 = r2.getId()
            kotlin.jvm.internal.l.f(r1, r6)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, Nj.r0> r8 = r0.f4038n
            java.lang.Object r8 = r8.remove(r1)
            Nj.r0 r8 = (Nj.InterfaceC1721r0) r8
            if (r8 == 0) goto L1e6
            r8.a(r3)
        L1e6:
            F7.K r3 = r0.f4030e
            r3.getClass()
        L1eb:
            Qj.y0 r8 = r3.f3987a
            java.lang.Object r9 = r8.getValue()
            r10 = r9
            Jj.a r10 = (Jj.a) r10
            java.lang.Object r11 = r10.get(r1)
            r12 = r11
            D7.u$a r12 = (D7.u.a) r12
            if (r12 != 0) goto L1fe
            goto L218
        L1fe:
            r17 = 0
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 61
            D7.u$a r11 = D7.u.a.a(r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r12 = kotlin.jvm.internal.l.c(r11, r12)
            if (r12 == 0) goto L214
            goto L218
        L214:
            Jj.a r10 = r10.S(r1, r11)
        L218:
            boolean r8 = r8.compareAndSet(r9, r10)
            if (r8 == 0) goto L1eb
            java.lang.String r8 = r2.getId()
            kotlin.jvm.internal.l.f(r8, r6)
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.getItemById(r8)
            if (r1 == 0) goto L237
            r4.getClass()
            D7.o r1 = E7.g.b(r1)
            if (r1 != 0) goto L235
            goto L237
        L235:
            r10 = r1
            goto L23f
        L237:
            D7.o$b r1 = D7.o.f2721a
            r1.getClass()
            D7.o$a r1 = D7.o.b.f2728f
            goto L235
        L23f:
            r5.getClass()
        L242:
            Qj.y0 r1 = r5.f3987a
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            Jj.a r3 = (Jj.a) r3
            java.lang.Object r4 = r3.get(r8)
            r9 = r4
            D7.u$a r9 = (D7.u.a) r9
            if (r9 != 0) goto L255
            goto L26b
        L255:
            r13 = 0
            r16 = 62
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            D7.u$a r4 = D7.u.a.a(r9, r10, r11, r12, r13, r14, r15, r16)
            boolean r6 = kotlin.jvm.internal.l.c(r4, r9)
            if (r6 == 0) goto L267
            goto L26b
        L267:
            Jj.a r3 = r3.S(r8, r4)
        L26b:
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L242
            goto L2c1
        L272:
            boolean r1 = r2.f76161a
            if (r1 != 0) goto L2c1
            java.lang.String r1 = r2.getId()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r7.getItemById(r1)
            if (r1 == 0) goto L283
            r0.f(r1)
        L283:
            java.lang.String r1 = r2.getId()
            kotlin.jvm.internal.l.f(r1, r6)
            r5.getClass()
        L28d:
            Qj.y0 r2 = r5.f3987a
            java.lang.Object r3 = r2.getValue()
            r4 = r3
            Jj.a r4 = (Jj.a) r4
            java.lang.Object r6 = r4.get(r1)
            r7 = r6
            D7.u$a r7 = (D7.u.a) r7
            if (r7 != 0) goto L2a0
            goto L2bb
        L2a0:
            r6 = 0
            java.lang.Float r9 = java.lang.Float.valueOf(r6)
            r11 = 0
            r14 = 61
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            D7.u$a r6 = D7.u.a.a(r7, r8, r9, r10, r11, r12, r13, r14)
            boolean r7 = kotlin.jvm.internal.l.c(r6, r7)
            if (r7 == 0) goto L2b7
            goto L2bb
        L2b7:
            Jj.a r4 = r4.S(r1, r6)
        L2bb:
            boolean r2 = r2.compareAndSet(r3, r4)
            if (r2 == 0) goto L28d
        L2c1:
            r0.e()
            goto L2cb
        L2c5:
            r2.getId()
            java.util.Objects.toString(r1)
        L2cb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
