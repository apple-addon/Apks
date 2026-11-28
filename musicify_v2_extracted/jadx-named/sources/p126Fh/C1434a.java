package p126Fh;

import com.apple.android.music.metrics.C13334e;
import java.util.concurrent.Callable;
import p039Bh.C0406d;
import p083Dh.InterfaceC0869a;
import p083Dh.InterfaceC0871c;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0874f;
import p083Dh.InterfaceC0875g;
import p083Dh.InterfaceC0877i;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Fh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1434a {

    /* JADX INFO: renamed from: a */
    public static final h f4448a = new h();

    /* JADX INFO: renamed from: b */
    public static final g f4449b = new g();

    /* JADX INFO: renamed from: c */
    public static final d f4450c = new d();

    /* JADX INFO: renamed from: d */
    public static final e f4451d = new e();

    /* JADX INFO: renamed from: e */
    public static final j f4452e = new j();

    /* JADX INFO: renamed from: f */
    public static final f f4453f = new f();

    /* JADX INFO: renamed from: Fh.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T1, T2, R> implements InterfaceC0875g<Object[], R> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0871c<? super T1, ? super T2, ? extends R> f4454a;

        public a(InterfaceC0871c<? super T1, ? super T2, ? extends R> interfaceC0871c) {
            this.f4454a = interfaceC0871c;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length == 2) {
                return this.f4454a.apply(objArr2[0], objArr2[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr2.length);
        }
    }

    /* JADX INFO: renamed from: Fh.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T1, T2, T3, R> implements InterfaceC0875g<Object[], R> {

        /* JADX INFO: renamed from: a */
        public final C13334e f4455a;

        public b(C13334e c13334e) {
            this.f4455a = c13334e;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length != 3) {
                throw new IllegalArgumentException("Array of size 3 expected but got " + objArr2.length);
            }
            return this.f4455a.m16939a(objArr2[0], objArr2[1], objArr2[2]);
        }
    }

    /* JADX INFO: renamed from: Fh.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T1, T2, T3, T4, R> implements InterfaceC0875g<Object[], R> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0874f<T1, T2, T3, T4, R> f4456a;

        public c(InterfaceC0874f<T1, T2, T3, T4, R> interfaceC0874f) {
            this.f4456a = interfaceC0874f;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object[] objArr) throws Throwable {
            Object[] objArr2 = objArr;
            if (objArr2.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr2.length);
            }
            return this.f4456a.mo1535a((T1) objArr2[0], (T2) objArr2[1], (T3) objArr2[2], (T4) objArr2[3]);
        }
    }

    /* JADX INFO: renamed from: Fh.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
    }

    /* JADX INFO: renamed from: Fh.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i<T, U> implements Callable<U>, InterfaceC0877i<U>, InterfaceC0875g<T, U> {

        /* JADX INFO: renamed from: a */
        public final Throwable f4457a;

        public i(Throwable th2) {
            this.f4457a = th2;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final U mo32311apply(T t9) {
            return (U) this.f4457a;
        }

        @Override // java.util.concurrent.Callable
        public final U call() {
            return (U) this.f4457a;
        }

        @Override // p083Dh.InterfaceC0877i
        public final U get() {
            return (U) this.f4457a;
        }
    }

    /* JADX INFO: renamed from: Fh.a$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements InterfaceC0873e<Throwable> {
        @Override // p083Dh.InterfaceC0873e
        public final void accept(Throwable th2) throws Throwable {
            Throwable nullPointerException = th2;
            String str = "The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + nullPointerException;
            if (nullPointerException == null) {
                nullPointerException = new NullPointerException();
            }
            C7220a.m9702a(new C0406d(str, nullPointerException));
        }
    }

    /* JADX INFO: renamed from: Fh.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC0869a {
        public final String toString() {
            return "EmptyAction";
        }

        @Override // p083Dh.InterfaceC0869a
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: Fh.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements Runnable {
        public final String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* JADX INFO: renamed from: Fh.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC0873e<Object> {
        public final String toString() {
            return "EmptyConsumer";
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Object obj) {
        }
    }

    /* JADX INFO: renamed from: Fh.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements InterfaceC0875g<Object, Object> {
        public final String toString() {
            return "IdentityFunction";
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Object mo32311apply(Object obj) {
            return obj;
        }
    }
}
