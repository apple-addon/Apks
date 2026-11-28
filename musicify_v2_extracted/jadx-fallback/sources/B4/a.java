package B4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p450w4.n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.util.regex.Pattern f891d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.regex.Pattern f892e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.StringBuilder f893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<java.lang.String> f894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f895c;

    static {
            java.lang.String r0 = "\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            B4.a.f891d = r0
            java.lang.String r0 = "\\{\\\\.*?\\}"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            B4.a.f892e = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1.f893a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f894b = r0
            C3.K r0 = new C3.K
            r0.<init>()
            r1.f895c = r0
            return
    }

    public static B3.a c(android.text.Spanned r17, java.lang.String r18) {
            r0 = r18
            B3.a$a r1 = new B3.a$a
            r1.<init>()
            r2 = r17
            r1.f851a = r2
            r2 = 0
            r1.f852b = r2
            if (r0 != 0) goto L15
            B3.a r0 = r1.a()
            return r0
        L15:
            int r2 = r0.hashCode()
            r3 = 2
            r4 = 1
            java.lang.String r5 = "{\\an1}"
            java.lang.String r7 = "{\\an2}"
            java.lang.String r8 = "{\\an3}"
            java.lang.String r9 = "{\\an4}"
            java.lang.String r11 = "{\\an5}"
            java.lang.String r12 = "{\\an6}"
            java.lang.String r13 = "{\\an7}"
            java.lang.String r15 = "{\\an8}"
            java.lang.String r6 = "{\\an9}"
            r16 = -1
            r10 = 3
            r14 = 0
            switch(r2) {
                case -685620710: goto L76;
                case -685620679: goto L6e;
                case -685620648: goto L66;
                case -685620617: goto L5e;
                case -685620586: goto L56;
                case -685620555: goto L4e;
                case -685620524: goto L46;
                case -685620493: goto L3d;
                case -685620462: goto L35;
                default: goto L34;
            }
        L34:
            goto L7e
        L35:
            boolean r2 = r0.equals(r6)
            if (r2 == 0) goto L7e
            r2 = 5
            goto L80
        L3d:
            boolean r2 = r0.equals(r15)
            if (r2 == 0) goto L7e
            r2 = 8
            goto L80
        L46:
            boolean r2 = r0.equals(r13)
            if (r2 == 0) goto L7e
            r2 = r3
            goto L80
        L4e:
            boolean r2 = r0.equals(r12)
            if (r2 == 0) goto L7e
            r2 = 4
            goto L80
        L56:
            boolean r2 = r0.equals(r11)
            if (r2 == 0) goto L7e
            r2 = 7
            goto L80
        L5e:
            boolean r2 = r0.equals(r9)
            if (r2 == 0) goto L7e
            r2 = r4
            goto L80
        L66:
            boolean r2 = r0.equals(r8)
            if (r2 == 0) goto L7e
            r2 = r10
            goto L80
        L6e:
            boolean r2 = r0.equals(r7)
            if (r2 == 0) goto L7e
            r2 = 6
            goto L80
        L76:
            boolean r2 = r0.equals(r5)
            if (r2 == 0) goto L7e
            r2 = r14
            goto L80
        L7e:
            r2 = r16
        L80:
            if (r2 == 0) goto L94
            if (r2 == r4) goto L94
            if (r2 == r3) goto L94
            if (r2 == r10) goto L91
            r10 = 4
            if (r2 == r10) goto L91
            r10 = 5
            if (r2 == r10) goto L91
            r1.f859i = r4
            goto L96
        L91:
            r1.f859i = r3
            goto L96
        L94:
            r1.f859i = r14
        L96:
            int r2 = r0.hashCode()
            switch(r2) {
                case -685620710: goto Ldf;
                case -685620679: goto Ld7;
                case -685620648: goto Lcf;
                case -685620617: goto Lc7;
                case -685620586: goto Lbf;
                case -685620555: goto Lb6;
                case -685620524: goto Lae;
                case -685620493: goto La6;
                case -685620462: goto L9e;
                default: goto L9d;
            }
        L9d:
            goto Le7
        L9e:
            boolean r0 = r0.equals(r6)
            if (r0 == 0) goto Le7
            r6 = 5
            goto Le9
        La6:
            boolean r0 = r0.equals(r15)
            if (r0 == 0) goto Le7
            r6 = 4
            goto Le9
        Lae:
            boolean r0 = r0.equals(r13)
            if (r0 == 0) goto Le7
            r6 = 3
            goto Le9
        Lb6:
            boolean r0 = r0.equals(r12)
            if (r0 == 0) goto Le7
            r6 = 8
            goto Le9
        Lbf:
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto Le7
            r6 = 7
            goto Le9
        Lc7:
            boolean r0 = r0.equals(r9)
            if (r0 == 0) goto Le7
            r6 = 6
            goto Le9
        Lcf:
            boolean r0 = r0.equals(r8)
            if (r0 == 0) goto Le7
            r6 = r3
            goto Le9
        Ld7:
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Le7
            r6 = r4
            goto Le9
        Ldf:
            boolean r0 = r0.equals(r5)
            if (r0 == 0) goto Le7
            r6 = r14
            goto Le9
        Le7:
            r6 = r16
        Le9:
            if (r6 == 0) goto Lfe
            if (r6 == r4) goto Lfe
            if (r6 == r3) goto Lfe
            r0 = 3
            if (r6 == r0) goto Lfb
            r10 = 4
            if (r6 == r10) goto Lfb
            r10 = 5
            if (r6 == r10) goto Lfb
            r1.f857g = r4
            goto L100
        Lfb:
            r1.f857g = r14
            goto L100
        Lfe:
            r1.f857g = r3
        L100:
            int r0 = r1.f859i
            r2 = 1034147594(0x3da3d70a, float:0.08)
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 1064011039(0x3f6b851f, float:0.92)
            if (r0 == 0) goto L11a
            if (r0 == r4) goto L118
            if (r0 != r3) goto L112
            r0 = r6
            goto L11b
        L112:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L118:
            r0 = r5
            goto L11b
        L11a:
            r0 = r2
        L11b:
            r1.f858h = r0
            int r0 = r1.f857g
            if (r0 == 0) goto L12e
            if (r0 == r4) goto L12d
            if (r0 != r3) goto L127
            r2 = r6
            goto L12e
        L127:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L12d:
            r2 = r5
        L12e:
            r1.f855e = r2
            r1.f856f = r14
            B3.a r0 = r1.a()
            return r0
    }

    public static long d(java.util.regex.Matcher r6, int r7) {
            int r0 = r7 + 1
            java.lang.String r0 = r6.group(r0)
            if (r0 == 0) goto L11
            long r0 = java.lang.Long.parseLong(r0)
            r2 = 3600000(0x36ee80, double:1.7786363E-317)
            long r0 = r0 * r2
            goto L13
        L11:
            r0 = 0
        L13:
            int r2 = r7 + 2
            java.lang.String r2 = r6.group(r2)
            r2.getClass()
            long r2 = java.lang.Long.parseLong(r2)
            r4 = 60000(0xea60, double:2.9644E-319)
            long r2 = r2 * r4
            long r2 = r2 + r0
            int r0 = r7 + 3
            java.lang.String r0 = r6.group(r0)
            r0.getClass()
            long r0 = java.lang.Long.parseLong(r0)
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            long r0 = r0 + r2
            int r7 = r7 + 4
            java.lang.String r6 = r6.group(r7)
            if (r6 == 0) goto L43
            long r6 = java.lang.Long.parseLong(r6)
            long r0 = r0 + r6
        L43:
            long r0 = r0 * r4
            return r0
    }

    @Override // p450w4.n
    public final void b(byte[] r21, int r22, int r23, w4.n.b r24, C3.InterfaceC0997o<p450w4.c> r25) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r24
            r3 = r25
            int r4 = r1 + r23
            C3.K r5 = r0.f895c
            r6 = r21
            r5.L(r6, r4)
            r5.N(r1)
            java.nio.charset.Charset r1 = r5.J()
            if (r1 == 0) goto L1b
            goto L1d
        L1b:
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
        L1d:
            long r6 = r2.f80235a
            r8 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 == 0) goto L32
            boolean r2 = r2.f80236b
            if (r2 == 0) goto L32
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            goto L33
        L32:
            r2 = 0
        L33:
            java.lang.String r4 = r5.n(r1)
            if (r4 == 0) goto L151
            boolean r11 = r4.isEmpty()
            if (r11 == 0) goto L40
            goto L33
        L40:
            java.lang.Integer.parseInt(r4)     // Catch: java.lang.NumberFormatException -> L143
            java.lang.String r4 = r5.n(r1)
            if (r4 != 0) goto L50
            java.lang.String r0 = "Unexpected end"
            C3.C1005x.g(r0)
            goto L151
        L50:
            java.util.regex.Pattern r11 = B4.a.f891d
            java.util.regex.Matcher r11 = r11.matcher(r4)
            boolean r12 = r11.matches()
            if (r12 == 0) goto L132
            r4 = 1
            long r14 = d(r11, r4)
            r4 = 6
            long r11 = d(r11, r4)
            java.lang.StringBuilder r4 = r0.f893a
            r13 = 0
            r4.setLength(r13)
            r21 = r8
            java.util.ArrayList<java.lang.String> r8 = r0.f894b
            r8.clear()
            java.lang.String r9 = r5.n(r1)
        L77:
            boolean r16 = android.text.TextUtils.isEmpty(r9)
            if (r16 != 0) goto Ld4
            int r16 = r4.length()
            if (r16 <= 0) goto L88
            java.lang.String r10 = "<br>"
            r4.append(r10)
        L88:
            java.lang.String r9 = r9.trim()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r9)
            java.util.regex.Pattern r13 = B4.a.f892e
            java.util.regex.Matcher r9 = r13.matcher(r9)
            r13 = 0
        L98:
            boolean r16 = r9.find()
            if (r16 == 0) goto Lc1
            java.lang.String r0 = r9.group()
            r8.add(r0)
            int r16 = r9.start()
            r17 = r0
            int r0 = r16 - r13
            int r16 = r17.length()
            r18 = r6
            int r6 = r0 + r16
            java.lang.String r7 = ""
            r10.replace(r0, r6, r7)
            int r13 = r13 + r16
            r0 = r20
            r6 = r18
            goto L98
        Lc1:
            r18 = r6
            java.lang.String r0 = r10.toString()
            r4.append(r0)
            java.lang.String r9 = r5.n(r1)
            r0 = r20
            r6 = r18
            r13 = 0
            goto L77
        Ld4:
            r18 = r6
            java.lang.String r0 = r4.toString()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            r13 = 0
        Ldf:
            int r4 = r8.size()
            if (r13 >= r4) goto Lf7
            java.lang.Object r4 = r8.get(r13)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r6 = "\\{\\\\an[1-9]\\}"
            boolean r6 = r4.matches(r6)
            if (r6 == 0) goto Lf4
            goto Lf8
        Lf4:
            int r13 = r13 + 1
            goto Ldf
        Lf7:
            r4 = 0
        Lf8:
            int r6 = (r18 > r21 ? 1 : (r18 == r21 ? 0 : -1))
            if (r6 == 0) goto L100
            int r6 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r6 < 0) goto L102
        L100:
            r6 = r11
            goto L118
        L102:
            if (r2 == 0) goto L12a
            r6 = r11
            w4.c r12 = new w4.c
            B3.a r0 = c(r0, r4)
            Uf.l0 r13 = Uf.E.E(r0)
            long r16 = r6 - r14
            r12.<init>(r13, r14, r16)
            r2.add(r12)
            goto L12a
        L118:
            w4.c r12 = new w4.c
            B3.a r0 = c(r0, r4)
            Uf.l0 r13 = Uf.E.E(r0)
            long r16 = r6 - r14
            r12.<init>(r13, r14, r16)
            r3.accept(r12)
        L12a:
            r0 = r20
            r8 = r21
            r6 = r18
            goto L33
        L132:
            r18 = r6
            r21 = r8
            java.lang.String r0 = "Skipping invalid timing: "
            java.lang.String r0 = r0.concat(r4)
            C3.C1005x.g(r0)
        L13f:
            r0 = r20
            goto L33
        L143:
            r18 = r6
            r21 = r8
            java.lang.String r0 = "Skipping invalid index: "
            java.lang.String r0 = r0.concat(r4)
            C3.C1005x.g(r0)
            goto L13f
        L151:
            if (r2 == 0) goto L167
            java.util.Iterator r0 = r2.iterator()
        L157:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L167
            java.lang.Object r1 = r0.next()
            w4.c r1 = (p450w4.c) r1
            r3.accept(r1)
            goto L157
        L167:
            return
    }
}
