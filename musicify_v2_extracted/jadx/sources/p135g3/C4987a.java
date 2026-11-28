package p135g3;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: g3.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4987a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4987a f58546c = new C4987a(0, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4987a f58547d = new C4987a(2, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C4987a f58548e = new C4987a(0, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4987a f58549f = new C4987a(1, 1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C4987a f58550g = new C4987a(1, 2);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4987a f58551h = new C4987a(2, 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f58553b;

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class C0691a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58554a;

        public /* synthetic */ C0691a(int i10) {
            this.f58554a = i10;
        }

        public static final /* synthetic */ C0691a a(int i10) {
            return new C0691a(i10);
        }

        public static String b(int i10) {
            return "Horizontal(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof C0691a) {
                return this.f58554a == ((C0691a) obj).f58554a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f58554a);
        }

        public final String toString() {
            return b(this.f58554a);
        }
    }

    /* JADX INFO: renamed from: g3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @p287ni.b
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f58555a;

        public /* synthetic */ b(int i10) {
            this.f58555a = i10;
        }

        public static final /* synthetic */ b a(int i10) {
            return new b(i10);
        }

        public static String b(int i10) {
            return "Vertical(value=" + i10 + ')';
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f58555a == ((b) obj).f58555a;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f58555a);
        }

        public final String toString() {
            return b(this.f58555a);
        }
    }

    public C4987a(int i10, int i11) {
        this.f58552a = i10;
        this.f58553b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C4987a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.e(obj, "null cannot be cast to non-null type androidx.glance.layout.Alignment");
        C4987a c4987a = (C4987a) obj;
        return this.f58552a == c4987a.f58552a && this.f58553b == c4987a.f58553b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f58553b) + (Integer.hashCode(this.f58552a) * 31);
    }

    public final String toString() {
        return "Alignment(horizontal=" + ((Object) C0691a.b(this.f58552a)) + ", vertical=" + ((Object) b.b(this.f58553b)) + ')';
    }
}
