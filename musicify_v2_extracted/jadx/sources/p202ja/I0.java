package p202ja;

import Gj.p;
import Nj.C1699g;
import Nj.D;
import Nj.H;
import Nj.Y;
import O2.h;
import Xj.b;
import Xj.c;
import kotlin.jvm.internal.l;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final I0 f60480a = new I0();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(e eVar, Throwable th2) {
            I0 i10 = I0.f60480a;
        }
    }

    static {
        c cVar = Y.f13596a;
        H.a(b.f26480b.plus(p.c()).plus(new a(D.a.f13561a)));
    }

    public static final boolean a(String name) {
        l.g(name, "name");
        O2.e.a<Boolean> aVarA = h.a(name);
        Boolean bool = Boolean.FALSE;
        F0 f10 = new F0(aVarA, null);
        f60480a.getClass();
        c cVar = Y.f13596a;
        return ((Boolean) C1699g.d(b.f26480b, new H0(aVarA, bool, f10, null))).booleanValue();
    }

    public static final String b(O2.e.a key) {
        l.g(key, "key");
        G0 g10 = new G0(key, null);
        f60480a.getClass();
        c cVar = Y.f13596a;
        return (String) C1699g.d(b.f26480b, new H0(key, null, g10, null));
    }
}
