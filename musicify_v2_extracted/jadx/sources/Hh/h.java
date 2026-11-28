package Hh;

import com.apple.android.music.common.views.C3555n0;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> implements k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<? super T> f6323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fh.a.e f6324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3555n0 f6325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f6326d;

    public h(k kVar, Fh.a.e eVar, C3555n0 c3555n0) {
        this.f6323a = kVar;
        this.f6324b = eVar;
        this.f6325c = c3555n0;
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        k<? super T> kVar = this.f6323a;
        try {
            this.f6324b.getClass();
            if (Eh.b.p(this.f6326d, bVar)) {
                this.f6326d = bVar;
                kVar.a(this);
            }
        } catch (Throwable th2) {
            Bh.b.j(th2);
            bVar.dispose();
            this.f6326d = Eh.b.DISPOSED;
            kVar.a(Eh.c.INSTANCE);
            kVar.onError(th2);
        }
    }

    @Override // p522zh.k
    public final void b() {
        Ah.b bVar = this.f6326d;
        Eh.b bVar2 = Eh.b.DISPOSED;
        if (bVar != bVar2) {
            this.f6326d = bVar2;
            this.f6323a.b();
        }
    }

    @Override // p522zh.k
    public final void c(T t9) {
        this.f6323a.c(t9);
    }

    @Override // Ah.b
    public final void dispose() {
        Ah.b bVar = this.f6326d;
        Eh.b bVar2 = Eh.b.DISPOSED;
        if (bVar != bVar2) {
            this.f6326d = bVar2;
            try {
                this.f6325c.run();
            } catch (Throwable th2) {
                Bh.b.j(th2);
                Vh.a.a(th2);
            }
            bVar.dispose();
        }
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f6326d.e();
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        Ah.b bVar = this.f6326d;
        Eh.b bVar2 = Eh.b.DISPOSED;
        if (bVar == bVar2) {
            Vh.a.a(th2);
        } else {
            this.f6326d = bVar2;
            this.f6323a.onError(th2);
        }
    }
}
