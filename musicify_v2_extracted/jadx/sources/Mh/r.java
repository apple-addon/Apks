package Mh;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<T, R> extends p522zh.m<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.q<? extends T>[] f12581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dh.g<? super Object[], ? extends R> f12582b;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Dh.g<T, R> {
        public a() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final R mo3apply(T t9) throws Throwable {
            R rMo3apply = r.this.f12582b.mo3apply(new Object[]{t9});
            Objects.requireNonNull(rMo3apply, "The zipper returned a null value");
            return rMo3apply;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T, R> extends AtomicInteger implements Ah.b {
        private static final long serialVersionUID = -5556924161382950569L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.o<? super R> f12584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Dh.g<? super Object[], ? extends R> f12585b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c<T>[] f12586c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object[] f12587d;

        public b(p522zh.o<? super R> oVar, int i10, Dh.g<? super Object[], ? extends R> gVar) {
            super(i10);
            this.f12584a = oVar;
            this.f12585b = gVar;
            c<T>[] cVarArr = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                cVarArr[i11] = new c<>(this, i11);
            }
            this.f12586c = cVarArr;
            this.f12587d = new Object[i10];
        }

        public final void a(int i10, Throwable th2) {
            if (getAndSet(0) <= 0) {
                Vh.a.a(th2);
                return;
            }
            c<T>[] cVarArr = this.f12586c;
            int length = cVarArr.length;
            for (int i11 = 0; i11 < i10; i11++) {
                c<T> cVar = cVarArr[i11];
                cVar.getClass();
                Eh.b.a(cVar);
            }
            while (true) {
                i10++;
                if (i10 >= length) {
                    this.f12587d = null;
                    this.f12584a.onError(th2);
                    return;
                } else {
                    c<T> cVar2 = cVarArr[i10];
                    cVar2.getClass();
                    Eh.b.a(cVar2);
                }
            }
        }

        @Override // Ah.b
        public final void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.f12586c) {
                    cVar.getClass();
                    Eh.b.a(cVar);
                }
                this.f12587d = null;
            }
        }

        @Override // Ah.b
        public final boolean e() {
            return get() <= 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> extends AtomicReference<Ah.b> implements p522zh.o<T> {
        private static final long serialVersionUID = 3323743579927613702L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T, ?> f12588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f12589b;

        public c(b<T, ?> bVar, int i10) {
            this.f12588a = bVar;
            this.f12589b = i10;
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            Eh.b.o(this, bVar);
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            this.f12588a.a(this.f12589b, th2);
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(T t9) {
            b<T, ?> bVar = this.f12588a;
            p522zh.o<? super Object> oVar = bVar.f12584a;
            Object[] objArr = bVar.f12587d;
            if (objArr != null) {
                objArr[this.f12589b] = t9;
            }
            if (bVar.decrementAndGet() == 0) {
                try {
                    Object objMo3apply = bVar.f12585b.mo3apply(objArr);
                    Objects.requireNonNull(objMo3apply, "The zipper returned a null value");
                    bVar.f12587d = null;
                    oVar.onSuccess(objMo3apply);
                } catch (Throwable th2) {
                    Bh.b.j(th2);
                    bVar.f12587d = null;
                    oVar.onError(th2);
                }
            }
        }
    }

    public r(p522zh.q<? extends T>[] qVarArr, Dh.g<? super Object[], ? extends R> gVar) {
        this.f12581a = qVarArr;
        this.f12582b = gVar;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super R> oVar) {
        p522zh.q<? extends T>[] qVarArr = this.f12581a;
        int length = qVarArr.length;
        if (length == 1) {
            qVarArr[0].b(new l.a(oVar, new a()));
            return;
        }
        b bVar = new b(oVar, length, this.f12582b);
        oVar.a(bVar);
        for (int i10 = 0; i10 < length && !bVar.e(); i10++) {
            p522zh.q<? extends T> qVar = qVarArr[i10];
            if (qVar == null) {
                bVar.a(i10, new NullPointerException("One of the sources is null"));
                return;
            }
            qVar.b(bVar.f12586c[i10]);
        }
    }
}
