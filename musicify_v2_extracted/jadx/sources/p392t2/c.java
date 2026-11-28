package p392t2;

import p272n2.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e.a f75828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f75829b;

    public c(e.a aVar, o oVar) {
        this.f75828a = aVar;
        this.f75829b = oVar;
    }

    public final void a(k.a aVar) {
        int i10 = aVar.f75855b;
        o oVar = this.f75829b;
        e.a aVar2 = this.f75828a;
        if (i10 == 0) {
            oVar.execute(new a(aVar2, aVar.f75854a));
        } else {
            oVar.execute(new b(aVar2, i10));
        }
    }
}
