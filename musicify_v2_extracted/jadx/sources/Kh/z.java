package Kh;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z<T, R> extends p522zh.i<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.j<? extends T>[] f11200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super Object[], ? extends R> f11201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11202c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T, R> extends AtomicInteger implements Ah.b {
        private static final long serialVersionUID = 2983708048395377667L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super R> f11203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super Object[], ? extends R> f11204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b<T, R>[] f11205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final T[] f11206d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public volatile boolean f11207e;

        public a(p522zh.k kVar, Dh.g gVar, int i10) {
            this.f11203a = kVar;
            this.f11204b = gVar;
            this.f11205c = new b[i10];
            this.f11206d = (T[]) new Object[i10];
        }

        public final void a() {
            b<T, R>[] bVarArr = this.f11205c;
            for (b<T, R> bVar : bVarArr) {
                bVar.f11209b.clear();
            }
            for (b<T, R> bVar2 : bVarArr) {
                Eh.b.a(bVar2.f11212e);
            }
        }

        public final void b() {
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.f11205c;
            p522zh.k<? super R> kVar = this.f11203a;
            T[] tArr = this.f11206d;
            int iAddAndGet = 1;
            while (true) {
                int i10 = 0;
                int i11 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i11] == null) {
                        boolean z10 = bVar.f11210c;
                        T tPoll = bVar.f11209b.poll();
                        boolean z11 = tPoll == null;
                        if (this.f11207e) {
                            a();
                            return;
                        }
                        if (z10) {
                            Throwable th3 = bVar.f11211d;
                            if (th3 != null) {
                                this.f11207e = true;
                                a();
                                kVar.onError(th3);
                                return;
                            } else if (z11) {
                                this.f11207e = true;
                                a();
                                kVar.b();
                                return;
                            }
                        }
                        if (z11) {
                            i10++;
                        } else {
                            tArr[i11] = tPoll;
                        }
                    } else if (bVar.f11210c && (th2 = bVar.f11211d) != null) {
                        this.f11207e = true;
                        a();
                        kVar.onError(th2);
                        return;
                    }
                    i11++;
                }
                if (i10 != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rMo3apply = this.f11204b.mo3apply(tArr.clone());
                        Objects.requireNonNull(rMo3apply, "The zipper returned a null value");
                        kVar.c(rMo3apply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th4) {
                        Bh.b.j(th4);
                        a();
                        kVar.onError(th4);
                        return;
                    }
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            if (this.f11207e) {
                return;
            }
            this.f11207e = true;
            for (b<T, R> bVar : this.f11205c) {
                Eh.b.a(bVar.f11212e);
            }
            if (getAndIncrement() == 0) {
                for (b<T, R> bVar2 : this.f11205c) {
                    bVar2.f11209b.clear();
                }
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return this.f11207e;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> implements p522zh.k<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<T, R> f11208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Th.i<T> f11209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f11210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Throwable f11211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final AtomicReference<Ah.b> f11212e = new AtomicReference<>();

        public b(a<T, R> aVar, int i10) {
            this.f11208a = aVar;
            this.f11209b = new Th.i<>(i10);
        }

        @Override // p522zh.k
        public final void a(Ah.b bVar) {
            Eh.b.o(this.f11212e, bVar);
        }

        @Override // p522zh.k
        public final void b() {
            this.f11210c = true;
            this.f11208a.b();
        }

        @Override // p522zh.k
        public final void c(T t9) {
            this.f11209b.offer(t9);
            this.f11208a.b();
        }

        @Override // p522zh.k
        public final void onError(Throwable th2) {
            this.f11211d = th2;
            this.f11210c = true;
            this.f11208a.b();
        }
    }

    public z(p522zh.j[] jVarArr, Dh.g gVar, int i10) {
        this.f11200a = jVarArr;
        this.f11201b = gVar;
        this.f11202c = i10;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super R> kVar) {
        p522zh.j<? extends T>[] jVarArr = this.f11200a;
        jVarArr.getClass();
        int length = jVarArr.length;
        if (length == 0) {
            kVar.a(Eh.c.INSTANCE);
            kVar.b();
            return;
        }
        a aVar = new a(kVar, this.f11201b, length);
        int i10 = this.f11202c;
        b<T, R>[] bVarArr = aVar.f11205c;
        int length2 = bVarArr.length;
        for (int i11 = 0; i11 < length2; i11++) {
            bVarArr[i11] = new b<>(aVar, i10);
        }
        aVar.lazySet(0);
        aVar.f11203a.a(aVar);
        for (int i12 = 0; i12 < length2 && !aVar.f11207e; i12++) {
            jVarArr[i12].d(bVarArr[i12]);
        }
    }
}
