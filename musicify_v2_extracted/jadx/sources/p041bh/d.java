package p041bh;

import Zg.C2809a;
import Zg.C2810b;
import android.net.Uri;
import java.net.URL;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2810b f36173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f36174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f36175c = "firebase-settings.crashlytics.com";

    public d(C2810b c2810b, e eVar) {
        this.f36173a = c2810b;
        this.f36174b = eVar;
    }

    public static final URL a(d dVar) {
        dVar.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(dVar.f36175c).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        C2810b c2810b = dVar.f36173a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(c2810b.f28481a).appendPath("settings");
        C2809a c2809a = c2810b.f28483c;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", c2809a.f28478c).appendQueryParameter("display_version", c2809a.f28477b).build().toString());
    }
}
