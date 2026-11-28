package p651g3;

import kotlin.jvm.internal.C19981l;
import ni.InterfaceC20884b;

/* JADX INFO: renamed from: g3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18641a {

    /* JADX INFO: renamed from: c */
    public static final C18641a f60101c = new C18641a(0, 0);

    /* JADX INFO: renamed from: d */
    public static final C18641a f60102d = new C18641a(2, 0);

    /* JADX INFO: renamed from: e */
    public static final C18641a f60103e = new C18641a(0, 1);

    /* JADX INFO: renamed from: f */
    public static final C18641a f60104f = new C18641a(1, 1);

    /* JADX INFO: renamed from: g */
    public static final C18641a f60105g = new C18641a(1, 2);

    /* JADX INFO: renamed from: h */
    public static final C18641a f60106h = new C18641a(2, 2);

    /* JADX INFO: renamed from: a */
    public final int f60107a;

    /* JADX INFO: renamed from: b */
    public final int f60108b;

    /* JADX INFO: renamed from: g3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f60109a;

        public /* synthetic */ a(int i10) {
            this.f60109a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ a m24777a(int i10) {
            return new a(i10);
        }

        /* JADX INFO: renamed from: b */
        public static String m24778b(int i10) {
            return "Horizontal(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return this.f60109a == ((a) obj).f60109a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f60109a);
        }

        public final String toString() {
            return m24778b(this.f60109a);
        }
    }

    /* JADX INFO: renamed from: g3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f60110a;

        public /* synthetic */ b(int i10) {
            this.f60110a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ b m24779a(int i10) {
            return new b(i10);
        }

        /* JADX INFO: renamed from: b */
        public static String m24780b(int i10) {
            return "Vertical(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f60110a == ((b) obj).f60110a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f60110a);
        }

        public final String toString() {
            return m24780b(this.f60110a);
        }
    }

    public C18641a(int i10, int i11) {
        this.f60107a = i10;
        this.f60108b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C18641a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.glance.layout.Alignment");
        C18641a c18641a = (C18641a) obj;
        return this.f60107a == c18641a.f60107a && this.f60108b == c18641a.f60108b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f60108b) + (Integer.hashCode(this.f60107a) * 31);
    }

    public final String toString() {
        return "Alignment(horizontal=" + ((Object) a.m24778b(this.f60107a)) + ", vertical=" + ((Object) b.m24780b(this.f60108b)) + ')';
    }
}
