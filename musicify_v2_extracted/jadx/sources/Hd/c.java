package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Ig.d<Kd.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6227a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f6230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ig.c f6231e;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6228b = new Ig.c("window", b.b(a.f(Lg.d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 2;
        f6229c = new Ig.c("logSourceMetrics", b.b(a.f(Lg.d.class, aVarB2.a())));
        Lg.a aVarB3 = Lg.a.b();
        aVarB3.f11734a = 3;
        f6230d = new Ig.c("globalMetrics", b.b(a.f(Lg.d.class, aVarB3.a())));
        Lg.a aVarB4 = Lg.a.b();
        aVarB4.f11734a = 4;
        f6231e = new Ig.c("appNamespace", b.b(a.f(Lg.d.class, aVarB4.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        Kd.a aVar = (Kd.a) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f6228b, aVar.f10962a);
        eVar2.d(f6229c, aVar.f10963b);
        eVar2.d(f6230d, aVar.f10964c);
        eVar2.d(f6231e, aVar.f10965d);
    }
}
