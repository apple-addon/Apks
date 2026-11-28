package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements Ig.d<Kd.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f6234a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f6236c;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6235b = new Ig.c("eventsDroppedCount", b.b(a.f(Lg.d.class, aVarB.a())));
        Lg.a aVarB2 = Lg.a.b();
        aVarB2.f11734a = 3;
        f6236c = new Ig.c("reason", b.b(a.f(Lg.d.class, aVarB2.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        Kd.c cVar = (Kd.c) obj;
        Ig.e eVar2 = eVar;
        eVar2.b(f6235b, cVar.f10971a);
        eVar2.d(f6236c, cVar.f10972b);
    }
}
