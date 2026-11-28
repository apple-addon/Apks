package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements Ig.d<Kd.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6237a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6239c;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6238b = new Ig.c("logSource", b.b(a.f(Lg.d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 2;
        f6239c = new Ig.c("logEventDropped", b.b(a.f(Lg.d.class, aVarB2.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        Kd.d dVar = (Kd.d) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f6238b, dVar.f10974a);
        eVar2.d(f6239c, dVar.f10975b);
    }
}
