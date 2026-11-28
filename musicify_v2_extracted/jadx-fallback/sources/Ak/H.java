package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H<T> {
    public H() {
            r0 = this;
            r0.<init>()
            return
    }

    public static Ak.o b(Ak.G r29, java.lang.reflect.Method r30) {
            r0 = r29
            r1 = r30
            r2 = -1
            r3 = 0
            r4 = 1
            Ak.D$a r5 = new Ak.D$a
            r5.<init>(r0, r1)
            java.lang.annotation.Annotation[] r6 = r5.f603c
            int r7 = r6.length
            r8 = r3
        L10:
            java.lang.reflect.Method r9 = r5.f602b
            java.lang.String r10 = "HEAD"
            if (r8 >= r7) goto L166
            r12 = r6[r8]
            boolean r13 = r12 instanceof Bk.b
            if (r13 == 0) goto L2c
            Bk.b r12 = (Bk.b) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "DELETE"
            r5.b(r10, r9, r3)
        L27:
            r18 = r2
            r2 = r4
            goto L160
        L2c:
            boolean r13 = r12 instanceof Bk.f
            if (r13 == 0) goto L3c
            Bk.f r12 = (Bk.f) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "GET"
            r5.b(r10, r9, r3)
            goto L27
        L3c:
            boolean r13 = r12 instanceof Bk.g
            if (r13 == 0) goto L4a
            Bk.g r12 = (Bk.g) r12
            java.lang.String r9 = r12.value()
            r5.b(r10, r9, r3)
            goto L27
        L4a:
            boolean r10 = r12 instanceof Bk.n
            if (r10 == 0) goto L5a
            Bk.n r12 = (Bk.n) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "PATCH"
            r5.b(r10, r9, r4)
            goto L27
        L5a:
            boolean r10 = r12 instanceof Bk.o
            if (r10 == 0) goto L6a
            Bk.o r12 = (Bk.o) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "POST"
            r5.b(r10, r9, r4)
            goto L27
        L6a:
            boolean r10 = r12 instanceof Bk.p
            if (r10 == 0) goto L7a
            Bk.p r12 = (Bk.p) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "PUT"
            r5.b(r10, r9, r4)
            goto L27
        L7a:
            boolean r10 = r12 instanceof Bk.m
            if (r10 == 0) goto L8a
            Bk.m r12 = (Bk.m) r12
            java.lang.String r9 = r12.value()
            java.lang.String r10 = "OPTIONS"
            r5.b(r10, r9, r3)
            goto L27
        L8a:
            boolean r10 = r12 instanceof Bk.h
            if (r10 == 0) goto La0
            Bk.h r12 = (Bk.h) r12
            java.lang.String r9 = r12.method()
            java.lang.String r10 = r12.path()
            boolean r11 = r12.hasBody()
            r5.b(r9, r10, r11)
            goto L27
        La0:
            boolean r10 = r12 instanceof Bk.k
            if (r10 == 0) goto L130
            Bk.k r12 = (Bk.k) r12
            java.lang.String[] r10 = r12.value()
            int r13 = r10.length
            if (r13 == 0) goto L126
            boolean r12 = r12.allowUnsafeNonAsciiValues()
            jk.t$a r13 = new jk.t$a
            r13.<init>()
            int r14 = r10.length
            r15 = r3
        Lb8:
            if (r15 >= r14) goto L119
            r16 = r4
            r4 = r10[r15]
            r11 = 58
            int r11 = r4.indexOf(r11)
            if (r11 == r2) goto L10d
            if (r11 == 0) goto L10d
            int r17 = r4.length()
            r18 = r2
            int r2 = r17 + (-1)
            if (r11 == r2) goto L10d
            java.lang.String r2 = r4.substring(r3, r11)
            int r11 = r11 + 1
            java.lang.String r4 = r4.substring(r11)
            java.lang.String r4 = r4.trim()
            java.lang.String r11 = "Content-Type"
            boolean r11 = r11.equalsIgnoreCase(r2)
            if (r11 == 0) goto Lfd
            java.util.regex.Pattern r2 = jk.w.f61470e     // Catch: java.lang.IllegalArgumentException -> Lf1
            jk.w r2 = jk.w.a.a(r4)     // Catch: java.lang.IllegalArgumentException -> Lf1
            r5.f619t = r2     // Catch: java.lang.IllegalArgumentException -> Lf1
            goto L106
        Lf1:
            r0 = move-exception
            java.lang.String r1 = "Malformed content type: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r0, r1, r2)
            throw r0
        Lfd:
            if (r12 == 0) goto L103
            r13.d(r2, r4)
            goto L106
        L103:
            r13.a(r2, r4)
        L106:
            int r15 = r15 + 1
            r4 = r16
            r2 = r18
            goto Lb8
        L10d:
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            java.lang.String r1 = "@Headers value must be in the form \"Name: Value\". Found: \"%s\""
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L119:
            r18 = r2
            r16 = r4
            jk.t r2 = r13.e()
            r5.f618s = r2
            r2 = r16
            goto L160
        L126:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "@Headers annotation is empty."
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L130:
            r18 = r2
            r16 = r4
            boolean r2 = r12 instanceof Bk.l
            java.lang.String r4 = "Only one encoding annotation is allowed."
            if (r2 == 0) goto L14b
            boolean r2 = r5.f615p
            if (r2 != 0) goto L143
            r2 = r16
            r5.f616q = r2
            goto L160
        L143:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            r10 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r10, r4, r0)
            throw r0
        L14b:
            r2 = r16
            r10 = 0
            boolean r11 = r12 instanceof Bk.e
            if (r11 == 0) goto L160
            boolean r11 = r5.f616q
            if (r11 != 0) goto L159
            r5.f615p = r2
            goto L160
        L159:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r10, r4, r0)
            throw r0
        L160:
            int r8 = r8 + r2
            r4 = r2
            r2 = r18
            goto L10
        L166:
            r18 = r2
            java.lang.String r2 = r5.f613n
            if (r2 == 0) goto Lb0e
            boolean r2 = r5.f614o
            if (r2 != 0) goto L18d
            boolean r2 = r5.f616q
            if (r2 != 0) goto L183
            boolean r2 = r5.f615p
            if (r2 != 0) goto L179
            goto L18d
        L179:
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST)."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L183:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "Multipart can only be specified on HTTP methods with request body (e.g., @POST)."
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L18d:
            java.lang.annotation.Annotation[][] r2 = r5.f604d
            int r4 = r2.length
            Ak.z[] r7 = new Ak.z[r4]
            r5.f621v = r7
            r16 = 1
            int r7 = r4 + (-1)
            r8 = r3
        L199:
            if (r8 >= r4) goto L958
            Ak.z<?>[] r11 = r5.f621v
            java.lang.reflect.Type[] r12 = r5.f605e
            r12 = r12[r8]
            r13 = r2[r8]
            if (r8 != r7) goto L1a7
            r14 = 1
            goto L1a8
        L1a7:
            r14 = r3
        L1a8:
            if (r13 == 0) goto L922
            int r15 = r13.length
            r17 = 0
        L1ad:
            r20 = r2
            if (r3 >= r15) goto L917
            r2 = r13[r3]
            r21 = r3
            boolean r3 = r2 instanceof Bk.y
            r22 = r3
            java.lang.String r3 = "@Path parameters may not be used with @Url."
            r23 = r4
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            if (r22 == 0) goto L256
            r5.c(r8, r12)
            boolean r2 = r5.f612m
            if (r2 != 0) goto L24c
            boolean r2 = r5.f609i
            if (r2 != 0) goto L244
            boolean r2 = r5.f610j
            if (r2 != 0) goto L23a
            boolean r2 = r5.f611k
            if (r2 != 0) goto L230
            boolean r2 = r5.l
            if (r2 != 0) goto L226
            java.lang.String r2 = r5.f617r
            if (r2 != 0) goto L219
            r2 = 1
            r5.f612m = r2
            java.lang.Class<jk.u> r2 = jk.u.class
            if (r12 == r2) goto L207
            if (r12 == r4) goto L207
            java.lang.Class<java.net.URI> r2 = java.net.URI.class
            if (r12 == r2) goto L207
            boolean r2 = r12 instanceof java.lang.Class
            if (r2 == 0) goto L1fd
            r2 = r12
            java.lang.Class r2 = (java.lang.Class) r2
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "android.net.Uri"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L1fd
            goto L207
        L1fd:
            java.lang.String r0 = "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L207:
            Ak.z$n r2 = new Ak.z$n
            r2.<init>(r9, r8)
            r0 = r2
            r22 = r7
        L20f:
            r27 = r10
            r25 = r11
            r26 = r14
            r24 = r15
            goto L8ed
        L219:
            java.lang.String r0 = r5.f613n
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "@Url cannot be used with @%s URL"
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r1, r0)
            throw r0
        L226:
            java.lang.String r0 = "A @Url parameter must not come after a @QueryMap."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L230:
            r1 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @QueryName."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L23a:
            r1 = 0
            java.lang.String r0 = "A @Url parameter must not come after a @Query."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L244:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r3, r0)
            throw r0
        L24c:
            r1 = 0
            java.lang.String r0 = "Multiple @Url method annotations found."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L256:
            r22 = r7
            boolean r7 = r2 instanceof Bk.s
            r24 = r7
            Ak.G r7 = r5.f601a
            if (r24 == 0) goto L2f4
            r5.c(r8, r12)
            boolean r4 = r5.f610j
            if (r4 != 0) goto L2ea
            boolean r4 = r5.f611k
            if (r4 != 0) goto L2e0
            boolean r4 = r5.l
            if (r4 != 0) goto L2d6
            boolean r4 = r5.f612m
            if (r4 != 0) goto L2ce
            java.lang.String r3 = r5.f617r
            if (r3 == 0) goto L2c1
            r3 = 1
            r5.f609i = r3
            Bk.s r2 = (Bk.s) r2
            java.lang.String r3 = r2.value()
            java.util.regex.Pattern r4 = Ak.D.a.f600y
            java.util.regex.Matcher r4 = r4.matcher(r3)
            boolean r4 = r4.matches()
            if (r4 == 0) goto L2b0
            java.util.LinkedHashSet r4 = r5.f620u
            boolean r4 = r4.contains(r3)
            if (r4 == 0) goto L2a3
            r7.d(r12, r13)
            Ak.z$i r4 = new Ak.z$i
            boolean r2 = r2.encoded()
            r4.<init>(r9, r8, r3, r2)
            r0 = r4
            goto L20f
        L2a3:
            java.lang.String r0 = r5.f617r
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r1 = "URL \"%s\" does not contain \"{%s}\"."
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r1, r0)
            throw r0
        L2b0:
            java.util.regex.Pattern r0 = Ak.D.a.f599x
            java.lang.String r0 = r0.pattern()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r3}
            java.lang.String r1 = "@Path parameter name must match %s. Found: %s"
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r1, r0)
            throw r0
        L2c1:
            java.lang.String r0 = r5.f613n
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "@Path can only be used with relative url on @%s"
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r1, r0)
            throw r0
        L2ce:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r3, r0)
            throw r0
        L2d6:
            r1 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @QueryMap."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L2e0:
            r1 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @QueryName."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L2ea:
            r1 = 0
            java.lang.String r0 = "A @Path parameter must not come after a @Query."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L2f4:
            boolean r3 = r2 instanceof Bk.t
            r24 = r3
            java.lang.String r3 = "<String>)"
            r25 = r11
            java.lang.String r11 = " must include generic type (e.g., "
            r26 = r14
            java.lang.Class<java.lang.Iterable> r14 = java.lang.Iterable.class
            if (r24 == 0) goto L38a
            r5.c(r8, r12)
            Bk.t r2 = (Bk.t) r2
            java.lang.String r4 = r2.value()
            boolean r2 = r2.encoded()
            r24 = r15
            java.lang.Class r15 = Ak.K.e(r12)
            r27 = r10
            r10 = 1
            r5.f610j = r10
            boolean r10 = r14.isAssignableFrom(r15)
            if (r10 == 0) goto L363
            boolean r10 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L33e
            r3 = r12
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r3)
            r7.d(r3, r13)
            Ak.z$j r3 = new Ak.z$j
            r3.<init>(r4, r2)
            Ak.x r2 = new Ak.x
            r2.<init>(r3)
        L33b:
            r0 = r2
            goto L8ed
        L33e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r15.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r15.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L363:
            boolean r3 = r15.isArray()
            if (r3 == 0) goto L37f
            java.lang.Class r3 = r15.getComponentType()
            java.lang.Class r3 = Ak.D.a.a(r3)
            r7.d(r3, r13)
            Ak.z$j r3 = new Ak.z$j
            r3.<init>(r4, r2)
            Ak.y r2 = new Ak.y
            r2.<init>(r3)
            goto L33b
        L37f:
            r7.d(r12, r13)
            Ak.z$j r3 = new Ak.z$j
            r3.<init>(r4, r2)
        L387:
            r0 = r3
            goto L8ed
        L38a:
            r27 = r10
            r24 = r15
            boolean r10 = r2 instanceof Bk.v
            if (r10 == 0) goto L40f
            r5.c(r8, r12)
            Bk.v r2 = (Bk.v) r2
            boolean r2 = r2.encoded()
            java.lang.Class r4 = Ak.K.e(r12)
            r10 = 1
            r5.f611k = r10
            boolean r10 = r14.isAssignableFrom(r4)
            if (r10 == 0) goto L3e8
            boolean r10 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L3c3
            r3 = r12
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r3)
            r7.d(r3, r13)
            Ak.z$l r3 = new Ak.z$l
            r3.<init>(r2)
            Ak.x r2 = new Ak.x
            r2.<init>(r3)
            goto L33b
        L3c3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L3e8:
            boolean r3 = r4.isArray()
            if (r3 == 0) goto L405
            java.lang.Class r3 = r4.getComponentType()
            java.lang.Class r3 = Ak.D.a.a(r3)
            r7.d(r3, r13)
            Ak.z$l r3 = new Ak.z$l
            r3.<init>(r2)
            Ak.y r2 = new Ak.y
            r2.<init>(r3)
            goto L33b
        L405:
            r7.d(r12, r13)
            Ak.z$l r3 = new Ak.z$l
            r3.<init>(r2)
            goto L387
        L40f:
            boolean r10 = r2 instanceof Bk.u
            java.lang.String r15 = "Map must include generic types (e.g., Map<String, String>)"
            r28 = r10
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            if (r28 == 0) goto L476
            r5.c(r8, r12)
            java.lang.Class r3 = Ak.K.e(r12)
            r11 = 1
            r5.l = r11
            boolean r10 = r10.isAssignableFrom(r3)
            if (r10 == 0) goto L46c
            java.lang.reflect.Type r3 = Ak.K.f(r12, r3)
            boolean r10 = r3 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L464
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            r10 = 0
            java.lang.reflect.Type r14 = Ak.K.d(r10, r3)
            if (r4 != r14) goto L44e
            java.lang.reflect.Type r3 = Ak.K.d(r11, r3)
            r7.d(r3, r13)
            Ak.z$k r3 = new Ak.z$k
            Bk.u r2 = (Bk.u) r2
            boolean r2 = r2.encoded()
            r3.<init>(r8, r9, r2)
            goto L387
        L44e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@QueryMap keys must be of type String: "
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L464:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r15, r0)
            throw r0
        L46c:
            r1 = 0
            java.lang.String r0 = "@QueryMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L476:
            boolean r0 = r2 instanceof Bk.i
            if (r0 == 0) goto L500
            r5.c(r8, r12)
            Bk.i r2 = (Bk.i) r2
            java.lang.String r0 = r2.value()
            java.lang.Class r4 = Ak.K.e(r12)
            boolean r10 = r14.isAssignableFrom(r4)
            if (r10 == 0) goto L4d1
            boolean r10 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L4ac
            r3 = r12
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r3)
            r7.d(r3, r13)
            Ak.z$d r3 = new Ak.z$d
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r3.<init>(r0, r2)
            Ak.x r0 = new Ak.x
            r0.<init>(r3)
            goto L8ed
        L4ac:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L4d1:
            boolean r3 = r4.isArray()
            if (r3 == 0) goto L4f2
            java.lang.Class r3 = r4.getComponentType()
            java.lang.Class r3 = Ak.D.a.a(r3)
            r7.d(r3, r13)
            Ak.z$d r3 = new Ak.z$d
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r3.<init>(r0, r2)
            Ak.y r0 = new Ak.y
            r0.<init>(r3)
            goto L8ed
        L4f2:
            r7.d(r12, r13)
            Ak.z$d r3 = new Ak.z$d
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r3.<init>(r0, r2)
            goto L387
        L500:
            boolean r0 = r2 instanceof Bk.j
            if (r0 == 0) goto L56a
            java.lang.Class<jk.t> r0 = jk.t.class
            if (r12 != r0) goto L50f
            Ak.z$f r0 = new Ak.z$f
            r0.<init>(r9, r8)
            goto L8ed
        L50f:
            r5.c(r8, r12)
            java.lang.Class r0 = Ak.K.e(r12)
            boolean r3 = r10.isAssignableFrom(r0)
            if (r3 == 0) goto L560
            java.lang.reflect.Type r0 = Ak.K.f(r12, r0)
            boolean r3 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L558
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r0)
            if (r4 != r3) goto L542
            r10 = 1
            java.lang.reflect.Type r0 = Ak.K.d(r10, r0)
            r7.d(r0, r13)
            Ak.z$e r0 = new Ak.z$e
            Bk.j r2 = (Bk.j) r2
            boolean r2 = r2.allowUnsafeNonAsciiValues()
            r0.<init>(r8, r9, r2)
            goto L8ed
        L542:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@HeaderMap keys must be of type String: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L558:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r15, r0)
            throw r0
        L560:
            r1 = 0
            java.lang.String r0 = "@HeaderMap parameter type must be Map or Headers."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L56a:
            boolean r0 = r2 instanceof Bk.c
            if (r0 == 0) goto L5fd
            r5.c(r8, r12)
            boolean r0 = r5.f615p
            if (r0 == 0) goto L5f3
            Bk.c r2 = (Bk.c) r2
            java.lang.String r0 = r2.value()
            boolean r2 = r2.encoded()
            r10 = 1
            r5.f606f = r10
            java.lang.Class r4 = Ak.K.e(r12)
            boolean r10 = r14.isAssignableFrom(r4)
            if (r10 == 0) goto L5cc
            boolean r10 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L5a7
            r3 = r12
            java.lang.reflect.ParameterizedType r3 = (java.lang.reflect.ParameterizedType) r3
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r3)
            r7.d(r3, r13)
            Ak.z$b r3 = new Ak.z$b
            r3.<init>(r0, r2)
            Ak.x r0 = new Ak.x
            r0.<init>(r3)
            goto L8ed
        L5a7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r4.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L5cc:
            boolean r3 = r4.isArray()
            if (r3 == 0) goto L5e9
            java.lang.Class r3 = r4.getComponentType()
            java.lang.Class r3 = Ak.D.a.a(r3)
            r7.d(r3, r13)
            Ak.z$b r3 = new Ak.z$b
            r3.<init>(r0, r2)
            Ak.y r0 = new Ak.y
            r0.<init>(r3)
            goto L8ed
        L5e9:
            r7.d(r12, r13)
            Ak.z$b r3 = new Ak.z$b
            r3.<init>(r0, r2)
            goto L387
        L5f3:
            java.lang.String r0 = "@Field parameters can only be used with form encoding."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L5fd:
            boolean r0 = r2 instanceof Bk.d
            if (r0 == 0) goto L66c
            r5.c(r8, r12)
            boolean r0 = r5.f615p
            if (r0 == 0) goto L662
            java.lang.Class r0 = Ak.K.e(r12)
            boolean r3 = r10.isAssignableFrom(r0)
            if (r3 == 0) goto L658
            java.lang.reflect.Type r0 = Ak.K.f(r12, r0)
            boolean r3 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r3 == 0) goto L650
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            r10 = 0
            java.lang.reflect.Type r3 = Ak.K.d(r10, r0)
            if (r4 != r3) goto L63a
            r10 = 1
            java.lang.reflect.Type r0 = Ak.K.d(r10, r0)
            r7.d(r0, r13)
            r5.f606f = r10
            Ak.z$c r0 = new Ak.z$c
            Bk.d r2 = (Bk.d) r2
            boolean r2 = r2.encoded()
            r0.<init>(r8, r9, r2)
            goto L8ed
        L63a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "@FieldMap keys must be of type String: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L650:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r15, r0)
            throw r0
        L658:
            r1 = 0
            java.lang.String r0 = "@FieldMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L662:
            r1 = 0
            java.lang.String r0 = "@FieldMap parameters can only be used with form encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L66c:
            boolean r0 = r2 instanceof Bk.q
            r28 = r0
            java.lang.Class<jk.x$b> r0 = jk.x.b.class
            if (r28 == 0) goto L7d3
            r5.c(r8, r12)
            boolean r4 = r5.f616q
            if (r4 == 0) goto L7c9
            Bk.q r2 = (Bk.q) r2
            r10 = 1
            r5.f607g = r10
            java.lang.String r4 = r2.value()
            java.lang.Class r10 = Ak.K.e(r12)
            boolean r15 = r4.isEmpty()
            if (r15 == 0) goto L710
            boolean r2 = r14.isAssignableFrom(r10)
            Ak.z$m r4 = Ak.z.m.f748a
            java.lang.String r7 = "@Part annotation must supply a name or use MultipartBody.Part parameter type."
            if (r2 == 0) goto L6e1
            boolean r2 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L6bc
            r2 = r12
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r10 = 0
            java.lang.reflect.Type r2 = Ak.K.d(r10, r2)
            java.lang.Class r2 = Ak.K.e(r2)
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 == 0) goto L6b5
            Ak.x r0 = new Ak.x
            r0.<init>(r4)
            goto L8ed
        L6b5:
            java.lang.Object[] r0 = new java.lang.Object[r10]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r7, r0)
            throw r0
        L6bc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r10.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r10.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r2 = 0
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L6e1:
            r2 = 0
            boolean r3 = r10.isArray()
            if (r3 == 0) goto L700
            java.lang.Class r3 = r10.getComponentType()
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 == 0) goto L6f9
            Ak.y r0 = new Ak.y
            r0.<init>(r4)
            goto L8ed
        L6f9:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r7, r0)
            throw r0
        L700:
            boolean r0 = r0.isAssignableFrom(r10)
            if (r0 == 0) goto L709
            r0 = r4
            goto L8ed
        L709:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r7, r0)
            throw r0
        L710:
            java.lang.String r15 = "form-data; name=\""
            r28 = r2
            java.lang.String r2 = "\""
            java.lang.String r2 = F9.j.c(r15, r4, r2)
            java.lang.String r4 = r28.encoding()
            java.lang.String r15 = "Content-Disposition"
            java.lang.String r1 = "Content-Transfer-Encoding"
            java.lang.String[] r1 = new java.lang.String[]{r15, r2, r1, r4}
            jk.t r1 = jk.t.b.c(r1)
            boolean r2 = r14.isAssignableFrom(r10)
            java.lang.String r4 = "@Part parameters using the MultipartBody.Part must not include a part name in the annotation."
            if (r2 == 0) goto L784
            boolean r2 = r12 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L75f
            r2 = r12
            java.lang.reflect.ParameterizedType r2 = (java.lang.reflect.ParameterizedType) r2
            r10 = 0
            java.lang.reflect.Type r2 = Ak.K.d(r10, r2)
            java.lang.Class r3 = Ak.K.e(r2)
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto L758
            Ak.h r0 = r7.b(r2, r13, r6)
            Ak.z$g r2 = new Ak.z$g
            r2.<init>(r9, r8, r1, r0)
            Ak.x r0 = new Ak.x
            r0.<init>(r2)
            goto L8ed
        L758:
            java.lang.Object[] r0 = new java.lang.Object[r10]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r4, r0)
            throw r0
        L75f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r10.getSimpleName()
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = r10.getSimpleName()
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L784:
            boolean r2 = r10.isArray()
            if (r2 == 0) goto L7b0
            java.lang.Class r2 = r10.getComponentType()
            java.lang.Class r2 = Ak.D.a.a(r2)
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 != 0) goto L7a8
            Ak.h r0 = r7.b(r2, r13, r6)
            Ak.z$g r2 = new Ak.z$g
            r2.<init>(r9, r8, r1, r0)
            Ak.y r0 = new Ak.y
            r0.<init>(r2)
            goto L8ed
        L7a8:
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r4, r0)
            throw r0
        L7b0:
            r2 = 0
            boolean r0 = r0.isAssignableFrom(r10)
            if (r0 != 0) goto L7c2
            Ak.h r0 = r7.b(r12, r13, r6)
            Ak.z$g r3 = new Ak.z$g
            r3.<init>(r9, r8, r1, r0)
            goto L387
        L7c2:
            java.lang.Object[] r0 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r4, r0)
            throw r0
        L7c9:
            r2 = 0
            java.lang.String r0 = "@Part parameters can only be used with multipart encoding."
            java.lang.Object[] r1 = new java.lang.Object[r2]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L7d3:
            boolean r1 = r2 instanceof Bk.r
            if (r1 == 0) goto L858
            r5.c(r8, r12)
            boolean r1 = r5.f616q
            if (r1 == 0) goto L84e
            r3 = 1
            r5.f607g = r3
            java.lang.Class r1 = Ak.K.e(r12)
            boolean r10 = r10.isAssignableFrom(r1)
            if (r10 == 0) goto L844
            java.lang.reflect.Type r1 = Ak.K.f(r12, r1)
            boolean r10 = r1 instanceof java.lang.reflect.ParameterizedType
            if (r10 == 0) goto L83c
            java.lang.reflect.ParameterizedType r1 = (java.lang.reflect.ParameterizedType) r1
            r10 = 0
            java.lang.reflect.Type r11 = Ak.K.d(r10, r1)
            if (r4 != r11) goto L826
            java.lang.reflect.Type r1 = Ak.K.d(r3, r1)
            java.lang.Class r3 = Ak.K.e(r1)
            boolean r0 = r0.isAssignableFrom(r3)
            if (r0 != 0) goto L81c
            Ak.h r0 = r7.b(r1, r13, r6)
            Bk.r r2 = (Bk.r) r2
            Ak.z$h r1 = new Ak.z$h
            java.lang.String r2 = r2.encoding()
            r1.<init>(r9, r8, r0, r2)
        L819:
            r0 = r1
            goto L8ed
        L81c:
            java.lang.String r0 = "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L826:
            r1 = 0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "@PartMap keys must be of type String: "
            r0.<init>(r2)
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L83c:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r15, r0)
            throw r0
        L844:
            r1 = 0
            java.lang.String r0 = "@PartMap parameter type must be Map."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L84e:
            r1 = 0
            java.lang.String r0 = "@PartMap parameters can only be used with multipart encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L858:
            boolean r0 = r2 instanceof Bk.a
            if (r0 == 0) goto L898
            r5.c(r8, r12)
            boolean r0 = r5.f615p
            if (r0 != 0) goto L88e
            boolean r0 = r5.f616q
            if (r0 != 0) goto L88e
            boolean r0 = r5.f608h
            if (r0 != 0) goto L884
            Ak.h r0 = r7.b(r12, r13, r6)     // Catch: java.lang.RuntimeException -> L878
            r10 = 1
            r5.f608h = r10
            Ak.z$a r1 = new Ak.z$a
            r1.<init>(r9, r8, r0)
            goto L819
        L878:
            r0 = move-exception
            java.lang.String r1 = "Unable to create @Body converter for %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r12}
            java.lang.IllegalArgumentException r0 = Ak.K.l(r9, r0, r8, r1, r2)
            throw r0
        L884:
            java.lang.String r0 = "Multiple @Body method annotations found."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L88e:
            r1 = 0
            java.lang.String r0 = "@Body parameters cannot be used with form or multi-part encoding."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L898:
            boolean r0 = r2 instanceof Bk.x
            if (r0 == 0) goto L8ec
            r5.c(r8, r12)
            java.lang.Class r0 = Ak.K.e(r12)
            r16 = 1
            int r1 = r8 + (-1)
        L8a7:
            if (r1 < 0) goto L8e5
            Ak.z<?>[] r2 = r5.f621v
            r2 = r2[r1]
            boolean r3 = r2 instanceof Ak.z.o
            if (r3 == 0) goto L8e2
            Ak.z$o r2 = (Ak.z.o) r2
            java.lang.Class<T> r2 = r2.f751a
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L8bc
            goto L8e2
        L8bc:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "@Tag type "
            r2.<init>(r3)
            java.lang.String r3 = " is duplicate of "
            J3.I.b(r0, r2, r3)
            Ak.B r0 = Ak.A.f572a
            java.lang.String r0 = r0.a(r9, r1)
            r2.append(r0)
            java.lang.String r0 = " and would always overwrite its value."
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L8e2:
            int r1 = r1 + (-1)
            goto L8a7
        L8e5:
            Ak.z$o r1 = new Ak.z$o
            r1.<init>(r0)
            goto L819
        L8ec:
            r0 = 0
        L8ed:
            if (r0 != 0) goto L8f2
        L8ef:
            r16 = 1
            goto L8f7
        L8f2:
            if (r17 != 0) goto L90d
            r17 = r0
            goto L8ef
        L8f7:
            int r3 = r21 + 1
            r0 = r29
            r1 = r30
            r2 = r20
            r7 = r22
            r4 = r23
            r15 = r24
            r11 = r25
            r14 = r26
            r10 = r27
            goto L1ad
        L90d:
            java.lang.String r0 = "Multiple Retrofit annotations found, only one allowed."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L917:
            r23 = r4
            r22 = r7
            r27 = r10
            r25 = r11
            r26 = r14
            goto L927
        L922:
            r17 = 0
            r20 = r2
            goto L917
        L927:
            if (r17 != 0) goto L943
            if (r26 == 0) goto L939
            java.lang.Class r0 = Ak.K.e(r12)     // Catch: java.lang.NoClassDefFoundError -> L939
            java.lang.Class<kotlin.coroutines.Continuation> r1 = kotlin.coroutines.Continuation.class
            if (r0 != r1) goto L939
            r10 = 1
            r5.w = r10     // Catch: java.lang.NoClassDefFoundError -> L939
            r17 = 0
            goto L943
        L939:
            java.lang.String r0 = "No Retrofit annotation found."
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.lang.IllegalArgumentException r0 = Ak.K.k(r9, r8, r0, r1)
            throw r0
        L943:
            r25[r8] = r17
            r16 = 1
            int r8 = r8 + 1
            r0 = r29
            r1 = r30
            r2 = r20
            r7 = r22
            r4 = r23
            r10 = r27
            r3 = 0
            goto L199
        L958:
            r27 = r10
            java.lang.String r0 = r5.f617r
            if (r0 != 0) goto L971
            boolean r0 = r5.f612m
            if (r0 == 0) goto L963
            goto L971
        L963:
            java.lang.String r0 = r5.f613n
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "Missing either @%s URL or @Url parameter."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L971:
            boolean r0 = r5.f615p
            if (r0 != 0) goto L98d
            boolean r1 = r5.f616q
            if (r1 != 0) goto L98d
            boolean r1 = r5.f614o
            if (r1 != 0) goto L98d
            boolean r1 = r5.f608h
            if (r1 != 0) goto L982
            goto L98d
        L982:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Non-body HTTP method cannot contain @Body."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L98d:
            if (r0 == 0) goto L99f
            boolean r0 = r5.f606f
            if (r0 == 0) goto L994
            goto L99f
        L994:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Form-encoded method must contain at least one @Field."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L99f:
            boolean r0 = r5.f616q
            if (r0 == 0) goto L9b3
            boolean r0 = r5.f607g
            if (r0 == 0) goto L9a8
            goto L9b3
        L9a8:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Multipart method must contain at least one @Part."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
        L9b3:
            Ak.D r2 = new Ak.D
            r2.<init>(r5)
            java.lang.reflect.Type r0 = r30.getGenericReturnType()
            boolean r1 = Ak.K.g(r0)
            if (r1 != 0) goto Lb00
            java.lang.Class r1 = java.lang.Void.TYPE
            if (r0 == r1) goto Laf3
            java.lang.annotation.Annotation[] r0 = r30.getAnnotations()
            boolean r1 = r2.f598k
            java.lang.Class<Ak.E> r3 = Ak.E.class
            if (r1 == 0) goto La50
            java.lang.reflect.Type[] r4 = r30.getGenericParameterTypes()
            int r5 = r4.length
            r16 = 1
            int r5 = r5 + (-1)
            r4 = r4[r5]
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type[] r4 = r4.getActualTypeArguments()
            r10 = 0
            r4 = r4[r10]
            boolean r5 = r4 instanceof java.lang.reflect.WildcardType
            if (r5 == 0) goto L9f0
            java.lang.reflect.WildcardType r4 = (java.lang.reflect.WildcardType) r4
            java.lang.reflect.Type[] r4 = r4.getLowerBounds()
            r4 = r4[r10]
        L9f0:
            java.lang.Class r5 = Ak.K.e(r4)
            java.lang.Class<Ak.d> r6 = Ak.InterfaceC0950d.class
            if (r5 != r3) goto La07
            boolean r5 = r4 instanceof java.lang.reflect.ParameterizedType
            if (r5 == 0) goto La07
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r4 = Ak.K.d(r10, r4)
            r5 = r4
            r19 = r10
            r4 = 1
            goto La13
        La07:
            java.lang.Class r5 = Ak.K.e(r4)
            if (r5 == r6) goto La3c
            boolean r19 = Ak.K.i(r4)
            r5 = r4
            r4 = r10
        La13:
            Ak.K$b r7 = new Ak.K$b
            r11 = 1
            java.lang.reflect.Type[] r8 = new java.lang.reflect.Type[r11]
            r8[r10] = r5
            r5 = 0
            r7.<init>(r5, r6, r8)
            java.lang.Class<Ak.I> r5 = Ak.I.class
            boolean r5 = Ak.K.h(r5, r0)
            if (r5 == 0) goto La27
            goto La34
        La27:
            int r5 = r0.length
            int r5 = r5 + r11
            java.lang.annotation.Annotation[] r5 = new java.lang.annotation.Annotation[r5]
            Ak.J r6 = Ak.J.f632a
            r5[r10] = r6
            int r6 = r0.length
            java.lang.System.arraycopy(r0, r10, r5, r11, r6)
            r0 = r5
        La34:
            r5 = r4
            r6 = r19
            r4 = r30
        La39:
            r8 = r29
            goto La59
        La3c:
            java.lang.reflect.ParameterizedType r4 = (java.lang.reflect.ParameterizedType) r4
            java.lang.reflect.Type r0 = Ak.K.d(r10, r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s"
            r4 = r30
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r1, r0)
            throw r0
        La50:
            r4 = r30
            java.lang.reflect.Type r7 = r4.getGenericReturnType()
            r5 = 0
            r6 = 0
            goto La39
        La59:
            Ak.e r0 = r8.a(r7, r0)     // Catch: java.lang.RuntimeException -> Lae7
            java.lang.reflect.Type r7 = r0.a()
            java.lang.Class<jk.D> r9 = jk.D.class
            if (r7 == r9) goto Lac3
            if (r7 == r3) goto Lab8
            java.lang.String r3 = r2.f590c
            r9 = r27
            boolean r3 = r3.equals(r9)
            if (r3 == 0) goto La8b
            java.lang.Class<java.lang.Void> r3 = java.lang.Void.class
            boolean r3 = r3.equals(r7)
            if (r3 != 0) goto La8b
            boolean r3 = Ak.K.i(r7)
            if (r3 == 0) goto La80
            goto La8b
        La80:
            r10 = 0
            java.lang.Object[] r0 = new java.lang.Object[r10]
            java.lang.String r1 = "HEAD method must use Void or Unit as response type."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r1, r0)
            throw r0
        La8b:
            java.lang.annotation.Annotation[] r3 = r4.getAnnotations()
            Ak.h r4 = r8.c(r7, r3)     // Catch: java.lang.RuntimeException -> Laac
            jk.e$a r3 = r8.f627b
            if (r1 != 0) goto La9d
            Ak.o$a r1 = new Ak.o$a
            r1.<init>(r2, r3, r4, r0)
            return r1
        La9d:
            if (r5 == 0) goto Laa5
            Ak.o$c r1 = new Ak.o$c
            r1.<init>(r2, r3, r4, r0)
            return r1
        Laa5:
            Ak.o$b r1 = new Ak.o$b
            r5 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
        Laac:
            r0 = move-exception
            java.lang.String r1 = "Unable to create converter for %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r0, r1, r2)
            throw r0
        Lab8:
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Response must include generic type (e.g., Response<String>)"
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r1, r0)
            throw r0
        Lac3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'"
            r0.<init>(r1)
            java.lang.Class r1 = Ak.K.e(r7)
            java.lang.String r1 = r1.getName()
            r0.append(r1)
            java.lang.String r1 = "' is not a valid response body type. Did you mean ResponseBody?"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r0, r1)
            throw r0
        Lae7:
            r0 = move-exception
            java.lang.String r1 = "Unable to create call adapter for %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r7}
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r0, r1, r2)
            throw r0
        Laf3:
            r4 = r30
            r1 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "Service methods cannot return void."
            r2 = 0
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r1, r0)
            throw r0
        Lb00:
            r4 = r30
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "Method return type must not include a type variable or wildcard: %s"
            java.lang.IllegalArgumentException r0 = Ak.K.j(r4, r2, r1, r0)
            throw r0
        Lb0e:
            r1 = r3
            r2 = 0
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.String r1 = "HTTP method annotation is required (e.g., @GET, @POST, etc.)."
            java.lang.IllegalArgumentException r0 = Ak.K.j(r9, r2, r1, r0)
            throw r0
    }

    public abstract java.lang.Object a(java.lang.Object[] r1, java.lang.Object r2);
}
