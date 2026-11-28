package com.google.android.gms.flags.impl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.util.DynamiteApi
public class FlagProviderImpl extends Ae.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f52861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.content.SharedPreferences f52862g;

    public FlagProviderImpl() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f52861f = r0
            return
    }

    @Override // Ae.c
    public boolean getBooleanFlagValue(java.lang.String r1, boolean r2, int r3) {
            r0 = this;
            boolean r3 = r0.f52861f
            if (r3 != 0) goto L5
            return r2
        L5:
            android.content.SharedPreferences r0 = r0.f52862g
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            Be.a r3 = new Be.a     // Catch: java.lang.Exception -> L18
            r3.<init>(r0, r1, r2)     // Catch: java.lang.Exception -> L18
            java.lang.Object r0 = Ke.c.a(r3)     // Catch: java.lang.Exception -> L18
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> L18
            r2 = r0
            goto L2c
        L18:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r0.length()
            if (r1 == 0) goto L2c
            java.lang.String r1 = "Flag value not available, returning default: "
            r1.concat(r0)
        L2c:
            boolean r0 = r2.booleanValue()
            return r0
    }

    @Override // Ae.c
    public int getIntFlagValue(java.lang.String r1, int r2, int r3) {
            r0 = this;
            boolean r3 = r0.f52861f
            if (r3 != 0) goto L5
            return r2
        L5:
            android.content.SharedPreferences r0 = r0.f52862g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            Be.b r3 = new Be.b     // Catch: java.lang.Exception -> L18
            r3.<init>(r0, r1, r2)     // Catch: java.lang.Exception -> L18
            java.lang.Object r0 = Ke.c.a(r3)     // Catch: java.lang.Exception -> L18
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L18
            r2 = r0
            goto L2c
        L18:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r0.length()
            if (r1 == 0) goto L2c
            java.lang.String r1 = "Flag value not available, returning default: "
            r1.concat(r0)
        L2c:
            int r0 = r2.intValue()
            return r0
    }

    @Override // Ae.c
    public long getLongFlagValue(java.lang.String r1, long r2, int r4) {
            r0 = this;
            boolean r4 = r0.f52861f
            if (r4 != 0) goto L5
            return r2
        L5:
            android.content.SharedPreferences r0 = r0.f52862g
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            Be.c r3 = new Be.c     // Catch: java.lang.Exception -> L18
            r3.<init>(r0, r1, r2)     // Catch: java.lang.Exception -> L18
            java.lang.Object r0 = Ke.c.a(r3)     // Catch: java.lang.Exception -> L18
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Exception -> L18
            r2 = r0
            goto L2c
        L18:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r0.length()
            if (r1 == 0) goto L2c
            java.lang.String r1 = "Flag value not available, returning default: "
            r1.concat(r0)
        L2c:
            long r0 = r2.longValue()
            return r0
    }

    @Override // Ae.c
    public java.lang.String getStringFlagValue(java.lang.String r1, java.lang.String r2, int r3) {
            r0 = this;
            boolean r3 = r0.f52861f
            if (r3 != 0) goto L5
            goto L27
        L5:
            android.content.SharedPreferences r0 = r0.f52862g
            Be.d r3 = new Be.d     // Catch: java.lang.Exception -> L13
            r3.<init>(r0, r1, r2)     // Catch: java.lang.Exception -> L13
            java.lang.Object r0 = Ke.c.a(r3)     // Catch: java.lang.Exception -> L13
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = r0.length()
            if (r1 == 0) goto L27
            java.lang.String r1 = "Flag value not available, returning default: "
            r1.concat(r0)
        L27:
            return r2
    }

    @Override // Ae.c
    public void init(p441ve.a r3) {
            r2 = this;
            java.lang.Object r3 = p441ve.b.j1(r3)
            android.content.Context r3 = (android.content.Context) r3
            boolean r0 = r2.f52861f
            if (r0 == 0) goto Lb
            goto L30
        Lb:
            java.lang.String r0 = "com.google.android.gms"
            r1 = 0
            android.content.Context r3 = r3.createPackageContext(r0, r1)     // Catch: java.lang.Exception -> L1c android.content.pm.PackageManager.NameNotFoundException -> L30
            android.content.SharedPreferences r3 = Be.f.a(r3)     // Catch: java.lang.Exception -> L1c android.content.pm.PackageManager.NameNotFoundException -> L30
            r2.f52862g = r3     // Catch: java.lang.Exception -> L1c android.content.pm.PackageManager.NameNotFoundException -> L30
            r3 = 1
            r2.f52861f = r3     // Catch: java.lang.Exception -> L1c android.content.pm.PackageManager.NameNotFoundException -> L30
            return
        L1c:
            r2 = move-exception
            java.lang.String r2 = r2.getMessage()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            int r3 = r2.length()
            if (r3 == 0) goto L30
            java.lang.String r3 = "Could not retrieve sdk flags, continuing with defaults: "
            r3.concat(r2)
        L30:
            return
    }
}
