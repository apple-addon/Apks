package bh;

import android.net.Uri;
import java.net.URL;
import p534Zg.C8317a;
import p534Zg.C8318b;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: bh.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10042d {

    /* JADX INFO: renamed from: a */
    public final C8318b f36734a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f36735b;

    /* JADX INFO: renamed from: c */
    public final String f36736c = "firebase-settings.crashlytics.com";

    public C10042d(C8318b c8318b, InterfaceC18310e interfaceC18310e) {
        this.f36734a = c8318b;
        this.f36735b = interfaceC18310e;
    }

    /* JADX INFO: renamed from: a */
    public static final URL m14309a(C10042d c10042d) {
        c10042d.getClass();
        Uri.Builder builderAppendPath = new Uri.Builder().scheme("https").authority(c10042d.f36736c).appendPath("spi").appendPath("v2").appendPath("platforms").appendPath("android").appendPath("gmp");
        C8318b c8318b = c10042d.f36734a;
        Uri.Builder builderAppendPath2 = builderAppendPath.appendPath(c8318b.f28888a).appendPath("settings");
        C8317a c8317a = c8318b.f28890c;
        return new URL(builderAppendPath2.appendQueryParameter("build_version", c8317a.f28885c).appendQueryParameter("display_version", c8317a.f28884b).build().toString());
    }
}
