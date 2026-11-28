package Zg;

import java.io.IOException;

/* JADX INFO: renamed from: Zg.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2813e implements Ig.d<C2818j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2813e f28498a = new C2813e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28499b = Ig.c.a("performance");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28500c = Ig.c.a("crashlytics");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28501d = Ig.c.a("sessionSamplingRate");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        C2818j c2818j = (C2818j) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28499b, c2818j.f28519a);
        eVar2.d(f28500c, c2818j.f28520b);
        eVar2.a(f28501d, c2818j.f28521c);
    }
}
