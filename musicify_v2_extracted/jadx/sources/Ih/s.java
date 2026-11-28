package Ih;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s extends p522zh.c<Integer> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7800b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Qh.b<Integer> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f7801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7802b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f7803c;

        public a(int i10) {
            this.f7801a = i10;
        }

        public abstract void a();

        public abstract void b(long j10);

        @Override // zk.c
        public final void cancel() {
            this.f7803c = true;
        }

        @Override // Th.g
        public final void clear() {
            this.f7802b = this.f7801a;
        }

        @Override // Th.c
        public final int g(int i10) {
            return 1;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            return this.f7802b == this.f7801a;
        }

        @Override // Th.g
        public final Object poll() throws Throwable {
            int i10 = this.f7802b;
            if (i10 == this.f7801a) {
                return null;
            }
            this.f7802b = i10 + 1;
            return Integer.valueOf(i10);
        }

        @Override // zk.c
        public final void s(long j10) {
            if (Qh.g.g(j10) && com.apple.android.music.library3.librarypin.q.d(this, j10) == 0) {
                if (j10 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j10);
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super Integer> f7804d;

        public b(Th.a aVar, int i10) {
            super(i10);
            this.f7804d = aVar;
        }

        @Override // Ih.s.a
        public final void a() {
            int i10 = this.f7801a;
            Th.a<? super Integer> aVar = this.f7804d;
            for (int i11 = this.f7802b; i11 != i10; i11++) {
                if (this.f7803c) {
                    return;
                }
                aVar.f(Integer.valueOf(i11));
            }
            if (this.f7803c) {
                return;
            }
            aVar.b();
        }

        @Override // Ih.s.a
        public final void b(long j10) {
            int i10 = this.f7801a;
            int i11 = this.f7802b;
            Th.a<? super Integer> aVar = this.f7804d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f7803c) {
                                return;
                            }
                            aVar.b();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f7803c) {
                            return;
                        }
                        if (aVar.f(Integer.valueOf(i11))) {
                            j11++;
                        }
                        i11++;
                    }
                }
                this.f7802b = i11;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7805d;

        public c(p522zh.f fVar, int i10) {
            super(i10);
            this.f7805d = fVar;
        }

        @Override // Ih.s.a
        public final void a() {
            int i10 = this.f7801a;
            p522zh.f fVar = this.f7805d;
            for (int i11 = this.f7802b; i11 != i10; i11++) {
                if (this.f7803c) {
                    return;
                }
                fVar.c(Integer.valueOf(i11));
            }
            if (this.f7803c) {
                return;
            }
            fVar.b();
        }

        @Override // Ih.s.a
        public final void b(long j10) {
            int i10 = this.f7801a;
            int i11 = this.f7802b;
            p522zh.f fVar = this.f7805d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i11 == i10) {
                        if (i11 == i10) {
                            if (this.f7803c) {
                                return;
                            }
                            fVar.b();
                            return;
                        } else {
                            j10 = get();
                            if (j11 == j10) {
                                break;
                            }
                        }
                    } else {
                        if (this.f7803c) {
                            return;
                        }
                        fVar.c(Integer.valueOf(i11));
                        j11++;
                        i11++;
                    }
                }
                this.f7802b = i11;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    public s(int i10) {
        this.f7800b = i10;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        boolean z10 = fVar instanceof Th.a;
        int i10 = this.f7800b;
        if (z10) {
            fVar.d(new b((Th.a) fVar, i10));
        } else {
            fVar.d(new c(fVar, i10));
        }
    }
}
