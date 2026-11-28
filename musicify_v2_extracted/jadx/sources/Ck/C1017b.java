package Ck;

import O.D0;

/* JADX INFO: renamed from: Ck.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1017b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2299b;

    /* JADX INFO: renamed from: Ck.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ck.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0022a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f2300a;

            static {
                int[] iArr = new int[D0.values().length];
                try {
                    iArr[D0.Vertical.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[D0.Horizontal.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f2300a = iArr;
            }
        }

        public static C1017b a(D0 orientation, C1015a padding, boolean z10) {
            C1017b c1017b;
            kotlin.jvm.internal.l.g(orientation, "orientation");
            kotlin.jvm.internal.l.g(padding, "padding");
            int i10 = C0022a.f2300a[orientation.ordinal()];
            if (i10 == 1) {
                c1017b = new C1017b(padding.f2295c, padding.f2296d);
            } else {
                if (i10 != 2) {
                    throw new p020ai.n();
                }
                c1017b = new C1017b(padding.f2293a, padding.f2294b);
            }
            if (z10) {
                return new C1017b(c1017b.f2299b, c1017b.f2298a);
            }
            if (z10) {
                throw new p020ai.n();
            }
            return c1017b;
        }
    }

    public C1017b(float f10, float f11) {
        this.f2298a = f10;
        this.f2299b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1017b)) {
            return false;
        }
        C1017b c1017b = (C1017b) obj;
        return Float.compare(this.f2298a, c1017b.f2298a) == 0 && Float.compare(this.f2299b, c1017b.f2299b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2299b) + (Float.hashCode(this.f2298a) * 31);
    }

    public final String toString() {
        return "CollectionScrollPadding(start=" + this.f2298a + ", end=" + this.f2299b + ")";
    }
}
