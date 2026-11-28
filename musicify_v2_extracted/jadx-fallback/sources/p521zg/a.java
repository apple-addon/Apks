package p521zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Ck.q0 f87518a = null;

    /* JADX INFO: renamed from: zg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0924a<T> {
        T a(android.util.JsonReader r1) throws java.io.IOException;
    }

    static {
            Kg.d r0 = new Kg.d
            r0.<init>()
            yg.a r1 = p501yg.C6921a.f85288a
            r1.configure(r0)
            r1 = 1
            r0.f11017d = r1
            Ck.q0 r1 = new Ck.q0
            r1.<init>(r0)
            p521zg.a.f87518a = r1
            return
    }

    public static p501yg.s a(android.util.JsonReader r7) {
            r0 = 4
            r1 = 2
            r2 = 1
            yg.s$a r3 = new yg.s$a
            r3.<init>()
            r7.beginObject()
        Lb:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L9e
            java.lang.String r4 = r7.nextName()
            r4.getClass()
            r5 = -1
            int r6 = r4.hashCode()
            switch(r6) {
                case -1019779949: goto L4d;
                case -887523944: goto L42;
                case 3571: goto L37;
                case 3143036: goto L2c;
                case 2125650548: goto L21;
                default: goto L20;
            }
        L20:
            goto L57
        L21:
            java.lang.String r6 = "importance"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L2a
            goto L57
        L2a:
            r5 = r0
            goto L57
        L2c:
            java.lang.String r6 = "file"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L35
            goto L57
        L35:
            r5 = 3
            goto L57
        L37:
            java.lang.String r6 = "pc"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L40
            goto L57
        L40:
            r5 = r1
            goto L57
        L42:
            java.lang.String r6 = "symbol"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L4b
            goto L57
        L4b:
            r5 = r2
            goto L57
        L4d:
            java.lang.String r6 = "offset"
            boolean r4 = r4.equals(r6)
            if (r4 != 0) goto L56
            goto L57
        L56:
            r5 = 0
        L57:
            switch(r5) {
                case 0: goto L90;
                case 1: goto L7f;
                case 2: goto L72;
                case 3: goto L6b;
                case 4: goto L5e;
                default: goto L5a;
            }
        L5a:
            r7.skipValue()
            goto Lb
        L5e:
            int r4 = r7.nextInt()
            r3.f85589e = r4
            byte r4 = r3.f85590f
            r4 = r4 | r0
            byte r4 = (byte) r4
            r3.f85590f = r4
            goto Lb
        L6b:
            java.lang.String r4 = r7.nextString()
            r3.f85587c = r4
            goto Lb
        L72:
            long r4 = r7.nextLong()
            r3.f85585a = r4
            byte r4 = r3.f85590f
            r4 = r4 | r2
            byte r4 = (byte) r4
            r3.f85590f = r4
            goto Lb
        L7f:
            java.lang.String r4 = r7.nextString()
            if (r4 == 0) goto L88
            r3.f85586b = r4
            goto Lb
        L88:
            java.lang.NullPointerException r7 = new java.lang.NullPointerException
            java.lang.String r0 = "Null symbol"
            r7.<init>(r0)
            throw r7
        L90:
            long r4 = r7.nextLong()
            r3.f85588d = r4
            byte r4 = r3.f85590f
            r4 = r4 | r1
            byte r4 = (byte) r4
            r3.f85590f = r4
            goto Lb
        L9e:
            r7.endObject()
            yg.s r7 = r3.a()
            return r7
    }

    public static p501yg.C6925e b(android.util.JsonReader r4) {
            r4.beginObject()
            r0 = 0
            r1 = r0
        L5:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L44
            java.lang.String r2 = r4.nextName()
            r2.getClass()
            java.lang.String r3 = "key"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L35
            java.lang.String r3 = "value"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L26
            r4.skipValue()
            goto L5
        L26:
            java.lang.String r1 = r4.nextString()
            if (r1 == 0) goto L2d
            goto L5
        L2d:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "Null value"
            r4.<init>(r0)
            throw r4
        L35:
            java.lang.String r0 = r4.nextString()
            if (r0 == 0) goto L3c
            goto L5
        L3c:
            java.lang.NullPointerException r4 = new java.lang.NullPointerException
            java.lang.String r0 = "Null key"
            r4.<init>(r0)
            throw r4
        L44:
            r4.endObject()
            if (r0 == 0) goto L52
            if (r1 != 0) goto L4c
            goto L52
        L4c:
            yg.e r4 = new yg.e
            r4.<init>(r0, r1)
            return r4
        L52:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            if (r0 != 0) goto L5e
            java.lang.String r0 = " key"
            r4.append(r0)
        L5e:
            if (r1 != 0) goto L65
            java.lang.String r0 = " value"
            r4.append(r0)
        L65:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties:"
            java.lang.String r4 = A3.f.d(r1, r4)
            r0.<init>(r4)
            throw r0
    }

    public static p501yg.C6923c c(android.util.JsonReader r8) throws java.io.IOException {
            r0 = 8
            r1 = 4
            r2 = 2
            r3 = 1
            yg.c$a r4 = new yg.c$a
            r4.<init>()
            r8.beginObject()
        Ld:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L10d
            java.lang.String r5 = r8.nextName()
            r5.getClass()
            r6 = -1
            int r7 = r5.hashCode()
            switch(r7) {
                case -1516200806: goto L7e;
                case 110987: goto L73;
                case 111312: goto L68;
                case 113234: goto L5d;
                case 55126294: goto L52;
                case 202325402: goto L47;
                case 722137681: goto L3c;
                case 723857505: goto L31;
                case 2125650548: goto L24;
                default: goto L22;
            }
        L22:
            goto L88
        L24:
            java.lang.String r7 = "importance"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L2e
            goto L88
        L2e:
            r6 = r0
            goto L88
        L31:
            java.lang.String r7 = "traceFile"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L3a
            goto L88
        L3a:
            r6 = 7
            goto L88
        L3c:
            java.lang.String r7 = "reasonCode"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L45
            goto L88
        L45:
            r6 = 6
            goto L88
        L47:
            java.lang.String r7 = "processName"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L50
            goto L88
        L50:
            r6 = 5
            goto L88
        L52:
            java.lang.String r7 = "timestamp"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L5b
            goto L88
        L5b:
            r6 = r1
            goto L88
        L5d:
            java.lang.String r7 = "rss"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L66
            goto L88
        L66:
            r6 = 3
            goto L88
        L68:
            java.lang.String r7 = "pss"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L71
            goto L88
        L71:
            r6 = r2
            goto L88
        L73:
            java.lang.String r7 = "pid"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L7c
            goto L88
        L7c:
            r6 = r3
            goto L88
        L7e:
            java.lang.String r7 = "buildIdMappingForArch"
            boolean r5 = r5.equals(r7)
            if (r5 != 0) goto L87
            goto L88
        L87:
            r6 = 0
        L88:
            switch(r6) {
                case 0: goto L100;
                case 1: goto Lf2;
                case 2: goto Le4;
                case 3: goto Ld5;
                case 4: goto Lc6;
                case 5: goto Lb4;
                case 6: goto La6;
                case 7: goto L9e;
                case 8: goto L90;
                default: goto L8b;
            }
        L8b:
            r8.skipValue()
            goto Ld
        L90:
            int r5 = r8.nextInt()
            r4.f85468d = r5
            byte r5 = r4.f85474j
            r5 = r5 | r1
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        L9e:
            java.lang.String r5 = r8.nextString()
            r4.f85472h = r5
            goto Ld
        La6:
            int r5 = r8.nextInt()
            r4.f85467c = r5
            byte r5 = r4.f85474j
            r5 = r5 | r2
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        Lb4:
            java.lang.String r5 = r8.nextString()
            if (r5 == 0) goto Lbe
            r4.f85466b = r5
            goto Ld
        Lbe:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r0 = "Null processName"
            r8.<init>(r0)
            throw r8
        Lc6:
            long r5 = r8.nextLong()
            r4.f85471g = r5
            byte r5 = r4.f85474j
            r5 = r5 | 32
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        Ld5:
            long r5 = r8.nextLong()
            r4.f85470f = r5
            byte r5 = r4.f85474j
            r5 = r5 | 16
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        Le4:
            long r5 = r8.nextLong()
            r4.f85469e = r5
            byte r5 = r4.f85474j
            r5 = r5 | r0
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        Lf2:
            int r5 = r8.nextInt()
            r4.f85465a = r5
            byte r5 = r4.f85474j
            r5 = r5 | r3
            byte r5 = (byte) r5
            r4.f85474j = r5
            goto Ld
        L100:
            F9.f r5 = new F9.f
            r5.<init>()
            java.util.List r5 = d(r8, r5)
            r4.f85473i = r5
            goto Ld
        L10d:
            r8.endObject()
            yg.c r8 = r4.a()
            return r8
    }

    public static <T> java.util.List<T> d(android.util.JsonReader r2, p521zg.a.InterfaceC0924a<T> r3) throws java.io.IOException {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.beginArray()
        L8:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L16
            java.lang.Object r1 = r3.a(r2)
            r0.add(r1)
            goto L8
        L16:
            r2.endArray()
            java.util.List r2 = java.util.Collections.unmodifiableList(r0)
            return r2
    }

    public static p501yg.l e(android.util.JsonReader r29) throws java.io.IOException {
            r0 = r29
            r1 = 6
            r8 = 1
            yg.l$a r9 = new yg.l$a
            r9.<init>()
            r0.beginObject()
        Lc:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L47c
            java.lang.String r10 = r0.nextName()
            r10.getClass()
            r11 = 0
            int r12 = r10.hashCode()
            switch(r12) {
                case -1335157162: goto L5a;
                case -259312414: goto L4f;
                case 96801: goto L44;
                case 107332: goto L39;
                case 3575610: goto L2e;
                case 55126294: goto L23;
                default: goto L21;
            }
        L21:
            r10 = -1
            goto L64
        L23:
            java.lang.String r12 = "timestamp"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L2c
            goto L21
        L2c:
            r10 = 5
            goto L64
        L2e:
            java.lang.String r12 = "type"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L37
            goto L21
        L37:
            r10 = 4
            goto L64
        L39:
            java.lang.String r12 = "log"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L42
            goto L21
        L42:
            r10 = 3
            goto L64
        L44:
            java.lang.String r12 = "app"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L4d
            goto L21
        L4d:
            r10 = 2
            goto L64
        L4f:
            java.lang.String r12 = "rollouts"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L58
            goto L21
        L58:
            r10 = r8
            goto L64
        L5a:
            java.lang.String r12 = "device"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L63
            goto L21
        L63:
            r10 = 0
        L64:
            switch(r10) {
                case 0: goto L3b1;
                case 1: goto L366;
                case 2: goto Lcb;
                case 3: goto L8d;
                case 4: goto L7c;
                case 5: goto L6f;
                default: goto L67;
            }
        L67:
            r0.skipValue()
        L6a:
            r27 = 4
            r28 = 2
            goto Lc
        L6f:
            long r10 = r0.nextLong()
            r9.f85538a = r10
            byte r10 = r9.f85544g
            r10 = r10 | r8
            byte r10 = (byte) r10
            r9.f85544g = r10
            goto L6a
        L7c:
            java.lang.String r10 = r0.nextString()
            if (r10 == 0) goto L85
            r9.f85539b = r10
            goto L6a
        L85:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null type"
            r0.<init>(r1)
            throw r0
        L8d:
            r0.beginObject()
        L90:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto Lb6
            java.lang.String r10 = r0.nextName()
            java.lang.String r12 = "content"
            boolean r10 = r10.equals(r12)
            if (r10 == 0) goto Lb2
            java.lang.String r10 = r0.nextString()
            if (r10 == 0) goto Laa
            r11 = r10
            goto L90
        Laa:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null content"
            r0.<init>(r1)
            throw r0
        Lb2:
            r0.skipValue()
            goto L90
        Lb6:
            r0.endObject()
            if (r11 == 0) goto Lc3
            yg.v r10 = new yg.v
            r10.<init>(r11)
            r9.f85542e = r10
            goto L6a
        Lc3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties: content"
            r0.<init>(r1)
            throw r0
        Lcb:
            r0.beginObject()
            r13 = r11
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
            r18 = r17
            r10 = 0
            r19 = 0
        Lda:
            boolean r12 = r0.hasNext()
            java.lang.String r2 = "Missing required properties:"
            if (r12 == 0) goto L334
            java.lang.String r12 = r0.nextName()
            r12.getClass()
            int r20 = r12.hashCode()
            switch(r20) {
                case -1405314732: goto L134;
                case -1332194002: goto L129;
                case -1090974952: goto L11e;
                case -80231855: goto L113;
                case 555169704: goto L108;
                case 928737948: goto Lfd;
                case 1847730860: goto Lf2;
                default: goto Lf0;
            }
        Lf0:
            r3 = -1
            goto L13e
        Lf2:
            java.lang.String r3 = "currentProcessDetails"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto Lfb
            goto Lf0
        Lfb:
            r3 = r1
            goto L13e
        Lfd:
            java.lang.String r3 = "uiOrientation"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L106
            goto Lf0
        L106:
            r3 = 5
            goto L13e
        L108:
            java.lang.String r3 = "customAttributes"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L111
            goto Lf0
        L111:
            r3 = 4
            goto L13e
        L113:
            java.lang.String r3 = "internalKeys"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L11c
            goto Lf0
        L11c:
            r3 = 3
            goto L13e
        L11e:
            java.lang.String r3 = "execution"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L127
            goto Lf0
        L127:
            r3 = 2
            goto L13e
        L129:
            java.lang.String r3 = "background"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L132
            goto Lf0
        L132:
            r3 = r8
            goto L13e
        L134:
            java.lang.String r3 = "appProcessDetails"
            boolean r3 = r12.equals(r3)
            if (r3 != 0) goto L13d
            goto Lf0
        L13d:
            r3 = 0
        L13e:
            switch(r3) {
                case 0: goto L311;
                case 1: goto L303;
                case 2: goto L190;
                case 3: goto L172;
                case 4: goto L154;
                case 5: goto L14e;
                case 6: goto L149;
                default: goto L141;
            }
        L141:
            r0.skipValue()
        L144:
            r27 = 4
            r28 = 2
            goto Lda
        L149:
            yg.t r17 = g(r0)
            goto L144
        L14e:
            int r19 = r0.nextInt()
            byte r10 = (byte) r8
            goto L144
        L154:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.beginArray()
        L15c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L16a
            yg.e r3 = b(r0)
            r2.add(r3)
            goto L15c
        L16a:
            r0.endArray()
            java.util.List r14 = java.util.Collections.unmodifiableList(r2)
            goto L144
        L172:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.beginArray()
        L17a:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L188
            yg.e r3 = b(r0)
            r2.add(r3)
            goto L17a
        L188:
            r0.endArray()
            java.util.List r15 = java.util.Collections.unmodifiableList(r2)
            goto L144
        L190:
            r0.beginObject()
            r22 = r11
            r23 = r22
            r24 = r23
            r25 = r24
            r26 = r25
        L19d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2d1
            java.lang.String r3 = r0.nextName()
            r3.getClass()
            int r12 = r3.hashCode()
            switch(r12) {
                case -1375141843: goto L1df;
                case -1337936983: goto L1d4;
                case -902467928: goto L1c9;
                case 937615455: goto L1be;
                case 1481625679: goto L1b3;
                default: goto L1b1;
            }
        L1b1:
            r3 = -1
            goto L1e9
        L1b3:
            java.lang.String r12 = "exception"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L1bc
            goto L1b1
        L1bc:
            r3 = 4
            goto L1e9
        L1be:
            java.lang.String r12 = "binaries"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L1c7
            goto L1b1
        L1c7:
            r3 = 3
            goto L1e9
        L1c9:
            java.lang.String r12 = "signal"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L1d2
            goto L1b1
        L1d2:
            r3 = 2
            goto L1e9
        L1d4:
            java.lang.String r12 = "threads"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L1dd
            goto L1b1
        L1dd:
            r3 = r8
            goto L1e9
        L1df:
            java.lang.String r12 = "appExitInfo"
            boolean r3 = r3.equals(r12)
            if (r3 != 0) goto L1e8
            goto L1b1
        L1e8:
            r3 = 0
        L1e9:
            switch(r3) {
                case 0: goto L2c7;
                case 1: goto L2b8;
                case 2: goto L20d;
                case 3: goto L1f9;
                case 4: goto L1f4;
                default: goto L1ec;
            }
        L1ec:
            r0.skipValue()
        L1ef:
            r27 = 4
            r28 = 2
            goto L19d
        L1f4:
            yg.p r23 = f(r0)
            goto L1ef
        L1f9:
            F9.j r3 = new F9.j
            r3.<init>(r1)
            java.util.List r26 = d(r0, r3)
            if (r26 == 0) goto L205
            goto L1ef
        L205:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null binaries"
            r0.<init>(r1)
            throw r0
        L20d:
            r0.beginObject()
            r12 = 0
            r4 = r11
            r5 = r4
            r3 = 0
            r27 = 4
        L217:
            boolean r21 = r0.hasNext()
            if (r21 == 0) goto L27d
            r28 = 2
            java.lang.String r6 = r0.nextName()
            r6.getClass()
            int r21 = r6.hashCode()
            switch(r21) {
                case -1147692044: goto L246;
                case 3059181: goto L23b;
                case 3373707: goto L22f;
                default: goto L22d;
            }
        L22d:
            r6 = -1
            goto L250
        L22f:
            java.lang.String r7 = "name"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L238
            goto L22d
        L238:
            r6 = r28
            goto L250
        L23b:
            java.lang.String r7 = "code"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L244
            goto L22d
        L244:
            r6 = r8
            goto L250
        L246:
            java.lang.String r7 = "address"
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L24f
            goto L22d
        L24f:
            r6 = 0
        L250:
            switch(r6) {
                case 0: goto L275;
                case 1: goto L266;
                case 2: goto L257;
                default: goto L253;
            }
        L253:
            r0.skipValue()
            goto L217
        L257:
            java.lang.String r4 = r0.nextString()
            if (r4 == 0) goto L25e
            goto L217
        L25e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null name"
            r0.<init>(r1)
            throw r0
        L266:
            java.lang.String r5 = r0.nextString()
            if (r5 == 0) goto L26d
            goto L217
        L26d:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null code"
            r0.<init>(r1)
            throw r0
        L275:
            long r6 = r0.nextLong()
            r3 = r3 | r8
            byte r3 = (byte) r3
            r12 = r6
            goto L217
        L27d:
            r28 = 2
            r0.endObject()
            if (r3 != r8) goto L292
            if (r4 == 0) goto L292
            if (r5 != 0) goto L289
            goto L292
        L289:
            yg.q r3 = new yg.q
            r3.<init>(r4, r5, r12)
            r25 = r3
            goto L19d
        L292:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r4 != 0) goto L29e
            java.lang.String r1 = " name"
            r0.append(r1)
        L29e:
            if (r5 != 0) goto L2a5
            java.lang.String r1 = " code"
            r0.append(r1)
        L2a5:
            r1 = r3 & 1
            if (r1 != 0) goto L2ae
            java.lang.String r1 = " address"
            r0.append(r1)
        L2ae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
        L2b8:
            r27 = 4
            r28 = 2
            F9.i r3 = new F9.i
            r3.<init>()
            java.util.List r22 = d(r0, r3)
            goto L19d
        L2c7:
            r27 = 4
            r28 = 2
            yg.c r24 = c(r0)
            goto L19d
        L2d1:
            r27 = 4
            r28 = 2
            r0.endObject()
            if (r25 == 0) goto L2e6
            if (r26 != 0) goto L2dd
            goto L2e6
        L2dd:
            yg.n r21 = new yg.n
            r21.<init>(r22, r23, r24, r25, r26)
            r13 = r21
            goto Lda
        L2e6:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r25 != 0) goto L2f2
            java.lang.String r1 = " signal"
            r0.append(r1)
        L2f2:
            if (r26 != 0) goto L2f9
            java.lang.String r1 = " binaries"
            r0.append(r1)
        L2f9:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
        L303:
            r27 = 4
            r28 = 2
            boolean r2 = r0.nextBoolean()
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r2)
            goto Lda
        L311:
            r27 = 4
            r28 = 2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.beginArray()
        L31d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L32b
            yg.t r3 = g(r0)
            r2.add(r3)
            goto L31d
        L32b:
            r0.endArray()
            java.util.List r18 = java.util.Collections.unmodifiableList(r2)
            goto Lda
        L334:
            r27 = 4
            r28 = 2
            r0.endObject()
            if (r10 != r8) goto L349
            if (r13 != 0) goto L340
            goto L349
        L340:
            yg.m r12 = new yg.m
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r9.f85540c = r12
            goto Lc
        L349:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r13 != 0) goto L355
            java.lang.String r1 = " execution"
            r0.append(r1)
        L355:
            if (r10 != 0) goto L35c
            java.lang.String r1 = " uiOrientation"
            r0.append(r1)
        L35c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
        L366:
            r27 = 4
            r28 = 2
            r0.beginObject()
        L36d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L39b
            java.lang.String r2 = r0.nextName()
            r2.getClass()
            java.lang.String r3 = "assignments"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L386
            r0.skipValue()
            goto L36d
        L386:
            F9.h r2 = new F9.h
            r2.<init>(r1)
            java.util.List r2 = d(r0, r2)
            if (r2 == 0) goto L393
            r11 = r2
            goto L36d
        L393:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null rolloutAssignments"
            r0.<init>(r1)
            throw r0
        L39b:
            r0.endObject()
            if (r11 == 0) goto L3a9
            yg.y r2 = new yg.y
            r2.<init>(r11)
            r9.f85543f = r2
            goto Lc
        L3a9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties: rolloutAssignments"
            r0.<init>(r1)
            throw r0
        L3b1:
            r27 = 4
            r28 = 2
            yg.u$a r2 = new yg.u$a
            r2.<init>()
            r0.beginObject()
        L3bd:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L471
            java.lang.String r3 = r0.nextName()
            r3.getClass()
            int r4 = r3.hashCode()
            switch(r4) {
                case -1708606089: goto L40c;
                case -1455558134: goto L401;
                case -1439500848: goto L3f5;
                case 279795450: goto L3ea;
                case 976541947: goto L3de;
                case 1516795582: goto L3d3;
                default: goto L3d1;
            }
        L3d1:
            r3 = -1
            goto L416
        L3d3:
            java.lang.String r4 = "proximityOn"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3dc
            goto L3d1
        L3dc:
            r3 = 5
            goto L416
        L3de:
            java.lang.String r4 = "ramUsed"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3e7
            goto L3d1
        L3e7:
            r3 = r27
            goto L416
        L3ea:
            java.lang.String r4 = "diskUsed"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3f3
            goto L3d1
        L3f3:
            r3 = 3
            goto L416
        L3f5:
            java.lang.String r4 = "orientation"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L3fe
            goto L3d1
        L3fe:
            r3 = r28
            goto L416
        L401:
            java.lang.String r4 = "batteryVelocity"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L40a
            goto L3d1
        L40a:
            r3 = r8
            goto L416
        L40c:
            java.lang.String r4 = "batteryLevel"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L415
            goto L3d1
        L415:
            r3 = 0
        L416:
            switch(r3) {
                case 0: goto L465;
                case 1: goto L457;
                case 2: goto L448;
                case 3: goto L439;
                case 4: goto L42b;
                case 5: goto L41d;
                default: goto L419;
            }
        L419:
            r0.skipValue()
            goto L3bd
        L41d:
            boolean r3 = r0.nextBoolean()
            r2.f85608c = r3
            byte r3 = r2.f85612g
            r3 = r3 | 2
            byte r3 = (byte) r3
            r2.f85612g = r3
            goto L3bd
        L42b:
            long r3 = r0.nextLong()
            r2.f85610e = r3
            byte r3 = r2.f85612g
            r3 = r3 | 8
            byte r3 = (byte) r3
            r2.f85612g = r3
            goto L3bd
        L439:
            long r3 = r0.nextLong()
            r2.f85611f = r3
            byte r3 = r2.f85612g
            r3 = r3 | 16
            byte r3 = (byte) r3
            r2.f85612g = r3
            goto L3bd
        L448:
            int r3 = r0.nextInt()
            r2.f85609d = r3
            byte r3 = r2.f85612g
            r3 = r3 | 4
            byte r3 = (byte) r3
            r2.f85612g = r3
            goto L3bd
        L457:
            int r3 = r0.nextInt()
            r2.f85607b = r3
            byte r3 = r2.f85612g
            r3 = r3 | r8
            byte r3 = (byte) r3
            r2.f85612g = r3
            goto L3bd
        L465:
            double r3 = r0.nextDouble()
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            r2.f85606a = r3
            goto L3bd
        L471:
            r0.endObject()
            yg.u r2 = r2.a()
            r9.f85541d = r2
            goto Lc
        L47c:
            r0.endObject()
            yg.l r0 = r9.a()
            return r0
    }

    public static p501yg.p f(android.util.JsonReader r11) throws java.io.IOException {
            r0 = 0
            r1 = 1
            r11.beginObject()
            r2 = 0
            r8 = r0
            r4 = r2
            r5 = r4
            r6 = r5
            r7 = r6
            r2 = r8
        Lc:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto L9a
            java.lang.String r3 = r11.nextName()
            r3.getClass()
            r9 = -1
            int r10 = r3.hashCode()
            switch(r10) {
                case -1266514778: goto L4e;
                case -934964668: goto L43;
                case 3575610: goto L38;
                case 91997906: goto L2d;
                case 581754413: goto L22;
                default: goto L21;
            }
        L21:
            goto L58
        L22:
            java.lang.String r10 = "overflowCount"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L2b
            goto L58
        L2b:
            r9 = 4
            goto L58
        L2d:
            java.lang.String r10 = "causedBy"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L36
            goto L58
        L36:
            r9 = 3
            goto L58
        L38:
            java.lang.String r10 = "type"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L41
            goto L58
        L41:
            r9 = 2
            goto L58
        L43:
            java.lang.String r10 = "reason"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L4c
            goto L58
        L4c:
            r9 = r1
            goto L58
        L4e:
            java.lang.String r10 = "frames"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L57
            goto L58
        L57:
            r9 = r0
        L58:
            switch(r9) {
                case 0: goto L82;
                case 1: goto L7c;
                case 2: goto L6c;
                case 3: goto L66;
                case 4: goto L5f;
                default: goto L5b;
            }
        L5b:
            r11.skipValue()
            goto Lc
        L5f:
            int r8 = r11.nextInt()
            r2 = r2 | r1
            byte r2 = (byte) r2
            goto Lc
        L66:
            yg.p r3 = f(r11)
            r7 = r3
            goto Lc
        L6c:
            java.lang.String r3 = r11.nextString()
            if (r3 == 0) goto L74
            r4 = r3
            goto Lc
        L74:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException
            java.lang.String r0 = "Null type"
            r11.<init>(r0)
            throw r11
        L7c:
            java.lang.String r3 = r11.nextString()
            r5 = r3
            goto Lc
        L82:
            F9.k r3 = new F9.k
            r6 = 10
            r3.<init>(r6)
            java.util.List r3 = d(r11, r3)
            if (r3 == 0) goto L92
            r6 = r3
            goto Lc
        L92:
            java.lang.NullPointerException r11 = new java.lang.NullPointerException
            java.lang.String r0 = "Null frames"
            r11.<init>(r0)
            throw r11
        L9a:
            r11.endObject()
            if (r2 != r1) goto Laa
            if (r4 == 0) goto Laa
            if (r6 != 0) goto La4
            goto Laa
        La4:
            yg.p r3 = new yg.p
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        Laa:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            if (r4 != 0) goto Lb6
            java.lang.String r0 = " type"
            r11.append(r0)
        Lb6:
            if (r6 != 0) goto Lbd
            java.lang.String r0 = " frames"
            r11.append(r0)
        Lbd:
            r0 = r2 & 1
            if (r0 != 0) goto Lc6
            java.lang.String r0 = " overflowCount"
            r11.append(r0)
        Lc6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties:"
            java.lang.String r11 = A3.f.d(r1, r11)
            r0.<init>(r11)
            throw r0
    }

    public static p501yg.t g(android.util.JsonReader r6) throws java.io.IOException {
            r0 = 2
            r1 = 1
            yg.t$a r2 = new yg.t$a
            r2.<init>()
            r6.beginObject()
        La:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L8c
            java.lang.String r3 = r6.nextName()
            r3.getClass()
            r4 = -1
            int r5 = r3.hashCode()
            switch(r5) {
                case 110987: goto L41;
                case 202325402: goto L36;
                case 1694598382: goto L2b;
                case 2125650548: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L4b
        L20:
            java.lang.String r5 = "importance"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L29
            goto L4b
        L29:
            r4 = 3
            goto L4b
        L2b:
            java.lang.String r5 = "defaultProcess"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L34
            goto L4b
        L34:
            r4 = r0
            goto L4b
        L36:
            java.lang.String r5 = "processName"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L3f
            goto L4b
        L3f:
            r4 = r1
            goto L4b
        L41:
            java.lang.String r5 = "pid"
            boolean r3 = r3.equals(r5)
            if (r3 != 0) goto L4a
            goto L4b
        L4a:
            r4 = 0
        L4b:
            switch(r4) {
                case 0: goto L7e;
                case 1: goto L6d;
                case 2: goto L5f;
                case 3: goto L52;
                default: goto L4e;
            }
        L4e:
            r6.skipValue()
            goto La
        L52:
            int r3 = r6.nextInt()
            r2.f85597c = r3
            byte r3 = r2.f85599e
            r3 = r3 | r0
            byte r3 = (byte) r3
            r2.f85599e = r3
            goto La
        L5f:
            boolean r3 = r6.nextBoolean()
            r2.f85598d = r3
            byte r3 = r2.f85599e
            r3 = r3 | 4
            byte r3 = (byte) r3
            r2.f85599e = r3
            goto La
        L6d:
            java.lang.String r3 = r6.nextString()
            if (r3 == 0) goto L76
            r2.f85595a = r3
            goto La
        L76:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r0 = "Null processName"
            r6.<init>(r0)
            throw r6
        L7e:
            int r3 = r6.nextInt()
            r2.f85596b = r3
            byte r3 = r2.f85599e
            r3 = r3 | r1
            byte r3 = (byte) r3
            r2.f85599e = r3
            goto La
        L8c:
            r6.endObject()
            yg.t r6 = r2.a()
            return r6
    }

    public static p501yg.C6922b h(android.util.JsonReader r32) throws java.io.IOException {
            java.lang.String r0 = "version"
            java.lang.String r3 = "displayVersion"
            java.lang.String r4 = "platform"
            java.lang.String r5 = "installationUuid"
            java.lang.String r6 = "buildVersion"
            java.lang.String r7 = "appQualitySessionId"
            java.lang.String r8 = "identifier"
            r9 = 9
            r16 = -1
            r1 = 2
            r2 = 0
            r17 = 1
            java.nio.charset.Charset r18 = p501yg.F.f85287a
            yg.b$a r10 = new yg.b$a
            r10.<init>()
            r32.beginObject()
        L20:
            boolean r19 = r32.hasNext()
            if (r19 == 0) goto L5d2
            java.lang.String r11 = r32.nextName()
            r11.getClass()
            r20 = 8
            java.lang.String r12 = "Null buildVersion"
            r21 = 0
            int r22 = r11.hashCode()
            switch(r22) {
                case -2118372775: goto Lb5;
                case -1962630338: goto La9;
                case -1907185581: goto La0;
                case -1375141843: goto L95;
                case -911706486: goto L8c;
                case -401988390: goto L81;
                case 344431858: goto L76;
                case 719853845: goto L6d;
                case 1047652060: goto L60;
                case 1874684019: goto L56;
                case 1975623094: goto L4b;
                case 1984987798: goto L3e;
                default: goto L3a;
            }
        L3a:
            r11 = r16
            goto Lc0
        L3e:
            java.lang.String r13 = "session"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L47
            goto L3a
        L47:
            r11 = 11
            goto Lc0
        L4b:
            boolean r11 = r11.equals(r3)
            if (r11 != 0) goto L52
            goto L3a
        L52:
            r11 = 10
            goto Lc0
        L56:
            boolean r11 = r11.equals(r4)
            if (r11 != 0) goto L5d
            goto L3a
        L5d:
            r11 = r9
            goto Lc0
        L60:
            java.lang.String r13 = "firebaseInstallationId"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L69
            goto L3a
        L69:
            r11 = r20
            goto Lc0
        L6d:
            boolean r11 = r11.equals(r5)
            if (r11 != 0) goto L74
            goto L3a
        L74:
            r11 = 7
            goto Lc0
        L76:
            java.lang.String r13 = "gmpAppId"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L7f
            goto L3a
        L7f:
            r11 = 6
            goto Lc0
        L81:
            java.lang.String r13 = "firebaseAuthenticationToken"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L8a
            goto L3a
        L8a:
            r11 = 5
            goto Lc0
        L8c:
            boolean r11 = r11.equals(r6)
            if (r11 != 0) goto L93
            goto L3a
        L93:
            r11 = 4
            goto Lc0
        L95:
            java.lang.String r13 = "appExitInfo"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L9e
            goto L3a
        L9e:
            r11 = 3
            goto Lc0
        La0:
            boolean r11 = r11.equals(r7)
            if (r11 != 0) goto La7
            goto L3a
        La7:
            r11 = r1
            goto Lc0
        La9:
            java.lang.String r13 = "sdkVersion"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto Lb2
            goto L3a
        Lb2:
            r11 = r17
            goto Lc0
        Lb5:
            java.lang.String r13 = "ndkPayload"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto Lbf
            goto L3a
        Lbf:
            r11 = r2
        Lc0:
            switch(r11) {
                case 0: goto L573;
                case 1: goto L55f;
                case 2: goto L555;
                case 3: goto L54b;
                case 4: goto L539;
                case 5: goto L52f;
                case 6: goto L51b;
                case 7: goto L507;
                case 8: goto L4fd;
                case 9: goto L4ec;
                case 10: goto L4d8;
                case 11: goto Lcc;
                default: goto Lc3;
            }
        Lc3:
            r32.skipValue()
            r23 = 4
        Lc8:
            r12 = r32
            goto L5c7
        Lcc:
            yg.h$a r11 = new yg.h$a
            r11.<init>()
            r11.f85500f = r2
            byte r13 = r11.f85506m
            r13 = r13 | r1
            byte r13 = (byte) r13
            r11.f85506m = r13
            r32.beginObject()
        Ldc:
            boolean r13 = r32.hasNext()
            if (r13 == 0) goto L4cb
            java.lang.String r13 = r32.nextName()
            r13.getClass()
            java.lang.String r2 = "Null version"
            r23 = 4
            java.lang.String r14 = "Null identifier"
            int r24 = r13.hashCode()
            switch(r24) {
                case -2128794476: goto L178;
                case -1907185581: goto L16e;
                case -1618432855: goto L165;
                case -1606742899: goto L15a;
                case -1335157162: goto L14e;
                case -1291329255: goto L143;
                case 3556: goto L138;
                case 96801: goto L12d;
                case 3599307: goto L120;
                case 286956243: goto L114;
                case 1025385094: goto L107;
                case 2047016109: goto Lfa;
                default: goto Lf6;
            }
        Lf6:
            r13 = r16
            goto L183
        Lfa:
            java.lang.String r15 = "generatorType"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L103
            goto Lf6
        L103:
            r13 = 11
            goto L183
        L107:
            java.lang.String r15 = "crashed"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L110
            goto Lf6
        L110:
            r13 = 10
            goto L183
        L114:
            java.lang.String r15 = "generator"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L11d
            goto Lf6
        L11d:
            r13 = r9
            goto L183
        L120:
            java.lang.String r15 = "user"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L129
            goto Lf6
        L129:
            r13 = r20
            goto L183
        L12d:
            java.lang.String r15 = "app"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L136
            goto Lf6
        L136:
            r13 = 7
            goto L183
        L138:
            java.lang.String r15 = "os"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L141
            goto Lf6
        L141:
            r13 = 6
            goto L183
        L143:
            java.lang.String r15 = "events"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L14c
            goto Lf6
        L14c:
            r13 = 5
            goto L183
        L14e:
            java.lang.String r15 = "device"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L157
            goto Lf6
        L157:
            r13 = r23
            goto L183
        L15a:
            java.lang.String r15 = "endedAt"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L163
            goto Lf6
        L163:
            r13 = 3
            goto L183
        L165:
            boolean r13 = r13.equals(r8)
            if (r13 != 0) goto L16c
            goto Lf6
        L16c:
            r13 = r1
            goto L183
        L16e:
            boolean r13 = r13.equals(r7)
            if (r13 != 0) goto L175
            goto Lf6
        L175:
            r13 = r17
            goto L183
        L178:
            java.lang.String r15 = "startedAt"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L182
            goto Lf6
        L182:
            r13 = 0
        L183:
            switch(r13) {
                case 0: goto L4bb;
                case 1: goto L4b4;
                case 2: goto L4a2;
                case 3: goto L497;
                case 4: goto L370;
                case 5: goto L34f;
                case 6: goto L2bf;
                case 7: goto L1f6;
                case 8: goto L1ba;
                case 9: goto L1a8;
                case 10: goto L19a;
                case 11: goto L18b;
                default: goto L186;
            }
        L186:
            r32.skipValue()
            goto L4c8
        L18b:
            int r2 = r32.nextInt()
            r11.l = r2
            byte r2 = r11.f85506m
            r2 = r2 | 4
            byte r2 = (byte) r2
            r11.f85506m = r2
            goto L4c8
        L19a:
            boolean r2 = r32.nextBoolean()
            r11.f85500f = r2
            byte r2 = r11.f85506m
            r2 = r2 | r1
            byte r2 = (byte) r2
            r11.f85506m = r2
            goto L4c8
        L1a8:
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L1b2
            r11.f85495a = r2
            goto L4c8
        L1b2:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null generator"
            r0.<init>(r1)
            throw r0
        L1ba:
            r32.beginObject()
            r2 = r21
        L1bf:
            boolean r13 = r32.hasNext()
            if (r13 == 0) goto L1e0
            java.lang.String r13 = r32.nextName()
            boolean r13 = r13.equals(r8)
            if (r13 == 0) goto L1dc
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L1d6
            goto L1bf
        L1d6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L1dc:
            r32.skipValue()
            goto L1bf
        L1e0:
            r32.endObject()
            if (r2 == 0) goto L1ee
            yg.A r13 = new yg.A
            r13.<init>(r2)
            r11.f85502h = r13
            goto L4c8
        L1ee:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties: identifier"
            r0.<init>(r1)
            throw r0
        L1f6:
            r32.beginObject()
            r26 = r21
            r27 = r26
            r28 = r27
            r29 = r28
            r30 = r29
            r31 = r30
        L205:
            boolean r13 = r32.hasNext()
            if (r13 == 0) goto L28d
            java.lang.String r13 = r32.nextName()
            r13.getClass()
            int r15 = r13.hashCode()
            switch(r15) {
                case -1618432855: goto L24f;
                case -519438642: goto L243;
                case 213652010: goto L238;
                case 351608024: goto L22f;
                case 719853845: goto L225;
                case 1975623094: goto L21c;
                default: goto L219;
            }
        L219:
            r13 = r16
            goto L257
        L21c:
            boolean r13 = r13.equals(r3)
            if (r13 != 0) goto L223
            goto L219
        L223:
            r13 = 5
            goto L257
        L225:
            boolean r13 = r13.equals(r5)
            if (r13 != 0) goto L22c
            goto L219
        L22c:
            r13 = r23
            goto L257
        L22f:
            boolean r13 = r13.equals(r0)
            if (r13 != 0) goto L236
            goto L219
        L236:
            r13 = 3
            goto L257
        L238:
            java.lang.String r15 = "developmentPlatformVersion"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L241
            goto L219
        L241:
            r13 = r1
            goto L257
        L243:
            java.lang.String r15 = "developmentPlatform"
            boolean r13 = r13.equals(r15)
            if (r13 != 0) goto L24c
            goto L219
        L24c:
            r13 = r17
            goto L257
        L24f:
            boolean r13 = r13.equals(r8)
            if (r13 != 0) goto L256
            goto L219
        L256:
            r13 = 0
        L257:
            switch(r13) {
                case 0: goto L27f;
                case 1: goto L27a;
                case 2: goto L275;
                case 3: goto L268;
                case 4: goto L263;
                case 5: goto L25e;
                default: goto L25a;
            }
        L25a:
            r32.skipValue()
            goto L205
        L25e:
            java.lang.String r28 = r32.nextString()
            goto L205
        L263:
            java.lang.String r29 = r32.nextString()
            goto L205
        L268:
            java.lang.String r27 = r32.nextString()
            if (r27 == 0) goto L26f
            goto L205
        L26f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r2)
            throw r0
        L275:
            java.lang.String r31 = r32.nextString()
            goto L205
        L27a:
            java.lang.String r30 = r32.nextString()
            goto L205
        L27f:
            java.lang.String r26 = r32.nextString()
            if (r26 == 0) goto L287
            goto L205
        L287:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r14)
            throw r0
        L28d:
            r32.endObject()
            if (r26 == 0) goto L2a0
            if (r27 != 0) goto L295
            goto L2a0
        L295:
            yg.i r25 = new yg.i
            r25.<init>(r26, r27, r28, r29, r30, r31)
            r2 = r25
            r11.f85501g = r2
            goto L4c8
        L2a0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r26 != 0) goto L2ac
            java.lang.String r1 = " identifier"
            r0.append(r1)
        L2ac:
            if (r27 != 0) goto L2b3
            java.lang.String r1 = " version"
            r0.append(r1)
        L2b3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required properties:"
            java.lang.String r0 = A3.f.d(r2, r0)
            r1.<init>(r0)
            throw r1
        L2bf:
            yg.z$a r13 = new yg.z$a
            r13.<init>()
            r32.beginObject()
        L2c7:
            boolean r14 = r32.hasNext()
            if (r14 == 0) goto L344
            java.lang.String r14 = r32.nextName()
            r14.getClass()
            int r15 = r14.hashCode()
            switch(r15) {
                case -911706486: goto L2fc;
                case -293026577: goto L2f0;
                case 351608024: goto L2e7;
                case 1874684019: goto L2de;
                default: goto L2db;
            }
        L2db:
            r14 = r16
            goto L304
        L2de:
            boolean r14 = r14.equals(r4)
            if (r14 != 0) goto L2e5
            goto L2db
        L2e5:
            r14 = 3
            goto L304
        L2e7:
            boolean r14 = r14.equals(r0)
            if (r14 != 0) goto L2ee
            goto L2db
        L2ee:
            r14 = r1
            goto L304
        L2f0:
            java.lang.String r15 = "jailbroken"
            boolean r14 = r14.equals(r15)
            if (r14 != 0) goto L2f9
            goto L2db
        L2f9:
            r14 = r17
            goto L304
        L2fc:
            boolean r14 = r14.equals(r6)
            if (r14 != 0) goto L303
            goto L2db
        L303:
            r14 = 0
        L304:
            switch(r14) {
                case 0: goto L335;
                case 1: goto L328;
                case 2: goto L319;
                case 3: goto L30b;
                default: goto L307;
            }
        L307:
            r32.skipValue()
            goto L2c7
        L30b:
            int r14 = r32.nextInt()
            r13.f85630a = r14
            byte r14 = r13.f85634e
            r14 = r14 | 1
            byte r14 = (byte) r14
            r13.f85634e = r14
            goto L2c7
        L319:
            java.lang.String r14 = r32.nextString()
            if (r14 == 0) goto L322
            r13.f85631b = r14
            goto L2c7
        L322:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r2)
            throw r0
        L328:
            boolean r14 = r32.nextBoolean()
            r13.f85633d = r14
            byte r14 = r13.f85634e
            r14 = r14 | r1
            byte r14 = (byte) r14
            r13.f85634e = r14
            goto L2c7
        L335:
            java.lang.String r14 = r32.nextString()
            if (r14 == 0) goto L33e
            r13.f85632c = r14
            goto L2c7
        L33e:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r12)
            throw r0
        L344:
            r32.endObject()
            yg.z r2 = r13.a()
            r11.f85503i = r2
            goto L4c8
        L34f:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r32.beginArray()
        L357:
            boolean r13 = r32.hasNext()
            if (r13 == 0) goto L365
            yg.l r13 = e(r32)
            r2.add(r13)
            goto L357
        L365:
            r32.endArray()
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r11.f85505k = r2
            goto L4c8
        L370:
            yg.k$a r2 = new yg.k$a
            r2.<init>()
            r32.beginObject()
        L378:
            boolean r13 = r32.hasNext()
            if (r13 == 0) goto L48d
            java.lang.String r13 = r32.nextName()
            r13.getClass()
            int r14 = r13.hashCode()
            switch(r14) {
                case -1981332476: goto L3ec;
                case -1969347631: goto L3e0;
                case 112670: goto L3d5;
                case 3002454: goto L3ca;
                case 81784169: goto L3be;
                case 94848180: goto L3b3;
                case 104069929: goto L3a8;
                case 109757585: goto L39d;
                case 2078953423: goto L390;
                default: goto L38c;
            }
        L38c:
            r13 = r16
            goto L3f6
        L390:
            java.lang.String r14 = "modelClass"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L399
            goto L38c
        L399:
            r13 = r20
            goto L3f6
        L39d:
            java.lang.String r14 = "state"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3a6
            goto L38c
        L3a6:
            r13 = 7
            goto L3f6
        L3a8:
            java.lang.String r14 = "model"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3b1
            goto L38c
        L3b1:
            r13 = 6
            goto L3f6
        L3b3:
            java.lang.String r14 = "cores"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3bc
            goto L38c
        L3bc:
            r13 = 5
            goto L3f6
        L3be:
            java.lang.String r14 = "diskSpace"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3c7
            goto L38c
        L3c7:
            r13 = r23
            goto L3f6
        L3ca:
            java.lang.String r14 = "arch"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3d3
            goto L38c
        L3d3:
            r13 = 3
            goto L3f6
        L3d5:
            java.lang.String r14 = "ram"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3de
            goto L38c
        L3de:
            r13 = r1
            goto L3f6
        L3e0:
            java.lang.String r14 = "manufacturer"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3e9
            goto L38c
        L3e9:
            r13 = r17
            goto L3f6
        L3ec:
            java.lang.String r14 = "simulator"
            boolean r13 = r13.equals(r14)
            if (r13 != 0) goto L3f5
            goto L38c
        L3f5:
            r13 = 0
        L3f6:
            switch(r13) {
                case 0: goto L47e;
                case 1: goto L46c;
                case 2: goto L45d;
                case 3: goto L44e;
                case 4: goto L43f;
                case 5: goto L431;
                case 6: goto L41f;
                case 7: goto L410;
                case 8: goto L3fe;
                default: goto L3f9;
            }
        L3f9:
            r32.skipValue()
            goto L378
        L3fe:
            java.lang.String r13 = r32.nextString()
            if (r13 == 0) goto L408
            r2.f85530i = r13
            goto L378
        L408:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null modelClass"
            r0.<init>(r1)
            throw r0
        L410:
            int r13 = r32.nextInt()
            r2.f85528g = r13
            byte r13 = r2.f85531j
            r13 = r13 | 32
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L41f:
            java.lang.String r13 = r32.nextString()
            if (r13 == 0) goto L429
            r2.f85523b = r13
            goto L378
        L429:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null model"
            r0.<init>(r1)
            throw r0
        L431:
            int r13 = r32.nextInt()
            r2.f85524c = r13
            byte r13 = r2.f85531j
            r13 = r13 | r1
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L43f:
            long r13 = r32.nextLong()
            r2.f85526e = r13
            byte r13 = r2.f85531j
            r13 = r13 | 8
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L44e:
            int r13 = r32.nextInt()
            r2.f85522a = r13
            byte r13 = r2.f85531j
            r13 = r13 | 1
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L45d:
            long r13 = r32.nextLong()
            r2.f85525d = r13
            byte r13 = r2.f85531j
            r13 = r13 | 4
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L46c:
            java.lang.String r13 = r32.nextString()
            if (r13 == 0) goto L476
            r2.f85529h = r13
            goto L378
        L476:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null manufacturer"
            r0.<init>(r1)
            throw r0
        L47e:
            boolean r13 = r32.nextBoolean()
            r2.f85527f = r13
            byte r13 = r2.f85531j
            r13 = r13 | 16
            byte r13 = (byte) r13
            r2.f85531j = r13
            goto L378
        L48d:
            r32.endObject()
            yg.k r2 = r2.a()
            r11.f85504j = r2
            goto L4c8
        L497:
            long r13 = r32.nextLong()
            java.lang.Long r2 = java.lang.Long.valueOf(r13)
            r11.f85499e = r2
            goto L4c8
        L4a2:
            java.lang.String r2 = r32.nextString()
            byte[] r2 = android.util.Base64.decode(r2, r1)
            java.lang.String r13 = new java.lang.String
            java.nio.charset.Charset r14 = p501yg.F.f85287a
            r13.<init>(r2, r14)
            r11.f85496b = r13
            goto L4c8
        L4b4:
            java.lang.String r2 = r32.nextString()
            r11.f85497c = r2
            goto L4c8
        L4bb:
            long r13 = r32.nextLong()
            r11.f85498d = r13
            byte r2 = r11.f85506m
            r2 = r2 | 1
            byte r2 = (byte) r2
            r11.f85506m = r2
        L4c8:
            r2 = 0
            goto Ldc
        L4cb:
            r23 = 4
            r32.endObject()
            yg.h r2 = r11.a()
            r10.f85453j = r2
            goto Lc8
        L4d8:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L4e4
            r10.f85452i = r2
            goto Lc8
        L4e4:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null displayVersion"
            r0.<init>(r1)
            throw r0
        L4ec:
            r23 = 4
            int r2 = r32.nextInt()
            r10.f85446c = r2
            byte r2 = r10.f85455m
            r2 = r2 | 1
            byte r2 = (byte) r2
            r10.f85455m = r2
            goto Lc8
        L4fd:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            r10.f85448e = r2
            goto Lc8
        L507:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L513
            r10.f85447d = r2
            goto Lc8
        L513:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null installationUuid"
            r0.<init>(r1)
            throw r0
        L51b:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L527
            r10.f85445b = r2
            goto Lc8
        L527:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null gmpAppId"
            r0.<init>(r1)
            throw r0
        L52f:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            r10.f85449f = r2
            goto Lc8
        L539:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L545
            r10.f85451h = r2
            goto Lc8
        L545:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r12)
            throw r0
        L54b:
            r23 = 4
            yg.c r2 = c(r32)
            r10.l = r2
            goto Lc8
        L555:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            r10.f85450g = r2
            goto Lc8
        L55f:
            r23 = 4
            java.lang.String r2 = r32.nextString()
            if (r2 == 0) goto L56b
            r10.f85444a = r2
            goto Lc8
        L56b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null sdkVersion"
            r0.<init>(r1)
            throw r0
        L573:
            r23 = 4
            r32.beginObject()
            r2 = r21
            r11 = r2
        L57b:
            boolean r12 = r32.hasNext()
            if (r12 == 0) goto L5b9
            java.lang.String r12 = r32.nextName()
            r12.getClass()
            java.lang.String r13 = "files"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L5a3
            java.lang.String r13 = "orgId"
            boolean r12 = r12.equals(r13)
            if (r12 != 0) goto L59e
            r32.skipValue()
        L59b:
            r12 = r32
            goto L57b
        L59e:
            java.lang.String r11 = r32.nextString()
            goto L59b
        L5a3:
            F9.g r2 = new F9.g
            r2.<init>(r9)
            r12 = r32
            java.util.List r2 = d(r12, r2)
            if (r2 == 0) goto L5b1
            goto L57b
        L5b1:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null files"
            r0.<init>(r1)
            throw r0
        L5b9:
            r12 = r32
            r12.endObject()
            if (r2 == 0) goto L5ca
            yg.f r13 = new yg.f
            r13.<init>(r2, r11)
            r10.f85454k = r13
        L5c7:
            r2 = 0
            goto L20
        L5ca:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Missing required properties: files"
            r0.<init>(r1)
            throw r0
        L5d2:
            r12 = r32
            r12.endObject()
            yg.b r0 = r10.a()
            return r0
    }

    public static p501yg.C6922b i(java.lang.String r2) throws java.io.IOException {
            android.util.JsonReader r0 = new android.util.JsonReader     // Catch: java.lang.IllegalStateException -> L1c
            java.io.StringReader r1 = new java.io.StringReader     // Catch: java.lang.IllegalStateException -> L1c
            r1.<init>(r2)     // Catch: java.lang.IllegalStateException -> L1c
            r0.<init>(r1)     // Catch: java.lang.IllegalStateException -> L1c
            yg.b r2 = h(r0)     // Catch: java.lang.Throwable -> L12
            r0.close()     // Catch: java.lang.IllegalStateException -> L1c
            return r2
        L12:
            r2 = move-exception
            r0.close()     // Catch: java.lang.Throwable -> L17
            goto L1b
        L17:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch: java.lang.IllegalStateException -> L1c
        L1b:
            throw r2     // Catch: java.lang.IllegalStateException -> L1c
        L1c:
            r2 = move-exception
            java.io.IOException r0 = new java.io.IOException
            r0.<init>(r2)
            throw r0
    }
}
