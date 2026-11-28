package p245le;

import android.os.Looper;
import p283ne.C5538m;

/* JADX INFO: renamed from: le.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5403h<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p403te.a f64423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Object f64424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile a f64425c;

    /* JADX INFO: renamed from: le.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f64426a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f64427b;

        public a(L l, String str) {
            this.f64426a = l;
            this.f64427b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f64426a == aVar.f64426a && this.f64427b.equals(aVar.f64427b);
        }

        public final int hashCode() {
            return this.f64427b.hashCode() + (System.identityHashCode(this.f64426a) * 31);
        }
    }

    /* JADX INFO: renamed from: le.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<L> {
        void a(L l);
    }

    public C5403h(Looper looper, L l, String str) {
        this.f64423a = new p403te.a(looper);
        C5538m.i(l, "Listener must not be null");
        this.f64424b = l;
        C5538m.e(str);
        this.f64425c = new a(l, str);
    }
}
