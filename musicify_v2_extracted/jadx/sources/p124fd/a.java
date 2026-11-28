package p124fd;

import android.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0684a f58112a = new C0684a();

    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        T a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<T> f58113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e<T> f58114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p448w2.d f58115c;

        public c(p448w2.d dVar, b bVar, e eVar) {
            this.f58115c = dVar;
            this.f58113a = bVar;
            this.f58114b = eVar;
        }

        public final T a() {
            T tA = (T) this.f58115c.a();
            if (tA == null) {
                tA = this.f58113a.a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    tA.getClass().toString();
                }
            }
            if (tA instanceof d) {
                tA.e().f58116a = false;
            }
            return (T) tA;
        }

        public final boolean b(T t9) {
            if (t9 instanceof d) {
                ((d) t9).e().f58116a = true;
            }
            this.f58114b.a(t9);
            return this.f58115c.b(t9);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        fd.d.a e();
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e<T> {
        void a(T t9);
    }

    public static c a(int i10, b bVar) {
        return new c(new p448w2.d(i10), bVar, f58112a);
    }

    /* JADX INFO: renamed from: fd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0684a implements e<Object> {
        @Override // fd.a.e
        public final void a(Object obj) {
        }
    }
}
