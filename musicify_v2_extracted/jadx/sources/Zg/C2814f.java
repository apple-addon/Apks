package Zg;

import java.io.IOException;

/* JADX INFO: renamed from: Zg.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2814f implements Ig.d<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2814f f28502a = new C2814f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28503b = Ig.c.a("processName");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28504c = Ig.c.a("pid");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28505d = Ig.c.a("importance");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f28506e = Ig.c.a("defaultProcess");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        q qVar = (q) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28503b, qVar.f28536a);
        eVar2.c(f28504c, qVar.f28537b);
        eVar2.c(f28505d, qVar.f28538c);
        eVar2.e(f28506e, qVar.f28539d);
    }
}
