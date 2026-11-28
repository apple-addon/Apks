package U5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22124a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f22125b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f22126c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f22127d = null;

        static {
                M5.C$b[] r0 = M5.C.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                M5.C$b r2 = M5.C.b.ENQUEUED     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                M5.C$b r3 = M5.C.b.RUNNING     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                M5.C$b r4 = M5.C.b.SUCCEEDED     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                M5.C$b r5 = M5.C.b.FAILED     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                r5 = 5
                M5.C$b r6 = M5.C.b.BLOCKED     // Catch: java.lang.NoSuchFieldError -> L34
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r0[r6] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                M5.C$b r6 = M5.C.b.CANCELLED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r7 = 6
                r0[r6] = r7     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                U5.X.a.f22124a = r0
                M5.a[] r0 = M5.EnumC1641a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                M5.a r6 = M5.EnumC1641a.EXPONENTIAL     // Catch: java.lang.NoSuchFieldError -> L4e
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r6] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                M5.a r6 = M5.EnumC1641a.LINEAR     // Catch: java.lang.NoSuchFieldError -> L56
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r0[r6] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                U5.X.a.f22125b = r0
                M5.s[] r0 = M5.s.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                M5.s r6 = M5.s.NOT_REQUIRED     // Catch: java.lang.NoSuchFieldError -> L67
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L67
                r0[r6] = r1     // Catch: java.lang.NoSuchFieldError -> L67
            L67:
                M5.s r6 = M5.s.CONNECTED     // Catch: java.lang.NoSuchFieldError -> L6f
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6f
                r0[r6] = r2     // Catch: java.lang.NoSuchFieldError -> L6f
            L6f:
                M5.s r6 = M5.s.UNMETERED     // Catch: java.lang.NoSuchFieldError -> L77
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L77
                r0[r6] = r3     // Catch: java.lang.NoSuchFieldError -> L77
            L77:
                M5.s r3 = M5.s.NOT_ROAMING     // Catch: java.lang.NoSuchFieldError -> L7f
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7f
                r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L7f
            L7f:
                M5.s r3 = M5.s.METERED     // Catch: java.lang.NoSuchFieldError -> L87
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L87
                r0[r3] = r5     // Catch: java.lang.NoSuchFieldError -> L87
            L87:
                U5.X.a.f22126c = r0
                M5.A[] r0 = M5.A.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                M5.A r3 = M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST     // Catch: java.lang.NoSuchFieldError -> L98
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L98
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L98
            L98:
                M5.A r1 = M5.A.DROP_WORK_REQUEST     // Catch: java.lang.NoSuchFieldError -> La0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                U5.X.a.f22127d = r0
                return
        }
    }

    public static final java.util.LinkedHashSet a(byte[] r7) {
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r7, r0)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            int r1 = r7.length
            if (r1 != 0) goto Le
            goto L52
        Le:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream
            r1.<init>(r7)
            java.io.ObjectInputStream r7 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            r7.<init>(r1)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            int r2 = r7.readInt()     // Catch: java.lang.Throwable -> L39
            r3 = 0
        L1d:
            if (r3 >= r2) goto L3b
            java.lang.String r4 = r7.readUTF()     // Catch: java.lang.Throwable -> L39
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> L39
            boolean r5 = r7.readBoolean()     // Catch: java.lang.Throwable -> L39
            M5.e$a r6 = new M5.e$a     // Catch: java.lang.Throwable -> L39
            kotlin.jvm.internal.l.d(r4)     // Catch: java.lang.Throwable -> L39
            r6.<init>(r4, r5)     // Catch: java.lang.Throwable -> L39
            r0.add(r6)     // Catch: java.lang.Throwable -> L39
            int r3 = r3 + 1
            goto L1d
        L39:
            r2 = move-exception
            goto L41
        L3b:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L39
            r7.close()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            goto L4d
        L41:
            throw r2     // Catch: java.lang.Throwable -> L42
        L42:
            r3 = move-exception
            Bd.c.g(r7, r2)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            throw r3     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
        L47:
            r7 = move-exception
            goto L53
        L49:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L47
        L4d:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L47
            r1.close()
        L52:
            return r0
        L53:
            throw r7     // Catch: java.lang.Throwable -> L54
        L54:
            r0 = move-exception
            Bd.c.g(r1, r7)
            throw r0
    }

    public static final byte[] b(androidx.work.impl.utils.h r11) {
            r0 = 30
            r1 = 0
            r2 = 10
            java.lang.String r3 = "requestCompat"
            kotlin.jvm.internal.l.g(r11, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            android.net.NetworkRequest r11 = r11.f34100a
            if (r11 != 0) goto L13
            byte[] r11 = new byte[r1]
            return r11
        L13:
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r4.<init>()
            java.io.ObjectOutputStream r5 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> Lb8
            r5.<init>(r4)     // Catch: java.lang.Throwable -> Lb8
            r6 = 31
            if (r3 < r6) goto L2b
            int[] r2 = J3.w0.b(r11)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = "getTransportTypes(...)"
            kotlin.jvm.internal.l.f(r2, r3)     // Catch: java.lang.Throwable -> L8f
            goto L4e
        L2b:
            int[] r3 = new int[r2]     // Catch: java.lang.Throwable -> L8f
            r3 = {x00c0: FILL_ARRAY_DATA , data: [2, 0, 3, 6, 10, 9, 8, 4, 1, 5} // fill-array     // Catch: java.lang.Throwable -> L8f
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L8f
            r7.<init>()     // Catch: java.lang.Throwable -> L8f
            r8 = r1
        L36:
            if (r8 >= r2) goto L4a
            r9 = r3[r8]     // Catch: java.lang.Throwable -> L8f
            boolean r10 = r11.hasTransport(r9)     // Catch: java.lang.Throwable -> L8f
            if (r10 == 0) goto L47
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L8f
            r7.add(r9)     // Catch: java.lang.Throwable -> L8f
        L47:
            int r8 = r8 + 1
            goto L36
        L4a:
            int[] r2 = p042bi.v.L0(r7)     // Catch: java.lang.Throwable -> L8f
        L4e:
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L8f
            if (r3 < r6) goto L5c
            int[] r11 = J3.x0.d(r11)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = "getCapabilities(...)"
            kotlin.jvm.internal.l.f(r11, r0)     // Catch: java.lang.Throwable -> L8f
            goto L7f
        L5c:
            int[] r3 = new int[r0]     // Catch: java.lang.Throwable -> L8f
            r3 = {x00d8: FILL_ARRAY_DATA , data: [17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9} // fill-array     // Catch: java.lang.Throwable -> L8f
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L8f
            r6.<init>()     // Catch: java.lang.Throwable -> L8f
            r7 = r1
        L67:
            if (r7 >= r0) goto L7b
            r8 = r3[r7]     // Catch: java.lang.Throwable -> L8f
            boolean r9 = r11.hasCapability(r8)     // Catch: java.lang.Throwable -> L8f
            if (r9 == 0) goto L78
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L8f
            r6.add(r8)     // Catch: java.lang.Throwable -> L8f
        L78:
            int r7 = r7 + 1
            goto L67
        L7b:
            int[] r11 = p042bi.v.L0(r6)     // Catch: java.lang.Throwable -> L8f
        L7f:
            int r0 = r2.length     // Catch: java.lang.Throwable -> L8f
            r5.writeInt(r0)     // Catch: java.lang.Throwable -> L8f
            int r0 = r2.length     // Catch: java.lang.Throwable -> L8f
            r3 = r1
        L85:
            if (r3 >= r0) goto L91
            r6 = r2[r3]     // Catch: java.lang.Throwable -> L8f
            r5.writeInt(r6)     // Catch: java.lang.Throwable -> L8f
            int r3 = r3 + 1
            goto L85
        L8f:
            r11 = move-exception
            goto Lb2
        L91:
            int r0 = r11.length     // Catch: java.lang.Throwable -> L8f
            r5.writeInt(r0)     // Catch: java.lang.Throwable -> L8f
            int r0 = r11.length     // Catch: java.lang.Throwable -> L8f
        L96:
            if (r1 >= r0) goto La0
            r2 = r11[r1]     // Catch: java.lang.Throwable -> L8f
            r5.writeInt(r2)     // Catch: java.lang.Throwable -> L8f
            int r1 = r1 + 1
            goto L96
        La0:
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L8f
            r5.close()     // Catch: java.lang.Throwable -> Lb8
            r4.close()
            byte[] r11 = r4.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r11, r0)
            return r11
        Lb2:
            throw r11     // Catch: java.lang.Throwable -> Lb3
        Lb3:
            r0 = move-exception
            Bd.c.g(r5, r11)     // Catch: java.lang.Throwable -> Lb8
            throw r0     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r11 = move-exception
            throw r11     // Catch: java.lang.Throwable -> Lba
        Lba:
            r0 = move-exception
            Bd.c.g(r4, r11)
            throw r0
    }

    public static final M5.EnumC1641a c(int r3) {
            if (r3 == 0) goto L16
            r0 = 1
            if (r3 != r0) goto L8
            M5.a r3 = M5.EnumC1641a.LINEAR
            return r3
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Could not convert "
            java.lang.String r2 = " to BackoffPolicy"
            java.lang.String r3 = J3.C1358q.d(r3, r1, r2)
            r0.<init>(r3)
            throw r0
        L16:
            M5.a r3 = M5.EnumC1641a.EXPONENTIAL
            return r3
    }

    public static final M5.s d(int r3) {
            if (r3 == 0) goto L2e
            r0 = 1
            if (r3 == r0) goto L2b
            r0 = 2
            if (r3 == r0) goto L28
            r0 = 3
            if (r3 == r0) goto L25
            r0 = 4
            if (r3 == r0) goto L22
            r0 = 5
            if (r3 != r0) goto L14
            M5.s r3 = M5.s.TEMPORARILY_UNMETERED
            return r3
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Could not convert "
            java.lang.String r2 = " to NetworkType"
            java.lang.String r3 = J3.C1358q.d(r3, r1, r2)
            r0.<init>(r3)
            throw r0
        L22:
            M5.s r3 = M5.s.METERED
            return r3
        L25:
            M5.s r3 = M5.s.NOT_ROAMING
            return r3
        L28:
            M5.s r3 = M5.s.UNMETERED
            return r3
        L2b:
            M5.s r3 = M5.s.CONNECTED
            return r3
        L2e:
            M5.s r3 = M5.s.NOT_REQUIRED
            return r3
    }

    public static final M5.A e(int r3) {
            if (r3 == 0) goto L16
            r0 = 1
            if (r3 != r0) goto L8
            M5.A r3 = M5.A.DROP_WORK_REQUEST
            return r3
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Could not convert "
            java.lang.String r2 = " to OutOfQuotaPolicy"
            java.lang.String r3 = J3.C1358q.d(r3, r1, r2)
            r0.<init>(r3)
            throw r0
        L16:
            M5.A r3 = M5.A.RUN_AS_NON_EXPEDITED_WORK_REQUEST
            return r3
    }

    public static final M5.C.b f(int r3) {
            if (r3 == 0) goto L2e
            r0 = 1
            if (r3 == r0) goto L2b
            r0 = 2
            if (r3 == r0) goto L28
            r0 = 3
            if (r3 == r0) goto L25
            r0 = 4
            if (r3 == r0) goto L22
            r0 = 5
            if (r3 != r0) goto L14
            M5.C$b r3 = M5.C.b.CANCELLED
            return r3
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Could not convert "
            java.lang.String r2 = " to State"
            java.lang.String r3 = J3.C1358q.d(r3, r1, r2)
            r0.<init>(r3)
            throw r0
        L22:
            M5.C$b r3 = M5.C.b.BLOCKED
            return r3
        L25:
            M5.C$b r3 = M5.C.b.FAILED
            return r3
        L28:
            M5.C$b r3 = M5.C.b.SUCCEEDED
            return r3
        L2b:
            M5.C$b r3 = M5.C.b.RUNNING
            return r3
        L2e:
            M5.C$b r3 = M5.C.b.ENQUEUED
            return r3
    }

    public static final int g(M5.s r3) {
            java.lang.String r0 = "networkType"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = U5.X.a.f22126c
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L3e
            r2 = 2
            if (r0 == r2) goto L3d
            r1 = 3
            if (r0 == r1) goto L3c
            r2 = 4
            if (r0 == r2) goto L3b
            r1 = 5
            if (r0 == r1) goto L3a
            M5.s r0 = M5.s.TEMPORARILY_UNMETERED
            if (r3 != r0) goto L21
            return r1
        L21:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not convert "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " to int"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L3a:
            return r2
        L3b:
            return r1
        L3c:
            return r2
        L3d:
            return r1
        L3e:
            r3 = 0
            return r3
    }

    public static final byte[] h(java.util.Set<M5.C1645e.a> r4) {
            java.lang.String r0 = "triggers"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto Lf
            r4 = 0
            byte[] r4 = new byte[r4]
            return r4
        Lf:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L59
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L59
            int r2 = r4.size()     // Catch: java.lang.Throwable -> L3f
            r1.writeInt(r2)     // Catch: java.lang.Throwable -> L3f
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L3f
        L24:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> L3f
            if (r2 == 0) goto L41
            java.lang.Object r2 = r4.next()     // Catch: java.lang.Throwable -> L3f
            M5.e$a r2 = (M5.C1645e.a) r2     // Catch: java.lang.Throwable -> L3f
            android.net.Uri r3 = r2.f12264a     // Catch: java.lang.Throwable -> L3f
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L3f
            r1.writeUTF(r3)     // Catch: java.lang.Throwable -> L3f
            boolean r2 = r2.f12265b     // Catch: java.lang.Throwable -> L3f
            r1.writeBoolean(r2)     // Catch: java.lang.Throwable -> L3f
            goto L24
        L3f:
            r4 = move-exception
            goto L53
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L3f
            r1.close()     // Catch: java.lang.Throwable -> L59
            r0.close()
            byte[] r4 = r0.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            return r4
        L53:
            throw r4     // Catch: java.lang.Throwable -> L54
        L54:
            r2 = move-exception
            Bd.c.g(r1, r4)     // Catch: java.lang.Throwable -> L59
            throw r2     // Catch: java.lang.Throwable -> L59
        L59:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L5b
        L5b:
            r1 = move-exception
            Bd.c.g(r0, r4)
            throw r1
    }

    public static final int i(M5.C.b r1) {
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = U5.X.a.f22124a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L20;
                case 2: goto L1e;
                case 3: goto L1c;
                case 4: goto L1a;
                case 5: goto L18;
                case 6: goto L16;
                default: goto L10;
            }
        L10:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L16:
            r1 = 5
            return r1
        L18:
            r1 = 4
            return r1
        L1a:
            r1 = 3
            return r1
        L1c:
            r1 = 2
            return r1
        L1e:
            r1 = 1
            return r1
        L20:
            r1 = 0
            return r1
    }

    public static final androidx.work.impl.utils.h j(byte[] r6) {
            java.lang.String r0 = "bytes"
            kotlin.jvm.internal.l.g(r6, r0)
            int r0 = r6.length
            if (r0 != 0) goto Lf
            androidx.work.impl.utils.h r6 = new androidx.work.impl.utils.h
            r0 = 0
            r6.<init>(r0)
            return r6
        Lf:
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r6)
            java.io.ObjectInputStream r6 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L50
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L50
            int r1 = r6.readInt()     // Catch: java.lang.Throwable -> L2c
            int[] r2 = new int[r1]     // Catch: java.lang.Throwable -> L2c
            r3 = 0
            r4 = r3
        L21:
            if (r4 >= r1) goto L2e
            int r5 = r6.readInt()     // Catch: java.lang.Throwable -> L2c
            r2[r4] = r5     // Catch: java.lang.Throwable -> L2c
            int r4 = r4 + 1
            goto L21
        L2c:
            r1 = move-exception
            goto L4a
        L2e:
            int r1 = r6.readInt()     // Catch: java.lang.Throwable -> L2c
            int[] r4 = new int[r1]     // Catch: java.lang.Throwable -> L2c
        L34:
            if (r3 >= r1) goto L3f
            int r5 = r6.readInt()     // Catch: java.lang.Throwable -> L2c
            r4[r3] = r5     // Catch: java.lang.Throwable -> L2c
            int r3 = r3 + 1
            goto L34
        L3f:
            androidx.work.impl.utils.h r1 = androidx.work.impl.utils.g.a(r4, r2)     // Catch: java.lang.Throwable -> L2c
            r6.close()     // Catch: java.lang.Throwable -> L50
            r0.close()
            return r1
        L4a:
            throw r1     // Catch: java.lang.Throwable -> L4b
        L4b:
            r2 = move-exception
            Bd.c.g(r6, r1)     // Catch: java.lang.Throwable -> L50
            throw r2     // Catch: java.lang.Throwable -> L50
        L50:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L52
        L52:
            r1 = move-exception
            Bd.c.g(r0, r6)
            throw r1
    }
}
