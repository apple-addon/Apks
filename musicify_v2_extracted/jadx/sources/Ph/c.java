package Ph;

import Th.g;
import Th.h;
import Th.i;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c<T> extends AtomicReference<zk.c> implements f<T>, zk.c {
    private static final long serialVersionUID = 22876611072430776L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ih.d.a f15469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile g<T> f15472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f15473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f15474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f15475g;

    public c(Ih.d.a aVar, int i10) {
        this.f15469a = aVar;
        this.f15470b = i10;
        this.f15471c = i10;
    }

    @Override // zk.b
    public final void b() {
        Ih.d.a aVar = this.f15469a;
        aVar.getClass();
        this.f15473e = true;
        aVar.e();
    }

    @Override // zk.b
    public final void c(T t9) {
        if (this.f15475g != 0) {
            this.f15469a.e();
            return;
        }
        Ih.d.a aVar = this.f15469a;
        aVar.getClass();
        if (this.f15472d.offer(t9)) {
            aVar.e();
            return;
        }
        Qh.g.a(this);
        if (aVar.f7679f.c(new Bh.c("Could not emit value due to lack of requests"))) {
            this.f15473e = true;
            if (aVar.f7678e != Rh.e.END) {
                aVar.f7682j.cancel();
            }
            aVar.e();
        }
    }

    @Override // zk.c
    public final void cancel() {
        Qh.g.a(this);
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        if (Qh.g.e(this, cVar)) {
            if (cVar instanceof Th.d) {
                Th.d dVar = (Th.d) cVar;
                int iG = dVar.g(3);
                if (iG == 1) {
                    this.f15475g = iG;
                    this.f15472d = dVar;
                    this.f15473e = true;
                    Ih.d.a aVar = this.f15469a;
                    aVar.getClass();
                    this.f15473e = true;
                    aVar.e();
                    return;
                }
                if (iG == 2) {
                    this.f15475g = iG;
                    this.f15472d = dVar;
                    int i10 = this.f15470b;
                    cVar.s(i10 >= 0 ? i10 : Long.MAX_VALUE);
                    return;
                }
            }
            int i11 = this.f15470b;
            this.f15472d = i11 < 0 ? new i<>(-i11) : new h<>(i11);
            int i12 = this.f15470b;
            cVar.s(i12 >= 0 ? i12 : Long.MAX_VALUE);
        }
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        Ih.d.a aVar = this.f15469a;
        if (aVar.f7679f.c(th2)) {
            this.f15473e = true;
            if (aVar.f7678e != Rh.e.END) {
                aVar.f7682j.cancel();
            }
            aVar.e();
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        if (this.f15475g != 1) {
            long j11 = this.f15474f + j10;
            if (j11 < this.f15471c) {
                this.f15474f = j11;
            } else {
                this.f15474f = 0L;
                get().s(j11);
            }
        }
    }
}
