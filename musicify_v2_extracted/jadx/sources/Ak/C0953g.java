package Ak;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: Ak.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class C0953g extends InterfaceC0951e.a {

    /* JADX INFO: renamed from: Ak.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class a<R> implements InterfaceC0951e<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f648a;

        /* JADX INFO: renamed from: Ak.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @IgnoreJRERequirement
        public class C0007a implements InterfaceC0952f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f649a;

            public C0007a(b bVar) {
                this.f649a = bVar;
            }

            @Override // Ak.InterfaceC0952f
            public final void c(InterfaceC0950d<R> interfaceC0950d, Throwable th2) {
                this.f649a.completeExceptionally(th2);
            }

            @Override // Ak.InterfaceC0952f
            public final void g(InterfaceC0950d<R> interfaceC0950d, E<R> e10) {
                boolean zC = e10.f622a.c();
                b bVar = this.f649a;
                if (zC) {
                    bVar.complete(e10.f623b);
                } else {
                    bVar.completeExceptionally(new n(e10));
                }
            }
        }

        public a(Type type) {
            this.f648a = type;
        }

        @Override // Ak.InterfaceC0951e
        public final Type a() {
            return this.f648a;
        }

        @Override // Ak.InterfaceC0951e
        public final Object b(v vVar) {
            b bVar = new b(vVar);
            vVar.l0(new C0007a(bVar));
            return bVar;
        }
    }

    /* JADX INFO: renamed from: Ak.g$b */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f650a;

        public b(v vVar) {
            this.f650a = vVar;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            if (z10) {
                this.f650a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* JADX INFO: renamed from: Ak.g$c */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class c<R> implements InterfaceC0951e<R, CompletableFuture<E<R>>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f651a;

        /* JADX INFO: renamed from: Ak.g$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @IgnoreJRERequirement
        public class a implements InterfaceC0952f<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f652a;

            public a(b bVar) {
                this.f652a = bVar;
            }

            @Override // Ak.InterfaceC0952f
            public final void c(InterfaceC0950d<R> interfaceC0950d, Throwable th2) {
                this.f652a.completeExceptionally(th2);
            }

            @Override // Ak.InterfaceC0952f
            public final void g(InterfaceC0950d<R> interfaceC0950d, E<R> e10) {
                this.f652a.complete(e10);
            }
        }

        public c(Type type) {
            this.f651a = type;
        }

        @Override // Ak.InterfaceC0951e
        public final Type a() {
            return this.f651a;
        }

        @Override // Ak.InterfaceC0951e
        public final Object b(v vVar) {
            b bVar = new b(vVar);
            vVar.l0(new a(bVar));
            return bVar;
        }
    }

    @Override // Ak.InterfaceC0951e.a
    public final InterfaceC0951e a(Type type, Annotation[] annotationArr) {
        if (K.e(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeD = K.d(0, (ParameterizedType) type);
        if (K.e(typeD) != E.class) {
            return new a(typeD);
        }
        if (typeD instanceof ParameterizedType) {
            return new c(K.d(0, (ParameterizedType) typeD));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
