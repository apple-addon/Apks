package p020Ak;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;
import p721jk.C19572A;

/* JADX INFO: renamed from: Ak.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0194l extends InterfaceC0187e.a {

    /* JADX INFO: renamed from: a */
    public final Executor f639a;

    /* JADX INFO: renamed from: Ak.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC0186d<T> {

        /* JADX INFO: renamed from: a */
        public final Executor f640a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC0186d<T> f641b;

        /* JADX INFO: renamed from: Ak.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C25953a implements InterfaceC0188f<T> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC0188f f642a;

            public C25953a(InterfaceC0188f interfaceC0188f) {
                this.f642a = interfaceC0188f;
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: c */
            public final void mo231c(InterfaceC0186d<T> interfaceC0186d, Throwable th2) {
                a.this.f640a.execute(new RunnableC0193k(this, this.f642a, th2, 0));
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: g */
            public final void mo234g(InterfaceC0186d<T> interfaceC0186d, final C0176E<T> c0176e) {
                Executor executor = a.this.f640a;
                final InterfaceC0188f interfaceC0188f = this.f642a;
                executor.execute(new Runnable() { // from class: Ak.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        C0194l.a aVar = C0194l.a.this;
                        boolean zIsCanceled = aVar.f641b.isCanceled();
                        InterfaceC0188f interfaceC0188f2 = interfaceC0188f;
                        if (zIsCanceled) {
                            interfaceC0188f2.mo231c(aVar, new IOException("Canceled"));
                        } else {
                            interfaceC0188f2.mo234g(aVar, c0176e);
                        }
                    }
                });
            }
        }

        public a(Executor executor, InterfaceC0186d<T> interfaceC0186d) {
            this.f640a = executor;
            this.f641b = interfaceC0186d;
        }

        @Override // p020Ak.InterfaceC0186d
        /* JADX INFO: renamed from: L */
        public final boolean mo376L() {
            return this.f641b.mo376L();
        }

        @Override // p020Ak.InterfaceC0186d
        public final void cancel() {
            this.f641b.cancel();
        }

        @Override // p020Ak.InterfaceC0186d
        /* JADX INFO: renamed from: d */
        public final C0176E<T> mo377d() throws IOException {
            return this.f641b.mo377d();
        }

        @Override // p020Ak.InterfaceC0186d
        public final boolean isCanceled() {
            return this.f641b.isCanceled();
        }

        @Override // p020Ak.InterfaceC0186d
        /* JADX INFO: renamed from: l0 */
        public final void mo378l0(InterfaceC0188f<T> interfaceC0188f) {
            this.f641b.mo378l0(new C25953a(interfaceC0188f));
        }

        @Override // p020Ak.InterfaceC0186d
        /* JADX INFO: renamed from: u */
        public final C19572A mo379u() {
            return this.f641b.mo379u();
        }

        @Override // p020Ak.InterfaceC0186d
        /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0186d<T> m32308clone() {
            return new a(this.f640a, this.f641b.m32308clone());
        }
    }

    public C0194l(Executor executor) {
        this.f639a = executor;
    }

    @Override // p020Ak.InterfaceC0187e.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0187e mo382a(Type type, Annotation[] annotationArr) {
        if (C0182K.m361e(type) != InterfaceC0186d.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new C0191i(C0182K.m360d(0, (ParameterizedType) type), C0182K.m364h(InterfaceC0180I.class, annotationArr) ? null : this.f639a);
        }
        throw new IllegalArgumentException("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
    }
}
