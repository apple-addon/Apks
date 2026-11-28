package O;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H0 implements E0, O1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O1.c f13753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f13755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Zj.c f13756d = new Zj.c(false);

    public H0(O1.c cVar) {
        this.f13753a = cVar;
    }

    @Override // O1.c
    public final float A1(float f10) {
        return this.f13753a.A1(f10);
    }

    @Override // O1.c
    public final long B(float f10) {
        return this.f13753a.B(f10);
    }

    @Override // O1.c
    public final long C(long j10) {
        return this.f13753a.C(j10);
    }

    @Override // O1.c
    public final float H0(long j10) {
        return this.f13753a.H0(j10);
    }

    @Override // O1.c
    public final float K(long j10) {
        return this.f13753a.K(j10);
    }

    @Override // O1.c
    public final long U(float f10) {
        return this.f13753a.U(f10);
    }

    @Override // O1.c
    public final long U1(long j10) {
        return this.f13753a.U1(j10);
    }

    public final void b() {
        this.f13755c = true;
        Zj.c cVar = this.f13756d;
        if (cVar.e()) {
            cVar.b(null);
        }
    }

    public final void d() {
        this.f13754b = true;
        Zj.c cVar = this.f13756d;
        if (cVar.e()) {
            cVar.b(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(p150gi.c cVar) {
        F0 f10;
        if (cVar instanceof F0) {
            f10 = (F0) cVar;
            int i10 = f10.f13747c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                f10.f13747c = i10 - Integer.MIN_VALUE;
            } else {
                f10 = new F0(this, cVar);
            }
        } else {
            f10 = new F0(this, cVar);
        }
        Object obj = f10.f13745a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = f10.f13747c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            f10.f13747c = 1;
            if (this.f13756d.a(f10) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        this.f13754b = false;
        this.f13755c = false;
        return Unit.f62964a;
    }

    @Override // O1.c
    public final float getDensity() {
        return this.f13753a.getDensity();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // O.E0
    public final Object m0(p150gi.c cVar) {
        G0 g10;
        if (cVar instanceof G0) {
            g10 = (G0) cVar;
            int i10 = g10.f13751c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                g10.f13751c = i10 - Integer.MIN_VALUE;
            } else {
                g10 = new G0(this, cVar);
            }
        } else {
            g10 = new G0(this, cVar);
        }
        Object obj = g10.f13749a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = g10.f13751c;
        Zj.c cVar2 = this.f13756d;
        if (i11 == 0) {
            p020ai.r.b(obj);
            if (!this.f13754b && !this.f13755c) {
                g10.f13751c = 1;
                if (cVar2.a(g10) == aVar) {
                    return aVar;
                }
            }
            return Boolean.valueOf(this.f13754b);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p020ai.r.b(obj);
        cVar2.b(null);
        return Boolean.valueOf(this.f13754b);
    }

    @Override // O1.c
    public final float q1(int i10) {
        return this.f13753a.q1(i10);
    }

    @Override // O1.c
    public final float r1(float f10) {
        return this.f13753a.r1(f10);
    }

    @Override // O1.c
    public final int x0(float f10) {
        return this.f13753a.x0(f10);
    }

    @Override // O1.c
    public final float y1() {
        return this.f13753a.y1();
    }
}
