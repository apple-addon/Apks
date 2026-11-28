package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements p450w4.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3.K f3870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F4.b f3871b;

    public g() {
            r1 = this;
            r1.<init>()
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f3870a = r0
            F4.b r0 = new F4.b
            r0.<init>()
            r1.f3871b = r0
            return
    }

    @Override // p450w4.n
    public final void b(byte[] r19, int r20, int r21, w4.n.b r22, C3.InterfaceC0997o<p450w4.c> r23) {
            r18 = this;
            r0 = r18
            r1 = r20
            r2 = 2
            r3 = 0
            r4 = -1
            r5 = 1
            int r6 = r1 + r21
            C3.K r7 = r0.f3870a
            r8 = r19
            r7.L(r8, r6)
            r7.N(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            F4.h.d(r7)     // Catch: p509z3.B -> L3e5
        L1c:
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r6 = r7.n(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 != 0) goto L29
            goto L1c
        L29:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
        L2e:
            r9 = r3
            r8 = r4
        L30:
            if (r8 != r4) goto L54
            int r9 = r7.f1639b
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r8 = r7.n(r8)
            if (r8 != 0) goto L3e
            r8 = r3
            goto L30
        L3e:
            java.lang.String r11 = "STYLE"
            boolean r11 = r11.equals(r8)
            if (r11 == 0) goto L48
            r8 = r2
            goto L30
        L48:
            java.lang.String r11 = "NOTE"
            boolean r8 = r8.startsWith(r11)
            if (r8 == 0) goto L52
            r8 = r5
            goto L30
        L52:
            r8 = 3
            goto L30
        L54:
            r7.N(r9)
            if (r8 == 0) goto L3d8
            if (r8 != r5) goto L68
        L5b:
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r8 = r7.n(r8)
            boolean r8 = android.text.TextUtils.isEmpty(r8)
            if (r8 != 0) goto L2e
            goto L5b
        L68:
            if (r8 != r2) goto L395
            boolean r8 = r6.isEmpty()
            if (r8 == 0) goto L38d
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            r7.n(r8)
            F4.b r8 = r0.f3871b
            java.lang.StringBuilder r11 = r8.f3826b
            r11.setLength(r3)
            int r12 = r7.f1639b
        L7e:
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r13 = r7.n(r13)
            boolean r13 = android.text.TextUtils.isEmpty(r13)
            if (r13 == 0) goto L389
            byte[] r13 = r7.f1638a
            int r14 = r7.f1639b
            C3.K r8 = r8.f3825a
            r8.L(r13, r14)
            r8.N(r12)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L9b:
            F4.b.c(r8)
            int r13 = r8.a()
            java.lang.String r14 = "{"
            r15 = 5
            if (r13 >= r15) goto Laa
        La7:
            r13 = 0
            goto L111
        Laa:
            java.nio.charset.Charset r13 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r13 = r8.y(r15, r13)
            java.lang.String r15 = "::cue"
            boolean r13 = r15.equals(r13)
            if (r13 != 0) goto Lb9
            goto La7
        Lb9:
            int r13 = r8.f1639b
            java.lang.String r15 = F4.b.b(r8, r11)
            if (r15 != 0) goto Lc2
            goto La7
        Lc2:
            boolean r16 = r14.equals(r15)
            if (r16 == 0) goto Lce
            r8.N(r13)
            java.lang.String r13 = ""
            goto L111
        Lce:
            java.lang.String r13 = "("
            boolean r13 = r13.equals(r15)
            if (r13 == 0) goto L103
            int r13 = r8.f1639b
            int r15 = r8.f1640c
            r16 = r3
        Ldc:
            if (r13 >= r15) goto Lf3
            if (r16 != 0) goto Lf3
            byte[] r9 = r8.f1638a
            int r16 = r13 + 1
            r9 = r9[r13]
            char r9 = (char) r9
            r13 = 41
            if (r9 != r13) goto Led
            r9 = r5
            goto Lee
        Led:
            r9 = r3
        Lee:
            r13 = r16
            r16 = r9
            goto Ldc
        Lf3:
            int r13 = r13 + r4
            int r9 = r8.f1639b
            int r13 = r13 - r9
            java.nio.charset.Charset r9 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r9 = r8.y(r13, r9)
            java.lang.String r9 = r9.trim()
            r13 = r9
            goto L104
        L103:
            r13 = 0
        L104:
            java.lang.String r9 = F4.b.b(r8, r11)
            java.lang.String r15 = ")"
            boolean r9 = r15.equals(r9)
            if (r9 != 0) goto L111
            goto La7
        L111:
            if (r13 == 0) goto L11d
            java.lang.String r9 = F4.b.b(r8, r11)
            boolean r9 = r14.equals(r9)
            if (r9 != 0) goto L121
        L11d:
            r3 = r2
            r0 = r5
            goto L37e
        L121:
            F4.c r9 = new F4.c
            r9.<init>()
            boolean r14 = r13.isEmpty()
            if (r14 == 0) goto L12d
            goto L192
        L12d:
            r14 = 91
            int r14 = r13.indexOf(r14)
            if (r14 == r4) goto L152
            java.util.regex.Pattern r15 = F4.b.f3823c
            java.lang.String r10 = r13.substring(r14)
            java.util.regex.Matcher r10 = r15.matcher(r10)
            boolean r15 = r10.matches()
            if (r15 == 0) goto L14e
            java.lang.String r10 = r10.group(r5)
            r10.getClass()
            r9.f3830d = r10
        L14e:
            java.lang.String r13 = r13.substring(r3, r14)
        L152:
            int r10 = C3.d0.f1720a
            java.lang.String r10 = "\\."
            java.lang.String[] r10 = r13.split(r10, r4)
            r13 = r10[r3]
            r14 = 35
            int r14 = r13.indexOf(r14)
            if (r14 == r4) goto L172
            java.lang.String r15 = r13.substring(r3, r14)
            r9.f3828b = r15
            int r14 = r14 + r5
            java.lang.String r13 = r13.substring(r14)
            r9.f3827a = r13
            goto L174
        L172:
            r9.f3828b = r13
        L174:
            int r13 = r10.length
            if (r13 <= r5) goto L192
            int r13 = r10.length
            int r14 = r10.length
            if (r13 > r14) goto L17d
            r14 = r5
            goto L17e
        L17d:
            r14 = r3
        L17e:
            F3.m.n(r14)
            java.lang.Object[] r10 = java.util.Arrays.copyOfRange(r10, r5, r13)
            java.lang.String[] r10 = (java.lang.String[]) r10
            java.util.HashSet r13 = new java.util.HashSet
            java.util.List r10 = java.util.Arrays.asList(r10)
            r13.<init>(r10)
            r9.f3829c = r13
        L192:
            r10 = r3
            r13 = 0
        L194:
            java.lang.String r14 = "}"
            if (r10 != 0) goto L36b
            int r10 = r8.f1639b
            java.lang.String r13 = F4.b.b(r8, r11)
            if (r13 == 0) goto L1a9
            boolean r15 = r14.equals(r13)
            if (r15 == 0) goto L1a7
            goto L1a9
        L1a7:
            r15 = r3
            goto L1aa
        L1a9:
            r15 = r5
        L1aa:
            if (r15 != 0) goto L360
            r8.N(r10)
            F4.b.c(r8)
            java.lang.String r10 = F4.b.a(r8, r11)
            boolean r16 = r10.isEmpty()
            if (r16 == 0) goto L1be
            goto L360
        L1be:
            java.lang.String r3 = ":"
            java.lang.String r4 = F4.b.b(r8, r11)
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L1cc
            goto L360
        L1cc:
            F4.b.c(r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 0
        L1d5:
            java.lang.String r2 = ";"
            if (r4 != 0) goto L1fc
            int r5 = r8.f1639b
            java.lang.String r0 = F4.b.b(r8, r11)
            if (r0 != 0) goto L1e3
            r0 = 0
            goto L200
        L1e3:
            boolean r17 = r14.equals(r0)
            if (r17 != 0) goto L1f7
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L1f0
            goto L1f7
        L1f0:
            r3.append(r0)
        L1f3:
            r0 = r18
            r5 = 1
            goto L1d5
        L1f7:
            r8.N(r5)
            r4 = 1
            goto L1f3
        L1fc:
            java.lang.String r0 = r3.toString()
        L200:
            if (r0 == 0) goto L208
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L20c
        L208:
            r0 = 1
        L209:
            r3 = 2
            goto L362
        L20c:
            int r3 = r8.f1639b
            java.lang.String r4 = F4.b.b(r8, r11)
            boolean r2 = r2.equals(r4)
            if (r2 == 0) goto L219
            goto L222
        L219:
            boolean r2 = r14.equals(r4)
            if (r2 == 0) goto L208
            r8.N(r3)
        L222:
            java.lang.String r2 = "color"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L235
            r2 = 1
            int r0 = C3.C0995m.a(r0, r2)
            r9.f3832f = r0
            r9.f3833g = r2
            goto L2d6
        L235:
            r2 = 1
            java.lang.String r3 = "background-color"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L248
            int r0 = C3.C0995m.a(r0, r2)
            r9.f3834h = r0
            r9.f3835i = r2
            goto L2d6
        L248:
            java.lang.String r3 = "ruby-position"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L26b
            java.lang.String r3 = "over"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L25c
            r9.f3841p = r2
            goto L2d6
        L25c:
            java.lang.String r2 = "under"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L208
            r0 = 2
            r9.f3841p = r0
            r3 = r0
            r0 = 1
            goto L362
        L26b:
            java.lang.String r2 = "text-combine-upright"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L28b
            java.lang.String r2 = "all"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L286
            java.lang.String r2 = "digits"
            boolean r0 = r0.startsWith(r2)
            if (r0 == 0) goto L284
            goto L286
        L284:
            r0 = 0
            goto L287
        L286:
            r0 = 1
        L287:
            r9.f3842q = r0
            goto L208
        L28b:
            java.lang.String r2 = "text-decoration"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L29f
            java.lang.String r2 = "underline"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L208
            r2 = 1
            r9.f3837k = r2
            goto L2d6
        L29f:
            java.lang.String r2 = "font-family"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L2af
            java.lang.String r0 = Fi.i.l(r0)
            r9.f3831e = r0
            goto L208
        L2af:
            java.lang.String r2 = "font-weight"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L2c3
            java.lang.String r2 = "bold"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L208
            r2 = 1
            r9.l = r2
            goto L2d6
        L2c3:
            r2 = 1
            java.lang.String r3 = "font-style"
            boolean r3 = r3.equals(r10)
            if (r3 == 0) goto L2d9
            java.lang.String r3 = "italic"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L2d6
            r9.f3838m = r2
        L2d6:
            r0 = r2
            goto L209
        L2d9:
            java.lang.String r2 = "font-size"
            boolean r2 = r2.equals(r10)
            if (r2 == 0) goto L208
            java.lang.String r2 = Fi.i.l(r0)
            java.util.regex.Pattern r3 = F4.b.f3824d
            java.util.regex.Matcher r2 = r3.matcher(r2)
            boolean r3 = r2.matches()
            if (r3 != 0) goto L309
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Invalid font-size: '"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = "'."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            C3.C1005x.g(r0)
            goto L208
        L309:
            r0 = 2
            java.lang.String r3 = r2.group(r0)
            r3.getClass()
            int r0 = r3.hashCode()
            switch(r0) {
                case 37: goto L330;
                case 3240: goto L325;
                case 3592: goto L31a;
                default: goto L318;
            }
        L318:
            r0 = -1
            goto L33a
        L31a:
            java.lang.String r0 = "px"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L323
            goto L318
        L323:
            r0 = 2
            goto L33a
        L325:
            java.lang.String r0 = "em"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L32e
            goto L318
        L32e:
            r0 = 1
            goto L33a
        L330:
            java.lang.String r0 = "%"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L339
            goto L318
        L339:
            r0 = 0
        L33a:
            switch(r0) {
                case 0: goto L34d;
                case 1: goto L348;
                case 2: goto L343;
                default: goto L33d;
            }
        L33d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L343:
            r0 = 1
            r9.f3839n = r0
            r3 = 2
            goto L352
        L348:
            r0 = 1
            r3 = 2
            r9.f3839n = r3
            goto L352
        L34d:
            r0 = 1
            r3 = 2
            r4 = 3
            r9.f3839n = r4
        L352:
            java.lang.String r2 = r2.group(r0)
            r2.getClass()
            float r2 = java.lang.Float.parseFloat(r2)
            r9.f3840o = r2
            goto L362
        L360:
            r3 = r2
            r0 = r5
        L362:
            r5 = r0
            r2 = r3
            r10 = r15
            r3 = 0
            r4 = -1
            r0 = r18
            goto L194
        L36b:
            r3 = r2
            r0 = r5
            boolean r2 = r14.equals(r13)
            if (r2 == 0) goto L376
            r12.add(r9)
        L376:
            r5 = r0
            r2 = r3
            r3 = 0
            r4 = -1
            r0 = r18
            goto L9b
        L37e:
            r1.addAll(r12)
        L381:
            r5 = r0
            r2 = r3
            r3 = 0
            r4 = -1
            r0 = r18
            goto L2e
        L389:
            r0 = r18
            goto L7e
        L38d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "A style block was found after the first cue."
            r0.<init>(r1)
            throw r0
        L395:
            r3 = r2
            r0 = r5
            r4 = 3
            if (r8 != r4) goto L381
            java.util.regex.Pattern r2 = F4.f.f3846a
            java.nio.charset.Charset r2 = java.nio.charset.StandardCharsets.UTF_8
            java.lang.String r4 = r7.n(r2)
            if (r4 != 0) goto L3a6
            r9 = 0
            goto L3d2
        L3a6:
            java.util.regex.Pattern r5 = F4.f.f3846a
            java.util.regex.Matcher r8 = r5.matcher(r4)
            boolean r9 = r8.matches()
            if (r9 == 0) goto L3b8
            r9 = 0
            F4.d r9 = F4.f.d(r9, r8, r7, r1)
            goto L3d2
        L3b8:
            r9 = 0
            java.lang.String r2 = r7.n(r2)
            if (r2 != 0) goto L3c0
            goto L3d2
        L3c0:
            java.util.regex.Matcher r2 = r5.matcher(r2)
            boolean r5 = r2.matches()
            if (r5 == 0) goto L3d2
            java.lang.String r4 = r4.trim()
            F4.d r9 = F4.f.d(r4, r2, r7, r1)
        L3d2:
            if (r9 == 0) goto L381
            r6.add(r9)
            goto L381
        L3d8:
            F4.j r0 = new F4.j
            r0.<init>(r6)
            r1 = r22
            r2 = r23
            p450w4.f.b(r0, r1, r2)
            return
        L3e5:
            r0 = move-exception
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            r1.<init>(r0)
            throw r1
    }
}
