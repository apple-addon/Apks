package Ih;

import J3.C1358q;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i<T> extends p522zh.c<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T[] f7734b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Th.a<? super T> f7735d;

        public a(Th.a<? super T> aVar, T[] tArr) {
            super(tArr);
            this.f7735d = aVar;
        }

        @Override // Ih.i.c
        public final void a() {
            T[] tArr = this.f7737a;
            int length = tArr.length;
            Th.a<? super T> aVar = this.f7735d;
            for (int i10 = this.f7738b; i10 != length; i10++) {
                if (this.f7739c) {
                    return;
                }
                T t9 = tArr[i10];
                if (t9 == null) {
                    aVar.onError(new NullPointerException(C1358q.d(i10, "The element at index ", " is null")));
                    return;
                }
                aVar.f(t9);
            }
            if (this.f7739c) {
                return;
            }
            aVar.b();
        }

        @Override // Ih.i.c
        public final void b(long j10) {
            T[] tArr = this.f7737a;
            int length = tArr.length;
            int i10 = this.f7738b;
            Th.a<? super T> aVar = this.f7735d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f7739c) {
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
                        if (this.f7739c) {
                            return;
                        }
                        T t9 = tArr[i10];
                        if (t9 == null) {
                            aVar.onError(new NullPointerException(C1358q.d(i10, "The element at index ", " is null")));
                            return;
                        } else {
                            if (aVar.f(t9)) {
                                j11++;
                            }
                            i10++;
                        }
                    }
                }
                this.f7738b = i10;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends c<T> {
        private static final long serialVersionUID = 2587302975077663557L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p522zh.f f7736d;

        public b(p522zh.f fVar, Object[] objArr) {
            super(objArr);
            this.f7736d = fVar;
        }

        @Override // Ih.i.c
        public final void a() {
            T[] tArr = this.f7737a;
            int length = tArr.length;
            p522zh.f fVar = this.f7736d;
            for (int i10 = this.f7738b; i10 != length; i10++) {
                if (this.f7739c) {
                    return;
                }
                T t9 = tArr[i10];
                if (t9 == null) {
                    fVar.onError(new NullPointerException(C1358q.d(i10, "The element at index ", " is null")));
                    return;
                }
                fVar.c(t9);
            }
            if (this.f7739c) {
                return;
            }
            fVar.b();
        }

        @Override // Ih.i.c
        public final void b(long j10) {
            T[] tArr = this.f7737a;
            int length = tArr.length;
            int i10 = this.f7738b;
            p522zh.f fVar = this.f7736d;
            do {
                long j11 = 0;
                while (true) {
                    if (j11 == j10 || i10 == length) {
                        if (i10 == length) {
                            if (this.f7739c) {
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
                        if (this.f7739c) {
                            return;
                        }
                        T t9 = tArr[i10];
                        if (t9 == null) {
                            fVar.onError(new NullPointerException(C1358q.d(i10, "The element at index ", " is null")));
                            return;
                        } else {
                            fVar.c(t9);
                            j11++;
                            i10++;
                        }
                    }
                }
                this.f7738b = i10;
                j10 = addAndGet(-j11);
            } while (j10 != 0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<T> extends Qh.b<T> {
        private static final long serialVersionUID = -2252972430506210021L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T[] f7737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f7738b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f7739c;

        public c(T[] tArr) {
            this.f7737a = tArr;
        }

        public abstract void a();

        public abstract void b(long j10);

        @Override // zk.c
        public final void cancel() {
            this.f7739c = true;
        }

        @Override // Th.g
        public final void clear() {
            this.f7738b = this.f7737a.length;
        }

        @Override // Th.c
        public final int g(int i10) {
            return 1;
        }

        @Override // Th.g
        public final boolean isEmpty() {
            return this.f7738b == this.f7737a.length;
        }

        @Override // Th.g
        public final T poll() {
            int i10 = this.f7738b;
            T[] tArr = this.f7737a;
            if (i10 == tArr.length) {
                return null;
            }
            this.f7738b = i10 + 1;
            T t9 = tArr[i10];
            Objects.requireNonNull(t9, "array element is null");
            return t9;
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

    public i(T[] tArr) {
        this.f7734b = tArr;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        boolean z10 = fVar instanceof Th.a;
        T[] tArr = this.f7734b;
        if (z10) {
            fVar.d(new a((Th.a) fVar, tArr));
        } else {
            fVar.d(new b(fVar, tArr));
        }
    }
}
