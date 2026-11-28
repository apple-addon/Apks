package p005a3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28746a = null;

        static {
                a3.d[] r0 = p005a3.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a3.d r1 = p005a3.d.ACTIVITY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                a3.d r1 = p005a3.d.BROADCAST     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                a3.d r1 = p005a3.d.CALLBACK     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                a3.d r1 = p005a3.d.SERVICE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                a3.d r1 = p005a3.d.FOREGROUND_SERVICE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                a3.c.a.f28746a = r0
                return
        }
    }

    public static android.content.Intent a(android.content.Intent r2, Z2.o1 r3, int r4, p005a3.d r5) {
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            a3.d r1 = p005a3.d.ACTIVITY
            if (r5 != r1) goto Le
            Z2.t0 r1 = r3.f27854o
            android.content.ComponentName r1 = r1.f27906a
            goto L12
        Le:
            Z2.t0 r1 = r3.f27854o
            android.content.ComponentName r1 = r1.f27907b
        L12:
            r0.setComponent(r1)
            java.lang.String r1 = ""
            android.net.Uri r3 = b(r3, r4, r5, r1)
            r0.setData(r3)
            java.lang.String r3 = "ACTION_TYPE"
            java.lang.String r4 = r5.name()
            r0.putExtra(r3, r4)
            java.lang.String r3 = "ACTION_INTENT"
            r0.putExtra(r3, r2)
            return r0
    }

    public static final android.net.Uri b(Z2.o1 r2, int r3, p005a3.d r4, java.lang.String r5) {
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "glance-action"
            r0.scheme(r1)
            java.lang.String r4 = r4.name()
            r0.path(r4)
            int r4 = r2.f27842b
            java.lang.String r4 = java.lang.String.valueOf(r4)
            java.lang.String r1 = "appWidgetId"
            r0.appendQueryParameter(r1, r4)
            java.lang.String r4 = "viewId"
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r0.appendQueryParameter(r4, r3)
            long r3 = r2.f27850j
            java.lang.String r3 = O1.h.d(r3)
            java.lang.String r4 = "viewSize"
            r0.appendQueryParameter(r4, r3)
            java.lang.String r3 = "extraData"
            r0.appendQueryParameter(r3, r5)
            boolean r3 = r2.f27846f
            if (r3 == 0) goto L4e
            int r2 = r2.f27851k
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "lazyCollection"
            r0.appendQueryParameter(r3, r2)
            r2 = -1
            java.lang.String r2 = java.lang.String.valueOf(r2)
            java.lang.String r3 = "lazeViewItem"
            r0.appendQueryParameter(r3, r2)
        L4e:
            android.net.Uri r2 = r0.build()
            return r2
    }

    public static final void c(android.app.Activity r5, android.content.Intent r6) {
            java.lang.String r0 = "ACTION_INTENT"
            android.os.Parcelable r0 = r6.getParcelableExtra(r0)
            if (r0 == 0) goto L8d
            android.content.Intent r0 = (android.content.Intent) r0
            java.lang.String r1 = "android.widget.extra.CHECKED"
            boolean r2 = r6.hasExtra(r1)
            if (r2 == 0) goto L1a
            r2 = 0
            boolean r2 = r6.getBooleanExtra(r1, r2)
            r0.putExtra(r1, r2)
        L1a:
            java.lang.String r1 = "ACTION_TYPE"
            java.lang.String r1 = r6.getStringExtra(r1)
            if (r1 == 0) goto L85
            java.lang.String r2 = "ACTIVITY_OPTIONS"
            android.os.Bundle r6 = r6.getBundleExtra(r2)
            android.os.StrictMode$VmPolicy r2 = android.os.StrictMode.getVmPolicy()
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            if (r3 < r4) goto L40
            android.os.StrictMode$VmPolicy$Builder r3 = new android.os.StrictMode$VmPolicy$Builder
            r3.<init>(r2)
            android.os.StrictMode$VmPolicy$Builder r3 = p005a3.s.a(r3)
            android.os.StrictMode$VmPolicy r3 = r3.build()
            goto L49
        L40:
            android.os.StrictMode$VmPolicy$Builder r3 = new android.os.StrictMode$VmPolicy$Builder
            r3.<init>()
            android.os.StrictMode$VmPolicy r3 = r3.build()
        L49:
            android.os.StrictMode.setVmPolicy(r3)
            a3.d r1 = p005a3.d.valueOf(r1)
            int[] r3 = a3.c.a.f28746a
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L79
            r6 = 2
            if (r1 == r6) goto L75
            r6 = 3
            if (r1 == r6) goto L75
            r6 = 4
            if (r1 == r6) goto L71
            r6 = 5
            if (r1 != r6) goto L6b
            r5.startForegroundService(r0)
            goto L7c
        L6b:
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L71:
            r5.startService(r0)
            goto L7c
        L75:
            r5.sendBroadcast(r0)
            goto L7c
        L79:
            r5.startActivity(r0, r6)
        L7c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            android.os.StrictMode.setVmPolicy(r2)
            r5.finish()
            return
        L85:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "List adapter activity trampoline invoked without trampoline type"
            r5.<init>(r6)
            throw r5
        L8d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "List adapter activity trampoline invoked without specifying target intent."
            r5.<init>(r6)
            throw r5
    }
}
