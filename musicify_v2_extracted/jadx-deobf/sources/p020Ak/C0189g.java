package p020Ak;

import android.annotation.TargetApi;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: Ak.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(24)
@IgnoreJRERequirement
public final class C0189g extends InterfaceC0187e.a {

    /* JADX INFO: renamed from: Ak.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class a<R> implements InterfaceC0187e<R, CompletableFuture<R>> {

        /* JADX INFO: renamed from: a */
        public final Type f625a;

        /* JADX INFO: renamed from: Ak.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @IgnoreJRERequirement
        public class C25952a implements InterfaceC0188f<R> {

            /* JADX INFO: renamed from: a */
            public final b f626a;

            public C25952a(b bVar) {
                this.f626a = bVar;
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: c */
            public final void mo231c(InterfaceC0186d<R> interfaceC0186d, Throwable th2) {
                this.f626a.completeExceptionally(th2);
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: g */
            public final void mo234g(InterfaceC0186d<R> interfaceC0186d, C0176E<R> c0176e) {
                boolean zM25975c = c0176e.f599a.m25975c();
                b bVar = this.f626a;
                if (zM25975c) {
                    bVar.complete(c0176e.f600b);
                } else {
                    bVar.completeExceptionally(new C0196n(c0176e));
                }
            }
        }

        public a(Type type) {
            this.f625a = type;
        }

        @Override // p020Ak.InterfaceC0187e
        /* JADX INFO: renamed from: a */
        public final Type mo380a() {
            return this.f625a;
        }

        @Override // p020Ak.InterfaceC0187e
        /* JADX INFO: renamed from: b */
        public final Object mo381b(C0204v c0204v) {
            b bVar = new b(c0204v);
            c0204v.mo378l0(new C25952a(bVar));
            return bVar;
        }
    }

    /* JADX INFO: renamed from: Ak.g$b */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class b<T> extends CompletableFuture<T> {

        /* JADX INFO: renamed from: a */
        public final C0204v f627a;

        public b(C0204v c0204v) {
            this.f627a = c0204v;
        }

        @Override // java.util.concurrent.CompletableFuture, java.util.concurrent.Future
        public final boolean cancel(boolean z10) {
            if (z10) {
                this.f627a.cancel();
            }
            return super.cancel(z10);
        }
    }

    /* JADX INFO: renamed from: Ak.g$c */
    /* JADX INFO: compiled from: MusicApp */
    @IgnoreJRERequirement
    public static final class c<R> implements InterfaceC0187e<R, CompletableFuture<C0176E<R>>> {

        /* JADX INFO: renamed from: a */
        public final Type f628a;

        /* JADX INFO: renamed from: Ak.g$c$a */
        /* JADX INFO: compiled from: MusicApp */
        @IgnoreJRERequirement
        public class a implements InterfaceC0188f<R> {

            /* JADX INFO: renamed from: a */
            public final b f629a;

            public a(b bVar) {
                this.f629a = bVar;
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: c */
            public final void mo231c(InterfaceC0186d<R> interfaceC0186d, Throwable th2) {
                this.f629a.completeExceptionally(th2);
            }

            @Override // p020Ak.InterfaceC0188f
            /* JADX INFO: renamed from: g */
            public final void mo234g(InterfaceC0186d<R> interfaceC0186d, C0176E<R> c0176e) {
                this.f629a.complete(c0176e);
            }
        }

        public c(Type type) {
            this.f628a = type;
        }

        @Override // p020Ak.InterfaceC0187e
        /* JADX INFO: renamed from: a */
        public final Type mo380a() {
            return this.f628a;
        }

        @Override // p020Ak.InterfaceC0187e
        /* JADX INFO: renamed from: b */
        public final Object mo381b(C0204v c0204v) {
            b bVar = new b(c0204v);
            c0204v.mo378l0(new a(bVar));
            return bVar;
        }
    }

    @Override // p020Ak.InterfaceC0187e.a
    /* JADX INFO: renamed from: a */
    public final InterfaceC0187e mo382a(Type type, Annotation[] annotationArr) {
        if (C0182K.m361e(type) != CompletableFuture.class) {
            return null;
        }
        if (!(type instanceof ParameterizedType)) {
            throw new IllegalStateException("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
        }
        Type typeM360d = C0182K.m360d(0, (ParameterizedType) type);
        if (C0182K.m361e(typeM360d) != C0176E.class) {
            return new a(typeM360d);
        }
        if (typeM360d instanceof ParameterizedType) {
            return new c(C0182K.m360d(0, (ParameterizedType) typeM360d));
        }
        throw new IllegalStateException("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
    }
}
