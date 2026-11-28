package Vi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Y {
    public final p426uj.AbstractC6333z a(Pi.a r7, Ei.InterfaceC1068a r8, boolean r9, Qi.i r10, Ni.EnumC1676b r11, Vi.c0 r12, boolean r13, p308oi.l r14) {
            r6 = this;
            Vi.a0 r0 = new Vi.a0
            r5 = 0
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r8 = r14.invoke(r7)
            uj.z r8 = (p426uj.AbstractC6333z) r8
            java.util.Collection r7 = r7.k()
            java.lang.String r9 = "getOverriddenDescriptors(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.ArrayList r9 = new java.util.ArrayList
            r10 = 10
            int r10 = p042bi.p.A(r7, r10)
            r9.<init>(r10)
            java.util.Iterator r1 = r7.iterator()
        L2a:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L43
            java.lang.Object r7 = r1.next()
            Ei.b r7 = (Ei.InterfaceC1069b) r7
            kotlin.jvm.internal.l.d(r7)
            java.lang.Object r7 = r14.invoke(r7)
            uj.z r7 = (p426uj.AbstractC6333z) r7
            r9.add(r7)
            goto L2a
        L43:
            r10 = r12
            r11 = r13
            r7 = r0
            uj.z r6 = r6.b(r7, r8, r9, r10, r11)
            return r6
    }

    public final p426uj.AbstractC6333z b(Vi.a0 r26, p426uj.AbstractC6333z r27, java.util.List<? extends p426uj.AbstractC6333z> r28, Vi.c0 r29, boolean r30) {
            r25 = this;
            r0 = r26
            r1 = r27
            r4 = r28
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r1, r5)
            java.util.ArrayList r5 = r26.d(r27)
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r4, r7)
            r6.<init>(r7)
            java.util.Iterator r7 = r4.iterator()
        L20:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L34
            java.lang.Object r8 = r7.next()
            xj.f r8 = (p484xj.f) r8
            java.util.ArrayList r8 = r0.d(r8)
            r6.add(r8)
            goto L20
        L34:
            Qi.i r7 = r0.f24293c
            boolean r8 = r0.f24292b
            if (r8 == 0) goto L6b
            boolean r9 = r4 instanceof java.util.Collection
            if (r9 == 0) goto L48
            r9 = r4
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L48
            goto L6b
        L48:
            java.util.Iterator r4 = r4.iterator()
        L4c:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L6b
            java.lang.Object r9 = r4.next()
            xj.f r9 = (p484xj.f) r9
            java.lang.String r10 = "other"
            kotlin.jvm.internal.l.g(r9, r10)
            Qi.c r10 = r7.f15907a
            uj.z r9 = (p426uj.AbstractC6333z) r9
            vj.o r10 = r10.f15893u
            boolean r9 = r10.c(r1, r9)
            if (r9 != 0) goto L4c
            r4 = 1
            goto L6f
        L6b:
            int r4 = r5.size()
        L6f:
            Vi.h[] r9 = new Vi.C2611h[r4]
            r10 = 0
        L72:
            if (r10 >= r4) goto L45d
            java.lang.Object r11 = r5.get(r10)
            Vi.d$a r11 = (Vi.AbstractC2607d.a) r11
            xj.f r12 = r11.f24302a
            vj.r r13 = vj.r.f77928a
            Ei.l r15 = r0.f24291a
            xj.l r2 = r11.f24304c
            if (r12 != 0) goto Ld2
            if (r2 == 0) goto Lbe
            boolean r12 = r2 instanceof Ei.g0
            if (r12 == 0) goto L9b
            r12 = r2
            Ei.g0 r12 = (Ei.g0) r12
            uj.p0 r12 = r12.B()
            java.lang.String r3 = "getVariance(...)"
            kotlin.jvm.internal.l.f(r12, r3)
            xj.q r3 = p484xj.n.a(r12)
            goto Lbf
        L9b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ClassicTypeSystemContext couldn't handle: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = ", "
            r0.append(r1)
            java.lang.Class r1 = r2.getClass()
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.String r0 = J3.C1330c.c(r2, r1, r0)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        Lbe:
            r3 = 0
        Lbf:
            xj.q r12 = p484xj.q.IN
            if (r3 != r12) goto Ld2
            Vi.h r2 = Vi.C2611h.f24315e
            r18 = r4
            r20 = r5
            r22 = r6
            r24 = r7
            r23 = r8
            r8 = 0
            goto L2c8
        Ld2:
            if (r2 != 0) goto Ld6
            r3 = 1
            goto Ld7
        Ld6:
            r3 = 0
        Ld7:
            bi.x r12 = p042bi.x.f36258a
            xj.f r14 = r11.f24302a
            if (r14 == 0) goto Le8
            r17 = r14
            uj.z r17 = (p426uj.AbstractC6333z) r17
            Fi.g r17 = r17.getAnnotations()
            r1 = r17
            goto Le9
        Le8:
            r1 = r12
        Le9:
            if (r14 == 0) goto Lf8
            uj.Y r14 = r13.p0(r14)
            if (r14 == 0) goto Lf8
            Ei.g0 r14 = vj.b.a.q(r14)
        Lf5:
            r17 = r3
            goto Lfa
        Lf8:
            r14 = 0
            goto Lf5
        Lfa:
            Ni.b r3 = Ni.EnumC1676b.TYPE_PARAMETER_BOUNDS
            r18 = r4
            Ni.b r4 = r0.f24294d
            if (r4 != r3) goto L104
            r3 = 1
            goto L105
        L104:
            r3 = 0
        L105:
            if (r17 != 0) goto L10a
            r19 = r3
            goto L122
        L10a:
            r19 = r3
            if (r3 != 0) goto L115
            Qi.c r3 = r7.f15907a
            Qi.d r3 = r3.f15892t
            r3.getClass()
        L115:
            if (r15 == 0) goto L11e
            Fi.g r3 = r15.getAnnotations()
            if (r3 == 0) goto L11e
            r12 = r3
        L11e:
            java.util.ArrayList r1 = p042bi.v.s0(r12, r1)
        L122:
            Ni.c r3 = r0.e()
            r3.getClass()
            java.util.Iterator r12 = r1.iterator()
            r20 = r1
            r1 = 0
        L130:
            boolean r21 = r12.hasNext()
            if (r21 == 0) goto L169
            r21 = r4
            java.lang.Object r4 = r12.next()
            dj.c r4 = r3.d(r4)
            java.util.Set<dj.c> r22 = Ni.C.f13481n
            r23 = r3
            r3 = r22
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r3 = p042bi.v.T(r3, r4)
            if (r3 == 0) goto L151
            Vi.i r3 = Vi.EnumC2612i.READ_ONLY
            goto L15d
        L151:
            java.util.Set<dj.c> r3 = Ni.C.f13482o
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r3 = p042bi.v.T(r3, r4)
            if (r3 == 0) goto L164
            Vi.i r3 = Vi.EnumC2612i.MUTABLE
        L15d:
            if (r1 == 0) goto L163
            if (r1 == r3) goto L163
            r1 = 0
            goto L16b
        L163:
            r1 = r3
        L164:
            r4 = r21
            r3 = r23
            goto L130
        L169:
            r21 = r4
        L16b:
            Ni.c r3 = r0.e()
            Vi.a r4 = new Vi.a
            r4.<init>(r0, r11)
            r3.getClass()
            java.util.Iterator r12 = r20.iterator()
            r20 = r5
            r5 = 0
        L17e:
            boolean r22 = r12.hasNext()
            if (r22 == 0) goto L211
            r22 = r6
            java.lang.Object r6 = r12.next()
            java.lang.Object r23 = r4.invoke(r6)
            java.lang.Boolean r23 = (java.lang.Boolean) r23
            r24 = r7
            boolean r7 = r23.booleanValue()
            Vi.l r7 = r3.h(r6, r7)
            if (r7 == 0) goto L1a2
            r28 = r3
            r23 = r8
        L1a0:
            r8 = 0
            goto L1ea
        L1a2:
            java.lang.Object r7 = r3.j(r6)
            if (r7 != 0) goto L1ae
            r23 = r8
        L1aa:
            r28 = r3
            r8 = 0
            goto L1e9
        L1ae:
            Ni.F r6 = r3.i(r6)
            if (r6 == 0) goto L1b5
            goto L1bb
        L1b5:
            Ni.w r6 = r3.f13510a
            Ni.z r6 = r6.f13546a
            Ni.F r6 = r6.f13553a
        L1bb:
            r6.getClass()
            r23 = r8
            Ni.F r8 = Ni.F.IGNORE
            if (r6 != r8) goto L1c8
            r28 = r3
            r7 = 0
            goto L1a0
        L1c8:
            java.lang.Object r8 = r4.invoke(r7)
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            Vi.l r7 = r3.h(r7, r8)
            if (r7 == 0) goto L1aa
            Ni.F r8 = Ni.F.WARN
            if (r6 != r8) goto L1e2
            r6 = 1
        L1dd:
            r28 = r3
            r3 = 1
            r8 = 0
            goto L1e4
        L1e2:
            r6 = 0
            goto L1dd
        L1e4:
            Vi.l r7 = Vi.C2615l.a(r7, r8, r6, r3)
            goto L1ea
        L1e9:
            r7 = r8
        L1ea:
            if (r5 != 0) goto L1ed
            goto L203
        L1ed:
            if (r7 == 0) goto L207
            boolean r3 = r7.equals(r5)
            if (r3 == 0) goto L1f6
            goto L207
        L1f6:
            boolean r3 = r5.f24322b
            boolean r6 = r7.f24322b
            if (r6 == 0) goto L1ff
            if (r3 != 0) goto L1ff
            goto L207
        L1ff:
            if (r6 != 0) goto L205
            if (r3 == 0) goto L205
        L203:
            r5 = r7
            goto L207
        L205:
            r5 = r8
            goto L218
        L207:
            r3 = r28
            r6 = r22
            r8 = r23
            r7 = r24
            goto L17e
        L211:
            r22 = r6
            r24 = r7
            r23 = r8
            r8 = 0
        L218:
            if (r5 == 0) goto L22e
            Vi.h r2 = new Vi.h
            Vi.k r3 = Vi.EnumC2614k.NOT_NULL
            Vi.k r4 = r5.f24321a
            if (r4 != r3) goto L226
            if (r14 == 0) goto L226
            r3 = 1
            goto L227
        L226:
            r3 = 0
        L227:
            boolean r5 = r5.f24322b
            r2.<init>(r4, r1, r3, r5)
            goto L2c8
        L22e:
            if (r17 != 0) goto L236
            if (r19 == 0) goto L233
            goto L236
        L233:
            Ni.b r4 = Ni.EnumC1676b.TYPE_USE
            goto L238
        L236:
            r4 = r21
        L238:
            Ni.x r3 = r11.f24303b
            if (r3 == 0) goto L245
            java.util.EnumMap<Ni.b, Ni.q> r3 = r3.f13550a
            java.lang.Object r3 = r3.get(r4)
            Ni.q r3 = (Ni.q) r3
            goto L246
        L245:
            r3 = r8
        L246:
            if (r14 == 0) goto L24d
            Vi.l r4 = r0.b(r14)
            goto L24e
        L24d:
            r4 = r8
        L24e:
            r5 = 2
            if (r4 == 0) goto L259
            Vi.k r6 = Vi.EnumC2614k.NOT_NULL
            r7 = 0
            Vi.l r6 = Vi.C2615l.a(r4, r6, r7, r5)
            goto L25f
        L259:
            if (r3 == 0) goto L25e
            Vi.l r6 = r3.f13525a
            goto L25f
        L25e:
            r6 = r8
        L25f:
            if (r4 == 0) goto L264
            Vi.k r4 = r4.f24321a
            goto L265
        L264:
            r4 = r8
        L265:
            Vi.k r7 = Vi.EnumC2614k.NOT_NULL
            if (r4 == r7) goto L275
            if (r14 == 0) goto L273
            if (r3 == 0) goto L273
            boolean r3 = r3.f13527c
            r4 = 1
            if (r3 != r4) goto L273
            goto L275
        L273:
            r3 = 0
            goto L276
        L275:
            r3 = 1
        L276:
            if (r2 == 0) goto L28c
            Vi.l r2 = r0.b(r2)
            if (r2 == 0) goto L28c
            Vi.k r4 = Vi.EnumC2614k.NULLABLE
            Vi.k r7 = r2.f24321a
            if (r7 != r4) goto L28d
            Vi.k r4 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            r7 = 0
            Vi.l r2 = Vi.C2615l.a(r2, r4, r7, r5)
            goto L28d
        L28c:
            r2 = r8
        L28d:
            if (r2 != 0) goto L290
            goto L2b3
        L290:
            if (r6 != 0) goto L293
            goto L2b2
        L293:
            boolean r4 = r6.f24322b
            boolean r5 = r2.f24322b
            if (r5 == 0) goto L29c
            if (r4 != 0) goto L29c
            goto L2b3
        L29c:
            if (r5 != 0) goto L2a1
            if (r4 == 0) goto L2a1
            goto L2b2
        L2a1:
            Vi.k r4 = r2.f24321a
            Vi.k r5 = r6.f24321a
            int r7 = r4.compareTo(r5)
            if (r7 >= 0) goto L2ac
            goto L2b3
        L2ac:
            int r4 = r4.compareTo(r5)
            if (r4 <= 0) goto L2b3
        L2b2:
            r6 = r2
        L2b3:
            Vi.h r2 = new Vi.h
            if (r6 == 0) goto L2ba
            Vi.k r4 = r6.f24321a
            goto L2bb
        L2ba:
            r4 = r8
        L2bb:
            if (r6 == 0) goto L2c4
            boolean r5 = r6.f24322b
            r6 = 1
            if (r5 != r6) goto L2c4
            r5 = 1
            goto L2c5
        L2c4:
            r5 = 0
        L2c5:
            r2.<init>(r4, r1, r3, r5)
        L2c8:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r3 = r22.iterator()
        L2d1:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L34f
            java.lang.Object r4 = r3.next()
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = p042bi.v.e0(r10, r4)
            Vi.d$a r4 = (Vi.AbstractC2607d.a) r4
            if (r4 == 0) goto L348
            xj.f r4 = r4.f24302a
            if (r4 == 0) goto L348
            Vi.k r5 = Vi.AbstractC2607d.c(r4)
            if (r5 != 0) goto L2ff
            r6 = r4
            uj.z r6 = (p426uj.AbstractC6333z) r6
            uj.z r6 = P0.o.j(r6)
            if (r6 == 0) goto L2fd
            Vi.k r6 = Vi.AbstractC2607d.c(r6)
            goto L300
        L2fd:
            r6 = r8
            goto L300
        L2ff:
            r6 = r5
        L300:
            java.lang.String r7 = Di.c.f2901a
            uj.H r7 = r13.s(r4)
            dj.d r7 = r0.f(r7)
            java.util.HashMap<dj.d, dj.c> r11 = Di.c.f2911k
            boolean r7 = r11.containsKey(r7)
            if (r7 == 0) goto L315
            Vi.i r7 = Vi.EnumC2612i.READ_ONLY
            goto L329
        L315:
            uj.H r7 = r13.U(r4)
            dj.d r7 = r0.f(r7)
            java.util.HashMap<dj.d, dj.c> r11 = Di.c.f2910j
            boolean r7 = r11.containsKey(r7)
            if (r7 == 0) goto L328
            Vi.i r7 = Vi.EnumC2612i.MUTABLE
            goto L329
        L328:
            r7 = r8
        L329:
            boolean r11 = r13.Q(r4)
            if (r11 != 0) goto L33c
            uj.z r4 = (p426uj.AbstractC6333z) r4
            uj.o0 r4 = r4.K0()
            boolean r4 = r4 instanceof Vi.C2613j
            if (r4 == 0) goto L33a
            goto L33c
        L33a:
            r4 = 0
            goto L33d
        L33c:
            r4 = 1
        L33d:
            Vi.h r11 = new Vi.h
            if (r6 == r5) goto L343
            r5 = 1
            goto L344
        L343:
            r5 = 0
        L344:
            r11.<init>(r6, r7, r4, r5)
            goto L349
        L348:
            r11 = r8
        L349:
            if (r11 == 0) goto L2d1
            r1.add(r11)
            goto L2d1
        L34f:
            if (r10 != 0) goto L355
            if (r23 == 0) goto L355
            r3 = 1
            goto L356
        L355:
            r3 = 0
        L356:
            if (r10 != 0) goto L366
            boolean r4 = r15 instanceof Ei.n0
            if (r4 == 0) goto L366
            Ei.n0 r15 = (Ei.n0) r15
            uj.z r4 = r15.t0()
            if (r4 == 0) goto L366
            r4 = 1
            goto L367
        L366:
            r4 = 0
        L367:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r1.iterator()
        L370:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L38a
            java.lang.Object r7 = r6.next()
            Vi.h r7 = (Vi.C2611h) r7
            boolean r11 = r7.f24319d
            if (r11 == 0) goto L382
            r7 = r8
            goto L384
        L382:
            Vi.k r7 = r7.f24316a
        L384:
            if (r7 == 0) goto L370
            r5.add(r7)
            goto L370
        L38a:
            java.util.Set r5 = p042bi.v.R0(r5)
            boolean r6 = r2.f24319d
            Vi.k r7 = r2.f24316a
            if (r6 == 0) goto L396
            r6 = r8
            goto L397
        L396:
            r6 = r7
        L397:
            Vi.k r11 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            if (r6 != r11) goto L39c
            goto L3a7
        L39c:
            Vi.k r11 = Vi.EnumC2614k.NOT_NULL
            Vi.k r12 = Vi.EnumC2614k.NULLABLE
            java.lang.Object r5 = com.apple.android.music.library3.librarypin.j.h(r5, r11, r12, r6, r3)
            r11 = r5
            Vi.k r11 = (Vi.EnumC2614k) r11
        L3a7:
            if (r11 != 0) goto L3db
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r6 = r1.iterator()
        L3b2:
            boolean r12 = r6.hasNext()
            if (r12 == 0) goto L3c6
            java.lang.Object r12 = r6.next()
            Vi.h r12 = (Vi.C2611h) r12
            Vi.k r12 = r12.f24316a
            if (r12 == 0) goto L3b2
            r5.add(r12)
            goto L3b2
        L3c6:
            java.util.Set r5 = p042bi.v.R0(r5)
            Vi.k r6 = Vi.EnumC2614k.FORCE_FLEXIBILITY
            if (r7 != r6) goto L3cf
            goto L3dc
        L3cf:
            Vi.k r6 = Vi.EnumC2614k.NOT_NULL
            Vi.k r12 = Vi.EnumC2614k.NULLABLE
            java.lang.Object r5 = com.apple.android.music.library3.librarypin.j.h(r5, r6, r12, r7, r3)
            r6 = r5
            Vi.k r6 = (Vi.EnumC2614k) r6
            goto L3dc
        L3db:
            r6 = r11
        L3dc:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r7 = r1.iterator()
        L3e5:
            boolean r12 = r7.hasNext()
            if (r12 == 0) goto L3f9
            java.lang.Object r12 = r7.next()
            Vi.h r12 = (Vi.C2611h) r12
            Vi.i r12 = r12.f24317b
            if (r12 == 0) goto L3e5
            r5.add(r12)
            goto L3e5
        L3f9:
            java.util.Set r5 = p042bi.v.R0(r5)
            Vi.i r7 = Vi.EnumC2612i.MUTABLE
            Vi.i r12 = Vi.EnumC2612i.READ_ONLY
            Vi.i r13 = r2.f24317b
            java.lang.Object r3 = com.apple.android.music.library3.librarypin.j.h(r5, r7, r12, r13, r3)
            Vi.i r3 = (Vi.EnumC2612i) r3
            if (r6 == 0) goto L416
            if (r30 != 0) goto L416
            if (r4 == 0) goto L414
            Vi.k r4 = Vi.EnumC2614k.NULLABLE
            if (r6 != r4) goto L414
            goto L416
        L414:
            r14 = r6
            goto L417
        L416:
            r14 = r8
        L417:
            Vi.k r4 = Vi.EnumC2614k.NOT_NULL
            if (r14 != r4) goto L43c
            boolean r2 = r2.f24318c
            if (r2 != 0) goto L43a
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L426
            goto L43c
        L426:
            java.util.Iterator r1 = r1.iterator()
        L42a:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L43c
            java.lang.Object r2 = r1.next()
            Vi.h r2 = (Vi.C2611h) r2
            boolean r2 = r2.f24318c
            if (r2 == 0) goto L42a
        L43a:
            r1 = 1
            goto L43d
        L43c:
            r1 = 0
        L43d:
            if (r14 == 0) goto L443
            if (r11 == r6) goto L443
            r2 = 1
            goto L444
        L443:
            r2 = 0
        L444:
            Vi.h r4 = new Vi.h
            r4.<init>(r14, r3, r1, r2)
            r9[r10] = r4
            r16 = 1
            int r10 = r10 + 1
            r1 = r27
            r4 = r18
            r5 = r20
            r6 = r22
            r8 = r23
            r7 = r24
            goto L72
        L45d:
            Vi.b r1 = new Vi.b
            r2 = r29
            r7 = 0
            r1.<init>(r2, r7, r9)
            uj.o0 r2 = r27.K0()
            boolean r0 = r0.f24295e
            Vi.g$a r0 = Vi.C2610g.b(r2, r1, r7, r0)
            uj.o0 r0 = r0.f24310a
            return r0
    }

    public final java.util.ArrayList c(Qi.i r24, java.util.Collection r25) {
            r23 = this;
            r0 = r24
            java.lang.String r1 = "c"
            kotlin.jvm.internal.l.g(r0, r1)
            r1 = r25
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r4 = p042bi.p.A(r1, r3)
            r2.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
        L1a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L331
            java.lang.Object r4 = r1.next()
            Ei.b r4 = (Ei.InterfaceC1069b) r4
            boolean r5 = r4 instanceof Pi.a
            if (r5 != 0) goto L2d
        L2a:
            r8 = r3
            goto L32b
        L2d:
            Ei.b$a r5 = r4.getKind()
            Ei.b$a r6 = Ei.InterfaceC1069b.a.FAKE_OVERRIDE
            r7 = 1
            if (r5 != r6) goto L45
            Ei.b r5 = r4.a()
            java.util.Collection r5 = r5.k()
            int r5 = r5.size()
            if (r5 != r7) goto L45
            goto L2a
        L45:
            Ei.h r5 = Bj.a.h(r4)
            if (r5 != 0) goto L50
            Fi.g r5 = r4.getAnnotations()
            goto Lb0
        L50:
            boolean r8 = r5 instanceof Ri.C2035n
            if (r8 == 0) goto L57
            Ri.n r5 = (Ri.C2035n) r5
            goto L58
        L57:
            r5 = 0
        L58:
            if (r5 == 0) goto L63
            ai.t r5 = r5.l
            java.lang.Object r5 = r5.getValue()
            java.util.List r5 = (java.util.List) r5
            goto L64
        L63:
            r5 = 0
        L64:
            r8 = r5
            java.util.Collection r8 = (java.util.Collection) r8
            if (r8 == 0) goto Lac
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L70
            goto Lac
        L70:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r8 = new java.util.ArrayList
            int r9 = p042bi.p.A(r5, r3)
            r8.<init>(r9)
            java.util.Iterator r5 = r5.iterator()
        L7f:
            boolean r9 = r5.hasNext()
            if (r9 == 0) goto L94
            java.lang.Object r9 = r5.next()
            Ui.a r9 = (Ui.InterfaceC2500a) r9
            Ri.i r10 = new Ri.i
            r10.<init>(r0, r9, r7)
            r8.add(r10)
            goto L7f
        L94:
            Fi.g r5 = r4.getAnnotations()
            java.util.ArrayList r5 = p042bi.v.s0(r5, r8)
            boolean r8 = r5.isEmpty()
            if (r8 == 0) goto La5
            Fi.g$a$a r5 = Fi.g.a.f4448a
            goto Lb0
        La5:
            Fi.h r8 = new Fi.h
            r8.<init>(r5)
            r5 = r8
            goto Lb0
        Lac:
            Fi.g r5 = r4.getAnnotations()
        Lb0:
            Qi.i r12 = D1.c.g(r0, r5)
            boolean r5 = r4 instanceof Pi.f
            if (r5 == 0) goto Lc5
            r5 = r4
            Hi.T r5 = (Hi.T) r5
            Hi.U r5 = r5.f6440Y
            if (r5 == 0) goto Lc5
            boolean r8 = r5.f6424e
            if (r8 != 0) goto Lc5
            r10 = r5
            goto Lc6
        Lc5:
            r10 = r4
        Lc6:
            Ei.X r5 = r4.O()
            if (r5 == 0) goto L105
            boolean r5 = r10 instanceof Ei.InterfaceC1088v
            if (r5 == 0) goto Ld4
            r5 = r10
            Ei.v r5 = (Ei.InterfaceC1088v) r5
            goto Ld5
        Ld4:
            r5 = 0
        Ld5:
            if (r5 == 0) goto Le1
            Pi.e$a r8 = Pi.e.f15493i0
            java.lang.Object r5 = r5.g0(r8)
            Ei.n0 r5 = (Ei.n0) r5
            r15 = r5
            goto Le2
        Le1:
            r15 = 0
        Le2:
            Vi.T r21 = Vi.T.f24276a
            r14 = r4
            Pi.a r14 = (Pi.a) r14
            if (r15 == 0) goto Lf4
            Fi.g r5 = r15.getAnnotations()
            Qi.i r5 = D1.c.g(r12, r5)
            r17 = r5
            goto Lf6
        Lf4:
            r17 = r12
        Lf6:
            Ni.b r18 = Ni.EnumC1676b.VALUE_PARAMETER
            r16 = 0
            r19 = 0
            r20 = 0
            r13 = r23
            uj.z r5 = r13.a(r14, r15, r16, r17, r18, r19, r20, r21)
            goto L106
        L105:
            r5 = 0
        L106:
            boolean r8 = r4 instanceof Pi.e
            if (r8 == 0) goto L10e
            r8 = r4
            Pi.e r8 = (Pi.e) r8
            goto L10f
        L10e:
            r8 = 0
        L10f:
            r9 = 0
            if (r8 == 0) goto L14d
            Ei.k r11 = r8.d()
            java.lang.String r13 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor"
            kotlin.jvm.internal.l.e(r11, r13)
            Ei.e r11 = (Ei.InterfaceC1072e) r11
            r13 = 3
            java.lang.String r8 = Wi.y.a(r8, r13)
            java.lang.String r8 = com.apple.android.music.library3.librarypin.p.p(r11, r8)
            if (r8 == 0) goto L14d
            java.util.LinkedHashMap r11 = Vi.Q.f24271d
            java.lang.Object r8 = r11.get(r8)
            Vi.S r8 = (Vi.S) r8
            if (r8 == 0) goto L14d
            java.lang.String r11 = r8.f24274c
            if (r11 == 0) goto L147
            java.lang.String r13 = "2."
            boolean r13 = Gj.w.E(r11, r13, r9)
            if (r13 != r7) goto L13f
            goto L147
        L13f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            r0.<init>(r1)
            throw r0
        L147:
            if (r11 != 0) goto L14a
            goto L14e
        L14a:
            Vi.S r8 = r8.f24275d
            goto L14e
        L14d:
            r8 = 0
        L14e:
            if (r8 == 0) goto L15f
            java.util.List<Vi.c0> r11 = r8.f24273b
            r11.size()
            r11 = r4
            Pi.e r11 = (Pi.e) r11
            java.util.List r11 = r11.g()
            r11.size()
        L15f:
            Qi.c r11 = r0.f15907a
            java.lang.String r13 = "javaTypeEnhancementState"
            Ni.w r11 = r11.f15894v
            kotlin.jvm.internal.l.g(r11, r13)
            dj.c r13 = Ni.u.f13537a
            Ni.w$a r11 = r11.f13547b
            java.lang.Object r11 = r11.invoke(r13)
            Ni.F r13 = Ni.F.STRICT
            if (r11 != r13) goto L189
            boolean r11 = r4 instanceof Ei.InterfaceC1088v
            if (r11 == 0) goto L190
            Pi.e$b r11 = Pi.e.f15494j0
            java.lang.Object r11 = r4.g0(r11)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            boolean r11 = kotlin.jvm.internal.l.c(r11, r13)
            if (r11 == 0) goto L190
            r20 = r7
            goto L192
        L189:
            Qi.c r11 = r12.f15907a
            Qi.d r11 = r11.f15892t
            r11.getClass()
        L190:
            r20 = r9
        L192:
            java.util.List r11 = r10.g()
            java.lang.String r13 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r11, r13)
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.ArrayList r14 = new java.util.ArrayList
            int r15 = p042bi.p.A(r11, r3)
            r14.<init>(r15)
            java.util.Iterator r11 = r11.iterator()
        L1aa:
            boolean r15 = r11.hasNext()
            if (r15 == 0) goto L1fb
            java.lang.Object r15 = r11.next()
            Ei.n0 r15 = (Ei.n0) r15
            if (r8 == 0) goto L1c9
            java.util.List<Vi.c0> r9 = r8.f24273b
            if (r9 == 0) goto L1c9
            int r3 = r15.getIndex()
            java.lang.Object r3 = p042bi.v.e0(r3, r9)
            Vi.c0 r3 = (Vi.c0) r3
            r19 = r3
            goto L1cb
        L1c9:
            r19 = 0
        L1cb:
            Vi.U r3 = new Vi.U
            r9 = 0
            r3.<init>(r15, r9)
            r9 = r14
            r14 = r4
            Pi.a r14 = (Pi.a) r14
            if (r15 == 0) goto L1e2
            Fi.g r6 = r15.getAnnotations()
            Qi.i r6 = D1.c.g(r12, r6)
            r17 = r6
            goto L1e4
        L1e2:
            r17 = r12
        L1e4:
            Ni.b r18 = Ni.EnumC1676b.VALUE_PARAMETER
            r16 = 0
            r21 = r3
            r6 = r9
            r3 = r13
            r13 = r23
            uj.z r9 = r13.a(r14, r15, r16, r17, r18, r19, r20, r21)
            r6.add(r9)
            r13 = r3
            r14 = r6
            r3 = 10
            r9 = 0
            goto L1aa
        L1fb:
            r3 = r13
            r6 = r14
            boolean r9 = r4 instanceof Ei.U
            if (r9 == 0) goto L205
            r9 = r4
            Ei.U r9 = (Ei.U) r9
            goto L206
        L205:
            r9 = 0
        L206:
            if (r9 == 0) goto L212
            boolean r9 = N5.b0.g(r9)
            if (r9 != r7) goto L212
            Ni.b r9 = Ni.EnumC1676b.FIELD
        L210:
            r13 = r9
            goto L215
        L212:
            Ni.b r9 = Ni.EnumC1676b.METHOD_RETURN_TYPE
            goto L210
        L215:
            if (r8 == 0) goto L21b
            Vi.c0 r8 = r8.f24272a
            r14 = r8
            goto L21c
        L21b:
            r14 = 0
        L21c:
            Vi.V r16 = Vi.V.f24279a
            r9 = r4
            Pi.a r9 = (Pi.a) r9
            r11 = 1
            r15 = 0
            r17 = 0
            r8 = r23
            uj.z r10 = r8.a(r9, r10, r11, r12, r13, r14, r15, r16)
            uj.z r8 = r4.getReturnType()
            kotlin.jvm.internal.l.d(r8)
            Vi.X r11 = Vi.X.f24281a
            r12 = 0
            boolean r8 = p426uj.m0.c(r8, r11, r12)
            java.lang.String r13 = "getType(...)"
            if (r8 != 0) goto L290
            Ei.X r8 = r4.O()
            if (r8 == 0) goto L24e
            uj.z r8 = r8.getType()
            if (r8 == 0) goto L24e
            boolean r8 = p426uj.m0.c(r8, r11, r12)
            goto L250
        L24e:
            r8 = r17
        L250:
            if (r8 != 0) goto L290
            java.util.List r8 = r4.g()
            kotlin.jvm.internal.l.f(r8, r3)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            boolean r3 = r8 instanceof java.util.Collection
            if (r3 == 0) goto L26b
            r3 = r8
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L26b
        L268:
            r3 = r17
            goto L28a
        L26b:
            java.util.Iterator r3 = r8.iterator()
        L26f:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L268
            java.lang.Object r8 = r3.next()
            Ei.n0 r8 = (Ei.n0) r8
            uj.z r8 = r8.getType()
            kotlin.jvm.internal.l.f(r8, r13)
            r12 = 0
            boolean r8 = p426uj.m0.c(r8, r11, r12)
            if (r8 == 0) goto L26f
            r3 = r7
        L28a:
            if (r3 == 0) goto L28d
            goto L290
        L28d:
            r3 = r17
            goto L291
        L290:
            r3 = r7
        L291:
            if (r3 == 0) goto L2a0
            jj.c$a r3 = p211jj.c.f61277a
            Ni.j r8 = new Ni.j
            r8.<init>(r9)
            kotlin.Pair r12 = new kotlin.Pair
            r12.<init>(r3, r8)
            goto L2a1
        L2a0:
            r12 = 0
        L2a1:
            if (r5 != 0) goto L2ce
            if (r10 != 0) goto L2ce
            boolean r3 = r6.isEmpty()
            if (r3 == 0) goto L2ae
        L2ab:
            r7 = r17
            goto L2c6
        L2ae:
            java.util.Iterator r3 = r6.iterator()
        L2b2:
            boolean r8 = r3.hasNext()
            if (r8 == 0) goto L2ab
            java.lang.Object r8 = r3.next()
            uj.z r8 = (p426uj.AbstractC6333z) r8
            if (r8 == 0) goto L2c2
            r9 = r7
            goto L2c4
        L2c2:
            r9 = r17
        L2c4:
            if (r9 == 0) goto L2b2
        L2c6:
            if (r7 != 0) goto L2ce
            if (r12 == 0) goto L2cb
            goto L2ce
        L2cb:
            r8 = 10
            goto L32b
        L2ce:
            r3 = r4
            Pi.a r3 = (Pi.a) r3
            if (r5 != 0) goto L2df
            Ei.X r5 = r4.O()
            if (r5 == 0) goto L2de
            uj.z r5 = r5.getType()
            goto L2df
        L2de:
            r5 = 0
        L2df:
            java.util.ArrayList r7 = new java.util.ArrayList
            r8 = 10
            int r9 = p042bi.p.A(r6, r8)
            r7.<init>(r9)
            java.util.Iterator r6 = r6.iterator()
            r9 = r17
        L2f0:
            boolean r11 = r6.hasNext()
            if (r11 == 0) goto L31e
            java.lang.Object r11 = r6.next()
            int r14 = r9 + 1
            if (r9 < 0) goto L318
            uj.z r11 = (p426uj.AbstractC6333z) r11
            if (r11 != 0) goto L313
            java.util.List r11 = r4.g()
            java.lang.Object r9 = r11.get(r9)
            Ei.n0 r9 = (Ei.n0) r9
            uj.z r11 = r9.getType()
            kotlin.jvm.internal.l.f(r11, r13)
        L313:
            r7.add(r11)
            r9 = r14
            goto L2f0
        L318:
            p042bi.o.z()
            r22 = 0
            throw r22
        L31e:
            if (r10 != 0) goto L327
            uj.z r10 = r4.getReturnType()
            kotlin.jvm.internal.l.d(r10)
        L327:
            Pi.a r4 = r3.u0(r5, r7, r10, r12)
        L32b:
            r2.add(r4)
            r3 = r8
            goto L1a
        L331:
            return r2
    }
}
