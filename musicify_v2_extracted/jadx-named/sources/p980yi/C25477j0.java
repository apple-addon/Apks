package p980yi;

import java.lang.ref.SoftReference;
import p106Ei.InterfaceC1132b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25477j0 {

    /* JADX INFO: renamed from: yi.j0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> extends b<T> implements InterfaceC21222a<T> {

        /* JADX INFO: renamed from: b */
        public final InterfaceC21222a<T> f87652b;

        /* JADX INFO: renamed from: c */
        public volatile SoftReference<Object> f87653c;

        public a(InterfaceC1132b interfaceC1132b, InterfaceC21222a interfaceC21222a) {
            if (interfaceC21222a == null) {
                throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            }
            this.f87653c = null;
            this.f87652b = interfaceC21222a;
            if (interfaceC1132b != null) {
                this.f87653c = new SoftReference<>(interfaceC1132b);
            }
        }

        @Override // p803oi.InterfaceC21222a
        public final T invoke() {
            T t9;
            SoftReference<Object> softReference = this.f87653c;
            Object obj = b.f87654a;
            if (softReference != null && (t9 = (T) softReference.get()) != null) {
                if (t9 == obj) {
                    return null;
                }
                return t9;
            }
            T tInvoke = this.f87652b.invoke();
            if (tInvoke != null) {
                obj = tInvoke;
            }
            this.f87653c = new SoftReference<>(obj);
            return tInvoke;
        }
    }

    /* JADX INFO: renamed from: yi.j0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<T> {

        /* JADX INFO: renamed from: a */
        public static final a f87654a = new a();

        /* JADX INFO: renamed from: yi.j0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a {
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m31609a(InterfaceC1132b interfaceC1132b, InterfaceC21222a interfaceC21222a) {
        if (interfaceC21222a != null) {
            return new a(interfaceC1132b, interfaceC21222a);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
    }
}
