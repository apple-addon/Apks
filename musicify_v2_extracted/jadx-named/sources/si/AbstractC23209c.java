package si;

import java.io.Serializable;
import ki.C19951a;
import p698ii.C19217b;
import p885ti.C23357a;

/* JADX INFO: renamed from: si.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23209c {

    /* JADX INFO: renamed from: a */
    public static final a f77436a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC23207a f77437b;

    /* JADX INFO: renamed from: si.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC23209c implements Serializable {

        /* JADX INFO: renamed from: si.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26269a implements Serializable {

            /* JADX INFO: renamed from: a */
            public static final C26269a f77438a = new C26269a();
            private static final long serialVersionUID = 0;

            private final Object readResolve() {
                return AbstractC23209c.f77436a;
            }
        }

        private final Object writeReplace() {
            return C26269a.f77438a;
        }

        @Override // si.AbstractC23209c
        /* JADX INFO: renamed from: a */
        public final int mo29501a(int i10) {
            return AbstractC23209c.f77437b.mo29501a(i10);
        }

        @Override // si.AbstractC23209c
        /* JADX INFO: renamed from: b */
        public final int mo29502b() {
            return AbstractC23209c.f77437b.mo29502b();
        }

        @Override // si.AbstractC23209c
        /* JADX INFO: renamed from: c */
        public final int mo29505c(int i10, int i11) {
            return AbstractC23209c.f77437b.mo29505c(i10, i11);
        }
    }

    static {
        C19217b.f61469a.getClass();
        Integer num = C19951a.a.f64566a;
        f77437b = (num == null || num.intValue() >= 34) ? new C23357a() : new C23208b();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo29501a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract int mo29502b();

    /* JADX INFO: renamed from: c */
    public int mo29505c(int i10, int i11) {
        int iMo29502b;
        int i12;
        int iMo29501a;
        if (i11 <= i10) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i10) + ", " + Integer.valueOf(i11) + ").").toString());
        }
        int i13 = i11 - i10;
        if (i13 > 0 || i13 == Integer.MIN_VALUE) {
            if (((-i13) & i13) == i13) {
                iMo29501a = mo29501a(31 - Integer.numberOfLeadingZeros(i13));
            } else {
                do {
                    iMo29502b = mo29502b() >>> 1;
                    i12 = iMo29502b % i13;
                } while ((i13 - 1) + (iMo29502b - i12) < 0);
                iMo29501a = i12;
            }
            return i10 + iMo29501a;
        }
        while (true) {
            int iMo29502b2 = mo29502b();
            if (i10 <= iMo29502b2 && iMo29502b2 < i11) {
                return iMo29502b2;
            }
        }
    }
}
