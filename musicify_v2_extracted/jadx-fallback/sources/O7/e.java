package O7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements zk.b<p434v6.a.C0853a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zk.c f14786a;

    public static void a(long r6, java.lang.String r8) {
            java.net.URL r0 = new java.net.URL     // Catch: java.lang.Exception -> L81
            java.lang.String r1 = "^http:"
            java.lang.String r2 = "https:"
            java.lang.String r8 = r8.replaceFirst(r1, r2)     // Catch: java.lang.Exception -> L81
            r0.<init>(r8)     // Catch: java.lang.Exception -> L81
            r0.getProtocol()     // Catch: java.lang.Exception -> L81
            r0.toString()     // Catch: java.lang.Exception -> L81
            java.util.regex.Pattern r8 = android.util.Patterns.WEB_URL     // Catch: java.lang.Exception -> L81
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L81
            java.util.regex.Matcher r8 = r8.matcher(r1)     // Catch: java.lang.Exception -> L81
            boolean r8 = r8.matches()     // Catch: java.lang.Exception -> L81
            if (r8 == 0) goto L7e
            java.net.URLConnection r8 = r0.openConnection()     // Catch: java.lang.Exception -> L81
            javax.net.ssl.HttpsURLConnection r8 = (javax.net.ssl.HttpsURLConnection) r8     // Catch: java.lang.Exception -> L81
            java.lang.String r1 = "GET"
            r8.setRequestMethod(r1)     // Catch: java.lang.Throwable -> L4d
            r1 = 5000(0x1388, float:7.006E-42)
            r8.setConnectTimeout(r1)     // Catch: java.lang.Throwable -> L4d
            r8.setReadTimeout(r1)     // Catch: java.lang.Throwable -> L4d
            r1 = 0
            r8.setUseCaches(r1)     // Catch: java.lang.Throwable -> L4d
            int r1 = r8.getResponseCode()     // Catch: java.lang.Throwable -> L4d
            long r2 = r8.getContentLengthLong()     // Catch: java.lang.Throwable -> L4d
            r4 = 10485760(0xa00000, double:5.180654E-317)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4f
            r0.toString()     // Catch: java.lang.Throwable -> L4d
            goto L76
        L4d:
            r6 = move-exception
            goto L7a
        L4f:
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L73
            r0.toString()     // Catch: java.lang.Throwable -> L4d
            java.io.InputStream r1 = r8.getInputStream()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L67
            p179i7.a.p(r0, r6, r1)     // Catch: java.lang.Throwable -> L67
            if (r1 == 0) goto L76
            r1.close()     // Catch: java.lang.Throwable -> L4d
            goto L76
        L67:
            r6 = move-exception
            if (r1 == 0) goto L72
            r1.close()     // Catch: java.lang.Throwable -> L6e
            goto L72
        L6e:
            r7 = move-exception
            r6.addSuppressed(r7)     // Catch: java.lang.Throwable -> L4d
        L72:
            throw r6     // Catch: java.lang.Throwable -> L4d
        L73:
            r0.toString()     // Catch: java.lang.Throwable -> L4d
        L76:
            r8.disconnect()     // Catch: java.lang.Exception -> L81
            return
        L7a:
            r8.disconnect()     // Catch: java.lang.Exception -> L81
            throw r6     // Catch: java.lang.Exception -> L81
        L7e:
            r0.toString()     // Catch: java.lang.Exception -> L81
        L81:
            return
    }

    @Override // zk.b
    public final void b() {
            r0 = this;
            return
    }

    @Override // zk.b
    public final void c(p434v6.a.C0853a r17) {
            r16 = this;
            r0 = r17
            v6.a$a r0 = (p434v6.a.C0853a) r0
            long r1 = r0.f77398d
            p179i7.a.m(r1)
            java.lang.String r1 = r0.f77396b
            boolean r1 = p179i7.e.e(r1)
            r2 = 0
            if (r1 == 0) goto Le1
            long r3 = r0.f77398d
            java.lang.String r1 = r0.f77396b
            r5 = 0
            if (r1 != 0) goto L1b
            goto Lbf
        L1b:
            boolean r6 = p179i7.e.e(r1)
            if (r6 == 0) goto L26
            boolean r6 = p179i7.a.h(r3)
            goto L2a
        L26:
            boolean r6 = p179i7.a.i(r3)
        L2a:
            if (r6 == 0) goto L30
            java.util.List r5 = java.util.Collections.EMPTY_LIST
            goto Lbf
        L30:
            i7.b[] r6 = p179i7.b.values()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            boolean r8 = p179i7.e.e(r1)
            if (r8 != 0) goto L45
            r7.add(r1)
        L42:
            r5 = r7
            goto Lbf
        L45:
            i7.i r8 = p179i7.a.e(r1)
            if (r8 != 0) goto L4f
            r7.add(r1)
            goto L42
        L4f:
            boolean r9 = p179i7.a.i(r3)
            r10 = 1
            if (r9 == 0) goto L69
            boolean r9 = p179i7.e.e(r1)
            if (r9 == 0) goto L61
            boolean r9 = p179i7.a.h(r3)
            goto L65
        L61:
            boolean r9 = p179i7.a.i(r3)
        L65:
            if (r9 != 0) goto L69
            r9 = r10
            goto L6a
        L69:
            r9 = r2
        L6a:
            if (r9 == 0) goto L74
            java.io.File r3 = p179i7.a.d(r3)
            java.io.File[] r5 = r3.listFiles()
        L74:
            int r3 = r8.f59715a
            if (r3 <= 0) goto L80
            int r4 = r8.f59716b
            if (r4 <= 0) goto L80
            float r4 = (float) r4
            float r3 = (float) r3
            float r4 = r4 / r3
            goto L82
        L80:
            r4 = 1065353216(0x3f800000, float:1.0)
        L82:
            java.lang.String r3 = p179i7.a.n(r10, r10, r1)
            if (r3 != 0) goto L8c
            r7.add(r1)
            goto L42
        L8c:
            r3 = r2
        L8d:
            int r10 = r6.length
            if (r3 >= r10) goto L42
            r10 = r6[r3]
            int r10 = r10.a()
            float r11 = (float) r10
            float r11 = r11 * r4
            int r11 = (int) r11
            boolean r12 = r8.f59717c
            java.lang.String r12 = p179i7.a.a(r10, r11, r12)
            if (r9 == 0) goto Lb5
            int r13 = r5.length
            r14 = r2
        La3:
            if (r14 >= r13) goto Lb5
            r15 = r5[r14]
            java.lang.String r15 = r15.getName()
            boolean r15 = r15.equals(r12)
            if (r15 == 0) goto Lb2
            goto Lbc
        Lb2:
            int r14 = r14 + 1
            goto La3
        Lb5:
            java.lang.String r10 = p179i7.a.n(r10, r11, r1)
            r7.add(r10)
        Lbc:
            int r3 = r3 + 1
            goto L8d
        Lbf:
            if (r5 == 0) goto Ldd
            r5.size()
            r5.toString()
            java.util.Iterator r1 = r5.iterator()
        Lcb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Ldd
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            long r3 = r0.f77398d
            a(r3, r2)
            goto Lcb
        Ldd:
            r1 = r16
            goto L194
        Le1:
            java.lang.String r1 = r0.f77396b
            if (r1 != 0) goto Le6
            goto Lfc
        Le6:
            i7.i r1 = p179i7.a.e(r1)
            if (r1 == 0) goto Lfc
            int r3 = r1.f59715a
            if (r3 <= 0) goto Lfc
            int r1 = r1.f59716b
            if (r1 <= 0) goto Lfc
            long r1 = r0.f77398d
            java.lang.String r0 = r0.f77396b
            a(r1, r0)
            goto Ldd
        Lfc:
            long r3 = r0.f77398d
            java.lang.String r0 = r0.f77396b
            java.net.URL r1 = new java.net.URL     // Catch: java.lang.Exception -> Ldd
            java.lang.String r5 = "^http:"
            java.lang.String r6 = "https:"
            java.lang.String r0 = r0.replaceFirst(r5, r6)     // Catch: java.lang.Exception -> Ldd
            r1.<init>(r0)     // Catch: java.lang.Exception -> Ldd
            java.util.regex.Pattern r0 = android.util.Patterns.WEB_URL     // Catch: java.lang.Exception -> Ldd
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Exception -> Ldd
            java.util.regex.Matcher r0 = r0.matcher(r5)     // Catch: java.lang.Exception -> Ldd
            boolean r0 = r0.matches()     // Catch: java.lang.Exception -> Ldd
            if (r0 != 0) goto L121
            r1.toString()     // Catch: java.lang.Exception -> Ldd
            goto Ldd
        L121:
            java.net.URLConnection r0 = r1.openConnection()     // Catch: java.lang.Exception -> Ldd
            r5 = r0
            javax.net.ssl.HttpsURLConnection r5 = (javax.net.ssl.HttpsURLConnection) r5     // Catch: java.lang.Exception -> Ldd
            java.lang.String r0 = "GET"
            r5.setRequestMethod(r0)     // Catch: java.lang.Throwable -> L147
            r0 = 5000(0x1388, float:7.006E-42)
            r5.setConnectTimeout(r0)     // Catch: java.lang.Throwable -> L147
            r5.setReadTimeout(r0)     // Catch: java.lang.Throwable -> L147
            r5.setUseCaches(r2)     // Catch: java.lang.Throwable -> L147
            int r0 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L147
            r6 = 200(0xc8, float:2.8E-43)
            if (r0 == r6) goto L149
            r1.toString()     // Catch: java.lang.Throwable -> L147
        L143:
            r5.disconnect()     // Catch: java.lang.Exception -> Ldd
            goto Ldd
        L147:
            r0 = move-exception
            goto L190
        L149:
            long r0 = r5.getContentLengthLong()     // Catch: java.lang.Throwable -> L147
            r6 = 10485760(0xa00000, double:5.180654E-317)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 <= 0) goto L155
            goto L143
        L155:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L147
            r0.<init>()     // Catch: java.lang.Throwable -> L147
            java.io.InputStream r1 = r5.getInputStream()     // Catch: java.lang.Throwable -> L147
            r6 = 8192(0x2000, float:1.148E-41)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L176
            r7 = r2
        L163:
            int r8 = r1.read(r6)     // Catch: java.lang.Throwable -> L176
            if (r8 <= 0) goto L179
            int r7 = r7 + r8
            r9 = 10485760(0xa00000, float:1.469368E-38)
            if (r7 <= r9) goto L172
            r1.close()     // Catch: java.lang.Throwable -> L147
            goto L143
        L172:
            r0.write(r6, r2, r8)     // Catch: java.lang.Throwable -> L176
            goto L163
        L176:
            r0 = move-exception
            r2 = r0
            goto L185
        L179:
            r1.close()     // Catch: java.lang.Throwable -> L147
            byte[] r0 = r0.toByteArray()     // Catch: java.lang.Throwable -> L147
            int r1 = r0.length     // Catch: java.lang.Throwable -> L147
            p179i7.a.o(r3, r0)     // Catch: java.lang.Throwable -> L147
            goto L143
        L185:
            if (r1 == 0) goto L18f
            r1.close()     // Catch: java.lang.Throwable -> L18b
            goto L18f
        L18b:
            r0 = move-exception
            r2.addSuppressed(r0)     // Catch: java.lang.Throwable -> L147
        L18f:
            throw r2     // Catch: java.lang.Throwable -> L147
        L190:
            r5.disconnect()     // Catch: java.lang.Exception -> Ldd
            throw r0     // Catch: java.lang.Exception -> Ldd
        L194:
            zk.c r0 = r1.f14786a
            r1 = 1
            r0.s(r1)
            return
    }

    @Override // zk.b
    public final void d(zk.c r3) {
            r2 = this;
            r2.f14786a = r3
            r0 = 1
            r3.s(r0)
            return
    }

    @Override // zk.b
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            return
    }
}
