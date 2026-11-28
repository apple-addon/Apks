package Zg;

import android.os.Build;
import java.io.IOException;

/* JADX INFO: renamed from: Zg.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2811c implements Ig.d<C2809a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2811c f28484a = new C2811c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28485b = Ig.c.a("packageName");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28486c = Ig.c.a("versionName");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28487d = Ig.c.a("appBuildVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28488e = Ig.c.a("deviceManufacturer");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28489f = Ig.c.a("currentProcessDetails");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28490g = Ig.c.a("appProcessDetails");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        C2809a c2809a = (C2809a) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28485b, c2809a.f28476a);
        eVar2.d(f28486c, c2809a.f28477b);
        eVar2.d(f28487d, c2809a.f28478c);
        eVar2.d(f28488e, Build.MANUFACTURER);
        eVar2.d(f28489f, c2809a.f28479d);
        eVar2.d(f28490g, c2809a.f28480e);
    }
}
