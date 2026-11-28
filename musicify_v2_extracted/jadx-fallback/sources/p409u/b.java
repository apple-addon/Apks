package p409u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements android.content.ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f76337a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(android.content.ComponentName r5, android.os.IBinder r6) {
            r4 = this;
            android.content.Context r5 = r4.f76337a
            if (r5 == 0) goto L8f
            int r5 = p023b.a.AbstractBinderC0410a.f34138f
            if (r6 != 0) goto La
            r5 = 0
            goto L20
        La:
            java.lang.String r5 = p023b.a.f34137c
            android.os.IInterface r5 = r6.queryLocalInterface(r5)
            if (r5 == 0) goto L19
            boolean r0 = r5 instanceof p023b.a
            if (r0 == 0) goto L19
            b.a r5 = (p023b.a) r5
            goto L20
        L19:
            b.a$a$a r5 = new b.a$a$a
            r5.<init>()
            r5.f34139f = r6
        L20:
            com.apple.android.music.commerce.activities.a r4 = (com.apple.android.music.commerce.activities.a) r4
            int r6 = com.apple.android.music.commerce.activities.ChromeTabsActivity.f39946u0
            java.lang.String r6 = r4.f39980b
            android.net.Uri r0 = android.net.Uri.parse(r6)
            java.util.Objects.toString(r0)
            u.a$d r0 = new u.a$d
            r0.<init>()
            u.a r0 = r0.a()
            r5.F3()     // Catch: android.os.RemoteException -> L39
        L39:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "android-app://"
            r5.<init>(r1)
            com.apple.android.music.commerce.activities.ChromeTabsActivity r4 = r4.f39981c
            java.lang.String r1 = r4.getPackageName()
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.net.Uri r5 = android.net.Uri.parse(r5)
            android.content.Intent r1 = r0.f76331a
            java.lang.String r2 = "android.intent.extra.REFERRER"
            r1.putExtra(r2, r5)
            android.net.Uri r5 = android.net.Uri.parse(r6)
            java.util.Set r5 = r5.getQueryParameterNames()
            int r5 = r5.size()
            r1 = 1
            java.lang.String r2 = ""
            if (r5 <= r1) goto L7d
            java.lang.String r5 = "external=1"
            boolean r3 = r6.endsWith(r5)
            if (r3 == 0) goto L76
            java.lang.String r5 = r6.replace(r5, r2)
            goto L83
        L76:
            java.lang.String r5 = "external=1&"
            java.lang.String r5 = r6.replace(r5, r2)
            goto L83
        L7d:
            java.lang.String r5 = "?external=1"
            java.lang.String r5 = r6.replace(r5, r2)
        L83:
            int r6 = com.apple.android.music.commerce.activities.ChromeTabsActivity.f39946u0
            android.net.Uri r5 = android.net.Uri.parse(r5)
            r0.a(r4, r5)
            r4.f39952t0 = r1
            return
        L8f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Custom Tabs Service connected before an applicationcontext has been provided."
            r4.<init>(r5)
            throw r4
    }
}
