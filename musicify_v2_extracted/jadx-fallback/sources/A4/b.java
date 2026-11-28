package A4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p450w4.n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final java.util.regex.Pattern f267g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A4.a f269b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f270c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.LinkedHashMap f271d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f272e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f273f;

    static {
            java.lang.String r0 = "(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            A4.b.f267g = r0
            return
    }

    public b(java.util.List<byte[]> r5) {
            r4 = this;
            r4.<init>()
            r0 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r4.f272e = r0
            r4.f273f = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r4.f270c = r0
            r0 = 0
            if (r5 == 0) goto L4d
            boolean r1 = r5.isEmpty()
            if (r1 != 0) goto L4d
            r1 = 1
            r4.f268a = r1
            java.lang.Object r0 = r5.get(r0)
            byte[] r0 = (byte[]) r0
            int r2 = C3.d0.f1720a
            java.lang.String r2 = new java.lang.String
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8
            r2.<init>(r0, r3)
            java.lang.String r0 = "Format:"
            boolean r0 = r2.startsWith(r0)
            F3.m.n(r0)
            A4.a r0 = A4.a.a(r2)
            r0.getClass()
            r4.f269b = r0
            C3.K r0 = new C3.K
            java.lang.Object r5 = r5.get(r1)
            byte[] r5 = (byte[]) r5
            r0.<init>(r5)
            r4.d(r0, r3)
            return
        L4d:
            r4.f268a = r0
            r5 = 0
            r4.f269b = r5
            return
    }

    public static int c(long r3, java.util.ArrayList r5, java.util.ArrayList r6) {
            int r0 = r5.size()
            int r0 = r0 + (-1)
        L6:
            if (r0 < 0) goto L2b
            java.lang.Object r1 = r5.get(r0)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L17
            return r0
        L17:
            java.lang.Object r1 = r5.get(r0)
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L28
            int r0 = r0 + 1
            goto L2c
        L28:
            int r0 = r0 + (-1)
            goto L6
        L2b:
            r0 = 0
        L2c:
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r5.add(r0, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            if (r0 != 0) goto L3b
            r3.<init>()
            goto L46
        L3b:
            int r4 = r0 + (-1)
            java.lang.Object r4 = r6.get(r4)
            java.util.Collection r4 = (java.util.Collection) r4
            r3.<init>(r4)
        L46:
            r6.add(r0, r3)
            return r0
    }

    public static long e(java.lang.String r6) {
            java.util.regex.Pattern r0 = A4.b.f267g
            java.lang.String r6 = r6.trim()
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r0 = r6.matches()
            if (r0 != 0) goto L16
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        L16:
            r0 = 1
            java.lang.String r0 = r6.group(r0)
            int r1 = C3.d0.f1720a
            long r0 = java.lang.Long.parseLong(r0)
            r2 = 3600000000(0xd693a400, double:1.778636325E-314)
            long r0 = r0 * r2
            r2 = 2
            java.lang.String r2 = r6.group(r2)
            long r2 = java.lang.Long.parseLong(r2)
            r4 = 60000000(0x3938700, double:2.96439388E-316)
            long r2 = r2 * r4
            long r2 = r2 + r0
            r0 = 3
            java.lang.String r0 = r6.group(r0)
            long r0 = java.lang.Long.parseLong(r0)
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r0 = r0 * r4
            long r0 = r0 + r2
            r2 = 4
            java.lang.String r6 = r6.group(r2)
            long r2 = java.lang.Long.parseLong(r6)
            r4 = 10000(0x2710, double:4.9407E-320)
            long r2 = r2 * r4
            long r2 = r2 + r0
            return r2
    }

    @Override // p450w4.n
    public final void b(byte[] r25, int r26, int r27, w4.n.b r28, C3.InterfaceC0997o<p450w4.c> r29) {
            r24 = this;
            r0 = r24
            r1 = r26
            r2 = r28
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r6 = r1 + r27
            C3.K r7 = r0.f270c
            r8 = r25
            r7.L(r8, r6)
            r7.N(r1)
            java.nio.charset.Charset r1 = r7.J()
            if (r1 == 0) goto L23
            goto L25
        L23:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
        L25:
            boolean r6 = r0.f268a
            if (r6 != 0) goto L2c
            r0.d(r7, r1)
        L2c:
            if (r6 == 0) goto L31
            A4.a r6 = r0.f269b
            goto L32
        L31:
            r6 = 0
        L32:
            java.lang.String r9 = r7.n(r1)
            if (r9 == 0) goto L2e5
            java.lang.String r14 = "Format:"
            boolean r14 = r9.startsWith(r14)
            if (r14 == 0) goto L45
            A4.a r6 = A4.a.a(r9)
            goto L32
        L45:
            java.lang.String r14 = "Dialogue:"
            boolean r15 = r9.startsWith(r14)
            if (r15 == 0) goto L58
            if (r6 != 0) goto L60
            java.lang.String r10 = "Skipping dialogue line before complete format: "
            java.lang.String r9 = r10.concat(r9)
            C3.C1005x.g(r9)
        L58:
            r18 = r1
            r20 = r6
            r21 = r7
            goto L2db
        L60:
            boolean r14 = r9.startsWith(r14)
            F3.m.n(r14)
            r14 = 9
            java.lang.String r14 = r9.substring(r14)
            java.lang.String r15 = ","
            r25 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = r6.f266f
            java.lang.String[] r13 = r14.split(r15, r12)
            int r14 = r13.length
            if (r14 == r12) goto L87
            java.lang.String r10 = "Skipping dialogue line with fewer columns than format: "
            java.lang.String r9 = r10.concat(r9)
            C3.C1005x.g(r9)
            goto L58
        L87:
            r12 = -1
            int r14 = r6.f261a
            if (r14 == r12) goto Laa
            r15 = r13[r14]     // Catch: java.lang.RuntimeException -> L97
            java.lang.String r15 = r15.trim()     // Catch: java.lang.RuntimeException -> L97
            int r14 = java.lang.Integer.parseInt(r15)     // Catch: java.lang.RuntimeException -> L97
            goto Lab
        L97:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r11 = "Fail to parse layer: "
            r15.<init>(r11)
            r11 = r13[r14]
            r15.append(r11)
            java.lang.String r11 = r15.toString()
            C3.C1005x.g(r11)
        Laa:
            r14 = 0
        Lab:
            int r11 = r6.f262b
            r11 = r13[r11]
            long r10 = e(r11)
            int r16 = (r10 > r25 ? 1 : (r10 == r25 ? 0 : -1))
            java.lang.String r15 = "Skipping invalid timing: "
            if (r16 != 0) goto Lc1
            java.lang.String r9 = r15.concat(r9)
            C3.C1005x.g(r9)
            goto L58
        Lc1:
            int r8 = r6.f263c
            r8 = r13[r8]
            r18 = r13
            long r12 = e(r8)
            int r8 = (r12 > r25 ? 1 : (r12 == r25 ? 0 : -1))
            if (r8 == 0) goto Ld3
            int r8 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r8 > 0) goto Ldb
        Ld3:
            r18 = r1
            r20 = r6
            r21 = r7
            goto L2d4
        Ldb:
            java.util.LinkedHashMap r8 = r0.f271d
            if (r8 == 0) goto Lf1
            int r9 = r6.f264d
            r15 = -1
            if (r9 == r15) goto Lf1
            r9 = r18[r9]
            java.lang.String r9 = r9.trim()
            java.lang.Object r8 = r8.get(r9)
            A4.c r8 = (A4.c) r8
            goto Lf2
        Lf1:
            r8 = 0
        Lf2:
            int r9 = r6.f265e
            r9 = r18[r9]
            java.util.regex.Pattern r15 = A4.c.b.f295a
            java.util.regex.Matcher r15 = r15.matcher(r9)
            r18 = r1
            r20 = r6
            r1 = -1
            r6 = 0
        L102:
            boolean r21 = r15.find()
            if (r21 == 0) goto L13e
            r21 = r7
            r7 = 1
            java.lang.String r3 = r15.group(r7)
            r7 = r15
            r3.getClass()
            android.graphics.PointF r17 = A4.c.b.a(r3)     // Catch: java.lang.RuntimeException -> L11b
            if (r17 == 0) goto L11b
            r6 = r17
        L11b:
            java.util.regex.Pattern r15 = A4.c.b.f298d     // Catch: java.lang.RuntimeException -> L13a
            java.util.regex.Matcher r3 = r15.matcher(r3)     // Catch: java.lang.RuntimeException -> L13a
            boolean r15 = r3.find()     // Catch: java.lang.RuntimeException -> L13a
            if (r15 == 0) goto L135
            r15 = 1
            java.lang.String r3 = r3.group(r15)     // Catch: java.lang.RuntimeException -> L13a
            r3.getClass()     // Catch: java.lang.RuntimeException -> L13a
            int r3 = A4.c.a(r3)     // Catch: java.lang.RuntimeException -> L13a
        L133:
            r15 = -1
            goto L137
        L135:
            r3 = -1
            goto L133
        L137:
            if (r3 == r15) goto L13a
            r1 = r3
        L13a:
            r15 = r7
            r7 = r21
            goto L102
        L13e:
            r21 = r7
            A4.c$b r3 = new A4.c$b
            java.util.regex.Pattern r3 = A4.c.b.f295a
            java.util.regex.Matcher r3 = r3.matcher(r9)
            java.lang.String r7 = ""
            java.lang.String r3 = r3.replaceAll(r7)
            java.lang.String r7 = "\\N"
            java.lang.String r9 = "\n"
            java.lang.String r3 = r3.replace(r7, r9)
            java.lang.String r7 = "\\n"
            java.lang.String r3 = r3.replace(r7, r9)
            java.lang.String r7 = "\\h"
            java.lang.String r9 = " "
            java.lang.String r3 = r3.replace(r7, r9)
            float r7 = r0.f272e
            float r9 = r0.f273f
            android.text.SpannableString r15 = new android.text.SpannableString
            r15.<init>(r3)
            B3.a$a r3 = new B3.a$a
            r3.<init>()
            r3.f851a = r15
            r0 = 0
            r3.f852b = r0
            r3.f867r = r14
            if (r8 == 0) goto L229
            r25 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            java.lang.Integer r0 = r8.f276c
            if (r0 == 0) goto L19a
            android.text.style.ForegroundColorSpan r14 = new android.text.style.ForegroundColorSpan
            int r0 = r0.intValue()
            r14.<init>(r0)
            int r0 = r15.length()
            r22 = r7
            r23 = r9
            r7 = 0
            r9 = 33
            r15.setSpan(r14, r7, r0, r9)
            goto L19e
        L19a:
            r22 = r7
            r23 = r9
        L19e:
            int r0 = r8.f283j
            r7 = 3
            if (r0 != r7) goto L1ba
            java.lang.Integer r0 = r8.f277d
            if (r0 == 0) goto L1ba
            android.text.style.BackgroundColorSpan r9 = new android.text.style.BackgroundColorSpan
            int r0 = r0.intValue()
            r9.<init>(r0)
            int r0 = r15.length()
            r7 = 33
            r14 = 0
            r15.setSpan(r9, r14, r0, r7)
        L1ba:
            float r0 = r8.f278e
            int r7 = (r0 > r25 ? 1 : (r0 == r25 ? 0 : -1))
            if (r7 == 0) goto L1cb
            int r7 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r7 == 0) goto L1cb
            float r0 = r0 / r23
            r3.f861k = r0
            r7 = 1
            r3.f860j = r7
        L1cb:
            r0 = r15
            boolean r7 = r8.f280g
            boolean r9 = r8.f279f
            if (r9 == 0) goto L1e5
            if (r7 == 0) goto L1e5
            android.text.style.StyleSpan r7 = new android.text.style.StyleSpan
            r9 = 3
            r7.<init>(r9)
            int r9 = r0.length()
            r14 = 0
            r15 = 33
            r0.setSpan(r7, r14, r9, r15)
            goto L207
        L1e5:
            r14 = 0
            r15 = 33
            if (r9 == 0) goto L1f8
            android.text.style.StyleSpan r7 = new android.text.style.StyleSpan
            r9 = 1
            r7.<init>(r9)
            int r9 = r0.length()
            r0.setSpan(r7, r14, r9, r15)
            goto L207
        L1f8:
            if (r7 == 0) goto L207
            android.text.style.StyleSpan r7 = new android.text.style.StyleSpan
            r9 = 2
            r7.<init>(r9)
            int r9 = r0.length()
            r0.setSpan(r7, r14, r9, r15)
        L207:
            boolean r7 = r8.f281h
            if (r7 == 0) goto L217
            android.text.style.UnderlineSpan r7 = new android.text.style.UnderlineSpan
            r7.<init>()
            int r9 = r0.length()
            r0.setSpan(r7, r14, r9, r15)
        L217:
            boolean r7 = r8.f282i
            if (r7 == 0) goto L227
            android.text.style.StrikethroughSpan r7 = new android.text.style.StrikethroughSpan
            r7.<init>()
            int r9 = r0.length()
            r0.setSpan(r7, r14, r9, r15)
        L227:
            r15 = -1
            goto L231
        L229:
            r22 = r7
            r23 = r9
            r25 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            goto L227
        L231:
            if (r1 == r15) goto L235
            r15 = r1
            goto L23a
        L235:
            if (r8 == 0) goto L23a
            int r0 = r8.f275b
            r15 = r0
        L23a:
            java.lang.String r0 = "Unknown alignment: "
            switch(r15) {
                case -1: goto L242;
                case 0: goto L23f;
                case 1: goto L24a;
                case 2: goto L247;
                case 3: goto L244;
                case 4: goto L24a;
                case 5: goto L247;
                case 6: goto L244;
                case 7: goto L24a;
                case 8: goto L247;
                case 9: goto L244;
                default: goto L23f;
            }
        L23f:
            A3.f.f(r15, r0)
        L242:
            r1 = 0
            goto L24c
        L244:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L24c
        L247:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L24c
        L24a:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
        L24c:
            r3.f853c = r1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            switch(r15) {
                case -1: goto L256;
                case 0: goto L253;
                case 1: goto L25c;
                case 2: goto L25a;
                case 3: goto L258;
                case 4: goto L25c;
                case 5: goto L25a;
                case 6: goto L258;
                case 7: goto L25c;
                case 8: goto L25a;
                case 9: goto L258;
                default: goto L253;
            }
        L253:
            A3.f.f(r15, r0)
        L256:
            r7 = r1
            goto L25d
        L258:
            r7 = 2
            goto L25d
        L25a:
            r7 = 1
            goto L25d
        L25c:
            r7 = 0
        L25d:
            r3.f859i = r7
            switch(r15) {
                case -1: goto L265;
                case 0: goto L262;
                case 1: goto L26b;
                case 2: goto L26b;
                case 3: goto L26b;
                case 4: goto L269;
                case 5: goto L269;
                case 6: goto L269;
                case 7: goto L267;
                case 8: goto L267;
                case 9: goto L267;
                default: goto L262;
            }
        L262:
            A3.f.f(r15, r0)
        L265:
            r15 = r1
            goto L26c
        L267:
            r15 = 0
            goto L26c
        L269:
            r15 = 1
            goto L26c
        L26b:
            r15 = 2
        L26c:
            r3.f857g = r15
            if (r6 == 0) goto L288
            int r0 = (r23 > r25 ? 1 : (r23 == r25 ? 0 : -1))
            if (r0 == 0) goto L288
            int r0 = (r22 > r25 ? 1 : (r22 == r25 ? 0 : -1))
            if (r0 == 0) goto L288
            float r0 = r6.x
            float r0 = r0 / r22
            r3.f858h = r0
            float r0 = r6.y
            float r0 = r0 / r23
            r3.f855e = r0
            r14 = 0
            r3.f856f = r14
            goto L2ba
        L288:
            int r0 = r3.f859i
            r1 = 1028443341(0x3d4ccccd, float:0.05)
            r6 = 1056964608(0x3f000000, float:0.5)
            r7 = 1064514355(0x3f733333, float:0.95)
            if (r0 == 0) goto L2a2
            r9 = 1
            if (r0 == r9) goto L29f
            r8 = 2
            if (r0 == r8) goto L29d
            r0 = r25
            goto L2a5
        L29d:
            r0 = r7
            goto L2a5
        L29f:
            r8 = 2
            r0 = r6
            goto L2a5
        L2a2:
            r8 = 2
            r9 = 1
            r0 = r1
        L2a5:
            r3.f858h = r0
            if (r15 == 0) goto L2b4
            if (r15 == r9) goto L2b2
            if (r15 == r8) goto L2b0
            r14 = r25
            goto L2b5
        L2b0:
            r14 = r7
            goto L2b5
        L2b2:
            r14 = r6
            goto L2b5
        L2b4:
            r14 = r1
        L2b5:
            r3.f855e = r14
            r14 = 0
            r3.f856f = r14
        L2ba:
            B3.a r0 = r3.a()
            int r1 = c(r10, r5, r4)
            int r3 = c(r12, r5, r4)
        L2c6:
            if (r1 >= r3) goto L2db
            java.lang.Object r6 = r4.get(r1)
            java.util.List r6 = (java.util.List) r6
            r6.add(r0)
            int r1 = r1 + 1
            goto L2c6
        L2d4:
            java.lang.String r0 = r15.concat(r9)
            C3.C1005x.g(r0)
        L2db:
            r0 = r24
            r1 = r18
            r6 = r20
            r7 = r21
            goto L32
        L2e5:
            r25 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r14 = 0
            long r0 = r2.f80235a
            int r3 = (r0 > r25 ? 1 : (r0 == r25 ? 0 : -1))
            if (r3 == 0) goto L2fb
            boolean r2 = r2.f80236b
            if (r2 == 0) goto L2fb
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            goto L2fc
        L2fb:
            r8 = 0
        L2fc:
            r11 = r14
        L2fd:
            int r2 = r4.size()
            if (r11 >= r2) goto L35d
            java.lang.Object r2 = r4.get(r11)
            r17 = r2
            java.util.List r17 = (java.util.List) r17
            boolean r2 = r17.isEmpty()
            if (r2 == 0) goto L317
            if (r11 == 0) goto L317
            r3 = r29
            r15 = 1
            goto L354
        L317:
            int r2 = r4.size()
            r15 = 1
            int r2 = r2 - r15
            if (r11 == r2) goto L357
            java.lang.Object r2 = r5.get(r11)
            java.lang.Long r2 = (java.lang.Long) r2
            long r18 = r2.longValue()
            int r2 = r11 + 1
            java.lang.Object r2 = r5.get(r2)
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            w4.c r16 = new w4.c
            long r20 = r2 - r18
            r16.<init>(r17, r18, r20)
            r6 = r16
            int r7 = (r0 > r25 ? 1 : (r0 == r25 ? 0 : -1))
            if (r7 == 0) goto L346
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 < 0) goto L349
        L346:
            r3 = r29
            goto L351
        L349:
            if (r8 == 0) goto L34e
            r8.add(r6)
        L34e:
            r3 = r29
            goto L354
        L351:
            r3.accept(r6)
        L354:
            int r11 = r11 + 1
            goto L2fd
        L357:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L35d:
            r3 = r29
            if (r8 == 0) goto L375
            java.util.Iterator r0 = r8.iterator()
        L365:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L375
            java.lang.Object r1 = r0.next()
            w4.c r1 = (p450w4.c) r1
            r3.accept(r1)
            goto L365
        L375:
            return
    }

    public final void d(C3.K r31, java.nio.charset.Charset r32) {
            r30 = this;
            r1 = r30
            r2 = 6
            r3 = 3
            r4 = 7
            r5 = -1
            r6 = 2
            r7 = 0
            r8 = 8
            r9 = 1
        Lb:
            java.lang.String r0 = r31.n(r32)
            if (r0 == 0) goto L316
            java.lang.String r10 = "[Script Info]"
            boolean r10 = r10.equalsIgnoreCase(r0)
            r11 = 1114112(0x110000, float:1.561203E-39)
            r12 = 91
            if (r10 == 0) goto L7b
        L1d:
            java.lang.String r0 = r31.n(r32)
            if (r0 == 0) goto Lb
            int r10 = r31.a()
            if (r10 == 0) goto L39
            int r10 = r31.h(r32)
            if (r10 == 0) goto L36
            int r10 = r10 >>> r8
            long r13 = (long) r10
            int r10 = Yf.b.i1(r13)
            goto L37
        L36:
            r10 = r11
        L37:
            if (r10 == r12) goto Lb
        L39:
            java.lang.String r10 = ":"
            java.lang.String[] r0 = r0.split(r10)
            int r10 = r0.length
            if (r10 == r6) goto L43
            goto L1d
        L43:
            r10 = r0[r7]
            java.lang.String r10 = r10.trim()
            java.lang.String r10 = Fi.i.l(r10)
            r10.getClass()
            java.lang.String r13 = "playresx"
            boolean r13 = r10.equals(r13)
            if (r13 != 0) goto L6e
            java.lang.String r13 = "playresy"
            boolean r10 = r10.equals(r13)
            if (r10 != 0) goto L61
            goto L1d
        L61:
            r0 = r0[r9]     // Catch: java.lang.NumberFormatException -> L1d
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L1d
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L1d
            r1.f273f = r0     // Catch: java.lang.NumberFormatException -> L1d
            goto L1d
        L6e:
            r0 = r0[r9]     // Catch: java.lang.NumberFormatException -> L1d
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L1d
            float r0 = java.lang.Float.parseFloat(r0)     // Catch: java.lang.NumberFormatException -> L1d
            r1.f272e = r0     // Catch: java.lang.NumberFormatException -> L1d
            goto L1d
        L7b:
            java.lang.String r10 = "[V4+ Styles]"
            boolean r10 = r10.equalsIgnoreCase(r0)
            if (r10 == 0) goto L300
            java.util.LinkedHashMap r10 = new java.util.LinkedHashMap
            r10.<init>()
            r13 = 0
            r14 = r13
        L8a:
            java.lang.String r15 = r31.n(r32)
            if (r15 == 0) goto L2f6
            int r0 = r31.a()
            if (r0 == 0) goto La6
            int r0 = r31.h(r32)
            if (r0 == 0) goto La3
            int r0 = r0 >>> r8
            long r6 = (long) r0
            int r0 = Yf.b.i1(r6)
            goto La4
        La3:
            r0 = r11
        La4:
            if (r0 == r12) goto L2f6
        La6:
            java.lang.String r0 = "Format:"
            boolean r0 = r15.startsWith(r0)
            java.lang.String r6 = ","
            if (r0 == 0) goto L18d
            java.lang.String r0 = r15.substring(r4)
            java.lang.String[] r0 = android.text.TextUtils.split(r0, r6)
            r7 = r5
            r18 = r7
            r19 = r18
            r20 = r19
            r21 = r20
            r22 = r21
            r23 = r22
            r24 = r23
            r25 = r24
            r26 = r25
            r6 = 0
        Lcc:
            int r14 = r0.length
            if (r6 >= r14) goto L179
            r14 = r0[r6]
            java.lang.String r14 = r14.trim()
            java.lang.String r14 = Fi.i.l(r14)
            r14.getClass()
            int r15 = r14.hashCode()
            switch(r15) {
                case -1178781136: goto L14c;
                case -1026963764: goto L141;
                case -192095652: goto L136;
                case -70925746: goto L12b;
                case 3029637: goto L120;
                case 3373707: goto L115;
                case 366554320: goto L10a;
                case 767321349: goto Lff;
                case 1767875043: goto Lf3;
                case 1988365454: goto Le6;
                default: goto Le3;
            }
        Le3:
            r14 = r5
            goto L156
        Le6:
            java.lang.String r15 = "outlinecolour"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto Lef
            goto Le3
        Lef:
            r14 = 9
            goto L156
        Lf3:
            java.lang.String r15 = "alignment"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto Lfc
            goto Le3
        Lfc:
            r14 = r8
            goto L156
        Lff:
            java.lang.String r15 = "borderstyle"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L108
            goto Le3
        L108:
            r14 = r4
            goto L156
        L10a:
            java.lang.String r15 = "fontsize"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L113
            goto Le3
        L113:
            r14 = r2
            goto L156
        L115:
            java.lang.String r15 = "name"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L11e
            goto Le3
        L11e:
            r14 = 5
            goto L156
        L120:
            java.lang.String r15 = "bold"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L129
            goto Le3
        L129:
            r14 = 4
            goto L156
        L12b:
            java.lang.String r15 = "primarycolour"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L134
            goto Le3
        L134:
            r14 = r3
            goto L156
        L136:
            java.lang.String r15 = "strikeout"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L13f
            goto Le3
        L13f:
            r14 = 2
            goto L156
        L141:
            java.lang.String r15 = "underline"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L14a
            goto Le3
        L14a:
            r14 = r9
            goto L156
        L14c:
            java.lang.String r15 = "italic"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L155
            goto Le3
        L155:
            r14 = 0
        L156:
            switch(r14) {
                case 0: goto L174;
                case 1: goto L171;
                case 2: goto L16e;
                case 3: goto L16b;
                case 4: goto L168;
                case 5: goto L166;
                case 6: goto L163;
                case 7: goto L160;
                case 8: goto L15d;
                case 9: goto L15a;
                default: goto L159;
            }
        L159:
            goto L176
        L15a:
            r20 = r6
            goto L176
        L15d:
            r18 = r6
            goto L176
        L160:
            r26 = r6
            goto L176
        L163:
            r21 = r6
            goto L176
        L166:
            r7 = r6
            goto L176
        L168:
            r22 = r6
            goto L176
        L16b:
            r19 = r6
            goto L176
        L16e:
            r25 = r6
            goto L176
        L171:
            r24 = r6
            goto L176
        L174:
            r23 = r6
        L176:
            int r6 = r6 + r9
            goto Lcc
        L179:
            if (r7 == r5) goto L188
            A4.c$a r16 = new A4.c$a
            int r0 = r0.length
            r27 = r0
            r17 = r7
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r14 = r16
            goto L189
        L188:
            r14 = r13
        L189:
            r6 = 2
            r7 = 0
            goto L8a
        L18d:
            java.lang.String r0 = "Style:"
            boolean r7 = r15.startsWith(r0)
            if (r7 == 0) goto L2ee
            if (r14 != 0) goto L1a2
            java.lang.String r0 = "Skipping 'Style:' line before 'Format:' line: "
            java.lang.String r0 = r0.concat(r15)
            C3.C1005x.g(r0)
            goto L2ee
        L1a2:
            boolean r0 = r15.startsWith(r0)
            F3.m.n(r0)
            java.lang.String r0 = r15.substring(r2)
            java.lang.String[] r6 = android.text.TextUtils.split(r0, r6)
            int r0 = r6.length
            int r7 = r14.f294k
            java.lang.String r2 = "'"
            if (r0 == r7) goto L1d7
            int r0 = r6.length
            int r6 = C3.d0.f1720a
            java.util.Locale r6 = java.util.Locale.US
            java.lang.String r6 = "Skipping malformed 'Style:' line (expected "
            java.lang.String r4 = " values, found "
            java.lang.String r8 = "): '"
            java.lang.StringBuilder r0 = A.e.d(r6, r7, r4, r0, r8)
            r0.append(r15)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            C3.C1005x.g(r0)
        L1d4:
            r0 = r13
            goto L2e7
        L1d7:
            A4.c r19 = new A4.c     // Catch: java.lang.RuntimeException -> L1f2
            int r0 = r14.f284a     // Catch: java.lang.RuntimeException -> L1f2
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r20 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            int r0 = r14.f285b     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L1f5
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            int r0 = A4.c.a(r0)     // Catch: java.lang.RuntimeException -> L1f2
            r21 = r0
            goto L1f7
        L1f2:
            r0 = move-exception
            goto L2d1
        L1f5:
            r21 = r5
        L1f7:
            int r0 = r14.f286c     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L208
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.Integer r0 = A4.c.c(r0)     // Catch: java.lang.RuntimeException -> L1f2
            r22 = r0
            goto L20a
        L208:
            r22 = r13
        L20a:
            int r0 = r14.f287d     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L21b
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.Integer r0 = A4.c.c(r0)     // Catch: java.lang.RuntimeException -> L1f2
            r23 = r0
            goto L21d
        L21b:
            r23 = r13
        L21d:
            int r0 = r14.f288e     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L247
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r7 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            float r4 = java.lang.Float.parseFloat(r7)     // Catch: java.lang.RuntimeException -> L1f2 java.lang.NumberFormatException -> L22c
            goto L244
        L22c:
            r0 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r4 = "Failed to parse font size: '"
            r8.<init>(r4)     // Catch: java.lang.RuntimeException -> L1f2
            r8.append(r7)     // Catch: java.lang.RuntimeException -> L1f2
            r8.append(r2)     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r4 = r8.toString()     // Catch: java.lang.RuntimeException -> L1f2
            C3.C1005x.h(r4, r0)     // Catch: java.lang.RuntimeException -> L1f2
            r4 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L244:
            r24 = r4
            goto L24a
        L247:
            r24 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L24a:
            int r0 = r14.f289f     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L25d
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            boolean r0 = A4.c.b(r0)     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == 0) goto L25d
            r25 = r9
            goto L25f
        L25d:
            r25 = 0
        L25f:
            int r0 = r14.f290g     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L272
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            boolean r0 = A4.c.b(r0)     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == 0) goto L272
            r26 = r9
            goto L274
        L272:
            r26 = 0
        L274:
            int r0 = r14.f291h     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L287
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            boolean r0 = A4.c.b(r0)     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == 0) goto L287
            r27 = r9
            goto L289
        L287:
            r27 = 0
        L289:
            int r0 = r14.f292i     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L29c
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            boolean r0 = A4.c.b(r0)     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == 0) goto L29c
            r28 = r9
            goto L29e
        L29c:
            r28 = 0
        L29e:
            int r0 = r14.f293j     // Catch: java.lang.RuntimeException -> L1f2
            if (r0 == r5) goto L2c9
            r0 = r6[r0]     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r4 = r0.trim()     // Catch: java.lang.RuntimeException -> L1f2 java.lang.NumberFormatException -> L2b4
            int r4 = java.lang.Integer.parseInt(r4)     // Catch: java.lang.RuntimeException -> L1f2 java.lang.NumberFormatException -> L2b4
            if (r4 == r9) goto L2c6
            if (r4 == r3) goto L2c6
        L2b4:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r6 = "Ignoring unknown BorderStyle: "
            r4.<init>(r6)     // Catch: java.lang.RuntimeException -> L1f2
            r4.append(r0)     // Catch: java.lang.RuntimeException -> L1f2
            java.lang.String r0 = r4.toString()     // Catch: java.lang.RuntimeException -> L1f2
            C3.C1005x.g(r0)     // Catch: java.lang.RuntimeException -> L1f2
            r4 = r5
        L2c6:
            r29 = r4
            goto L2cb
        L2c9:
            r29 = r5
        L2cb:
            r19.<init>(r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)     // Catch: java.lang.RuntimeException -> L1f2
            r0 = r19
            goto L2e7
        L2d1:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "Skipping malformed 'Style:' line: '"
            r4.<init>(r6)
            r4.append(r15)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            C3.C1005x.h(r2, r0)
            goto L1d4
        L2e7:
            if (r0 == 0) goto L2ee
            java.lang.String r2 = r0.f274a
            r10.put(r2, r0)
        L2ee:
            r2 = 6
            r4 = 7
            r6 = 2
            r7 = 0
            r8 = 8
            goto L8a
        L2f6:
            r1.f271d = r10
        L2f8:
            r2 = 6
            r4 = 7
            r6 = 2
            r7 = 0
            r8 = 8
            goto Lb
        L300:
            java.lang.String r2 = "[V4 Styles]"
            boolean r2 = r2.equalsIgnoreCase(r0)
            if (r2 == 0) goto L30e
            java.lang.String r0 = "[V4 Styles] are not supported"
            C3.C1005x.f(r0)
            goto L2f8
        L30e:
            java.lang.String r2 = "[Events]"
            boolean r0 = r2.equalsIgnoreCase(r0)
            if (r0 == 0) goto L2f8
        L316:
            return
    }
}
