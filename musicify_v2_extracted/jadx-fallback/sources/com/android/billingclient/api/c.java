package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f37657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.android.billingclient.api.c.C0457c f37658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.D f37659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList f37660d;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ArrayList f37661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.android.billingclient.api.c.C0457c.a f37662b;

        public final com.android.billingclient.api.c a() {
                r6 = this;
                r0 = 1
                r1 = 0
                java.util.ArrayList r2 = r6.f37661a
                if (r2 == 0) goto La5
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto La5
                java.util.ArrayList r2 = r6.f37661a
                if (r2 != 0) goto L11
                goto L2c
            L11:
                java.util.Iterator r2 = r2.iterator()
            L15:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L2c
                java.lang.Object r3 = r2.next()
                com.android.billingclient.api.c$b r3 = (com.android.billingclient.api.c.b) r3
                if (r3 == 0) goto L24
                goto L15
            L24:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "ProductDetailsParams cannot be null."
                r6.<init>(r0)
                throw r6
            L2c:
                com.android.billingclient.api.c r2 = new com.android.billingclient.api.c
                r2.<init>()
                java.util.ArrayList r3 = r6.f37661a
                java.lang.Object r3 = r3.get(r1)
                com.android.billingclient.api.c$b r3 = (com.android.billingclient.api.c.b) r3
                com.android.billingclient.api.e r3 = r3.f37663a
                org.json.JSONObject r3 = r3.f37679b
                java.lang.String r4 = "packageName"
                java.lang.String r3 = r3.optString(r4)
                boolean r3 = r3.isEmpty()
                r3 = r3 ^ r0
                r2.f37657a = r3
                com.android.billingclient.api.c$c$a r3 = r6.f37662b
                java.lang.String r4 = r3.f37669a
                boolean r4 = android.text.TextUtils.isEmpty(r4)
                r5 = 0
                if (r4 == 0) goto L5d
                boolean r4 = android.text.TextUtils.isEmpty(r5)
                if (r4 != 0) goto L5c
                goto L5d
            L5c:
                r0 = r1
            L5d:
                boolean r1 = android.text.TextUtils.isEmpty(r5)
                if (r0 == 0) goto L6e
                if (r1 == 0) goto L66
                goto L6e
            L66:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Please provide Old SKU purchase information(token/id) or original external transaction id, not both."
                r6.<init>(r0)
                throw r6
            L6e:
                boolean r4 = r3.f37670b
                if (r4 != 0) goto L7f
                if (r0 != 0) goto L7f
                if (r1 != 0) goto L77
                goto L7f
            L77:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Old SKU purchase information(token/id) or original external transaction id must be provided."
                r6.<init>(r0)
                throw r6
            L7f:
                com.android.billingclient.api.c$c r0 = new com.android.billingclient.api.c$c
                r0.<init>()
                java.lang.String r1 = r3.f37669a
                r0.f37667a = r1
                int r1 = r3.f37671c
                r0.f37668b = r1
                r2.f37658b = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f37660d = r0
                java.util.ArrayList r6 = r6.f37661a
                if (r6 == 0) goto L9e
                com.google.android.gms.internal.play_billing.D r6 = com.google.android.gms.internal.play_billing.D.y(r6)
                goto La2
            L9e:
                com.google.android.gms.internal.play_billing.A r6 = com.google.android.gms.internal.play_billing.D.f53943b
                com.google.android.gms.internal.play_billing.J r6 = com.google.android.gms.internal.play_billing.J.f53966e
            La2:
                r2.f37659c = r6
                return r2
            La5:
                java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Details of the products must be provided."
                r6.<init>(r0)
                throw r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.android.billingclient.api.e f37663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f37664b;

        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public com.android.billingclient.api.e f37665a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.lang.String f37666b;
        }

        public /* synthetic */ b(com.android.billingclient.api.c.b.a r2) {
                r1 = this;
                r1.<init>()
                com.android.billingclient.api.e r0 = r2.f37665a
                r1.f37663a = r0
                java.lang.String r2 = r2.f37666b
                r1.f37664b = r2
                return
        }
    }

    /* JADX INFO: renamed from: com.android.billingclient.api.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0457c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f37667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37668b;

        /* JADX INFO: renamed from: com.android.billingclient.api.c$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public java.lang.String f37669a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public boolean f37670b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f37671c;
        }
    }
}
