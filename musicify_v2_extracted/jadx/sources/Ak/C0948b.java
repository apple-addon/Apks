package Ak;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import kotlin.Unit;
import wk.C6716f;

/* JADX INFO: renamed from: Ak.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0948b extends InterfaceC0954h.a {

    /* JADX INFO: renamed from: Ak.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0954h<jk.F, jk.F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f642a = new a();

        @Override // Ak.InterfaceC0954h
        public final jk.F convert(jk.F f10) throws IOException {
            jk.F f11 = f10;
            try {
                C6716f c6716f = new C6716f();
                f11.h().T(c6716f);
                return new jk.E(f11.c(), f11.b(), c6716f);
            } finally {
                f11.close();
            }
        }
    }

    /* JADX INFO: renamed from: Ak.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0006b implements InterfaceC0954h<jk.C, jk.C> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0006b f643a = new C0006b();

        @Override // Ak.InterfaceC0954h
        public final jk.C convert(jk.C c10) throws IOException {
            return c10;
        }
    }

    /* JADX INFO: renamed from: Ak.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC0954h<jk.F, jk.F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f644a = new c();

        @Override // Ak.InterfaceC0954h
        public final jk.F convert(jk.F f10) throws IOException {
            return f10;
        }
    }

    /* JADX INFO: renamed from: Ak.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC0954h<Object, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f645a = new d();

        @Override // Ak.InterfaceC0954h
        public final String convert(Object obj) throws IOException {
            return obj.toString();
        }
    }

    /* JADX INFO: renamed from: Ak.b$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC0954h<jk.F, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f646a = new e();

        @Override // Ak.InterfaceC0954h
        public final Unit convert(jk.F f10) throws IOException {
            f10.close();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: Ak.b$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC0954h<jk.F, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f647a = new f();

        @Override // Ak.InterfaceC0954h
        public final Void convert(jk.F f10) throws IOException {
            f10.close();
            return null;
        }
    }

    @Override // Ak.InterfaceC0954h.a
    public final InterfaceC0954h a(Type type) {
        if (jk.C.class.isAssignableFrom(K.e(type))) {
            return C0006b.f643a;
        }
        return null;
    }

    @Override // Ak.InterfaceC0954h.a
    public final InterfaceC0954h<jk.F, ?> b(Type type, Annotation[] annotationArr, G g10) {
        if (type == jk.F.class) {
            return K.h(Bk.w.class, annotationArr) ? c.f644a : a.f642a;
        }
        if (type == Void.class) {
            return f.f647a;
        }
        if (K.i(type)) {
            return e.f646a;
        }
        return null;
    }
}
