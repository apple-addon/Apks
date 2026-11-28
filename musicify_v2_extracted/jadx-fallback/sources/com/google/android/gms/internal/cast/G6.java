package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4521v1 f52914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.F f52915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f52916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4360b f52917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4462n5 f52918e;

    public G6(com.google.android.gms.internal.cast.C4521v1 r1, com.google.android.gms.internal.cast.F r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f52914a = r1
            r0.f52915b = r2
            r0.f52916c = r3
            com.google.android.gms.internal.cast.n5 r1 = new com.google.android.gms.internal.cast.n5
            r1.<init>(r0)
            r0.f52918e = r1
            return
    }

    public final void a(com.google.android.gms.internal.cast.C4449m0 r4) {
            r3 = this;
            int r0 = r4.f53204e
            r1 = 2
            if (r0 != r1) goto Lc
            com.google.android.gms.internal.cast.b r2 = r3.f52917d
            if (r2 == 0) goto Lc
            r3.c()
        Lc:
            if (r0 != r1) goto L1a
            com.google.android.gms.internal.cast.b r0 = new com.google.android.gms.internal.cast.b
            com.google.android.gms.internal.cast.v1 r1 = r3.f52914a
            java.lang.String r2 = r3.f52916c
            r0.<init>(r1, r2)
            r3.f52917d = r0
            goto L20
        L1a:
            com.google.android.gms.internal.cast.b r0 = r3.b()
            r3.f52917d = r0
        L20:
            com.google.android.gms.internal.cast.b r3 = r3.f52917d
            p283ne.C5538m.h(r3)
            long r0 = r3.f53072h
            r4.f53203d = r0
            java.util.List r3 = r3.f53066b
            r3.add(r4)
            return
    }

    public final com.google.android.gms.internal.cast.C4360b b() {
            r3 = this;
            com.google.android.gms.internal.cast.b r0 = r3.f52917d
            if (r0 != 0) goto L13
            com.google.android.gms.internal.cast.b r0 = new com.google.android.gms.internal.cast.b
            com.google.android.gms.internal.cast.v1 r1 = r3.f52914a
            java.lang.String r2 = r3.f52916c
            r0.<init>(r1, r2)
            r3.f52917d = r0
            r1 = 1
            r0.b(r1)
        L13:
            com.google.android.gms.internal.cast.b r3 = r3.f52917d
            return r3
    }

    public final void c() {
            r29 = this;
            r0 = r29
            com.google.android.gms.internal.cast.b r1 = r0.f52917d
            if (r1 == 0) goto L543
            ce.e r2 = r1.f53074j
            r3 = 0
            if (r2 == 0) goto Lf
            r2.f37267m = r3
            r1.f53074j = r3
        Lf:
            com.google.android.gms.internal.cast.j3 r2 = com.google.android.gms.internal.cast.C4436k3.q()
            r2.e()
            com.google.android.gms.internal.cast.K6 r4 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r4 = (com.google.android.gms.internal.cast.C4436k3) r4
            long r5 = r1.f53073i
            r4.s(r5)
            java.lang.String r4 = r1.l
            if (r4 == 0) goto L2d
            r2.e()
            com.google.android.gms.internal.cast.K6 r5 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            r5.x(r4)
        L2d:
            com.google.android.gms.internal.cast.e5 r4 = com.google.android.gms.internal.cast.C4398f5.p()
            java.lang.String r5 = r1.f53077n
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L51
            java.lang.String r5 = r1.f53077n
            r2.e()
            com.google.android.gms.internal.cast.K6 r6 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r6 = (com.google.android.gms.internal.cast.C4436k3) r6
            r6.t(r5)
            java.lang.String r5 = r1.f53077n
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.q(r5)
        L51:
            java.lang.String r5 = r1.f53078o
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L65
            java.lang.String r5 = r1.f53078o
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.r(r5)
        L65:
            java.lang.String r5 = r1.f53079p
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L79
            java.lang.String r5 = r1.f53079p
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.s(r5)
        L79:
            java.lang.String r5 = r1.f53080q
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L8d
            java.lang.String r5 = r1.f53080q
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.t(r5)
        L8d:
            java.lang.String r5 = r1.f53081r
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto La1
            java.lang.String r5 = r1.f53081r
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.u(r5)
        La1:
            java.lang.String r5 = r1.f53082s
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto Lb5
            java.lang.String r5 = r1.f53082s
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r6 = (com.google.android.gms.internal.cast.C4398f5) r6
            r6.v(r5)
        Lb5:
            int r5 = r1.f53083t
            r7 = 5
            r8 = 4
            r9 = 3
            r10 = 1
            r11 = 2
            if (r5 == r10) goto Ld0
            if (r5 == r11) goto Lce
            if (r5 == r9) goto Lcc
            if (r5 == r8) goto Lca
            if (r5 == r7) goto Lc8
            r5 = r10
            goto Ld1
        Lc8:
            r5 = 6
            goto Ld1
        Lca:
            r5 = r7
            goto Ld1
        Lcc:
            r5 = r8
            goto Ld1
        Lce:
            r5 = r9
            goto Ld1
        Ld0:
            r5 = r11
        Ld1:
            r4.e()
            com.google.android.gms.internal.cast.K6 r12 = r4.f52922b
            com.google.android.gms.internal.cast.f5 r12 = (com.google.android.gms.internal.cast.C4398f5) r12
            r12.w(r5)
            com.google.android.gms.internal.cast.K6 r4 = r4.g()
            com.google.android.gms.internal.cast.f5 r4 = (com.google.android.gms.internal.cast.C4398f5) r4
            r2.e()
            com.google.android.gms.internal.cast.K6 r5 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            r5.D(r4)
            com.google.android.gms.internal.cast.Y2 r4 = com.google.android.gms.internal.cast.Z2.p()
            java.lang.String r5 = com.google.android.gms.internal.cast.C4360b.w
            r4.e()
            com.google.android.gms.internal.cast.K6 r12 = r4.f52922b
            com.google.android.gms.internal.cast.Z2 r12 = (com.google.android.gms.internal.cast.Z2) r12
            r12.r(r5)
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.Z2 r5 = (com.google.android.gms.internal.cast.Z2) r5
            java.lang.String r12 = r1.f53071g
            r5.q(r12)
            com.google.android.gms.internal.cast.K6 r4 = r4.g()
            com.google.android.gms.internal.cast.Z2 r4 = (com.google.android.gms.internal.cast.Z2) r4
            r2.e()
            com.google.android.gms.internal.cast.K6 r5 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            r5.B(r4)
            com.google.android.gms.internal.cast.r3 r4 = com.google.android.gms.internal.cast.C4499s3.p()
            com.google.android.gms.internal.cast.Z0 r5 = r1.f53065a
            java.lang.Object r5 = r5.a()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L143
            com.google.android.gms.internal.cast.G3 r12 = com.google.android.gms.internal.cast.H3.p()
            r12.e()
            com.google.android.gms.internal.cast.K6 r13 = r12.f52922b
            com.google.android.gms.internal.cast.H3 r13 = (com.google.android.gms.internal.cast.H3) r13
            r13.q(r5)
            com.google.android.gms.internal.cast.K6 r5 = r12.g()
            com.google.android.gms.internal.cast.H3 r5 = (com.google.android.gms.internal.cast.H3) r5
            r4.e()
            com.google.android.gms.internal.cast.K6 r12 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r12 = (com.google.android.gms.internal.cast.C4499s3) r12
            r12.q(r5)
        L143:
            java.lang.String r5 = r1.f53075k
            r12 = 0
            r13 = 16
            if (r5 == 0) goto L17f
            java.lang.String r14 = "-"
            java.lang.String r15 = ""
            java.lang.String r14 = r5.replace(r14, r15)     // Catch: java.lang.NumberFormatException -> L168
            int r15 = r14.length()     // Catch: java.lang.NumberFormatException -> L168
            int r15 = java.lang.Math.min(r13, r15)     // Catch: java.lang.NumberFormatException -> L168
            java.lang.String r14 = r14.substring(r12, r15)     // Catch: java.lang.NumberFormatException -> L168
            java.math.BigInteger r15 = new java.math.BigInteger     // Catch: java.lang.NumberFormatException -> L168
            r15.<init>(r14, r13)     // Catch: java.lang.NumberFormatException -> L168
            long r14 = r15.longValue()     // Catch: java.lang.NumberFormatException -> L168
            goto L175
        L168:
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            ge.b r14 = com.google.android.gms.internal.cast.C4360b.f53063v
            java.lang.String r15 = "receiverSessionId %s is not valid for hash"
            r14.c(r15, r5)
            r14 = 0
        L175:
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r5 = (com.google.android.gms.internal.cast.C4499s3) r5
            r5.r(r14)
        L17f:
            java.util.List r5 = r1.f53066b
            boolean r14 = r5.isEmpty()
            if (r14 != 0) goto L209
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r5 = r5.iterator()
        L190:
            boolean r15 = r5.hasNext()
            if (r15 == 0) goto L1ff
            java.lang.Object r15 = r5.next()
            com.google.android.gms.internal.cast.m0 r15 = (com.google.android.gms.internal.cast.C4449m0) r15
            r15.getClass()
            com.google.android.gms.internal.cast.p3 r6 = com.google.android.gms.internal.cast.C4484q3.p()
            r6.e()
            com.google.android.gms.internal.cast.K6 r7 = r6.f52922b
            com.google.android.gms.internal.cast.q3 r7 = (com.google.android.gms.internal.cast.C4484q3) r7
            int r12 = r15.f53204e
            r7.u(r12)
            long r8 = r15.f53201b
            r16 = r8
            long r7 = r15.f53203d
            long r8 = r16 - r7
            int r7 = (int) r8
            long r8 = (long) r7
            r6.e()
            com.google.android.gms.internal.cast.K6 r12 = r6.f52922b
            com.google.android.gms.internal.cast.q3 r12 = (com.google.android.gms.internal.cast.C4484q3) r12
            r12.t(r8)
            r6.e()
            com.google.android.gms.internal.cast.K6 r8 = r6.f52922b
            com.google.android.gms.internal.cast.q3 r8 = (com.google.android.gms.internal.cast.C4484q3) r8
            r8.q(r7)
            java.lang.Integer r7 = r15.f53200a
            if (r7 == 0) goto L1df
            int r7 = r7.intValue()
            r6.e()
            com.google.android.gms.internal.cast.K6 r8 = r6.f52922b
            com.google.android.gms.internal.cast.q3 r8 = (com.google.android.gms.internal.cast.C4484q3) r8
            r8.r(r7)
        L1df:
            java.lang.Boolean r7 = r15.f53202c
            if (r7 == 0) goto L1f1
            boolean r7 = r7.booleanValue()
            r6.e()
            com.google.android.gms.internal.cast.K6 r8 = r6.f52922b
            com.google.android.gms.internal.cast.q3 r8 = (com.google.android.gms.internal.cast.C4484q3) r8
            r8.s(r7)
        L1f1:
            com.google.android.gms.internal.cast.K6 r6 = r6.g()
            com.google.android.gms.internal.cast.q3 r6 = (com.google.android.gms.internal.cast.C4484q3) r6
            r14.add(r6)
            r7 = 5
            r8 = 4
            r9 = 3
            r12 = 0
            goto L190
        L1ff:
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r5 = (com.google.android.gms.internal.cast.C4499s3) r5
            r5.s(r14)
        L209:
            java.util.List r5 = r1.f53067c
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L270
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L21a:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L266
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.cast.C r7 = (com.google.android.gms.internal.cast.C) r7
            r7.getClass()
            com.google.android.gms.internal.cast.w3 r8 = com.google.android.gms.internal.cast.C4539x3.p()
            long r14 = r7.f52873b
            r17 = r14
            long r13 = r7.f52874c
            long r14 = r17 - r13
            int r12 = (int) r14
            r8.e()
            com.google.android.gms.internal.cast.K6 r13 = r8.f52922b
            com.google.android.gms.internal.cast.x3 r13 = (com.google.android.gms.internal.cast.C4539x3) r13
            r13.q(r12)
            int r7 = r7.f52872a
            if (r7 == r10) goto L24f
            if (r7 == r11) goto L24d
            r12 = 3
            if (r7 == r12) goto L24b
            r7 = r10
            goto L250
        L24b:
            r7 = 4
            goto L250
        L24d:
            r7 = 3
            goto L250
        L24f:
            r7 = r11
        L250:
            r8.e()
            com.google.android.gms.internal.cast.K6 r13 = r8.f52922b
            com.google.android.gms.internal.cast.x3 r13 = (com.google.android.gms.internal.cast.C4539x3) r13
            r13.r(r7)
            com.google.android.gms.internal.cast.K6 r7 = r8.g()
            com.google.android.gms.internal.cast.x3 r7 = (com.google.android.gms.internal.cast.C4539x3) r7
            r6.add(r7)
            r13 = 16
            goto L21a
        L266:
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r5 = (com.google.android.gms.internal.cast.C4499s3) r5
            r5.u(r6)
        L270:
            java.util.List r5 = r1.f53068d
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L44b
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r5.iterator()
        L281:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L441
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.cast.k0 r7 = (com.google.android.gms.internal.cast.C4433k0) r7
            r7.getClass()
            com.google.android.gms.internal.cast.l3 r8 = com.google.android.gms.internal.cast.C4452m3.p()
            java.lang.String r13 = r7.f53174a
            int r14 = r13.hashCode()
            r16 = 11
            r15 = 20
            r17 = 13
            r18 = 17
            r19 = 21
            r20 = 7
            r21 = 19
            r22 = 8
            r23 = 12
            r24 = 18
            r25 = 14
            r26 = 10
            r27 = 9
            r28 = 15
            switch(r14) {
                case -1189611734: goto L3a7;
                case -1109843021: goto L39d;
                case -940430091: goto L392;
                case -936597225: goto L387;
                case -930425472: goto L37c;
                case -921113364: goto L371;
                case -900560382: goto L366;
                case -892481550: goto L35b;
                case -844665542: goto L350;
                case -810883302: goto L345;
                case -402284771: goto L339;
                case 3327206: goto L32e;
                case 3363353: goto L323;
                case 3443508: goto L318;
                case 3526264: goto L30d;
                case 3540994: goto L302;
                case 106440182: goto L2f7;
                case 525402049: goto L2eb;
                case 913357482: goto L2df;
                case 1148867366: goto L2d3;
                case 1451542318: goto L2c7;
                case 1873161788: goto L2bb;
                default: goto L2b9;
            }
        L2b9:
            goto L3b2
        L2bb:
            java.lang.String r14 = "queueFetchItemIds"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r28
            goto L3b3
        L2c7:
            java.lang.String r14 = "activeTracks"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r27
            goto L3b3
        L2d3:
            java.lang.String r14 = "trackStyle"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r26
            goto L3b3
        L2df:
            java.lang.String r14 = "queueReorder"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r25
            goto L3b3
        L2eb:
            java.lang.String r14 = "queueFetchItemRange"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 16
            goto L3b3
        L2f7:
            java.lang.String r14 = "pause"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r11
            goto L3b3
        L302:
            java.lang.String r14 = "stop"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 3
            goto L3b3
        L30d:
            java.lang.String r14 = "seek"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 4
            goto L3b3
        L318:
            java.lang.String r14 = "play"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r10
            goto L3b3
        L323:
            java.lang.String r14 = "mute"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 6
            goto L3b3
        L32e:
            java.lang.String r14 = "load"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 0
            goto L3b3
        L339:
            java.lang.String r14 = "setPlaybackRate"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r24
            goto L3b3
        L345:
            java.lang.String r14 = "volume"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = 5
            goto L3b3
        L350:
            java.lang.String r14 = "queueUpdate"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r23
            goto L3b3
        L35b:
            java.lang.String r14 = "status"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r22
            goto L3b3
        L366:
            java.lang.String r14 = "skipAd"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r21
            goto L3b3
        L371:
            java.lang.String r14 = "volume-mute"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r20
            goto L3b3
        L37c:
            java.lang.String r14 = "setPlaybackDevices"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r19
            goto L3b3
        L387:
            java.lang.String r14 = "queueFetchItems"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r18
            goto L3b3
        L392:
            java.lang.String r14 = "queueRemove"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r17
            goto L3b3
        L39d:
            java.lang.String r14 = "launch"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r15
            goto L3b3
        L3a7:
            java.lang.String r14 = "queueInsert"
            boolean r13 = r13.equals(r14)
            if (r13 == 0) goto L3b2
            r13 = r16
            goto L3b3
        L3b2:
            r13 = -1
        L3b3:
            switch(r13) {
                case 0: goto L3ef;
                case 1: goto L3ed;
                case 2: goto L3eb;
                case 3: goto L3e9;
                case 4: goto L3e7;
                case 5: goto L3e4;
                case 6: goto L3e1;
                case 7: goto L3de;
                case 8: goto L3db;
                case 9: goto L3ba;
                case 10: goto L3d8;
                case 11: goto L3d5;
                case 12: goto L3d2;
                case 13: goto L3cf;
                case 14: goto L3cc;
                case 15: goto L3c9;
                case 16: goto L3c6;
                case 17: goto L3c3;
                case 18: goto L3f0;
                case 19: goto L3c0;
                case 20: goto L3bd;
                case 21: goto L3b8;
                default: goto L3b6;
            }
        L3b6:
            r15 = r10
            goto L3f0
        L3b8:
            r16 = 23
        L3ba:
            r15 = r16
            goto L3f0
        L3bd:
            r16 = 22
            goto L3ba
        L3c0:
            r15 = r19
            goto L3f0
        L3c3:
            r15 = r21
            goto L3f0
        L3c6:
            r15 = r24
            goto L3f0
        L3c9:
            r15 = r18
            goto L3f0
        L3cc:
            r15 = 16
            goto L3f0
        L3cf:
            r15 = r28
            goto L3f0
        L3d2:
            r15 = r25
            goto L3f0
        L3d5:
            r15 = r17
            goto L3f0
        L3d8:
            r15 = r23
            goto L3f0
        L3db:
            r15 = r26
            goto L3f0
        L3de:
            r15 = r27
            goto L3f0
        L3e1:
            r15 = r22
            goto L3f0
        L3e4:
            r15 = r20
            goto L3f0
        L3e7:
            r15 = 6
            goto L3f0
        L3e9:
            r15 = 5
            goto L3f0
        L3eb:
            r15 = 4
            goto L3f0
        L3ed:
            r15 = 3
            goto L3f0
        L3ef:
            r15 = r11
        L3f0:
            r8.e()
            com.google.android.gms.internal.cast.K6 r13 = r8.f52922b
            com.google.android.gms.internal.cast.m3 r13 = (com.google.android.gms.internal.cast.C4452m3) r13
            r13.u(r15)
            long r13 = r7.f53175b
            int r13 = (int) r13
            r8.e()
            com.google.android.gms.internal.cast.K6 r14 = r8.f52922b
            com.google.android.gms.internal.cast.m3 r14 = (com.google.android.gms.internal.cast.C4452m3) r14
            r14.q(r13)
            r8.e()
            com.google.android.gms.internal.cast.K6 r13 = r8.f52922b
            com.google.android.gms.internal.cast.m3 r13 = (com.google.android.gms.internal.cast.C4452m3) r13
            int r14 = r7.f53176c
            r13.r(r14)
            long r13 = r7.f53177d
            r17 = r13
            long r12 = r7.f53179f
            long r13 = r17 - r12
            int r12 = (int) r13
            r8.e()
            com.google.android.gms.internal.cast.K6 r13 = r8.f52922b
            com.google.android.gms.internal.cast.m3 r13 = (com.google.android.gms.internal.cast.C4452m3) r13
            r13.s(r12)
            long r12 = r7.f53178e
            long r14 = r7.f53179f
            long r12 = r12 - r14
            int r7 = (int) r12
            r8.e()
            com.google.android.gms.internal.cast.K6 r12 = r8.f52922b
            com.google.android.gms.internal.cast.m3 r12 = (com.google.android.gms.internal.cast.C4452m3) r12
            r12.t(r7)
            com.google.android.gms.internal.cast.K6 r7 = r8.g()
            com.google.android.gms.internal.cast.m3 r7 = (com.google.android.gms.internal.cast.C4452m3) r7
            r6.add(r7)
            goto L281
        L441:
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r5 = (com.google.android.gms.internal.cast.C4499s3) r5
            r5.t(r6)
        L44b:
            com.google.android.gms.internal.cast.o4 r5 = r1.f53076m
            if (r5 == 0) goto L4a0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.google.android.gms.internal.cast.o4 r6 = r1.f53076m
            r6.getClass()
            com.google.android.gms.internal.cast.n3 r7 = com.google.android.gms.internal.cast.C4468o3.p()
            int r8 = r6.f53228a
            if (r8 == r10) goto L472
            if (r8 == r11) goto L46f
            r12 = 3
            if (r8 == r12) goto L46d
            r9 = 4
            if (r8 == r9) goto L46b
            r9 = r10
            goto L473
        L46b:
            r9 = 5
            goto L473
        L46d:
            r9 = 4
            goto L473
        L46f:
            r12 = 3
            r9 = r12
            goto L473
        L472:
            r9 = r11
        L473:
            r7.e()
            com.google.android.gms.internal.cast.K6 r8 = r7.f52922b
            com.google.android.gms.internal.cast.o3 r8 = (com.google.android.gms.internal.cast.C4468o3) r8
            r8.r(r9)
            long r8 = r6.f53229b
            long r10 = r6.f53230c
            long r8 = r8 - r10
            int r6 = (int) r8
            r7.e()
            com.google.android.gms.internal.cast.K6 r8 = r7.f52922b
            com.google.android.gms.internal.cast.o3 r8 = (com.google.android.gms.internal.cast.C4468o3) r8
            r8.q(r6)
            com.google.android.gms.internal.cast.K6 r6 = r7.g()
            com.google.android.gms.internal.cast.o3 r6 = (com.google.android.gms.internal.cast.C4468o3) r6
            r5.add(r6)
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r6 = (com.google.android.gms.internal.cast.C4499s3) r6
            r6.w(r5)
        L4a0:
            java.util.Map r5 = r1.f53069e
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L518
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L4b5:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L50e
            java.lang.Object r7 = r5.next()
            com.google.android.gms.internal.cast.D r7 = (com.google.android.gms.internal.cast.D) r7
            r7.getClass()
            com.google.android.gms.internal.cast.u3 r8 = com.google.android.gms.internal.cast.C4523v3.p()
            r8.e()
            com.google.android.gms.internal.cast.K6 r9 = r8.f52922b
            com.google.android.gms.internal.cast.v3 r9 = (com.google.android.gms.internal.cast.C4523v3) r9
            int r10 = r7.f52885e
            r9.t(r10)
            java.util.concurrent.atomic.AtomicInteger r9 = r7.f52884d
            int r9 = r9.get()
            r8.e()
            com.google.android.gms.internal.cast.K6 r10 = r8.f52922b
            com.google.android.gms.internal.cast.v3 r10 = (com.google.android.gms.internal.cast.C4523v3) r10
            r10.q(r9)
            long r9 = r7.f52881a
            long r11 = r7.f52883c
            long r9 = r9 - r11
            int r9 = (int) r9
            r8.e()
            com.google.android.gms.internal.cast.K6 r10 = r8.f52922b
            com.google.android.gms.internal.cast.v3 r10 = (com.google.android.gms.internal.cast.C4523v3) r10
            r10.r(r9)
            long r9 = r7.f52882b
            long r11 = r7.f52883c
            long r9 = r9 - r11
            int r7 = (int) r9
            r8.e()
            com.google.android.gms.internal.cast.K6 r9 = r8.f52922b
            com.google.android.gms.internal.cast.v3 r9 = (com.google.android.gms.internal.cast.C4523v3) r9
            r9.s(r7)
            com.google.android.gms.internal.cast.K6 r7 = r8.g()
            com.google.android.gms.internal.cast.v3 r7 = (com.google.android.gms.internal.cast.C4523v3) r7
            r6.add(r7)
            goto L4b5
        L50e:
            r4.e()
            com.google.android.gms.internal.cast.K6 r5 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r5 = (com.google.android.gms.internal.cast.C4499s3) r5
            r5.v(r6)
        L518:
            int r5 = r1.f53084u
            r4.e()
            com.google.android.gms.internal.cast.K6 r6 = r4.f52922b
            com.google.android.gms.internal.cast.s3 r6 = (com.google.android.gms.internal.cast.C4499s3) r6
            r6.x(r5)
            com.google.android.gms.internal.cast.K6 r4 = r4.g()
            com.google.android.gms.internal.cast.s3 r4 = (com.google.android.gms.internal.cast.C4499s3) r4
            r2.e()
            com.google.android.gms.internal.cast.K6 r5 = r2.f52922b
            com.google.android.gms.internal.cast.k3 r5 = (com.google.android.gms.internal.cast.C4436k3) r5
            r5.A(r4)
            com.google.android.gms.internal.cast.K6 r2 = r2.g()
            com.google.android.gms.internal.cast.k3 r2 = (com.google.android.gms.internal.cast.C4436k3) r2
            com.google.android.gms.internal.cast.v1 r1 = r1.f53070f
            r4 = 233(0xe9, float:3.27E-43)
            r1.a(r2, r4)
            r0.f52917d = r3
        L543:
            return
    }
}
