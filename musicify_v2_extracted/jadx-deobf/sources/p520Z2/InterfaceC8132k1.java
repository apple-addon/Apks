package p520Z2;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Z2.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8132k1 {

    /* JADX INFO: renamed from: Z2.k1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC8132k1 {

        /* JADX INFO: renamed from: a */
        public static final a f28186a = new a();

        public final String toString() {
            return "SizeMode.Exact";
        }
    }

    /* JADX INFO: renamed from: Z2.k1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8132k1 {
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!b.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.glance.appwidget.SizeMode.Responsive");
            return true;
        }

        public final int hashCode() {
            throw null;
        }

        public final String toString() {
            return "SizeMode.Responsive(sizes=null)";
        }
    }

    /* JADX INFO: renamed from: Z2.k1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC8132k1 {

        /* JADX INFO: renamed from: a */
        public static final c f28187a = new c();

        public final String toString() {
            return "SizeMode.Single";
        }
    }
}
