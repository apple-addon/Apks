package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements Ig.d<Kd.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f6245a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6247c;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6246b = new Ig.c("startMs", b.b(a.f(Lg.d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 2;
        f6247c = new Ig.c("endMs", b.b(a.f(Lg.d.class, aVarB2.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        Kd.f fVar = (Kd.f) obj;
        Ig.e eVar2 = eVar;
        eVar2.b(f6246b, fVar.f10978a);
        eVar2.b(f6247c, fVar.f10979b);
    }
}
