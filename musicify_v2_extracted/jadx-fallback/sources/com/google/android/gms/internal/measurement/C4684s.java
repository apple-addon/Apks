package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4684s implements com.google.android.gms.internal.measurement.InterfaceC4671q, java.lang.Iterable<com.google.android.gms.internal.measurement.InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f53873a;

    public C4684s(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f53873a = r1
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "StringValue cannot be null."
            r0.<init>(r1)
            throw r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q c() {
            r1 = this;
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r1.f53873a
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Double d() {
            r2 = this;
            java.lang.String r2 = r2.f53873a
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto Lf
            r0 = 0
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
        Lf:
            java.lang.Double r2 = java.lang.Double.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L14
            return r2
        L14:
            r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            java.lang.Double r2 = java.lang.Double.valueOf(r0)
            return r2
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = r0.f53873a
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.google.android.gms.internal.measurement.C4684s
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.google.android.gms.internal.measurement.s r2 = (com.google.android.gms.internal.measurement.C4684s) r2
            java.lang.String r1 = r1.f53873a
            java.lang.String r2 = r2.f53873a
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.lang.Boolean f() {
            r0 = this;
            java.lang.String r0 = r0.f53873a
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> g() {
            r1 = this;
            com.google.android.gms.internal.measurement.v r0 = new com.google.android.gms.internal.measurement.v
            r0.<init>(r1)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f53873a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<com.google.android.gms.internal.measurement.InterfaceC4671q> iterator() {
            r1 = this;
            com.google.android.gms.internal.measurement.u r0 = new com.google.android.gms.internal.measurement.u
            r0.<init>(r1)
            return r0
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final com.google.android.gms.internal.measurement.InterfaceC4671q r(java.lang.String r29, com.google.android.gms.internal.measurement.C4646m2 r30, java.util.ArrayList r31) {
            r28 = this;
            r1 = r29
            java.lang.String r6 = "trim"
            java.lang.String r7 = "concat"
            java.lang.String r11 = "charAt"
            boolean r12 = r11.equals(r1)
            java.lang.String r13 = "toLocaleUpperCase"
            java.lang.String r14 = "toString"
            java.lang.String r15 = "toLocaleLowerCase"
            r16 = -1
            java.lang.String r5 = "toLowerCase"
            java.lang.String r4 = "substring"
            java.lang.String r10 = "split"
            java.lang.String r9 = "slice"
            java.lang.String r8 = "search"
            r20 = r12
            java.lang.String r12 = "replace"
            java.lang.String r2 = "match"
            java.lang.String r3 = "lastIndexOf"
            r21 = r11
            java.lang.String r11 = "indexOf"
            java.lang.String r0 = "hasOwnProperty"
            r22 = r6
            java.lang.String r6 = "toUpperCase"
            if (r20 != 0) goto La3
            boolean r20 = r7.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r0.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r11.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r3.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r2.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r12.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r8.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r9.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r10.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r4.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r5.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r15.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r14.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r6.equals(r1)
            if (r20 != 0) goto La3
            boolean r20 = r13.equals(r1)
            if (r20 != 0) goto La3
            r20 = r0
            r0 = r22
            boolean r22 = r0.equals(r1)
            if (r22 == 0) goto L97
            goto La7
        L97:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = " is not a String function"
            java.lang.String r1 = r1.concat(r2)
            r0.<init>(r1)
            throw r0
        La3:
            r20 = r0
            r0 = r22
        La7:
            java.lang.String r22 = "undefined"
            r23 = r14
            r24 = r15
            r25 = 0
            r14 = r28
            java.lang.String r15 = r14.f53873a
            int r27 = r1.hashCode()
            switch(r27) {
                case -1789698943: goto L176;
                case -1776922004: goto L163;
                case -1464939364: goto L154;
                case -1361633751: goto L147;
                case -1354795244: goto L13b;
                case -1137582698: goto L132;
                case -906336856: goto L129;
                case -726908483: goto L120;
                case -467511597: goto L116;
                case -399551817: goto L10c;
                case 3568674: goto L102;
                case 103668165: goto Lf8;
                case 109526418: goto Lee;
                case 109648666: goto Le3;
                case 530542161: goto Ld8;
                case 1094496948: goto Lcd;
                case 1943291465: goto Lc2;
                default: goto Lba;
            }
        Lba:
            r1 = r16
        Lbc:
            r7 = r20
            r0 = r21
            goto L184
        Lc2:
            boolean r0 = r1.equals(r11)
            if (r0 != 0) goto Lc9
            goto Lba
        Lc9:
            r0 = 16
            goto L144
        Lcd:
            boolean r0 = r1.equals(r12)
            if (r0 != 0) goto Ld4
            goto Lba
        Ld4:
            r0 = 15
            goto L144
        Ld8:
            boolean r0 = r1.equals(r4)
            if (r0 != 0) goto Ldf
            goto Lba
        Ldf:
            r0 = 14
            goto L144
        Le3:
            boolean r0 = r1.equals(r10)
            if (r0 != 0) goto Lea
            goto Lba
        Lea:
            r0 = 13
            goto L144
        Lee:
            boolean r0 = r1.equals(r9)
            if (r0 != 0) goto Lf5
            goto Lba
        Lf5:
            r0 = 12
            goto L144
        Lf8:
            boolean r0 = r1.equals(r2)
            if (r0 != 0) goto Lff
            goto Lba
        Lff:
            r0 = 11
            goto L144
        L102:
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L109
            goto Lba
        L109:
            r0 = 10
            goto L144
        L10c:
            boolean r0 = r1.equals(r6)
            if (r0 != 0) goto L113
            goto Lba
        L113:
            r0 = 9
            goto L144
        L116:
            boolean r0 = r1.equals(r3)
            if (r0 != 0) goto L11d
            goto Lba
        L11d:
            r0 = 8
            goto L144
        L120:
            boolean r0 = r1.equals(r13)
            if (r0 != 0) goto L127
            goto Lba
        L127:
            r0 = 7
            goto L144
        L129:
            boolean r0 = r1.equals(r8)
            if (r0 != 0) goto L130
            goto Lba
        L130:
            r0 = 6
            goto L144
        L132:
            boolean r0 = r1.equals(r5)
            if (r0 != 0) goto L139
            goto Lba
        L139:
            r0 = 5
            goto L144
        L13b:
            boolean r0 = r1.equals(r7)
            if (r0 != 0) goto L143
            goto Lba
        L143:
            r0 = 4
        L144:
            r1 = r0
            goto Lbc
        L147:
            r0 = r21
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L150
            goto L16d
        L150:
            r7 = r20
            r1 = 3
            goto L184
        L154:
            r0 = r21
            r7 = r24
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L15f
            goto L16d
        L15f:
            r7 = r20
            r1 = 2
            goto L184
        L163:
            r0 = r21
            r7 = r23
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L172
        L16d:
            r1 = r16
            r7 = r20
            goto L184
        L172:
            r7 = r20
            r1 = 1
            goto L184
        L176:
            r7 = r20
            r0 = r21
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L183
            r1 = r16
            goto L184
        L183:
            r1 = 0
        L184:
            switch(r1) {
                case 0: goto L606;
                case 1: goto L5fd;
                case 2: goto L5eb;
                case 3: goto L5a7;
                case 4: goto L570;
                case 5: goto L55e;
                case 6: goto L516;
                case 7: goto L506;
                case 8: goto L4a7;
                case 9: goto L495;
                case 10: goto L485;
                case 11: goto L43d;
                case 12: goto L3a7;
                case 13: goto L2e8;
                case 14: goto L26d;
                case 15: goto L1e7;
                case 16: goto L18f;
                default: goto L187;
            }
        L187:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Command not supported"
            r0.<init>(r1)
            throw r0
        L18f:
            r1 = r31
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r11, r1)
            int r0 = r1.size()
            if (r0 > 0) goto L1a0
            r5 = r30
        L19d:
            r0 = r22
            goto L1b4
        L1a0:
            r0 = 0
            java.lang.Object r0 = r1.get(r0)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            r5 = r30
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r5, r0)
            java.lang.String r22 = r0.e()
            goto L19d
        L1b4:
            int r2 = r1.size()
            r3 = 2
            if (r2 >= r3) goto L1be
            r1 = r25
            goto L1d3
        L1be:
            r2 = 1
            java.lang.Object r1 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r5, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
        L1d3:
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            com.google.android.gms.internal.measurement.j r3 = new com.google.android.gms.internal.measurement.j
            int r1 = (int) r1
            int r0 = r15.indexOf(r0, r1)
            double r0 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.<init>(r0)
            return r3
        L1e7:
            r5 = r30
            r1 = r31
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r12, r1)
            com.google.android.gms.internal.measurement.x r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53848v
            boolean r2 = r1.isEmpty()
            if (r2 != 0) goto L21b
            r2 = 0
            java.lang.Object r3 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r2 = r2.a(r5, r3)
            java.lang.String r22 = r2.e()
            int r2 = r1.size()
            r3 = 1
            if (r2 <= r3) goto L21b
            java.lang.Object r0 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
        L21b:
            r1 = r22
            int r2 = r15.indexOf(r1)
            if (r2 >= 0) goto L225
            goto L57a
        L225:
            boolean r3 = r0 instanceof com.google.android.gms.internal.measurement.AbstractC4643m
            if (r3 == 0) goto L251
            com.google.android.gms.internal.measurement.m r0 = (com.google.android.gms.internal.measurement.AbstractC4643m) r0
            com.google.android.gms.internal.measurement.s r3 = new com.google.android.gms.internal.measurement.s
            r3.<init>(r1)
            com.google.android.gms.internal.measurement.j r4 = new com.google.android.gms.internal.measurement.j
            double r6 = (double) r2
            java.lang.Double r6 = java.lang.Double.valueOf(r6)
            r4.<init>(r6)
            r6 = 3
            com.google.android.gms.internal.measurement.q[] r6 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r6]
            r7 = 0
            r6[r7] = r3
            r17 = 1
            r6[r17] = r4
            r19 = 2
            r6[r19] = r14
            java.util.List r3 = java.util.Arrays.asList(r6)
            com.google.android.gms.internal.measurement.q r0 = r0.a(r5, r3)
            goto L252
        L251:
            r7 = 0
        L252:
            com.google.android.gms.internal.measurement.s r3 = new com.google.android.gms.internal.measurement.s
            java.lang.String r4 = r15.substring(r7, r2)
            java.lang.String r0 = r0.e()
            int r1 = r1.length()
            int r1 = r1 + r2
            java.lang.String r1 = r15.substring(r1)
            java.lang.String r0 = J3.C1334e.a(r4, r0, r1)
            r3.<init>(r0)
            return r3
        L26d:
            r5 = r30
            r1 = r31
            r0 = 2
            r7 = 0
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r4, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L296
            java.lang.Object r0 = r1.get(r7)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r5, r0)
            java.lang.Double r0 = r0.d()
            double r2 = r0.doubleValue()
            double r2 = com.google.android.gms.internal.measurement.C4735z1.a(r2)
            int r0 = (int) r2
            goto L297
        L296:
            r0 = 0
        L297:
            int r2 = r1.size()
            r3 = 1
            if (r2 <= r3) goto L2b9
            java.lang.Object r1 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r5, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            int r1 = (int) r1
        L2b7:
            r2 = 0
            goto L2be
        L2b9:
            int r1 = r15.length()
            goto L2b7
        L2be:
            int r0 = java.lang.Math.max(r0, r2)
            int r3 = r15.length()
            int r0 = java.lang.Math.min(r0, r3)
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r15.length()
            int r1 = java.lang.Math.min(r1, r2)
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            int r3 = java.lang.Math.min(r0, r1)
            int r0 = java.lang.Math.max(r0, r1)
            java.lang.String r0 = r15.substring(r3, r0)
            r2.<init>(r0)
            return r2
        L2e8:
            r5 = r30
            r1 = r31
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r10, r1)
            int r0 = r15.length()
            if (r0 != 0) goto L302
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r3 = 1
            com.google.android.gms.internal.measurement.q[] r1 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r3]
            r2 = 0
            r1[r2] = r14
            r0.<init>(r1)
            return r0
        L302:
            r2 = 0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r3 = r1.isEmpty()
            if (r3 == 0) goto L313
            r0.add(r14)
            goto L3a1
        L313:
            java.lang.Object r3 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r3 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r3
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r2 = r2.a(r5, r3)
            java.lang.String r2 = r2.e()
            int r3 = r1.size()
            r4 = 1
            if (r3 <= r4) goto L34a
            java.lang.Object r1 = r1.get(r4)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r3 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r3.a(r5, r1)
            java.lang.Double r1 = r1.d()
            double r3 = r1.doubleValue()
            int r1 = com.google.android.gms.internal.measurement.C4735z1.i(r3)
            long r3 = (long) r1
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            goto L34d
        L34a:
            r3 = 2147483647(0x7fffffff, double:1.060997895E-314)
        L34d:
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L359
            com.google.android.gms.internal.measurement.g r0 = new com.google.android.gms.internal.measurement.g
            r0.<init>()
            return r0
        L359:
            java.lang.String r1 = java.util.regex.Pattern.quote(r2)
            int r5 = (int) r3
            r17 = 1
            int r5 = r5 + 1
            java.lang.String[] r1 = r15.split(r1, r5)
            int r5 = r1.length
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L387
            int r2 = r1.length
            if (r2 <= 0) goto L387
            r18 = 0
            r2 = r1[r18]
            boolean r9 = r2.isEmpty()
            int r2 = r1.length
            int r2 = r2 + (-1)
            r2 = r1[r2]
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L388
            int r2 = r1.length
            int r5 = r2 + (-1)
            goto L388
        L387:
            r9 = 0
        L388:
            int r2 = r1.length
            long r6 = (long) r2
            int r2 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r2 <= 0) goto L390
            int r5 = r5 + (-1)
        L390:
            if (r9 >= r5) goto L3a1
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            r3 = r1[r9]
            r2.<init>(r3)
            r0.add(r2)
            r17 = 1
            int r9 = r9 + 1
            goto L390
        L3a1:
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            r1.<init>(r0)
            return r1
        L3a7:
            r5 = r30
            r1 = r31
            r0 = 2
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r9, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L3cb
            r2 = 0
            java.lang.Object r0 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r5, r0)
            java.lang.Double r0 = r0.d()
            double r2 = r0.doubleValue()
            goto L3cd
        L3cb:
            r2 = r25
        L3cd:
            double r2 = com.google.android.gms.internal.measurement.C4735z1.a(r2)
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 >= 0) goto L3e2
            int r0 = r15.length()
            double r6 = (double) r0
            double r6 = r6 + r2
            r2 = r25
            double r6 = java.lang.Math.max(r6, r2)
            goto L3eb
        L3e2:
            int r0 = r15.length()
            double r6 = (double) r0
            double r6 = java.lang.Math.min(r2, r6)
        L3eb:
            int r0 = (int) r6
            int r2 = r1.size()
            r3 = 1
            if (r2 <= r3) goto L408
            java.lang.Object r1 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r5, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
            goto L40d
        L408:
            int r1 = r15.length()
            double r1 = (double) r1
        L40d:
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 >= 0) goto L422
            int r5 = r15.length()
            double r5 = (double) r5
            double r5 = r5 + r1
            double r1 = java.lang.Math.max(r5, r3)
            goto L42b
        L422:
            int r3 = r15.length()
            double r3 = (double) r3
            double r1 = java.lang.Math.min(r1, r3)
        L42b:
            int r1 = (int) r1
            int r1 = r1 - r0
            r7 = 0
            int r1 = java.lang.Math.max(r7, r1)
            int r1 = r1 + r0
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r0 = r15.substring(r0, r1)
            r2.<init>(r0)
            return r2
        L43d:
            r5 = r30
            r1 = r31
            r3 = 1
            r7 = 0
            com.google.android.gms.internal.measurement.C4735z1.m(r3, r2, r1)
            int r0 = r1.size()
            if (r0 > 0) goto L44f
            java.lang.String r0 = ""
            goto L45f
        L44f:
            java.lang.Object r0 = r1.get(r7)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            java.lang.String r0 = r0.e()
        L45f:
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.util.regex.Matcher r0 = r0.matcher(r15)
            boolean r1 = r0.find()
            if (r1 == 0) goto L482
            com.google.android.gms.internal.measurement.g r1 = new com.google.android.gms.internal.measurement.g
            com.google.android.gms.internal.measurement.s r2 = new com.google.android.gms.internal.measurement.s
            java.lang.String r0 = r0.group()
            r2.<init>(r0)
            r3 = 1
            com.google.android.gms.internal.measurement.q[] r0 = new com.google.android.gms.internal.measurement.InterfaceC4671q[r3]
            r7 = 0
            r0[r7] = r2
            r1.<init>(r0)
            return r1
        L482:
            com.google.android.gms.internal.measurement.o r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.w
            return r0
        L485:
            r1 = r31
            r7 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r7, r6, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r15.trim()
            r0.<init>(r1)
            return r0
        L495:
            r1 = r31
            r7 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r7, r6, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.util.Locale r1 = java.util.Locale.ENGLISH
            java.lang.String r1 = r15.toUpperCase(r1)
            r0.<init>(r1)
            return r0
        L4a7:
            r5 = r30
            r1 = r31
            r0 = 2
            r7 = 0
            com.google.android.gms.internal.measurement.C4735z1.m(r0, r3, r1)
            int r0 = r1.size()
            if (r0 > 0) goto L4b9
        L4b6:
            r0 = r22
            goto L4ca
        L4b9:
            java.lang.Object r0 = r1.get(r7)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r2.a(r5, r0)
            java.lang.String r22 = r0.e()
            goto L4b6
        L4ca:
            int r2 = r1.size()
            r3 = 2
            if (r2 >= r3) goto L4d4
            r1 = 9221120237041090560(0x7ff8000000000000, double:NaN)
            goto L4e9
        L4d4:
            r3 = 1
            java.lang.Object r1 = r1.get(r3)
            com.google.android.gms.internal.measurement.q r1 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r1
            com.google.android.gms.internal.measurement.C r2 = r5.f53817b
            com.google.android.gms.internal.measurement.q r1 = r2.a(r5, r1)
            java.lang.Double r1 = r1.d()
            double r1 = r1.doubleValue()
        L4e9:
            boolean r3 = java.lang.Double.isNaN(r1)
            if (r3 == 0) goto L4f2
            r1 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            goto L4f6
        L4f2:
            double r1 = com.google.android.gms.internal.measurement.C4735z1.a(r1)
        L4f6:
            com.google.android.gms.internal.measurement.j r3 = new com.google.android.gms.internal.measurement.j
            int r1 = (int) r1
            int r0 = r15.lastIndexOf(r0, r1)
            double r0 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r3.<init>(r0)
            return r3
        L506:
            r1 = r31
            r2 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r2, r13, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r15.toUpperCase()
            r0.<init>(r1)
            return r0
        L516:
            r5 = r30
            r1 = r31
            r2 = 0
            r3 = 1
            com.google.android.gms.internal.measurement.C4735z1.m(r3, r8, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L535
            java.lang.Object r0 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            java.lang.String r22 = r0.e()
        L535:
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r22)
            java.util.regex.Matcher r0 = r0.matcher(r15)
            boolean r1 = r0.find()
            if (r1 == 0) goto L552
            com.google.android.gms.internal.measurement.j r1 = new com.google.android.gms.internal.measurement.j
            int r0 = r0.start()
            double r2 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r2)
            r1.<init>(r0)
            return r1
        L552:
            com.google.android.gms.internal.measurement.j r0 = new com.google.android.gms.internal.measurement.j
            r1 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            java.lang.Double r1 = java.lang.Double.valueOf(r1)
            r0.<init>(r1)
            return r0
        L55e:
            r1 = r31
            r2 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r2, r5, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.util.Locale r1 = java.util.Locale.ENGLISH
            java.lang.String r1 = r15.toLowerCase(r1)
            r0.<init>(r1)
            return r0
        L570:
            r5 = r30
            r1 = r31
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L57b
        L57a:
            return r14
        L57b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r15)
            r9 = 0
        L581:
            int r2 = r1.size()
            if (r9 >= r2) goto L59d
            java.lang.Object r2 = r1.get(r9)
            com.google.android.gms.internal.measurement.q r2 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r2
            com.google.android.gms.internal.measurement.C r3 = r5.f53817b
            com.google.android.gms.internal.measurement.q r2 = r3.a(r5, r2)
            java.lang.String r2 = r2.e()
            r0.append(r2)
            r3 = 1
            int r9 = r9 + r3
            goto L581
        L59d:
            com.google.android.gms.internal.measurement.s r1 = new com.google.android.gms.internal.measurement.s
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            return r1
        L5a7:
            r5 = r30
            r1 = r31
            r3 = 1
            com.google.android.gms.internal.measurement.C4735z1.m(r3, r0, r1)
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L5d0
            r2 = 0
            java.lang.Object r0 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            java.lang.Double r0 = r0.d()
            double r0 = r0.doubleValue()
            double r0 = com.google.android.gms.internal.measurement.C4735z1.a(r0)
            int r9 = (int) r0
            goto L5d1
        L5d0:
            r9 = 0
        L5d1:
            if (r9 < 0) goto L5e8
            int r0 = r15.length()
            if (r9 < r0) goto L5da
            goto L5e8
        L5da:
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            char r1 = r15.charAt(r9)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.<init>(r1)
            return r0
        L5e8:
            com.google.android.gms.internal.measurement.s r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53847E
            return r0
        L5eb:
            r1 = r31
            r7 = r24
            r2 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r2, r7, r1)
            com.google.android.gms.internal.measurement.s r0 = new com.google.android.gms.internal.measurement.s
            java.lang.String r1 = r15.toLowerCase()
            r0.<init>(r1)
            return r0
        L5fd:
            r1 = r31
            r7 = r23
            r2 = 0
            com.google.android.gms.internal.measurement.C4735z1.e(r2, r7, r1)
            return r14
        L606:
            r5 = r30
            r1 = r31
            r2 = 0
            r3 = 1
            com.google.android.gms.internal.measurement.C4735z1.e(r3, r7, r1)
            java.lang.Object r0 = r1.get(r2)
            com.google.android.gms.internal.measurement.q r0 = (com.google.android.gms.internal.measurement.InterfaceC4671q) r0
            com.google.android.gms.internal.measurement.C r1 = r5.f53817b
            com.google.android.gms.internal.measurement.q r0 = r1.a(r5, r0)
            java.lang.String r1 = r0.e()
            java.lang.String r2 = "length"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L628
            goto L641
        L628:
            java.lang.Double r0 = r0.d()
            double r0 = r0.doubleValue()
            double r2 = java.lang.Math.floor(r0)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L644
            int r0 = (int) r0
            if (r0 < 0) goto L644
            int r1 = r15.length()
            if (r0 >= r1) goto L644
        L641:
            com.google.android.gms.internal.measurement.h r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53845C
            return r0
        L644:
            com.google.android.gms.internal.measurement.h r0 = com.google.android.gms.internal.measurement.InterfaceC4671q.f53846D
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "\""
            r0.<init>(r1)
            java.lang.String r2 = r2.f53873a
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
