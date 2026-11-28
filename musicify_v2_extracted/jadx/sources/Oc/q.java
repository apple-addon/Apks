package Oc;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f14968a = new p(500);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayDeque f14969d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f14971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f14972c;

        static {
            char[] cArr = p103ed.l.f57242a;
            f14969d = new ArrayDeque(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a a(int i10, int i11, Object obj) {
            a aVar;
            ArrayDeque arrayDeque = f14969d;
            synchronized (arrayDeque) {
                aVar = (a) arrayDeque.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f14972c = obj;
            aVar.f14971b = i10;
            aVar.f14970a = i11;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f14971b == aVar.f14971b && this.f14970a == aVar.f14970a && this.f14972c.equals(aVar.f14972c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f14972c.hashCode() + (((this.f14970a * 31) + this.f14971b) * 31);
        }
    }
}
