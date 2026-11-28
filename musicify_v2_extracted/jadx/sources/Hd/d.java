package Hd;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Ig.d<Kd.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6232a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f6233b;

    static {
        Lg.a aVarB = Lg.a.b();
        aVarB.f11734a = 1;
        f6233b = new Ig.c("storageMetrics", b.b(a.f(Lg.d.class, aVarB.a())));
    }

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        eVar.d(f6233b, ((Kd.b) obj).f10970a);
    }
}
