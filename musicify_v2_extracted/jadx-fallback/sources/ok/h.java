package ok;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements jk.v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jk.y f67446a;

    public h(jk.y r2) {
            r1 = this;
            java.lang.String r0 = "client"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f67446a = r2
            return
    }

    public static int d(jk.D r1, int r2) {
            java.lang.String r0 = "Retry-After"
            java.lang.String r1 = jk.D.b(r0, r1)
            if (r1 != 0) goto L9
            return r2
        L9:
            java.lang.String r2 = "\\d+"
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            java.util.regex.Matcher r2 = r2.matcher(r1)
            boolean r2 = r2.matches()
            if (r2 == 0) goto L2c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "valueOf(header)"
            kotlin.jvm.internal.l.f(r1, r2)
            int r1 = r1.intValue()
            return r1
        L2c:
            r1 = 2147483647(0x7fffffff, float:NaN)
            return r1
    }

    @Override // jk.v
    public final jk.D a(ok.f r31) throws java.io.IOException {
            r30 = this;
            r1 = r30
            r2 = r31
            jk.A r0 = r2.f67438e
            nk.e r4 = r2.f67434a
            bi.x r5 = p042bi.x.f36258a
            r8 = r5
            r9 = 0
            r10 = 0
            r5 = r0
        Le:
            r0 = 1
        Lf:
            r4.getClass()
            java.lang.String r11 = "request"
            kotlin.jvm.internal.l.g(r5, r11)
            nk.c r11 = r4.f66196k
            if (r11 != 0) goto L17d
            monitor-enter(r4)
            boolean r11 = r4.f66197x     // Catch: java.lang.Throwable -> L169
            if (r11 != 0) goto L173
            boolean r11 = r4.l     // Catch: java.lang.Throwable -> L169
            if (r11 != 0) goto L16b
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L169
            monitor-exit(r4)
            if (r0 == 0) goto L89
            nk.d r0 = new nk.d
            nk.k r11 = r4.f66189c
            jk.u r12 = r5.f61278a
            boolean r13 = r12.f61461j
            jk.y r14 = r4.f66187a
            if (r13 == 0) goto L4e
            javax.net.ssl.SSLSocketFactory r13 = r14.f61495Q
            if (r13 == 0) goto L46
            javax.net.ssl.HostnameVerifier r15 = r14.f61499W
            r16 = 1
            jk.g r3 = r14.f61500X
            r24 = r3
            r22 = r13
            r23 = r15
            goto L56
        L46:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "CLEARTEXT-only client"
            r0.<init>(r1)
            throw r0
        L4e:
            r16 = 1
            r22 = 0
            r23 = 0
            r24 = 0
        L56:
            jk.a r17 = new jk.a
            jk.o r3 = r14.f61518x
            javax.net.SocketFactory r13 = r14.f61494M
            jk.b r15 = r14.f61493L
            java.net.Proxy r7 = r14.f61519y
            java.util.List<jk.z> r6 = r14.f61498V
            r20 = r3
            java.util.List<jk.k> r3 = r14.f61497U
            java.net.ProxySelector r14 = r14.f61492H
            r28 = r3
            java.lang.String r3 = r12.f61455d
            int r12 = r12.f61456e
            r18 = r3
            r27 = r6
            r26 = r7
            r19 = r12
            r21 = r13
            r29 = r14
            r25 = r15
            r17.<init>(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29)
            r3 = r17
            jk.p r6 = r4.f66190d
            r0.<init>(r11, r3, r4, r6)
            r4.f66194h = r0
            goto L8b
        L89:
            r16 = 1
        L8b:
            boolean r0 = r4.f66184H     // Catch: java.lang.Throwable -> Lf7
            if (r0 != 0) goto L15d
            jk.D r0 = r2.b(r5)     // Catch: java.lang.Throwable -> Lf7 java.io.IOException -> Lfa nk.l -> L127
            if (r9 == 0) goto Lbd
            jk.D$a r0 = r0.h()     // Catch: java.lang.Throwable -> Lb0
            jk.D$a r3 = r9.h()     // Catch: java.lang.Throwable -> Lb0
            r6 = 0
            r3.f61311g = r6     // Catch: java.lang.Throwable -> Lb0
            jk.D r3 = r3.a()     // Catch: java.lang.Throwable -> Lb0
            jk.F r5 = r3.f61299g     // Catch: java.lang.Throwable -> Lb0
            if (r5 != 0) goto Lb5
            r0.f61314j = r3     // Catch: java.lang.Throwable -> Lb0
            jk.D r0 = r0.a()     // Catch: java.lang.Throwable -> Lb0
        Lae:
            r9 = r0
            goto Lbf
        Lb0:
            r0 = move-exception
            r3 = r16
            goto L165
        Lb5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lb0
            java.lang.String r1 = "priorResponse.body != null"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb0
            throw r0     // Catch: java.lang.Throwable -> Lb0
        Lbd:
            r6 = 0
            goto Lae
        Lbf:
            nk.c r0 = r4.f66196k     // Catch: java.lang.Throwable -> Lf7
            jk.A r5 = r1.b(r9, r0)     // Catch: java.lang.Throwable -> Lf7
            if (r5 != 0) goto Lcc
            r3 = 0
            r4.e(r3)
            return r9
        Lcc:
            jk.F r0 = r9.f61299g     // Catch: java.lang.Throwable -> Lf7
            if (r0 == 0) goto Ld3
            kk.b.d(r0)     // Catch: java.lang.Throwable -> Lb0
        Ld3:
            int r10 = r10 + 1
            r0 = 20
            if (r10 > r0) goto Le0
            r3 = r16
            r4.e(r3)
            goto Le
        Le0:
            java.net.ProtocolException r0 = new java.net.ProtocolException     // Catch: java.lang.Throwable -> Lf7
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lf7
            r1.<init>()     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r2 = "Too many follow-up requests: "
            r1.append(r2)     // Catch: java.lang.Throwable -> Lf7
            r1.append(r10)     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lf7
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lf7
            throw r0     // Catch: java.lang.Throwable -> Lf7
        Lf7:
            r0 = move-exception
            r3 = 1
            goto L165
        Lfa:
            r0 = move-exception
            r6 = 0
            boolean r3 = r0 instanceof qk.a     // Catch: java.lang.Throwable -> Lf7
            r7 = 1
            r3 = r3 ^ r7
            boolean r3 = r1.c(r0, r4, r5, r3)     // Catch: java.lang.Throwable -> Lf7
            if (r3 == 0) goto L112
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> Lf7
            java.util.ArrayList r8 = p042bi.v.v0(r0, r8)     // Catch: java.lang.Throwable -> Lf7
            r4.e(r7)
            r0 = 0
            goto Lf
        L112:
            java.util.Iterator r1 = r8.iterator()     // Catch: java.lang.Throwable -> Lf7
        L116:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lf7
            if (r2 == 0) goto L126
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lf7
            java.lang.Exception r2 = (java.lang.Exception) r2     // Catch: java.lang.Throwable -> Lf7
            L0.a.g(r0, r2)     // Catch: java.lang.Throwable -> Lf7
            goto L116
        L126:
            throw r0     // Catch: java.lang.Throwable -> Lf7
        L127:
            r0 = move-exception
            r6 = 0
            java.io.IOException r3 = r0.f66231b     // Catch: java.lang.Throwable -> Lf7
            r7 = 0
            boolean r3 = r1.c(r3, r4, r5, r7)     // Catch: java.lang.Throwable -> Lf7
            if (r3 == 0) goto L141
            java.util.Collection r8 = (java.util.Collection) r8     // Catch: java.lang.Throwable -> Lf7
            java.io.IOException r0 = r0.f66230a     // Catch: java.lang.Throwable -> Lf7
            java.util.ArrayList r8 = p042bi.v.v0(r0, r8)     // Catch: java.lang.Throwable -> Lf7
            r3 = 1
            r4.e(r3)
            r0 = r7
            goto Lf
        L141:
            java.io.IOException r0 = r0.f66230a     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Throwable -> Lf7
            java.util.Iterator r1 = r8.iterator()     // Catch: java.lang.Throwable -> Lf7
        L14c:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> Lf7
            if (r2 == 0) goto L15c
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> Lf7
            java.lang.Exception r2 = (java.lang.Exception) r2     // Catch: java.lang.Throwable -> Lf7
            L0.a.g(r0, r2)     // Catch: java.lang.Throwable -> Lf7
            goto L14c
        L15c:
            throw r0     // Catch: java.lang.Throwable -> Lf7
        L15d:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Throwable -> Lf7
            java.lang.String r1 = "Canceled"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lf7
            throw r0     // Catch: java.lang.Throwable -> Lf7
        L165:
            r4.e(r3)
            throw r0
        L169:
            r0 = move-exception
            goto L17b
        L16b:
            java.lang.String r0 = "Check failed."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L169
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L169
            throw r1     // Catch: java.lang.Throwable -> L169
        L173:
            java.lang.String r0 = "cannot make a new request because the previous response is still open: please call response.close()"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L169
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L169
            throw r1     // Catch: java.lang.Throwable -> L169
        L17b:
            monitor-exit(r4)
            throw r0
        L17d:
            java.lang.String r0 = "Check failed."
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r0)
            throw r1
    }

    public final jk.A b(jk.D r10, nk.c r11) throws java.io.IOException {
            r9 = this;
            r0 = 0
            if (r11 == 0) goto La
            nk.g r1 = r11.f66162f
            if (r1 == 0) goto La
            jk.G r1 = r1.f66204b
            goto Lb
        La:
            r1 = r0
        Lb:
            int r2 = r10.f61296d
            jk.A r3 = r10.f61293a
            java.lang.String r3 = r3.f61279b
            r4 = 0
            r5 = 1
            r6 = 308(0x134, float:4.32E-43)
            r7 = 307(0x133, float:4.3E-43)
            if (r2 == r7) goto Lb3
            if (r2 == r6) goto Lb3
            r8 = 401(0x191, float:5.62E-43)
            if (r2 == r8) goto Lab
            r8 = 421(0x1a5, float:5.9E-43)
            if (r2 == r8) goto L84
            r11 = 503(0x1f7, float:7.05E-43)
            if (r2 == r11) goto L6e
            r11 = 407(0x197, float:5.7E-43)
            if (r2 == r11) goto L51
            r11 = 408(0x198, float:5.72E-43)
            if (r2 == r11) goto L34
            switch(r2) {
                case 300: goto Lb3;
                case 301: goto Lb3;
                case 302: goto Lb3;
                case 303: goto Lb3;
                default: goto L32;
            }
        L32:
            goto Le9
        L34:
            jk.y r9 = r9.f67446a
            boolean r9 = r9.f61513f
            if (r9 != 0) goto L3c
            goto Le9
        L3c:
            jk.D r9 = r10.f61302k
            if (r9 == 0) goto L46
            int r9 = r9.f61296d
            if (r9 != r11) goto L46
            goto Le9
        L46:
            int r9 = d(r10, r4)
            if (r9 <= 0) goto L4e
            goto Le9
        L4e:
            jk.A r9 = r10.f61293a
            return r9
        L51:
            kotlin.jvm.internal.l.d(r1)
            java.net.Proxy r10 = r1.f61321b
            java.net.Proxy$Type r10 = r10.type()
            java.net.Proxy$Type r11 = java.net.Proxy.Type.HTTP
            if (r10 != r11) goto L66
            jk.y r9 = r9.f67446a
            jk.b r9 = r9.f61493L
            r9.getClass()
            return r0
        L66:
            java.net.ProtocolException r9 = new java.net.ProtocolException
            java.lang.String r10 = "Received HTTP_PROXY_AUTH (407) code while not using proxy"
            r9.<init>(r10)
            throw r9
        L6e:
            jk.D r9 = r10.f61302k
            if (r9 == 0) goto L78
            int r9 = r9.f61296d
            if (r9 != r11) goto L78
            goto Le9
        L78:
            r9 = 2147483647(0x7fffffff, float:NaN)
            int r9 = d(r10, r9)
            if (r9 != 0) goto Le9
            jk.A r9 = r10.f61293a
            return r9
        L84:
            if (r11 == 0) goto Le9
            nk.d r9 = r11.f66159c
            jk.a r9 = r9.f66175b
            jk.u r9 = r9.f61331i
            java.lang.String r9 = r9.f61455d
            nk.g r1 = r11.f66162f
            jk.G r1 = r1.f66204b
            jk.a r1 = r1.f61320a
            jk.u r1 = r1.f61331i
            java.lang.String r1 = r1.f61455d
            boolean r9 = kotlin.jvm.internal.l.c(r9, r1)
            if (r9 == 0) goto L9f
            goto Le9
        L9f:
            nk.g r9 = r11.f66162f
            monitor-enter(r9)
            r9.f66213k = r5     // Catch: java.lang.Throwable -> La8
            monitor-exit(r9)
            jk.A r9 = r10.f61293a
            return r9
        La8:
            r10 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> La8
            throw r10
        Lab:
            jk.y r9 = r9.f67446a
            jk.b r9 = r9.f61514g
            r9.getClass()
            return r0
        Lb3:
            jk.y r9 = r9.f67446a
            boolean r11 = r9.f61515h
            if (r11 != 0) goto Lba
            goto Le9
        Lba:
            java.lang.String r11 = "Location"
            java.lang.String r11 = jk.D.b(r11, r10)
            if (r11 != 0) goto Lc3
            goto Le9
        Lc3:
            jk.A r1 = r10.f61293a
            jk.u r2 = r1.f61278a
            r2.getClass()
            jk.u$a r11 = r2.g(r11)
            if (r11 == 0) goto Ld5
            jk.u r11 = r11.b()
            goto Ld6
        Ld5:
            r11 = r0
        Ld6:
            if (r11 != 0) goto Ld9
            goto Le9
        Ld9:
            jk.u r2 = r1.f61278a
            java.lang.String r2 = r2.f61452a
            java.lang.String r8 = r11.f61452a
            boolean r2 = kotlin.jvm.internal.l.c(r8, r2)
            if (r2 != 0) goto Lea
            boolean r9 = r9.f61516j
            if (r9 != 0) goto Lea
        Le9:
            return r0
        Lea:
            jk.A$a r9 = r1.b()
            boolean r2 = G4.L.d(r3)
            if (r2 == 0) goto L131
            java.lang.String r2 = "PROPFIND"
            boolean r8 = r3.equals(r2)
            int r10 = r10.f61296d
            if (r8 != 0) goto L102
            if (r10 == r6) goto L102
            if (r10 != r7) goto L103
        L102:
            r4 = r5
        L103:
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L113
            if (r10 == r6) goto L113
            if (r10 == r7) goto L113
            java.lang.String r10 = "GET"
            r9.f(r10, r0)
            goto L11a
        L113:
            if (r4 == 0) goto L117
            jk.C r0 = r1.f61281d
        L117:
            r9.f(r3, r0)
        L11a:
            if (r4 != 0) goto L131
            java.lang.String r10 = "Transfer-Encoding"
            jk.t$a r0 = r9.f61286c
            r0.g(r10)
            java.lang.String r10 = "Content-Length"
            jk.t$a r0 = r9.f61286c
            r0.g(r10)
            java.lang.String r10 = "Content-Type"
            jk.t$a r0 = r9.f61286c
            r0.g(r10)
        L131:
            jk.u r10 = r1.f61278a
            boolean r10 = kk.b.a(r10, r11)
            if (r10 != 0) goto L140
            java.lang.String r10 = "Authorization"
            jk.t$a r0 = r9.f61286c
            r0.g(r10)
        L140:
            r9.f61284a = r11
            jk.A r9 = r9.b()
            return r9
    }

    public final boolean c(java.io.IOException r3, nk.e r4, jk.A r5, boolean r6) {
            r2 = this;
            jk.y r2 = r2.f67446a
            boolean r2 = r2.f61513f
            r5 = 0
            if (r2 != 0) goto L9
            goto L9b
        L9:
            if (r6 == 0) goto L10
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L10
            return r5
        L10:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L15
            return r5
        L15:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L20
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L9b
            if (r6 != 0) goto L9b
            goto L33
        L20:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L2e
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L2e
            goto L9b
        L2e:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L33
            return r5
        L33:
            nk.d r2 = r4.f66194h
            kotlin.jvm.internal.l.d(r2)
            int r3 = r2.f66180g
            r4 = 1
            if (r3 != 0) goto L47
            int r6 = r2.f66181h
            if (r6 != 0) goto L47
            int r6 = r2.f66182i
            if (r6 != 0) goto L47
            r2 = r5
            goto L99
        L47:
            jk.G r6 = r2.f66183j
            if (r6 == 0) goto L4c
            goto L94
        L4c:
            r6 = 0
            if (r3 > r4) goto L7f
            int r3 = r2.f66181h
            if (r3 > r4) goto L7f
            int r3 = r2.f66182i
            if (r3 <= 0) goto L58
            goto L7f
        L58:
            nk.e r3 = r2.f66176c
            nk.g r3 = r3.f66195j
            if (r3 != 0) goto L5f
            goto L7f
        L5f:
            monitor-enter(r3)
            int r0 = r3.l     // Catch: java.lang.Throwable -> L7c
            if (r0 == 0) goto L66
            monitor-exit(r3)
            goto L7f
        L66:
            jk.G r0 = r3.f66204b     // Catch: java.lang.Throwable -> L7c
            jk.a r0 = r0.f61320a     // Catch: java.lang.Throwable -> L7c
            jk.u r0 = r0.f61331i     // Catch: java.lang.Throwable -> L7c
            jk.a r1 = r2.f66175b     // Catch: java.lang.Throwable -> L7c
            jk.u r1 = r1.f61331i     // Catch: java.lang.Throwable -> L7c
            boolean r0 = kk.b.a(r0, r1)     // Catch: java.lang.Throwable -> L7c
            if (r0 != 0) goto L78
            monitor-exit(r3)
            goto L7f
        L78:
            jk.G r6 = r3.f66204b     // Catch: java.lang.Throwable -> L7c
            monitor-exit(r3)
            goto L7f
        L7c:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L7f:
            if (r6 == 0) goto L85
            r2.f66183j = r6
        L83:
            r2 = r4
            goto L99
        L85:
            nk.m$a r3 = r2.f66178e
            if (r3 == 0) goto L90
            boolean r3 = r3.a()
            if (r3 != r4) goto L90
            goto L94
        L90:
            nk.m r2 = r2.f66179f
            if (r2 != 0) goto L95
        L94:
            goto L83
        L95:
            boolean r2 = r2.a()
        L99:
            if (r2 != 0) goto L9c
        L9b:
            return r5
        L9c:
            return r4
    }
}
