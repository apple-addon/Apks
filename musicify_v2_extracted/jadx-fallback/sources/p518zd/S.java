package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zd.S.d f87383a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p518zd.U<java.lang.Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f87384c;

        public a(int r2, java.lang.Class<?> r3) {
                r1 = this;
                r0 = 0
                r1.<init>(r0, r3)
                r1.f87384c = r2
                return
        }

        @Override // p303od.l
        public final void f(java.lang.Object r11, com.fasterxml.jackson.core.f r12, p303od.w r13) throws java.io.IOException {
                r10 = this;
                int r10 = r10.f87384c
                switch(r10) {
                    case 1: goto L133;
                    case 2: goto L107;
                    case 3: goto Lfd;
                    case 4: goto Ld1;
                    case 5: goto Lc0;
                    case 6: goto Lc0;
                    case 7: goto Ld;
                    default: goto L5;
                }
            L5:
                java.lang.String r10 = r11.toString()
                r12.n(r10)
                return
            Ld:
                od.u r10 = r13.f67407a
                qd.a r10 = r10.f74283b
                com.fasterxml.jackson.core.a r10 = r10.f74274f
                byte[] r11 = (byte[]) r11
                r10.getClass()
                int r13 = r11.length
                int r0 = r13 >> 2
                int r0 = r0 + r13
                int r1 = r13 >> 3
                int r0 = r0 + r1
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>(r0)
                int r0 = r10.f52458g
                r2 = 2
                int r0 = r0 >> r2
                int r3 = r13 + (-3)
                r4 = 0
            L2b:
                r5 = r0
            L2c:
                char[] r6 = r10.f52453b
                if (r4 > r3) goto L72
                int r7 = r4 + 1
                r8 = r11[r4]
                int r8 = r8 << 8
                int r9 = r4 + 2
                r7 = r11[r7]
                r7 = r7 & 255(0xff, float:3.57E-43)
                r7 = r7 | r8
                int r7 = r7 << 8
                int r4 = r4 + 3
                r8 = r11[r9]
                r8 = r8 & 255(0xff, float:3.57E-43)
                r7 = r7 | r8
                int r8 = r7 >> 18
                r8 = r8 & 63
                char r8 = r6[r8]
                r1.append(r8)
                int r8 = r7 >> 12
                r8 = r8 & 63
                char r8 = r6[r8]
                r1.append(r8)
                int r8 = r7 >> 6
                r8 = r8 & 63
                char r8 = r6[r8]
                r1.append(r8)
                r7 = r7 & 63
                char r6 = r6[r7]
                r1.append(r6)
                int r5 = r5 + (-1)
                if (r5 > 0) goto L2c
                java.lang.String r5 = "\\n"
                r1.append(r5)
                goto L2b
            L72:
                int r13 = r13 - r4
                if (r13 <= 0) goto Lb8
                int r0 = r4 + 1
                r3 = r11[r4]
                int r3 = r3 << 16
                if (r13 != r2) goto L84
                r11 = r11[r0]
                r11 = r11 & 255(0xff, float:3.57E-43)
                int r11 = r11 << 8
                r3 = r3 | r11
            L84:
                int r11 = r3 >> 18
                r11 = r11 & 63
                char r11 = r6[r11]
                r1.append(r11)
                int r11 = r3 >> 12
                r11 = r11 & 63
                char r11 = r6[r11]
                r1.append(r11)
                boolean r11 = r10.f52456e
                if (r11 == 0) goto Lad
                char r10 = r10.f52457f
                if (r13 != r2) goto La5
                int r11 = r3 >> 6
                r11 = r11 & 63
                char r11 = r6[r11]
                goto La6
            La5:
                r11 = r10
            La6:
                r1.append(r11)
                r1.append(r10)
                goto Lb8
            Lad:
                if (r13 != r2) goto Lb8
                int r10 = r3 >> 6
                r10 = r10 & 63
                char r10 = r6[r10]
                r1.append(r10)
            Lb8:
                java.lang.String r10 = r1.toString()
                r12.n(r10)
                return
            Lc0:
                java.lang.Number r11 = (java.lang.Number) r11
                long r10 = r11.longValue()
                r12.getClass()
                java.lang.String r10 = java.lang.Long.toString(r10)
                r12.n(r10)
                return
            Ld1:
                od.v r10 = p303od.v.WRITE_ENUMS_USING_TO_STRING
                od.u r0 = r13.f67407a
                boolean r10 = r0.j(r10)
                if (r10 == 0) goto Le0
                java.lang.String r10 = r11.toString()
                goto Lf9
            Le0:
                java.lang.Enum r11 = (java.lang.Enum) r11
                od.v r10 = p303od.v.WRITE_ENUMS_USING_INDEX
                od.u r13 = r13.f67407a
                boolean r10 = r13.j(r10)
                if (r10 == 0) goto Lf5
                int r10 = r11.ordinal()
                java.lang.String r10 = java.lang.String.valueOf(r10)
                goto Lf9
            Lf5:
                java.lang.String r10 = r11.name()
            Lf9:
                r12.n(r10)
                return
            Lfd:
                java.lang.Class r11 = (java.lang.Class) r11
                java.lang.String r10 = r11.getName()
                r12.n(r10)
                return
            L107:
                java.util.Calendar r11 = (java.util.Calendar) r11
                long r10 = r11.getTimeInMillis()
                r13.getClass()
                od.v r0 = p303od.v.WRITE_DATE_KEYS_AS_TIMESTAMPS
                od.u r1 = r13.f67407a
                boolean r0 = r1.j(r0)
                if (r0 == 0) goto L122
                java.lang.String r10 = java.lang.String.valueOf(r10)
                r12.n(r10)
                return
            L122:
                java.text.DateFormat r13 = r13.g()
                java.util.Date r0 = new java.util.Date
                r0.<init>(r10)
                java.lang.String r10 = r13.format(r0)
                r12.n(r10)
                return
            L133:
                java.util.Date r11 = (java.util.Date) r11
                r13.getClass()
                od.v r10 = p303od.v.WRITE_DATE_KEYS_AS_TIMESTAMPS
                od.u r0 = r13.f67407a
                boolean r10 = r0.j(r10)
                if (r10 == 0) goto L14e
                long r10 = r11.getTime()
                java.lang.String r10 = java.lang.String.valueOf(r10)
                r12.n(r10)
                return
            L14e:
                java.text.DateFormat r10 = r13.g()
                java.lang.String r10 = r10.format(r11)
                r12.n(r10)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends p518zd.U<java.lang.Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient p498yd.l f87385c;

        public b() {
                r2 = this;
                java.lang.Class<java.lang.String> r0 = java.lang.String.class
                r1 = 0
                r2.<init>(r1, r0)
                yd.l$b r0 = yd.l.b.f85235a
                r2.f87385c = r0
                return
        }

        @Override // p303od.l
        public final void f(java.lang.Object r5, com.fasterxml.jackson.core.f r6, p303od.w r7) throws java.io.IOException {
                r4 = this;
                java.lang.Class r0 = r5.getClass()
                yd.l r1 = r4.f87385c
                od.l r2 = r1.c(r0)
                if (r2 != 0) goto L31
                java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
                if (r0 != r2) goto L1e
                zd.S$a r2 = new zd.S$a
                r3 = 8
                r2.<init>(r3, r0)
                yd.l r0 = r1.b(r0, r2)
                r4.f87385c = r0
                goto L31
            L1e:
                od.u r2 = r7.f67407a
                od.g r2 = r2.b(r0)
                r3 = 0
                od.l r2 = r7.i(r2, r3)
                yd.l r0 = r1.b(r0, r2)
                if (r1 == r0) goto L31
                r4.f87385c = r0
            L31:
                r2.f(r5, r6, r7)
                return
        }

        public java.lang.Object readResolve() {
                r1 = this;
                yd.l$b r0 = yd.l.b.f85235a
                r1.f87385c = r0
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends p518zd.U<java.lang.Object> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Bd.i f87386c;

        public c(java.lang.Class<?> r2, Bd.i r3) {
                r1 = this;
                r0 = 0
                r1.<init>(r0, r2)
                r1.f87386c = r3
                return
        }

        @Override // p303od.l
        public final void f(java.lang.Object r3, com.fasterxml.jackson.core.f r4, p303od.w r5) throws java.io.IOException {
                r2 = this;
                od.v r0 = p303od.v.WRITE_ENUMS_USING_TO_STRING
                od.u r1 = r5.f67407a
                boolean r0 = r1.j(r0)
                if (r0 == 0) goto L12
                java.lang.String r2 = r3.toString()
                r4.n(r2)
                return
            L12:
                java.lang.Enum r3 = (java.lang.Enum) r3
                od.v r0 = p303od.v.WRITE_ENUMS_USING_INDEX
                od.u r5 = r5.f67407a
                boolean r5 = r5.j(r0)
                if (r5 == 0) goto L2a
                int r2 = r3.ordinal()
                java.lang.String r2 = java.lang.String.valueOf(r2)
                r4.n(r2)
                return
            L2a:
                Bd.i r2 = r2.f87386c
                jd.e[] r2 = r2.f1255b
                int r3 = r3.ordinal()
                r2 = r2[r3]
                r4.o(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends p518zd.U<java.lang.Object> {
        @Override // p303od.l
        public final void f(java.lang.Object r1, com.fasterxml.jackson.core.f r2, p303od.w r3) throws java.io.IOException {
                r0 = this;
                java.lang.String r1 = (java.lang.String) r1
                r2.n(r1)
                return
        }
    }

    static {
            zd.Q r0 = new zd.Q
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r0.<init>(r1)
            zd.S$d r0 = new zd.S$d
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = 0
            r0.<init>(r2, r1)
            p518zd.S.f87383a = r0
            return
    }

    public static p518zd.U a(java.lang.Class r3, boolean r4) {
            if (r3 == 0) goto Ldf
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            if (r3 != r0) goto L8
            goto Ldf
        L8:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            if (r3 != r0) goto Lf
            zd.S$d r3 = p518zd.S.f87383a
            return r3
        Lf:
            boolean r0 = r3.isPrimitive()
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            java.lang.Class<java.lang.Integer> r2 = java.lang.Integer.class
            if (r0 == 0) goto L6e
            java.lang.annotation.Annotation[] r0 = Bd.g.f1245a
            java.lang.Class r0 = java.lang.Integer.TYPE
            if (r3 != r0) goto L21
            r3 = r2
            goto L6e
        L21:
            java.lang.Class r0 = java.lang.Long.TYPE
            if (r3 != r0) goto L27
            r3 = r1
            goto L6e
        L27:
            java.lang.Class r0 = java.lang.Boolean.TYPE
            if (r3 != r0) goto L2e
            java.lang.Class<java.lang.Boolean> r3 = java.lang.Boolean.class
            goto L6e
        L2e:
            java.lang.Class r0 = java.lang.Double.TYPE
            if (r3 != r0) goto L35
            java.lang.Class<java.lang.Double> r3 = java.lang.Double.class
            goto L6e
        L35:
            java.lang.Class r0 = java.lang.Float.TYPE
            if (r3 != r0) goto L3c
            java.lang.Class<java.lang.Float> r3 = java.lang.Float.class
            goto L6e
        L3c:
            java.lang.Class r0 = java.lang.Byte.TYPE
            if (r3 != r0) goto L43
            java.lang.Class<java.lang.Byte> r3 = java.lang.Byte.class
            goto L6e
        L43:
            java.lang.Class r0 = java.lang.Short.TYPE
            if (r3 != r0) goto L4a
            java.lang.Class<java.lang.Short> r3 = java.lang.Short.class
            goto L6e
        L4a:
            java.lang.Class r0 = java.lang.Character.TYPE
            if (r3 != r0) goto L51
            java.lang.Class<java.lang.Character> r3 = java.lang.Character.class
            goto L6e
        L51:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Class "
            r0.<init>(r1)
            java.lang.String r3 = r3.getName()
            r0.append(r3)
            java.lang.String r3 = " is not a primitive type"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r4.<init>(r3)
            throw r4
        L6e:
            if (r3 != r2) goto L77
            zd.S$a r4 = new zd.S$a
            r0 = 5
            r4.<init>(r0, r3)
            return r4
        L77:
            if (r3 != r1) goto L80
            zd.S$a r4 = new zd.S$a
            r0 = 6
            r4.<init>(r0, r3)
            return r4
        L80:
            boolean r0 = r3.isPrimitive()
            r1 = 8
            if (r0 != 0) goto Ld9
            java.lang.Class<java.lang.Number> r0 = java.lang.Number.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L91
            goto Ld9
        L91:
            java.lang.Class<java.lang.Class> r0 = java.lang.Class.class
            if (r3 != r0) goto L9c
            zd.S$a r4 = new zd.S$a
            r0 = 3
            r4.<init>(r0, r3)
            return r4
        L9c:
            java.lang.Class<java.util.Date> r0 = java.util.Date.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto Lab
            zd.S$a r4 = new zd.S$a
            r0 = 1
            r4.<init>(r0, r3)
            return r4
        Lab:
            java.lang.Class<java.util.Calendar> r0 = java.util.Calendar.class
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto Lba
            zd.S$a r4 = new zd.S$a
            r0 = 2
            r4.<init>(r0, r3)
            return r4
        Lba:
            java.lang.Class<java.util.UUID> r0 = java.util.UUID.class
            if (r3 != r0) goto Lc4
            zd.S$a r4 = new zd.S$a
            r4.<init>(r1, r3)
            return r4
        Lc4:
            java.lang.Class<byte[]> r0 = byte[].class
            if (r3 != r0) goto Lcf
            zd.S$a r4 = new zd.S$a
            r0 = 7
            r4.<init>(r0, r3)
            return r4
        Lcf:
            if (r4 == 0) goto Ld7
            zd.S$a r4 = new zd.S$a
            r4.<init>(r1, r3)
            return r4
        Ld7:
            r3 = 0
            return r3
        Ld9:
            zd.S$a r4 = new zd.S$a
            r4.<init>(r1, r3)
            return r4
        Ldf:
            zd.S$b r3 = new zd.S$b
            r3.<init>()
            return r3
    }
}
