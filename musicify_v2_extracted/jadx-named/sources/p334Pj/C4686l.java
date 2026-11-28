package p334Pj;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: Pj.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC20884b
public final class C4686l<T> {

    /* JADX INFO: renamed from: b */
    public static final b f15738b = new b();

    /* JADX INFO: renamed from: a */
    public final Object f15739a;

    /* JADX INFO: renamed from: Pj.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {

        /* JADX INFO: renamed from: a */
        public final Throwable f15740a;

        public a(Throwable th2) {
            this.f15740a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return C19981l.m26521c(this.f15740a, ((a) obj).f15740a);
            }
            return false;
        }

        public final int hashCode() {
            Throwable th2 = this.f15740a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // p334Pj.C4686l.b
        public final String toString() {
            return "Closed(" + this.f15740a + ')';
        }
    }

    /* JADX INFO: renamed from: Pj.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public String toString() {
            return "Failed";
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Throwable m6972a(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f15740a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final T m6973b(Object obj) {
        if (obj instanceof b) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4686l) {
            return C19981l.m26521c(this.f15739a, ((C4686l) obj).f15739a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f15739a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f15739a;
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
