package p385sg;

import J4.U;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import p326pg.t;
import p501yg.B;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements p385sg.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f75691c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Pg.a<p385sg.a> f75692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference<p385sg.a> f75693b = new AtomicReference<>(null);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements e {
        @Override // p385sg.e
        public final File a() {
            return null;
        }

        @Override // p385sg.e
        public final F.a b() {
            return null;
        }

        @Override // p385sg.e
        public final File c() {
            return null;
        }

        @Override // p385sg.e
        public final File d() {
            return null;
        }

        @Override // p385sg.e
        public final File e() {
            return null;
        }

        @Override // p385sg.e
        public final File f() {
            return null;
        }

        @Override // p385sg.e
        public final File g() {
            return null;
        }
    }

    public c(Pg.a<p385sg.a> aVar) {
        this.f75692a = aVar;
        ((t) aVar).a(new U(this));
    }

    @Override // p385sg.a
    public final e a(String str) {
        p385sg.a aVar = this.f75693b.get();
        return aVar == null ? f75691c : aVar.a(str);
    }

    @Override // p385sg.a
    public final boolean b() {
        p385sg.a aVar = this.f75693b.get();
        return aVar != null && aVar.b();
    }

    @Override // p385sg.a
    public final void c(final String str, final long j10, final B b10) {
        Log.isLoggable("FirebaseCrashlytics", 2);
        ((t) this.f75692a).a(new Pg.a.InterfaceC0161a() { // from class: sg.b
            @Override // Pg.a.InterfaceC0161a
            public final void d(Pg.b bVar) {
                ((a) bVar.get()).c(str, j10, b10);
            }
        });
    }

    @Override // p385sg.a
    public final boolean d(String str) {
        p385sg.a aVar = this.f75693b.get();
        return aVar != null && aVar.d(str);
    }
}
