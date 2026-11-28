package com.apple.android.music.storeapi.protocolactions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetCookiesProtocolAction implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f50588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f50589b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p476xb.d> a(com.apple.android.music.storeapi.modelprivate.Response r7) {
                r6 = this;
                java.lang.String r6 = "name"
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                com.apple.android.music.storeapi.modelprivate.Headers r1 = r7.getHeaders()
                java.lang.String r2 = "content-type"
                java.lang.String r1 = r1.get(r2)
                r2 = 0
                if (r1 == 0) goto La5
                java.lang.String r3 = "application/json"
                r4 = 1
                boolean r1 = Gj.w.E(r1, r3, r4)
                if (r1 != r4) goto La5
                com.google.gson.Gson r1 = new com.google.gson.Gson     // Catch: java.lang.Exception -> L3e
                r1.<init>()     // Catch: java.lang.Exception -> L3e
                java.lang.String r7 = r7.bodyAsString()     // Catch: java.lang.Exception -> L3e
                com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$Factory$create$jsonMap$1 r3 = new com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$Factory$create$jsonMap$1     // Catch: java.lang.Exception -> L3e
                r3.<init>()     // Catch: java.lang.Exception -> L3e
                java.lang.reflect.Type r3 = r3.getType()     // Catch: java.lang.Exception -> L3e
                java.lang.Object r7 = r1.fromJson(r7, r3)     // Catch: java.lang.Exception -> L3e
                java.util.Map r7 = (java.util.Map) r7     // Catch: java.lang.Exception -> L3e
                if (r7 == 0) goto L40
                java.lang.String r1 = "setCookies"
                java.lang.Object r7 = r7.get(r1)     // Catch: java.lang.Exception -> L3e
                goto L41
            L3e:
                r6 = move-exception
                goto La1
            L40:
                r7 = r2
            L41:
                boolean r1 = r7 instanceof java.util.List     // Catch: java.lang.Exception -> L3e
                if (r1 == 0) goto L48
                r2 = r7
                java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Exception -> L3e
            L48:
                if (r2 == 0) goto Le4
                java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch: java.lang.Exception -> L3e
                java.util.Iterator r7 = r2.iterator()     // Catch: java.lang.Exception -> L3e
            L50:
                boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L3e
                if (r1 == 0) goto L9e
                java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L3e
                java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Exception -> L3e
                java.lang.Object r2 = r1.get(r6)     // Catch: java.lang.Exception -> L3e
                java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L3e
                if (r2 == 0) goto L50
                java.util.LinkedHashMap r3 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L3e
                r3.<init>()     // Catch: java.lang.Exception -> L3e
                java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Exception -> L3e
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> L3e
            L71:
                boolean r4 = r1.hasNext()     // Catch: java.lang.Exception -> L3e
                if (r4 == 0) goto L95
                java.lang.Object r4 = r1.next()     // Catch: java.lang.Exception -> L3e
                java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Exception -> L3e
                java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Exception -> L3e
                java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L3e
                boolean r5 = kotlin.jvm.internal.l.c(r5, r6)     // Catch: java.lang.Exception -> L3e
                if (r5 != 0) goto L71
                java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Exception -> L3e
                java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Exception -> L3e
                r3.put(r5, r4)     // Catch: java.lang.Exception -> L3e
                goto L71
            L95:
                com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a r1 = new com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a     // Catch: java.lang.Exception -> L3e
                r1.<init>(r2, r3)     // Catch: java.lang.Exception -> L3e
                r0.add(r1)     // Catch: java.lang.Exception -> L3e
                goto L50
            L9e:
                kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L3e
                goto Le4
            La1:
                r6.getMessage()
                goto Le4
            La5:
                java.util.Map r6 = p476xb.e.a(r7)
                if (r6 == 0) goto Lb9
                java.lang.String r7 = "set-cookies"
                java.lang.Object r6 = r6.get(r7)
                boolean r7 = r6 instanceof java.util.Map
                if (r7 != 0) goto Lb6
                goto Lb7
            Lb6:
                r2 = r6
            Lb7:
                java.util.Map r2 = (java.util.Map) r2
            Lb9:
                if (r2 == 0) goto Le4
                java.util.Set r6 = r2.entrySet()
                java.util.Iterator r6 = r6.iterator()
            Lc3:
                boolean r7 = r6.hasNext()
                if (r7 == 0) goto Le4
                java.lang.Object r7 = r6.next()
                java.util.Map$Entry r7 = (java.util.Map.Entry) r7
                java.lang.Object r1 = r7.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r7 = r7.getValue()
                java.util.Map r7 = (java.util.Map) r7
                com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a r2 = new com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a
                r2.<init>(r1, r7)
                r0.add(r2)
                goto Lc3
            Le4:
                boolean r6 = r0.isEmpty()
                if (r6 != 0) goto Lf4
                com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction r6 = new com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction
                r6.<init>(r0)
                java.util.List r6 = Bd.c.l(r6)
                return r6
            Lf4:
                bi.x r6 = p042bi.x.f36258a
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f50590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.Map<java.lang.String, java.lang.String> f50591b;

        public a(java.lang.String r2, java.util.Map<java.lang.String, java.lang.String> r3) {
                r1 = this;
                java.lang.String r0 = "name"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "attributes"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.f50590a = r2
                r1.f50591b = r3
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a r5 = (com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction.a) r5
                java.lang.String r1 = r5.f50590a
                java.lang.String r3 = r4.f50590a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.util.Map<java.lang.String, java.lang.String> r4 = r4.f50591b
                java.util.Map<java.lang.String, java.lang.String> r5 = r5.f50591b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r1 = this;
                java.lang.String r0 = r1.f50590a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                java.util.Map<java.lang.String, java.lang.String> r1 = r1.f50591b
                int r1 = r1.hashCode()
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CookieData(name="
                r0.<init>(r1)
                java.lang.String r1 = r2.f50590a
                r0.append(r1)
                java.lang.String r1 = ", attributes="
                r0.append(r1)
                java.util.Map<java.lang.String, java.lang.String> r2 = r2.f50591b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public SetCookiesProtocolAction(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f50588a = r1
            java.lang.Class<com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction> r1 = com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f50589b = r1
            return
    }

    public static java.lang.String b(java.lang.String r6, java.util.Map r7) {
            java.lang.String r0 = "="
            java.lang.StringBuilder r6 = A.e.e(r6, r0)
            java.lang.String r1 = "value"
            java.lang.Object r2 = r7.get(r1)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L12
            java.lang.String r2 = ""
        L12:
            r6.append(r2)
            java.util.Set r7 = r7.entrySet()
            java.util.Iterator r7 = r7.iterator()
        L1d:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L5f
            java.lang.Object r2 = r7.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r4 = 1
            boolean r5 = Gj.w.y(r3, r1, r4)
            if (r5 == 0) goto L3d
            goto L1d
        L3d:
            java.lang.String r5 = "isHttpOnly"
            boolean r5 = Gj.w.y(r3, r5, r4)
            if (r5 == 0) goto L4b
            java.lang.String r2 = "; HttpOnly"
            r6.append(r2)
            goto L1d
        L4b:
            java.lang.String r5 = "isSecure"
            boolean r4 = Gj.w.y(r3, r5, r4)
            if (r4 == 0) goto L59
            java.lang.String r2 = "; secure"
            r6.append(r2)
            goto L1d
        L59:
            java.lang.String r4 = "; "
            G4.A.c(r6, r4, r3, r0, r2)
            goto L1d
        L5f:
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "toString(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            return r6
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r6, p150gi.c r7) {
            r5 = this;
            java.util.ArrayList r6 = r5.f50588a
            r6.size()
            lb.b r7 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface r7 = r7.e()
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            com.apple.android.music.storeapi.model.Account r0 = r0.activeAccount()
            if (r0 == 0) goto L20
            long r0 = r0.getDsid()
            goto L22
        L20:
            r0 = 0
        L22:
            java.util.Iterator r6 = r6.iterator()
        L26:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L51
            java.lang.Object r2 = r6.next()
            com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a r2 = (com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction.a) r2
            java.lang.String r3 = r2.f50590a     // Catch: java.lang.Exception -> L3e
            java.util.Map<java.lang.String, java.lang.String> r4 = r2.f50591b     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = b(r3, r4)     // Catch: java.lang.Exception -> L3e
            r7.setCookieFromHeaderValue(r3, r0)     // Catch: java.lang.Exception -> L3e
            goto L26
        L3e:
            r3 = move-exception
            java.lang.String r2 = r2.f50590a
            java.lang.String r4 = "Could not parse cookie: "
            java.lang.String r2 = A.b.e(r4, r2)
            java.lang.String r4 = r5.f50589b
            int r2 = android.util.Log.e(r4, r2, r3)
            Nj.K.c(r2)
            goto L26
        L51:
            xb.d$a r5 = xb.d.a.Success
            return r5
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.SetCookies
            return r0
    }
}
