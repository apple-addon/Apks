package Dg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.Serializable f2866a;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r1.f2866a = r0
            return
    }

    public c(java.lang.String r1, Mf.e r2) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            r0.f2866a = r1
            return
        L8:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "url must not be null."
            r0.<init>(r1)
            throw r0
    }

    public static void a(Ag.a r2, Dg.k r3) {
            java.lang.String r0 = r3.f2890a
            if (r0 == 0) goto L9
            java.lang.String r1 = "X-CRASHLYTICS-GOOGLE-APP-ID"
            r2.c(r1, r0)
        L9:
            java.lang.String r0 = "X-CRASHLYTICS-API-CLIENT-TYPE"
            java.lang.String r1 = "android"
            r2.c(r0, r1)
            java.lang.String r0 = "X-CRASHLYTICS-API-CLIENT-VERSION"
            java.lang.String r1 = "19.4.1"
            r2.c(r0, r1)
            java.lang.String r0 = "Accept"
            java.lang.String r1 = "application/json"
            r2.c(r0, r1)
            java.lang.String r0 = r3.f2891b
            if (r0 == 0) goto L27
            java.lang.String r1 = "X-CRASHLYTICS-DEVICE-MODEL"
            r2.c(r1, r0)
        L27:
            java.lang.String r0 = r3.f2892c
            if (r0 == 0) goto L30
            java.lang.String r1 = "X-CRASHLYTICS-OS-BUILD-VERSION"
            r2.c(r1, r0)
        L30:
            java.lang.String r0 = r3.f2893d
            if (r0 == 0) goto L39
            java.lang.String r1 = "X-CRASHLYTICS-OS-DISPLAY-VERSION"
            r2.c(r1, r0)
        L39:
            vg.K r3 = r3.f2894e
            vg.L r3 = r3.c()
            vg.c r3 = (p443vg.C6348c) r3
            java.lang.String r3 = r3.f77805a
            if (r3 == 0) goto L4a
            java.lang.String r0 = "X-CRASHLYTICS-INSTALLATION-ID"
            r2.c(r0, r3)
        L4a:
            return
    }

    public static java.util.HashMap b(Dg.k r3) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = r3.f2897h
            java.lang.String r2 = "build_version"
            r0.put(r2, r1)
            java.lang.String r1 = r3.f2896g
            java.lang.String r2 = "display_version"
            r0.put(r2, r1)
            int r1 = r3.f2898i
            java.lang.String r1 = java.lang.Integer.toString(r1)
            java.lang.String r2 = "source"
            r0.put(r2, r1)
            java.lang.String r3 = r3.f2895f
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L2b
            java.lang.String r1 = "instance"
            r0.put(r1, r3)
        L2b:
            return r0
    }

    public static java.lang.String c(int r1, int r2, java.lang.String r3) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r1 = 45
            r0.append(r1)
            r0.append(r2)
            r0.append(r1)
            r0.append(r3)
            java.lang.String r1 = r0.toString()
            return r1
    }
}
