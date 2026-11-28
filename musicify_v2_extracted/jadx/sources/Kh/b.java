package Kh;

import I3.C1283d;
import com.apple.android.music.common.activity.PlayerActivity;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> extends p522zh.i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PlayerActivity.e f11026a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<Ah.b> implements p522zh.b, Ah.b {
        private static final long serialVersionUID = -3434801548987643227L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p522zh.k<? super T> f11027a;

        public a(p522zh.k<? super T> kVar) {
            this.f11027a = kVar;
        }

        public final void a(Throwable th2) {
            if (e()) {
                Vh.a.a(th2);
                return;
            }
            try {
                this.f11027a.onError(th2);
            } finally {
                Eh.b.a(this);
            }
        }

        @Override // p522zh.b
        public final void b() {
            if (e()) {
                return;
            }
            try {
                this.f11027a.b();
            } finally {
                Eh.b.a(this);
            }
        }

        @Override // p522zh.b
        public final void c(T t9) {
            if (t9 == null) {
                a(Rh.f.a("onNext called with a null value."));
            } else {
                if (e()) {
                    return;
                }
                this.f11027a.c(t9);
            }
        }

        @Override // Ah.b
        public final void dispose() {
            Eh.b.a(this);
        }

        @Override // Ah.b
        public final boolean e() {
            return Eh.b.g(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return C1283d.d(a.class.getSimpleName(), "{", super.toString(), "}");
        }
    }

    public b(PlayerActivity.e eVar) {
        this.f11026a = eVar;
    }

    @Override // p522zh.i
    public final void k(p522zh.k<? super T> kVar) {
        a aVar = new a(kVar);
        kVar.a(aVar);
        try {
            PlayerActivity.this.f41244a1 = aVar;
        } catch (Throwable th2) {
            Bh.b.j(th2);
            aVar.a(th2);
        }
    }
}
