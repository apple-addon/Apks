package Z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Z1.b.InterfaceC0309b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f27570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f27571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f27572c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f27573d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f27574e;

        @Override // Z1.b.InterfaceC0309b
        public final float value() {
                r2 = this;
                float r0 = r2.f27573d
                float r1 = r2.f27574e
                int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r1 < 0) goto Lb
                r1 = 1
                r2.f27570a = r1
            Lb:
                boolean r1 = r2.f27570a
                if (r1 != 0) goto L14
                r1 = 1065353216(0x3f800000, float:1.0)
                float r0 = r0 + r1
                r2.f27573d = r0
            L14:
                float r2 = r2.f27573d
                return r2
        }
    }

    /* JADX INFO: renamed from: Z1.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0309b {
        float value();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Z1.b.InterfaceC0309b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f27575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f27576b;

        @Override // Z1.b.InterfaceC0309b
        public final float value() {
                r2 = this;
                float r0 = r2.f27576b
                float r1 = r2.f27575a
                float r0 = r0 + r1
                r2.f27576b = r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.HashMap<java.lang.String, java.lang.Integer> f27577a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.HashMap<java.lang.String, Z1.b.InterfaceC0309b> f27578b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.util.HashMap<java.lang.String, java.util.ArrayList<java.lang.String>> f27579c;

        public final float a(Y1.c r3) {
                r2 = this;
                boolean r0 = r3 instanceof Y1.h
                if (r0 == 0) goto L30
                Y1.h r3 = (Y1.h) r3
                java.lang.String r3 = r3.f()
                java.util.HashMap<java.lang.String, Z1.b$b> r0 = r2.f27578b
                boolean r1 = r0.containsKey(r3)
                if (r1 == 0) goto L1d
                java.lang.Object r2 = r0.get(r3)
                Z1.b$b r2 = (Z1.b.InterfaceC0309b) r2
                float r2 = r2.value()
                return r2
            L1d:
                java.util.HashMap<java.lang.String, java.lang.Integer> r2 = r2.f27577a
                boolean r0 = r2.containsKey(r3)
                if (r0 == 0) goto L3b
                java.lang.Object r2 = r2.get(r3)
                java.lang.Integer r2 = (java.lang.Integer) r2
                float r2 = r2.floatValue()
                return r2
            L30:
                boolean r2 = r3 instanceof Y1.e
                if (r2 == 0) goto L3b
                Y1.e r3 = (Y1.e) r3
                float r2 = r3.g()
                return r2
            L3b:
                r2 = 0
                return r2
        }
    }

    public static void a(U1.G r23, Y1.f r24, Z1.a r25, Z1.b.d r26, java.lang.String r27) throws Y1.g {
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r6 = 10
            r7 = 8
            r8 = 5
            r10 = 4
            r4.getClass()
            r12 = 0
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r14 = 6
            r15 = 1
            java.lang.String r9 = "parent"
            r5 = -1
            int r16 = r4.hashCode()
            switch(r16) {
                case -1448775240: goto L150;
                case -1364013995: goto L144;
                case -1349088399: goto L138;
                case -1249320806: goto L12c;
                case -1249320805: goto L120;
                case -1249320804: goto L114;
                case -1225497657: goto L108;
                case -1225497656: goto Lfc;
                case -1225497655: goto Lef;
                case -1221029593: goto Le1;
                case -1068318794: goto Ld4;
                case -987906986: goto Lc6;
                case -987906985: goto Lb8;
                case -908189618: goto Laa;
                case -908189617: goto L9c;
                case -247669061: goto L8f;
                case -61505906: goto L82;
                case 92909918: goto L75;
                case 98116417: goto L68;
                case 111045711: goto L5b;
                case 113126854: goto L4e;
                case 398344448: goto L41;
                case 1404070310: goto L34;
                case 1941332754: goto L27;
                default: goto L24;
            }
        L24:
            r11 = r5
            goto L15b
        L27:
            java.lang.String r11 = "visibility"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L30
            goto L24
        L30:
            r11 = 23
            goto L15b
        L34:
            java.lang.String r11 = "centerHorizontally"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L3d
            goto L24
        L3d:
            r11 = 22
            goto L15b
        L41:
            java.lang.String r11 = "hWeight"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L4a
            goto L24
        L4a:
            r11 = 21
            goto L15b
        L4e:
            java.lang.String r11 = "width"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L57
            goto L24
        L57:
            r11 = 20
            goto L15b
        L5b:
            java.lang.String r11 = "vBias"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L64
            goto L24
        L64:
            r11 = 19
            goto L15b
        L68:
            java.lang.String r11 = "hBias"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L71
            goto L24
        L71:
            r11 = 18
            goto L15b
        L75:
            java.lang.String r11 = "alpha"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L7e
            goto L24
        L7e:
            r11 = 17
            goto L15b
        L82:
            java.lang.String r11 = "vWeight"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L8b
            goto L24
        L8b:
            r11 = 16
            goto L15b
        L8f:
            java.lang.String r11 = "hRtlBias"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L98
            goto L24
        L98:
            r11 = 15
            goto L15b
        L9c:
            java.lang.String r11 = "scaleY"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto La6
            goto L24
        La6:
            r11 = 14
            goto L15b
        Laa:
            java.lang.String r11 = "scaleX"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Lb4
            goto L24
        Lb4:
            r11 = 13
            goto L15b
        Lb8:
            java.lang.String r11 = "pivotY"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Lc2
            goto L24
        Lc2:
            r11 = 12
            goto L15b
        Lc6:
            java.lang.String r11 = "pivotX"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Ld0
            goto L24
        Ld0:
            r11 = 11
            goto L15b
        Ld4:
            java.lang.String r11 = "motion"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Lde
            goto L24
        Lde:
            r11 = r6
            goto L15b
        Le1:
            java.lang.String r11 = "height"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Leb
            goto L24
        Leb:
            r11 = 9
            goto L15b
        Lef:
            java.lang.String r11 = "translationZ"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto Lf9
            goto L24
        Lf9:
            r11 = r7
            goto L15b
        Lfc:
            java.lang.String r11 = "translationY"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L106
            goto L24
        L106:
            r11 = 7
            goto L15b
        L108:
            java.lang.String r11 = "translationX"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L112
            goto L24
        L112:
            r11 = r14
            goto L15b
        L114:
            java.lang.String r11 = "rotationZ"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L11e
            goto L24
        L11e:
            r11 = r8
            goto L15b
        L120:
            java.lang.String r11 = "rotationY"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L12a
            goto L24
        L12a:
            r11 = r10
            goto L15b
        L12c:
            java.lang.String r11 = "rotationX"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L136
            goto L24
        L136:
            r11 = 3
            goto L15b
        L138:
            java.lang.String r11 = "custom"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L142
            goto L24
        L142:
            r11 = 2
            goto L15b
        L144:
            java.lang.String r11 = "center"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L14e
            goto L24
        L14e:
            r11 = r15
            goto L15b
        L150:
            java.lang.String r11 = "centerVertically"
            boolean r11 = r4.equals(r11)
            if (r11 != 0) goto L15a
            goto L24
        L15a:
            r11 = r12
        L15b:
            switch(r11) {
                case 0: goto L499;
                case 1: goto L479;
                case 2: goto L3f6;
                case 3: goto L3eb;
                case 4: goto L3e0;
                case 5: goto L3d5;
                case 6: goto L3c4;
                case 7: goto L3b3;
                case 8: goto L3a2;
                case 9: goto L399;
                case 10: goto L23c;
                case 11: goto L231;
                case 12: goto L226;
                case 13: goto L21b;
                case 14: goto L210;
                case 15: goto L1fd;
                case 16: goto L1f2;
                case 17: goto L1e7;
                case 18: goto L1dc;
                case 19: goto L1d1;
                case 20: goto L1c8;
                case 21: goto L1bd;
                case 22: goto L1a3;
                case 23: goto L162;
                default: goto L15e;
            }
        L15e:
            c(r23, r24, r25, r26, r27)
            return
        L162:
            java.lang.String r0 = r1.K(r4)
            r0.getClass()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1901805651: goto L188;
                case 3178655: goto L17d;
                case 466743410: goto L172;
                default: goto L170;
            }
        L170:
            r11 = r5
            goto L192
        L172:
            java.lang.String r1 = "visible"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L17b
            goto L170
        L17b:
            r11 = 2
            goto L192
        L17d:
            java.lang.String r1 = "gone"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L186
            goto L170
        L186:
            r11 = r15
            goto L192
        L188:
            java.lang.String r1 = "invisible"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L191
            goto L170
        L191:
            r11 = r12
        L192:
            switch(r11) {
                case 0: goto L19d;
                case 1: goto L19a;
                case 2: goto L197;
                default: goto L195;
            }
        L195:
            goto L478
        L197:
            r2.f27517I = r12
            return
        L19a:
            r2.f27517I = r7
            return
        L19d:
            r2.f27517I = r10
            r0 = 0
            r2.f27514F = r0
            return
        L1a3:
            java.lang.String r1 = r1.K(r4)
            boolean r3 = r1.equals(r9)
            if (r3 == 0) goto L1b2
            Z1.a r0 = r0.b(r13)
            goto L1b6
        L1b2:
            Z1.a r0 = r0.b(r1)
        L1b6:
            r2.o(r0)
            r2.i(r0)
            return
        L1bd:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27545f = r0
            return
        L1c8:
            I3.W r3 = r0.f27595a
            Z1.c r0 = d(r1, r4, r0, r3)
            r2.f27544e0 = r0
            return
        L1d1:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27551i = r0
            return
        L1dc:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27549h = r0
            return
        L1e7:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27514F = r0
            return
        L1f2:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27547g = r0
            return
        L1fd:
            Y1.c r1 = r1.B(r4)
            float r1 = r3.a(r1)
            boolean r0 = r0.f27596b
            if (r0 != 0) goto L20d
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r0 - r1
        L20d:
            r2.f27549h = r1
            return
        L210:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27516H = r0
            return
        L21b:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27515G = r0
            return
        L226:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27567y = r0
            return
        L231:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27566x = r0
            return
        L23c:
            Y1.c r0 = r1.B(r4)
            boolean r1 = r0 instanceof Y1.f
            if (r1 != 0) goto L246
            goto L478
        L246:
            Y1.f r0 = (Y1.f) r0
            X1.p r1 = new X1.p
            r1.<init>()
            int[] r3 = new int[r6]
            r1.f25485a = r3
            int[] r3 = new int[r6]
            r1.f25486b = r3
            r1.f25487c = r12
            int[] r3 = new int[r6]
            r1.f25488d = r3
            float[] r3 = new float[r6]
            r1.f25489e = r3
            r1.f25490f = r12
            int[] r3 = new int[r8]
            r1.f25491g = r3
            java.lang.String[] r3 = new java.lang.String[r8]
            r1.f25492h = r3
            r1.f25493i = r12
            java.util.ArrayList r3 = r0.O()
            java.util.Iterator r3 = r3.iterator()
        L273:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L395
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            r4.getClass()
            int r6 = r4.hashCode()
            switch(r6) {
                case -1897525331: goto L2b7;
                case -1310311125: goto L2ac;
                case -1285003983: goto L2a1;
                case -791482387: goto L296;
                case -236944793: goto L28b;
                default: goto L289;
            }
        L289:
            r6 = r5
            goto L2c1
        L28b:
            java.lang.String r6 = "relativeTo"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L294
            goto L289
        L294:
            r6 = r10
            goto L2c1
        L296:
            java.lang.String r6 = "pathArc"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L29f
            goto L289
        L29f:
            r6 = 3
            goto L2c1
        L2a1:
            java.lang.String r6 = "quantize"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L2aa
            goto L289
        L2aa:
            r6 = 2
            goto L2c1
        L2ac:
            java.lang.String r6 = "easing"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L2b5
            goto L289
        L2b5:
            r6 = r15
            goto L2c1
        L2b7:
            java.lang.String r6 = "stagger"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L2c0
            goto L289
        L2c0:
            r6 = r12
        L2c1:
            switch(r6) {
                case 0: goto L389;
                case 1: goto L37d;
                case 2: goto L315;
                case 3: goto L2d1;
                case 4: goto L2c6;
                default: goto L2c4;
            }
        L2c4:
            goto L349
        L2c6:
            r6 = 605(0x25d, float:8.48E-43)
            java.lang.String r4 = r0.K(r4)
            r1.c(r6, r4)
            goto L349
        L2d1:
            java.lang.String r4 = r0.K(r4)
            java.lang.String r21 = "below"
            java.lang.String r22 = "above"
            java.lang.String r17 = "none"
            java.lang.String r18 = "startVertical"
            java.lang.String r19 = "startHorizontal"
            java.lang.String r20 = "flip"
            java.lang.String[] r6 = new java.lang.String[]{r17, r18, r19, r20, r21, r22}
            r7 = r12
        L2e6:
            if (r7 >= r14) goto L2f3
            r8 = r6[r7]
            boolean r8 = r8.equals(r4)
            if (r8 == 0) goto L2f1
            goto L2f4
        L2f1:
            int r7 = r7 + r15
            goto L2e6
        L2f3:
            r7 = r5
        L2f4:
            if (r7 != r5) goto L30f
            java.io.PrintStream r6 = java.lang.System.err
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "0 pathArc = '"
            r7.<init>(r8)
            r7.append(r4)
            java.lang.String r4 = "'"
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r6.println(r4)
            goto L349
        L30f:
            r4 = 607(0x25f, float:8.5E-43)
            r1.b(r4, r7)
            goto L349
        L315:
            Y1.c r6 = r0.B(r4)
            boolean r7 = r6 instanceof Y1.a
            r8 = 610(0x262, float:8.55E-43)
            if (r7 == 0) goto L34c
            Y1.a r6 = (Y1.a) r6
            java.util.ArrayList<Y1.c> r4 = r6.f26592e
            int r4 = r4.size()
            if (r4 <= 0) goto L349
            int r7 = r6.F(r12)
            r1.b(r8, r7)
            if (r4 <= r15) goto L349
            r7 = 611(0x263, float:8.56E-43)
            java.lang.String r8 = r6.J(r15)
            r1.c(r7, r8)
            r7 = 2
            if (r4 <= r7) goto L273
            r4 = 602(0x25a, float:8.44E-43)
            float r6 = r6.D(r7)
            r1.a(r6, r4)
            goto L273
        L349:
            r7 = 2
            goto L273
        L34c:
            r7 = 2
            Y1.c r6 = r0.B(r4)
            if (r6 == 0) goto L35c
            int r4 = r6.n()
            r1.b(r8, r4)
            goto L273
        L35c:
            Y1.g r1 = new Y1.g
            java.lang.String r2 = "no int found for key <"
            java.lang.String r3 = ">, found ["
            java.lang.StringBuilder r2 = H.C1151a.h(r2, r4, r3)
            java.lang.String r3 = r6.q()
            r2.append(r3)
            java.lang.String r3 = "] : "
            r2.append(r3)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2, r0)
            throw r1
        L37d:
            r7 = 2
            r6 = 603(0x25b, float:8.45E-43)
            java.lang.String r4 = r0.K(r4)
            r1.c(r6, r4)
            goto L273
        L389:
            r7 = 2
            r6 = 600(0x258, float:8.41E-43)
            float r4 = r0.E(r4)
            r1.a(r4, r6)
            goto L273
        L395:
            r2.getClass()
            return
        L399:
            I3.W r3 = r0.f27595a
            Z1.c r0 = d(r1, r4, r0, r3)
            r2.f27546f0 = r0
            return
        L3a2:
            Y1.c r1 = r1.B(r4)
            float r1 = r3.a(r1)
            I3.W r0 = r0.f27595a
            float r0 = r0.a(r1)
            r2.f27513E = r0
            return
        L3b3:
            Y1.c r1 = r1.B(r4)
            float r1 = r3.a(r1)
            I3.W r0 = r0.f27595a
            float r0 = r0.a(r1)
            r2.f27512D = r0
            return
        L3c4:
            Y1.c r1 = r1.B(r4)
            float r1 = r3.a(r1)
            I3.W r0 = r0.f27595a
            float r0 = r0.a(r1)
            r2.f27511C = r0
            return
        L3d5:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27510B = r0
            return
        L3e0:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27509A = r0
            return
        L3eb:
            Y1.c r0 = r1.B(r4)
            float r0 = r3.a(r0)
            r2.f27568z = r0
            return
        L3f6:
            Y1.c r0 = r1.I(r4)
            boolean r1 = r0 instanceof Y1.f
            if (r1 == 0) goto L401
            Y1.f r0 = (Y1.f) r0
            goto L402
        L401:
            r0 = 0
        L402:
            if (r0 != 0) goto L406
            goto L478
        L406:
            java.util.ArrayList r1 = r0.O()
            java.util.Iterator r1 = r1.iterator()
        L40e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L478
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            Y1.c r4 = r0.B(r3)
            boolean r5 = r4 instanceof Y1.e
            if (r5 == 0) goto L43d
            float r4 = r4.g()
            java.util.HashMap<java.lang.String, java.lang.Float> r5 = r2.f27554j0
            if (r5 != 0) goto L431
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            r2.f27554j0 = r5
        L431:
            java.util.HashMap<java.lang.String, java.lang.Float> r5 = r2.f27554j0
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r5.put(r3, r4)
        L43a:
            r5 = 16
            goto L40e
        L43d:
            boolean r5 = r4 instanceof Y1.h
            if (r5 == 0) goto L43a
            java.lang.String r4 = r4.f()
            java.lang.String r5 = "#"
            boolean r5 = r4.startsWith(r5)
            r6 = -1
            if (r5 == 0) goto L466
            java.lang.String r4 = r4.substring(r15)
            int r5 = r4.length()
            if (r5 != r14) goto L45f
            java.lang.String r5 = "FF"
            java.lang.String r4 = r5.concat(r4)
        L45f:
            r5 = 16
            long r8 = java.lang.Long.parseLong(r4, r5)
            goto L469
        L466:
            r5 = 16
            r8 = r6
        L469:
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 == 0) goto L40e
            int r4 = (int) r8
            java.util.HashMap<java.lang.String, java.lang.Integer> r6 = r2.f27552i0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6.put(r3, r4)
            goto L40e
        L478:
            return
        L479:
            java.lang.String r1 = r1.K(r4)
            boolean r3 = r1.equals(r9)
            if (r3 == 0) goto L488
            Z1.a r0 = r0.b(r13)
            goto L48c
        L488:
            Z1.a r0 = r0.b(r1)
        L48c:
            r2.o(r0)
            r2.i(r0)
            r2.p(r0)
            r2.e(r0)
            return
        L499:
            java.lang.String r1 = r1.K(r4)
            boolean r3 = r1.equals(r9)
            if (r3 == 0) goto L4a8
            Z1.a r0 = r0.b(r13)
            goto L4ac
        L4a8:
            Z1.a r0 = r0.b(r1)
        L4ac:
            r2.p(r0)
            r2.e(r0)
            return
    }

    public static void b(int r6, U1.G r7, Z1.b.d r8, Y1.a r9) throws Y1.g {
            r0 = 1
            if (r6 != 0) goto Lc
            Z1.f$d r6 = Z1.f.d.HORIZONTAL_CHAIN
            Z1.d r6 = r7.e(r6)
            a2.i r6 = (a2.i) r6
            goto L14
        Lc:
            Z1.f$d r6 = Z1.f.d.VERTICAL_CHAIN
            Z1.d r6 = r7.e(r6)
            a2.j r6 = (a2.j) r6
        L14:
            Y1.c r1 = r9.A(r0)
            boolean r2 = r1 instanceof Y1.a
            if (r2 == 0) goto Lba
            Y1.a r1 = (Y1.a) r1
            java.util.ArrayList<Y1.c> r2 = r1.f26592e
            int r2 = r2.size()
            if (r2 >= r0) goto L28
            goto Lba
        L28:
            r2 = 0
            r3 = r2
        L2a:
            java.util.ArrayList<Y1.c> r4 = r1.f26592e
            int r4 = r4.size()
            if (r3 >= r4) goto L3f
            java.lang.String r4 = r1.J(r3)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r6.q(r4)
            int r3 = r3 + r0
            goto L2a
        L3f:
            java.util.ArrayList<Y1.c> r1 = r9.f26592e
            int r1 = r1.size()
            r3 = 2
            if (r1 <= r3) goto Lba
            Y1.c r9 = r9.A(r3)
            boolean r1 = r9 instanceof Y1.f
            if (r1 != 0) goto L51
            goto Lba
        L51:
            Y1.f r9 = (Y1.f) r9
            java.util.ArrayList r1 = r9.O()
            java.util.Iterator r1 = r1.iterator()
        L5b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lba
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r3.getClass()
            java.lang.String r4 = "style"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L76
            c(r7, r9, r6, r8, r3)
            goto L5b
        L76:
            Y1.c r3 = r9.B(r3)
            boolean r4 = r3 instanceof Y1.a
            if (r4 == 0) goto L94
            r4 = r3
            Y1.a r4 = (Y1.a) r4
            java.util.ArrayList<Y1.c> r5 = r4.f26592e
            int r5 = r5.size()
            if (r5 <= r0) goto L94
            java.lang.String r3 = r4.J(r2)
            float r4 = r4.D(r0)
            r6.f28686n0 = r4
            goto L98
        L94:
            java.lang.String r3 = r3.f()
        L98:
            r3.getClass()
            java.lang.String r4 = "packed"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto Lb5
            java.lang.String r4 = "spread_inside"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto Lb0
            Z1.f$a r3 = Z1.f.a.SPREAD
            r6.f28692t0 = r3
            goto L5b
        Lb0:
            Z1.f$a r3 = Z1.f.a.SPREAD_INSIDE
            r6.f28692t0 = r3
            goto L5b
        Lb5:
            Z1.f$a r3 = Z1.f.a.PACKED
            r6.f28692t0 = r3
            goto L5b
        Lba:
            return
    }

    public static void c(U1.G r21, Y1.f r22, Z1.a r23, Z1.b.d r24, java.lang.String r25) throws Y1.g {
            r0 = r21
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r25
            java.lang.String r5 = "right"
            java.lang.String r7 = "start"
            java.lang.String r8 = "end"
            java.lang.String r10 = "top"
            java.lang.String r11 = "bottom"
            java.lang.String r12 = "baseline"
            r6 = 1
            boolean r13 = r0.f27596b
            Y1.c r9 = r1.I(r4)
            boolean r14 = r9 instanceof Y1.a
            r17 = 0
            if (r14 == 0) goto L26
            Y1.a r9 = (Y1.a) r9
            goto L28
        L26:
            r9 = r17
        L28:
            java.lang.String r14 = "parent"
            if (r9 == 0) goto L285
            java.util.ArrayList<Y1.c> r15 = r9.f26592e
            int r15 = r15.size()
            if (r15 <= r6) goto L285
            r15 = 0
            java.lang.String r1 = r9.J(r15)
            Y1.c r15 = r9.H(r6)
            r19 = r6
            boolean r6 = r15 instanceof Y1.h
            if (r6 == 0) goto L47
            java.lang.String r17 = r15.f()
        L47:
            r6 = r17
            java.util.ArrayList<Y1.c> r15 = r9.f26592e
            int r15 = r15.size()
            r17 = 0
            r20 = r13
            r13 = 2
            if (r15 <= r13) goto L65
            Y1.c r15 = r9.H(r13)
            float r13 = r3.a(r15)
            I3.W r15 = r0.f27595a
            float r13 = r15.a(r13)
            goto L67
        L65:
            r13 = r17
        L67:
            java.util.ArrayList<Y1.c> r15 = r9.f26592e
            int r15 = r15.size()
            r22 = r13
            r13 = 3
            if (r15 <= r13) goto L81
            Y1.c r15 = r9.H(r13)
            float r15 = r3.a(r15)
            I3.W r13 = r0.f27595a
            float r13 = r13.a(r15)
            goto L83
        L81:
            r13 = r17
        L83:
            boolean r14 = r1.equals(r14)
            if (r14 == 0) goto L94
            r18 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            Z1.a r1 = r0.b(r1)
            goto L98
        L94:
            Z1.a r1 = r0.b(r1)
        L98:
            r4.getClass()
            int r14 = r4.hashCode()
            switch(r14) {
                case -1720785339: goto Le8;
                case -1498085729: goto Ldc;
                case -1383228885: goto Ld3;
                case 100571: goto Lca;
                case 115029: goto Lc1;
                case 3317767: goto Lb6;
                case 108511772: goto Lad;
                case 109757538: goto La4;
                default: goto La2;
            }
        La2:
            r4 = -1
            goto Lf0
        La4:
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto Lab
            goto La2
        Lab:
            r4 = 7
            goto Lf0
        Lad:
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto Lb4
            goto La2
        Lb4:
            r4 = 6
            goto Lf0
        Lb6:
            java.lang.String r14 = "left"
            boolean r4 = r4.equals(r14)
            if (r4 != 0) goto Lbf
            goto La2
        Lbf:
            r4 = 5
            goto Lf0
        Lc1:
            boolean r4 = r4.equals(r10)
            if (r4 != 0) goto Lc8
            goto La2
        Lc8:
            r4 = 4
            goto Lf0
        Lca:
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto Ld1
            goto La2
        Ld1:
            r4 = 3
            goto Lf0
        Ld3:
            boolean r4 = r4.equals(r11)
            if (r4 != 0) goto Lda
            goto La2
        Lda:
            r4 = 2
            goto Lf0
        Ldc:
            java.lang.String r14 = "circular"
            boolean r4 = r4.equals(r14)
            if (r4 != 0) goto Le5
            goto La2
        Le5:
            r4 = r19
            goto Lf0
        Le8:
            boolean r4 = r4.equals(r12)
            if (r4 != 0) goto Lef
            goto La2
        Lef:
            r4 = 0
        Lf0:
            switch(r4) {
                case 0: goto L1c5;
                case 1: goto L193;
                case 2: goto L14d;
                case 3: goto L147;
                case 4: goto L105;
                case 5: goto L101;
                case 6: goto Lfd;
                case 7: goto Lf6;
                default: goto Lf3;
            }
        Lf3:
            r15 = 2
            goto L218
        Lf6:
            r0 = r19
            r3 = r20
        Lfa:
            r15 = 2
            goto L21a
        Lfd:
            r0 = r19
            r3 = 0
            goto Lfa
        L101:
            r0 = r19
            r3 = r0
            goto Lfa
        L105:
            r6.getClass()
            int r3 = r6.hashCode()
            switch(r3) {
                case -1720785339: goto L124;
                case -1383228885: goto L11a;
                case 115029: goto L111;
                default: goto L10f;
            }
        L10f:
            r15 = -1
            goto L12c
        L111:
            boolean r3 = r6.equals(r10)
            if (r3 != 0) goto L118
            goto L10f
        L118:
            r15 = 2
            goto L12c
        L11a:
            boolean r3 = r6.equals(r11)
            if (r3 != 0) goto L121
            goto L10f
        L121:
            r15 = r19
            goto L12c
        L124:
            boolean r3 = r6.equals(r12)
            if (r3 != 0) goto L12b
            goto L10f
        L12b:
            r15 = 0
        L12c:
            switch(r15) {
                case 0: goto L13b;
                case 1: goto L134;
                case 2: goto L130;
                default: goto L12f;
            }
        L12f:
            goto Lf3
        L130:
            r2.p(r1)
            goto Lf3
        L134:
            Z1.f$b r0 = Z1.f.b.TOP_TO_BOTTOM
            r2.f27542d0 = r0
            r2.f27527S = r1
            goto Lf3
        L13b:
            java.lang.Object r3 = r1.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.TOP_TO_BASELINE
            r2.f27542d0 = r0
            r2.f27528T = r1
            goto Lf3
        L147:
            r15 = r20 ^ 1
            r3 = r15
            r0 = r19
            goto Lfa
        L14d:
            r6.getClass()
            int r3 = r6.hashCode()
            switch(r3) {
                case -1720785339: goto L16c;
                case -1383228885: goto L162;
                case 115029: goto L159;
                default: goto L157;
            }
        L157:
            r15 = -1
            goto L174
        L159:
            boolean r3 = r6.equals(r10)
            if (r3 != 0) goto L160
            goto L157
        L160:
            r15 = 2
            goto L174
        L162:
            boolean r3 = r6.equals(r11)
            if (r3 != 0) goto L169
            goto L157
        L169:
            r15 = r19
            goto L174
        L16c:
            boolean r3 = r6.equals(r12)
            if (r3 != 0) goto L173
            goto L157
        L173:
            r15 = 0
        L174:
            switch(r15) {
                case 0: goto L186;
                case 1: goto L181;
                case 2: goto L179;
                default: goto L177;
            }
        L177:
            goto Lf3
        L179:
            Z1.f$b r0 = Z1.f.b.BOTTOM_TO_TOP
            r2.f27542d0 = r0
            r2.f27529U = r1
            goto Lf3
        L181:
            r2.e(r1)
            goto Lf3
        L186:
            java.lang.Object r3 = r1.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.BOTTOM_TO_BASELINE
            r2.f27542d0 = r0
            r2.f27531W = r1
            goto Lf3
        L193:
            r4 = r19
            Y1.c r10 = r9.A(r4)
            float r4 = r3.a(r10)
            java.util.ArrayList<Y1.c> r10 = r9.f26592e
            int r10 = r10.size()
            r15 = 2
            if (r10 <= r15) goto L1b4
            Y1.c r9 = r9.H(r15)
            float r3 = r3.a(r9)
            I3.W r0 = r0.f27595a
            float r17 = r0.a(r3)
        L1b4:
            r0 = r17
            java.lang.Object r3 = r2.j(r1)
            r2.f27536a0 = r3
            r2.f27538b0 = r4
            r2.f27540c0 = r0
            Z1.f$b r0 = Z1.f.b.CIRCULAR_CONSTRAINT
            r2.f27542d0 = r0
            goto L218
        L1c5:
            r15 = 2
            r6.getClass()
            int r3 = r6.hashCode()
            switch(r3) {
                case -1720785339: goto L1e4;
                case -1383228885: goto L1db;
                case 115029: goto L1d2;
                default: goto L1d0;
            }
        L1d0:
            r3 = -1
            goto L1ec
        L1d2:
            boolean r3 = r6.equals(r10)
            if (r3 != 0) goto L1d9
            goto L1d0
        L1d9:
            r3 = r15
            goto L1ec
        L1db:
            boolean r3 = r6.equals(r11)
            if (r3 != 0) goto L1e2
            goto L1d0
        L1e2:
            r3 = 1
            goto L1ec
        L1e4:
            boolean r3 = r6.equals(r12)
            if (r3 != 0) goto L1eb
            goto L1d0
        L1eb:
            r3 = 0
        L1ec:
            switch(r3) {
                case 0: goto L208;
                case 1: goto L1fc;
                case 2: goto L1f0;
                default: goto L1ef;
            }
        L1ef:
            goto L218
        L1f0:
            java.lang.Object r3 = r2.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.BASELINE_TO_TOP
            r2.f27542d0 = r0
            r2.f27533Y = r1
            goto L218
        L1fc:
            java.lang.Object r3 = r2.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.BASELINE_TO_BOTTOM
            r2.f27542d0 = r0
            r2.f27534Z = r1
            goto L218
        L208:
            java.lang.Object r3 = r2.f27535a
            r0.a(r3)
            java.lang.Object r3 = r1.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.BASELINE_TO_BASELINE
            r2.f27542d0 = r0
            r2.f27532X = r1
        L218:
            r0 = 0
            r3 = 1
        L21a:
            if (r0 == 0) goto L275
            r6.getClass()
            int r0 = r6.hashCode()
            switch(r0) {
                case 100571: goto L23d;
                case 108511772: goto L233;
                case 109757538: goto L229;
                default: goto L226;
            }
        L226:
            r16 = -1
            goto L246
        L229:
            boolean r0 = r6.equals(r7)
            if (r0 != 0) goto L230
            goto L226
        L230:
            r16 = r15
            goto L246
        L233:
            boolean r0 = r6.equals(r5)
            if (r0 != 0) goto L23a
            goto L226
        L23a:
            r16 = 1
            goto L246
        L23d:
            boolean r0 = r6.equals(r8)
            if (r0 != 0) goto L244
            goto L226
        L244:
            r16 = 0
        L246:
            switch(r16) {
                case 0: goto L250;
                case 1: goto L24e;
                case 2: goto L24b;
                default: goto L249;
            }
        L249:
            r15 = 1
            goto L254
        L24b:
            r15 = r20
            goto L254
        L24e:
            r15 = 0
            goto L254
        L250:
            r19 = 1
            r15 = r20 ^ 1
        L254:
            if (r3 == 0) goto L266
            if (r15 == 0) goto L25f
            Z1.f$b r0 = Z1.f.b.LEFT_TO_LEFT
            r2.f27542d0 = r0
            r2.f27518J = r1
            goto L275
        L25f:
            Z1.f$b r0 = Z1.f.b.LEFT_TO_RIGHT
            r2.f27542d0 = r0
            r2.f27519K = r1
            goto L275
        L266:
            if (r15 == 0) goto L26f
            Z1.f$b r0 = Z1.f.b.RIGHT_TO_LEFT
            r2.f27542d0 = r0
            r2.f27520L = r1
            goto L275
        L26f:
            Z1.f$b r0 = Z1.f.b.RIGHT_TO_RIGHT
            r2.f27542d0 = r0
            r2.f27521M = r1
        L275:
            java.lang.Float r0 = java.lang.Float.valueOf(r22)
            Z1.a r0 = r2.l(r0)
            java.lang.Float r1 = java.lang.Float.valueOf(r13)
            r0.n(r1)
            return
        L285:
            r19 = r6
            r20 = r13
            r15 = 2
            java.lang.String r1 = r1.M(r4)
            if (r1 == 0) goto L31d
            boolean r3 = r1.equals(r14)
            if (r3 == 0) goto L2a1
            r18 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r18)
            Z1.a r1 = r0.b(r1)
            goto L2a7
        L2a1:
            r18 = 0
            Z1.a r1 = r0.b(r1)
        L2a7:
            r4.getClass()
            int r3 = r4.hashCode()
            switch(r3) {
                case -1720785339: goto L2d8;
                case -1383228885: goto L2ce;
                case 100571: goto L2c5;
                case 115029: goto L2bc;
                case 109757538: goto L2b3;
                default: goto L2b1;
            }
        L2b1:
            r6 = -1
            goto L2e1
        L2b3:
            boolean r3 = r4.equals(r7)
            if (r3 != 0) goto L2ba
            goto L2b1
        L2ba:
            r6 = 4
            goto L2e1
        L2bc:
            boolean r3 = r4.equals(r10)
            if (r3 != 0) goto L2c3
            goto L2b1
        L2c3:
            r6 = 3
            goto L2e1
        L2c5:
            boolean r3 = r4.equals(r8)
            if (r3 != 0) goto L2cc
            goto L2b1
        L2cc:
            r6 = r15
            goto L2e1
        L2ce:
            boolean r3 = r4.equals(r11)
            if (r3 != 0) goto L2d5
            goto L2b1
        L2d5:
            r6 = r19
            goto L2e1
        L2d8:
            boolean r3 = r4.equals(r12)
            if (r3 != 0) goto L2df
            goto L2b1
        L2df:
            r6 = r18
        L2e1:
            switch(r6) {
                case 0: goto L30d;
                case 1: goto L309;
                case 2: goto L2f9;
                case 3: goto L2f5;
                case 4: goto L2e5;
                default: goto L2e4;
            }
        L2e4:
            goto L31d
        L2e5:
            if (r20 == 0) goto L2ee
            Z1.f$b r0 = Z1.f.b.LEFT_TO_LEFT
            r2.f27542d0 = r0
            r2.f27518J = r1
            return
        L2ee:
            Z1.f$b r0 = Z1.f.b.RIGHT_TO_RIGHT
            r2.f27542d0 = r0
            r2.f27521M = r1
            return
        L2f5:
            r2.p(r1)
            return
        L2f9:
            if (r20 == 0) goto L302
            Z1.f$b r0 = Z1.f.b.RIGHT_TO_RIGHT
            r2.f27542d0 = r0
            r2.f27521M = r1
            return
        L302:
            Z1.f$b r0 = Z1.f.b.LEFT_TO_LEFT
            r2.f27542d0 = r0
            r2.f27518J = r1
            return
        L309:
            r2.e(r1)
            return
        L30d:
            java.lang.Object r3 = r2.f27535a
            r0.a(r3)
            java.lang.Object r3 = r1.f27535a
            r0.a(r3)
            Z1.f$b r0 = Z1.f.b.BASELINE_TO_BASELINE
            r2.f27542d0 = r0
            r2.f27532X = r1
        L31d:
            return
    }

    public static Z1.c d(Y1.f r3, java.lang.String r4, U1.G r5, I3.W r6) throws Y1.g {
            Y1.c r0 = r3.B(r4)
            r1 = 0
            Z1.c r1 = Z1.c.b(r1)
            boolean r2 = r0 instanceof Y1.h
            if (r2 == 0) goto L16
            java.lang.String r3 = r0.f()
            Z1.c r3 = e(r3)
            return r3
        L16:
            boolean r2 = r0 instanceof Y1.e
            if (r2 == 0) goto L2f
            float r3 = r3.E(r4)
            float r3 = r6.a(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            int r3 = r5.c(r3)
            Z1.c r3 = Z1.c.b(r3)
            return r3
        L2f:
            boolean r3 = r0 instanceof Y1.f
            if (r3 == 0) goto La1
            Y1.f r0 = (Y1.f) r0
            java.lang.String r3 = "value"
            java.lang.String r3 = r0.M(r3)
            if (r3 == 0) goto L41
            Z1.c r1 = e(r3)
        L41:
            java.lang.String r3 = "min"
            Y1.c r3 = r0.I(r3)
            if (r3 == 0) goto L6b
            boolean r4 = r3 instanceof Y1.e
            if (r4 == 0) goto L64
            Y1.e r3 = (Y1.e) r3
            float r3 = r3.g()
            float r3 = r6.a(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            int r3 = r5.c(r3)
            if (r3 < 0) goto L6b
            r1.f27585a = r3
            goto L6b
        L64:
            boolean r3 = r3 instanceof Y1.h
            if (r3 == 0) goto L6b
            r3 = -2
            r1.f27585a = r3
        L6b:
            java.lang.String r3 = "max"
            Y1.c r3 = r0.I(r3)
            if (r3 == 0) goto La1
            boolean r4 = r3 instanceof Y1.e
            if (r4 == 0) goto L90
            Y1.e r3 = (Y1.e) r3
            float r3 = r3.g()
            float r3 = r6.a(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            int r3 = r5.c(r3)
            int r4 = r1.f27586b
            if (r4 < 0) goto La1
            r1.f27586b = r3
            return r1
        L90:
            boolean r3 = r3 instanceof Y1.h
            if (r3 == 0) goto La1
            java.lang.String r3 = Z1.c.f27581i
            boolean r4 = r1.f27591g
            if (r4 == 0) goto La1
            r1.f27590f = r3
            r3 = 2147483647(0x7fffffff, float:NaN)
            r1.f27586b = r3
        La1:
            return r1
    }

    public static Z1.c e(java.lang.String r7) {
            r0 = 1
            r1 = 0
            Z1.c r2 = Z1.c.b(r1)
            r7.getClass()
            java.lang.String r3 = Z1.c.f27582j
            java.lang.String r4 = Z1.c.f27581i
            r5 = -1
            int r6 = r7.hashCode()
            switch(r6) {
                case -1460244870: goto L37;
                case -995424086: goto L2c;
                case -895684237: goto L21;
                case 3657802: goto L16;
                default: goto L15;
            }
        L15:
            goto L41
        L16:
            java.lang.String r6 = "wrap"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L1f
            goto L41
        L1f:
            r5 = 3
            goto L41
        L21:
            java.lang.String r6 = "spread"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L2a
            goto L41
        L2a:
            r5 = 2
            goto L41
        L2c:
            java.lang.String r6 = "parent"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L35
            goto L41
        L35:
            r5 = r0
            goto L41
        L37:
            java.lang.String r6 = "preferWrap"
            boolean r6 = r7.equals(r6)
            if (r6 != 0) goto L40
            goto L41
        L40:
            r5 = r1
        L41:
            switch(r5) {
                case 0: goto L95;
                case 1: goto L8d;
                case 2: goto L88;
                case 3: goto L82;
                default: goto L44;
            }
        L44:
            java.lang.String r4 = "%"
            boolean r4 = r7.endsWith(r4)
            if (r4 == 0) goto L6b
            r2 = 37
            int r2 = r7.indexOf(r2)
            java.lang.String r7 = r7.substring(r1, r2)
            float r7 = java.lang.Float.parseFloat(r7)
            r2 = 1120403456(0x42c80000, float:100.0)
            float r7 = r7 / r2
            Z1.c r2 = new Z1.c
            java.lang.String r3 = Z1.c.l
            r2.<init>(r3)
            r2.f27587c = r7
            r2.f27591g = r0
            r2.f27586b = r1
            return r2
        L6b:
            java.lang.String r1 = ":"
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto L81
            Z1.c r1 = new Z1.c
            java.lang.String r2 = Z1.c.f27584m
            r1.<init>(r2)
            r1.f27589e = r7
            r1.f27590f = r3
            r1.f27591g = r0
            return r1
        L81:
            return r2
        L82:
            Z1.c r7 = new Z1.c
            r7.<init>(r4)
            return r7
        L88:
            Z1.c r7 = Z1.c.c(r3)
            return r7
        L8d:
            Z1.c r7 = new Z1.c
            java.lang.String r0 = Z1.c.f27583k
            r7.<init>(r0)
            return r7
        L95:
            Z1.c r7 = Z1.c.c(r4)
            return r7
    }

    public static void f(int r18, U1.G r19, java.lang.String r20, Y1.f r21) throws Y1.g {
            r0 = r19
            r1 = r20
            r2 = r21
            java.lang.String r3 = "start"
            java.lang.String r5 = "right"
            java.lang.String r7 = "left"
            java.lang.String r8 = "end"
            r9 = -1
            r10 = 0
            r11 = 1
            java.util.ArrayList r12 = r2.O()
            Z1.a r13 = r19.b(r20)
            if (r18 != 0) goto L1f
            r0.d(r10, r1)
            goto L22
        L1f:
            r0.d(r11, r1)
        L22:
            boolean r1 = r0.f27596b
            if (r1 != 0) goto L2b
            if (r18 != 0) goto L29
            goto L2b
        L29:
            r1 = r10
            goto L2c
        L2b:
            r1 = r11
        L2c:
            java.lang.Object r13 = r13.f27539c
            a2.h r13 = (a2.h) r13
            java.util.Iterator r12 = r12.iterator()
            r15 = r10
            r16 = r11
            r4 = 0
        L38:
            boolean r17 = r12.hasNext()
            if (r17 == 0) goto L128
            java.lang.Object r17 = r12.next()
            r6 = r17
            java.lang.String r6 = (java.lang.String) r6
            r6.getClass()
            int r17 = r6.hashCode()
            switch(r17) {
                case -678927291: goto L7b;
                case 100571: goto L71;
                case 3317767: goto L67;
                case 108511772: goto L5d;
                case 109757538: goto L53;
                default: goto L50;
            }
        L50:
            r17 = r9
            goto L86
        L53:
            boolean r17 = r6.equals(r3)
            if (r17 != 0) goto L5a
            goto L50
        L5a:
            r17 = 4
            goto L86
        L5d:
            boolean r17 = r6.equals(r5)
            if (r17 != 0) goto L64
            goto L50
        L64:
            r17 = 3
            goto L86
        L67:
            boolean r17 = r6.equals(r7)
            if (r17 != 0) goto L6e
            goto L50
        L6e:
            r17 = 2
            goto L86
        L71:
            boolean r17 = r6.equals(r8)
            if (r17 != 0) goto L78
            goto L50
        L78:
            r17 = r11
            goto L86
        L7b:
            java.lang.String r14 = "percent"
            boolean r14 = r6.equals(r14)
            if (r14 != 0) goto L84
            goto L50
        L84:
            r17 = r10
        L86:
            switch(r17) {
                case 0: goto Lbf;
                case 1: goto Lb1;
                case 2: goto La4;
                case 3: goto L97;
                case 4: goto L8a;
                default: goto L89;
            }
        L89:
            goto L38
        L8a:
            float r4 = r2.E(r6)
            I3.W r6 = r0.f27595a
            float r4 = r6.a(r4)
            r16 = r1
            goto L38
        L97:
            float r4 = r2.E(r6)
            I3.W r6 = r0.f27595a
            float r4 = r6.a(r4)
            r16 = r10
            goto L38
        La4:
            float r4 = r2.E(r6)
            I3.W r6 = r0.f27595a
            float r4 = r6.a(r4)
            r16 = r11
            goto L38
        Lb1:
            float r4 = r2.E(r6)
            I3.W r6 = r0.f27595a
            float r4 = r6.a(r4)
            r16 = r1 ^ 1
            goto L38
        Lbf:
            Y1.c r14 = r2.I(r6)
            boolean r15 = r14 instanceof Y1.a
            if (r15 == 0) goto Lca
            Y1.a r14 = (Y1.a) r14
            goto Lcb
        Lca:
            r14 = 0
        Lcb:
            if (r14 != 0) goto Ld6
            float r4 = r2.E(r6)
        Ld1:
            r15 = r11
            r16 = r15
            goto L38
        Ld6:
            java.util.ArrayList<Y1.c> r6 = r14.f26592e
            int r6 = r6.size()
            if (r6 <= r11) goto L119
            java.lang.String r4 = r14.J(r10)
            float r6 = r14.D(r11)
            r4.getClass()
            int r14 = r4.hashCode()
            switch(r14) {
                case 100571: goto L10d;
                case 3317767: goto L104;
                case 108511772: goto Lfb;
                case 109757538: goto Lf2;
                default: goto Lf0;
            }
        Lf0:
            r4 = r9
            goto L115
        Lf2:
            boolean r4 = r4.equals(r3)
            if (r4 != 0) goto Lf9
            goto Lf0
        Lf9:
            r4 = 3
            goto L115
        Lfb:
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L102
            goto Lf0
        L102:
            r4 = 2
            goto L115
        L104:
            boolean r4 = r4.equals(r7)
            if (r4 != 0) goto L10b
            goto Lf0
        L10b:
            r4 = r11
            goto L115
        L10d:
            boolean r4 = r4.equals(r8)
            if (r4 != 0) goto L114
            goto Lf0
        L114:
            r4 = r10
        L115:
            switch(r4) {
                case 0: goto L125;
                case 1: goto L123;
                case 2: goto L11f;
                case 3: goto L11c;
                default: goto L118;
            }
        L118:
            r4 = r6
        L119:
            r15 = r11
            goto L38
        L11c:
            r16 = r1
            goto L118
        L11f:
            r4 = r6
            r16 = r10
            goto L119
        L123:
            r4 = r6
            goto Ld1
        L125:
            r16 = r1 ^ 1
            goto L118
        L128:
            if (r15 == 0) goto L13d
            if (r16 == 0) goto L133
            r13.f28736d = r9
            r13.f28737e = r9
            r13.f28738f = r4
            return
        L133:
            r0 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r4
            r13.f28736d = r9
            r13.f28737e = r9
            r13.f28738f = r0
            return
        L13d:
            if (r16 == 0) goto L151
            java.lang.Float r0 = java.lang.Float.valueOf(r4)
            Z1.f r1 = r13.f28733a
            int r0 = r1.c(r0)
            r13.f28736d = r0
            r13.f28737e = r9
            r0 = 0
            r13.f28738f = r0
            return
        L151:
            r0 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            r13.f28736d = r9
            Z1.f r2 = r13.f28733a
            int r1 = r2.c(r1)
            r13.f28737e = r1
            r13.f28738f = r0
            return
    }

    public static void g(U1.G r2, Z1.b.d r3, java.lang.String r4, Y1.f r5) throws Y1.g {
            Z1.a r4 = r2.b(r4)
            Z1.c r0 = r4.f27544e0
            java.lang.String r1 = Z1.c.f27581i
            if (r0 != 0) goto L11
            Z1.c r0 = new Z1.c
            r0.<init>(r1)
            r4.f27544e0 = r0
        L11:
            Z1.c r0 = r4.f27546f0
            if (r0 != 0) goto L1c
            Z1.c r0 = new Z1.c
            r0.<init>(r1)
            r4.f27546f0 = r0
        L1c:
            java.util.ArrayList r0 = r5.O()
            java.util.Iterator r0 = r0.iterator()
        L24:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L34
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            a(r2, r5, r4, r3, r1)
            goto L24
        L34:
            return
    }
}
