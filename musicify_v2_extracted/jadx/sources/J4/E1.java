package J4;

import I3.C1284e;
import K3.C1614q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class E1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8042c;

    public /* synthetic */ E1(Object obj, int i10, Object obj2) {
        this.f8040a = i10;
        this.f8041b = obj;
        this.f8042c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8040a) {
            case 0:
                Zf.v vVar = (Zf.v) this.f8041b;
                Zf.q qVar = (Zf.q) this.f8042c;
                if (vVar.f28391a instanceof Zf.b.C0323b) {
                    qVar.cancel(false);
                }
                break;
            case 1:
                C1614q c1614q = (C1614q) this.f8041b;
                C1284e c1284e = (C1284e) this.f8042c;
                c1614q.getClass();
                synchronized (c1284e) {
                }
                androidx.media3.exoplayer.c.b bVar = c1614q.f10419b;
                int i10 = C3.d0.f1720a;
                androidx.media3.exoplayer.c.this.f31743s.r(c1284e);
                break;
            default:
                ((L3.m) this.f8041b).f11500c.f11476a.f11464b.q(((L3.g) this.f8042c).f11437m);
                break;
        }
    }
}
