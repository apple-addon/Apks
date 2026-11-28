package p041bh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zg.C2810b f36173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f36174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f36175c;

    public d(Zg.C2810b r1, p108ei.e r2) {
            r0 = this;
            r0.<init>()
            r0.f36173a = r1
            r0.f36174b = r2
            java.lang.String r1 = "firebase-settings.crashlytics.com"
            r0.f36175c = r1
            return
    }

    public static final java.net.URL a(p041bh.d r3) {
            r3.getClass()
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            java.lang.String r1 = "https"
            android.net.Uri$Builder r0 = r0.scheme(r1)
            java.lang.String r1 = r3.f36175c
            android.net.Uri$Builder r0 = r0.authority(r1)
            java.lang.String r1 = "spi"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "v2"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "platforms"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "android"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "gmp"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            Zg.b r3 = r3.f36173a
            java.lang.String r1 = r3.f28481a
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            java.lang.String r1 = "settings"
            android.net.Uri$Builder r0 = r0.appendPath(r1)
            Zg.a r3 = r3.f28483c
            java.lang.String r1 = r3.f28478c
            java.lang.String r2 = "build_version"
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r2, r1)
            java.lang.String r3 = r3.f28477b
            java.lang.String r1 = "display_version"
            android.net.Uri$Builder r3 = r0.appendQueryParameter(r1, r3)
            java.net.URL r0 = new java.net.URL
            android.net.Uri r3 = r3.build()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            return r0
    }
}
