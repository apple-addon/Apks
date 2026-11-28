package p064Ck;

import ai.C8537n;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;

/* JADX INFO: renamed from: Ck.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0680b {

    /* JADX INFO: renamed from: a */
    public final float f2297a;

    /* JADX INFO: renamed from: b */
    public final float f2298b;

    /* JADX INFO: renamed from: Ck.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: Ck.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C25955a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f2299a;

            static {
                int[] iArr = new int[EnumC4150D0.values().length];
                try {
                    iArr[EnumC4150D0.Vertical.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4150D0.Horizontal.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f2299a = iArr;
            }
        }

        /* JADX INFO: renamed from: a */
        public static C0680b m1275a(EnumC4150D0 orientation, C0678a padding, boolean z10) {
            C0680b c0680b;
            C19981l.m26525g(orientation, "orientation");
            C19981l.m26525g(padding, "padding");
            int i10 = C25955a.f2299a[orientation.ordinal()];
            if (i10 == 1) {
                c0680b = new C0680b(padding.f2294c, padding.f2295d);
            } else {
                if (i10 != 2) {
                    throw new C8537n();
                }
                c0680b = new C0680b(padding.f2292a, padding.f2293b);
            }
            if (z10) {
                return new C0680b(c0680b.f2298b, c0680b.f2297a);
            }
            if (z10) {
                throw new C8537n();
            }
            return c0680b;
        }
    }

    public C0680b(float f10, float f11) {
        this.f2297a = f10;
        this.f2298b = f11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0680b)) {
            return false;
        }
        C0680b c0680b = (C0680b) obj;
        return Float.compare(this.f2297a, c0680b.f2297a) == 0 && Float.compare(this.f2298b, c0680b.f2298b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2298b) + (Float.hashCode(this.f2297a) * 31);
    }

    public final String toString() {
        return "CollectionScrollPadding(start=" + this.f2297a + ", end=" + this.f2298b + ")";
    }
}
