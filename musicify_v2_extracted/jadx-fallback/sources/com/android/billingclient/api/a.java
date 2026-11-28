package com.android.billingclient.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.android.billingclient.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0456a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile Bh.b f37622a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.Context f37623b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile p377s6.InterfaceC6270n f37624c;

        public /* synthetic */ C0456a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f37623b = r1
                return
        }

        public final com.android.billingclient.api.b a() {
                r4 = this;
                android.content.Context r0 = r4.f37623b
                s6.n r1 = r4.f37624c
                if (r1 == 0) goto L45
                Bh.b r1 = r4.f37622a
                if (r1 == 0) goto L3d
                Bh.b r1 = r4.f37622a
                r1.getClass()
                s6.n r1 = r4.f37624c
                if (r1 == 0) goto L29
                Bh.b r1 = r4.f37622a
                s6.n r2 = r4.f37624c
                boolean r3 = r4.b()
                if (r3 == 0) goto L23
                com.android.billingclient.api.h r3 = new com.android.billingclient.api.h
                r3.<init>(r1, r0, r2, r4)
                return r3
            L23:
                com.android.billingclient.api.b r3 = new com.android.billingclient.api.b
                r3.<init>(r1, r0, r2, r4)
                return r3
            L29:
                Bh.b r1 = r4.f37622a
                boolean r2 = r4.b()
                if (r2 == 0) goto L37
                com.android.billingclient.api.h r2 = new com.android.billingclient.api.h
                r2.<init>(r1, r0, r4)
                return r2
            L37:
                com.android.billingclient.api.b r2 = new com.android.billingclient.api.b
                r2.<init>(r1, r0, r4)
                return r2
            L3d:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Pending purchases for one-time products must be supported."
                r4.<init>(r0)
                throw r4
            L45:
                java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Please provide a valid listener for purchases updates."
                r4.<init>(r0)
                throw r4
        }

        public final boolean b() {
                r3 = this;
                r0 = 0
                android.content.Context r3 = r3.f37623b     // Catch: java.lang.Exception -> L1a
                android.content.pm.PackageManager r1 = r3.getPackageManager()     // Catch: java.lang.Exception -> L1a
                java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Exception -> L1a
                r2 = 128(0x80, float:1.8E-43)
                android.content.pm.ApplicationInfo r3 = r1.getApplicationInfo(r3, r2)     // Catch: java.lang.Exception -> L1a
                android.os.Bundle r3 = r3.metaData     // Catch: java.lang.Exception -> L1a
                java.lang.String r1 = "com.google.android.play.billingclient.enableBillingOverridesTesting"
                boolean r3 = r3.getBoolean(r1, r0)     // Catch: java.lang.Exception -> L1a
                return r3
            L1a:
                java.lang.String r3 = "BillingClient"
                com.google.android.gms.internal.play_billing.C.h(r3)
                return r0
        }
    }

    public abstract void a(p377s6.C6258b r1, p377s6.InterfaceC6259c r2);

    public abstract void b();

    public abstract com.android.billingclient.api.d c(android.app.Activity r1, com.android.billingclient.api.c r2);

    public abstract void d(com.android.billingclient.api.f r1, p377s6.InterfaceC6266j r2);

    public abstract void e(p377s6.C6272p r1, p377s6.InterfaceC6269m r2);

    public abstract void f(p377s6.InterfaceC6260d r1);
}
