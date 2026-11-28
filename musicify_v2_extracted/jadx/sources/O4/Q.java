package O4;

import I.d1;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Q f14693a = new Q();

    public static final C1812w a(View view) {
        kotlin.jvm.internal.l.g(view, "view");
        f14693a.getClass();
        C1812w c1812w = (C1812w) Fj.t.E(Fj.t.I(Fj.p.x(new E1.K(2), view), new d1(2)));
        if (c1812w != null) {
            return c1812w;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
