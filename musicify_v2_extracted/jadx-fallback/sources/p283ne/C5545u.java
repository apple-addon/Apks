package p283ne;

/* JADX INFO: renamed from: ne.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5545u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F.b0 f66046a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static java.util.Locale f66047b;

    static {
            F.b0 r0 = new F.b0
            r0.<init>()
            p283ne.C5545u.f66046a = r0
            return
    }

    public static java.lang.String a(android.content.Context r2, int r3) {
            android.content.res.Resources r0 = r2.getResources()
            r1 = 0
            switch(r3) {
                case 1: goto L46;
                case 2: goto L3e;
                case 3: goto L36;
                case 4: goto L35;
                case 5: goto L2e;
                case 6: goto L35;
                case 7: goto L27;
                case 8: goto L26;
                case 9: goto L26;
                case 10: goto L26;
                case 11: goto L26;
                case 12: goto L8;
                case 13: goto L8;
                case 14: goto L8;
                case 15: goto L8;
                case 16: goto L26;
                case 17: goto L1f;
                case 18: goto L35;
                case 19: goto L8;
                case 20: goto L18;
                default: goto L8;
            }
        L8:
            java.lang.String r2 = java.lang.String.valueOf(r3)
            int r2 = r2.length()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            int r2 = r2 + 22
            r3.<init>(r2)
            return r1
        L18:
            java.lang.String r3 = "common_google_play_services_restricted_profile_title"
            java.lang.String r2 = e(r2, r3)
            return r2
        L1f:
            java.lang.String r3 = "common_google_play_services_sign_in_failed_title"
            java.lang.String r2 = e(r2, r3)
            return r2
        L26:
            return r1
        L27:
            java.lang.String r3 = "common_google_play_services_network_error_title"
            java.lang.String r2 = e(r2, r3)
            return r2
        L2e:
            java.lang.String r3 = "common_google_play_services_invalid_account_title"
            java.lang.String r2 = e(r2, r3)
            return r2
        L35:
            return r1
        L36:
            r2 = 2132018009(0x7f140359, float:1.9674313E38)
            java.lang.String r2 = r0.getString(r2)
            return r2
        L3e:
            r2 = 2132018019(0x7f140363, float:1.9674333E38)
            java.lang.String r2 = r0.getString(r2)
            return r2
        L46:
            r2 = 2132018012(0x7f14035c, float:1.9674319E38)
            java.lang.String r2 = r0.getString(r2)
            return r2
    }

    public static java.lang.String b(android.content.Context r3, int r4) {
            android.content.res.Resources r0 = r3.getResources()
            java.lang.String r1 = c(r3)
            r2 = 1
            if (r4 == r2) goto L8f
            r2 = 2
            if (r4 == r2) goto L75
            r2 = 3
            if (r4 == r2) goto L69
            r2 = 5
            if (r4 == r2) goto L62
            r2 = 7
            if (r4 == r2) goto L5b
            r2 = 9
            if (r4 == r2) goto L4f
            r2 = 20
            if (r4 == r2) goto L48
            switch(r4) {
                case 16: goto L41;
                case 17: goto L3a;
                case 18: goto L2e;
                default: goto L22;
            }
        L22:
            r3 = 2132018015(0x7f14035f, float:1.9674325E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L2e:
            r3 = 2132018020(0x7f140364, float:1.9674335E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L3a:
            java.lang.String r4 = "common_google_play_services_sign_in_failed_text"
            java.lang.String r3 = d(r3, r4, r1)
            return r3
        L41:
            java.lang.String r4 = "common_google_play_services_api_unavailable_text"
            java.lang.String r3 = d(r3, r4, r1)
            return r3
        L48:
            java.lang.String r4 = "common_google_play_services_restricted_profile_text"
            java.lang.String r3 = d(r3, r4, r1)
            return r3
        L4f:
            r3 = 2132018016(0x7f140360, float:1.9674327E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L5b:
            java.lang.String r4 = "common_google_play_services_network_error_text"
            java.lang.String r3 = d(r3, r4, r1)
            return r3
        L62:
            java.lang.String r4 = "common_google_play_services_invalid_account_text"
            java.lang.String r3 = d(r3, r4, r1)
            return r3
        L69:
            r3 = 2132018008(0x7f140358, float:1.967431E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L75:
            boolean r3 = p384se.b.a(r3)
            if (r3 == 0) goto L83
            r3 = 2132018021(0x7f140365, float:1.9674337E38)
            java.lang.String r3 = r0.getString(r3)
            return r3
        L83:
            r3 = 2132018018(0x7f140362, float:1.967433E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
        L8f:
            r3 = 2132018011(0x7f14035b, float:1.9674317E38)
            java.lang.Object[] r4 = new java.lang.Object[]{r1}
            java.lang.String r3 = r0.getString(r3, r4)
            return r3
    }

    public static java.lang.String c(android.content.Context r4) {
            java.lang.String r0 = r4.getPackageName()
            ue.b r1 = p423ue.c.a(r4)     // Catch: java.lang.Throwable -> L20
            android.content.Context r1 = r1.f76877a     // Catch: java.lang.Throwable -> L20
            android.content.pm.PackageManager r2 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L20
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: java.lang.Throwable -> L20
            r3 = 0
            android.content.pm.ApplicationInfo r1 = r1.getApplicationInfo(r0, r3)     // Catch: java.lang.Throwable -> L20
            java.lang.CharSequence r1 = r2.getApplicationLabel(r1)     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L20
            return r4
        L20:
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo()
            java.lang.String r4 = r4.name
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            if (r1 == 0) goto L2d
            return r0
        L2d:
            return r4
    }

    public static java.lang.String d(android.content.Context r1, java.lang.String r2, java.lang.String r3) {
            android.content.res.Resources r0 = r1.getResources()
            java.lang.String r1 = e(r1, r2)
            if (r1 != 0) goto L11
            r1 = 2132018015(0x7f14035f, float:1.9674325E38)
            java.lang.String r1 = r0.getString(r1)
        L11:
            android.content.res.Configuration r2 = r0.getConfiguration()
            java.util.Locale r2 = r2.locale
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r1 = java.lang.String.format(r2, r1, r3)
            return r1
    }

    public static java.lang.String e(android.content.Context r4, java.lang.String r5) {
            F.b0 r0 = p283ne.C5545u.f66046a
            monitor-enter(r0)
            android.content.res.Resources r1 = r4.getResources()     // Catch: java.lang.Throwable -> L24
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L24
            android.os.LocaleList r1 = r1.getLocales()     // Catch: java.lang.Throwable -> L24
            r2.f r2 = new r2.f     // Catch: java.lang.Throwable -> L24
            r2 = 0
            java.util.Locale r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L24
            java.util.Locale r2 = p283ne.C5545u.f66047b     // Catch: java.lang.Throwable -> L24
            boolean r2 = r1.equals(r2)     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L26
            r0.clear()     // Catch: java.lang.Throwable -> L24
            p283ne.C5545u.f66047b = r1     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r4 = move-exception
            goto L76
        L26:
            java.lang.Object r1 = r0.get(r5)     // Catch: java.lang.Throwable -> L24
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L30
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            return r1
        L30:
            int r1 = p206je.C5161h.f61156e     // Catch: java.lang.Throwable -> L24
            r1 = 0
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L24 android.content.pm.PackageManager.NameNotFoundException -> L3e
            java.lang.String r2 = "com.google.android.gms"
            android.content.res.Resources r4 = r4.getResourcesForApplication(r2)     // Catch: java.lang.Throwable -> L24 android.content.pm.PackageManager.NameNotFoundException -> L3e
            goto L3f
        L3e:
            r4 = r1
        L3f:
            if (r4 != 0) goto L43
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            goto L70
        L43:
            java.lang.String r2 = "string"
            java.lang.String r3 = "com.google.android.gms"
            int r2 = r4.getIdentifier(r5, r2, r3)     // Catch: java.lang.Throwable -> L24
            if (r2 != 0) goto L5a
            int r4 = r5.length()     // Catch: java.lang.Throwable -> L24
            int r4 = r4 + 18
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L24
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            goto L70
        L5a:
            java.lang.String r4 = r4.getString(r2)     // Catch: java.lang.Throwable -> L24
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L24
            if (r2 == 0) goto L71
            int r4 = r5.length()     // Catch: java.lang.Throwable -> L24
            int r4 = r4 + 20
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L24
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
        L70:
            return r1
        L71:
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            return r4
        L76:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L24
            throw r4
    }
}
