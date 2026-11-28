package p385sg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f75694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public sg.d.a f75695b;

    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f75696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f75697b;

        public a(p385sg.d r6) {
                r5 = this;
                r5.<init>()
                android.content.Context r0 = r6.f75694a
                java.lang.String r1 = "com.google.firebase.crashlytics.unity_version"
                java.lang.String r2 = "string"
                int r0 = p443vg.C6353h.e(r0, r1, r2)
                java.lang.String r1 = "FirebaseCrashlytics"
                r2 = 2
                android.content.Context r6 = r6.f75694a
                if (r0 == 0) goto L26
                java.lang.String r3 = "Unity"
                r5.f75696a = r3
                android.content.res.Resources r6 = r6.getResources()
                java.lang.String r6 = r6.getString(r0)
                r5.f75697b = r6
                android.util.Log.isLoggable(r1, r2)
                return
            L26:
                java.lang.String r0 = "flutter_assets/NOTICES.Z"
                android.content.res.AssetManager r3 = r6.getAssets()
                r4 = 0
                if (r3 != 0) goto L30
                goto L47
            L30:
                android.content.res.AssetManager r6 = r6.getAssets()     // Catch: java.io.IOException -> L47
                java.io.InputStream r6 = r6.open(r0)     // Catch: java.io.IOException -> L47
                if (r6 == 0) goto L3d
                r6.close()     // Catch: java.io.IOException -> L47
            L3d:
                java.lang.String r6 = "Flutter"
                r5.f75696a = r6
                r5.f75697b = r4
                android.util.Log.isLoggable(r1, r2)
                return
            L47:
                r5.f75696a = r4
                r5.f75697b = r4
                return
        }
    }

    public d(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f75694a = r1
            r1 = 0
            r0.f75695b = r1
            return
    }

    public final sg.d.a a() {
            r1 = this;
            sg.d$a r0 = r1.f75695b
            if (r0 != 0) goto Lb
            sg.d$a r0 = new sg.d$a
            r0.<init>(r1)
            r1.f75695b = r0
        Lb:
            sg.d$a r1 = r1.f75695b
            return r1
    }
}
