package p413Tf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import la.C20236f0;

/* JADX INFO: renamed from: Tf.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6477s {

    /* JADX INFO: renamed from: Tf.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T> implements InterfaceC6476r<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final InterfaceC6476r<T> f21774a;

        /* JADX INFO: renamed from: b */
        public volatile transient boolean f21775b;

        /* JADX INFO: renamed from: c */
        public transient T f21776c;

        public a(InterfaceC6476r<T> interfaceC6476r) {
            this.f21774a = interfaceC6476r;
        }

        @Override // p413Tf.InterfaceC6476r
        public final T get() {
            if (!this.f21775b) {
                synchronized (this) {
                    try {
                        if (!this.f21775b) {
                            T t9 = this.f21774a.get();
                            this.f21776c = t9;
                            this.f21775b = true;
                            return t9;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f21776c;
        }

        public final String toString() {
            Object string;
            if (this.f21775b) {
                String strValueOf = String.valueOf(this.f21776c);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
                sb2.append("<supplier that returned ");
                sb2.append(strValueOf);
                sb2.append(">");
                string = sb2.toString();
            } else {
                string = this.f21774a;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
            sb3.append("Suppliers.memoize(");
            sb3.append(strValueOf2);
            sb3.append(")");
            return sb3.toString();
        }
    }

    /* JADX INFO: renamed from: Tf.s$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T> implements InterfaceC6476r<T> {

        /* JADX INFO: renamed from: a */
        public volatile InterfaceC6476r<T> f21777a;

        /* JADX INFO: renamed from: b */
        public volatile boolean f21778b;

        /* JADX INFO: renamed from: c */
        public T f21779c;

        @Override // p413Tf.InterfaceC6476r
        public final T get() {
            if (!this.f21778b) {
                synchronized (this) {
                    try {
                        if (!this.f21778b) {
                            InterfaceC6476r<T> interfaceC6476r = this.f21777a;
                            Objects.requireNonNull(interfaceC6476r);
                            T t9 = interfaceC6476r.get();
                            this.f21779c = t9;
                            this.f21778b = true;
                            this.f21777a = null;
                            return t9;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            return this.f21779c;
        }

        public final String toString() {
            Object string = this.f21777a;
            if (string == null) {
                String strValueOf = String.valueOf(this.f21779c);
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

    /* JADX INFO: renamed from: Tf.s$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<T> implements InterfaceC6476r<T>, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final T f21780a;

        public c(T t9) {
            this.f21780a = t9;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return C20236f0.m26736r(this.f21780a, ((c) obj).f21780a);
            }
            return false;
        }

        @Override // p413Tf.InterfaceC6476r
        public final T get() {
            return this.f21780a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f21780a});
        }

        public final String toString() {
            String strValueOf = String.valueOf(this.f21780a);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
            sb2.append("Suppliers.ofInstance(");
            sb2.append(strValueOf);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC6476r<T> m8705a(InterfaceC6476r<T> interfaceC6476r) {
        if ((interfaceC6476r instanceof b) || (interfaceC6476r instanceof a)) {
            return interfaceC6476r;
        }
        if (interfaceC6476r instanceof Serializable) {
            return new a(interfaceC6476r);
        }
        b bVar = new b();
        bVar.f21777a = interfaceC6476r;
        return bVar;
    }
}
