package p409u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Intent f76331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Bundle f76332b;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0832a {
        public static android.app.ActivityOptions a() {
                android.app.ActivityOptions r0 = android.app.ActivityOptions.makeBasic()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static java.lang.String a() {
                android.os.LocaleList r0 = android.os.LocaleList.getAdjustedDefault()
                int r1 = r0.size()
                if (r1 <= 0) goto L14
                r1 = 0
                java.util.Locale r0 = r0.get(r1)
                java.lang.String r0 = r0.toLanguageTag()
                return r0
            L14:
                r0 = 0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static void a(android.app.ActivityOptions r0, boolean r1) {
                r0.setShareIdentityEnabled(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Intent f76333a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final E0.x f76334b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public android.app.ActivityOptions f76335c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f76336d;

        public d() {
                r2 = this;
                r2.<init>()
                android.content.Intent r0 = new android.content.Intent
                java.lang.String r1 = "android.intent.action.VIEW"
                r0.<init>(r1)
                r2.f76333a = r0
                E0.x r0 = new E0.x
                r1 = 7
                r0.<init>(r1)
                r2.f76334b = r0
                r0 = 1
                r2.f76336d = r0
                return
        }

        public final p409u.a a() {
                r9 = this;
                android.content.Intent r0 = r9.f76333a
                java.lang.String r1 = "android.support.customtabs.extra.SESSION"
                boolean r2 = r0.hasExtra(r1)
                r3 = 0
                if (r2 != 0) goto L16
                android.os.Bundle r2 = new android.os.Bundle
                r2.<init>()
                r2.putBinder(r1, r3)
                r0.putExtras(r2)
            L16:
                java.lang.String r1 = "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS"
                boolean r2 = r9.f76336d
                r0.putExtra(r1, r2)
                E0.x r1 = r9.f76334b
                r1.getClass()
                android.os.Bundle r1 = new android.os.Bundle
                r1.<init>()
                r0.putExtras(r1)
                java.lang.String r1 = "androidx.browser.customtabs.extra.SHARE_STATE"
                r2 = 0
                r0.putExtra(r1, r2)
                int r1 = android.os.Build.VERSION.SDK_INT
                java.lang.String r4 = u.a.b.a()
                boolean r5 = android.text.TextUtils.isEmpty(r4)
                if (r5 != 0) goto L5c
                java.lang.String r5 = "com.android.browser.headers"
                boolean r6 = r0.hasExtra(r5)
                if (r6 == 0) goto L49
                android.os.Bundle r6 = r0.getBundleExtra(r5)
                goto L4e
            L49:
                android.os.Bundle r6 = new android.os.Bundle
                r6.<init>()
            L4e:
                java.lang.String r7 = "Accept-Language"
                boolean r8 = r6.containsKey(r7)
                if (r8 != 0) goto L5c
                r6.putString(r7, r4)
                r0.putExtra(r5, r6)
            L5c:
                r4 = 34
                if (r1 < r4) goto L6f
                android.app.ActivityOptions r1 = r9.f76335c
                if (r1 != 0) goto L6a
                android.app.ActivityOptions r1 = p409u.a.C0832a.a()
                r9.f76335c = r1
            L6a:
                android.app.ActivityOptions r1 = r9.f76335c
                u.a.c.a(r1, r2)
            L6f:
                android.app.ActivityOptions r9 = r9.f76335c
                if (r9 == 0) goto L77
                android.os.Bundle r3 = r9.toBundle()
            L77:
                u.a r9 = new u.a
                r9.<init>(r0, r3)
                return r9
        }
    }

    public a(android.content.Intent r1, android.os.Bundle r2) {
            r0 = this;
            r0.<init>()
            r0.f76331a = r1
            r0.f76332b = r2
            return
    }

    public final void a(android.content.Context r2, android.net.Uri r3) {
            r1 = this;
            android.content.Intent r0 = r1.f76331a
            r0.setData(r3)
            android.os.Bundle r1 = r1.f76332b
            r2.startActivity(r0, r1)
            return
    }
}
