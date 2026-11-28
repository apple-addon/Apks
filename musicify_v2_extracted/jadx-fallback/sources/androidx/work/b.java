package androidx.work;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.work.b f34062b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashMap f34063a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashMap f34064a;

        public a() {
                r1 = this;
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.f34064a = r0
                return
        }

        public final void a(java.lang.Object r7, java.lang.String r8) {
                r6 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r8, r0)
                java.util.LinkedHashMap r6 = r6.f34064a
                if (r7 != 0) goto Lc
                r7 = 0
                goto L1a0
            Lc:
                java.lang.Class r0 = r7.getClass()
                kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
                vi.d r0 = r1.b(r0)
                java.lang.Class r2 = java.lang.Boolean.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class r2 = java.lang.Byte.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class r2 = java.lang.Integer.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class r2 = java.lang.Long.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class r2 = java.lang.Float.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class r2 = java.lang.Double.TYPE
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Boolean[]> r2 = java.lang.Boolean[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Byte[]> r2 = java.lang.Byte[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Integer[]> r2 = java.lang.Integer[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Long[]> r2 = java.lang.Long[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Float[]> r2 = java.lang.Float[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.Double[]> r2 = java.lang.Double[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 != 0) goto L1a0
                java.lang.Class<java.lang.String[]> r2 = java.lang.String[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto Lc0
                goto L1a0
            Lc0:
                java.lang.Class<boolean[]> r2 = boolean[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                r3 = 0
                if (r2 == 0) goto Le4
                boolean[] r7 = (boolean[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Boolean[] r1 = new java.lang.Boolean[r0]
            Ld4:
                if (r3 >= r0) goto Le1
                boolean r2 = r7[r3]
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                r1[r3] = r2
                int r3 = r3 + 1
                goto Ld4
            Le1:
                r7 = r1
                goto L1a0
            Le4:
                java.lang.Class<byte[]> r2 = byte[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L104
                byte[] r7 = (byte[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Byte[] r1 = new java.lang.Byte[r0]
            Lf7:
                if (r3 >= r0) goto Le1
                r2 = r7[r3]
                java.lang.Byte r2 = java.lang.Byte.valueOf(r2)
                r1[r3] = r2
                int r3 = r3 + 1
                goto Lf7
            L104:
                java.lang.Class<int[]> r2 = int[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L124
                int[] r7 = (int[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Integer[] r1 = new java.lang.Integer[r0]
            L117:
                if (r3 >= r0) goto Le1
                r2 = r7[r3]
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1[r3] = r2
                int r3 = r3 + 1
                goto L117
            L124:
                java.lang.Class<long[]> r2 = long[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L144
                long[] r7 = (long[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Long[] r1 = new java.lang.Long[r0]
            L137:
                if (r3 >= r0) goto Le1
                r4 = r7[r3]
                java.lang.Long r2 = java.lang.Long.valueOf(r4)
                r1[r3] = r2
                int r3 = r3 + 1
                goto L137
            L144:
                java.lang.Class<float[]> r2 = float[].class
                vi.d r2 = r1.b(r2)
                boolean r2 = r0.equals(r2)
                if (r2 == 0) goto L164
                float[] r7 = (float[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Float[] r1 = new java.lang.Float[r0]
            L157:
                if (r3 >= r0) goto Le1
                r2 = r7[r3]
                java.lang.Float r2 = java.lang.Float.valueOf(r2)
                r1[r3] = r2
                int r3 = r3 + 1
                goto L157
            L164:
                java.lang.Class<double[]> r2 = double[].class
                vi.d r1 = r1.b(r2)
                boolean r1 = r0.equals(r1)
                if (r1 == 0) goto L184
                double[] r7 = (double[]) r7
                int r0 = M5.C1646f.f12266a
                int r0 = r7.length
                java.lang.Double[] r1 = new java.lang.Double[r0]
            L177:
                if (r3 >= r0) goto Le1
                r4 = r7[r3]
                java.lang.Double r2 = java.lang.Double.valueOf(r4)
                r1[r3] = r2
                int r3 = r3 + 1
                goto L177
            L184:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                java.lang.String r1 = "Key "
                r7.<init>(r1)
                r7.append(r8)
                java.lang.String r8 = " has invalid type "
                r7.append(r8)
                r7.append(r0)
                java.lang.String r7 = r7.toString()
                r6.<init>(r7)
                throw r6
            L1a0:
                r6.put(r8, r7)
                return
        }

        public final void b(java.util.HashMap r3) {
                r2 = this;
                java.lang.String r0 = "values"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.Set r3 = r3.entrySet()
                java.util.Iterator r3 = r3.iterator()
            Ld:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L27
                java.lang.Object r0 = r3.next()
                java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                java.lang.Object r1 = r0.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r0 = r0.getValue()
                r2.a(r0, r1)
                goto Ld
            L27:
                return
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0407b {
        public static androidx.work.b a(byte[] r7) {
                r0 = 1
                java.lang.String r1 = "bytes"
                kotlin.jvm.internal.l.g(r7, r1)
                int r1 = r7.length
                r2 = 10240(0x2800, float:1.4349E-41)
                if (r1 > r2) goto Lcc
                int r1 = r7.length
                if (r1 != 0) goto L11
                androidx.work.b r7 = androidx.work.b.f34062b
                return r7
            L11:
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r2.<init>(r7)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r7 = 2
                byte[] r7 = new byte[r7]     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r2.read(r7)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r3 = -21267(0xffffffffffffaced, float:NaN)
                byte r3 = (byte) r3     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r4 = 16777132(0xffffac, float:2.350977E-38)
                byte r4 = (byte) r4     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r5 = 0
                r6 = r7[r5]     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                if (r6 != r4) goto L33
                r7 = r7[r0]     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                if (r7 != r3) goto L33
                r7 = r0
                goto L34
            L33:
                r7 = r5
            L34:
                r2.reset()     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                if (r7 == 0) goto L5d
                java.io.ObjectInputStream r7 = new java.io.ObjectInputStream     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r7.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                int r2 = r7.readInt()     // Catch: java.lang.Throwable -> L51
            L42:
                if (r5 >= r2) goto L53
                java.lang.String r3 = r7.readUTF()     // Catch: java.lang.Throwable -> L51
                java.lang.Object r4 = r7.readObject()     // Catch: java.lang.Throwable -> L51
                r1.put(r3, r4)     // Catch: java.lang.Throwable -> L51
                int r5 = r5 + r0
                goto L42
            L51:
                r0 = move-exception
                goto L57
            L53:
                r7.close()     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                goto Lc6
            L57:
                throw r0     // Catch: java.lang.Throwable -> L58
            L58:
                r2 = move-exception
                Bd.c.g(r7, r0)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                throw r2     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
            L5d:
                java.io.DataInputStream r7 = new java.io.DataInputStream     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                r7.<init>(r2)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                short r2 = r7.readShort()     // Catch: java.lang.Throwable -> L87
                r3 = -21521(0xffffffffffffabef, float:NaN)
                if (r2 != r3) goto L9d
                short r2 = r7.readShort()     // Catch: java.lang.Throwable -> L87
                if (r2 != r0) goto L8d
                int r2 = r7.readInt()     // Catch: java.lang.Throwable -> L87
            L74:
                if (r5 >= r2) goto L89
                byte r3 = r7.readByte()     // Catch: java.lang.Throwable -> L87
                java.io.Serializable r3 = b(r7, r3)     // Catch: java.lang.Throwable -> L87
                java.lang.String r4 = r7.readUTF()     // Catch: java.lang.Throwable -> L87
                r1.put(r4, r3)     // Catch: java.lang.Throwable -> L87
                int r5 = r5 + r0
                goto L74
            L87:
                r0 = move-exception
                goto Lad
            L89:
                r7.close()     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                goto Lc6
            L8d:
                java.lang.String r0 = "Unsupported version number: "
                java.lang.String r0 = F9.c.a(r2, r0)     // Catch: java.lang.Throwable -> L87
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L87
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L87
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L87
                throw r2     // Catch: java.lang.Throwable -> L87
            L9d:
                java.lang.String r0 = "Magic number doesn't match: "
                java.lang.String r0 = F9.c.a(r2, r0)     // Catch: java.lang.Throwable -> L87
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L87
                java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L87
                r2.<init>(r0)     // Catch: java.lang.Throwable -> L87
                throw r2     // Catch: java.lang.Throwable -> L87
            Lad:
                throw r0     // Catch: java.lang.Throwable -> Lae
            Lae:
                r2 = move-exception
                Bd.c.g(r7, r0)     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
                throw r2     // Catch: java.lang.ClassNotFoundException -> Lb3 java.io.IOException -> Lbd
            Lb3:
                int r7 = M5.C1646f.f12266a
                M5.r r7 = M5.r.a()
                r7.getClass()
                goto Lc6
            Lbd:
                int r7 = M5.C1646f.f12266a
                M5.r r7 = M5.r.a()
                r7.getClass()
            Lc6:
                androidx.work.b r7 = new androidx.work.b
                r7.<init>(r1)
                return r7
            Lcc:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
                r7.<init>(r0)
                throw r7
        }

        public static final java.io.Serializable b(java.io.DataInputStream r5, byte r6) {
                r0 = 0
                if (r6 != 0) goto L4
                return r0
            L4:
                r1 = 1
                if (r6 != r1) goto L10
                boolean r5 = r5.readBoolean()
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
                return r5
            L10:
                r1 = 2
                if (r6 != r1) goto L1c
                byte r5 = r5.readByte()
                java.lang.Byte r5 = java.lang.Byte.valueOf(r5)
                return r5
            L1c:
                r1 = 3
                if (r6 != r1) goto L28
                int r5 = r5.readInt()
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                return r5
            L28:
                r1 = 4
                if (r6 != r1) goto L34
                long r5 = r5.readLong()
                java.lang.Long r5 = java.lang.Long.valueOf(r5)
                return r5
            L34:
                r1 = 5
                if (r6 != r1) goto L40
                float r5 = r5.readFloat()
                java.lang.Float r5 = java.lang.Float.valueOf(r5)
                return r5
            L40:
                r1 = 6
                if (r6 != r1) goto L4c
                double r5 = r5.readDouble()
                java.lang.Double r5 = java.lang.Double.valueOf(r5)
                return r5
            L4c:
                r1 = 7
                if (r6 != r1) goto L54
                java.lang.String r5 = r5.readUTF()
                return r5
            L54:
                r1 = 8
                r2 = 0
                if (r6 != r1) goto L6f
                int r6 = r5.readInt()
                java.lang.Boolean[] r0 = new java.lang.Boolean[r6]
            L5f:
                if (r2 >= r6) goto L6e
                boolean r1 = r5.readBoolean()
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
                r0[r2] = r1
                int r2 = r2 + 1
                goto L5f
            L6e:
                return r0
            L6f:
                r1 = 9
                if (r6 != r1) goto L89
                int r6 = r5.readInt()
                java.lang.Byte[] r0 = new java.lang.Byte[r6]
            L79:
                if (r2 >= r6) goto L88
                byte r1 = r5.readByte()
                java.lang.Byte r1 = java.lang.Byte.valueOf(r1)
                r0[r2] = r1
                int r2 = r2 + 1
                goto L79
            L88:
                return r0
            L89:
                r1 = 10
                if (r6 != r1) goto La3
                int r6 = r5.readInt()
                java.lang.Integer[] r0 = new java.lang.Integer[r6]
            L93:
                if (r2 >= r6) goto La2
                int r1 = r5.readInt()
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                r0[r2] = r1
                int r2 = r2 + 1
                goto L93
            La2:
                return r0
            La3:
                r1 = 11
                if (r6 != r1) goto Lbd
                int r6 = r5.readInt()
                java.lang.Long[] r0 = new java.lang.Long[r6]
            Lad:
                if (r2 >= r6) goto Lbc
                long r3 = r5.readLong()
                java.lang.Long r1 = java.lang.Long.valueOf(r3)
                r0[r2] = r1
                int r2 = r2 + 1
                goto Lad
            Lbc:
                return r0
            Lbd:
                r1 = 12
                if (r6 != r1) goto Ld7
                int r6 = r5.readInt()
                java.lang.Float[] r0 = new java.lang.Float[r6]
            Lc7:
                if (r2 >= r6) goto Ld6
                float r1 = r5.readFloat()
                java.lang.Float r1 = java.lang.Float.valueOf(r1)
                r0[r2] = r1
                int r2 = r2 + 1
                goto Lc7
            Ld6:
                return r0
            Ld7:
                r1 = 13
                if (r6 != r1) goto Lf1
                int r6 = r5.readInt()
                java.lang.Double[] r0 = new java.lang.Double[r6]
            Le1:
                if (r2 >= r6) goto Lf0
                double r3 = r5.readDouble()
                java.lang.Double r1 = java.lang.Double.valueOf(r3)
                r0[r2] = r1
                int r2 = r2 + 1
                goto Le1
            Lf0:
                return r0
            Lf1:
                r1 = 14
                if (r6 != r1) goto L110
                int r6 = r5.readInt()
                java.lang.String[] r1 = new java.lang.String[r6]
            Lfb:
                if (r2 >= r6) goto L10f
                java.lang.String r3 = r5.readUTF()
                java.lang.String r4 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
                boolean r4 = kotlin.jvm.internal.l.c(r3, r4)
                if (r4 == 0) goto L10a
                r3 = r0
            L10a:
                r1[r2] = r3
                int r2 = r2 + 1
                goto Lfb
            L10f:
                return r1
            L110:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "Unsupported type "
                java.lang.String r6 = F9.c.a(r6, r0)
                r5.<init>(r6)
                throw r5
        }

        public static byte[] c(androidx.work.b r4) {
                java.lang.String r0 = "data"
                kotlin.jvm.internal.l.g(r4, r0)
                java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.io.IOException -> L69
                r0.<init>()     // Catch: java.io.IOException -> L69
                java.io.DataOutputStream r1 = new java.io.DataOutputStream     // Catch: java.io.IOException -> L69
                r1.<init>(r0)     // Catch: java.io.IOException -> L69
                r2 = -21521(0xffffffffffffabef, float:NaN)
                r1.writeShort(r2)     // Catch: java.lang.Throwable -> L43
                r2 = 1
                r1.writeShort(r2)     // Catch: java.lang.Throwable -> L43
                java.util.HashMap r4 = r4.f34063a
                int r2 = r4.size()     // Catch: java.lang.Throwable -> L43
                r1.writeInt(r2)     // Catch: java.lang.Throwable -> L43
                java.util.Set r4 = r4.entrySet()     // Catch: java.lang.Throwable -> L43
                java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L43
            L29:
                boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L43
                if (r2 == 0) goto L45
                java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L43
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L43
                java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L43
                java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L43
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L43
                d(r1, r3, r2)     // Catch: java.lang.Throwable -> L43
                goto L29
            L43:
                r4 = move-exception
                goto L63
            L45:
                r1.flush()     // Catch: java.lang.Throwable -> L43
                int r4 = r1.size()     // Catch: java.lang.Throwable -> L43
                r2 = 10240(0x2800, float:1.4349E-41)
                if (r4 > r2) goto L5b
                byte[] r4 = r0.toByteArray()     // Catch: java.lang.Throwable -> L43
                r1.close()     // Catch: java.io.IOException -> L69
                kotlin.jvm.internal.l.d(r4)     // Catch: java.io.IOException -> L69
                return r4
            L5b:
                java.lang.String r4 = "Data cannot occupy more than 10240 bytes when serialized"
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L43
                r0.<init>(r4)     // Catch: java.lang.Throwable -> L43
                throw r0     // Catch: java.lang.Throwable -> L43
            L63:
                throw r4     // Catch: java.lang.Throwable -> L64
            L64:
                r0 = move-exception
                Bd.c.g(r1, r4)     // Catch: java.io.IOException -> L69
                throw r0     // Catch: java.io.IOException -> L69
            L69:
                int r4 = M5.C1646f.f12266a
                M5.r r4 = M5.r.a()
                r4.getClass()
                r4 = 0
                byte[] r4 = new byte[r4]
                return r4
        }

        public static final void d(java.io.DataOutputStream r16, java.lang.String r17, java.lang.Object r18) {
                r0 = r16
                r1 = r18
                r2 = 0
                if (r1 != 0) goto Lc
                r0.writeByte(r2)
                goto L1b2
            Lc:
                boolean r3 = r1 instanceof java.lang.Boolean
                if (r3 == 0) goto L1f
                r2 = 1
                r0.writeByte(r2)
                java.lang.Boolean r1 = (java.lang.Boolean) r1
                boolean r1 = r1.booleanValue()
                r0.writeBoolean(r1)
                goto L1b2
            L1f:
                boolean r3 = r1 instanceof java.lang.Byte
                if (r3 == 0) goto L32
                r2 = 2
                r0.writeByte(r2)
                java.lang.Number r1 = (java.lang.Number) r1
                byte r1 = r1.byteValue()
                r0.writeByte(r1)
                goto L1b2
            L32:
                boolean r3 = r1 instanceof java.lang.Integer
                if (r3 == 0) goto L45
                r2 = 3
                r0.writeByte(r2)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r0.writeInt(r1)
                goto L1b2
            L45:
                boolean r3 = r1 instanceof java.lang.Long
                if (r3 == 0) goto L58
                r2 = 4
                r0.writeByte(r2)
                java.lang.Number r1 = (java.lang.Number) r1
                long r1 = r1.longValue()
                r0.writeLong(r1)
                goto L1b2
            L58:
                boolean r3 = r1 instanceof java.lang.Float
                if (r3 == 0) goto L6b
                r2 = 5
                r0.writeByte(r2)
                java.lang.Number r1 = (java.lang.Number) r1
                float r1 = r1.floatValue()
                r0.writeFloat(r1)
                goto L1b2
            L6b:
                boolean r3 = r1 instanceof java.lang.Double
                if (r3 == 0) goto L7e
                r2 = 6
                r0.writeByte(r2)
                java.lang.Number r1 = (java.lang.Number) r1
                double r1 = r1.doubleValue()
                r0.writeDouble(r1)
                goto L1b2
            L7e:
                boolean r3 = r1 instanceof java.lang.String
                if (r3 == 0) goto L8d
                r2 = 7
                r0.writeByte(r2)
                java.lang.String r1 = (java.lang.String) r1
                r0.writeUTF(r1)
                goto L1b2
            L8d:
                boolean r3 = r1 instanceof java.lang.Object[]
                java.lang.String r4 = "Unsupported value type "
                if (r3 == 0) goto L1d4
                java.lang.Object[] r1 = (java.lang.Object[]) r1
                java.lang.Class r3 = r1.getClass()
                kotlin.jvm.internal.H r5 = kotlin.jvm.internal.G.f62970a
                vi.d r3 = r5.b(r3)
                java.lang.Class<java.lang.Boolean[]> r6 = java.lang.Boolean[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                r7 = 14
                r8 = 13
                r9 = 12
                r10 = 11
                r11 = 10
                r12 = 9
                r13 = 8
                if (r6 == 0) goto Lbb
                r3 = r13
                goto L10e
            Lbb:
                java.lang.Class<java.lang.Byte[]> r6 = java.lang.Byte[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                if (r6 == 0) goto Lc9
                r3 = r12
                goto L10e
            Lc9:
                java.lang.Class<java.lang.Integer[]> r6 = java.lang.Integer[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                if (r6 == 0) goto Ld7
                r3 = r11
                goto L10e
            Ld7:
                java.lang.Class<java.lang.Long[]> r6 = java.lang.Long[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                if (r6 == 0) goto Le5
                r3 = r10
                goto L10e
            Le5:
                java.lang.Class<java.lang.Float[]> r6 = java.lang.Float[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                if (r6 == 0) goto Lf3
                r3 = r9
                goto L10e
            Lf3:
                java.lang.Class<java.lang.Double[]> r6 = java.lang.Double[].class
                vi.d r6 = r5.b(r6)
                boolean r6 = r3.equals(r6)
                if (r6 == 0) goto L101
                r3 = r8
                goto L10e
            L101:
                java.lang.Class<java.lang.String[]> r6 = java.lang.String[].class
                vi.d r6 = r5.b(r6)
                boolean r3 = r3.equals(r6)
                if (r3 == 0) goto L1b6
                r3 = r7
            L10e:
                r0.writeByte(r3)
                int r4 = r1.length
                r0.writeInt(r4)
                int r4 = r1.length
                r5 = r2
            L117:
                if (r5 >= r4) goto L1b2
                r6 = r1[r5]
                r14 = 0
                if (r3 != r13) goto L132
                boolean r15 = r6 instanceof java.lang.Boolean
                if (r15 == 0) goto L125
                r14 = r6
                java.lang.Boolean r14 = (java.lang.Boolean) r14
            L125:
                if (r14 == 0) goto L12c
                boolean r6 = r14.booleanValue()
                goto L12d
            L12c:
                r6 = r2
            L12d:
                r0.writeBoolean(r6)
                goto L1ae
            L132:
                if (r3 != r12) goto L148
                boolean r15 = r6 instanceof java.lang.Byte
                if (r15 == 0) goto L13b
                r14 = r6
                java.lang.Byte r14 = (java.lang.Byte) r14
            L13b:
                if (r14 == 0) goto L142
                byte r6 = r14.byteValue()
                goto L143
            L142:
                r6 = r2
            L143:
                r0.writeByte(r6)
                goto L1ae
            L148:
                if (r3 != r11) goto L15d
                boolean r15 = r6 instanceof java.lang.Integer
                if (r15 == 0) goto L151
                r14 = r6
                java.lang.Integer r14 = (java.lang.Integer) r14
            L151:
                if (r14 == 0) goto L158
                int r6 = r14.intValue()
                goto L159
            L158:
                r6 = r2
            L159:
                r0.writeInt(r6)
                goto L1ae
            L15d:
                if (r3 != r10) goto L173
                boolean r15 = r6 instanceof java.lang.Long
                if (r15 == 0) goto L166
                r14 = r6
                java.lang.Long r14 = (java.lang.Long) r14
            L166:
                if (r14 == 0) goto L16d
                long r14 = r14.longValue()
                goto L16f
            L16d:
                r14 = 0
            L16f:
                r0.writeLong(r14)
                goto L1ae
            L173:
                if (r3 != r9) goto L188
                boolean r15 = r6 instanceof java.lang.Float
                if (r15 == 0) goto L17c
                r14 = r6
                java.lang.Float r14 = (java.lang.Float) r14
            L17c:
                if (r14 == 0) goto L183
                float r6 = r14.floatValue()
                goto L184
            L183:
                r6 = 0
            L184:
                r0.writeFloat(r6)
                goto L1ae
            L188:
                if (r3 != r8) goto L19e
                boolean r15 = r6 instanceof java.lang.Double
                if (r15 == 0) goto L191
                r14 = r6
                java.lang.Double r14 = (java.lang.Double) r14
            L191:
                if (r14 == 0) goto L198
                double r14 = r14.doubleValue()
                goto L19a
            L198:
                r14 = 0
            L19a:
                r0.writeDouble(r14)
                goto L1ae
            L19e:
                if (r3 != r7) goto L1ae
                boolean r15 = r6 instanceof java.lang.String
                if (r15 == 0) goto L1a7
                r14 = r6
                java.lang.String r14 = (java.lang.String) r14
            L1a7:
                if (r14 != 0) goto L1ab
                java.lang.String r14 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d"
            L1ab:
                r0.writeUTF(r14)
            L1ae:
                int r5 = r5 + 1
                goto L117
            L1b2:
                r16.writeUTF(r17)
                return
            L1b6:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r4)
                java.lang.Class r1 = r1.getClass()
                vi.d r1 = r5.b(r1)
                java.lang.String r1 = r1.h()
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L1d4:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r4)
                java.lang.Class r1 = r1.getClass()
                kotlin.jvm.internal.H r3 = kotlin.jvm.internal.G.f62970a
                vi.d r1 = r3.b(r1)
                java.lang.String r1 = r1.i()
                r2.append(r1)
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
        }
    }

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            androidx.work.b r1 = new androidx.work.b
            r1.<init>(r0)
            androidx.work.b.C0407b.c(r1)
            androidx.work.b.f34062b = r1
            return
    }

    public b(androidx.work.b r2) {
            r1 = this;
            java.lang.String r0 = "other"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            java.util.HashMap r2 = r2.f34063a
            r0.<init>(r2)
            r1.f34063a = r0
            return
    }

    public b(java.util.LinkedHashMap r2) {
            r1 = this;
            java.lang.String r0 = "values"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>(r2)
            r1.f34063a = r0
            return
    }

    public final boolean a(java.lang.String r1) {
            r0 = this;
            java.util.HashMap r0 = r0.f34063a
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L16
            java.lang.Class r0 = r0.getClass()
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            boolean r0 = r1.isAssignableFrom(r0)
            if (r0 == 0) goto L16
            r0 = 1
            return r0
        L16:
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L5
            goto L66
        L5:
            r1 = 0
            if (r8 == 0) goto L67
            java.lang.Class r2 = r8.getClass()
            java.lang.Class<androidx.work.b> r3 = androidx.work.b.class
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L15
            goto L67
        L15:
            androidx.work.b r8 = (androidx.work.b) r8
            java.util.HashMap r7 = r7.f34063a
            java.util.Set r2 = r7.keySet()
            java.util.HashMap r8 = r8.f34063a
            java.util.Set r3 = r8.keySet()
            boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
            if (r3 != 0) goto L2a
            goto L67
        L2a:
            java.util.Iterator r2 = r2.iterator()
        L2e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L66
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r7.get(r3)
            java.lang.Object r3 = r8.get(r3)
            if (r4 == 0) goto L5e
            if (r3 != 0) goto L47
            goto L5e
        L47:
            boolean r5 = r4 instanceof java.lang.Object[]
            if (r5 == 0) goto L59
            r5 = r4
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            boolean r6 = r3 instanceof java.lang.Object[]
            if (r6 == 0) goto L59
            java.lang.Object[] r3 = (java.lang.Object[]) r3
            boolean r3 = p242la.C5335f0.e(r5, r3)
            goto L63
        L59:
            boolean r3 = r4.equals(r3)
            goto L63
        L5e:
            if (r4 != r3) goto L62
            r3 = r0
            goto L63
        L62:
            r3 = r1
        L63:
            if (r3 != 0) goto L2e
            goto L67
        L66:
            return r0
        L67:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            java.util.HashMap r4 = r4.f34063a
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        Lb:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L35
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getValue()
            boolean r3 = r2 instanceof java.lang.Object[]
            if (r3 == 0) goto L2f
            java.lang.Object r1 = r1.getKey()
            int r1 = java.util.Objects.hashCode(r1)
            java.lang.Object[] r2 = (java.lang.Object[]) r2
            int r2 = java.util.Arrays.deepHashCode(r2)
            r1 = r1 ^ r2
            goto L33
        L2f:
            int r1 = r1.hashCode()
        L33:
            int r0 = r0 + r1
            goto Lb
        L35:
            int r0 = r0 * 31
            return r0
    }

    public final java.lang.String toString() {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Data {"
            r0.<init>(r1)
            java.util.HashMap r7 = r7.f34063a
            java.util.Set r7 = r7.entrySet()
            r1 = r7
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            K.a0 r5 = new K.a0
            r7 = 1
            r5.<init>(r7)
            r3 = 0
            r4 = 0
            r2 = 0
            r6 = 31
            java.lang.String r7 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "}"
            java.lang.String r7 = J3.B.a(r0, r7, r1)
            return r7
    }
}
