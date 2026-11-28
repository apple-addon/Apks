package p379s8;

import B8.b;
import B8.e;
import G8.v;
import Ih.t;
import android.util.ArrayMap;
import java.util.Objects;
import kotlin.jvm.internal.l;
import p522zh.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ih.e.b f75457c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayMap<b, Ah.b> f75455a = new ArrayMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f75456b = new t(c.c(new v(this), p522zh.a.BUFFER).e(p502yh.a.a()).f());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f75458d = "DownloadErrorHandler";

    @Override // B8.e
    public final void a(Exception exc) {
        exc.getMessage();
        p080dc.c.c(exc);
    }

    public final void b(B8.a aVar) {
        Ih.e.b bVar = this.f75457c;
        if (bVar == null || bVar.f7689b.e()) {
            return;
        }
        bVar.c(aVar);
    }

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0823a extends Sh.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f75459c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0823a(b listener) {
            super(1);
            l.g(listener, "listener");
            this.f75459c = listener;
        }

        @Override // zk.b
        public final void c(Object obj) {
            B8.a aVar = (B8.a) obj;
            Objects.toString(aVar != null ? aVar.f965a : null);
            if (aVar != null) {
                this.f75459c.E(aVar);
            }
        }

        @Override // p522zh.o
        public final void onError(Throwable e10) {
            l.g(e10, "e");
            e10.getStackTrace();
        }

        @Override // zk.b
        public final void b() {
        }
    }
}
