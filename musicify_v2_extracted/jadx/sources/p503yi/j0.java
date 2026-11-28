package p503yi;

import Ei.InterfaceC1069b;
import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j0 {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> extends b<T> implements p308oi.a<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<T> f85749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile SoftReference<Object> f85750c;

        public a(InterfaceC1069b interfaceC1069b, p308oi.a aVar) {
            if (aVar == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.f85750c = null;
            this.f85749b = aVar;
            if (interfaceC1069b != null) {
                this.f85750c = new SoftReference<>(interfaceC1069b);
            }
        }

        @Override // p308oi.a
        public final T invoke() {
            T t9;
            SoftReference<Object> softReference = this.f85750c;
            Object obj = b.f85751a;
            if (softReference != null && (t9 = (T) softReference.get()) != null) {
                if (t9 == obj) {
                    return null;
                }
                return t9;
            }
            T tInvoke = this.f85749b.invoke();
            if (tInvoke != null) {
                obj = tInvoke;
            }
            this.f85750c = new SoftReference<>(obj);
            return tInvoke;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f85751a = new a();

        /* JADX INFO: compiled from: MusicApp */
        public static class a {
        }
    }

    public static a a(InterfaceC1069b interfaceC1069b, p308oi.a aVar) {
        if (aVar != null) {
            return new a(interfaceC1069b, aVar);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }
}
