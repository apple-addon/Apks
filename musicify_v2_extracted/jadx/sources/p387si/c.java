package p387si;

import java.io.Serializable;
import p189ii.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f75702a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p387si.a f75703b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends c implements Serializable {

        /* JADX INFO: renamed from: si.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0826a implements Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0826a f75704a = new C0826a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return c.f75702a;
            }
        }

        private final Object writeReplace() {
            return C0826a.f75704a;
        }

        @Override // p387si.c
        public final int a(int i10) {
            return c.f75703b.a(i10);
        }

        @Override // p387si.c
        public final int b() {
            return c.f75703b.b();
        }

        @Override // p387si.c
        public final int c(int i10, int i11) {
            return c.f75703b.c(i10, i11);
        }
    }

    static {
        b.f59901a.getClass();
        Integer num = p231ki.a.C0745a.f62948a;
        f75703b = (num == null || num.intValue() >= 34) ? new p407ti.a() : new b();
    }

    public abstract int a(int i10);

    public abstract int b();

    public int c(int i10, int i11) {
        int iB;
        int i12;
        int iA;
        if (i11 <= i10) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i10) + ", " + Integer.valueOf(i11) + ").").toString());
        }
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iA = a(31 - Integer.numberOfLeadingZeros(i13));
            } else {
                do {
                    iB = b() >>> 1;
                    i12 = iB % i13;
                } while ((i13 - 1) + (iB - i12) < 0);
                iA = i12;
            }
            return i10 + iA;
        }
        while (true) {
            int iB2 = b();
            if (i10 <= iB2 && iB2 < i11) {
                return iB2;
            }
        }
    }
}
