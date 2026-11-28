package Ih;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f7740b;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T> extends Qh.b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Iterator<? extends T> f7741a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f7742b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f7743c;

        public a(Iterator<? extends T> it) {
            this.f7741a = it;
        }

        public abstract void a();

        public abstract void b(long j10);

        @Override // zk.c
        public final void cancel() {
            this.f7742b = true;
        }

        @Override // Th.g
        public final void clear() {
            this.f7741a = null;
        }

        @Override // Th.c
        public final int g(int i10) {
            return 1;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.f7741a;
            if (it == null) {
                return true;
            }
            if (!this.f7743c || it.hasNext()) {
                return false;
            }
            this.f7741a = null;
            return true;
        }

        @Override // Th.g
        public final T poll() {
            Iterator<? extends T> it = this.f7741a;
            if (it == null) {
                return null;
            }
            if (!this.f7743c) {
                this.f7743c = true;
            } else if (!it.hasNext()) {
                return null;
            }
            T next = this.f7741a.next();
            Objects.requireNonNull(next, "Iterator.next() returned a null value");
            return next;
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
    public static final class b<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super T> f7744d;

        public b(Th.a<? super T> aVar, Iterator<? extends T> it) {
            super(it);
            this.f7744d = aVar;
        }

        @Override // Ih.j.a
        public final void a() {
            Iterator<? extends T> it = this.f7741a;
            Th.a<? super T> aVar = this.f7744d;
            while (!this.f7742b) {
                try {
                    T next = it.next();
                    if (this.f7742b) {
                        return;
                    }
                    if (next == null) {
                        aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    aVar.f(next);
                    if (this.f7742b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f7742b) {
                                return;
                            }
                            aVar.b();
                            return;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        aVar.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    Bh.b.j(th3);
                    aVar.onError(th3);
                    return;
                }
            }
        }

        @Override // Ih.j.a
        public final void b(long j10) {
            Iterator<? extends T> it = this.f7741a;
            Th.a<? super T> aVar = this.f7744d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f7742b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f7742b) {
                                return;
                            }
                            if (next == null) {
                                aVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            boolean zF = aVar.f(next);
                            if (this.f7742b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f7742b) {
                                        return;
                                    }
                                    aVar.b();
                                    return;
                                } else if (zF) {
                                    j11++;
                                }
                            } catch (Throwable th2) {
                                Bh.b.j(th2);
                                aVar.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            Bh.b.j(th3);
                            aVar.onError(th3);
                            return;
                        }
                    }
                }
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends a<T> {
        private static final long serialVersionUID = -6022804456014692607L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7745d;

        public c(p522zh.f fVar, Iterator it) {
            super(it);
            this.f7745d = fVar;
        }

        @Override // Ih.j.a
        public final void a() {
            Iterator<? extends T> it = this.f7741a;
            p522zh.f fVar = this.f7745d;
            while (!this.f7742b) {
                try {
                    T next = it.next();
                    if (this.f7742b) {
                        return;
                    }
                    if (next == null) {
                        fVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    fVar.c(next);
                    if (this.f7742b) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.f7742b) {
                                return;
                            }
                            fVar.b();
                            return;
                        }
                    } catch (Throwable th2) {
                        Bh.b.j(th2);
                        fVar.onError(th2);
                        return;
                    }
                } catch (Throwable th3) {
                    Bh.b.j(th3);
                    fVar.onError(th3);
                    return;
                }
            }
        }

        @Override // Ih.j.a
        public final void b(long j10) {
            Iterator<? extends T> it = this.f7741a;
            p522zh.f fVar = this.f7745d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10) {
                        j10 = get();
                        if (j11 == j10) {
                            break;
                        }
                    } else {
                        if (this.f7742b) {
                            return;
                        }
                        try {
                            T next = it.next();
                            if (this.f7742b) {
                                return;
                            }
                            if (next == null) {
                                fVar.onError(new NullPointerException("Iterator.next() returned a null value"));
                                return;
                            }
                            fVar.c(next);
                            if (this.f7742b) {
                                return;
                            }
                            try {
                                if (!it.hasNext()) {
                                    if (this.f7742b) {
                                        return;
                                    }
                                    fVar.b();
                                    return;
                                }
                                j11++;
                            } catch (Throwable th2) {
                                Bh.b.j(th2);
                                fVar.onError(th2);
                                return;
                            }
                        } catch (Throwable th3) {
                            Bh.b.j(th3);
                            fVar.onError(th3);
                            return;
                        }
                    }
                }
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    public j(List list) {
        this.f7740b = list;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        try {
            Iterator<T> it = this.f7740b.iterator();
            try {
                if (!it.hasNext()) {
                    fVar.d(Qh.d.INSTANCE);
                    fVar.b();
                } else if (fVar instanceof Th.a) {
                    fVar.d(new b((Th.a) fVar, it));
                } else {
                    fVar.d(new c(fVar, it));
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                Qh.d.a(th2, fVar);
            }
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Qh.d.a(th3, fVar);
        }
    }
}
