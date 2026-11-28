package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Ig.d<Kd.e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f6242a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6244c;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6243b = new Ig.c("currentCacheSizeBytes", b.b(a.f(Lg.d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 2;
        f6244c = new Ig.c("maxCacheSizeBytes", b.b(a.f(Lg.d.class, aVarB2.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        Kd.e eVar2 = (Kd.e) obj;
        Ig.e eVar3 = eVar;
        eVar3.b(f6243b, eVar2.f10976a);
        eVar3.b(f6244c, eVar2.f10977b);
    }
}
