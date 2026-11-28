package Tf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> implements r<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r<T> f21508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile transient boolean f21509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public transient T f21510c;

        public a(r<T> rVar) {
            this.f21508a = rVar;
        }

        @Override // Tf.r
        public final T get() {
            if (!this.f21509b) {
                synchronized (this) {
                    try {
                        if (!this.f21509b) {
                            T t9 = this.f21508a.get();
                            this.f21510c = t9;
                            this.f21509b = true;
                            return t9;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f21510c;
        }

        public final String toString() {
            Object string;
            if (this.f21509b) {
                String strValueOf = String.valueOf(this.f21510c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            } else {
                string = this.f21508a;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<T> implements r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile r<T> f21511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f21512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public T f21513c;

        @Override // Tf.r
        public final T get() {
            if (!this.f21512b) {
                synchronized (this) {
                    try {
                        if (!this.f21512b) {
                            r<T> rVar = this.f21511a;
                            Objects.requireNonNull(rVar);
                            T t9 = rVar.get();
                            this.f21513c = t9;
                            this.f21512b = true;
                            this.f21511a = null;
                            return t9;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f21513c;
        }

        public final String toString() {
            Object string = this.f21511a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f21513c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<T> implements r<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f21514a;

        public c(T t9) {
            this.f21514a = t9;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return C5335f0.r(this.f21514a, ((c) obj).f21514a);
            }
            return false;
        }

        @Override // Tf.r
        public final T get() {
            return this.f21514a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f21514a});
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21514a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Suppliers.ofInstance(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    public static <T> r<T> a(r<T> rVar) {
        if ((rVar instanceof b) || (rVar instanceof a)) {
            return rVar;
        }
        if (rVar instanceof Serializable) {
            return new a(rVar);
        }
        b bVar = new b();
        bVar.f21511a = rVar;
        return bVar;
    }
}
