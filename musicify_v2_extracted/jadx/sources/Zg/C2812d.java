package Zg;

import android.os.Build;
import java.io.IOException;

/* JADX INFO: renamed from: Zg.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2812d implements Ig.d<C2810b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2812d f28491a = new C2812d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28492b = Ig.c.a("appId");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28493c = Ig.c.a("deviceModel");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28494d = Ig.c.a("sessionSdkVersion");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28495e = Ig.c.a("osVersion");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Ig.c f28496f = Ig.c.a("logEnvironment");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Ig.c f28497g = Ig.c.a("androidAppInfo");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        C2810b c2810b = (C2810b) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28492b, c2810b.f28481a);
        eVar2.d(f28493c, Build.MODEL);
        eVar2.d(f28494d, "2.0.9");
        eVar2.d(f28495e, Build.VERSION.RELEASE);
        eVar2.d(f28496f, c2810b.f28482b);
        eVar2.d(f28497g, c2810b.f28483c);
    }
}
