package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends com.google.android.gms.internal.measurement.AbstractC4726y {
    public static com.google.android.gms.internal.measurement.InterfaceC4671q c(com.google.android.gms.internal.measurement.L r3, java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> r4, com.google.android.gms.internal.measurement.InterfaceC4671q r5) {
            if (r4 == 0) goto L37
        L2:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L37
            java.lang.Object r0 = r4.next()
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.m2 r0 = r3.a(r0)
            r1 = r5
            com.google.android.gms.internal.measurement.g r1 = (com.google.android.gms.internal.measurement.C4601g) r1
            com.google.android.gms.internal.measurement.q r0 = r0.a(r1)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 == 0) goto L2
            com.google.android.gms.internal.measurement.k r0 = (com.google.android.gms.internal.measurement.C4629k) r0
            java.lang.String r1 = r0.f53793b
            java.lang.String r2 = "break"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2c
            com.google.android.gms.internal.measurement.x r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r3
        L2c:
            java.lang.String r1 = r0.f53793b
            java.lang.String r2 = "return"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2
            return r0
        L37:
            com.google.android.gms.internal.measurement.x r3 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r3
    }

    public static com.google.android.gms.internal.measurement.InterfaceC4671q d(com.google.android.gms.internal.measurement.L r1, com.google.android.gms.internal.measurement.InterfaceC4671q r2, com.google.android.gms.internal.measurement.InterfaceC4671q r3) {
            boolean r0 = r2 instanceof java.lang.Iterable
            if (r0 == 0) goto Lf
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            com.google.android.gms.internal.measurement.q r1 = c(r1, r2, r3)
            return r1
        Lf:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Non-iterable type in for...of loop."
            r1.<init>(r2)
            throw r1
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4726y
    public final com.google.android.gms.internal.measurement.InterfaceC4671q a(java.lang.String r10, com.google.android.gms.internal.measurement.C4646m2 r11, java.util.ArrayList r12) {
            r9 = this;
            int[] r0 = com.google.android.gms.internal.measurement.K.f53467a
            com.google.android.gms.internal.measurement.T r1 = com.google.android.gms.internal.measurement.C4735z1.b(r10)
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 4
            java.lang.String r2 = "return"
            java.lang.String r3 = "break"
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            switch(r0) {
                case 1: goto L2c6;
                case 2: goto L281;
                case 3: goto L20d;
                case 4: goto L166;
                case 5: goto L125;
                case 6: goto Le4;
                case 7: goto La3;
                case 8: goto L1d;
                default: goto L18;
            }
        L18:
            r9.b(r10)
            r9 = 0
            throw r9
        L1d:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzbj
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r1, r12)
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            java.lang.Object r0 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            java.lang.Object r12 = r12.get(r4)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r1 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r1.a(r11, r12)
            com.google.android.gms.internal.measurement.C r1 = r11.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r11, r0)
            java.lang.Boolean r0 = r0.f()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6e
            r0 = r12
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C4601g) r0
            com.google.android.gms.internal.measurement.q r0 = r11.a(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 == 0) goto L6e
            com.google.android.gms.internal.measurement.k r0 = (com.google.android.gms.internal.measurement.C4629k) r0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto La0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6e
            return r0
        L6e:
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r0 = r0.a(r11, r9)
            java.lang.Boolean r0 = r0.f()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La0
            r0 = r12
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C4601g) r0
            com.google.android.gms.internal.measurement.q r0 = r11.a(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 == 0) goto L9c
            com.google.android.gms.internal.measurement.k r0 = (com.google.android.gms.internal.measurement.C4629k) r0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto La0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L9c
            return r0
        L9c:
            r11.b(r10)
            goto L6e
        La0:
            com.google.android.gms.internal.measurement.x r9 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r9
        La3:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzae
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto Ldc
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            Od.n r0 = new Od.n
            r0.<init>(r11, r9)
            com.google.android.gms.internal.measurement.q r9 = d(r0, r10, r12)
            return r9
        Ldc:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_OF_LET must be a string"
            r9.<init>(r10)
            throw r9
        Le4:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzad
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto L11d
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            Eg.a r0 = new Eg.a
            r0.<init>(r9, r11)
            com.google.android.gms.internal.measurement.q r9 = d(r0, r10, r12)
            return r9
        L11d:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_OF_CONST must be a string"
            r9.<init>(r10)
            throw r9
        L125:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzac
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto L15e
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            Rc.b r0 = new Rc.b
            r0.<init>(r11, r9)
            com.google.android.gms.internal.measurement.q r9 = d(r0, r10, r12)
            return r9
        L15e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_OF must be a string"
            r9.<init>(r10)
            throw r9
        L166:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzab
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r1, r12)
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            com.google.android.gms.internal.measurement.C r10 = r11.f53817b
            com.google.android.gms.internal.measurement.q r9 = r10.a(r11, r9)
            boolean r10 = r9 instanceof com.google.android.gms.internal.measurement.C4601g
            if (r10 == 0) goto L205
            com.google.android.gms.internal.measurement.g r9 = (com.google.android.gms.internal.measurement.C4601g) r9
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            java.lang.Object r0 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            java.lang.Object r12 = r12.get(r4)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r1 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r1.a(r11, r12)
            com.google.android.gms.internal.measurement.m2 r1 = r11.d()
            r4 = r7
        L19a:
            int r5 = r9.A()
            if (r4 >= r5) goto L1b2
            com.google.android.gms.internal.measurement.q r5 = r9.u(r4)
            java.lang.String r5 = r5.e()
            com.google.android.gms.internal.measurement.q r6 = r11.c(r5)
            r1.g(r5, r6)
            int r4 = r4 + 1
            goto L19a
        L1b2:
            com.google.android.gms.internal.measurement.C r4 = r11.f53817b
            com.google.android.gms.internal.measurement.q r4 = r4.a(r11, r10)
            java.lang.Boolean r4 = r4.f()
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L202
            r4 = r12
            com.google.android.gms.internal.measurement.g r4 = (com.google.android.gms.internal.measurement.C4601g) r4
            com.google.android.gms.internal.measurement.q r4 = r11.a(r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r5 == 0) goto L1e0
            com.google.android.gms.internal.measurement.k r4 = (com.google.android.gms.internal.measurement.C4629k) r4
            java.lang.String r5 = r4.f53793b
            boolean r5 = r3.equals(r5)
            if (r5 != 0) goto L202
            java.lang.String r5 = r4.f53793b
            boolean r5 = r2.equals(r5)
            if (r5 == 0) goto L1e0
            return r4
        L1e0:
            com.google.android.gms.internal.measurement.m2 r4 = r11.d()
            r5 = r7
        L1e5:
            int r6 = r9.A()
            if (r5 >= r6) goto L1fd
            com.google.android.gms.internal.measurement.q r6 = r9.u(r5)
            java.lang.String r6 = r6.e()
            com.google.android.gms.internal.measurement.q r8 = r1.c(r6)
            r4.g(r6, r8)
            int r5 = r5 + 1
            goto L1e5
        L1fd:
            r4.b(r0)
            r1 = r4
            goto L1b2
        L202:
            com.google.android.gms.internal.measurement.x r9 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            return r9
        L205:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Initializer variables in FOR_LET must be an ArrayList"
            r9.<init>(r10)
            throw r9
        L20d:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzaa
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto L279
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            java.util.Iterator r10 = r10.g()
            if (r10 == 0) goto L276
        L242:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L276
            java.lang.Object r0 = r10.next()
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.m2 r1 = r11.d()
            r1.e(r9, r0)
            r0 = r12
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C4601g) r0
            com.google.android.gms.internal.measurement.q r0 = r1.a(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 == 0) goto L242
            com.google.android.gms.internal.measurement.k r0 = (com.google.android.gms.internal.measurement.C4629k) r0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L26d
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            goto L278
        L26d:
            java.lang.String r1 = r0.f53793b
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L242
            goto L278
        L276:
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
        L278:
            return r0
        L279:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_IN_LET must be a string"
            r9.<init>(r10)
            throw r9
        L281:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzz
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto L2be
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            Eg.a r0 = new Eg.a
            r0.<init>(r9, r11)
            java.util.Iterator r9 = r10.g()
            com.google.android.gms.internal.measurement.q r9 = c(r0, r9, r12)
            return r9
        L2be:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_IN_CONST must be a string"
            r9.<init>(r10)
            throw r9
        L2c6:
            com.google.android.gms.internal.measurement.T r9 = com.google.android.gms.internal.measurement.T.zzy
            com.google.android.gms.internal.measurement.C4735z1.f(r9, r4, r12)
            java.lang.Object r9 = r12.get(r7)
            boolean r9 = r9 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r9 == 0) goto L32e
            java.lang.Object r9 = r12.get(r7)
            com.google.android.gms.internal.measurement.q r9 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r9
            java.lang.String r9 = r9.e()
            java.lang.Object r10 = r12.get(r6)
            com.google.android.gms.internal.measurement.q r10 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r10
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r10 = r0.a(r11, r10)
            java.lang.Object r12 = r12.get(r5)
            com.google.android.gms.internal.measurement.q r12 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r12
            com.google.android.gms.internal.measurement.C r0 = r11.f53817b
            com.google.android.gms.internal.measurement.q r12 = r0.a(r11, r12)
            java.util.Iterator r10 = r10.g()
            if (r10 == 0) goto L32b
        L2fb:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L32b
            java.lang.Object r0 = r10.next()
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            r11.e(r9, r0)
            r0 = r12
            com.google.android.gms.internal.measurement.g r0 = (com.google.android.gms.internal.measurement.C4601g) r0
            com.google.android.gms.internal.measurement.q r0 = r11.a(r0)
            boolean r1 = r0 instanceof com.google.android.gms.internal.measurement.C4629k
            if (r1 == 0) goto L2fb
            com.google.android.gms.internal.measurement.k r0 = (com.google.android.gms.internal.measurement.C4629k) r0
            java.lang.String r1 = r0.f53793b
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L322
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            goto L32d
        L322:
            java.lang.String r1 = r0.f53793b
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2fb
            goto L32d
        L32b:
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
        L32d:
            return r0
        L32e:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Variable name in FOR_IN must be a string"
            r9.<init>(r10)
            throw r9
    }
}
