package J4;

import C3.C1005x;

/* JADX INFO: renamed from: J4.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1437n2 implements Zf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8831a;

    public /* synthetic */ C1437n2(Object obj) {
        this.f8831a = obj;
    }

    @Override // Zf.l
    public void a(Throwable th2) {
        C1005x.h("custom command " + ((String) this.f8831a) + " produced an error: " + th2.getMessage(), th2);
    }

    public void b(Zg.w wVar) {
        ((Ed.i) ((Pg.b) this.f8831a).get()).a("FIREBASE_APPQUALITY_SESSION", new Ed.c("json"), new C2.a(this, 5)).a(new Ed.a(null, wVar, Ed.e.DEFAULT, null), new Hd.w(0));
    }

    @Override // Zf.l
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
