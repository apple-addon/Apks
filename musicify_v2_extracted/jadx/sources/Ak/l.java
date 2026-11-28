package Ak;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends InterfaceC0951e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f662a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC0950d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Executor f663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final InterfaceC0950d<T> f664b;

        /* JADX INFO: renamed from: Ak.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0008a implements InterfaceC0952f<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC0952f f665a;

            public C0008a(InterfaceC0952f interfaceC0952f) {
                this.f665a = interfaceC0952f;
            }

            @Override // Ak.InterfaceC0952f
            public final void c(InterfaceC0950d<T> interfaceC0950d, Throwable th2) {
                a.this.f663a.execute(new RunnableC0957k(this, this.f665a, th2, 0));
            }

            @Override // Ak.InterfaceC0952f
            public final void g(InterfaceC0950d<T> interfaceC0950d, final E<T> e10) {
                Executor executor = a.this.f663a;
                final InterfaceC0952f interfaceC0952f = this.f665a;
                executor.execute(new Runnable() { // from class: Ak.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        l.a aVar = l.a.this;
                        boolean zIsCanceled = aVar.f664b.isCanceled();
                        InterfaceC0952f interfaceC0952f2 = interfaceC0952f;
                        if (zIsCanceled) {
                            interfaceC0952f2.c(aVar, new IOException("Canceled"));
                        } else {
                            interfaceC0952f2.g(aVar, e10);
                        }
                    }
                });
            }
        }

        public a(Executor executor, InterfaceC0950d<T> interfaceC0950d) {
            this.f663a = executor;
            this.f664b = interfaceC0950d;
        }

        @Override // Ak.InterfaceC0950d
        public final boolean L() {
            return this.f664b.L();
        }

        @Override // Ak.InterfaceC0950d
        public final void cancel() {
            this.f664b.cancel();
        }

        @Override // Ak.InterfaceC0950d
        public final E<T> d() throws IOException {
            return this.f664b.d();
        }

        @Override // Ak.InterfaceC0950d
        public final boolean isCanceled() {
            return this.f664b.isCanceled();
        }

        @Override // Ak.InterfaceC0950d
        public final void l0(InterfaceC0952f<T> interfaceC0952f) {
            this.f664b.l0(new C0008a(interfaceC0952f));
        }

        @Override // Ak.InterfaceC0950d
        public final jk.A u() {
            return this.f664b.u();
        }

        @Override // Ak.InterfaceC0950d
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0950d<T> m0clone() {
            return new a(this.f663a, this.f664b.m0clone());
        }
    }

    public l(Executor executor) {
        this.f662a = executor;
    }

    @Override // Ak.InterfaceC0951e.a
    public final InterfaceC0951e a(Type type, Annotation[] annotationArr) {
        if (K.e(type) != InterfaceC0950d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new C0955i(K.d(0, (ParameterizedType) type), K.h(I.class, annotationArr) ? null : this.f662a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
