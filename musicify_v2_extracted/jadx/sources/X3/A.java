package X3;

import C3.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25549a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f25550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25552d;

    public /* synthetic */ A(I i10, Object obj, long j10) {
        this.f25551c = i10;
        this.f25552d = obj;
        this.f25550b = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f25552d;
        long j10 = this.f25550b;
        Object obj2 = this.f25551c;
        switch (this.f25549a) {
            case 0:
                I i10 = (I) obj2;
                i10.getClass();
                int i11 = d0.f1720a;
                androidx.media3.exoplayer.c cVar = androidx.media3.exoplayer.c.this;
                cVar.f31743s.s(j10, obj);
                if (cVar.f31703T == obj) {
                    cVar.f31732m.f(26, new F9.b(1));
                }
                break;
            default:
                p443vg.u uVar = ((p443vg.z) obj2).f77872h;
                p443vg.D d10 = uVar.f77850n;
                if (d10 == null || !d10.f77756e.get()) {
                    uVar.f77846i.f83866b.e(j10, (String) obj);
                }
                break;
        }
    }

    public /* synthetic */ A(p443vg.z zVar, long j10, String str) {
        this.f25551c = zVar;
        this.f25550b = j10;
        this.f25552d = str;
    }
}
