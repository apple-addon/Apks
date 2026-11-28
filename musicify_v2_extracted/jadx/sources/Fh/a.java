package Fh;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f4428a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f4429b = new g();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4430c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f4431d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f4432e = new j();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f4433f = new f();

    /* JADX INFO: renamed from: Fh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0050a<T1, T2, R> implements Dh.g<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Dh.c<? super T1, ? super T2, ? extends R> f4434a;

        public C0050a(Dh.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f4434a = cVar;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f4434a.apply(objArr2[0], objArr2[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr2.length);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T1, T2, T3, R> implements Dh.g<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.metrics.e f4435a;

        public b(com.apple.android.music.metrics.e eVar) {
            this.f4435a = eVar;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length != 3) {
                throw new IllegalArgumentException("Array of size 3 expected but got " + objArr2.length);
            }
            return this.f4435a.a(objArr2[0], objArr2[1], objArr2[2]);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T1, T2, T3, T4, R> implements Dh.g<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Dh.f<T1, T2, T3, T4, R> f4436a;

        public c(Dh.f<T1, T2, T3, T4, R> fVar) {
            this.f4436a = fVar;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr2.length);
            }
            return this.f4436a.a((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3]);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T, U> implements Callable<U>, Dh.i<U>, Dh.g<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f4437a;

        public i(Throwable th2) {
            this.f4437a = th2;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final U mo3apply(T t9) {
            return (U) this.f4437a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
            return (U) this.f4437a;
        }

        @Override // Dh.i
        public final U get() {
            return (U) this.f4437a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements Dh.e<Throwable> {
        @Override // Dh.e
        public final void accept(Throwable th2) throws Throwable {
            Throwable nullPointerException = th2;
            String str = "The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + nullPointerException;
            if (nullPointerException == null) {
                nullPointerException = new NullPointerException();
            }
            Vh.a.a(new Bh.d(str, nullPointerException));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements Dh.a {
        public final String toString() {
            return "EmptyAction";
        }

        @Override // Dh.a
        public final void run() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Runnable {
        public final String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Dh.e<Object> {
        public final String toString() {
            return "EmptyConsumer";
        }

        @Override // Dh.e
        public final void accept(Object obj) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements Dh.g<Object, Object> {
        public final String toString() {
            return "IdentityFunction";
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Object mo3apply(Object obj) {
            return obj;
        }
    }
}
