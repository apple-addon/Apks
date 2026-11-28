package U1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21800d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f21801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final U1.D f21803c;

        public a(java.lang.Object r1, int r2, U1.D r3) {
                r0 = this;
                r0.<init>()
                r0.f21801a = r1
                r0.f21802b = r2
                r0.f21803c = r3
                return
        }

        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L28
            L3:
                boolean r0 = r3 instanceof U1.j.a
                if (r0 != 0) goto L8
                goto L26
            L8:
                U1.j$a r3 = (U1.j.a) r3
                java.lang.Object r0 = r3.f21801a
                java.lang.Object r1 = r2.f21801a
                boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
                if (r0 != 0) goto L15
                goto L26
            L15:
                int r0 = r2.f21802b
                int r1 = r3.f21802b
                if (r0 == r1) goto L1c
                goto L26
            L1c:
                U1.D r2 = r2.f21803c
                U1.D r3 = r3.f21803c
                boolean r2 = r2.equals(r3)
                if (r2 != 0) goto L28
            L26:
                r2 = 0
                return r2
            L28:
                r2 = 1
                return r2
        }

        public final int hashCode() {
                r3 = this;
                java.lang.Object r0 = r3.f21801a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f21802b
                int r0 = I.W.a(r2, r0, r1)
                U1.D r3 = r3.f21803c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalAnchor(id="
                r0.<init>(r1)
                java.lang.Object r1 = r2.f21801a
                r0.append(r1)
                java.lang.String r1 = ", index="
                r0.append(r1)
                int r1 = r2.f21802b
                r0.append(r1)
                java.lang.String r1 = ", reference="
                r0.append(r1)
                U1.D r2 = r2.f21803c
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.Object f21804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f21805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final U1.D f21806c;

        public b(java.lang.Object r1, int r2, U1.D r3) {
                r0 = this;
                r0.<init>()
                r0.f21804a = r1
                r0.f21805b = r2
                r0.f21806c = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof U1.j.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                U1.j$b r5 = (U1.j.b) r5
                java.lang.Object r1 = r5.f21804a
                java.lang.Object r3 = r4.f21804a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r1 = r4.f21805b
                int r3 = r5.f21805b
                if (r1 == r3) goto L1e
                return r2
            L1e:
                U1.D r4 = r4.f21806c
                U1.D r5 = r5.f21806c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L29
                return r2
            L29:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.Object r0 = r3.f21804a
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                int r2 = r3.f21805b
                int r0 = I.W.a(r2, r0, r1)
                U1.D r3 = r3.f21806c
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "VerticalAnchor(id="
                r0.<init>(r1)
                java.lang.Object r1 = r2.f21804a
                r0.append(r1)
                java.lang.String r1 = ", index="
                r0.append(r1)
                int r1 = r2.f21805b
                r0.append(r1)
                java.lang.String r1 = ", reference="
                r0.append(r1)
                U1.D r2 = r2.f21806c
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public j() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public j(Y1.f r2) {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r2 == 0) goto Lf
            Y1.f r2 = r2.S()
            goto L17
        Lf:
            Y1.f r2 = new Y1.f
            r0 = 0
            char[] r0 = new char[r0]
            r2.<init>(r0)
        L17:
            r1.f21797a = r2
            r2 = 1000(0x3e8, float:1.401E-42)
            r1.f21799c = r2
            r1.f21800d = r2
            return
    }

    public final void a(U1.G r37) {
            r36 = this;
            r1 = r37
            java.lang.String r2 = "hGuideline"
            java.lang.String r3 = "hFlow"
            java.lang.String r4 = "vChain"
            java.lang.String r5 = "hChain"
            java.lang.String r6 = "vGuideline"
            java.lang.String r7 = "type"
            java.lang.String r8 = "start"
            java.lang.String r9 = "end"
            java.lang.String r10 = "top"
            java.lang.String r11 = "bottom"
            java.lang.String r14 = "contains"
            r17 = -1
            Z1.b$d r12 = new Z1.b$d
            r12.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r12.f27577a = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r12.f27578b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r12.f27579c = r0
            r0 = r36
            Y1.f r13 = r0.f21797a
            java.util.ArrayList r0 = r13.O()
            java.util.Iterator r21 = r0.iterator()
        L40:
            boolean r0 = r21.hasNext()
            if (r0 == 0) goto L1115
            java.lang.Object r0 = r21.next()
            r15 = r0
            java.lang.String r15 = (java.lang.String) r15
            Y1.c r0 = r13.B(r15)
            r15.getClass()
            r22 = 0
            r36 = r13
            java.lang.String r13 = ""
            int r24 = r15.hashCode()
            switch(r24) {
                case -1824489883: goto L80;
                case 1875016085: goto L73;
                case 1921490263: goto L66;
                default: goto L61;
            }
        L61:
            r24 = r8
        L63:
            r8 = r17
            goto L8c
        L66:
            r24 = r8
            java.lang.String r8 = "Variables"
            boolean r8 = r15.equals(r8)
            if (r8 != 0) goto L71
            goto L8a
        L71:
            r8 = 2
            goto L8c
        L73:
            r24 = r8
            java.lang.String r8 = "Generate"
            boolean r8 = r15.equals(r8)
            if (r8 != 0) goto L7e
            goto L8a
        L7e:
            r8 = 1
            goto L8c
        L80:
            r24 = r8
            java.lang.String r8 = "Helpers"
            boolean r8 = r15.equals(r8)
            if (r8 != 0) goto L8b
        L8a:
            goto L63
        L8b:
            r8 = 0
        L8c:
            switch(r8) {
                case 0: goto L101a;
                case 1: goto Lfbe;
                case 2: goto Le2a;
                default: goto L8f;
            }
        L8f:
            boolean r8 = r0 instanceof Y1.f
            if (r8 == 0) goto Le09
            r8 = r0
            Y1.f r8 = (Y1.f) r8
            java.util.ArrayList r0 = r8.O()
            java.util.Iterator r0 = r0.iterator()
        L9e:
            boolean r25 = r0.hasNext()
            if (r25 == 0) goto Lbc
            java.lang.Object r25 = r0.next()
            r26 = r0
            r0 = r25
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r7)
            if (r0 == 0) goto Lb9
            java.lang.String r0 = r8.K(r7)
            goto Lbe
        Lb9:
            r0 = r26
            goto L9e
        Lbc:
            r0 = r22
        Lbe:
            if (r0 == 0) goto Ldeb
            r25 = r9
            java.lang.String r9 = "\""
            r26 = r11
            java.lang.String r11 = " contains should be an array \""
            r27 = 2143289344(0x7fc00000, float:NaN)
            int r28 = r0.hashCode()
            switch(r28) {
                case -1785507558: goto L149;
                case -1354837162: goto L13c;
                case -1252464839: goto L131;
                case -851656725: goto L126;
                case -333143113: goto L119;
                case 113114: goto L10c;
                case 3181382: goto Lff;
                case 98238902: goto Lf4;
                case 111168196: goto Le4;
                case 965681512: goto Ld7;
                default: goto Ld1;
            }
        Ld1:
            r28 = r2
        Ld3:
            r2 = r17
            goto L153
        Ld7:
            boolean r28 = r0.equals(r2)
            if (r28 != 0) goto Lde
            goto Ld1
        Lde:
            r28 = r2
            r2 = 9
            goto L153
        Le4:
            r28 = r2
            java.lang.String r2 = "vFlow"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto Lf0
            goto L151
        Lf0:
            r2 = 8
            goto L153
        Lf4:
            r28 = r2
            boolean r2 = r0.equals(r3)
            if (r2 != 0) goto Lfd
            goto L151
        Lfd:
            r2 = 7
            goto L153
        Lff:
            r28 = r2
            java.lang.String r2 = "grid"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L10a
            goto L151
        L10a:
            r2 = 6
            goto L153
        L10c:
            r28 = r2
            java.lang.String r2 = "row"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L117
            goto L151
        L117:
            r2 = 5
            goto L153
        L119:
            r28 = r2
            java.lang.String r2 = "barrier"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L124
            goto L151
        L124:
            r2 = 4
            goto L153
        L126:
            r28 = r2
            boolean r2 = r0.equals(r4)
            if (r2 != 0) goto L12f
            goto L151
        L12f:
            r2 = 3
            goto L153
        L131:
            r28 = r2
            boolean r2 = r0.equals(r5)
            if (r2 != 0) goto L13a
            goto L151
        L13a:
            r2 = 2
            goto L153
        L13c:
            r28 = r2
            java.lang.String r2 = "column"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L147
            goto L151
        L147:
            r2 = 1
            goto L153
        L149:
            r28 = r2
            boolean r2 = r0.equals(r6)
            if (r2 != 0) goto L152
        L151:
            goto Ld3
        L152:
            r2 = 0
        L153:
            switch(r2) {
                case 0: goto Ldda;
                case 1: goto Lafd;
                case 2: goto L86e;
                case 3: goto L86e;
                case 4: goto L722;
                case 5: goto Lafd;
                case 6: goto Lafd;
                case 7: goto L169;
                case 8: goto L169;
                case 9: goto L164;
                default: goto L156;
            }
        L156:
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r6 = r24
            r5 = r25
            goto Ldfd
        L164:
            r2 = 0
            Z1.b.f(r2, r1, r15, r8)
            goto L156
        L169:
            r2 = 0
            char r0 = r0.charAt(r2)
            r2 = 118(0x76, float:1.65E-43)
            if (r0 != r2) goto L174
            r0 = 1
            goto L175
        L174:
            r0 = 0
        L175:
            Z1.a r2 = r1.b(r15)
            r22 = r0
            java.lang.Object r0 = r2.f27539c
            if (r0 == 0) goto L187
            boolean r0 = r0 instanceof a2.f
            if (r0 != 0) goto L184
            goto L187
        L184:
            r29 = r6
            goto L1a5
        L187:
            if (r22 == 0) goto L193
            a2.f r0 = new a2.f
            r29 = r6
            Z1.f$d r6 = Z1.f.d.VERTICAL_FLOW
            r0.<init>(r1, r6)
            goto L19c
        L193:
            r29 = r6
            a2.f r0 = new a2.f
            Z1.f$d r6 = Z1.f.d.HORIZONTAL_FLOW
            r0.<init>(r1, r6)
        L19c:
            r2.f27539c = r0
            c2.e r0 = r0.b()
            r2.a(r0)
        L1a5:
            java.lang.Object r0 = r2.f27539c
            a2.f r0 = (a2.f) r0
            java.util.ArrayList r2 = r8.O()
            java.util.Iterator r2 = r2.iterator()
        L1b1:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L71c
            java.lang.Object r6 = r2.next()
            java.lang.String r6 = (java.lang.String) r6
            r6.getClass()
            r22 = 1056964608(0x3f000000, float:0.5)
            int r30 = r6.hashCode()
            switch(r30) {
                case -1254185091: goto L278;
                case -1237307863: goto L26b;
                case -1198076529: goto L25e;
                case -853376977: goto L251;
                case -836499749: goto L244;
                case -806339567: goto L237;
                case -732635235: goto L22a;
                case -567445985: goto L21d;
                case -488900360: goto L20d;
                case 3169614: goto L1fd;
                case 3575610: goto L1ef;
                case 3586688: goto L1df;
                case 3657802: goto L1cf;
                default: goto L1c9;
            }
        L1c9:
            r30 = r2
        L1cb:
            r2 = r17
            goto L285
        L1cf:
            r30 = r2
            java.lang.String r2 = "wrap"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L1db
            goto L282
        L1db:
            r2 = 12
            goto L285
        L1df:
            r30 = r2
            java.lang.String r2 = "vGap"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L1eb
            goto L282
        L1eb:
            r2 = 11
            goto L285
        L1ef:
            r30 = r2
            boolean r2 = r6.equals(r7)
            if (r2 != 0) goto L1f9
            goto L282
        L1f9:
            r2 = 10
            goto L285
        L1fd:
            r30 = r2
            java.lang.String r2 = "hGap"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L209
            goto L282
        L209:
            r2 = 9
            goto L285
        L20d:
            r30 = r2
            java.lang.String r2 = "maxElement"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L219
            goto L282
        L219:
            r2 = 8
            goto L285
        L21d:
            r30 = r2
            boolean r2 = r6.equals(r14)
            if (r2 != 0) goto L227
            goto L282
        L227:
            r2 = 7
            goto L285
        L22a:
            r30 = r2
            java.lang.String r2 = "vFlowBias"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L235
            goto L282
        L235:
            r2 = 6
            goto L285
        L237:
            r30 = r2
            java.lang.String r2 = "padding"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L242
            goto L282
        L242:
            r2 = 5
            goto L285
        L244:
            r30 = r2
            java.lang.String r2 = "vStyle"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L24f
            goto L282
        L24f:
            r2 = 4
            goto L285
        L251:
            r30 = r2
            java.lang.String r2 = "vAlign"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L25c
            goto L282
        L25c:
            r2 = 3
            goto L285
        L25e:
            r30 = r2
            java.lang.String r2 = "hFlowBias"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L269
            goto L282
        L269:
            r2 = 2
            goto L285
        L26b:
            r30 = r2
            java.lang.String r2 = "hStyle"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L276
            goto L282
        L276:
            r2 = 1
            goto L285
        L278:
            r30 = r2
            java.lang.String r2 = "hAlign"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L284
        L282:
            goto L1cb
        L284:
            r2 = 0
        L285:
            switch(r2) {
                case 0: goto L6dc;
                case 1: goto L677;
                case 2: goto L5f4;
                case 3: goto L59b;
                case 4: goto L53c;
                case 5: goto L4af;
                case 6: goto L430;
                case 7: goto L2f6;
                case 8: goto L2eb;
                case 9: goto L2e0;
                case 10: goto L2ca;
                case 11: goto L2bf;
                case 12: goto L29d;
                default: goto L288;
            }
        L288:
            Z1.a r2 = r1.b(r15)
            Z1.b.a(r1, r8, r2, r12, r6)
        L28f:
            r31 = r3
            r32 = r5
            r33 = r7
        L295:
            r6 = r24
            r5 = r25
            r3 = r26
            goto L70c
        L29d:
            Y1.c r2 = r8.B(r6)
            java.lang.String r2 = r2.f()
            java.util.Map<java.lang.String, java.lang.Integer> r6 = Z1.f.e.valueMap
            boolean r6 = r6.containsKey(r2)
            if (r6 == 0) goto L2ba
            java.util.Map<java.lang.String, java.lang.Integer> r6 = Z1.f.e.valueMap
            java.lang.Object r2 = r6.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            goto L2bc
        L2ba:
            r2 = r17
        L2bc:
            r0.f28709r0 = r2
            goto L28f
        L2bf:
            Y1.c r2 = r8.B(r6)
            int r2 = r2.n()
            r0.f28693A0 = r2
            goto L28f
        L2ca:
            Y1.c r2 = r8.B(r6)
            java.lang.String r2 = r2.f()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2dc
            r2 = 0
            r0.f28700H0 = r2
            goto L28f
        L2dc:
            r2 = 1
            r0.f28700H0 = r2
            goto L28f
        L2e0:
            Y1.c r2 = r8.B(r6)
            int r2 = r2.n()
            r0.f28694B0 = r2
            goto L28f
        L2eb:
            Y1.c r2 = r8.B(r6)
            int r2 = r2.n()
            r0.f28699G0 = r2
            goto L28f
        L2f6:
            Y1.c r2 = r8.B(r6)
            boolean r6 = r2 instanceof Y1.a
            if (r6 == 0) goto L409
            r6 = r2
            Y1.a r6 = (Y1.a) r6
            r22 = r2
            java.util.ArrayList<Y1.c> r2 = r6.f26592e
            int r2 = r2.size()
            r31 = r3
            r3 = 1
            if (r2 >= r3) goto L312
        L30e:
            r33 = r7
            goto L40f
        L312:
            r2 = 0
        L313:
            java.util.ArrayList<Y1.c> r3 = r6.f26592e
            int r3 = r3.size()
            if (r2 >= r3) goto L403
            Y1.c r3 = r6.A(r2)
            r22 = r2
            boolean r2 = r3 instanceof Y1.a
            if (r2 == 0) goto L3eb
            Y1.a r3 = (Y1.a) r3
            java.util.ArrayList<Y1.c> r2 = r3.f26592e
            int r2 = r2.size()
            if (r2 <= 0) goto L3e4
            r2 = 0
            Y1.c r32 = r3.A(r2)
            java.lang.String r2 = r32.f()
            r32 = r6
            java.util.ArrayList<Y1.c> r6 = r3.f26592e
            int r6 = r6.size()
            r33 = r7
            r7 = 2
            if (r6 == r7) goto L386
            r7 = 3
            if (r6 == r7) goto L373
            r7 = 4
            if (r6 == r7) goto L351
            r6 = r27
            r7 = r6
            r34 = r7
            goto L38e
        L351:
            r6 = 1
            float r7 = r3.D(r6)
            r34 = r7
            r6 = 2
            float r7 = r3.D(r6)
            I3.W r6 = r1.f27595a
            float r6 = r6.a(r7)
            r7 = 3
            float r3 = r3.D(r7)
            I3.W r7 = r1.f27595a
            float r3 = r7.a(r3)
            r7 = r34
            r34 = r3
            goto L38e
        L373:
            r6 = 1
            float r7 = r3.D(r6)
            r6 = 2
            float r3 = r3.D(r6)
            I3.W r6 = r1.f27595a
            float r6 = r6.a(r3)
        L383:
            r34 = r6
            goto L38e
        L386:
            r6 = 1
            float r7 = r3.D(r6)
            r6 = r27
            goto L383
        L38e:
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            r0.q(r3)
            boolean r3 = java.lang.Float.isNaN(r7)
            if (r3 != 0) goto L3af
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28706o0
            if (r3 != 0) goto L3a6
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f28706o0 = r3
        L3a6:
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28706o0
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r3.put(r2, r7)
        L3af:
            boolean r3 = java.lang.Float.isNaN(r6)
            if (r3 != 0) goto L3c9
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28707p0
            if (r3 != 0) goto L3c0
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f28707p0 = r3
        L3c0:
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28707p0
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r3.put(r2, r6)
        L3c9:
            boolean r3 = java.lang.Float.isNaN(r34)
            if (r3 != 0) goto L3e8
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28708q0
            if (r3 != 0) goto L3da
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f28708q0 = r3
        L3da:
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28708q0
            java.lang.Float r6 = java.lang.Float.valueOf(r34)
            r3.put(r2, r6)
            goto L3e8
        L3e4:
            r32 = r6
            r33 = r7
        L3e8:
            r20 = 1
            goto L3fb
        L3eb:
            r32 = r6
            r33 = r7
            java.lang.String r2 = r3.f()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r0.q(r2)
            goto L3e8
        L3fb:
            int r2 = r22 + 1
            r6 = r32
            r7 = r33
            goto L313
        L403:
            r33 = r7
        L405:
            r32 = r5
            goto L295
        L409:
            r22 = r2
            r31 = r3
            goto L30e
        L40f:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.StringBuilder r2 = A.e.e(r15, r11)
            java.lang.String r3 = r22.f()
            r2.append(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            r0.println(r2)
        L426:
            r32 = r5
            r6 = r24
            r5 = r25
            r3 = r26
            goto Laf9
        L430:
            r31 = r3
            r33 = r7
            Y1.c r2 = r8.B(r6)
            java.lang.Float r3 = java.lang.Float.valueOf(r22)
            java.lang.Float r6 = java.lang.Float.valueOf(r22)
            boolean r7 = r2 instanceof Y1.a
            if (r7 == 0) goto L47d
            r7 = r2
            Y1.a r7 = (Y1.a) r7
            r32 = r2
            java.util.ArrayList<Y1.c> r2 = r7.f26592e
            int r2 = r2.size()
            r34 = r3
            r3 = 1
            if (r2 <= r3) goto L481
            r2 = 0
            float r20 = r7.D(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r20)
            float r32 = r7.D(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r32)
            r32 = r2
            java.util.ArrayList<Y1.c> r2 = r7.f26592e
            int r2 = r2.size()
            r34 = r3
            r3 = 2
            if (r2 <= r3) goto L47a
            float r2 = r7.D(r3)
            java.lang.Float r6 = java.lang.Float.valueOf(r2)
        L47a:
            r3 = r34
            goto L48b
        L47d:
            r32 = r2
            r34 = r3
        L481:
            float r2 = r32.g()
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            r32 = r34
        L48b:
            float r2 = r3.floatValue()     // Catch: java.lang.NumberFormatException -> L405
            r0.f27551i = r2     // Catch: java.lang.NumberFormatException -> L405
            float r2 = r32.floatValue()     // Catch: java.lang.NumberFormatException -> L405
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L49f
            float r2 = r32.floatValue()     // Catch: java.lang.NumberFormatException -> L405
            r0.f28701I0 = r2     // Catch: java.lang.NumberFormatException -> L405
        L49f:
            float r2 = r6.floatValue()     // Catch: java.lang.NumberFormatException -> L405
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L405
            float r2 = r6.floatValue()     // Catch: java.lang.NumberFormatException -> L405
            r0.f28702J0 = r2     // Catch: java.lang.NumberFormatException -> L405
            goto L405
        L4af:
            r31 = r3
            r33 = r7
            Y1.c r2 = r8.B(r6)
            boolean r3 = r2 instanceof Y1.a
            if (r3 == 0) goto L4ff
            r3 = r2
            Y1.a r3 = (Y1.a) r3
            java.util.ArrayList<Y1.c> r6 = r3.f26592e
            int r6 = r6.size()
            r7 = 1
            if (r6 <= r7) goto L4ff
            r22 = r2
            r6 = 0
            int r2 = r3.F(r6)
            float r2 = (float) r2
            int r6 = r3.F(r7)
            float r6 = (float) r6
            java.util.ArrayList<Y1.c> r7 = r3.f26592e
            int r7 = r7.size()
            r32 = r2
            r2 = 2
            if (r7 <= r2) goto L4fa
            int r3 = r3.F(r2)
            float r2 = (float) r3
            r3 = r22
            Y1.a r3 = (Y1.a) r3     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f5
            r7 = 3
            int r3 = r3.F(r7)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L4f5
            float r3 = (float) r3
            r7 = r3
            r3 = r2
            r2 = r32
        L4f2:
            r32 = r5
            goto L50a
        L4f5:
            r3 = r2
            r2 = r32
            r7 = 0
            goto L4f2
        L4fa:
            r7 = r6
            r2 = r32
            r3 = r2
            goto L4f2
        L4ff:
            r22 = r2
            int r2 = r22.n()
            float r2 = (float) r2
            r3 = r2
            r6 = r3
            r7 = r6
            goto L4f2
        L50a:
            I3.W r5 = r1.f27595a
            float r2 = r5.a(r2)
            int r2 = java.lang.Math.round(r2)
            r0.f28695C0 = r2
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r6)
            int r2 = java.lang.Math.round(r2)
            r0.f28697E0 = r2
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r3)
            int r2 = java.lang.Math.round(r2)
            r0.f28696D0 = r2
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r7)
            int r2 = java.lang.Math.round(r2)
            r0.f28698F0 = r2
            goto L295
        L53c:
            r31 = r3
            r32 = r5
            r33 = r7
            Y1.c r2 = r8.B(r6)
            boolean r3 = r2 instanceof Y1.a
            if (r3 == 0) goto L56f
            r3 = r2
            Y1.a r3 = (Y1.a) r3
            java.util.ArrayList<Y1.c> r5 = r3.f26592e
            int r5 = r5.size()
            r6 = 1
            if (r5 <= r6) goto L56f
            r5 = 0
            java.lang.String r2 = r3.J(r5)
            java.lang.String r5 = r3.J(r6)
            java.util.ArrayList<Y1.c> r6 = r3.f26592e
            int r6 = r6.size()
            r7 = 2
            if (r6 <= r7) goto L56d
            java.lang.String r3 = r3.J(r7)
            goto L575
        L56d:
            r3 = r13
            goto L575
        L56f:
            java.lang.String r5 = r2.f()
            r2 = r13
            r3 = r2
        L575:
            boolean r6 = r5.equals(r13)
            if (r6 != 0) goto L581
            int r5 = Z1.f.a.a(r5)
            r0.f28710s0 = r5
        L581:
            boolean r5 = r2.equals(r13)
            if (r5 != 0) goto L58d
            int r2 = Z1.f.a.a(r2)
            r0.f28711t0 = r2
        L58d:
            boolean r2 = r3.equals(r13)
            if (r2 != 0) goto L295
            int r2 = Z1.f.a.a(r3)
            r0.f28712u0 = r2
            goto L295
        L59b:
            r31 = r3
            r32 = r5
            r33 = r7
            Y1.c r2 = r8.B(r6)
            java.lang.String r2 = r2.f()
            r2.getClass()
            int r3 = r2.hashCode()
            switch(r3) {
                case -1720785339: goto L5ce;
                case -1383228885: goto L5c3;
                case 115029: goto L5b8;
                default: goto L5b3;
            }
        L5b3:
            r2 = r17
            r3 = r26
            goto L5dc
        L5b8:
            boolean r2 = r2.equals(r10)
            if (r2 != 0) goto L5bf
            goto L5b3
        L5bf:
            r3 = r26
            r2 = 2
            goto L5dc
        L5c3:
            r3 = r26
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5cc
            goto L5d8
        L5cc:
            r2 = 1
            goto L5dc
        L5ce:
            r3 = r26
            java.lang.String r5 = "baseline"
            boolean r2 = r2.equals(r5)
            if (r2 != 0) goto L5db
        L5d8:
            r2 = r17
            goto L5dc
        L5db:
            r2 = 0
        L5dc:
            switch(r2) {
                case 0: goto L5eb;
                case 1: goto L5e7;
                case 2: goto L5e3;
                default: goto L5df;
            }
        L5df:
            r6 = 2
            r0.f28716y0 = r6
            goto L5ee
        L5e3:
            r2 = 0
            r0.f28716y0 = r2
            goto L5ee
        L5e7:
            r6 = 1
            r0.f28716y0 = r6
            goto L5ee
        L5eb:
            r7 = 3
            r0.f28716y0 = r7
        L5ee:
            r6 = r24
            r5 = r25
            goto L70c
        L5f4:
            r31 = r3
            r32 = r5
            r33 = r7
            r3 = r26
            Y1.c r2 = r8.B(r6)
            java.lang.Float r5 = java.lang.Float.valueOf(r22)
            java.lang.Float r6 = java.lang.Float.valueOf(r22)
            boolean r7 = r2 instanceof Y1.a
            if (r7 == 0) goto L645
            r7 = r2
            Y1.a r7 = (Y1.a) r7
            r26 = r2
            java.util.ArrayList<Y1.c> r2 = r7.f26592e
            int r2 = r2.size()
            r34 = r5
            r5 = 1
            if (r2 <= r5) goto L649
            r2 = 0
            float r20 = r7.D(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r20)
            float r26 = r7.D(r5)
            java.lang.Float r5 = java.lang.Float.valueOf(r26)
            r26 = r2
            java.util.ArrayList<Y1.c> r2 = r7.f26592e
            int r2 = r2.size()
            r34 = r5
            r5 = 2
            if (r2 <= r5) goto L642
            float r2 = r7.D(r5)
            java.lang.Float r6 = java.lang.Float.valueOf(r2)
        L642:
            r5 = r34
            goto L653
        L645:
            r26 = r2
            r34 = r5
        L649:
            float r2 = r26.g()
            java.lang.Float r5 = java.lang.Float.valueOf(r2)
            r26 = r34
        L653:
            float r2 = r5.floatValue()     // Catch: java.lang.NumberFormatException -> L5ee
            r0.f27549h = r2     // Catch: java.lang.NumberFormatException -> L5ee
            float r2 = r26.floatValue()     // Catch: java.lang.NumberFormatException -> L5ee
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L667
            float r2 = r26.floatValue()     // Catch: java.lang.NumberFormatException -> L5ee
            r0.f28703K0 = r2     // Catch: java.lang.NumberFormatException -> L5ee
        L667:
            float r2 = r6.floatValue()     // Catch: java.lang.NumberFormatException -> L5ee
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L5ee
            float r2 = r6.floatValue()     // Catch: java.lang.NumberFormatException -> L5ee
            r0.f28704L0 = r2     // Catch: java.lang.NumberFormatException -> L5ee
            goto L5ee
        L677:
            r31 = r3
            r32 = r5
            r33 = r7
            r3 = r26
            Y1.c r2 = r8.B(r6)
            boolean r5 = r2 instanceof Y1.a
            if (r5 == 0) goto L6b0
            r5 = r2
            Y1.a r5 = (Y1.a) r5
            java.util.ArrayList<Y1.c> r6 = r5.f26592e
            int r6 = r6.size()
            r7 = 1
            if (r6 <= r7) goto L6b0
            r6 = 0
            java.lang.String r2 = r5.J(r6)
            java.lang.String r6 = r5.J(r7)
            java.util.ArrayList<Y1.c> r7 = r5.f26592e
            int r7 = r7.size()
            r22 = r2
            r2 = 2
            if (r7 <= r2) goto L6ae
            java.lang.String r5 = r5.J(r2)
        L6ab:
            r2 = r22
            goto L6b6
        L6ae:
            r5 = r13
            goto L6ab
        L6b0:
            java.lang.String r6 = r2.f()
            r2 = r13
            r5 = r2
        L6b6:
            boolean r7 = r6.equals(r13)
            if (r7 != 0) goto L6c2
            int r6 = Z1.f.a.a(r6)
            r0.f28713v0 = r6
        L6c2:
            boolean r6 = r2.equals(r13)
            if (r6 != 0) goto L6ce
            int r2 = Z1.f.a.a(r2)
            r0.f28714w0 = r2
        L6ce:
            boolean r2 = r5.equals(r13)
            if (r2 != 0) goto L5ee
            int r2 = Z1.f.a.a(r5)
            r0.f28715x0 = r2
            goto L5ee
        L6dc:
            r31 = r3
            r32 = r5
            r33 = r7
            r3 = r26
            Y1.c r2 = r8.B(r6)
            java.lang.String r2 = r2.f()
            r2.getClass()
            r5 = r25
            boolean r6 = r2.equals(r5)
            if (r6 != 0) goto L707
            r6 = r24
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L703
            r2 = 2
            r0.f28717z0 = r2
            goto L70c
        L703:
            r2 = 0
            r0.f28717z0 = r2
            goto L70c
        L707:
            r6 = r24
            r7 = 1
            r0.f28717z0 = r7
        L70c:
            r26 = r3
            r25 = r5
            r24 = r6
            r2 = r30
            r3 = r31
            r5 = r32
            r7 = r33
            goto L1b1
        L71c:
            r31 = r3
            r33 = r7
            goto L426
        L722:
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r6 = r24
            r5 = r25
            r3 = r26
            boolean r0 = r1.f27596b
            Z1.f$c r2 = Z1.f.c.END
            Z1.a r7 = r1.b(r15)
            java.lang.Object r9 = r7.f27539c
            if (r9 == 0) goto L740
            boolean r9 = r9 instanceof a2.c
            if (r9 != 0) goto L750
        L740:
            a2.c r9 = new a2.c
            r9.<init>(r1)
            r9.f28682n0 = r2
            r7.f27539c = r9
            c2.e r2 = r9.b()
            r7.a(r2)
        L750:
            java.lang.Object r2 = r7.f27539c
            a2.c r2 = (a2.c) r2
            java.util.ArrayList r7 = r8.O()
            java.util.Iterator r7 = r7.iterator()
        L75c:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto Laf9
            java.lang.Object r9 = r7.next()
            java.lang.String r9 = (java.lang.String) r9
            r9.getClass()
            int r11 = r9.hashCode()
            switch(r11) {
                case -1081309778: goto L789;
                case -962590849: goto L77e;
                case -567445985: goto L775;
                default: goto L772;
            }
        L772:
            r11 = r17
            goto L793
        L775:
            boolean r11 = r9.equals(r14)
            if (r11 != 0) goto L77c
            goto L772
        L77c:
            r11 = 2
            goto L793
        L77e:
            java.lang.String r11 = "direction"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L787
            goto L772
        L787:
            r11 = 1
            goto L793
        L789:
            java.lang.String r11 = "margin"
            boolean r11 = r9.equals(r11)
            if (r11 != 0) goto L792
            goto L772
        L792:
            r11 = 0
        L793:
            switch(r11) {
                case 0: goto L84a;
                case 1: goto L7c7;
                case 2: goto L797;
                default: goto L796;
            }
        L796:
            goto L75c
        L797:
            Y1.c r9 = r8.I(r9)
            boolean r11 = r9 instanceof Y1.a
            if (r11 == 0) goto L7a2
            Y1.a r9 = (Y1.a) r9
            goto L7a4
        L7a2:
            r9 = r22
        L7a4:
            if (r9 == 0) goto L75c
            r11 = 0
        L7a7:
            java.util.ArrayList<Y1.c> r13 = r9.f26592e
            int r13 = r13.size()
            if (r11 >= r13) goto L75c
            Y1.c r13 = r9.A(r11)
            java.lang.String r13 = r13.f()
            Z1.a r13 = r1.b(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r13}
            r2.q(r13)
            r20 = 1
            int r11 = r11 + 1
            goto L7a7
        L7c7:
            java.lang.String r9 = r8.K(r9)
            r9.getClass()
            int r11 = r9.hashCode()
            switch(r11) {
                case -1383228885: goto L809;
                case 100571: goto L800;
                case 115029: goto L7f7;
                case 3317767: goto L7ec;
                case 108511772: goto L7e1;
                case 109757538: goto L7d8;
                default: goto L7d5;
            }
        L7d5:
            r9 = r17
            goto L811
        L7d8:
            boolean r9 = r9.equals(r6)
            if (r9 != 0) goto L7df
            goto L7d5
        L7df:
            r9 = 5
            goto L811
        L7e1:
            java.lang.String r11 = "right"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L7ea
            goto L7d5
        L7ea:
            r9 = 4
            goto L811
        L7ec:
            java.lang.String r11 = "left"
            boolean r9 = r9.equals(r11)
            if (r9 != 0) goto L7f5
            goto L7d5
        L7f5:
            r9 = 3
            goto L811
        L7f7:
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L7fe
            goto L7d5
        L7fe:
            r9 = 2
            goto L811
        L800:
            boolean r9 = r9.equals(r5)
            if (r9 != 0) goto L807
            goto L7d5
        L807:
            r9 = 1
            goto L811
        L809:
            boolean r9 = r9.equals(r3)
            if (r9 != 0) goto L810
            goto L7d5
        L810:
            r9 = 0
        L811:
            switch(r9) {
                case 0: goto L844;
                case 1: goto L836;
                case 2: goto L830;
                case 3: goto L82a;
                case 4: goto L824;
                case 5: goto L816;
                default: goto L814;
            }
        L814:
            goto L75c
        L816:
            if (r0 == 0) goto L81e
            Z1.f$c r9 = Z1.f.c.LEFT
            r2.f28682n0 = r9
            goto L75c
        L81e:
            Z1.f$c r9 = Z1.f.c.RIGHT
            r2.f28682n0 = r9
            goto L75c
        L824:
            Z1.f$c r9 = Z1.f.c.RIGHT
            r2.f28682n0 = r9
            goto L75c
        L82a:
            Z1.f$c r9 = Z1.f.c.LEFT
            r2.f28682n0 = r9
            goto L75c
        L830:
            Z1.f$c r9 = Z1.f.c.TOP
            r2.f28682n0 = r9
            goto L75c
        L836:
            if (r0 == 0) goto L83e
            Z1.f$c r9 = Z1.f.c.RIGHT
            r2.f28682n0 = r9
            goto L75c
        L83e:
            Z1.f$c r9 = Z1.f.c.LEFT
            r2.f28682n0 = r9
            goto L75c
        L844:
            Z1.f$c r9 = Z1.f.c.BOTTOM
            r2.f28682n0 = r9
            goto L75c
        L84a:
            Y1.c r9 = r8.I(r9)
            boolean r11 = r9 instanceof Y1.e
            if (r11 == 0) goto L857
            float r9 = r9.g()
            goto L859
        L857:
            r9 = r27
        L859:
            boolean r11 = java.lang.Float.isNaN(r9)
            if (r11 != 0) goto L75c
            I3.W r11 = r1.f27595a
            float r9 = r11.a(r9)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            r2.l(r9)
            goto L75c
        L86e:
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r6 = r24
            r5 = r25
            r3 = r26
            r2 = 0
            char r0 = r0.charAt(r2)
            r2 = 104(0x68, float:1.46E-43)
            if (r0 != r2) goto L88e
            Z1.f$d r0 = Z1.f.d.HORIZONTAL_CHAIN
            Z1.d r0 = r1.e(r0)
            a2.i r0 = (a2.i) r0
            goto L896
        L88e:
            Z1.f$d r0 = Z1.f.d.VERTICAL_CHAIN
            Z1.d r0 = r1.e(r0)
            a2.j r0 = (a2.j) r0
        L896:
            r0.f27535a = r15
            java.util.ArrayList r2 = r8.O()
            java.util.Iterator r2 = r2.iterator()
        L8a0:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Laf9
            java.lang.Object r7 = r2.next()
            java.lang.String r7 = (java.lang.String) r7
            r7.getClass()
            int r13 = r7.hashCode()
            switch(r13) {
                case -1383228885: goto L8fe;
                case -567445985: goto L8f5;
                case 100571: goto L8ec;
                case 115029: goto L8e3;
                case 3317767: goto L8d8;
                case 108511772: goto L8cd;
                case 109757538: goto L8c4;
                case 109780401: goto L8b9;
                default: goto L8b6;
            }
        L8b6:
            r13 = r17
            goto L906
        L8b9:
            java.lang.String r13 = "style"
            boolean r13 = r7.equals(r13)
            if (r13 != 0) goto L8c2
            goto L8b6
        L8c2:
            r13 = 7
            goto L906
        L8c4:
            boolean r13 = r7.equals(r6)
            if (r13 != 0) goto L8cb
            goto L8b6
        L8cb:
            r13 = 6
            goto L906
        L8cd:
            java.lang.String r13 = "right"
            boolean r13 = r7.equals(r13)
            if (r13 != 0) goto L8d6
            goto L8b6
        L8d6:
            r13 = 5
            goto L906
        L8d8:
            java.lang.String r13 = "left"
            boolean r13 = r7.equals(r13)
            if (r13 != 0) goto L8e1
            goto L8b6
        L8e1:
            r13 = 4
            goto L906
        L8e3:
            boolean r13 = r7.equals(r10)
            if (r13 != 0) goto L8ea
            goto L8b6
        L8ea:
            r13 = 3
            goto L906
        L8ec:
            boolean r13 = r7.equals(r5)
            if (r13 != 0) goto L8f3
            goto L8b6
        L8f3:
            r13 = 2
            goto L906
        L8f5:
            boolean r13 = r7.equals(r14)
            if (r13 != 0) goto L8fc
            goto L8b6
        L8fc:
            r13 = 1
            goto L906
        L8fe:
            boolean r13 = r7.equals(r3)
            if (r13 != 0) goto L905
            goto L8b6
        L905:
            r13 = 0
        L906:
            switch(r13) {
                case 0: goto Laec;
                case 1: goto L960;
                case 2: goto Laec;
                case 3: goto Laec;
                case 4: goto Laec;
                case 5: goto Laec;
                case 6: goto Laec;
                case 7: goto L90f;
                default: goto L909;
            }
        L909:
            r22 = r2
            r26 = r3
            goto Laf3
        L90f:
            Y1.c r7 = r8.B(r7)
            boolean r13 = r7 instanceof Y1.a
            if (r13 == 0) goto L933
            r13 = r7
            Y1.a r13 = (Y1.a) r13
            r22 = r2
            java.util.ArrayList<Y1.c> r2 = r13.f26592e
            int r2 = r2.size()
            r26 = r3
            r3 = 1
            if (r2 <= r3) goto L937
            r2 = 0
            java.lang.String r7 = r13.J(r2)
            float r2 = r13.D(r3)
            r0.f28686n0 = r2
            goto L93b
        L933:
            r22 = r2
            r26 = r3
        L937:
            java.lang.String r7 = r7.f()
        L93b:
            r7.getClass()
            java.lang.String r2 = "packed"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L95a
            java.lang.String r2 = "spread_inside"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L954
            Z1.f$a r2 = Z1.f.a.SPREAD
            r0.f28692t0 = r2
            goto Laf3
        L954:
            Z1.f$a r2 = Z1.f.a.SPREAD_INSIDE
            r0.f28692t0 = r2
            goto Laf3
        L95a:
            Z1.f$a r2 = Z1.f.a.PACKED
            r0.f28692t0 = r2
            goto Laf3
        L960:
            r22 = r2
            r26 = r3
            Y1.c r2 = r8.B(r7)
            boolean r3 = r2 instanceof Y1.a
            if (r3 == 0) goto Lad3
            r3 = r2
            Y1.a r3 = (Y1.a) r3
            java.util.ArrayList<Y1.c> r7 = r3.f26592e
            int r7 = r7.size()
            r13 = 1
            if (r7 >= r13) goto L97a
            goto Lad3
        L97a:
            r2 = 0
        L97b:
            java.util.ArrayList<Y1.c> r7 = r3.f26592e
            int r7 = r7.size()
            if (r2 >= r7) goto Laf3
            Y1.c r7 = r3.A(r2)
            boolean r13 = r7 instanceof Y1.a
            if (r13 == 0) goto Labd
            Y1.a r7 = (Y1.a) r7
            java.util.ArrayList<Y1.c> r13 = r7.f26592e
            int r13 = r13.size()
            if (r13 <= 0) goto Lab6
            r13 = 0
            Y1.c r23 = r7.A(r13)
            java.lang.String r13 = r23.f()
            r23 = r2
            java.util.ArrayList<Y1.c> r2 = r7.f26592e
            int r2 = r2.size()
            r24 = r3
            r3 = 2
            if (r2 == r3) goto La36
            r3 = 3
            if (r2 == r3) goto La22
            r3 = 4
            if (r2 == r3) goto L9fe
            r3 = 6
            if (r2 == r3) goto L9bf
            r3 = r27
            r7 = r3
            r16 = r7
            r18 = r16
            r30 = r18
            goto La44
        L9bf:
            r2 = 1
            float r16 = r7.D(r2)
            r2 = 2
            float r3 = r7.D(r2)
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r3)
            r30 = r2
            r3 = 3
            float r2 = r7.D(r3)
            I3.W r3 = r1.f27595a
            float r2 = r3.a(r2)
            r18 = r2
            r3 = 4
            float r2 = r7.D(r3)
            I3.W r3 = r1.f27595a
            float r2 = r3.a(r2)
            r3 = 5
            float r7 = r7.D(r3)
            I3.W r3 = r1.f27595a
            float r3 = r3.a(r7)
            r7 = r16
            r16 = r3
            r3 = r18
            r18 = r7
            r7 = r2
            goto La44
        L9fe:
            r3 = 1
            float r16 = r7.D(r3)
            r2 = 2
            float r3 = r7.D(r2)
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r3)
            r3 = 3
            float r7 = r7.D(r3)
            I3.W r3 = r1.f27595a
            float r3 = r3.a(r7)
            r30 = r2
        La1b:
            r18 = r16
            r7 = r27
            r16 = r7
            goto La44
        La22:
            r3 = 1
            float r16 = r7.D(r3)
            r2 = 2
            float r7 = r7.D(r2)
            I3.W r2 = r1.f27595a
            float r2 = r2.a(r7)
            r3 = r2
            r30 = r3
            goto La1b
        La36:
            r3 = 1
            float r16 = r7.D(r3)
            r18 = r16
            r3 = r27
            r7 = r3
            r16 = r7
            r30 = r16
        La44:
            java.lang.Object[] r2 = new java.lang.Object[]{r13}
            r0.q(r2)
            java.lang.String r2 = r13.toString()
            boolean r13 = java.lang.Float.isNaN(r18)
            if (r13 != 0) goto La61
            java.util.HashMap<java.lang.String, java.lang.Float> r13 = r0.f28687o0
            r35 = r3
            java.lang.Float r3 = java.lang.Float.valueOf(r18)
            r13.put(r2, r3)
            goto La63
        La61:
            r35 = r3
        La63:
            boolean r3 = java.lang.Float.isNaN(r30)
            if (r3 != 0) goto La72
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28688p0
            java.lang.Float r13 = java.lang.Float.valueOf(r30)
            r3.put(r2, r13)
        La72:
            boolean r3 = java.lang.Float.isNaN(r35)
            if (r3 != 0) goto La81
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28689q0
            java.lang.Float r13 = java.lang.Float.valueOf(r35)
            r3.put(r2, r13)
        La81:
            boolean r3 = java.lang.Float.isNaN(r7)
            if (r3 != 0) goto La9b
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28690r0
            if (r3 != 0) goto La92
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f28690r0 = r3
        La92:
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28690r0
            java.lang.Float r7 = java.lang.Float.valueOf(r7)
            r3.put(r2, r7)
        La9b:
            boolean r3 = java.lang.Float.isNaN(r16)
            if (r3 != 0) goto Laba
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28691s0
            if (r3 != 0) goto Laac
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            r0.f28691s0 = r3
        Laac:
            java.util.HashMap<java.lang.String, java.lang.Float> r3 = r0.f28691s0
            java.lang.Float r7 = java.lang.Float.valueOf(r16)
            r3.put(r2, r7)
            goto Laba
        Lab6:
            r23 = r2
            r24 = r3
        Laba:
            r20 = 1
            goto Lacd
        Labd:
            r23 = r2
            r24 = r3
            java.lang.String r2 = r7.f()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r0.q(r2)
            goto Laba
        Lacd:
            int r2 = r23 + 1
            r3 = r24
            goto L97b
        Lad3:
            java.io.PrintStream r0 = java.lang.System.err
            java.lang.StringBuilder r3 = A.e.e(r15, r11)
            java.lang.String r2 = r2.f()
            r3.append(r2)
            r3.append(r9)
            java.lang.String r2 = r3.toString()
            r0.println(r2)
            goto Ldfd
        Laec:
            r22 = r2
            r26 = r3
            Z1.b.c(r1, r8, r0, r12, r7)
        Laf3:
            r2 = r22
            r3 = r26
            goto L8a0
        Laf9:
            r26 = r3
            goto Ldfd
        Lafd:
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r6 = r24
            r5 = r25
            Z1.a r2 = r1.b(r15)
            java.lang.Object r3 = r2.f27539c
            if (r3 == 0) goto Lb15
            boolean r3 = r3 instanceof a2.g
            if (r3 != 0) goto Lb3b
        Lb15:
            Z1.f$d r3 = Z1.f.d.GRID
            r7 = 0
            char r9 = r0.charAt(r7)
            r11 = 114(0x72, float:1.6E-43)
            if (r9 != r11) goto Lb23
            Z1.f$d r3 = Z1.f.d.ROW
            goto Lb2d
        Lb23:
            char r0 = r0.charAt(r7)
            r7 = 99
            if (r0 != r7) goto Lb2d
            Z1.f$d r3 = Z1.f.d.COLUMN
        Lb2d:
            a2.g r0 = new a2.g
            r0.<init>(r1, r3)
            r2.f27539c = r0
            c2.e r0 = r0.b()
            r2.a(r0)
        Lb3b:
            java.lang.Object r0 = r2.f27539c
            r2 = r0
            a2.g r2 = (a2.g) r2
            java.util.ArrayList r0 = r8.O()
            java.util.Iterator r3 = r0.iterator()
        Lb48:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ldfd
            java.lang.Object r0 = r3.next()
            java.lang.String r0 = (java.lang.String) r0
            r0.getClass()
            java.lang.String r7 = ":"
            java.lang.String r9 = ","
            int r11 = r0.hashCode()
            switch(r11) {
                case -1439500848: goto Lbe4;
                case -806339567: goto Lbd9;
                case -567445985: goto Lbd0;
                case 3169614: goto Lbc5;
                case 3506649: goto Lbba;
                case 3586688: goto Lbaf;
                case 97513095: goto Lba4;
                case 109497044: goto Lb99;
                case 109638249: goto Lb8d;
                case 144441793: goto Lb80;
                case 949721053: goto Lb73;
                case 2033353925: goto Lb66;
                default: goto Lb62;
            }
        Lb62:
            r11 = r17
            goto Lbef
        Lb66:
            java.lang.String r11 = "columnWeights"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lb6f
            goto Lb62
        Lb6f:
            r11 = 11
            goto Lbef
        Lb73:
            java.lang.String r11 = "columns"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lb7c
            goto Lb62
        Lb7c:
            r11 = 10
            goto Lbef
        Lb80:
            java.lang.String r11 = "rowWeights"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lb89
            goto Lb62
        Lb89:
            r11 = 9
            goto Lbef
        Lb8d:
            java.lang.String r11 = "spans"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lb96
            goto Lb62
        Lb96:
            r11 = 8
            goto Lbef
        Lb99:
            java.lang.String r11 = "skips"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lba2
            goto Lb62
        Lba2:
            r11 = 7
            goto Lbef
        Lba4:
            java.lang.String r11 = "flags"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbad
            goto Lb62
        Lbad:
            r11 = 6
            goto Lbef
        Lbaf:
            java.lang.String r11 = "vGap"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbb8
            goto Lb62
        Lbb8:
            r11 = 5
            goto Lbef
        Lbba:
            java.lang.String r11 = "rows"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbc3
            goto Lb62
        Lbc3:
            r11 = 4
            goto Lbef
        Lbc5:
            java.lang.String r11 = "hGap"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbce
            goto Lb62
        Lbce:
            r11 = 3
            goto Lbef
        Lbd0:
            boolean r11 = r0.equals(r14)
            if (r11 != 0) goto Lbd7
            goto Lb62
        Lbd7:
            r11 = 2
            goto Lbef
        Lbd9:
            java.lang.String r11 = "padding"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbe2
            goto Lb62
        Lbe2:
            r11 = 1
            goto Lbef
        Lbe4:
            java.lang.String r11 = "orientation"
            boolean r11 = r0.equals(r11)
            if (r11 != 0) goto Lbee
            goto Lb62
        Lbee:
            r11 = 0
        Lbef:
            switch(r11) {
                case 0: goto Ldca;
                case 1: goto Ld4a;
                case 2: goto Ld1a;
                case 3: goto Ld08;
                case 4: goto Lcf2;
                case 5: goto Lce0;
                case 6: goto Lc5d;
                case 7: goto Lc4a;
                case 8: goto Lc37;
                case 9: goto Lc24;
                case 10: goto Lc10;
                case 11: goto Lbfd;
                default: goto Lbf2;
            }
        Lbf2:
            Z1.a r7 = r1.b(r15)
            Z1.b.a(r1, r8, r7, r12, r0)
        Lbf9:
            r18 = r3
            goto Ldd6
        Lbfd:
            Y1.c r0 = r8.B(r0)
            java.lang.String r0 = r0.f()
            if (r0 == 0) goto Lbf9
            boolean r7 = r0.contains(r9)
            if (r7 == 0) goto Lbf9
            r2.f28731y0 = r0
            goto Lbf9
        Lc10:
            Y1.c r0 = r8.B(r0)
            int r0 = r0.n()
            if (r0 <= 0) goto Lbf9
            Z1.f$d r7 = Z1.f.d.ROW
            Z1.f$d r9 = r2.f27593l0
            if (r9 != r7) goto Lc21
            goto Lbf9
        Lc21:
            r2.f28727u0 = r0
            goto Lbf9
        Lc24:
            Y1.c r0 = r8.B(r0)
            java.lang.String r0 = r0.f()
            if (r0 == 0) goto Lbf9
            boolean r7 = r0.contains(r9)
            if (r7 == 0) goto Lbf9
            r2.f28730x0 = r0
            goto Lbf9
        Lc37:
            Y1.c r0 = r8.B(r0)
            java.lang.String r0 = r0.f()
            if (r0 == 0) goto Lbf9
            boolean r7 = r0.contains(r7)
            if (r7 == 0) goto Lbf9
            r2.f28732z0 = r0
            goto Lbf9
        Lc4a:
            Y1.c r0 = r8.B(r0)
            java.lang.String r0 = r0.f()
            if (r0 == 0) goto Lbf9
            boolean r7 = r0.contains(r7)
            if (r7 == 0) goto Lbf9
            r2.f28718A0 = r0
            goto Lbf9
        Lc5d:
            Y1.c r0 = r8.B(r0)     // Catch: java.lang.Exception -> Lc6c
            boolean r7 = r0 instanceof Y1.e     // Catch: java.lang.Exception -> Lc6c
            if (r7 == 0) goto Lc6e
            int r0 = r0.n()     // Catch: java.lang.Exception -> Lc6c
            r7 = r0
            r0 = r13
            goto Lc88
        Lc6c:
            r0 = move-exception
            goto Lc73
        Lc6e:
            java.lang.String r0 = r0.f()     // Catch: java.lang.Exception -> Lc6c
            goto Lc87
        Lc73:
            java.io.PrintStream r7 = java.lang.System.err
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r11 = "Error parsing grid flags "
            r9.<init>(r11)
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r7.println(r0)
            r0 = r13
        Lc87:
            r7 = 0
        Lc88:
            if (r0 == 0) goto Lcdc
            boolean r9 = r0.isEmpty()
            if (r9 != 0) goto Lcdc
            r2.getClass()
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto Lc9b
            goto Lbf9
        Lc9b:
            java.lang.String r7 = "\\|"
            java.lang.String[] r0 = r0.split(r7)
            r7 = 0
            r2.f28719B0 = r7
            int r7 = r0.length
            r9 = 0
        Lca6:
            if (r9 >= r7) goto Lbf9
            r11 = r0[r9]
            java.lang.String r11 = r11.toLowerCase()
            r11.getClass()
            r16 = r0
            java.lang.String r0 = "subgridbycolrow"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto Lccf
            java.lang.String r0 = "spansrespectwidgetorder"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto Lcc6
        Lcc3:
            r20 = 1
            goto Lcd7
        Lcc6:
            int r0 = r2.f28719B0
            r19 = 2
            r0 = r0 | 2
            r2.f28719B0 = r0
            goto Lcc3
        Lccf:
            int r0 = r2.f28719B0
            r20 = 1
            r0 = r0 | 1
            r2.f28719B0 = r0
        Lcd7:
            int r9 = r9 + 1
            r0 = r16
            goto Lca6
        Lcdc:
            r2.f28719B0 = r7
            goto Lbf9
        Lce0:
            Y1.c r0 = r8.B(r0)
            float r0 = r0.g()
            I3.W r7 = r1.f27595a
            float r0 = r7.a(r0)
            r2.f28729w0 = r0
            goto Lbf9
        Lcf2:
            Y1.c r0 = r8.B(r0)
            int r0 = r0.n()
            if (r0 <= 0) goto Lbf9
            Z1.f$d r7 = Z1.f.d.COLUMN
            Z1.f$d r9 = r2.f27593l0
            if (r9 != r7) goto Ld04
            goto Lbf9
        Ld04:
            r2.f28726t0 = r0
            goto Lbf9
        Ld08:
            Y1.c r0 = r8.B(r0)
            float r0 = r0.g()
            I3.W r7 = r1.f27595a
            float r0 = r7.a(r0)
            r2.f28728v0 = r0
            goto Lbf9
        Ld1a:
            Y1.c r0 = r8.I(r0)
            boolean r7 = r0 instanceof Y1.a
            if (r7 == 0) goto Ld25
            Y1.a r0 = (Y1.a) r0
            goto Ld27
        Ld25:
            r0 = r22
        Ld27:
            if (r0 == 0) goto Lbf9
            r7 = 0
        Ld2a:
            java.util.ArrayList<Y1.c> r9 = r0.f26592e
            int r9 = r9.size()
            if (r7 >= r9) goto Lbf9
            Y1.c r9 = r0.A(r7)
            java.lang.String r9 = r9.f()
            Z1.a r9 = r1.b(r9)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r2.q(r9)
            r20 = 1
            int r7 = r7 + 1
            goto Ld2a
        Ld4a:
            Y1.c r0 = r8.B(r0)
            boolean r7 = r0 instanceof Y1.a
            if (r7 == 0) goto Ld8c
            r7 = r0
            Y1.a r7 = (Y1.a) r7
            java.util.ArrayList<Y1.c> r9 = r7.f26592e
            int r9 = r9.size()
            r11 = 1
            if (r9 <= r11) goto Ld8c
            r16 = r0
            r9 = 0
            int r0 = r7.F(r9)
            float r0 = (float) r0
            int r9 = r7.F(r11)
            float r9 = (float) r9
            java.util.ArrayList<Y1.c> r11 = r7.f26592e
            int r11 = r11.size()
            r18 = r3
            r3 = 2
            if (r11 <= r3) goto Ld89
            int r7 = r7.F(r3)
            float r7 = (float) r7
            r11 = r16
            Y1.a r11 = (Y1.a) r11     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld86
            r3 = 3
            int r11 = r11.F(r3)     // Catch: java.lang.ArrayIndexOutOfBoundsException -> Ld87
            float r11 = (float) r11
            goto Ld99
        Ld86:
            r3 = 3
        Ld87:
            r11 = 0
            goto Ld99
        Ld89:
            r7 = r0
        Ld8a:
            r11 = r9
            goto Ld99
        Ld8c:
            r16 = r0
            r18 = r3
            r3 = 3
            int r0 = r16.n()
            float r0 = (float) r0
            r7 = r0
            r9 = r7
            goto Ld8a
        Ld99:
            I3.W r3 = r1.f27595a
            float r0 = r3.a(r0)
            int r0 = java.lang.Math.round(r0)
            r2.f28721o0 = r0
            I3.W r0 = r1.f27595a
            float r0 = r0.a(r9)
            int r0 = java.lang.Math.round(r0)
            r2.f28723q0 = r0
            I3.W r0 = r1.f27595a
            float r0 = r0.a(r7)
            int r0 = java.lang.Math.round(r0)
            r2.f28722p0 = r0
            I3.W r0 = r1.f27595a
            float r0 = r0.a(r11)
            int r0 = java.lang.Math.round(r0)
            r2.f28724r0 = r0
            goto Ldd6
        Ldca:
            r18 = r3
            Y1.c r0 = r8.B(r0)
            int r0 = r0.n()
            r2.f28725s0 = r0
        Ldd6:
            r3 = r18
            goto Lb48
        Ldda:
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r6 = r24
            r5 = r25
            r3 = 1
            Z1.b.f(r3, r1, r15, r8)
            goto Ldfd
        Ldeb:
            r28 = r2
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r5 = r9
            r26 = r11
            r6 = r24
            Z1.b.g(r1, r12, r15, r8)
        Ldfd:
            r24 = r5
        Ldff:
            r8 = r28
            r11 = r29
            r9 = r32
            r5 = 1
            r13 = 0
            goto L1105
        Le09:
            r28 = r2
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r5 = r9
            r26 = r11
            r6 = r24
            boolean r2 = r0 instanceof Y1.e
            if (r2 == 0) goto Ldfd
            int r0 = r0.n()
            java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r12.f27577a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r15, r0)
            goto Ldfd
        Le2a:
            r28 = r2
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r5 = r9
            r26 = r11
            r6 = r24
            boolean r2 = r0 instanceof Y1.f
            if (r2 == 0) goto Ldfd
            Y1.f r0 = (Y1.f) r0
            java.util.ArrayList r2 = r0.O()
            java.util.Iterator r2 = r2.iterator()
        Le47:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Ldfd
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            Y1.c r7 = r0.B(r3)
            boolean r8 = r7 instanceof Y1.e
            if (r8 == 0) goto Le70
            int r7 = r7.n()
            java.util.HashMap<java.lang.String, java.lang.Integer> r8 = r12.f27577a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r8.put(r3, r7)
        Le68:
            r16 = r0
            r18 = r2
            r24 = r5
            goto Lfb6
        Le70:
            boolean r8 = r7 instanceof Y1.f
            if (r8 == 0) goto Le68
            Y1.f r7 = (Y1.f) r7
            java.lang.String r8 = "from"
            boolean r9 = r7.N(r8)
            if (r9 == 0) goto Lf05
            java.lang.String r9 = "to"
            boolean r11 = r7.N(r9)
            if (r11 == 0) goto Lf05
            Y1.c r8 = r7.B(r8)
            float r8 = r12.a(r8)
            Y1.c r9 = r7.B(r9)
            float r9 = r12.a(r9)
            java.lang.String r11 = "prefix"
            java.lang.String r11 = r7.M(r11)
            java.lang.String r15 = "postfix"
            java.lang.String r7 = r7.M(r15)
            java.util.HashMap<java.lang.String, Z1.b$b> r15 = r12.f27578b
            boolean r16 = r15.containsKey(r3)
            if (r16 == 0) goto Lead
            r15.get(r3)
        Lead:
            r16 = r0
            Z1.b$a r0 = new Z1.b$a
            r0.<init>()
            r18 = r2
            r2 = 0
            r0.f27570a = r2
            r2 = 0
            r0.f27573d = r2
            if (r11 != 0) goto Lebf
            r11 = r13
        Lebf:
            r0.f27571b = r11
            if (r7 != 0) goto Lec4
            r7 = r13
        Lec4:
            r0.f27572c = r7
            r0.f27574e = r9
            r15.put(r3, r0)
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r7 = r12.f27579c
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            int r8 = (int) r8
            int r9 = (int) r9
            r15 = r8
        Led5:
            if (r8 > r9) goto Lefe
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r24 = r5
            java.lang.String r5 = r0.f27571b
            r2.append(r5)
            r2.append(r15)
            java.lang.String r5 = r0.f27572c
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r11.add(r2)
            r2 = 1065353216(0x3f800000, float:1.0)
            int r2 = (int) r2
            int r15 = r15 + r2
            r20 = 1
            int r8 = r8 + 1
            r5 = r24
            r2 = 0
            goto Led5
        Lefe:
            r24 = r5
            r7.put(r3, r11)
            goto Lfb6
        Lf05:
            r16 = r0
            r18 = r2
            r24 = r5
            boolean r0 = r7.N(r8)
            if (r0 == 0) goto Lf42
            java.lang.String r0 = "step"
            boolean r2 = r7.N(r0)
            if (r2 == 0) goto Lf42
            Y1.c r2 = r7.B(r8)
            float r2 = r12.a(r2)
            Y1.c r0 = r7.B(r0)
            float r0 = r12.a(r0)
            java.util.HashMap<java.lang.String, Z1.b$b> r5 = r12.f27578b
            boolean r7 = r5.containsKey(r3)
            if (r7 == 0) goto Lf34
            r5.get(r3)
        Lf34:
            Z1.b$c r7 = new Z1.b$c
            r7.<init>()
            r7.f27575a = r0
            r7.f27576b = r2
            r5.put(r3, r7)
            goto Lfb6
        Lf42:
            java.lang.String r0 = "ids"
            boolean r2 = r7.N(r0)
            if (r2 == 0) goto Lf94
            Y1.c r0 = r7.B(r0)
            boolean r2 = r0 instanceof Y1.a
            if (r2 == 0) goto Lf74
            Y1.a r0 = (Y1.a) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5 = 0
        Lf5a:
            java.util.ArrayList<Y1.c> r7 = r0.f26592e
            int r7 = r7.size()
            if (r5 >= r7) goto Lf6e
            java.lang.String r7 = r0.J(r5)
            r2.add(r7)
            r20 = 1
            int r5 = r5 + 1
            goto Lf5a
        Lf6e:
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r0 = r12.f27579c
            r0.put(r3, r2)
            goto Lfb6
        Lf74:
            Y1.g r1 = new Y1.g
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "no array found for key <ids>, found ["
            r2.<init>(r3)
            java.lang.String r3 = r0.q()
            r2.append(r3)
            java.lang.String r3 = "] : "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0, r7)
            throw r1
        Lf94:
            java.lang.String r0 = "tag"
            boolean r2 = r7.N(r0)
            if (r2 == 0) goto Lfb6
            java.lang.String r0 = r7.K(r0)
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r1.f27599e
            boolean r5 = r2.containsKey(r0)
            if (r5 == 0) goto Lfaf
            java.lang.Object r0 = r2.get(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            goto Lfb1
        Lfaf:
            r0 = r22
        Lfb1:
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r2 = r12.f27579c
            r2.put(r3, r0)
        Lfb6:
            r0 = r16
            r2 = r18
            r5 = r24
            goto Le47
        Lfbe:
            r28 = r2
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r26 = r11
            r6 = r24
            r24 = r9
            boolean r2 = r0 instanceof Y1.f
            if (r2 == 0) goto Ldff
            Y1.f r0 = (Y1.f) r0
            java.util.ArrayList r2 = r0.O()
            java.util.Iterator r2 = r2.iterator()
        Lfdc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto Ldff
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            Y1.c r5 = r0.B(r3)
            java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> r7 = r12.f27579c
            boolean r8 = r7.containsKey(r3)
            if (r8 == 0) goto Lffb
            java.lang.Object r3 = r7.get(r3)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            goto Lffd
        Lffb:
            r3 = r22
        Lffd:
            if (r3 == 0) goto Lfdc
            boolean r7 = r5 instanceof Y1.f
            if (r7 == 0) goto Lfdc
            java.util.Iterator r3 = r3.iterator()
        L1007:
            boolean r7 = r3.hasNext()
            if (r7 == 0) goto Lfdc
            java.lang.Object r7 = r3.next()
            java.lang.String r7 = (java.lang.String) r7
            r8 = r5
            Y1.f r8 = (Y1.f) r8
            Z1.b.g(r1, r12, r7, r8)
            goto L1007
        L101a:
            r28 = r2
            r31 = r3
            r32 = r5
            r29 = r6
            r33 = r7
            r26 = r11
            r6 = r24
            r24 = r9
            boolean r2 = r0 instanceof Y1.a
            if (r2 == 0) goto Ldff
            Y1.a r0 = (Y1.a) r0
            r2 = 0
        L1031:
            java.util.ArrayList<Y1.c> r3 = r0.f26592e
            int r3 = r3.size()
            if (r2 >= r3) goto Ldff
            Y1.c r3 = r0.A(r2)
            boolean r5 = r3 instanceof Y1.a
            if (r5 == 0) goto L10f5
            Y1.a r3 = (Y1.a) r3
            java.util.ArrayList<Y1.c> r5 = r3.f26592e
            int r5 = r5.size()
            r7 = 1
            if (r5 <= r7) goto L10ed
            r7 = 0
            java.lang.String r5 = r3.J(r7)
            r5.getClass()
            java.lang.String r7 = "id"
            int r8 = r5.hashCode()
            switch(r8) {
                case -1785507558: goto L1099;
                case -1252464839: goto L1086;
                case -851656725: goto L1075;
                case 965681512: goto L1066;
                default: goto L105d;
            }
        L105d:
            r5 = r17
            r8 = r28
        L1061:
            r11 = r29
            r9 = r32
            goto L10a9
        L1066:
            r8 = r28
            boolean r5 = r5.equals(r8)
            if (r5 != 0) goto L106f
            goto L107d
        L106f:
            r11 = r29
            r9 = r32
            r5 = 3
            goto L10a9
        L1075:
            r8 = r28
            boolean r5 = r5.equals(r4)
            if (r5 != 0) goto L1080
        L107d:
            r5 = r17
            goto L1061
        L1080:
            r11 = r29
            r9 = r32
            r5 = 2
            goto L10a9
        L1086:
            r8 = r28
            r9 = r32
            boolean r5 = r5.equals(r9)
            if (r5 != 0) goto L1095
            r5 = r17
            r11 = r29
            goto L10a9
        L1095:
            r11 = r29
            r5 = 1
            goto L10a9
        L1099:
            r8 = r28
            r11 = r29
            r9 = r32
            boolean r5 = r5.equals(r11)
            if (r5 != 0) goto L10a8
            r5 = r17
            goto L10a9
        L10a8:
            r5 = 0
        L10a9:
            switch(r5) {
                case 0: goto L10d5;
                case 1: goto L10cf;
                case 2: goto L10c9;
                case 3: goto L10af;
                default: goto L10ac;
            }
        L10ac:
            r5 = 1
        L10ad:
            r13 = 0
            goto L10fc
        L10af:
            r5 = 1
            Y1.c r3 = r3.A(r5)
            boolean r5 = r3 instanceof Y1.f
            if (r5 != 0) goto L10b9
            goto L10c1
        L10b9:
            Y1.f r3 = (Y1.f) r3
            java.lang.String r5 = r3.M(r7)
            if (r5 != 0) goto L10c3
        L10c1:
            r13 = 0
            goto L10c7
        L10c3:
            r13 = 0
            Z1.b.f(r13, r1, r5, r3)
        L10c7:
            r5 = 1
            goto L10fc
        L10c9:
            r5 = 1
            r13 = 0
            Z1.b.b(r5, r1, r12, r3)
            goto L10fc
        L10cf:
            r5 = 1
            r13 = 0
            Z1.b.b(r13, r1, r12, r3)
            goto L10fc
        L10d5:
            r5 = 1
            r13 = 0
            Y1.c r3 = r3.A(r5)
            boolean r15 = r3 instanceof Y1.f
            if (r15 != 0) goto L10e0
            goto L10fc
        L10e0:
            Y1.f r3 = (Y1.f) r3
            java.lang.String r7 = r3.M(r7)
            if (r7 != 0) goto L10e9
            goto L10fc
        L10e9:
            Z1.b.f(r5, r1, r7, r3)
            goto L10fc
        L10ed:
            r5 = r7
            r8 = r28
            r11 = r29
            r9 = r32
            goto L10ad
        L10f5:
            r8 = r28
            r11 = r29
            r9 = r32
            goto L10ac
        L10fc:
            int r2 = r2 + r5
            r28 = r8
            r32 = r9
            r29 = r11
            goto L1031
        L1105:
            r13 = r36
            r2 = r8
            r5 = r9
            r9 = r24
            r3 = r31
            r7 = r33
            r8 = r6
            r6 = r11
            r11 = r26
            goto L40
        L1115:
            return
    }

    public final Y1.f b(U1.D r5) {
            r4 = this;
            java.lang.Object r5 = r5.a()
            java.lang.String r5 = r5.toString()
            Y1.f r4 = r4.f21797a
            Y1.c r0 = r4.I(r5)
            boolean r1 = r0 instanceof Y1.f
            if (r1 == 0) goto L15
            Y1.f r0 = (Y1.f) r0
            goto L16
        L15:
            r0 = 0
        L16:
            if (r0 != 0) goto L23
            Y1.f r0 = new Y1.f
            r1 = 0
            char[] r1 = new char[r1]
            r0.<init>(r1)
            r4.P(r5, r0)
        L23:
            Y1.c r0 = r4.B(r5)
            boolean r1 = r0 instanceof Y1.f
            if (r1 == 0) goto L2e
            Y1.f r0 = (Y1.f) r0
            return r0
        L2e:
            Y1.g r1 = new Y1.g
            java.lang.String r2 = "no object found for key <"
            java.lang.String r3 = ">, found ["
            java.lang.StringBuilder r5 = H.C1151a.h(r2, r5, r3)
            java.lang.String r2 = r0.q()
            r5.append(r2)
            java.lang.String r2 = "] : "
            r5.append(r2)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5, r4)
            throw r1
    }

    public final U1.j.a c(float r6) {
            r5 = this;
            U1.E r0 = new U1.E
            int r1 = r5.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.f r2 = r5.b(r0)
            java.lang.String r3 = "type"
            java.lang.String r4 = "hGuideline"
            r2.R(r3, r4)
            java.lang.String r3 = "end"
            r2.Q(r3, r6)
            r2 = 9
            r5.j(r2)
            int r6 = java.lang.Float.hashCode(r6)
            r5.j(r6)
            U1.j$a r5 = new U1.j$a
            r6 = 0
            r5.<init>(r1, r6, r0)
            return r5
    }

    public final U1.j.b d(float r6) {
            r5 = this;
            U1.E r0 = new U1.E
            int r1 = r5.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.f r2 = r5.b(r0)
            java.lang.String r3 = "type"
            java.lang.String r4 = "vGuideline"
            r2.R(r3, r4)
            java.lang.String r3 = "end"
            r2.Q(r3, r6)
            r2 = 5
            r5.j(r2)
            int r6 = java.lang.Float.hashCode(r6)
            r5.j(r6)
            U1.j$b r5 = new U1.j$b
            r6 = 0
            r5.<init>(r1, r6, r0)
            return r5
    }

    public final U1.j.b e(float r8) {
            r7 = this;
            U1.E r0 = new U1.E
            int r1 = r7.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.a r2 = new Y1.a
            r3 = 0
            char[] r4 = new char[r3]
            r2.<init>(r4)
            java.lang.String r4 = "start"
            Y1.h r4 = Y1.h.s(r4)
            r2.s(r4)
            Y1.e r4 = new Y1.e
            r4.<init>(r8)
            r2.s(r4)
            Y1.f r4 = r7.b(r0)
            java.lang.String r5 = "type"
            java.lang.String r6 = "vGuideline"
            r4.R(r5, r6)
            java.lang.String r5 = "percent"
            r4.P(r5, r2)
            r2 = 3
            r7.j(r2)
            int r8 = java.lang.Float.hashCode(r8)
            r7.j(r8)
            U1.j$b r7 = new U1.j$b
            r7.<init>(r1, r3, r0)
            return r7
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof U1.j
            if (r0 == 0) goto L13
            U1.j r2 = (U1.j) r2
            Y1.f r2 = r2.f21797a
            Y1.f r1 = r1.f21797a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final U1.j.b f(float r6) {
            r5 = this;
            U1.E r0 = new U1.E
            int r1 = r5.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.f r2 = r5.b(r0)
            java.lang.String r3 = "type"
            java.lang.String r4 = "vGuideline"
            r2.R(r3, r4)
            java.lang.String r3 = "start"
            r2.Q(r3, r6)
            r2 = 1
            r5.j(r2)
            int r6 = java.lang.Float.hashCode(r6)
            r5.j(r6)
            U1.j$b r5 = new U1.j$b
            r6 = 0
            r5.<init>(r1, r6, r0)
            return r5
    }

    public final U1.j.a g(float r6) {
            r5 = this;
            U1.E r0 = new U1.E
            int r1 = r5.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.f r2 = r5.b(r0)
            java.lang.String r3 = "type"
            java.lang.String r4 = "hGuideline"
            r2.R(r3, r4)
            java.lang.String r3 = "start"
            r2.Q(r3, r6)
            r2 = 7
            r5.j(r2)
            int r6 = java.lang.Float.hashCode(r6)
            r5.j(r6)
            U1.j$a r5 = new U1.j$a
            r6 = 0
            r5.<init>(r1, r6, r0)
            return r5
    }

    public final int h() {
            r2 = this;
            int r0 = r2.f21800d
            int r1 = r0 + 1
            r2.f21800d = r1
            return r0
    }

    public final int hashCode() {
            r0 = this;
            Y1.f r0 = r0.f21797a
            int r0 = r0.hashCode()
            return r0
    }

    public final U1.A i(U1.D[] r10, U1.C2421d r11) {
            r9 = this;
            U1.A r0 = new U1.A
            int r1 = r9.h()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.<init>(r1)
            Y1.a r1 = new Y1.a
            r2 = 0
            char[] r3 = new char[r2]
            r1.<init>(r3)
            int r3 = r10.length
            r4 = r2
        L17:
            if (r4 >= r3) goto L5e
            r5 = r10[r4]
            java.util.LinkedHashMap r6 = r5.f21759b
            kotlin.jvm.internal.H r7 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<U1.c> r8 = U1.C2420c.class
            vi.d r7 = r7.b(r8)
            java.lang.String r7 = r7.i()
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r6 instanceof U1.C2420c
            r8 = 0
            if (r7 != 0) goto L33
            r6 = r8
        L33:
            U1.c r6 = (U1.C2420c) r6
            if (r6 != 0) goto L49
            java.lang.Object r5 = r5.a()
            java.lang.String r5 = r5.toString()
            Y1.h r5 = Y1.h.s(r5)
            r1.s(r5)
            int r4 = r4 + 1
            goto L17
        L49:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.Object r10 = r5.a()
            java.lang.String r10 = r10.toString()
            Y1.h r10 = Y1.h.s(r10)
            r9.add(r10)
            throw r8
        L5e:
            Y1.a r3 = new Y1.a
            char[] r4 = new char[r2]
            r3.<init>(r4)
            java.lang.String r4 = r11.f21779a
            Y1.h r4 = Y1.h.s(r4)
            r3.s(r4)
            Y1.e r4 = new Y1.e
            java.lang.Float r5 = r11.f21780b
            if (r5 == 0) goto L79
            float r5 = r5.floatValue()
            goto L7b
        L79:
            r5 = 1056964608(0x3f000000, float:0.5)
        L7b:
            r4.<init>(r5)
            r3.s(r4)
            Y1.f r4 = r9.b(r0)
            java.lang.String r5 = "type"
            java.lang.String r6 = "hChain"
            r4.R(r5, r6)
            java.lang.String r5 = "contains"
            r4.P(r5, r1)
            java.lang.String r1 = "style"
            r4.P(r1, r3)
            r1 = 16
            r9.j(r1)
            int r1 = r10.length
        L9c:
            if (r2 >= r1) goto Laa
            r3 = r10[r2]
            int r3 = r3.hashCode()
            r9.j(r3)
            int r2 = r2 + 1
            goto L9c
        Laa:
            int r10 = r11.hashCode()
            r9.j(r10)
            return r0
    }

    public final void j(int r2) {
            r1 = this;
            int r0 = r1.f21798b
            int r0 = r0 * 1009
            int r0 = r0 + r2
            r2 = 1000000007(0x3b9aca07, float:0.0047237906)
            int r0 = r0 % r2
            r1.f21798b = r0
            return
    }
}
