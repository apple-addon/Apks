package p306Oc;

import java.util.ArrayDeque;
import p622ed.C18279l;

/* JADX INFO: renamed from: Oc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4460q<A, B> {

    /* JADX INFO: renamed from: a */
    public final C4459p f15157a = new C4459p(500);

    /* JADX INFO: renamed from: Oc.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<A> {

        /* JADX INFO: renamed from: d */
        public static final ArrayDeque f15158d;

        /* JADX INFO: renamed from: a */
        public int f15159a;

        /* JADX INFO: renamed from: b */
        public int f15160b;

        /* JADX INFO: renamed from: c */
        public A f15161c;

        static {
            char[] cArr = C18279l.f58759a;
            f15158d = new ArrayDeque(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public static a m6789a(int i10, int i11, Object obj) {
            a aVar;
            ArrayDeque arrayDeque = f15158d;
            synchronized (arrayDeque) {
                aVar = (a) arrayDeque.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f15161c = obj;
            aVar.f15160b = i10;
            aVar.f15159a = i11;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f15160b == aVar.f15160b && this.f15159a == aVar.f15159a && this.f15161c.equals(aVar.f15161c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f15161c.hashCode() + (((this.f15159a * 31) + this.f15160b) * 31);
        }
    }
}
