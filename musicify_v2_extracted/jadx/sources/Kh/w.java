package Kh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T> extends Kh.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11175b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements p522zh.k<T>, Ah.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Ah.b f11178c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f11179d;

        public a(p522zh.k<? super T> kVar, long j10) {
            this.f11176a = kVar;
            this.f11179d = j10;
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            if (Eh.b.p(this.f11178c, bVar)) {
                this.f11178c = bVar;
                long j10 = this.f11179d;
                p522zh.k<? super T> kVar = this.f11176a;
                if (j10 != 0) {
                    kVar.a(this);
                    return;
                }
                this.f11177b = true;
                bVar.dispose();
                kVar.a(Eh.c.INSTANCE);
                kVar.b();
            }
        }

        @Override // p522zh.k
        public final void b() {
            if (this.f11177b) {
                return;
            }
            this.f11177b = true;
            this.f11178c.dispose();
            this.f11176a.b();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            if (this.f11177b) {
                return;
            }
            long j10 = this.f11179d;
            long j11 = j10 - 1;
            this.f11179d = j11;
            if (j10 > 0) {
                boolean z10 = j11 == 0;
                this.f11176a.c(t9);
                if (z10) {
                    b();
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            this.f11178c.dispose();
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11178c.e();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            if (this.f11177b) {
                Vh.a.a(th2);
                return;
            }
            this.f11177b = true;
            this.f11178c.dispose();
            this.f11176a.onError(th2);
        }
    }

    public w(p522zh.i iVar) {
        super(iVar);
        this.f11175b = 1L;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        this.f11025a.d(new a(kVar, this.f11175b));
    }
}
