package p457wb;

/* JADX INFO: renamed from: wb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6708a implements p476xb.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Map<java.lang.String, ? extends java.lang.Object> f82222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Map<java.lang.String, ? extends java.lang.Object> f82223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Long f82224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f82225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f82226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f82227f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f82228g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.storeapi.model.responses.SubscriptionStatus f82229h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.String f82230i;

    /* JADX INFO: renamed from: wb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0870a extends xb.d.b {
        @Override // xb.d.b
        public final java.util.List<p457wb.C6708a> a(com.apple.android.music.storeapi.modelprivate.Response r15) {
                r14 = this;
                com.apple.android.music.storeapi.modelprivate.Headers r14 = r15.getHeaders()
                java.lang.String r0 = "content-type"
                java.lang.String r14 = r14.get(r0)
                r0 = 1
                r1 = 0
                if (r14 == 0) goto L29
                java.lang.String r2 = "application/json"
                boolean r14 = Gj.w.E(r14, r2, r0)
                if (r14 != r0) goto L29
                com.google.gson.Gson r14 = new com.google.gson.Gson
                r14.<init>()
                java.lang.String r2 = r15.bodyAsString()
                java.lang.Class<Hb.i> r3 = Hb.i.class
                java.lang.Object r14 = r14.fromJson(r2, r3)
                Hb.i r14 = (Hb.i) r14
                r14 = r1
                goto L32
            L29:
                java.io.ByteArrayInputStream r14 = new java.io.ByteArrayInputStream
                byte[] r2 = r15.getBody()
                r14.<init>(r2)
            L32:
                java.lang.String r2 = "set-current-user"
                if (r14 == 0) goto L54
                java.util.Map r14 = Pb.e.e(r14)     // Catch: java.lang.Exception -> L3b
                goto L40
            L3b:
                java.util.List<xb.d$b> r14 = p476xb.h.f83749a
                java.util.List<xb.d$b> r14 = p476xb.h.f83749a
                r14 = r1
            L40:
                if (r14 == 0) goto L55
                boolean r3 = r14.containsKey(r2)
                if (r3 != r0) goto L55
                java.lang.Object r14 = r14.get(r2)
                boolean r3 = r14 instanceof java.util.Map
                if (r3 != 0) goto L51
                r14 = r1
            L51:
                java.util.Map r14 = (java.util.Map) r14
                goto L55
            L54:
                r14 = r1
            L55:
                bi.x r3 = p042bi.x.f36258a
                if (r14 == 0) goto L192
                boolean r4 = r14.isEmpty()
                if (r4 == 0) goto L61
                goto L192
            L61:
                java.lang.String r4 = "dsPersonId"
                java.lang.Object r4 = r14.get(r4)
                boolean r5 = r4 instanceof java.lang.String
                if (r5 != 0) goto L6c
                r4 = r1
            L6c:
                java.lang.String r4 = (java.lang.String) r4
                if (r4 == 0) goto L7a
                long r4 = java.lang.Long.parseLong(r4)
                java.lang.Long r4 = java.lang.Long.valueOf(r4)
                r8 = r4
                goto L7b
            L7a:
                r8 = r1
            L7b:
                com.apple.android.music.storeapi.modelprivate.Headers r4 = r15.getHeaders()
                java.util.Iterator r4 = r4.iterator()
            L83:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L9f
                java.lang.Object r5 = r4.next()
                r6 = r5
                kotlin.Pair r6 = (kotlin.Pair) r6
                java.lang.Object r6 = r6.getFirst()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.String r7 = "X-Set-Apple-Store-Front"
                boolean r6 = Gj.w.y(r6, r7, r0)
                if (r6 == 0) goto L83
                goto La0
            L9f:
                r5 = r1
            La0:
                kotlin.Pair r5 = (kotlin.Pair) r5
                if (r5 == 0) goto La9
                java.lang.Object r4 = r5.getSecond()
                goto Laa
            La9:
                r4 = r1
            Laa:
                boolean r5 = r4 instanceof java.lang.String
                if (r5 == 0) goto Lb1
                java.lang.String r4 = (java.lang.String) r4
                goto Lb2
            Lb1:
                r4 = r1
            Lb2:
                if (r4 != 0) goto Lec
                com.apple.android.music.storeapi.modelprivate.Headers r15 = r15.getHeaders()
                java.util.Iterator r15 = r15.iterator()
            Lbc:
                boolean r4 = r15.hasNext()
                if (r4 == 0) goto Ld8
                java.lang.Object r4 = r15.next()
                r5 = r4
                kotlin.Pair r5 = (kotlin.Pair) r5
                java.lang.Object r5 = r5.getFirst()
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String r6 = "X-Apple-Request-Store-Front"
                boolean r5 = Gj.w.y(r5, r6, r0)
                if (r5 == 0) goto Lbc
                goto Ld9
            Ld8:
                r4 = r1
            Ld9:
                kotlin.Pair r4 = (kotlin.Pair) r4
                if (r4 == 0) goto Le2
                java.lang.Object r15 = r4.getSecond()
                goto Le3
            Le2:
                r15 = r1
            Le3:
                boolean r0 = r15 instanceof java.lang.String
                if (r0 == 0) goto Leb
                java.lang.String r15 = (java.lang.String) r15
                r4 = r15
                goto Lec
            Leb:
                r4 = r1
            Lec:
                r9 = r4
                java.lang.String r15 = "xToken"
                java.lang.Object r15 = r14.get(r15)
                boolean r0 = r15 instanceof java.lang.String
                if (r0 != 0) goto Lf8
                r15 = r1
            Lf8:
                java.lang.String r15 = (java.lang.String) r15
                if (r15 != 0) goto L109
                java.lang.String r15 = "passwordToken"
                java.lang.Object r15 = r14.get(r15)
                boolean r0 = r15 instanceof java.lang.String
                if (r0 != 0) goto L107
                r15 = r1
            L107:
                java.lang.String r15 = (java.lang.String) r15
            L109:
                r10 = r15
                java.lang.String r15 = "accountFlags"
                java.lang.Object r15 = r14.get(r15)
                boolean r0 = r15 instanceof java.util.Map
                if (r0 != 0) goto L115
                r15 = r1
            L115:
                java.util.Map r15 = (java.util.Map) r15
                if (r15 == 0) goto L124
                com.google.gson.Gson r0 = new com.google.gson.Gson
                r0.<init>()
                java.lang.String r15 = r0.toJson(r15)
                r11 = r15
                goto L125
            L124:
                r11 = r1
            L125:
                java.lang.String r15 = "accountInfo"
                java.lang.Object r0 = r14.get(r15)
                boolean r4 = r0 instanceof java.util.Map
                if (r4 != 0) goto L130
                r0 = r1
            L130:
                java.util.Map r0 = (java.util.Map) r0
                if (r0 != 0) goto L150
                java.lang.Object r2 = r14.get(r2)
                boolean r4 = r2 instanceof java.util.Map
                if (r4 != 0) goto L13d
                r2 = r1
            L13d:
                java.util.Map r2 = (java.util.Map) r2
                if (r2 == 0) goto L14d
                java.lang.Object r15 = r2.get(r15)
                boolean r0 = r15 instanceof java.util.Map
                if (r0 != 0) goto L14a
                r15 = r1
            L14a:
                r0 = r15
                java.util.Map r0 = (java.util.Map) r0
            L14d:
                r6 = r0
                r7 = r2
                goto L152
            L150:
                r6 = r0
                r7 = r1
            L152:
                java.lang.String r15 = "privacyAcknowledgement"
                java.lang.Object r15 = r14.get(r15)
                boolean r0 = r15 instanceof java.util.Map
                if (r0 != 0) goto L15d
                goto L15e
            L15d:
                r1 = r15
            L15e:
                java.util.Map r1 = (java.util.Map) r1
                com.google.gson.Gson r15 = new com.google.gson.Gson
                r15.<init>()
                java.lang.String r12 = r15.toJson(r1)
                java.lang.String r15 = "subscriptionStatus"
                java.lang.Object r14 = r14.get(r15)
                com.google.gson.Gson r15 = new com.google.gson.Gson
                r15.<init>()
                com.google.gson.JsonElement r14 = r15.toJsonTree(r14)
                com.google.gson.Gson r15 = new com.google.gson.Gson
                r15.<init>()
                java.lang.Class<com.apple.android.music.storeapi.model.responses.SubscriptionStatus> r0 = com.apple.android.music.storeapi.model.responses.SubscriptionStatus.class
                java.lang.Object r14 = r15.fromJson(r14, r0)
                r13 = r14
                com.apple.android.music.storeapi.model.responses.SubscriptionStatus r13 = (com.apple.android.music.storeapi.model.responses.SubscriptionStatus) r13
                if (r6 == 0) goto L192
                wb.a r5 = new wb.a
                r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
                java.util.List r14 = Bd.c.l(r5)
                return r14
            L192:
                return r3
        }
    }

    public C6708a() {
            r9 = this;
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public C6708a(java.util.Map<java.lang.String, ? extends java.lang.Object> r1, java.util.Map<java.lang.String, ? extends java.lang.Object> r2, java.lang.Long r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.android.music.storeapi.model.responses.SubscriptionStatus r8) {
            r0 = this;
            r0.<init>()
            r0.f82222a = r1
            r0.f82223b = r2
            r0.f82224c = r3
            r0.f82225d = r4
            r0.f82226e = r5
            r0.f82227f = r6
            r0.f82228g = r7
            r0.f82229h = r8
            java.lang.Class<wb.a> r1 = p457wb.C6708a.class
            java.lang.String r1 = r1.getSimpleName()
            r0.f82230i = r1
            return
    }

    @Override // p476xb.d
    public final java.lang.Object a(p476xb.a r9, p150gi.c r10) {
            r8 = this;
            com.apple.android.music.storeapi.model.Account r9 = new com.apple.android.music.storeapi.model.Account
            r9.<init>()
            java.util.Map<java.lang.String, ? extends java.lang.Object> r10 = r8.f82222a
            java.lang.String r0 = ""
            r1 = 0
            if (r10 == 0) goto L1b
            java.lang.String r2 = "appleId"
            java.lang.Object r2 = r10.get(r2)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 != 0) goto L17
            r2 = r1
        L17:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L2f
        L1b:
            if (r10 == 0) goto L2b
            java.lang.String r2 = "accountName"
            java.lang.Object r2 = r10.get(r2)
            boolean r3 = r2 instanceof java.lang.String
            if (r3 != 0) goto L28
            r2 = r1
        L28:
            java.lang.String r2 = (java.lang.String) r2
            goto L2c
        L2b:
            r2 = r1
        L2c:
            if (r2 != 0) goto L2f
            r2 = r0
        L2f:
            r9.setId(r2)
            java.util.Map<java.lang.String, ? extends java.lang.Object> r2 = r8.f82223b
            java.lang.String r3 = "creditDisplay"
            if (r10 == 0) goto L45
            java.lang.Object r4 = r10.get(r3)
            boolean r5 = r4 instanceof java.lang.String
            if (r5 != 0) goto L41
            r4 = r1
        L41:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L58
        L45:
            if (r2 == 0) goto L54
            java.lang.Object r3 = r2.get(r3)
            boolean r4 = r3 instanceof java.lang.String
            if (r4 != 0) goto L50
            r3 = r1
        L50:
            java.lang.String r3 = (java.lang.String) r3
            r4 = r3
            goto L55
        L54:
            r4 = r1
        L55:
            if (r4 != 0) goto L58
            r4 = r0
        L58:
            r9.setCreditString(r4)
            r3 = 0
            java.lang.String r5 = "dsPersonId"
            if (r10 == 0) goto L73
            java.lang.Object r6 = r10.get(r5)
            boolean r7 = r6 instanceof java.lang.Long
            if (r7 != 0) goto L6a
            r6 = r1
        L6a:
            java.lang.Long r6 = (java.lang.Long) r6
            if (r6 == 0) goto L73
        L6e:
            long r5 = r6.longValue()
            goto L8f
        L73:
            java.lang.Long r6 = r8.f82224c
            if (r6 == 0) goto L78
            goto L6e
        L78:
            if (r2 == 0) goto L86
            java.lang.Object r5 = r2.get(r5)
            boolean r6 = r5 instanceof java.lang.Long
            if (r6 != 0) goto L83
            r5 = r1
        L83:
            java.lang.Long r5 = (java.lang.Long) r5
            goto L87
        L86:
            r5 = r1
        L87:
            if (r5 == 0) goto L8e
            long r5 = r5.longValue()
            goto L8f
        L8e:
            r5 = r3
        L8f:
            r9.setDsid(r5)
            if (r10 == 0) goto La2
            java.lang.String r5 = "address"
            java.lang.Object r10 = r10.get(r5)
            boolean r5 = r10 instanceof java.util.Map
            if (r5 != 0) goto L9f
            r10 = r1
        L9f:
            java.util.Map r10 = (java.util.Map) r10
            goto La3
        La2:
            r10 = r1
        La3:
            if (r10 == 0) goto Lb4
            java.lang.String r5 = "firstName"
            java.lang.Object r5 = r10.get(r5)
            boolean r6 = r5 instanceof java.lang.String
            if (r6 != 0) goto Lb0
            r5 = r1
        Lb0:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto Lb5
        Lb4:
            r5 = r0
        Lb5:
            r9.setFirstName(r5)
            if (r10 == 0) goto Lc9
            java.lang.String r5 = "lastName"
            java.lang.Object r10 = r10.get(r5)
            boolean r5 = r10 instanceof java.lang.String
            if (r5 != 0) goto Lc5
            r10 = r1
        Lc5:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto Lca
        Lc9:
            r10 = r0
        Lca:
            r9.setLastName(r10)
            java.lang.String r10 = r8.f82225d
            if (r10 != 0) goto Ld2
            r10 = r0
        Ld2:
            r9.setStoreFront(r10)
            java.lang.String r10 = r8.f82226e
            if (r10 != 0) goto Lff
            if (r2 == 0) goto Led
            java.lang.String r10 = "xToken"
            java.lang.Object r10 = r2.get(r10)
            boolean r5 = r10 instanceof java.lang.String
            if (r5 != 0) goto Le6
            r10 = r1
        Le6:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto Leb
            goto Led
        Leb:
            r1 = r10
            goto Lfd
        Led:
            if (r2 == 0) goto Lfd
            java.lang.String r10 = "passwordToken"
            java.lang.Object r10 = r2.get(r10)
            boolean r2 = r10 instanceof java.lang.String
            if (r2 != 0) goto Lfa
            goto Lfb
        Lfa:
            r1 = r10
        Lfb:
            java.lang.String r1 = (java.lang.String) r1
        Lfd:
            r8.f82226e = r1
        Lff:
            java.lang.String r10 = r8.f82226e
            if (r10 == 0) goto L10e
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.DeviceStoreInterface r1 = r1.f()
            r9.setxToken(r1, r10)
        L10e:
            java.lang.String r10 = r8.f82227f
            if (r10 != 0) goto L113
            r10 = r0
        L113:
            r9.setAccountFlagsJson(r10)
            java.lang.String r10 = r8.f82228g
            if (r10 != 0) goto L11b
            goto L11c
        L11b:
            r0 = r10
        L11c:
            r9.setPrivacyAcknowledgement(r0)
            com.apple.android.music.storeapi.model.responses.SubscriptionStatus r10 = r8.f82229h
            r9.setSubscriptionStatus(r10)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r0)
            r9.setLastSigninTimestamp(r10)
            long r0 = r9.getDsid()
            int r10 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r10 == 0) goto L15c
            java.lang.String r10 = r9.getId()
            int r10 = r10.length()
            if (r10 <= 0) goto L15c
            r9.toString()
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            r8.addAccount(r9)
            lb.b r8 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r8 = r8.a()
            r8.markActive(r9)
            goto L173
        L15c:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Account not valid "
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            java.lang.String r8 = r8.f82230i
            int r8 = android.util.Log.i(r8, r9)
            Nj.K.c(r8)
        L173:
            xb.d$a r8 = xb.d.a.Success
            return r8
    }

    @Override // p476xb.d
    public final xb.d.c type() {
            r0 = this;
            xb.d$c r0 = xb.d.c.CreateAccount
            return r0
    }
}
